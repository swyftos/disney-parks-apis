package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facility.model.Facility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\u0004\b\u0018\u0010\u0016J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\f¢\u0006\u0004\b\u001a\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/i;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/d;", "facilityFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/n;", "waitTimesFetcher", "Lcom/disney/wdpro/facilityui/datasources/fetchers/l;", "schedulesFetcher", "<init>", "(Lcom/disney/wdpro/facilityui/datasources/fetchers/d;Lcom/disney/wdpro/facilityui/datasources/fetchers/n;Lcom/disney/wdpro/facilityui/datasources/fetchers/l;)V", "Lro/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "Landroidx/lifecycle/m0;", "Lcom/google/common/collect/x0;", "", "D", "(Lro/x;)Landroidx/lifecycle/m0;", "", "F", "(Lro/x;)V", "Lcom/disney/wdpro/facilityui/viewmodels/a;", "y", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/event/i;", "I", "Lcom/disney/wdpro/facilityui/event/g;", "H", "Lcom/disney/wdpro/facilityui/datasources/fetchers/d;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/n;", "Lcom/disney/wdpro/facilityui/datasources/fetchers/l;", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/r0;", "detailMapResult", "Landroidx/lifecycle/m0;", "todaySchedules", "waitTimes", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends androidx.lifecycle.r1 {

    @NotNull
    private final androidx.lifecycle.m0<DetailMapResult> detailMapResult;

    @NotNull
    private final androidx.lifecycle.r0<ro.x> facility;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.d facilityFetcher;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.l schedulesFetcher;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.g> todaySchedules;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.i> waitTimes;

    @NotNull
    private final com.disney.wdpro.facilityui.datasources.fetchers.n waitTimesFetcher;

    @Inject
    public i(@NotNull com.disney.wdpro.facilityui.datasources.fetchers.d dVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.n nVar, @NotNull com.disney.wdpro.facilityui.datasources.fetchers.l lVar) {
        Intrinsics.checkNotNullParameter(dVar, "facilityFetcher");
        Intrinsics.checkNotNullParameter(nVar, "waitTimesFetcher");
        Intrinsics.checkNotNullParameter(lVar, "schedulesFetcher");
        this.facilityFetcher = dVar;
        this.waitTimesFetcher = nVar;
        this.schedulesFetcher = lVar;
        androidx.lifecycle.r0<ro.x> r0Var = new androidx.lifecycle.r0<>();
        this.facility = r0Var;
        androidx.lifecycle.m0<DetailMapResult> m0VarI = androidx.lifecycle.q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.b
            public final Object invoke(Object obj) {
                return i.z(this.a, (ro.x) obj);
            }
        });
        this.detailMapResult = m0VarI;
        this.todaySchedules = androidx.lifecycle.q1.i(m0VarI, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.c
            public final Object invoke(Object obj) {
                return i.G(this.a, (DetailMapResult) obj);
            }
        });
        this.waitTimes = androidx.lifecycle.q1.i(m0VarI, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.d
            public final Object invoke(Object obj) {
                return i.J(this.a, (DetailMapResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 A(i iVar, ro.x xVar, final com.google.common.collect.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "poiAncestors");
        com.disney.wdpro.facilityui.datasources.fetchers.d dVar = iVar.facilityFetcher;
        Intrinsics.checkNotNull(xVar);
        return androidx.lifecycle.q1.i(dVar.c(xVar), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.h
            public final Object invoke(Object obj) {
                return i.B(x0Var, (com.disney.wdpro.facilityui.fragments.detail.p) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 B(com.google.common.collect.x0 x0Var, com.disney.wdpro.facilityui.fragments.detail.p pVar) {
        return new androidx.lifecycle.r0(new DetailMapResult(pVar, x0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 C(com.disney.wdpro.facilityui.fragments.detail.p pVar) {
        return new androidx.lifecycle.r0(new DetailMapResult(pVar, null, 2, null));
    }

    private final androidx.lifecycle.m0<com.google.common.collect.x0<String, ro.x>> D(final ro.x facility) {
        com.disney.wdpro.facilityui.datasources.fetchers.d dVar = this.facilityFetcher;
        String strN1 = facility.n1();
        Intrinsics.checkNotNullExpressionValue(strN1, "getAncestorFacilityId(...)");
        return androidx.lifecycle.q1.g(dVar.d(strN1), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.g
            public final Object invoke(Object obj) {
                return i.E(facility, (ro.x) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.common.collect.x0 E(ro.x xVar, ro.x xVar2) {
        com.google.common.collect.x0<String, ro.x> x0VarH = com.disney.wdpro.facilityui.adapters.d.h(CollectionsKt.listOf(new ro.x[]{xVar2, xVar}));
        Intrinsics.checkNotNullExpressionValue(x0VarH, "getAncestorsOfPOIs(...)");
        return x0VarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 G(i iVar, DetailMapResult detailMapResult) {
        ro.x xVarG;
        Intrinsics.checkNotNullParameter(detailMapResult, "it");
        com.disney.wdpro.facilityui.fragments.detail.p finderDetailModel = detailMapResult.getFinderDetailModel();
        if (finderDetailModel != null && (xVarG = finderDetailModel.g()) != null) {
            com.disney.wdpro.facilityui.datasources.fetchers.l lVar = iVar.schedulesFetcher;
            String strQ = xVarG.Q();
            Intrinsics.checkNotNullExpressionValue(strQ, "getBaseFacilityId(...)");
            androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.g> m0VarF = lVar.f(strQ);
            if (m0VarF != null) {
                return m0VarF;
            }
        }
        return new androidx.lifecycle.r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 J(i iVar, DetailMapResult detailMapResult) {
        androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.i> m0VarB;
        Intrinsics.checkNotNullParameter(detailMapResult, "it");
        com.disney.wdpro.facilityui.fragments.detail.p finderDetailModel = detailMapResult.getFinderDetailModel();
        return (finderDetailModel == null || finderDetailModel.g() == null || (m0VarB = iVar.waitTimesFetcher.b()) == null) ? new androidx.lifecycle.r0() : m0VarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 z(final i iVar, final ro.x xVar) {
        if (xVar.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
            Intrinsics.checkNotNull(xVar);
            return androidx.lifecycle.q1.i(iVar.D(xVar), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.e
                public final Object invoke(Object obj) {
                    return i.A(this.a, xVar, (com.google.common.collect.x0) obj);
                }
            });
        }
        com.disney.wdpro.facilityui.datasources.fetchers.d dVar = iVar.facilityFetcher;
        Intrinsics.checkNotNull(xVar);
        return androidx.lifecycle.q1.i(dVar.c(xVar), new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.f
            public final Object invoke(Object obj) {
                return i.C((com.disney.wdpro.facilityui.fragments.detail.p) obj);
            }
        });
    }

    public final void F(@NotNull ro.x facility) {
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        this.facility.setValue(facility);
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.g> H() {
        return this.todaySchedules;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.i> I() {
        return this.waitTimes;
    }

    @NotNull
    public final androidx.lifecycle.m0<DetailMapResult> y() {
        return this.detailMapResult;
    }
}
