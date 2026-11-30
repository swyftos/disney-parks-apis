package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕϕϕϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0548 implements InterfaceC0255 {

    /* JADX INFO: renamed from: Є04040404Є0404ЄЄ, reason: contains not printable characters */
    public static int f2576040404040404 = 91;

    /* JADX INFO: renamed from: Є0404ЄЄ0404ЄЄ, reason: contains not printable characters */
    public static int f257704040404 = 1;

    /* JADX INFO: renamed from: ЄЄ0404Є0404ЄЄ, reason: contains not printable characters */
    public static int f257804040404 = 2;

    /* JADX INFO: renamed from: ЄЄЄЄ0404ЄЄ, reason: contains not printable characters */
    public static int f25790404 = 0;

    /* JADX INFO: renamed from: ю044E044E044Eю044Eю, reason: contains not printable characters */
    public static final String f2580044E044E044E044E;

    /* JADX INFO: renamed from: ю044Eю044Eю044Eю, reason: contains not printable characters */
    public static final String f2581044E044E044E = C0441.m1557040F040F040F040F("n`bjw|eeUl", (char) (C0420.m1522046D046D() ^ 831682824), (char) (C0418.m1516046D046D046D() ^ 1672317641), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)));

    /* JADX INFO: renamed from: ю044Eюю044E044Eю, reason: contains not printable characters */
    public static final C0549 f2582044E044E044E;

    /* JADX INFO: renamed from: юю044E044Eю044Eю, reason: contains not printable characters */
    public static final String f2583044E044E044E;

    /* JADX INFO: renamed from: юююю044E044Eю, reason: contains not printable characters */
    private static final int f2584044E044E;

    /* JADX INFO: renamed from: ю044E044Eю044E044Eю, reason: contains not printable characters */
    private final SharedPreferences f2585044E044E044E044E;

    /* JADX INFO: renamed from: юю044Eю044E044Eю, reason: contains not printable characters */
    private final Logger f2586044E044E044E;

    /* JADX INFO: renamed from: ююю044E044E044Eю, reason: contains not printable characters */
    private final Context f2587044E044E044E;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕϕϕϕό$όόόόόόϕ, reason: contains not printable characters */
    public static final class C0549 {

        /* JADX INFO: renamed from: Є0404Є04040404ЄЄ, reason: contains not printable characters */
        public static int f2588040404040404 = 48;

        /* JADX INFO: renamed from: ЄЄ040404040404ЄЄ, reason: contains not printable characters */
        public static int f2589040404040404 = 0;

        /* JADX INFO: renamed from: ЄЄЄЄЄ0404Є, reason: contains not printable characters */
        public static int f25900404 = 2;

        private C0549() {
        }

        public /* synthetic */ C0549(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: Є0404040404040404ЄЄ, reason: contains not printable characters */
        public static int m21400404040404040404() {
            return 1;
        }

        /* JADX INFO: renamed from: Є0404ЄЄЄ0404Є, reason: contains not printable characters */
        public static int m214104040404() {
            return 91;
        }

        /* JADX INFO: renamed from: ѨѨѨ04680468Ѩ0468, reason: contains not printable characters */
        public final int m2142046804680468() {
            int iM21380468046804680468 = C0548.m21380468046804680468();
            if (((f2588040404040404 + m21400404040404040404()) * f2588040404040404) % f25900404 != f2589040404040404) {
                f2588040404040404 = m214104040404();
                f2589040404040404 = m214104040404();
            }
            return iM21380468046804680468;
        }
    }

    static {
        int iM1522046D046D = C0420.m1522046D046D() ^ 831683063;
        if (((m2136040404040404() + f257704040404) * m2136040404040404()) % f257804040404 != f25790404) {
            f25790404 = 78;
        }
        f2583044E044E044E = C0441.m1557040F040F040F040F("t_\u0019A5yod\u000b\u0010\u0013estg", (char) iM1522046D046D, (char) (C0420.m1522046D046D() ^ 831682916), (char) (C0420.m1522046D046D() ^ 831682821));
        f2580044E044E044E044E = C0441.m1559040F040F040F("x{\t_x\fR|xo\u0001", (char) (C0420.m1522046D046D() ^ 831682920), (char) (C0419.m1520046D046D046D() ^ 402053596));
        f2582044E044E044E = new C0549(null);
        f2584044E044E = 32767;
    }

    public C0548(Context context) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("\u0003\\_\f\u000fvD", (char) (C0419.m1520046D046D046D() ^ 402053492), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        this.f2587044E044E044E = context;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0548.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2586044E044E044E = logger;
        SharedPreferences sharedPreferences = context.getSharedPreferences(C0441.m1557040F040F040F040F("OJ@M\u0005J;", (char) (C0418.m1516046D046D046D() ^ 1672317654), (char) (C0420.m1522046D046D() ^ 831683006), (char) (C0418.m1516046D046D046D() ^ 1672317493)), 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, C0441.m1559040F040F040F("GRPUEWR\u000bC@N,@8H:8#D664@2Ỵ\u001e\u000ftg\n538(:5m\f\r\u0001\u0001\u001a\n\u000b\u0001\rv\tx[", (char) (C0420.m1522046D046D() ^ 831682910), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        this.f2585044E044E044E044E = sharedPreferences;
    }

    /* JADX INFO: renamed from: Є040404040404ЄЄЄ, reason: contains not printable characters */
    public static int m2136040404040404() {
        return 12;
    }

    /* JADX INFO: renamed from: ЄЄЄ04040404ЄЄ, reason: contains not printable characters */
    public static int m213704040404() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѩ0468Ѩ04680468Ѩ0468, reason: contains not printable characters */
    public static final /* synthetic */ int m21380468046804680468() {
        int i = f2584044E044E;
        int iM2136040404040404 = m2136040404040404();
        if ((iM2136040404040404 * (f257704040404 + iM2136040404040404)) % f257804040404 != 0) {
            f25790404 = m2136040404040404();
        }
        return i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() throws ApiException {
        if (this.f2585044E044E044E044E.getString(C0441.m1559040F040F040F("\u001bPC\u001bvWcz4\u000f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079855)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), null) == null || this.f2585044E044E044E044E.getString(C0441.m1557040F040F040F040F("Ww0\"Frd*1C\u0002", (char) (C0419.m1520046D046D046D() ^ 402053458), (char) (C0418.m1516046D046D046D() ^ 1672317648), (char) (C0419.m1520046D046D046D() ^ 402053597)), null) != null) {
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        AbstractC0513 abstractC0513M21390468046804680468 = m21390468046804680468();
        String string = this.f2585044E044E044E044E.getString(C0441.m1557040F040F040F040F("g%f\u001af'_\u001bJ\r", (char) (C0420.m1522046D046D() ^ 831682817), (char) (C0420.m1522046D046D() ^ 831683003), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))), null);
        String string2 = this.f2585044E044E044E044E.getString(C0441.m1559040F040F040F("@DHBQXSUGP2TTJM", (char) (C0420.m1522046D046D() ^ 831682905), (char) (C0419.m1520046D046D046D() ^ 402053593)), null);
        C0508.EnumC0509 enumC0509 = C0508.EnumC0509.f2372044E044E;
        byte[] bArrMo202904370437 = abstractC0513M21390468046804680468.mo202904370437(new C0508(string, enumC0509, string2, enumC0509, null));
        int length = bArrMo202904370437.length;
        int i = f2584044E044E;
        if (length >= i) {
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        int i2 = f2576040404040404;
        if (((f257704040404 + i2) * i2) % f257804040404 != m213704040404()) {
            f2576040404040404 = m2136040404040404();
            f25790404 = 26;
        }
        Integer.valueOf(bArrMo202904370437.length);
        Integer.valueOf(i);
        Intrinsics.checkExpressionValueIsNotNull(bArrMo202904370437, C0441.m1557040F040F040F040F("\f\u0007z\u0002\u0006\\~\u0001x\u0006\u000b\u0004\u0004sz", (char) (C0419.m1520046D046D046D() ^ 402053589), (char) (C0419.m1520046D046D046D() ^ 402053491), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        byte[] bArrCopyOf = Arrays.copyOf(bArrMo202904370437, i);
        Intrinsics.checkExpressionValueIsNotNull(bArrCopyOf, C0441.m1559040F040F040F("\u001f\u0017-\u0019f//%)k\u007f23#<7r)68B\u00191sA68C|qA9L)@R>\u0003", (char) (C0421.m1523046D046D046D046D() ^ (-2116079722)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        C0508 c0508Mo2027043704370437 = abstractC0513M21390468046804680468.mo2027043704370437(bArrCopyOf, null);
        SharedPreferences.Editor editorEdit = this.f2585044E044E044E044E.edit();
        Intrinsics.checkExpressionValueIsNotNull(c0508Mo2027043704370437, C0441.m1557040F040F040F040F("2!\u0015'-'*", (char) (C0420.m1522046D046D() ^ 831682994), (char) (C0421.m1523046D046D046D046D() ^ (-2116079781)), (char) (C0420.m1522046D046D() ^ 831682822)));
        editorEdit.putString(C0441.m1559040F040F040F("~\u0003\u0007\u0001\u0010\u0017\u0012\u0014\u0006\u000f", (char) (C0418.m1516046D046D046D() ^ 1672317619), (char) (C0418.m1516046D046D046D() ^ 1672317501)), c0508Mo2027043704370437.m19420468046804680468());
        editorEdit.putString(C0441.m1557040F040F040F040F("fc'\\\u0013DP\u0004.#\u000etkX!", (char) (C0418.m1516046D046D046D() ^ 1672317642), (char) (C0420.m1522046D046D() ^ 831683029), (char) (C0419.m1520046D046D046D() ^ 402053598)), c0508Mo2027043704370437.m194104680468046804680468());
        return editorEdit.commit() ? InterfaceC0255.EnumC0256.f856043B043B : InterfaceC0255.EnumC0256.f854043B043B043B;
    }

    /* JADX INFO: renamed from: ѨѨ046804680468Ѩ0468, reason: contains not printable characters */
    public final AbstractC0513 m21390468046804680468() {
        int i = f2576040404040404;
        if (((f257704040404 + i) * i) % f257804040404 != f25790404) {
            f2576040404040404 = 2;
            f25790404 = m2136040404040404();
        }
        return new C0526(new C0529(this.f2587044E044E044E));
    }
}
