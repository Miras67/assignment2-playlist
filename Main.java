public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Timur Kai", "indie", 2020);

        Song s1 = new Song("Astana Lights", artist1, 185);
        Song s2 = new Song("Miras", artist1, 195);
        Song s3 = new Song("Steppe Echo", artist2, 240);
        Song s4 = new Song("Night Bus", artist2, 210);

        System.out.println("=== Artists ===");
        System.out.println(artist1 + " | active in 2026: " + artist1.isActiveIn(2026));
        System.out.println(artist2 + " | active in 2019: " + artist2.isActiveIn(2019));

        System.out.println("\n=== Invalid inputs ===");
        Artist invalidArtist = new Artist("   ", null, 1800);
        Song invalidSong = new Song("", null, 5000);
        System.out.println("Invalid artist: " + invalidArtist + " | active in 2026: " + invalidArtist.isActiveIn(2026));
        System.out.println("Invalid song:   " + invalidSong);

        Playlist morning = new Playlist("Morning Drive", 5);
        Playlist night = new Playlist("Late Night Focus", 5);

        morning.add(s1);
        morning.add(s2);
        morning.add(s3);

        night.add(s2); // shared Song object
        night.add(s4);

        morning.playAll();
        morning.playAll();
        night.playAll();

        s1.like();
        s2.like();
        s2.like();
        boolean firstLikeS4 = s4.like();
        boolean extraLikeS4 = s4.like(); // rejected: likes already equal plays

        System.out.println("\n=== Initial Reports ===");
        morning.printReport();
        System.out.println();
        night.printReport();
        System.out.println("s4 likes -> first: " + firstLikeS4 + ", extra: " + extraLikeS4);
        System.out.printf("s2 likeRate: %.2f%n", s2.likeRate());

        System.out.println("\n=== Shared Song Proof ===");
        System.out.println("Same object (==): " + (morning.get(1) == night.get(0)));
        System.out.println("Plays in morning: " + morning.get(1).getPlays());
        System.out.println("Plays in night:   " + night.get(0).getPlays());
        s2.play();
        System.out.println("After one more s2.play() -> morning: "
                + morning.get(1).getPlays() + ", night: " + night.get(0).getPlays());

        System.out.println("\n=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played in morning: " + morning.mostPlayed());
        System.out.println("moveUp(2): " + morning.moveUp(2));
        morning.printReport();

        Song removed = morning.remove(0);
        System.out.println("Removed index 0: " + removed);
        morning.printReport();

        System.out.println("\n=== getSongs() Copy Proof ===");
        Song[] copy = night.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after edit: " + copy[0]);
        System.out.println("night.get(0):       " + night.get(0));
        System.out.println("night.getCount():   " + night.getCount());
    }
}