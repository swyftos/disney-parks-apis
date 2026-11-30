package androidx.media3.exoplayer.rtsp;

import h6.q0;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class z {
    public static final z c = new z(0, -9223372036854775807L);
    private static final Pattern d = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");
    public final long a;
    public final long b;

    private z(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static String b(long j) {
        return q0.G("npt=%.3f-", Double.valueOf(j / 1000.0d));
    }

    public static z d(String str) throws e6.w {
        long j;
        Matcher matcher = d.matcher(str);
        u.a(matcher.matches(), str);
        String strGroup = matcher.group(1);
        u.a(strGroup != null, str);
        long j2 = ((String) q0.i(strGroup)).equals("now") ? 0L : (long) (Float.parseFloat(strGroup) * 1000.0f);
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j = (long) (Float.parseFloat(strGroup2) * 1000.0f);
                u.a(j >= j2, str);
            } catch (NumberFormatException e) {
                throw e6.w.c(strGroup2, e);
            }
        } else {
            j = -9223372036854775807L;
        }
        return new z(j2, j);
    }

    public long a() {
        return this.b - this.a;
    }

    public boolean c() {
        return this.b == -9223372036854775807L;
    }
}
