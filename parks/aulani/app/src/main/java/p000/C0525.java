package p000;

import android.os.Process;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόϕϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0525 {

    /* JADX INFO: renamed from: Ї0407Ї0407ЇЇ0407, reason: contains not printable characters */
    public static int f2461040704070407 = 2;

    /* JADX INFO: renamed from: ЇЇ0407ЇЇЇ0407, reason: contains not printable characters */
    public static int f246204070407 = 17;

    /* JADX INFO: renamed from: ЇЇЇ0407ЇЇ0407, reason: contains not printable characters */
    public static int f246304070407 = 1;

    private C0525() {
    }

    /* JADX INFO: renamed from: Ї04070407ЇЇЇ0407, reason: contains not printable characters */
    public static int m2045040704070407() {
        return 0;
    }

    /* JADX INFO: renamed from: ЇЇ04070407ЇЇ0407, reason: contains not printable characters */
    public static int m2046040704070407() {
        return 33;
    }

    /* JADX INFO: renamed from: ѨѨ04680468Ѩ0468Ѩ, reason: contains not printable characters */
    public static void m2047046804680468() throws Throwable {
        int iMyPid = Process.myPid();
        int i = f246204070407;
        try {
            if (((f246304070407 + i) * i) % f2461040704070407 != ((Integer) Class.forName(C0441.m1557040F040F040F040F("ȃǳŢŢ\u008cߋØٛڹ˖ȒǯȦɍ\u05fb.ء؛֚Љд݇߀", (char) (C0419.m1520046D046D046D() ^ 402053382), (char) (C0421.m1523046D046D046D046D() ^ (-2116079867)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)))).getMethod(C0441.m1559040F040F040F("ΫRUPVNQLR\u03a2ΡΠGJEK", (char) (C0419.m1520046D046D046D() ^ 402053621), (char) (C0420.m1522046D046D() ^ 831682819)), new Class[0]).invoke(null, new Object[0])).intValue()) {
                f246204070407 = 97;
                try {
                    f246304070407 = ((Integer) Class.forName(C0441.m1559040F040F040F("̷̦̟̝̞̮̩̬̫̠̖̲̘̞̟\u0015ͅ͏͇͈͓͒͋", (char) (C0419.m1520046D046D046D() ^ 402053452), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)))).getMethod(C0441.m1559040F040F040F("̔̕:=8>694:̋̊03.4", (char) (C0418.m1516046D046D046D() ^ 1672317517), (char) (C0419.m1520046D046D046D() ^ 402053592)), new Class[0]).invoke(null, new Object[0])).intValue();
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            Process.killProcess(iMyPid);
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }
}
