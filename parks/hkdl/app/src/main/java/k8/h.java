package k8;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import x5.w;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h {
    private static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(e0 e0Var) {
        String strB;
        while (true) {
            String strB2 = e0Var.B();
            if (strB2 == null) {
                return null;
            }
            if (a.matcher(strB2).matches()) {
                do {
                    strB = e0Var.B();
                    if (strB == null) {
                        break;
                    }
                } while (!strB.isEmpty());
            } else {
                Matcher matcher = e.a.matcher(strB2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(e0 e0Var) {
        String strB = e0Var.B();
        return strB != null && strB.startsWith("WEBVTT");
    }

    public static float c(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] strArrW1 = t0.w1(str, "\\.");
        long j = 0;
        for (String str2 : t0.v1(strArrW1[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrW1.length == 2) {
            String strTrim = strArrW1[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: " + strTrim);
            }
            j2 += Long.parseLong(strTrim);
        }
        return j2 * 1000;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static void e(e0 e0Var) throws w {
        int iG = e0Var.g();
        if (b(e0Var)) {
            return;
        }
        e0Var.f0(iG);
        throw w.a("Expected WEBVTT. Got " + e0Var.B(), (Throwable) null);
    }
}
