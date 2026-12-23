public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists ===");
        Artist aruNova = new Artist("Aru Nova", "pop", 2018);
        Artist steppeEcho = new Artist("Steppe Echo", "rock", 2012);
        Artist badArtist = new Artist("   ", null, 1850);
        System.out.println(aruNova);
        System.out.println(steppeEcho);
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Aru Nova active in 2020? " + aruNova.isActiveIn(2020));
        System.out.println("Aru Nova active in 2010? " + aruNova.isActiveIn(2010));

        System.out.println();
        System.out.println("=== Songs ===");
        Song s1 = new Song("Night Drive", aruNova, 185);
        Song s2 = new Song("Neon Rain", aruNova, 214);
        Song s3 = new Song("Wind of Ustyurt", steppeEcho, 247);
        Song s4 = new Song("Issataikhan's Anthem", steppeEcho, 162);
        Song badSong = new Song(null, null, -5);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println("Invalid song: " + badSong);
        System.out.println("s1 and s2 share the same artist object? " + (s1.getArtist() == s2.getArtist()));

        System.out.println();
        System.out.println("=== Playlists ===");
        Playlist road = new Playlist("Road Trip", 5);
        Playlist chill = new Playlist("Chill", 3);
        road.add(s1);
        road.add(s2);
        road.add(s3);
        road.add(s4);
        chill.add(s3);
        chill.add(s2);
        System.out.println("Adding s1 to Road Trip again: " + road.add(s1));

        road.playAll();
        road.playAll();
        road.playAll();
        chill.playAll();

        s1.like();
        s1.like();
        s3.like();
        s3.like();
        s3.like();
        s3.like();
        System.out.println("Like-rate of s3: " + s3.likeRate());

        road.printReport();
        chill.printReport();

        System.out.println();
        System.out.println("=== Shared song ===");
        System.out.println("Plays of shared song in Road Trip: " + road.get(2).getPlays());
        System.out.println("Plays of shared song in Chill: " + chill.get(0).getPlays());
        System.out.println("Same object? " + (road.get(2) == chill.get(0)));

        System.out.println();
        System.out.println("=== moveUp, remove, mostPlayed ===");
        System.out.println("moveUp(3) on Road Trip: " + road.moveUp(3));
        System.out.println("moveUp(0) on Road Trip (should be false): " + road.moveUp(0));
        System.out.println("Removed: " + road.remove(0));
        road.printReport();
        System.out.println("Most played in Chill: " + chill.mostPlayed());

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = road.getSongs();
        copy[0] = null;
        System.out.println("Changed copy[0] to null. Playlist first song is still: " + road.get(0));
        System.out.println("Copy length: " + copy.length + ", playlist count: " + road.getCount());
    }
}
