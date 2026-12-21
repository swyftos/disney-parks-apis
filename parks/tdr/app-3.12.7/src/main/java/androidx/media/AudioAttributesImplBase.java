package androidx.media;

import android.util.Log;
import java.util.Arrays;
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19174d;

    static class a implements AudioAttributesImpl.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19175a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19176b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f19177c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f19178d = -1;

        a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private a b(int i10) {
            switch (i10) {
                case 0:
                    this.f19176b = 1;
                    break;
                case 1:
                    this.f19176b = 4;
                    break;
                case 2:
                    this.f19176b = 4;
                    break;
                case 3:
                    this.f19176b = 2;
                    break;
                case 4:
                    this.f19176b = 4;
                    break;
                case 5:
                    this.f19176b = 4;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    this.f19176b = 1;
                    this.f19177c |= 4;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    this.f19177c = 1 | this.f19177c;
                    this.f19176b = 4;
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    this.f19176b = 4;
                    break;
                case 9:
                    this.f19176b = 4;
                    break;
                case 10:
                    this.f19176b = 1;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i10 + " for AudioAttributesCompat");
                    break;
            }
            this.f19175a = AudioAttributesImplBase.e(i10);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        public AudioAttributesImpl build() {
            return new AudioAttributesImplBase(this.f19176b, this.f19177c, this.f19175a, this.f19178d);
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a(int i10) {
            if (i10 == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.f19178d = i10;
            return b(i10);
        }
    }

    public AudioAttributesImplBase() {
        this.f19171a = 0;
        this.f19172b = 0;
        this.f19173c = 0;
        this.f19174d = -1;
    }

    static int e(int i10) {
        switch (i10) {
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
        return this.f19172b;
    }

    public int b() {
        int i10 = this.f19173c;
        int iC = c();
        if (iC == 6) {
            i10 |= 4;
        } else if (iC == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f19174d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f19173c, this.f19171a);
    }

    public int d() {
        return this.f19171a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f19172b == audioAttributesImplBase.a() && this.f19173c == audioAttributesImplBase.b() && this.f19171a == audioAttributesImplBase.d() && this.f19174d == audioAttributesImplBase.f19174d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19172b), Integer.valueOf(this.f19173c), Integer.valueOf(this.f19171a), Integer.valueOf(this.f19174d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f19174d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f19174d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.b(this.f19171a));
        sb2.append(" content=");
        sb2.append(this.f19172b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f19173c).toUpperCase());
        return sb2.toString();
    }

    AudioAttributesImplBase(int i10, int i11, int i12, int i13) {
        this.f19172b = i10;
        this.f19173c = i11;
        this.f19171a = i12;
        this.f19174d = i13;
    }
}
