package com.disney.wdpro.park.hubcampaign;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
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

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u000f2\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00160\u0014H\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/d;", "", "Lcom/disney/wdpro/park/hubcampaign/f;", "hubCampaignFacilityManager", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "hubUserPreferencesManager", "<init>", "(Lcom/disney/wdpro/park/hubcampaign/f;Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/hubcampaign/a;", "c", "()Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "modules", "", "f", "(Ljava/util/List;)V", "g", "()V", "", "", "Lkotlin/Pair;", "mobileOrderData", "h", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/park/hubcampaign/f;", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "Landroidx/lifecycle/p0;", "hubCampaignAuxiliaryData", "Landroidx/lifecycle/p0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignAuxiliaryDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignAuxiliaryDataProvider.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignAuxiliaryDataProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,79:1\n1869#2,2:80\n37#3,2:82\n*S KotlinDebug\n*F\n+ 1 HubCampaignAuxiliaryDataProvider.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignAuxiliaryDataProvider\n*L\n39#1:80,2\n54#1:82,2\n*E\n"})
public class d {
    private final p0<AuxiliaryHubCampaignData> hubCampaignAuxiliaryData;
    private final f hubCampaignFacilityManager;
    private final HubCampaignUserPreferencesManager hubUserPreferencesManager;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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
    public d(f fVar, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager) {
        Intrinsics.checkNotNullParameter(fVar, "hubCampaignFacilityManager");
        Intrinsics.checkNotNullParameter(hubCampaignUserPreferencesManager, "hubUserPreferencesManager");
        this.hubCampaignFacilityManager = fVar;
        this.hubUserPreferencesManager = hubCampaignUserPreferencesManager;
        final p0<AuxiliaryHubCampaignData> p0Var = new p0<>();
        p0Var.addSource(fVar.b(), new a(new Function1() { // from class: com.disney.wdpro.park.hubcampaign.b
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

    public final m0<AuxiliaryHubCampaignData> c() {
        return this.hubCampaignAuxiliaryData;
    }

    public void f(List<ModuleDTO> modules) {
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
        f fVar = this.hubCampaignFacilityManager;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        fVar.d((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void g() {
    }

    protected final void h(Map<String, Pair<String, String>> mobileOrderData) {
        Intrinsics.checkNotNullParameter(mobileOrderData, "mobileOrderData");
        p0<AuxiliaryHubCampaignData> p0Var = this.hubCampaignAuxiliaryData;
        AuxiliaryHubCampaignData auxiliaryHubCampaignData = (AuxiliaryHubCampaignData) p0Var.getValue();
        p0Var.postValue(auxiliaryHubCampaignData != null ? new AuxiliaryHubCampaignData(auxiliaryHubCampaignData.a(), auxiliaryHubCampaignData.c(), mobileOrderData) : new AuxiliaryHubCampaignData(MapsKt.emptyMap(), MapsKt.emptyMap(), mobileOrderData));
    }
}
