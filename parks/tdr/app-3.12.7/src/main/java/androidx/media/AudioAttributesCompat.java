package androidx.media;

import Y1.b;
import android.media.AudioAttributes;
import android.util.SparseIntArray;
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class AudioAttributesCompat implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseIntArray f19163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f19164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f19165d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f19166a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AudioAttributesImpl.a f19167a;

        public a() {
            if (AudioAttributesCompat.f19164c) {
                this.f19167a = new AudioAttributesImplBase.a();
            } else {
                this.f19167a = new AudioAttributesImplApi26.a();
            }
        }

        public AudioAttributesCompat a() {
            return new AudioAttributesCompat(this.f19167a.build());
        }

        public a b(int i10) {
            this.f19167a.a(i10);
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f19163b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f19165d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    public AudioAttributesCompat() {
    }

    static int a(boolean z10, int i10, int i11) {
        if ((i10 & 1) == 1) {
            return z10 ? 1 : 7;
        }
        if ((i10 & 4) == 4) {
            return z10 ? 0 : 6;
        }
        switch (i11) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z10 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
                return 5;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z10) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i11 + " in audio attributes");
        }
    }

    static String b(int i10) {
        switch (i10) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return "USAGE_NOTIFICATION_RINGTONE";
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i10;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    public static AudioAttributesCompat c(Object obj) {
        if (f19164c) {
            return null;
        }
        return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f19166a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f19166a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f19166a);
    }

    public int hashCode() {
        return this.f19166a.hashCode();
    }

    public String toString() {
        return this.f19166a.toString();
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f19166a = audioAttributesImpl;
    }
}
