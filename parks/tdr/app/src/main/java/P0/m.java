package P0;

import N0.C0574a;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f3698a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f3699b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    public static String a(long j5, long j6) {
        if (j5 == 0 && j6 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j5);
        sb.append("-");
        if (j6 != -1) {
            sb.append((j5 + j6) - 1);
        }
        return sb.toString();
    }

    public static long b(String str, String str2) {
        long j5;
        if (TextUtils.isEmpty(str)) {
            j5 = -1;
        } else {
            try {
                j5 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                N0.m.c("HttpUtil", "Unexpected Content-Length [" + str + "]");
                j5 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j5;
        }
        Matcher matcher = f3698a.matcher(str2);
        if (!matcher.matches()) {
            return j5;
        }
        try {
            long j6 = (Long.parseLong((String) C0574a.e(matcher.group(2))) - Long.parseLong((String) C0574a.e(matcher.group(1)))) + 1;
            if (j5 < 0) {
                return j6;
            }
            if (j5 == j6) {
                return j5;
            }
            N0.m.h("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j5, j6);
        } catch (NumberFormatException unused2) {
            N0.m.c("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j5;
        }
    }

    public static long c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f3699b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) C0574a.e(matcher.group(1)));
        }
        return -1L;
    }
}
