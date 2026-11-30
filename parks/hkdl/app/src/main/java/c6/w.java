package c6;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f10974a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f10975b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    public static String a(long j6, long j7) {
        if (j6 == 0 && j7 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j6);
        sb.append("-");
        if (j7 != -1) {
            sb.append((j6 + j7) - 1);
        }
        return sb.toString();
    }

    public static long b(String str, String str2) {
        long j6;
        if (TextUtils.isEmpty(str)) {
            j6 = -1;
        } else {
            try {
                j6 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                z5.v.c("HttpUtil", "Unexpected Content-Length [" + str + "]");
                j6 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j6;
        }
        Matcher matcher = f10974a.matcher(str2);
        if (!matcher.matches()) {
            return j6;
        }
        try {
            long j7 = (Long.parseLong((String) com.google.common.base.p.s(matcher.group(2))) - Long.parseLong((String) com.google.common.base.p.s(matcher.group(1)))) + 1;
            if (j6 < 0) {
                return j7;
            }
            if (j6 == j7) {
                return j6;
            }
            z5.v.h("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j6, j7);
        } catch (NumberFormatException unused2) {
            z5.v.c("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j6;
        }
    }

    public static long c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f10975b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) com.google.common.base.p.s(matcher.group(1)));
        }
        return -1L;
    }
}
