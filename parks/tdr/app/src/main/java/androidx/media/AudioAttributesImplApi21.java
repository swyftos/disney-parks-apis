package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f9816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9817b;

    static class a implements AudioAttributesImpl.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AudioAttributes.Builder f9818a = new AudioAttributes.Builder();

        a() {
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(int i5) {
            this.f9818a.setLegacyStreamType(i5);
            return this;
        }
    }

    public AudioAttributesImplApi21() {
        this.f9817b = -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f9816a.equals(((AudioAttributesImplApi21) obj).f9816a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9816a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f9816a;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i5) {
        this.f9816a = audioAttributes;
        this.f9817b = i5;
    }
}
