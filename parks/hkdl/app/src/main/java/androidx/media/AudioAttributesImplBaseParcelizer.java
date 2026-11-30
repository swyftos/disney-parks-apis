package androidx.media;

import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f8668a = aVar.p(audioAttributesImplBase.f8668a, 1);
        audioAttributesImplBase.f8669b = aVar.p(audioAttributesImplBase.f8669b, 2);
        audioAttributesImplBase.f8670c = aVar.p(audioAttributesImplBase.f8670c, 3);
        audioAttributesImplBase.f8671d = aVar.p(audioAttributesImplBase.f8671d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f8668a, 1);
        aVar.F(audioAttributesImplBase.f8669b, 2);
        aVar.F(audioAttributesImplBase.f8670c, 3);
        aVar.F(audioAttributesImplBase.f8671d, 4);
    }
}
