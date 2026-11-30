package hk0;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ym {
    public static final List a = CollectionsKt.listOf((Object[]) new Integer[]{48000, 44100, 32000, 22050, 16000, 8000});
    public static final List b = CollectionsKt.listOf((Object[]) new Integer[]{16, 12});
    public static final List c = CollectionsKt.listOf((Object[]) new Integer[]{2, 3});
    public static final ym d = new ym();

    public ym() {
        if (!a.contains(44100)) {
            throw new IllegalArgumentException("Unsupported sample rate 44100");
        }
        if (!b.contains(16)) {
            throw new IllegalArgumentException("Unsupported channel config 16");
        }
        if (!c.contains(2)) {
            throw new IllegalArgumentException("Unsupported audio format 2");
        }
    }

    public final long a(int i) {
        return (((long) i) * 1000000) / ((long) 88200);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ym);
    }

    public final int hashCode() {
        return Integer.hashCode(2) + ((Integer.hashCode(16) + (Integer.hashCode(44100) * 31)) * 31);
    }

    public final String toString() {
        return "AudioRecorderConfiguration(sampleRateInHz=44100, channelConfig=16, audioFormat=2)";
    }
}
