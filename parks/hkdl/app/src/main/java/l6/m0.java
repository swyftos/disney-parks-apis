package l6;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m0 {
    private static long a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    public static Pair<Long, Long> b(m mVar) {
        Map<String, String> mapD = mVar.d();
        if (mapD == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(mapD, "LicenseDurationRemaining")), Long.valueOf(a(mapD, "PlaybackDurationRemaining")));
    }
}
