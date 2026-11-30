package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@TargetApi(21)
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AudioAttributes f8666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8667b = -1;

    AudioAttributesImplApi21() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f8666a.equals(((AudioAttributesImplApi21) obj).f8666a);
        }
        return false;
    }

    public int hashCode() {
        return this.f8666a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f8666a;
    }
}
