package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import java.io.IOException;
import java.security.GeneralSecurityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕϕϕόϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0547 {

    /* JADX INFO: renamed from: Љ040904090409Љ0409Љ, reason: contains not printable characters */
    public static int f25700409040904090409 = 0;

    /* JADX INFO: renamed from: Љ0409ЉЉ04090409Љ, reason: contains not printable characters */
    public static int f2571040904090409 = 2;

    /* JADX INFO: renamed from: ЉЉ04090409Љ0409Љ, reason: contains not printable characters */
    public static int f2572040904090409 = 92;

    /* JADX INFO: renamed from: ЉЉЉЉ04090409Љ, reason: contains not printable characters */
    public static int f257304090409 = 1;

    /* JADX INFO: renamed from: ОООО041EОО, reason: contains not printable characters */
    private static final Logger f2574041E = LoggerFactory.getLogger((Class<?>) C0547.class);

    /* JADX INFO: renamed from: О041EОО041EОО, reason: contains not printable characters */
    private final Context f2575041E041E;

    static {
        int i = f2572040904090409;
        if (((f257304090409 + i) * i) % f2571040904090409 != f25700409040904090409) {
            f2572040904090409 = m2133040904090409();
            f25700409040904090409 = m2133040904090409();
        }
    }

    public C0547(Context context) {
        this.f2575041E041E = context;
    }

    /* JADX INFO: renamed from: ЉЉ0409Љ04090409Љ, reason: contains not printable characters */
    public static int m2133040904090409() {
        return 13;
    }

    /* JADX INFO: renamed from: з0437з0437зз0437, reason: contains not printable characters */
    public SecureElementConnection m2134043704370437(InterfaceC0305 interfaceC0305) throws Exception {
        int i = f2572040904090409;
        if (((f257304090409 + i) * i) % f2571040904090409 != f25700409040904090409) {
            f2572040904090409 = m2133040904090409();
            f25700409040904090409 = m2133040904090409();
        }
        SharedPreferences sharedPreferencesM2135043704370437 = m2135043704370437(this.f2575041E041E, interfaceC0305);
        C0498 c0498 = new C0498(this.f2575041E041E, sharedPreferencesM2135043704370437);
        return new C0505(new C0490(c0498), new C0533(sharedPreferencesM2135043704370437, interfaceC0305));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: зз04370437зз0437, reason: contains not printable characters */
    public SharedPreferences m2135043704370437(Context context, InterfaceC0305 interfaceC0305) throws Exception {
        try {
            try {
                try {
                    return C0571.m21980445044504450445(context, C0441.m1559040F040F040F("6@6FNFK==-C=OCC0SGIIWKUKN]6Qf/[YRe", (char) (C0421.m1523046D046D046D046D() ^ (-2116079647)), (char) (C0418.m1516046D046D046D() ^ 1672317501)), C0441.m1559040F040F040F("F|\"K\u001c&\u007f\u0017\u0011-$", (char) (C0419.m1520046D046D046D() ^ 402053386), (char) (C0419.m1520046D046D046D() ^ 402053598)));
                } catch (Exception e) {
                    throw e;
                }
            } catch (IOException | GeneralSecurityException e2) {
                if (interfaceC0305 != null) {
                    C0313 c0313 = new C0313(e2, C0313.EnumC0315.f1002043B043B043B);
                    int iM2133040904090409 = m2133040904090409();
                    if ((iM2133040904090409 * (f257304090409 + iM2133040904090409)) % f2571040904090409 != 0) {
                        f2572040904090409 = 33;
                        f25700409040904090409 = 23;
                    }
                    interfaceC0305.mo1160047104710471(c0313);
                }
                throw new ApiException(InternalErrorCode.INTERNAL_ERROR, e2);
            }
        } catch (Exception e3) {
            throw e3;
        }
    }
}
