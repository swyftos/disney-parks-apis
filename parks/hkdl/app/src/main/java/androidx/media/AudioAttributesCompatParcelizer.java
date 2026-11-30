package androidx.media;

import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f8665a = (AudioAttributesImpl) aVar.v(audioAttributesCompat.f8665a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(audioAttributesCompat.f8665a, 1);
    }
}
