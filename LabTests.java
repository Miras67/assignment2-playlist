public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);

        // Normal cases (5)
        check("normal: Artist stores valid fields and isActiveIn",
                a.getName().equals("Aru Nova")
                        && a.getGenre().equals("pop")
                        && a.getDebutYear() == 2018
                        && a.isActiveIn(2018)
                        && !a.isActiveIn(2017)
                        && a.toString().equals("Aru Nova (pop, since 2018)"));

        Song s = new Song("Sky", a, 185);
        s.play();
        s.play();
        boolean liked = s.like();
        check("normal: Song play, like, likeRate as double, duration",
                liked
                        && s.getPlays() == 2
                        && s.getLikes() == 1
                        && Math.abs(s.likeRate() - 0.5) < 1e-9
                        && s.duration().equals("3:05"));

        Playlist p = new Playlist("Mix", 5);
        Song s1 = new Song("One", a, 120);
        Song s2 = new Song("Two", a, 180);
        p.add(s1);
        p.add(s2);
        check("normal: Playlist add, count, totalSeconds, get",
                p.getCount() == 2
                        && p.totalSeconds() == 300
                        && p.get(0) == s1
                        && p.get(1) == s2);

        boolean moved = p.moveUp(1);
        check("normal: Playlist moveUp swaps with previous song",
                moved && p.get(0) == s2 && p.get(1) == s1);

        Song s3 = new Song("Three", a, 60);
        p.add(s3);
        Song removed = p.remove(1);
        check("normal: Playlist remove shifts left without gaps",
                removed == s1
                        && p.getCount() == 2
                        && p.get(0) == s2
                        && p.get(1) == s3
                        && p.get(2) == null);

        // Boundary cases (5)
        Artist yMin = new Artist("Min", "rock", 1900);
        Artist yMax = new Artist("Max", "jazz", 2026);
        Artist yLow = new Artist("Low", "pop", 1899);
        Artist yHigh = new Artist("High", "pop", 2027);
        check("boundary: Artist debutYear range 1900..2026",
                yMin.getDebutYear() == 1900
                        && yMax.getDebutYear() == 2026
                        && yLow.getDebutYear() == 0
                        && yHigh.getDebutYear() == 0
                        && yMin.isActiveIn(1900)
                        && !yMax.isActiveIn(2025)
                        && !yLow.isActiveIn(2026));

        Song dMin = new Song("Min", a, 1);
        Song dMax = new Song("Max", a, 3600);
        Song dLow = new Song("Low", a, 0);
        Song dHigh = new Song("High", a, 3601);
        check("boundary: Song seconds range 1..3600",
                dMin.getSeconds() == 1
                        && dMin.duration().equals("0:01")
                        && dMax.getSeconds() == 3600
                        && dMax.duration().equals("60:00")
                        && dLow.getSeconds() == 0
                        && dLow.duration().equals("-:--")
                        && dHigh.getSeconds() == 0
                        && dHigh.duration().equals("-:--"));

        Playlist capLow = new Playlist("Small", 0);
        Playlist capHigh = new Playlist("Big", 150);
        check("boundary: Playlist capacity clamped to 1..100",
                capLow.getCapacity() == 1 && capHigh.getCapacity() == 100);

        Song sl = new Song("LikeEdge", a, 100);
        boolean likeZeroPlays = sl.like();
        double rateZeroPlays = sl.likeRate();
        sl.play();
        boolean likeFirst = sl.like();
        boolean likeSecond = sl.like();
        check("boundary: Song like limited to plays and 0.0 rate with 0 plays",
                !likeZeroPlays
                        && Math.abs(rateZeroPlays - 0.0) < 1e-9
                        && likeFirst
                        && !likeSecond
                        && sl.getLikes() == 1);

        Playlist tie = new Playlist("Tie", 3);
        Song emptyMost = tie.mostPlayed();
        Song t1 = new Song("First", a, 90);
        Song t2 = new Song("Second", a, 90);
        tie.add(t1);
        tie.add(t2);
        tie.playAll();
        Song tieWinner = tie.mostPlayed();
        t2.play();
        check("boundary: mostPlayed null when empty and first on tie",
                emptyMost == null && tieWinner == t1 && tie.mostPlayed() == t2);

        // Invalid cases (4)
        Artist invA = new Artist("   ", null, 0);
        check("invalid: Artist blank/null falls back to unknown",
                invA.getName().equals("Unknown artist")
                        && invA.getGenre().equals("other")
                        && invA.getDebutYear() == 0
                        && !invA.isActiveIn(2026)
                        && invA.toString().equals("Unknown artist (other)"));

        Song invS = new Song(" ", null, -10);
        check("invalid: Song blank title, null artist, negative seconds",
                invS.getTitle().equals("Untitled")
                        && invS.getArtist() != null
                        && invS.getArtist().getName().equals("Unknown artist")
                        && invS.getArtist().getGenre().equals("other")
                        && invS.getArtist().getDebutYear() == 0
                        && invS.getSeconds() == 0);

        Playlist addTest = new Playlist(null, 2);
        Song x = new Song("X", a, 50);
        Song y = new Song("Y", a, 50);
        Song z = new Song("Z", a, 50);
        check("invalid: Playlist add rejects null, duplicate (==), and full",
                addTest.getName().equals("New playlist")
                        && !addTest.add(null)
                        && addTest.add(x)
                        && !addTest.add(x)
                        && addTest.add(y)
                        && !addTest.add(z));

        check("invalid: Playlist get, remove, moveUp with bad indices",
                addTest.get(-1) == null
                        && addTest.get(2) == null
                        && addTest.remove(-1) == null
                        && addTest.remove(2) == null
                        && !addTest.moveUp(0)
                        && !addTest.moveUp(2)
                        && addTest.get(0) == x
                        && addTest.get(1) == y);

        // Copy check (1)
        Song[] copy = addTest.getSongs();
        copy[0] = null;
        check("copy: getSongs returns a new array",
                copy.length == 2
                        && addTest.get(0) == x
                        && addTest.getCount() == 2);

        // Aggregation check (1)
        Playlist p1 = new Playlist("P1", 2);
        Playlist p2 = new Playlist("P2", 2);
        Song shared = new Song("Shared", a, 90);
        p1.add(shared);
        p2.add(shared);
        p1.playAll();
        check("aggregation: shared song shares play count across playlists",
                p1.get(0) == p2.get(0) && p2.get(0).getPlays() == 1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}