package p8;

import e6.w;
import h6.c0;
import h6.q0;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h {
    private static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(c0 c0Var) {
        String strB;
        while (true) {
            String strB2 = c0Var.B();
            if (strB2 == null) {
                return null;
            }
            if (a.matcher(strB2).matches()) {
                do {
                    strB = c0Var.B();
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

    public static boolean b(c0 c0Var) {
        String strB = c0Var.B();
        return strB != null && strB.startsWith("WEBVTT");
    }

    public static float c(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] strArrT1 = q0.t1(str, "\\.");
        long j = 0;
        for (String str2 : q0.s1(strArrT1[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrT1.length == 2) {
            String strTrim = strArrT1[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: " + strTrim);
            }
            j2 += Long.parseLong(strTrim);
        }
        return j2 * 1000;
    }

    public static void e(c0 c0Var) throws w {
        int iG = c0Var.g();
        if (b(c0Var)) {
            return;
        }
        c0Var.f0(iG);
        throw w.a("Expected WEBVTT. Got " + c0Var.B(), null);
    }
}
