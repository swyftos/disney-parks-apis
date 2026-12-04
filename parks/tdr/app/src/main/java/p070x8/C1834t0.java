package p070x8;

import A8.r;
import D8.C0309k;
import Ka.a;
import T7.f;
import U7.B;
import U7.C1959z;
import U7.l;
import W7.b;
import h8.k;
import i8.c;
import io.realm.M;
import io.realm.f0;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.utils.z0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;
import p079za.G;

/* JADX INFO: renamed from: x8.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassInfoScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0015\u0010\u0013J!\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b#\u0010\"J'\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b$\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lx8/t0;", "", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "LW7/b;", "futureMultiAssignLogic", "<init>", "(LU7/l;Lh8/k;LT7/f;LW7/b;)V", "", "", "entitlementIds", "Lkotlin/Function0;", "Lw8/h;", "LD8/k;", "v", "(Ljava/util/List;)LKa/a;", "t", "z", "", "position", "x", "(I)LKa/a;", "ticketNo", "", "assigned", "k", "(Ljava/lang/String;Z)LKa/a;", "r", "(Ljava/lang/String;)LKa/a;", "p", "()LKa/a;", "n", "B", "a", "LU7/l;", "b", "Lh8/k;", "c", "LT7/f;", "d", "LW7/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1834t0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final b futureMultiAssignLogic;

    public C1834t0(l fastPassLogic, k premierAccessLogic, f facilityLogic, b futureMultiAssignLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(futureMultiAssignLogic, "futureMultiAssignLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.facilityLogic = facilityLogic;
        this.futureMultiAssignLogic = futureMultiAssignLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h A(C1834t0 c1834t0, List list) {
        PremierAccessAvailableFacility premierAccessAvailableFacilityAn;
        PremierAccessContentV3 premierAccessContentV3G = c1834t0.premierAccessLogic.g(list);
        return new h(new C0309k(null, premierAccessContentV3G != null ? h8.f.a.b(h8.f.Q, premierAccessContentV3G, c1834t0.facilityLogic.v((premierAccessContentV3G == null || (premierAccessAvailableFacilityAn = premierAccessContentV3G.an()) == null) ? null : premierAccessAvailableFacilityAn.a4()), (Entertainment) null, 4, (Object) null) : null, 0, null, null, 29, null), r.UPDATE_FAST_PASS_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h C(C1834t0 c1834t0, List list) {
        FastPassAvailableFacility fastPassAvailableFacilityZm;
        FastPassStandardV2 fastPassStandardV2S = c1834t0.fastPassLogic.s(list);
        return new h(new C0309k(null, fastPassStandardV2S != null ? c.A.a(fastPassStandardV2S, c1834t0.facilityLogic.v((fastPassStandardV2S == null || (fastPassAvailableFacilityZm = fastPassStandardV2S.Zm()) == null) ? null : fastPassAvailableFacilityZm.a4())) : null, 0, null, null, 29, null), r.UPDATE_FAST_PASS_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h l(final String str, final boolean z) throws IOException {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: x8.s0
                public final void a(M m) {
                    C1834t0.m(mC, str, z, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, null);
            return new h(new C0309k(null, null, 0, null, null, 31, null), r.IGNORE);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m, String str, boolean z, M m2) {
        f0 f0VarW = m.x1(FastPassNonStandardEntitlementV3.class).t("ticketNo", str).w();
        if (f0VarW != null) {
            Iterator it = f0VarW.iterator();
            while (it.hasNext()) {
                ((FastPassNonStandardEntitlementV3) it.next()).gn(Boolean.valueOf(z));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o() {
        return new h(new C0309k(null, null, 0, null, null, 31, null), r.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h q() {
        return new h(new C0309k(null, null, 0, null, null, 31, null), r.CLEAR_FUTURE_MULTI_ASSIGN_RESPONSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h s(C1834t0 c1834t0, String str) {
        FutureMultiAssignResponse futureMultiAssignResponseE = c1834t0.futureMultiAssignLogic.e(str);
        c1834t0.futureMultiAssignLogic.b(futureMultiAssignResponseE);
        return new h(new C0309k(null, null, 0, futureMultiAssignResponseE, null, 23, null), r.REQUEST_FUTURE_MULTI_ASSIGN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h u(C1834t0 c1834t0, List list) {
        FastPassNonStandardV3 fastPassNonStandardV3P = c1834t0.fastPassLogic.p(list);
        return new h(new C0309k(null, fastPassNonStandardV3P != null ? C1959z.A(fastPassNonStandardV3P, c1834t0.facilityLogic) : null, 0, null, null, 29, null), r.UPDATE_FAST_PASS_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h w(C1834t0 c1834t0, List list) {
        FastPassStandardV2 fastPassStandardV2S = c1834t0.fastPassLogic.s(list);
        return new h(new C0309k(null, fastPassStandardV2S != null ? B.a(fastPassStandardV2S, c1834t0.facilityLogic.v(fastPassStandardV2S != null ? fastPassStandardV2S.a4() : null)) : null, 0, null, null, 29, null), r.UPDATE_FAST_PASS_INFO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h y(int i) {
        return new h(new C0309k(null, null, i, null, null, 27, null), r.UPDATE_SELECTED_POSITION);
    }

    public final a<h<C0309k>> B(final List<String> entitlementIds) {
        C1346t.f(entitlementIds, "entitlementIds");
        return new a() { // from class: x8.r0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.C(this.a, entitlementIds);
            }
        };
    }

    public final a<h<C0309k>> k(final String ticketNo, final boolean assigned) {
        C1346t.f(ticketNo, "ticketNo");
        return new a() { // from class: x8.o0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.l(ticketNo, assigned);
            }
        };
    }

    public final a<h<C0309k>> n() {
        return new a() { // from class: x8.j0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.o();
            }
        };
    }

    public final a<h<C0309k>> p() {
        return new a() { // from class: x8.l0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.q();
            }
        };
    }

    public final a<h<C0309k>> r(final String ticketNo) {
        C1346t.f(ticketNo, "ticketNo");
        return new a() { // from class: x8.n0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.s(this.a, ticketNo);
            }
        };
    }

    public final a<h<C0309k>> t(final List<String> entitlementIds) {
        C1346t.f(entitlementIds, "entitlementIds");
        return new a() { // from class: x8.k0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.u(this.a, entitlementIds);
            }
        };
    }

    public final a<h<C0309k>> v(final List<String> entitlementIds) {
        C1346t.f(entitlementIds, "entitlementIds");
        return new a() { // from class: x8.q0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.w(this.a, entitlementIds);
            }
        };
    }

    public final a<h<C0309k>> x(final int position) {
        return new a() { // from class: x8.m0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.y(position);
            }
        };
    }

    public final a<h<C0309k>> z(final List<String> entitlementIds) {
        C1346t.f(entitlementIds, "entitlementIds");
        return new a() { // from class: x8.p0
            @Override // Ka.a
            public final Object invoke() {
                return C1834t0.A(this.a, entitlementIds);
            }
        };
    }
}
