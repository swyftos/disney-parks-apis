package com.disney.wdpro.park.hubcampaign;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001b0\u00190\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00152\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u001e\"\u00020\u001a¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R2\u0010)\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001b0\u00190(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/g;", "", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/manager/k;", "facilityTypeContainer", "Lyn/l;", "facilityRepository", "Lyn/m;", "facilityStatusRepository", "Lyn/c0;", "schedulesRepository", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/facilityui/manager/k;Lyn/l;Lyn/m;Lyn/c0;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "", "Lro/v;", "attractions", "", "c", "(Lcom/disney/wdpro/facilityui/event/i;Ljava/util/List;)V", "Landroidx/lifecycle/m0;", "", "", "Lkotlin/Pair;", "b", "()Landroidx/lifecycle/m0;", "", "facilityIds", "d", "([Ljava/lang/String;)V", "Lcom/disney/wdpro/facilityui/business/v;", "Lcom/disney/wdpro/facilityui/manager/k;", "Lyn/l;", "Lyn/m;", "Lyn/c0;", "Lcom/disney/wdpro/commons/x;", "Landroidx/lifecycle/r0;", "facilityStatusAndWaitTime", "Landroidx/lifecycle/r0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignFacilityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignFacilityManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignFacilityManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1869#2,2:65\n*S KotlinDebug\n*F\n+ 1 HubCampaignFacilityManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignFacilityManager\n*L\n47#1:65,2\n*E\n"})
public class g {
    public static final int $stable = 8;

    @NotNull
    private final yn.l facilityRepository;

    @NotNull
    private final r0<Map<String, Pair<String, String>>> facilityStatusAndWaitTime;

    @NotNull
    private final yn.m facilityStatusRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.business.v facilityStatusRule;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.k facilityTypeContainer;

    @NotNull
    private final yn.c0 schedulesRepository;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Inject
    public g(@NotNull com.disney.wdpro.facilityui.business.v vVar, @NotNull com.disney.wdpro.facilityui.manager.k kVar, @NotNull yn.l lVar, @NotNull yn.m mVar, @NotNull yn.c0 c0Var, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(kVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(mVar, "facilityStatusRepository");
        Intrinsics.checkNotNullParameter(c0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.facilityStatusRule = vVar;
        this.facilityTypeContainer = kVar;
        this.facilityRepository = lVar;
        this.facilityStatusRepository = mVar;
        this.schedulesRepository = c0Var;
        this.time = xVar;
        this.facilityStatusAndWaitTime = new r0<>();
    }

    private final void c(com.disney.wdpro.facilityui.event.i waitTimesEvent, List<? extends ro.v> attractions) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ro.v vVar : attractions) {
            linkedHashMap.put(vVar.getId(), new Pair((waitTimesEvent == null || !this.facilityStatusRule.h(vVar, waitTimesEvent)) ? "" : waitTimesEvent.j(vVar), this.facilityStatusRule.c(vVar, waitTimesEvent, new com.disney.wdpro.facilityui.event.g(this.schedulesRepository.g(vVar.getId()))).toString()));
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        this.facilityStatusAndWaitTime.postValue(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(g gVar, List list, com.disney.wdpro.dash.g gVar2) {
        gVar.c(new com.disney.wdpro.facilityui.event.i(gVar2, gVar.time), list);
    }

    @NotNull
    public final m0<Map<String, Pair<String, String>>> b() {
        return this.facilityStatusAndWaitTime;
    }

    public final void d(@NotNull String... facilityIds) {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        com.disney.wdpro.dash.g gVarB = this.facilityStatusRepository.b((String[]) Arrays.copyOf(facilityIds, facilityIds.length));
        List listM = this.facilityRepository.m(ArraysKt.toList(facilityIds));
        Intrinsics.checkNotNullExpressionValue(listM, "findWithIdList(...)");
        final List<? extends ro.v> listE = com.disney.wdpro.facilityui.manager.j.e(listM, this.facilityTypeContainer);
        if (gVarB != null) {
            gVarB.q1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.hubcampaign.f
                public final void a(Object obj) {
                    g.e(this.a, listE, (com.disney.wdpro.dash.g) obj);
                }
            });
        }
        c(null, listE);
    }
}
