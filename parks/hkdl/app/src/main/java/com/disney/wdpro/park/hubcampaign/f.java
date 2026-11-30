package com.disney.wdpro.park.hubcampaign;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001b0\u00190\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00152\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u001e\"\u00020\u001a¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R2\u0010)\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001b0\u00190(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/f;", "", "Lqs/v;", "facilityStatusRule", "Lqt/j;", "facilityTypeContainer", "Ljs/m;", "facilityRepository", "Ljs/n;", "facilityStatusRepository", "Ljs/d0;", "schedulesRepository", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lqs/v;Lqt/j;Ljs/m;Ljs/n;Ljs/d0;Lcom/disney/wdpro/commons/x;)V", "Lws/i;", "waitTimesEvent", "", "Lau/v;", "attractions", "", "c", "(Lws/i;Ljava/util/List;)V", "Landroidx/lifecycle/m0;", "", "", "Lkotlin/Pair;", "b", "()Landroidx/lifecycle/m0;", "", "facilityIds", "d", "([Ljava/lang/String;)V", "Lqs/v;", "Lqt/j;", "Ljs/m;", "Ljs/n;", "Ljs/d0;", "Lcom/disney/wdpro/commons/x;", "Landroidx/lifecycle/r0;", "facilityStatusAndWaitTime", "Landroidx/lifecycle/r0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignFacilityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignFacilityManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignFacilityManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1869#2,2:65\n*S KotlinDebug\n*F\n+ 1 HubCampaignFacilityManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignFacilityManager\n*L\n47#1:65,2\n*E\n"})
public class f {
    private final js.m facilityRepository;
    private final r0<Map<String, Pair<String, String>>> facilityStatusAndWaitTime;
    private final js.n facilityStatusRepository;
    private final qs.v facilityStatusRule;
    private final qt.j facilityTypeContainer;
    private final js.d0 schedulesRepository;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public f(qs.v vVar, qt.j jVar, js.m mVar, js.n nVar, js.d0 d0Var, com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(jVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(nVar, "facilityStatusRepository");
        Intrinsics.checkNotNullParameter(d0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.facilityStatusRule = vVar;
        this.facilityTypeContainer = jVar;
        this.facilityRepository = mVar;
        this.facilityStatusRepository = nVar;
        this.schedulesRepository = d0Var;
        this.time = xVar;
        this.facilityStatusAndWaitTime = new r0<>();
    }

    private final void c(ws.i waitTimesEvent, List<? extends au.v> attractions) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (au.v vVar : attractions) {
            linkedHashMap.put(vVar.getId(), new Pair((waitTimesEvent == null || !this.facilityStatusRule.h(vVar, waitTimesEvent)) ? "" : waitTimesEvent.j(vVar), this.facilityStatusRule.c(vVar, waitTimesEvent, new ws.g(this.schedulesRepository.h(vVar.getId()))).toString()));
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        this.facilityStatusAndWaitTime.postValue(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(f fVar, List list, dp.g gVar) {
        fVar.c(new ws.i(gVar, fVar.time), list);
    }

    public final m0<Map<String, Pair<String, String>>> b() {
        return this.facilityStatusAndWaitTime;
    }

    public final void d(String... facilityIds) {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        dp.g gVarB = this.facilityStatusRepository.b((String[]) Arrays.copyOf(facilityIds, facilityIds.length));
        List listL = this.facilityRepository.l(ArraysKt.toList(facilityIds));
        Intrinsics.checkNotNullExpressionValue(listL, "findWithIdList(...)");
        final List<? extends au.v> listD = qt.i.d(listL, this.facilityTypeContainer);
        if (gVarB != null) {
            gVarB.V(new dp.a() { // from class: com.disney.wdpro.park.hubcampaign.e
                public final void a(Object obj) {
                    f.e(this.a, listD, (dp.g) obj);
                }
            });
        }
        c(null, listD);
    }
}
