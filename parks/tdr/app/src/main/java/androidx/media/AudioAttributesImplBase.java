package androidx.media;

import android.util.Log;
import java.util.Arrays;
import p123z0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9822d;

    static class a implements AudioAttributesImpl.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9823a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9824b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9825c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9826d = -1;

        a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private a b(int i5) {
            switch (i5) {
                case 0:
                    this.f9824b = 1;
                    break;
                case 1:
                    this.f9824b = 4;
                    break;
                case 2:
                    this.f9824b = 4;
                    break;
                case 3:
                    this.f9824b = 2;
                    break;
                case 4:
                    this.f9824b = 4;
                    break;
                case 5:
                    this.f9824b = 4;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    this.f9824b = 1;
                    this.f9825c |= 4;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    this.f9825c = 1 | this.f9825c;
                    this.f9824b = 4;
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    this.f9824b = 4;
                    break;
                case 9:
                    this.f9824b = 4;
                    break;
                case 10:
                    this.f9824b = 1;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i5 + " for AudioAttributesCompat");
                    break;
            }
            this.f9823a = AudioAttributesImplBase.e(i5);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        public AudioAttributesImpl build() {
            return new AudioAttributesImplBase(this.f9824b, this.f9825c, this.f9823a, this.f9826d);
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a(int i5) {
            if (i5 == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.f9826d = i5;
            return b(i5);
        }
    }

    public AudioAttributesImplBase() {
        this.f9819a = 0;
        this.f9820b = 0;
        this.f9821c = 0;
        this.f9822d = -1;
    }

    static int e(int i5) {
        switch (i5) {
            case 0:
                return 2;
            case 1:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 13;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 4;
            case 5:
                return 5;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 2;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return 3;
            case 9:
            default:
                return 0;
            case 10:
                return 11;
        }
    }

    public int a() {
        return this.f9820b;
    }

    public int b() {
        int i5 = this.f9821c;
        int iC = c();
        if (iC == 6) {
            i5 |= 4;
        } else if (iC == 7) {
            i5 |= 1;
        }
        return i5 & 273;
    }

    public int c() {
        int i5 = this.f9822d;
        return i5 != -1 ? i5 : AudioAttributesCompat.a(false, this.f9821c, this.f9819a);
    }

    public int d() {
        return this.f9819a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f9820b == audioAttributesImplBase.a() && this.f9821c == audioAttributesImplBase.b() && this.f9819a == audioAttributesImplBase.d() && this.f9822d == audioAttributesImplBase.f9822d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9820b), Integer.valueOf(this.f9821c), Integer.valueOf(this.f9819a), Integer.valueOf(this.f9822d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f9822d != -1) {
            sb.append(" stream=");
            sb.append(this.f9822d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f9819a));
        sb.append(" content=");
        sb.append(this.f9820b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f9821c).toUpperCase());
        return sb.toString();
    }

    AudioAttributesImplBase(int i5, int i6, int i7, int i8) {
        this.f9820b = i5;
        this.f9821c = i6;
        this.f9819a = i7;
        this.f9822d = i8;
    }
}
