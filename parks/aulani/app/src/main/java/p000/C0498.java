package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.internal.util.HexUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόόϕϕόϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0498 extends C0529 {

    /* JADX INFO: renamed from: Љ0409040904090409ЉЉ, reason: contains not printable characters */
    public static int f23270409040904090409 = 0;

    /* JADX INFO: renamed from: Љ04090409Љ0409ЉЉ, reason: contains not printable characters */
    public static int f2328040904090409 = 78;

    /* JADX INFO: renamed from: Љ0409Љ04090409ЉЉ, reason: contains not printable characters */
    public static int f2329040904090409 = 2;

    /* JADX INFO: renamed from: ЉЉЉ04090409ЉЉ, reason: contains not printable characters */
    public static int f233004090409 = 1;

    /* JADX INFO: renamed from: ю044Eю044E044E044E044E, reason: contains not printable characters */
    public static final String f2331044E044E044E044E044E;

    /* JADX INFO: renamed from: юю044E044E044E044E044E, reason: contains not printable characters */
    public static final C0499 f2332044E044E044E044E044E;

    /* JADX INFO: renamed from: О041EООООО, reason: contains not printable characters */
    private final SharedPreferences f2333041E;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόόϕϕόϕ$όϕόϕϕόϕ, reason: contains not printable characters */
    public static final class C0499 {
        private C0499() {
        }

        public /* synthetic */ C0499(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = f2328040904090409;
        if (((f233004090409 + i) * i) % f2329040904090409 != f23270409040904090409) {
            f2328040904090409 = m1910040904090409();
            f23270409040904090409 = 30;
        }
        f2331044E044E044E044E044E = C0441.m1559040F040F040F("\"wt\u001fGsP)\u0013\u0002}0\btW\u0004DL\nv-", (char) (C0421.m1523046D046D046D046D() ^ (-2116079636)), (char) (C0419.m1520046D046D046D() ^ 402053598));
        C0499 c0499 = new C0499(null);
        int i2 = f2328040904090409;
        if ((i2 * (f233004090409 + i2)) % f2329040904090409 != 0) {
            f2328040904090409 = m1910040904090409();
            f233004090409 = 28;
        }
        f2332044E044E044E044E044E = c0499;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0498(Context context, SharedPreferences sharedPreferences) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("q~~\u0006w\f\t", (char) (C0418.m1516046D046D046D() ^ 1672317625), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        Intrinsics.checkParameterIsNotNull(sharedPreferences, C0441.m1557040F040F040F040F("T\b&\b-\u0004=\u000e|\u0015ri-c\u0013\u0015-", (char) (C0421.m1523046D046D046D046D() ^ (-2116079622)), (char) (C0419.m1520046D046D046D() ^ 402053432), (char) (C0420.m1522046D046D() ^ 831682819)));
        this.f2333041E = sharedPreferences;
    }

    /* JADX INFO: renamed from: ЉЉ040904090409ЉЉ, reason: contains not printable characters */
    public static int m1910040904090409() {
        return 69;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.C0529
    /* JADX INFO: renamed from: з0437зззз0437, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public byte[] mo191204680468() throws ApiException {
        int i = f2328040904090409;
        if ((i * (f233004090409 + i)) % f2329040904090409 != 0) {
            f2328040904090409 = m1910040904090409();
            f23270409040904090409 = m1910040904090409();
        }
        String string = this.f2333041E.getString(C0441.m1559040F040F040F("\u0012\fy\b\u0007~\u0003z\u0012|u\t\u000esuwo\tmui", (char) (C0421.m1523046D046D046D046D() ^ (-2116079776)), (char) (C0420.m1522046D046D() ^ 831682823)), null);
        if (string != null) {
            byte[] bytes = HexUtils.toBytes(string);
            Intrinsics.checkExpressionValueIsNotNull(bytes, C0441.m1557040F040F040F040F("Tr\u0007d\u0005z~\u0007B\n\u0006Y\u0012\u000e\u007f\u000fD\u0012\u0007\t\u0014J", (char) (C0421.m1523046D046D046D046D() ^ (-2116079656)), (char) (C0418.m1516046D046D046D() ^ 1672317510), (char) (C0420.m1522046D046D() ^ 831682820)));
            return bytes;
        }
        byte[] bArrM206004680468 = m206004680468();
        boolean zCommit = this.f2333041E.edit().putString(C0441.m1559040F040F040F("VP>LKCG?VA:MR8:<4M2:.", (char) (C0420.m1522046D046D() ^ 831682817), (char) (831682823 ^ C0420.m1522046D046D())), HexUtils.toHex(bArrM206004680468)).commit();
        int iM1910040904090409 = m1910040904090409();
        if ((iM1910040904090409 * (f233004090409 + iM1910040904090409)) % f2329040904090409 != 0) {
            f2328040904090409 = 13;
            f23270409040904090409 = 8;
        }
        if (!zCommit) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED);
        }
        Intrinsics.checkExpressionValueIsNotNull(bArrM206004680468, C0441.m1557040F040F040F040F("5@.38/7<", (char) (C0418.m1516046D046D046D() ^ 1672317499), (char) (C0418.m1516046D046D046D() ^ 1672317672), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return bArrM206004680468;
    }
}
