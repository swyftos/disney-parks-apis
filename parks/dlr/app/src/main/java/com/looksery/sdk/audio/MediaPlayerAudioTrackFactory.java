package com.looksery.sdk.audio;

import android.media.MediaPlayer;
import com.looksery.sdk.io.ResourceResolver;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class MediaPlayerAudioTrackFactory implements AudioTrackFactory {
    private final MediaPlayerFactory mMediaPlayerFactory;

    private MediaPlayerAudioTrackFactory(MediaPlayerFactory mediaPlayerFactory) {
        this.mMediaPlayerFactory = mediaPlayerFactory;
    }

    public static AudioTrackFactory newInstance(ResourceResolver resourceResolver) {
        return new MediaPlayerAudioTrackFactory(DefaultMediaPlayerFactory.newInstance(resourceResolver));
    }

    @Override // com.looksery.sdk.audio.AudioTrackFactory
    public AudioTrack newTrack(String str) {
        MediaPlayer mediaPlayerCreate = this.mMediaPlayerFactory.create(str);
        if (mediaPlayerCreate != null) {
            return new MediaPlayerAudioTrack(mediaPlayerCreate);
        }
        return null;
    }
}
