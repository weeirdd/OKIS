// package com.example;

// import org.testng.Assert;
// import org.testng.annotations.*;

// import java.io.File;
// import java.util.ArrayList;

// public class TogoTest {

//     private Togo player;

//     @BeforeMethod(alwaysRun = true)
//     public void setUp() {
//     player = new Togo();
// }


//     @AfterMethod
//     public void tearDown() {
//         player = null;
//     }

//     @Test(groups = {"init"})
//     public void testInitialState() {
//         Assert.assertFalse(player.isPlaying(), "Player должен быть изначально неактивным");
//         Assert.assertEquals(player.getCurrentTrackIndex(), -1, "Изначальный индекс трека должен быть -1");
//     }

//     @Test(groups = {"logic"})
//     public void testLoadTracksManual() {
//         ArrayList<File> mockTracks = new ArrayList<>();
//         mockTracks.add(new File("song1.wav"));
//         mockTracks.add(new File("song2.wav"));

//         player.loadTracks(mockTracks);

//         Assert.assertEquals(player.getCurrentTrackIndex(), -1,
//                 "Индекс не должен автоматически изменяться после загрузки треков");
//     }

//     @Test(groups = {"navigation"})
//     public void testNextTrackIndex() {
//         ArrayList<File> mockTracks = new ArrayList<>();
//         mockTracks.add(new File("song1.wav"));
//         player.loadTracks(mockTracks);

//         player.nextTrack();
//         Assert.assertEquals(player.getCurrentTrackIndex(), 0,
//                 "Индекс должен измениться на 0 после nextTrack()");
//     }

//     @Test(groups = {"favorites"})
//     public void testAddToFavoritesEmpty() {
//         // метод-заглушка должен отработать без исключений
//         player.addToFavorites();
//     }

//     @DataProvider(name = "validTrackIndexProvider")
//     public Object[][] trackIndexProvider() {
//         return new Object[][]{
//                 {0},
//                 {1}
//         };
//     }

//     @Test(dataProvider = "validTrackIndexProvider", groups = {"data"})
//     public void testPlayTrackWithData(int index) {
//         ArrayList<File> mockTracks = new ArrayList<>();
//         mockTracks.add(new File("song1.wav"));
//         mockTracks.add(new File("song2.wav"));
//         player.loadTracks(mockTracks);

//         player.playTrack(index);

//         Assert.assertEquals(player.getCurrentTrackIndex(), index);
//         Assert.assertTrue(player.isPlaying());
//     }

//     @Test(expectedExceptions = {IndexOutOfBoundsException.class}, groups = {"exceptions"})
//     public void testPlayInvalidTrack() {
//         ArrayList<File> mockTracks = new ArrayList<>();
//         mockTracks.add(new File("song1.wav"));
//         player.loadTracks(mockTracks);

//         player.playTrack(10); // ожидаем IndexOutOfBoundsException
//     }

//     @Test(groups = {"exceptions"})
//     public void testPlayPauseNoTracksDoesNotThrow() {
//         // при отсутствии треков метод playPause() не должен бросать исключение
//         player.playPause();
//     }

//     @Test(groups = {"state"})
//     public void testPlayPauseToggle() {
//         ArrayList<File> mockTracks = new ArrayList<>();
//         mockTracks.add(new File("song1.wav"));
//         player.loadTracks(mockTracks);

//         player.playPause();
//         Assert.assertTrue(player.isPlaying(),
//                 "Player должен быть активным после первого вызова playPause()");

//         player.playPause();
//         Assert.assertFalse(player.isPlaying(),
//                 "Player должен быть неактивным после повторного вызова playPause()");
//     }
// }
