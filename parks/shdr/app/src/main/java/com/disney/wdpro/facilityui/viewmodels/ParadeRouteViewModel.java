package com.disney.wdpro.facilityui.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.util.MapTypeEnum;
import com.disney.wdpro.support.acp.ACPUtils;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0017J\u0006\u0010(\u001a\u00020&J\u000e\u0010)\u001a\u00020&2\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010)\u001a\u00020&2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010*\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010.\u001a\u00020&J\b\u0010/\u001a\u000200H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR,\u0010\u001c\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010!\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e0\u00198F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001bR\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/ParadeRouteViewModel;", "Landroidx/lifecycle/ViewModel;", "facilityNavigationManager", "Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;Lcom/disney/wdpro/support/acp/ACPUtils;)V", UIProperty.action_value, "", "mapFacilityId", "getMapFacilityId", "()Ljava/lang/String;", "mapStartFacilityId", "getMapStartFacilityId", "Lcom/disney/wdpro/facilityui/util/MapTypeEnum;", "mapTypeEnum", "getMapTypeEnum", "()Lcom/disney/wdpro/facilityui/util/MapTypeEnum;", "routeItemFacilityId", "getRouteItemFacilityId", "_alert", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lcom/disney/wdpro/facilityui/viewmodels/AcpAlertData;", "alert", "Landroidx/lifecycle/LiveData;", "getAlert", "()Landroidx/lifecycle/LiveData;", "_paradeRoutes", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationRouteItem;", "paradeRoutes", "getParadeRoutes", "facilitiesSet", "", "onAlert", "", "acpAlertData", "onCloseAlert", "onMapFacilityIdChange", "onMapTypeEnumChange", "isFacilityAlertShowed", "", "isBlockRoot", "onDisplayParadeRoutes", "refreshNextRoute", "Lkotlinx/coroutines/Job;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ParadeRouteViewModel extends ViewModel {
    private final SingleLiveEvent<AcpAlertData> _alert;
    private final MutableLiveData _paradeRoutes;
    private final ACPUtils acpUtils;
    private Set<String> facilitiesSet;
    private final FacilityNavigationManager facilityNavigationManager;
    private String mapFacilityId;
    private String mapStartFacilityId;
    private MapTypeEnum mapTypeEnum;
    private String routeItemFacilityId;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.viewmodels.ParadeRouteViewModel$refreshNextRoute$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.viewmodels.ParadeRouteViewModel$refreshNextRoute$1", f = "ParadeRouteViewModel.kt", l = {95}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ParadeRouteViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Long nextRefreshTime = ParadeRouteViewModel.this.facilityNavigationManager.getNextRefreshTime();
                long time = Time.getNow().getTime();
                if (nextRefreshTime != null && nextRefreshTime.longValue() > time) {
                    long jLongValue = nextRefreshTime.longValue() - time;
                    this.label = 1;
                    if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ParadeRouteViewModel.this.onDisplayParadeRoutes();
            return Unit.INSTANCE;
        }
    }

    @Inject
    public ParadeRouteViewModel(FacilityNavigationManager facilityNavigationManager, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(facilityNavigationManager, "facilityNavigationManager");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.facilityNavigationManager = facilityNavigationManager;
        this.acpUtils = acpUtils;
        this.mapFacilityId = "";
        this.mapStartFacilityId = "";
        this.mapTypeEnum = MapTypeEnum.MAIN;
        this.routeItemFacilityId = "";
        this._alert = new SingleLiveEvent<>();
        this._paradeRoutes = new MutableLiveData();
        this.facilitiesSet = new LinkedHashSet();
    }

    private final Job refreshNextRoute() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final LiveData getAlert() {
        return this._alert;
    }

    public final String getMapFacilityId() {
        return this.mapFacilityId;
    }

    public final String getMapStartFacilityId() {
        return this.mapStartFacilityId;
    }

    public final MapTypeEnum getMapTypeEnum() {
        return this.mapTypeEnum;
    }

    public final LiveData getParadeRoutes() {
        return this._paradeRoutes;
    }

    public final String getRouteItemFacilityId() {
        return this.routeItemFacilityId;
    }

    public final boolean isFacilityAlertShowed(boolean isBlockRoot, String routeItemFacilityId) {
        Intrinsics.checkNotNullParameter(routeItemFacilityId, "routeItemFacilityId");
        if (isBlockRoot) {
            return this.facilitiesSet.contains(this.mapFacilityId) || this.facilitiesSet.contains(this.mapStartFacilityId);
        }
        this.routeItemFacilityId = routeItemFacilityId;
        return this.facilitiesSet.contains(routeItemFacilityId);
    }

    public final void onAlert(AcpAlertData acpAlertData) {
        Intrinsics.checkNotNullParameter(acpAlertData, "acpAlertData");
        this._alert.setValue(acpAlertData);
    }

    public final void onCloseAlert() {
        AcpAlertData acpAlertData = (AcpAlertData) this._alert.getValue();
        if (acpAlertData != null) {
            if (acpAlertData.isBlockRootAlert()) {
                if (this.mapStartFacilityId.length() > 0 && !Intrinsics.areEqual(this.mapStartFacilityId, "null")) {
                    this.facilitiesSet.add(this.mapStartFacilityId);
                }
                if (this.mapFacilityId.length() > 0) {
                    this.facilitiesSet.add(this.mapFacilityId);
                }
            } else if (this.routeItemFacilityId.length() > 0) {
                this.facilitiesSet.add(this.routeItemFacilityId);
            }
            this._alert.setValue(null);
        }
    }

    public final void onDisplayParadeRoutes() {
        refreshNextRoute();
        this._paradeRoutes.setValue(new Pair(this.facilityNavigationManager.getValidRoutes(this.mapTypeEnum, this.mapFacilityId), this.facilityNavigationManager.getBlockRoutes(this.mapTypeEnum, this.mapStartFacilityId, this.mapFacilityId)));
    }

    public final void onMapFacilityIdChange(String mapFacilityId) {
        Intrinsics.checkNotNullParameter(mapFacilityId, "mapFacilityId");
        this.mapFacilityId = mapFacilityId;
    }

    public final void onMapFacilityIdChange(String mapStartFacilityId, String mapFacilityId) {
        Intrinsics.checkNotNullParameter(mapStartFacilityId, "mapStartFacilityId");
        Intrinsics.checkNotNullParameter(mapFacilityId, "mapFacilityId");
        this.mapFacilityId = mapFacilityId;
        this.mapStartFacilityId = mapStartFacilityId;
    }

    public final void onMapTypeEnumChange(MapTypeEnum mapTypeEnum) {
        Intrinsics.checkNotNullParameter(mapTypeEnum, "mapTypeEnum");
        this.mapTypeEnum = mapTypeEnum;
    }
}
