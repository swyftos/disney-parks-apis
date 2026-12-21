package p296w8;

import C8.FastPassNonStandardDetailScreen;
import Ka.a;
import L7.EnumC1456p;
import Q7.f;
import R7.l;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassUpdateReasonResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p283v8.i;
import p311xa.A;
import p335z8.EnumC5814s;

/* JADX INFO: compiled from: FastPassNonStandardDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lw8/B0;", "", "LR7/l;", "fastPassLogic", "Lp8/C;", "ticketLogic", "LQ7/f;", "facilityLogic", "<init>", "(LR7/l;Lp8/C;LQ7/f;)V", "", "entitlementId", "Lkotlin/Function0;", "Lv8/i;", "LC8/m;", "f", "(Ljava/lang/String;)LKa/a;", "d", "()LKa/a;", "", "bookedEntitlementIdList", "h", "(Ljava/lang/String;Ljava/util/List;)LKa/a;", "a", "LR7/l;", "getFastPassLogic", "()LR7/l;", "b", "Lp8/C;", "getTicketLogic", "()Lp8/C;", "c", "LQ7/f;", "getFacilityLogic", "()LQ7/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    public B0(l fastPassLogic, C ticketLogic, f facilityLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        this.fastPassLogic = fastPassLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i e() {
        return new i(new FastPassNonStandardDetailScreen(null, null, null, null, null, null, 63, null), EnumC5814s.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i g(B0 b10, String str) throws IOException {
        FastPassNonStandardV3 fastPassNonStandardV3P = b10.fastPassLogic.p(C4423q.e(str));
        return new i(new FastPassNonStandardDetailScreen(null, fastPassNonStandardV3P != null ? A.A(fastPassNonStandardV3P, b10.facilityLogic) : null, null, null, null, null, 61, null), EnumC5814s.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i i(B0 b10, List list, String str) throws ServerErrorException, IOException {
        W<FastPassNonStandardV3> wFn;
        FastPassUpdateReasonResponse fastPassUpdateReasonResponseV = b10.fastPassLogic.V(list);
        String str2 = null;
        b10.fastPassLogic.m(fastPassUpdateReasonResponseV != null ? fastPassUpdateReasonResponseV.Fn() : null, C4423q.e(str));
        if (fastPassUpdateReasonResponseV != null && (wFn = fastPassUpdateReasonResponseV.Fn()) != null) {
            ArrayList arrayList = new ArrayList();
            for (FastPassNonStandardV3 fastPassNonStandardV3 : wFn) {
                if (C4448t.a(fastPassNonStandardV3.Jn(), EnumC1456p.MULTIEXP_USE_DECIDED.getValue())) {
                    arrayList.add(fastPassNonStandardV3);
                }
            }
            ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3 = (FastPassNonStandardEntitlementV3) C4423q.n0(((FastPassNonStandardV3) it.next()).In());
                arrayList2.add(fastPassNonStandardEntitlementV3 != null ? fastPassNonStandardEntitlementV3.getEntitlementId() : null);
            }
            str2 = (String) C4423q.n0(arrayList2);
        }
        return new i(new FastPassNonStandardDetailScreen(null, null, null, null, null, str2, 31, null), EnumC5814s.UPDATE_REASON);
    }

    public final a<i<FastPassNonStandardDetailScreen>> d() {
        return new a() { // from class: w8.z0
            @Override // Ka.a
            public final Object invoke() {
                return B0.e();
            }
        };
    }

    public final a<i<FastPassNonStandardDetailScreen>> f(final String entitlementId) {
        C4448t.f(entitlementId, "entitlementId");
        return new a() { // from class: w8.A0
            @Override // Ka.a
            public final Object invoke() {
                return B0.g(this.f58015a, entitlementId);
            }
        };
    }

    public final a<i<FastPassNonStandardDetailScreen>> h(final String entitlementId, final List<String> bookedEntitlementIdList) {
        C4448t.f(entitlementId, "entitlementId");
        C4448t.f(bookedEntitlementIdList, "bookedEntitlementIdList");
        return new a() { // from class: w8.y0
            @Override // Ka.a
            public final Object invoke() {
                return B0.i(this.f59791a, bookedEntitlementIdList, entitlementId);
            }
        };
    }
}
