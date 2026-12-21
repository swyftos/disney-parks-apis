package I1;

import M0.G;
import M0.v;
import androidx.media3.common.ParserException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttParserUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f2720a = Pattern.compile("^NOTE([ \t].*)?$");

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
        long j10 = 0;
        for (String str2 : G.a1(strArrB1[0], ":")) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrB1.length == 2) {
            j11 += Long.parseLong(strArrB1[1]);
        }
        return j11 * 1000;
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
