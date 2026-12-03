package androidx.media;

import Z1.b;
import android.media.AudioAttributes;
import android.util.SparseIntArray;
import p123z0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class AudioAttributesCompat implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseIntArray f9811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f9812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f9813d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f9814a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AudioAttributesImpl.a f9815a;

        public a() {
            if (AudioAttributesCompat.f9812c) {
                this.f9815a = new AudioAttributesImplBase.a();
            } else {
                this.f9815a = new AudioAttributesImplApi26.a();
            }
        }

        public AudioAttributesCompat a() {
            return new AudioAttributesCompat(this.f9815a.build());
        }

        public a b(int i5) {
            this.f9815a.a(i5);
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9811b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f9813d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    public AudioAttributesCompat() {
    }

    static int a(boolean z4, int i5, int i6) {
        if ((i5 & 1) == 1) {
            return z4 ? 1 : 7;
        }
        if ((i5 & 4) == 4) {
            return z4 ? 0 : 6;
        }
        switch (i6) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z4 ? 0 : 8;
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
                if (!z4) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i6 + " in audio attributes");
        }
    }

    static String b(int i5) {
        switch (i5) {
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
                return "unknown usage " + i5;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    public static AudioAttributesCompat c(Object obj) {
        if (f9812c) {
            return null;
        }
        return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f9814a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f9814a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f9814a);
    }

    public int hashCode() {
        return this.f9814a.hashCode();
    }

    public String toString() {
        return this.f9814a.toString();
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f9814a = audioAttributesImpl;
    }
}
