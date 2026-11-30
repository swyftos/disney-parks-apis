package androidx.camera.core.internal.compat;

import android.media.MediaActionSound;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class MediaActionSoundCompatApi33Impl {
    private MediaActionSoundCompatApi33Impl() {
    }

    static boolean mustPlayShutterSound() {
        return MediaActionSound.mustPlayShutterSound();
    }
}
