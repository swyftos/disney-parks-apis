package com.disney.wdpro.park.hubcampaign;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import com.disney.wdpro.facility.flex.ModuleDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/d;", "", "Lcom/disney/wdpro/park/hubcampaign/g;", "hubCampaignFacilityManager", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "hubUserPreferencesManager", "<init>", "(Lcom/disney/wdpro/park/hubcampaign/g;Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/hubcampaign/a;", "c", "()Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "modules", "", "f", "(Ljava/util/List;)V", "g", "()V", "Lcom/disney/wdpro/park/hubcampaign/g;", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "Landroidx/lifecycle/p0;", "hubCampaignAuxiliaryData", "Landroidx/lifecycle/p0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignAuxiliaryDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignAuxiliaryDataProvider.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignAuxiliaryDataProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,79:1\n1869#2,2:80\n37#3,2:82\n*S KotlinDebug\n*F\n+ 1 HubCampaignAuxiliaryDataProvider.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignAuxiliaryDataProvider\n*L\n39#1:80,2\n54#1:82,2\n*E\n"})
public class d {
    public static final int $stable = 8;

    @NotNull
    private final p0<AuxiliaryHubCampaignData> hubCampaignAuxiliaryData;

    @NotNull
    private final g hubCampaignFacilityManager;

    @NotNull
    private final HubCampaignUserPreferencesManager hubUserPreferencesManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Inject
    public d(@NotNull g gVar, @NotNull HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager) {
        Intrinsics.checkNotNullParameter(gVar, "hubCampaignFacilityManager");
        Intrinsics.checkNotNullParameter(hubCampaignUserPreferencesManager, "hubUserPreferencesManager");
        this.hubCampaignFacilityManager = gVar;
        this.hubUserPreferencesManager = hubCampaignUserPreferencesManager;
        final p0<AuxiliaryHubCampaignData> p0Var = new p0<>();
        p0Var.addSource(gVar.b(), new a(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.b
            public final Object invoke(Object obj) {
                return d.d(p0Var, (Map) obj);
            }
        }));
        p0Var.addSource(hubCampaignUserPreferencesManager.k(), new a(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.c
            public final Object invoke(Object obj) {
                return d.e(p0Var, (Pair) obj);
            }
        }));
        this.hubCampaignAuxiliaryData = p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(p0 p0Var, Map map) {
        AuxiliaryHubCampaignData auxiliaryHubCampaignData;
        AuxiliaryHubCampaignData auxiliaryHubCampaignData2 = (AuxiliaryHubCampaignData) p0Var.getValue();
        if (auxiliaryHubCampaignData2 != null) {
            Map<String, Pair<String, String>> mapA = auxiliaryHubCampaignData2.a();
            Intrinsics.checkNotNull(map);
            auxiliaryHubCampaignData = new AuxiliaryHubCampaignData(MapsKt.plus(mapA, map), auxiliaryHubCampaignData2.c(), auxiliaryHubCampaignData2.b());
        } else {
            Intrinsics.checkNotNull(map);
            auxiliaryHubCampaignData = new AuxiliaryHubCampaignData(map, MapsKt.emptyMap(), MapsKt.emptyMap());
        }
        p0Var.setValue(auxiliaryHubCampaignData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(p0 p0Var, Pair pair) {
        AuxiliaryHubCampaignData auxiliaryHubCampaignData;
        AuxiliaryHubCampaignData auxiliaryHubCampaignData2 = (AuxiliaryHubCampaignData) p0Var.getValue();
        if (auxiliaryHubCampaignData2 != null) {
            Map<String, Pair<String, String>> mapA = auxiliaryHubCampaignData2.a();
            Map<String, Object> mapC = auxiliaryHubCampaignData2.c();
            Intrinsics.checkNotNull(pair);
            auxiliaryHubCampaignData = new AuxiliaryHubCampaignData(mapA, MapsKt.plus(mapC, pair), auxiliaryHubCampaignData2.b());
        } else {
            Map mapEmptyMap = MapsKt.emptyMap();
            Intrinsics.checkNotNull(pair);
            auxiliaryHubCampaignData = new AuxiliaryHubCampaignData(mapEmptyMap, MapsKt.mapOf(pair), MapsKt.emptyMap());
        }
        p0Var.setValue(auxiliaryHubCampaignData);
        return Unit.INSTANCE;
    }

    @NotNull
    public final m0<AuxiliaryHubCampaignData> c() {
        return this.hubCampaignAuxiliaryData;
    }

    public void f(@NotNull List<ModuleDTO> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        ArrayList arrayList = new ArrayList();
        for (ModuleDTO moduleDTO : modules) {
            String strH = this.hubUserPreferencesManager.h(moduleDTO);
            if (strH != null && strH.length() > 0) {
                this.hubUserPreferencesManager.g(strH);
            }
            String facilityId = moduleDTO.getFacilityId();
            if (facilityId != null && facilityId.length() > 0) {
                arrayList.add(facilityId);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        g gVar = this.hubCampaignFacilityManager;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        gVar.d((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void g() {
    }
}
