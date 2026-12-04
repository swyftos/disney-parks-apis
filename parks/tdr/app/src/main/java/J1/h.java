package J1;

import N0.G;
import N0.v;
import androidx.media3.common.ParserException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttParserUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f1417a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(v vVar) {
        String strS = vVar.s();
        return strS != null && strS.startsWith("WEBVTT");
    }

    public static float b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) throws NumberFormatException {
        String[] strArrB1 = G.b1(str, "\\.");
        long j5 = 0;
        for (String str2 : G.a1(strArrB1[0], ":")) {
            j5 = (j5 * 60) + Long.parseLong(str2);
        }
        long j6 = j5 * 1000;
        if (strArrB1.length == 2) {
            j6 += Long.parseLong(strArrB1[1]);
        }
        return j6 * 1000;
    }

    public static void d(v vVar) throws ParserException {
        int iF = vVar.f();
        if (a(vVar)) {
            return;
        }
        vVar.U(iF);
        throw ParserException.a("Expected WEBVTT. Got " + vVar.s(), null);
    }
}
