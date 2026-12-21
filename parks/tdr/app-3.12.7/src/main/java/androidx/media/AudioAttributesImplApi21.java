package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f19168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19169b;

    static class a implements AudioAttributesImpl.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AudioAttributes.Builder f19170a = new AudioAttributes.Builder();

        a() {
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(int i10) {
            this.f19170a.setLegacyStreamType(i10);
            return this;
        }
    }

    public AudioAttributesImplApi21() {
        this.f19169b = -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f19168a.equals(((AudioAttributesImplApi21) obj).f19168a);
        }
        return false;
    }

    public int hashCode() {
        return this.f19168a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f19168a;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.f19168a = audioAttributes;
        this.f19169b = i10;
    }
}
