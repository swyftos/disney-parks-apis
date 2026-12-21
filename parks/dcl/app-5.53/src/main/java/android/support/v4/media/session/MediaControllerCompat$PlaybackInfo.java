package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class MediaControllerCompat$PlaybackInfo {
    private final AudioAttributesCompat mAudioAttrsCompat;
    private final int mCurrentVolume;
    private final int mMaxVolume;
    private final int mPlaybackType;
    private final int mVolumeControl;

    MediaControllerCompat$PlaybackInfo(int i, int i2, int i3, int i4, int i5) {
        this(i, new AudioAttributesCompat.Builder().setLegacyStreamType(i2).build(), i3, i4, i5);
    }

    MediaControllerCompat$PlaybackInfo(int i, AudioAttributesCompat audioAttributesCompat, int i2, int i3, int i4) {
        this.mPlaybackType = i;
        this.mAudioAttrsCompat = audioAttributesCompat;
        this.mVolumeControl = i2;
        this.mMaxVolume = i3;
        this.mCurrentVolume = i4;
    }
}
