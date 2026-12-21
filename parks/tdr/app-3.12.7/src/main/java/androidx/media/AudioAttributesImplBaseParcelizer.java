package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f19171a = versionedParcel.p(audioAttributesImplBase.f19171a, 1);
        audioAttributesImplBase.f19172b = versionedParcel.p(audioAttributesImplBase.f19172b, 2);
        audioAttributesImplBase.f19173c = versionedParcel.p(audioAttributesImplBase.f19173c, 3);
        audioAttributesImplBase.f19174d = versionedParcel.p(audioAttributesImplBase.f19174d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.F(audioAttributesImplBase.f19171a, 1);
        versionedParcel.F(audioAttributesImplBase.f19172b, 2);
        versionedParcel.F(audioAttributesImplBase.f19173c, 3);
        versionedParcel.F(audioAttributesImplBase.f19174d, 4);
    }
}
