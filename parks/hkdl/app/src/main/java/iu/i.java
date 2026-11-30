package iu;

import com.disney.wdpro.facility.model.Facility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0004\b\u0018\u0010\u0016J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\f¢\u0006\u0004\b\u001a\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, d2 = {"Liu/i;", "Landroidx/lifecycle/r1;", "Lus/d;", "facilityFetcher", "Lus/n;", "waitTimesFetcher", "Lus/l;", "schedulesFetcher", "<init>", "(Lus/d;Lus/n;Lus/l;)V", "Lau/x;", "facility", "Landroidx/lifecycle/m0;", "Lcom/google/common/collect/l0;", "", "Q", "(Lau/x;)Landroidx/lifecycle/m0;", "", "S", "(Lau/x;)V", "Liu/a;", "L", "()Landroidx/lifecycle/m0;", "Lws/i;", "V", "Lws/g;", "U", "Lus/d;", "Lus/n;", "Lus/l;", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/r0;", "detailMapResult", "Landroidx/lifecycle/m0;", "todaySchedules", "waitTimes", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends androidx.lifecycle.r1 {
    private final androidx.lifecycle.m0<DetailMapResult> detailMapResult;
    private final androidx.lifecycle.r0<au.x> facility;
    private final us.d facilityFetcher;
    private final us.l schedulesFetcher;
    private final androidx.lifecycle.m0<ws.g> todaySchedules;
    private final androidx.lifecycle.m0<ws.i> waitTimes;
    private final us.n waitTimesFetcher;

    @Inject
    public i(us.d dVar, us.n nVar, us.l lVar) {
        Intrinsics.checkNotNullParameter(dVar, "facilityFetcher");
        Intrinsics.checkNotNullParameter(nVar, "waitTimesFetcher");
        Intrinsics.checkNotNullParameter(lVar, "schedulesFetcher");
        this.facilityFetcher = dVar;
        this.waitTimesFetcher = nVar;
        this.schedulesFetcher = lVar;
        androidx.lifecycle.r0<au.x> r0Var = new androidx.lifecycle.r0<>();
        this.facility = r0Var;
        androidx.lifecycle.m0<DetailMapResult> m0VarI = androidx.lifecycle.q1.i(r0Var, new Function1() { // from class: iu.b
            public final Object invoke(Object obj) {
                return i.M(this.a, (au.x) obj);
            }
        });
        this.detailMapResult = m0VarI;
        this.todaySchedules = androidx.lifecycle.q1.i(m0VarI, new Function1() { // from class: iu.c
            public final Object invoke(Object obj) {
                return i.T(this.a, (DetailMapResult) obj);
            }
        });
        this.waitTimes = androidx.lifecycle.q1.i(m0VarI, new Function1() { // from class: iu.d
            public final Object invoke(Object obj) {
                return i.W(this.a, (DetailMapResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 M(final i iVar, final au.x xVar) {
        if (xVar.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
            Intrinsics.checkNotNull(xVar);
            return androidx.lifecycle.q1.i(iVar.Q(xVar), new Function1() { // from class: iu.e
                public final Object invoke(Object obj) {
                    return i.N(this.a, xVar, (com.google.common.collect.l0) obj);
                }
            });
        }
        us.d dVar = iVar.facilityFetcher;
        Intrinsics.checkNotNull(xVar);
        return androidx.lifecycle.q1.i(dVar.c(xVar), new Function1() { // from class: iu.f
            public final Object invoke(Object obj) {
                return i.P((zs.m) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 N(i iVar, au.x xVar, final com.google.common.collect.l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "poiAncestors");
        us.d dVar = iVar.facilityFetcher;
        Intrinsics.checkNotNull(xVar);
        return androidx.lifecycle.q1.i(dVar.c(xVar), new Function1() { // from class: iu.h
            public final Object invoke(Object obj) {
                return i.O(l0Var, (zs.m) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 O(com.google.common.collect.l0 l0Var, zs.m mVar) {
        return new androidx.lifecycle.r0(new DetailMapResult(mVar, l0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 P(zs.m mVar) {
        return new androidx.lifecycle.r0(new DetailMapResult(mVar, null, 2, null));
    }

    private final androidx.lifecycle.m0<com.google.common.collect.l0<String, au.x>> Q(final au.x facility) {
        us.d dVar = this.facilityFetcher;
        String strX1 = facility.x1();
        Intrinsics.checkNotNullExpressionValue(strX1, "getAncestorFacilityId(...)");
        return androidx.lifecycle.q1.g(dVar.d(strX1), new Function1() { // from class: iu.g
            public final Object invoke(Object obj) {
                return i.R(facility, (au.x) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.common.collect.l0 R(au.x xVar, au.x xVar2) {
        com.google.common.collect.l0<String, au.x> l0VarH = ns.d.h(CollectionsKt.listOf(new au.x[]{xVar2, xVar}));
        Intrinsics.checkNotNullExpressionValue(l0VarH, "getAncestorsOfPOIs(...)");
        return l0VarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 T(i iVar, DetailMapResult detailMapResult) {
        au.x xVarG;
        Intrinsics.checkNotNullParameter(detailMapResult, "it");
        zs.m finderDetailModel = detailMapResult.getFinderDetailModel();
        if (finderDetailModel != null && (xVarG = finderDetailModel.g()) != null) {
            us.l lVar = iVar.schedulesFetcher;
            String strQ0 = xVarG.q0();
            Intrinsics.checkNotNullExpressionValue(strQ0, "getBaseFacilityId(...)");
            androidx.lifecycle.m0<ws.g> m0VarF = lVar.f(strQ0);
            if (m0VarF != null) {
                return m0VarF;
            }
        }
        return new androidx.lifecycle.r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 W(i iVar, DetailMapResult detailMapResult) {
        androidx.lifecycle.m0<ws.i> m0VarB;
        Intrinsics.checkNotNullParameter(detailMapResult, "it");
        zs.m finderDetailModel = detailMapResult.getFinderDetailModel();
        return (finderDetailModel == null || finderDetailModel.g() == null || (m0VarB = iVar.waitTimesFetcher.b()) == null) ? new androidx.lifecycle.r0() : m0VarB;
    }

    public final androidx.lifecycle.m0<DetailMapResult> L() {
        return this.detailMapResult;
    }

    public final void S(au.x facility) {
        Intrinsics.checkNotNullParameter(facility, "facility");
        this.facility.setValue(facility);
    }

    public final androidx.lifecycle.m0<ws.g> U() {
        return this.todaySchedules;
    }

    public final androidx.lifecycle.m0<ws.i> V() {
        return this.waitTimes;
    }
}
