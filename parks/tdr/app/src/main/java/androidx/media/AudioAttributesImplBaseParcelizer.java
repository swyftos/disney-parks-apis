package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f9819a = versionedParcel.p(audioAttributesImplBase.f9819a, 1);
        audioAttributesImplBase.f9820b = versionedParcel.p(audioAttributesImplBase.f9820b, 2);
        audioAttributesImplBase.f9821c = versionedParcel.p(audioAttributesImplBase.f9821c, 3);
        audioAttributesImplBase.f9822d = versionedParcel.p(audioAttributesImplBase.f9822d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.F(audioAttributesImplBase.f9819a, 1);
        versionedParcel.F(audioAttributesImplBase.f9820b, 2);
        versionedParcel.F(audioAttributesImplBase.f9821c, 3);
        versionedParcel.F(audioAttributesImplBase.f9822d, 4);
    }
}
