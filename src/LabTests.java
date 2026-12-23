public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        check("normal: artist keeps name", artist.getName().equals("Aru Nova"));
        check("normal: toString with year", artist.toString().equals("Aru Nova (pop, since 2018)"));

        Song song = new Song("Night Drive", artist, 185);
        check("normal: duration 185 -> 3:05", song.duration().equals("3:05"));

        Playlist playlist = new Playlist("Road Trip", 5);
        playlist.add(song);
        playlist.playAll();
        check("normal: playAll adds one play", song.getPlays() == 1);
        check("normal: like after a play works", song.like());

        // Boundary cases
        check("boundary: debut year 1900 kept", new Artist("A", "pop", 1900).getDebutYear() == 1900);
        check("boundary: debut year 2026 kept", new Artist("A", "pop", 2026).getDebutYear() == 2026);
        check("boundary: 3600 seconds kept", new Song("Long", artist, 3600).getSeconds() == 3600);
        check("boundary: capacity 0 becomes 1", new Playlist("P", 0).getCapacity() == 1);
        check("boundary: capacity 500 becomes 100", new Playlist("P", 500).getCapacity() == 100);
        check("boundary: second like on one play fails", !song.like());

        Playlist small = new Playlist("Small", 1);
        small.add(song);
        check("boundary: full playlist rejects add", !small.add(new Song("Other", artist, 100)));

        // Invalid cases
        Artist unknown = new Artist(null, "  ", 1800);
        check("invalid: blank name -> Unknown artist", unknown.getName().equals("Unknown artist"));
        check("invalid: blank genre -> other", unknown.getGenre().equals("other"));
        check("invalid: bad year -> 0", unknown.getDebutYear() == 0);

        Song badSong = new Song("", null, 5000);
        check("invalid: blank title -> Untitled", badSong.getTitle().equals("Untitled"));
        check("invalid: null artist -> unknown artist", badSong.getArtist().getName().equals("Unknown artist"));
        check("invalid: bad length -> -:--", badSong.duration().equals("-:--"));
        check("invalid: likeRate with no plays is 0.0", badSong.likeRate() == 0.0);
        check("invalid: add null -> false", !playlist.add(null));
        check("invalid: add same song twice -> false", !playlist.add(song));
        check("invalid: get bad index -> null", playlist.get(10) == null);
        check("invalid: remove bad index -> null", playlist.remove(-1) == null);
        check("invalid: moveUp(0) -> false", !playlist.moveUp(0));

        // remove and moveUp
        Song a = new Song("A", artist, 100);
        Song b = new Song("B", artist, 100);
        Song c = new Song("C", artist, 100);
        Playlist order = new Playlist("Order", 5);
        order.add(a);
        order.add(b);
        order.add(c);
        order.remove(0);
        check("remove shifts songs left", order.get(0) == b && order.get(1) == c && order.get(2) == null);
        order.moveUp(1);
        check("moveUp swaps songs", order.get(0) == c && order.get(1) == b);

        // Copy check
        Song[] copy = order.getSongs();
        copy[0] = null;
        check("copy: changing getSongs() does not change playlist", order.get(0) == c);

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
