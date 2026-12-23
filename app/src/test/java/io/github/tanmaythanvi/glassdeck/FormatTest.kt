package io.github.tanmaythanvi.glassdeck

import io.github.tanmaythanvi.glassdeck.data.Song
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FormatTest {
    private fun song(path: String) = Song(
        id = 1, absolutePath = path, title = "t", artist = "a", album = "b",
        duration = 0, size = 0, folderName = "Music", folderPath = "/Music"
    )

    @Test
    fun durations_have_minutes_and_seconds() {
        assertEquals("0:05", formatDuration(5_000))
        assertEquals("3:07", formatDuration(187_000))
        assertEquals("61:01", formatDuration(3_661_000))
    }

    @Test
    fun one_thing_is_not_plural() {
        assertEquals("1 track", count(1, "track"))
        assertEquals("0 tracks", count(0, "track"))
        assertEquals("2 tracks", count(2, "track"))
    }

    @Test
    fun the_progress_stays_between_0_and_1() {
        assertEquals(0.5f, calculateProgressRatio(30_000, 60_000), 0.001f)
        assertEquals(0f, calculateProgressRatio(1_000, 0), 0f)
        assertEquals(1f, calculateProgressRatio(70_000, 60_000), 0f)
    }

    @Test
    fun videos_are_told_from_songs_by_their_name() {
        assertTrue(song("/Movies/trip.MP4").isVideo)
        assertFalse(song("/Music/trip.mp3").isVideo)
    }

    @Test
    fun the_file_type_comes_from_the_name_and_not_from_the_folder() {
        assertEquals("FLAC", song("/Music/a.b/song.flac").fileType)
        assertEquals("", song("/Music/a.b/song").fileType)
    }
}
