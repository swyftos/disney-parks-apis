package p000;

import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕόόϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0540 {

    /* JADX INFO: renamed from: Љ0409Љ0409Љ04090409, reason: contains not printable characters */
    public static int f25340409040904090409 = 1;

    /* JADX INFO: renamed from: Љ0409ЉЉ040904090409, reason: contains not printable characters */
    public static int f25350409040904090409 = 2;

    /* JADX INFO: renamed from: ЉЉЉ0409Љ04090409, reason: contains not printable characters */
    public static int f2536040904090409 = 12;

    /* JADX INFO: renamed from: ЉЉЉЉ040904090409, reason: contains not printable characters */
    public static int f2537040904090409;

    /* JADX INFO: renamed from: ОООО041E041EО, reason: contains not printable characters */
    private static final Logger f2538041E041E;

    static {
        int i = f2536040904090409;
        if (((f25340409040904090409 + i) * i) % f25350409040904090409 != f2537040904090409) {
            f2536040904090409 = m209904090409040904090409();
            f2537040904090409 = m209904090409040904090409();
        }
        f2538041E041E = LoggerFactory.getLogger((Class<?>) C0540.class);
    }

    private C0540() {
    }

    /* JADX INFO: renamed from: Љ040904090409Љ04090409, reason: contains not printable characters */
    public static int m209904090409040904090409() {
        return 38;
    }

    /* JADX INFO: renamed from: ЉЉ04090409Љ04090409, reason: contains not printable characters */
    public static int m21000409040904090409() {
        return 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: з04370437з043704370437, reason: contains not printable characters */
    public static boolean m210104370437043704370437(AbstractC0513 abstractC0513, AbstractC0513 abstractC0514, SharedPreferences sharedPreferences) throws ApiException {
        abstractC0513.getClass().getSimpleName();
        abstractC0514.getClass().getSimpleName();
        String string = sharedPreferences.getString(C0441.m1559040F040F040F("H\u001f\t>6\u0006g@jTN", (char) (C0419.m1520046D046D046D() ^ 402053565), (char) (C0420.m1522046D046D() ^ 831682821)), null);
        C0508 c0508M19700468046804680468 = abstractC0514.m19700468046804680468(abstractC0513.m1971046804680468(new C0508(sharedPreferences.getString(C0441.m1557040F040F040F040F(",\u001e\u0017\n\u000e\u0016\u0006\u0001hb^", (char) (C0420.m1522046D046D() ^ 831683012), (char) (C0419.m1520046D046D046D() ^ 402053548), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))), null), C0508.EnumC0509.f2370044E044E044E, sharedPreferences.getString(C0441.m1559040F040F040F("_ac[hmffV]=][OP]", (char) (C0418.m1516046D046D046D() ^ 1672317618), (char) (C0419.m1520046D046D046D() ^ 402053596)), null), C0508.EnumC0509.f2370044E044E044E, string)), string);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(C0441.m1557040F040F040F040F("ceg_lqjjZaf", (char) (C0420.m1522046D046D() ^ 831682968), (char) (C0419.m1520046D046D046D() ^ 402053581), (char) (C0420.m1522046D046D() ^ 831682817)), c0508M19700468046804680468.m1948046804680468(C0508.EnumC0509.f2370044E044E044E));
        editorEdit.putString(C0441.m1559040F040F040F("IKMERWPP@G'GE9:G", (char) (C0418.m1516046D046D046D() ^ 1672317608), (char) (C0419.m1520046D046D046D() ^ 402053596)), c0508M19700468046804680468.m19490468(C0508.EnumC0509.f2370044E044E044E));
        editorEdit.putString(C0441.m1557040F040F040F040F("\u0016\u001b*\u0003\u001e3{(&\u001f2", (char) (C0420.m1522046D046D() ^ 831682886), (char) (C0420.m1522046D046D() ^ 831682961), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), c0508M19700468046804680468.m194504680468());
        String string2 = sharedPreferences.getString(C0441.m1557040F040F040F040F(";7'78282\u00172G", (char) (C0418.m1516046D046D046D() ^ 1672317478), (char) (C0419.m1520046D046D046D() ^ 402053525), (char) (C0419.m1520046D046D046D() ^ 402053599)), null);
        if (string2 != null) {
            String string3 = sharedPreferences.getString(C0441.m1559040F040F040F(")%\u0015%& & \u0005 5\u000b--#&", (char) (C0419.m1520046D046D046D() ^ 402053610), (char) (C0420.m1522046D046D() ^ 831682818)), null);
            C0508.EnumC0509 enumC0509 = C0508.EnumC0509.f2372044E044E;
            C0508 c0508 = new C0508(string2, enumC0509, string3, enumC0509, string);
            int i = f2536040904090409;
            if ((i * (f25340409040904090409 + i)) % m21000409040904090409() != 0) {
                f2536040904090409 = m209904090409040904090409();
                f25340409040904090409 = 12;
            }
            C0508 c0508Mo2027043704370437 = abstractC0514.mo2027043704370437(abstractC0513.m1972046804680468(c0508), string);
            editorEdit.putString(C0441.m1559040F040F040F("\u001e\u0018\u0006\u0014\u0013\u000b\u000f\u0007i\u0003\u0016", (char) (C0419.m1520046D046D046D() ^ 402053404), (char) (C0419.m1520046D046D046D() ^ 402053599)), c0508Mo2027043704370437.m19420468046804680468());
            editorEdit.putString(C0441.m1557040F040F040F040F("eOo%=A4jj\u0019qb\u000eF\u0011/", (char) (C0418.m1516046D046D046D() ^ 1672317628), (char) (C0420.m1522046D046D() ^ 831682879), (char) (C0418.m1516046D046D046D() ^ 1672317489)), c0508Mo2027043704370437.m194104680468046804680468());
        }
        boolean zCommit = editorEdit.commit();
        abstractC0513.mo2026043704370437();
        return zCommit;
    }
}
