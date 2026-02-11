package com.example.bonus_question.Controller;

import com.example.bonus_question.Response_Wrapper.ApiResponse;
import com.example.bonus_question.model.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    private final List<UserProfile> users = new ArrayList<>();

    public UserProfileController() {
        users.add(new UserProfile(1L, "john_doe", "john@example.com", "John Doe",
                22, "Rwanda", "Love coding", true));
        users.add(new UserProfile(2L, "alice_k", "alice@example.com", "Alice Kim",
                19, "Kenya", "Student", true));
        users.add(new UserProfile(3L, "mike_p", "mike@example.com", "Mike Park",
                30, "Rwanda", "Tech enthusiast", false));
        users.add(new UserProfile(4L, "sara_m", "sara@example.com", "Sara Mohamed",
                25, "Uganda", "Designer", true));
    }

    private UserProfile findById(Long userId) {
        for (UserProfile u : users) {
            if (u.getUserId().equals(userId)) return u;
        }
        return null;
    }

    // CRUD: GET all
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Users fetched successfully", users));
    }

    // CRUD: GET by id
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getById(@PathVariable Long userId) {
        UserProfile u = findById(userId);
        if (u == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "User fetched successfully", u));
    }

    // CRUD: POST create
    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> create(@RequestBody UserProfile user) {
        users.add(user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "User profile created successfully", user));
    }

    // CRUD: PUT update
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> update(@PathVariable Long userId,
                                                           @RequestBody UserProfile updated) {
        UserProfile existing = findById(userId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }

        existing.setUsername(updated.getUsername());
        existing.setEmail(updated.getEmail());
        existing.setFullName(updated.getFullName());
        existing.setAge(updated.getAge());
        existing.setCountry(updated.getCountry());
        existing.setBio(updated.getBio());
        existing.setActive(updated.isActive());

        return ResponseEntity.ok(new ApiResponse<>(true, "User profile updated successfully", existing));
    }

    // CRUD: DELETE
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long userId) {
        UserProfile existing = findById(userId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }
        users.remove(existing);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse<>(true, "User profile deleted successfully", null));
    }

    // Search: by username (query param)
    // GET /api/users/search/username?username=john_doe
    @GetMapping("/search/username")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByUsername(@RequestParam String username) {
        List<UserProfile> result = new ArrayList<>();
        for (UserProfile u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) result.add(u);
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Search by username completed", result));
    }

    // Search: by country (path variable)
    // GET /api/users/search/country/Rwanda
    @GetMapping("/search/country/{country}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByCountry(@PathVariable String country) {
        List<UserProfile> result = new ArrayList<>();
        for (UserProfile u : users) {
            if (u.getCountry().equalsIgnoreCase(country)) result.add(u);
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Search by country completed", result));
    }

    // Search: by age range (query params)
    // GET /api/users/search/age-range?min=18&max=25
    @GetMapping("/search/age-range")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByAgeRange(@RequestParam int min,
                                                                           @RequestParam int max) {
        List<UserProfile> result = new ArrayList<>();
        for (UserProfile u : users) {
            if (u.getAge() >= min && u.getAge() <= max) result.add(u);
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Search by age range completed", result));
    }

    // Activate/deactivate (PATCH)
    // PATCH /api/users/{userId}/activate
    @PatchMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<UserProfile>> activate(@PathVariable Long userId) {
        UserProfile u = findById(userId);
        if (u == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }
        u.setActive(true);
        return ResponseEntity.ok(new ApiResponse<>(true, "User activated successfully", u));
    }

    // PATCH /api/users/{userId}/deactivate
    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<UserProfile>> deactivate(@PathVariable Long userId) {
        UserProfile u = findById(userId);
        if (u == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }
        u.setActive(false);
        return ResponseEntity.ok(new ApiResponse<>(true, "User deactivated successfully", u));
    }
}

