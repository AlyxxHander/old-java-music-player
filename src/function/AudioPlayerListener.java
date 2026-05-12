package function;

public interface AudioPlayerListener {
    /**
     * Called periodically to update playback time.
     * @param currentTimeMillis current playback time in milliseconds
     */
    void onPlaybackTimeUpdated(int currentTimeMillis);

    /**
     * Called when a song finishes playing.
     */
    void onSongFinished();

    /**
     * Called when the currently playing song changes.
     * @param newSongPath absolute path of the new song file
     */
    void onSongChanged(String newSongPath);
}
