package mf0;

import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class t {
    public static boolean a(long j) {
        if (j == 1) {
            return true;
        }
        return j != 0 && ThreadLocalRandom.current().nextLong(j) == 0;
    }
}
