package com.pluralsight;

public class Film {
    private int filmId;
    private String title;
    private int year;
    private int length;

    public Film(int filmId, String title, int year, int length) {
        this.filmId = filmId;
        this.title = title;
        this.year = year;
        this.length = length;
    }

    public int getFilmId() {
        return filmId;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public int getLength() {
        return length;
    }

    @Override
    public String toString() {
        return "Film{" +
                "filmId=" + filmId +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", length=" + length +
                '}';
    }
}
