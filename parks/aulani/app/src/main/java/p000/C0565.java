package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖχχχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0565 implements InterfaceC0255 {

    /* JADX INFO: renamed from: Ж0416Ж0416041604160416, reason: contains not printable characters */
    private static final Logger f262004160416041604160416;

    /* JADX INFO: renamed from: ЖЖ04160416041604160416, reason: contains not printable characters */
    public static final String f262104160416041604160416 = C0441.m1557040F040F040F040F("?I?\\NQEGaDPNGZg\\OZ_", (char) (C0420.m1522046D046D() ^ 831682922), (char) (C0421.m1523046D046D046D046D() ^ (-2116079787)), (char) (C0419.m1520046D046D046D() ^ 402053599));

    /* JADX INFO: renamed from: п043Fппппп, reason: contains not printable characters */
    public static final C0566 f2622043F = new C0566(null);

    /* JADX INFO: renamed from: п043F043Fпппп, reason: contains not printable characters */
    private final InterfaceC0305 f2623043F043F;

    /* JADX INFO: renamed from: пп043Fпппп, reason: contains not printable characters */
    private final Context f2624043F;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖχχχϖ$ϖϖχχχχϖ, reason: contains not printable characters */
    public static final class C0566 {
        private C0566() {
        }

        public /* synthetic */ C0566(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0566.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        f262004160416041604160416 = logger;
    }

    public C0565(Context context, InterfaceC0305 interfaceC0305) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("\u001fXG0rJt", (char) (C0421.m1523046D046D046D046D() ^ (-2116079865)), (char) (C0420.m1522046D046D() ^ 831682824)));
        Intrinsics.checkParameterIsNotNull(interfaceC0305, C0441.m1559040F040F040F("(\u0014\u000f5qmcf~64a", (char) (C0419.m1520046D046D046D() ^ 402053529), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        this.f2624043F = context;
        this.f2623043F043F = interfaceC0305;
    }

    /* JADX INFO: renamed from: Њ040AЊЊ040AЊЊ, reason: contains not printable characters */
    private final boolean m2185040A040A(SharedPreferences sharedPreferences) {
        return (sharedPreferences.getString(C0441.m1557040F040F040F040F("BCBCPOZNHC<D", (char) (C0421.m1523046D046D046D046D() ^ (-2116079747)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079619)), (char) (C0420.m1522046D046D() ^ 831682817)), null) == null && sharedPreferences.getString(C0441.m1559040F040F040F("p8\\y\u0007^6\"Qr\u0004\u001bM^\u000fa-\u0018", (char) (C0419.m1520046D046D046D() ^ 402053464), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), null) == null && sharedPreferences.getString(C0441.m1559040F040F040F("qezzFnyk\u007f{}{nv\u007f", (char) (C0418.m1516046D046D046D() ^ 1672317518), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), null) == null) ? false : true;
    }

    /* JADX INFO: renamed from: ЊЊ040A040AЊЊЊ, reason: contains not printable characters */
    private final SharedPreferences m2186040A040A(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(C0441.m1557040F040F040F040F("\u0005\u0006w}\u007fw\\u\t\u0002]~zznz{ojw", (char) (C0420.m1522046D046D() ^ 831683060), (char) (C0420.m1522046D046D() ^ 831682829), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))), 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, C0441.m1559040F040F040F("\"-/4 21i\u001e\u001b-\u000b\u001b\u0013'\u0019\u0013}#\u0015\u0011\u000f\u001f\u0011\u20cbj{SBd\u0014\u0012\u0013\u0003\u0019\u0014Hfk_[thi[gUgS6", (char) (C0418.m1516046D046D046D() ^ 1672317577), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: ЊЊ040AЊ040AЊЊ, reason: contains not printable characters */
    private final void m2187040A040A(String str, SharedPreferences sharedPreferences, SharedPreferences.Editor editor, SharedPreferences.Editor editor2) {
        String string = sharedPreferences.getString(str, null);
        if (string != null) {
            editor2.putString(str, string);
            editor.remove(str);
        }
    }

    /* JADX INFO: renamed from: ЊЊЊЊ040AЊЊ, reason: contains not printable characters */
    private final InterfaceC0255.EnumC0256 m2188040A() {
        SharedPreferences sharedPreferencesM2186040A040A = m2186040A040A(this.f2624043F);
        if (m2185040A040A(sharedPreferencesM2186040A040A)) {
            try {
                SharedPreferences.Editor editorEdit = m2189040A040A(this.f2624043F).edit();
                SharedPreferences.Editor editorEdit2 = sharedPreferencesM2186040A040A.edit();
                String strM1559040F040F040F = C0441.m1559040F040F040F("+!46\f2;/;)=3::\u0010=35", (char) (C0419.m1520046D046D046D() ^ 402053572), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)));
                Intrinsics.checkExpressionValueIsNotNull(editorEdit2, C0441.m1559040F040F040F("\u001a\u001d\u0011\u0019\u001d\u0017}\u0019.)\u0007*(* .1'$3\u00114(**8,6,/>\u001117C?C", (char) (C0418.m1516046D046D046D() ^ 1672317464), (char) (C0420.m1522046D046D() ^ 831682818)));
                Intrinsics.checkExpressionValueIsNotNull(editorEdit, C0441.m1557040F040F040F040F("@S56\u0019}\u0018v\u0014[\u001dKF\u0006\n~u\u000e\u0011|~f\r\u0003xbUZTyW\u001d E=c!]E\n", (char) (C0418.m1516046D046D046D() ^ 1672317677), (char) (C0421.m1523046D046D046D046D() ^ (-2116079734)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
                m2187040A040A(strM1559040F040F040F, sharedPreferencesM2186040A040A, editorEdit2, editorEdit);
                m2187040A040A(C0441.m1559040F040F040F("\u001acA1OCmfH\f\u0003i27'", (char) (C0419.m1520046D046D046D() ^ 402053622), (char) (C0419.m1520046D046D046D() ^ 402053598)), sharedPreferencesM2186040A040A, editorEdit2, editorEdit);
                m2187040A040A(C0441.m1559040F040F040F("opop}|\b{upiq", (char) (C0419.m1520046D046D046D() ^ 402053387), (char) (C0420.m1522046D046D() ^ 831682816)), sharedPreferencesM2186040A040A, editorEdit2, editorEdit);
                editorEdit.commit();
                editorEdit2.commit();
                return InterfaceC0255.EnumC0256.f856043B043B;
            } catch (Exception e) {
                if ((e instanceof GeneralSecurityException) || (e instanceof IOException)) {
                    this.f2623043F043F.mo1160047104710471(new C0313(e, C0313.EnumC0315.f1004043B043B));
                }
            }
        }
        return InterfaceC0255.EnumC0256.f855043B043B;
    }

    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() throws ApiException {
        return m2188040A();
    }

    /* JADX INFO: renamed from: Њ040AЊ040AЊЊЊ, reason: contains not printable characters */
    public final SharedPreferences m2189040A040A(Context context) throws GeneralSecurityException, IOException {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("\u000b\u0018\u0018\u001f\u0011%\"", (char) (C0419.m1520046D046D046D() ^ 402053590), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        SharedPreferences sharedPreferencesM21980445044504450445 = C0571.m21980445044504450445(context, C0441.m1557040F040F040F040F("Ne|7Jl}!Xj\u00183M\u007f*@Pj\u0011", (char) (C0419.m1520046D046D046D() ^ 402053459), (char) (C0420.m1522046D046D() ^ 831682975), (char) (C0420.m1522046D046D() ^ 831682823)), C0441.m1557040F040F040F040F("9#\u001f\u000b\u0017tcb\u007f_ELR86(3\u0010\u0011\b^pj", (char) (C0421.m1523046D046D046D046D() ^ (-2116079722)), (char) (C0420.m1522046D046D() ^ 831682936), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferencesM21980445044504450445, C0441.m1559040F040F040F("!K/\u0017OEJr2,;\u0010=#]/dy/>\u0002/CU켵gb'a\u0015FWy\"\r<`\u0006\b\u0007\u001cFikTpK\u001c\u001f)", (char) (C0419.m1520046D046D046D() ^ 402053566), (char) (C0420.m1522046D046D() ^ 831682824)));
        return sharedPreferencesM21980445044504450445;
    }
}
