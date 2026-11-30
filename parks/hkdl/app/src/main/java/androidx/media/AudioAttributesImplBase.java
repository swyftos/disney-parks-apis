package androidx.media;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f8668a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8669b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8670c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8671d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f8669b;
    }

    public int b() {
        int i6 = this.f8670c;
        int iC = c();
        if (iC == 6) {
            i6 |= 4;
        } else if (iC == 7) {
            i6 |= 1;
        }
        return i6 & 273;
    }

    public int c() {
        int i6 = this.f8671d;
        return i6 != -1 ? i6 : AudioAttributesCompat.a(false, this.f8670c, this.f8668a);
    }

    public int d() {
        return this.f8668a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f8669b == audioAttributesImplBase.a() && this.f8670c == audioAttributesImplBase.b() && this.f8668a == audioAttributesImplBase.d() && this.f8671d == audioAttributesImplBase.f8671d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8669b), Integer.valueOf(this.f8670c), Integer.valueOf(this.f8668a), Integer.valueOf(this.f8671d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f8671d != -1) {
            sb.append(" stream=");
            sb.append(this.f8671d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f8668a));
        sb.append(" content=");
        sb.append(this.f8669b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f8670c).toUpperCase());
        return sb.toString();
    }
}
