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

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001b0\u00190\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00152\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u001e\"\u00020\u001a¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R2\u0010)\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001b0\u00190(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/g;", "", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Loo/m;", "facilityRepository", "Loo/n;", "facilityStatusRepository", "Loo/e0;", "schedulesRepository", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/facilityui/manager/m;Loo/m;Loo/n;Loo/e0;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "", "Lgp/v;", "attractions", "", "c", "(Lcom/disney/wdpro/facilityui/event/i;Ljava/util/List;)V", "Landroidx/lifecycle/m0;", "", "", "Lkotlin/Pair;", "b", "()Landroidx/lifecycle/m0;", "", "facilityIds", "d", "([Ljava/lang/String;)V", "Lcom/disney/wdpro/facilityui/business/v;", "Lcom/disney/wdpro/facilityui/manager/m;", "Loo/m;", "Loo/n;", "Loo/e0;", "Lcom/disney/wdpro/commons/x;", "Landroidx/lifecycle/r0;", "facilityStatusAndWaitTime", "Landroidx/lifecycle/r0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignFacilityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignFacilityManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignFacilityManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1869#2,2:65\n*S KotlinDebug\n*F\n+ 1 HubCampaignFacilityManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignFacilityManager\n*L\n47#1:65,2\n*E\n"})
public class g {
    public static final int $stable = 8;

    @NotNull
    private final oo.m facilityRepository;

    @NotNull
    private final r0<Map<String, Pair<String, String>>> facilityStatusAndWaitTime;

    @NotNull
    private final oo.n facilityStatusRepository;

    @NotNull
    private final com.disney.wdpro.facilityui.business.v facilityStatusRule;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @NotNull
    private final oo.e0 schedulesRepository;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Inject
    public g(@NotNull com.disney.wdpro.facilityui.business.v vVar, @NotNull com.disney.wdpro.facilityui.manager.m mVar, @NotNull oo.m mVar2, @NotNull oo.n nVar, @NotNull oo.e0 e0Var, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(mVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(mVar2, "facilityRepository");
        Intrinsics.checkNotNullParameter(nVar, "facilityStatusRepository");
        Intrinsics.checkNotNullParameter(e0Var, "schedulesRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.facilityStatusRule = vVar;
        this.facilityTypeContainer = mVar;
        this.facilityRepository = mVar2;
        this.facilityStatusRepository = nVar;
        this.schedulesRepository = e0Var;
        this.time = xVar;
        this.facilityStatusAndWaitTime = new r0<>();
    }

    private final void c(com.disney.wdpro.facilityui.event.i waitTimesEvent, List<? extends gp.v> attractions) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (gp.v vVar : attractions) {
            linkedHashMap.put(vVar.getId(), new Pair((waitTimesEvent == null || !this.facilityStatusRule.h(vVar, waitTimesEvent)) ? "" : waitTimesEvent.k(vVar), this.facilityStatusRule.c(vVar, waitTimesEvent, new com.disney.wdpro.facilityui.event.g(this.schedulesRepository.g(vVar.getId()))).toString()));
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
        List listN = this.facilityRepository.n(ArraysKt.toList(facilityIds));
        Intrinsics.checkNotNullExpressionValue(listN, "findWithIdList(...)");
        final List<? extends gp.v> listE = com.disney.wdpro.facilityui.manager.l.e(listN, this.facilityTypeContainer);
        if (gVarB != null) {
            gVarB.l1(new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.hubcampaign.f
                public final void a(Object obj) {
                    g.e(this.a, listE, (com.disney.wdpro.dash.g) obj);
                }
            });
        }
        c(null, listE);
    }
}
