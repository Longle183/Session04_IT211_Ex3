package com.example.ex3;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class MovieController {

    /*
     * PHẦN 1 – LÝ THUYẾT
     *
     * 1. @PathVariable
     * - Vị trí: Nằm trực tiếp trên đường dẫn URL.
     * - Ví dụ:
     *   GET /api/v1/movies/M001
     * - Mục đích:
     *   Dùng để lấy định danh của một tài nguyên cụ thể.
     * - Trường hợp dùng:
     *   Khi muốn xem chi tiết một bộ phim theo movieId.
     *
     * 2. @RequestParam
     * - Vị trí: Nằm sau dấu ? trên URL.
     * - Ví dụ:
     *   GET /api/v1/movies?genre=Sci-Fi
     * - Mục đích:
     *   Dùng để lọc, tìm kiếm, sắp xếp hoặc phân trang dữ liệu.
     * - Trường hợp dùng:
     *   Khi muốn lọc danh sách phim theo thể loại.
     *
     * Kết luận:
     * - Tình huống A dùng @PathVariable:
     *   GET /api/v1/movies/M001
     *
     * - Tình huống B dùng @RequestParam:
     *   GET /api/v1/movies?genre=Sci-Fi
     *
     * Không nên hoán đổi vì:
     * - movieId là định danh duy nhất của tài nguyên,
     *   nên đặt trực tiếp trong path.
     * - genre chỉ là điều kiện lọc danh sách,
     *   nên đặt ở query param.
     *
     * Thiết kế RESTful chuẩn hơn:
     * - /api/v1/movies/{movieId}
     * - /api/v1/movies?genre=Sci-Fi
     */

    static class Movie {

        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie() {
        }

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        public String getMovieId() {
            return movieId;
        }

        public void setMovieId(String movieId) {
            this.movieId = movieId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        public double getRating() {
            return rating;
        }

        public void setRating(double rating) {
            this.rating = rating;
        }
    }

    private List<Movie> getMovieData() {
        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        movies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));
        movies.add(new Movie("M004", "The Dark Knight", "Action", 9.0));

        return movies;
    }

    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        List<Movie> movies = getMovieData();

        for (Movie movie : movies) {
            if (movie.getMovieId().equalsIgnoreCase(movieId)) {
                return movie;
            }
        }

        return null;
    }
    
    @GetMapping("/movies")
    public List<Movie> getMoviesByGenre(@RequestParam(required = false) String genre) {
        List<Movie> movies = getMovieData();

        if (genre == null || genre.isEmpty()) {
            return movies;
        }

        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenre().equalsIgnoreCase(genre)) {
                result.add(movie);
            }
        }

        return result;
    }
}
