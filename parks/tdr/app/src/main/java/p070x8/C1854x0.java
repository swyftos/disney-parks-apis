package p070x8;

import A8.EnumC0286s;
import D8.FastPassNonStandardDetailScreen;
import Ka.a;
import O7.p;
import T7.f;
import U7.C1959z;
import U7.l;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;
import p8.q;

/* JADX INFO: renamed from: x8.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lx8/x0;", "", "LU7/l;", "fastPassLogic", "Lp8/q;", "ticketLogic", "LT7/f;", "facilityLogic", "<init>", "(LU7/l;Lp8/q;LT7/f;)V", "", "entitlementId", "Lkotlin/Function0;", "Lw8/h;", "LD8/m;", "f", "(Ljava/lang/String;)LKa/a;", "d", "()LKa/a;", "", "bookedEntitlementIdList", "h", "(Ljava/lang/String;Ljava/util/List;)LKa/a;", "a", "LU7/l;", "getFastPassLogic", "()LU7/l;", "b", "Lp8/q;", "getTicketLogic", "()Lp8/q;", "c", "LT7/f;", "getFacilityLogic", "()LT7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1854x0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final f facilityLogic;

    public C1854x0(l fastPassLogic, q ticketLogic, f facilityLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        this.fastPassLogic = fastPassLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h e() {
        return new h(new FastPassNonStandardDetailScreen(null, null, null, null, null, null, 63, null), EnumC0286s.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h g(C1854x0 c1854x0, String str) {
        FastPassNonStandardV3 fastPassNonStandardV3P = c1854x0.fastPassLogic.p(C1321q.e(str));
        return new h(new FastPassNonStandardDetailScreen(null, fastPassNonStandardV3P != null ? C1959z.A(fastPassNonStandardV3P, c1854x0.facilityLogic) : null, null, null, null, null, 61, null), EnumC0286s.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h i(C1854x0 c1854x0, List list, String str) {
        W wZm;
        FastPassUpdateReasonResponse fastPassUpdateReasonResponseU = c1854x0.fastPassLogic.U(list);
        String str2 = null;
        c1854x0.fastPassLogic.m(fastPassUpdateReasonResponseU != null ? fastPassUpdateReasonResponseU.Zm() : null, C1321q.e(str));
        if (fastPassUpdateReasonResponseU != null && (wZm = fastPassUpdateReasonResponseU.Zm()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : wZm) {
                if (C1346t.a(((FastPassNonStandardV3) obj).dn(), p.r.b())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) C1321q.n0(((FastPassNonStandardV3) it.next()).cn());
                arrayList2.add(fastPassNonStandardEntitlementV3 != null ? fastPassNonStandardEntitlementV3.rl() : null);
            }
            str2 = (String) C1321q.n0(arrayList2);
        }
        return new h(new FastPassNonStandardDetailScreen(null, null, null, null, null, str2, 31, null), EnumC0286s.UPDATE_REASON);
    }

    public final a<h<FastPassNonStandardDetailScreen>> d() {
        return new a() { // from class: x8.v0
            @Override // Ka.a
            public final Object invoke() {
                return C1854x0.e();
            }
        };
    }

    public final a<h<FastPassNonStandardDetailScreen>> f(final String entitlementId) {
        C1346t.f(entitlementId, "entitlementId");
        return new a() { // from class: x8.w0
            @Override // Ka.a
            public final Object invoke() {
                return C1854x0.g(this.a, entitlementId);
            }
        };
    }

    public final a<h<FastPassNonStandardDetailScreen>> h(final String entitlementId, final List<String> bookedEntitlementIdList) {
        C1346t.f(entitlementId, "entitlementId");
        C1346t.f(bookedEntitlementIdList, "bookedEntitlementIdList");
        return new a() { // from class: x8.u0
            @Override // Ka.a
            public final Object invoke() {
                return C1854x0.i(this.a, bookedEntitlementIdList, entitlementId);
            }
        };
    }
}
