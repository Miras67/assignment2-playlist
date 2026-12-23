public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear) {
        this.name = (name == null || name.isBlank()) ? "Unknown artist" : name.trim();
        this.genre = (genre == null || genre.isBlank()) ? "other" : genre.trim();
        if (debutYear >= 1900 && debutYear <= 2026) {
            this.debutYear = debutYear;
        } else {
            this.debutYear = 0;
        }
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getDebutYear() {
        return debutYear;
    }

    public boolean isActiveIn(int year) {
        return debutYear != 0 && year >= debutYear;
    }

    @Override
    public String toString() {
        if (debutYear == 0) {
            return name + " (" + genre + ")";
        }
        return name + " (" + genre + ", since " + debutYear + ")";
    }
}