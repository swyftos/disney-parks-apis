package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχχχχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0550 implements InterfaceC0255 {

    /* JADX INFO: renamed from: п043Fп043Fппп, reason: contains not printable characters */
    private final C0074 f2591043F043F;

    /* JADX INFO: renamed from: пп043F043Fппп, reason: contains not printable characters */
    private final List<ApplicationProperty> f2592043F043F;

    /* JADX INFO: renamed from: ппп043Fппп, reason: contains not printable characters */
    private final Context f2593043F;

    public C0550(Context context, C0074 c0074, List<? extends ApplicationProperty> list) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("jusxhzu", (char) (C0419.m1520046D046D046D() ^ 402053500), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        Intrinsics.checkParameterIsNotNull(c0074, C0441.m1557040F040F040F040F("\r3Mw\u001d9O\u0004\u001bBc^(F`\u00032T", (char) (C0421.m1523046D046D046D046D() ^ (-2116079866)), (char) (C0418.m1516046D046D046D() ^ 1672317652), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        Intrinsics.checkParameterIsNotNull(list, C0441.m1559040F040F040F("!1.+% \u001b/!($\u0007&$\"\u0018\"%\u0017\u0014\u001f", (char) (C0420.m1522046D046D() ^ 831683006), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        this.f2593043F = context;
        this.f2591043F043F = c0074;
        this.f2592043F043F = list;
    }

    /* JADX INFO: renamed from: Њ040A040AЊ040AЊЊ, reason: contains not printable characters */
    private final SharedPreferences m2143040A040A040A(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(C0441.m1559040F040F040F("UXLTXR9TYT2USUKYlb_n", (char) (C0418.m1516046D046D046D() ^ 1672317603), (char) (C0419.m1520046D046D046D() ^ 402053595)), 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, C0441.m1557040F040F040F040F("s\u0016X2)K\u001d<mi/\t\nH28Rg\u0006\u0005\u0005\u0017t,涹O\u0003V\u0002=8\u000ey4mu<\u0005S\u001e`ga!6\bRIom", (char) (C0418.m1516046D046D046D() ^ 1672317476), (char) (C0420.m1522046D046D() ^ 831682874), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: Њ040AЊ040A040AЊЊ, reason: contains not printable characters */
    private final boolean m2144040A040A040A(InterfaceC0583 interfaceC0583) {
        return interfaceC0583.mo22220445044504450445() != -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: ЊЊЊ040A040AЊЊ, reason: contains not printable characters */
    private final InterfaceC0255.EnumC0256 m2145040A040A(SharedPreferences sharedPreferences, InterfaceC0583 interfaceC0583) throws TypeCastException {
        EndpointInfo endpointInfoM5810401 = this.f2591043F043F.m5810401();
        InterfaceC0583 interfaceC0583M58304550455045504550455 = this.f2591043F043F.m58304550455045504550455();
        ApiConfiguration apiConfigurationM5840455045504550455 = this.f2591043F043F.m5840455045504550455();
        Object[] array = this.f2592043F043F.toArray(new ApplicationProperty[0]);
        if (array == null) {
            throw new TypeCastException(C0441.m1557040F040F040F040F("-\u001b/8b;\u0013\u001e\u001e_5\u0011T<V4\u0018e@@em527\u0006u9\u0002YtA)>\u0006\u0003zq(\u0006MBK \u0015+bPi>_D", (char) (C0420.m1522046D046D() ^ 831683039), (char) (C0419.m1520046D046D046D() ^ 402053524), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        }
        Map<EndpointApiProperty, String> mapM1209045504550455 = C0308.m1209045504550455(endpointInfoM5810401, interfaceC0583M58304550455045504550455, apiConfigurationM5840455045504550455, (ApplicationProperty[]) array);
        if (interfaceC0583.mo22220445044504450445() != C0085.m6330401040104010401(mapM1209045504550455)) {
            sharedPreferences.edit().remove(C0441.m1557040F040F040F040F("*u;\u0019\u007f;H\u0018", (char) (C0421.m1523046D046D046D046D() ^ (-2116079618)), (char) (C0420.m1522046D046D() ^ 831682824), (char) (C0419.m1520046D046D046D() ^ 402053598))).commit();
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        Intrinsics.checkExpressionValueIsNotNull(mapM1209045504550455, C0441.m1559040F040F040F("MNJJ>JK?:G 3A", (char) (C0420.m1522046D046D() ^ 831682997), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        this.f2591043F043F.m58304550455045504550455().mo2206040A(C0107.m712042A042A042A042A042A(mapM1209045504550455, null, 2, null));
        sharedPreferences.edit().remove(C0441.m1559040F040F040F("CGC@GNOF", (char) (C0421.m1523046D046D046D046D() ^ (-2116079867)), (char) (C0418.m1516046D046D046D() ^ 1672317492))).commit();
        return InterfaceC0255.EnumC0256.f856043B043B;
    }

    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() throws ApiException {
        SharedPreferences sharedPreferencesM2143040A040A040A = m2143040A040A040A(this.f2593043F);
        InterfaceC0583 interfaceC0583M58304550455045504550455 = this.f2591043F043F.m58304550455045504550455();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC0583M58304550455045504550455, C0441.m1559040F040F040F(" W=3uKOz8\u0013\f+\u0004\u000f~!etV![\u0018%\u0017VI\bRd\u000b(", (char) (C0419.m1520046D046D046D() ^ 402053486), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        if (!m2144040A040A040A(interfaceC0583M58304550455045504550455)) {
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        InterfaceC0583 interfaceC0583M58304550455045504550456 = this.f2591043F043F.m58304550455045504550455();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC0583M58304550455045504550456, C0441.m1557040F040F040F040F("LPGOQK>PDIG FB99EE~44D6/0\u0012.47+7", (char) (C0421.m1523046D046D046D046D() ^ (-2116079682)), (char) (C0420.m1522046D046D() ^ 831682944), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        return m2145040A040A(sharedPreferencesM2143040A040A040A, interfaceC0583M58304550455045504550456);
    }
}
