package androidx.media3.exoplayer.rtsp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        return t0.G("npt=%.3f-", new Object[]{Double.valueOf(j / 1000.0d)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static z d(String str) throws x5.w {
        long j;
        Matcher matcher = d.matcher(str);
        u.a(matcher.matches(), str);
        String strGroup = matcher.group(1);
        u.a(strGroup != null, str);
        long j2 = ((String) t0.i(strGroup)).equals("now") ? 0L : (long) (Float.parseFloat(strGroup) * 1000.0f);
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j = (long) (Float.parseFloat(strGroup2) * 1000.0f);
                u.a(j >= j2, str);
            } catch (NumberFormatException e) {
                throw x5.w.c(strGroup2, e);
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
