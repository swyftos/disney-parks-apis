package com.disney.wdpro.opp.dine.mvvm.menu.monitoring;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.launcher.BuyFlowLauncherEventRecorders;
import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\u000f\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\f\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u001c\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u001a\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\nH\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010\u001c\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001c\u0010\u001f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010 \u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapperImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;", "eventRecorders", "Lcom/disney/wdpro/opp/dine/launcher/BuyFlowLauncherEventRecorders;", "<init>", "(Lcom/disney/wdpro/opp/dine/launcher/BuyFlowLauncherEventRecorders;)V", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "offerId", "isQrCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isDeepLink", "isArrivalWindowOfferIdAvailable", "parentClass", "Ljava/lang/Class;", "initCommonValues", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "recordChooseArrivalWindowLoadMenuBegin", "recordDDPBalanceFailure", "throwable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanStatus", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "recordDDPBalanceSuccess", "recordDDPBalanceBegin", "recordLoadMenuSuccess", "inventoryCheckEnabled", "recordThawArrivalWindowEvent", "recordLoadMenuFailure", "errorType", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "recordChooseArrivalWindowLoadMenuFailure", "recordChooseArrivalWindowLoadMenuSuccess", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuEventRecorderWrapperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuEventRecorderWrapperImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapperImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public final class MenuEventRecorderWrapperImpl implements MenuEventRecorderWrapper {
    public static final int $stable = 8;

    @NotNull
    private final BuyFlowLauncherEventRecorders eventRecorders;

    @Nullable
    private String facilityId;
    private boolean isArrivalWindowOfferIdAvailable;
    private boolean isDeepLink;
    private boolean isQrCode;

    @Nullable
    private String offerId;

    @Nullable
    private Class<?> parentClass;

    @Inject
    public MenuEventRecorderWrapperImpl(@NotNull BuyFlowLauncherEventRecorders buyFlowLauncherEventRecorders) {
        Intrinsics.checkNotNullParameter(buyFlowLauncherEventRecorders, "eventRecorders");
        this.eventRecorders = buyFlowLauncherEventRecorders;
        this.facilityId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this.offerId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void initCommonValues(@Nullable String facilityId, @Nullable String offerId, boolean isQrCode, boolean isDeepLink, @NotNull Class<?> parentClass, boolean isArrivalWindowOfferIdAvailable) {
        Intrinsics.checkNotNullParameter(parentClass, "parentClass");
        this.facilityId = facilityId;
        this.offerId = offerId;
        this.isQrCode = isQrCode;
        this.isDeepLink = isDeepLink;
        this.parentClass = parentClass;
        this.isArrivalWindowOfferIdAvailable = isArrivalWindowOfferIdAvailable;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordChooseArrivalWindowLoadMenuBegin() {
        this.eventRecorders.getChooseArrivalWindowRecorder().loadMenu(new MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Begin((e) null, (c) null, this.offerId, this.facilityId, this.isQrCode, this.isDeepLink, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordChooseArrivalWindowLoadMenuFailure(@Nullable Throwable throwable) {
        this.eventRecorders.getChooseArrivalWindowRecorder().loadMenu(new MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Failure((e) null, (c) null, (LoadMenuErrorType) null, this.facilityId, this.offerId, throwable, this.isQrCode, this.isDeepLink, 7, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordChooseArrivalWindowLoadMenuSuccess(@Nullable DinePlanStatus dinePlanStatus, boolean inventoryCheckEnabled) {
        this.eventRecorders.getChooseArrivalWindowRecorder().loadMenu(new MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Success((e) null, (c) null, this.facilityId, dinePlanStatus, this.offerId, this.isQrCode, this.isDeepLink, inventoryCheckEnabled, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordDDPBalanceBegin() {
        this.eventRecorders.getMenuRecorder().ddpBalance(new MobileOrderMenuEventRecorder.DDPBalanceParams.Begin((e) null, (c) null, this.offerId, this.facilityId, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordDDPBalanceFailure(@Nullable Throwable throwable, @Nullable DinePlanStatus dinePlanStatus) {
        this.eventRecorders.getMenuRecorder().ddpBalance(new MobileOrderMenuEventRecorder.DDPBalanceParams.Failure((e) null, (c) null, this.offerId, this.facilityId, dinePlanStatus, throwable, MobileOrderMenuEventRecorder.ErrorType.DDPBalance, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordDDPBalanceSuccess(@Nullable DinePlanStatus dinePlanStatus) {
        this.eventRecorders.getMenuRecorder().ddpBalance(new MobileOrderMenuEventRecorder.DDPBalanceParams.Success((e) null, (c) null, this.offerId, this.facilityId, dinePlanStatus, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordLoadMenuFailure(@Nullable LoadMenuErrorType errorType) {
        recordLoadMenuFailure(null, errorType);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordLoadMenuSuccess(@Nullable DinePlanStatus dinePlanStatus, boolean inventoryCheckEnabled) {
        Class<?> cls = this.parentClass;
        if (cls == null || !MobileOrderFinderDetailsActivity.class.isAssignableFrom(cls)) {
            MobileOrderHomeListEventRecorder listRecorder = this.eventRecorders.getListRecorder();
            String str = this.facilityId;
            String str2 = str == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str;
            String str3 = this.offerId;
            listRecorder.loadMenu(new MobileOrderHomeListEventRecorder.LoadMenuParams.Success(str2, dinePlanStatus, str3 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, (e) null, (c) null, this.isQrCode, this.isDeepLink, inventoryCheckEnabled, 24, (DefaultConstructorMarker) null));
            return;
        }
        MobileOrderLocationDetailsEventRecorder locationDetailsRecorder = this.eventRecorders.getLocationDetailsRecorder();
        String str4 = this.facilityId;
        if (str4 == null) {
            str4 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String str5 = this.offerId;
        locationDetailsRecorder.loadMenu(new MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Success(str4, dinePlanStatus, str5 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str5, (e) null, (c) null, this.isQrCode, this.isDeepLink, inventoryCheckEnabled, 24, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordThawArrivalWindowEvent() {
        this.eventRecorders.getMenuRecorder().thawOffer(new MobileOrderMenuEventRecorder.ThawOfferParams.Failure((c) null, (e) null, (MobileOrderMenuEventRecorder.ErrorType) null, this.facilityId, (MobileOrderMenuEventRecorder.ErrorType) null, 23, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordLoadMenuFailure(@Nullable Throwable throwable) {
        recordChooseArrivalWindowLoadMenuFailure(throwable);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordLoadMenuFailure(@Nullable Throwable throwable, @Nullable LoadMenuErrorType errorType) {
        if (this.isArrivalWindowOfferIdAvailable) {
            recordChooseArrivalWindowLoadMenuFailure(throwable, errorType);
            return;
        }
        if (MobileOrderFinderDetailsActivity.class.isAssignableFrom(this.parentClass)) {
            MobileOrderLocationDetailsEventRecorder locationDetailsRecorder = this.eventRecorders.getLocationDetailsRecorder();
            String str = this.facilityId;
            String str2 = str == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str;
            String str3 = this.offerId;
            locationDetailsRecorder.loadMenu(new MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Failure(errorType, str2, str3 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, e.ERROR, c.Failure, throwable, this.isQrCode, this.isDeepLink));
            return;
        }
        MobileOrderHomeListEventRecorder listRecorder = this.eventRecorders.getListRecorder();
        String str4 = this.facilityId;
        String str5 = str4 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str4;
        String str6 = this.offerId;
        listRecorder.loadMenu(new MobileOrderHomeListEventRecorder.LoadMenuParams.Failure(errorType, str5, str6 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str6, e.ERROR, c.Failure, throwable, this.isQrCode, this.isDeepLink));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper
    public void recordChooseArrivalWindowLoadMenuFailure(@Nullable Throwable throwable, @Nullable LoadMenuErrorType errorType) {
        MobileOrderChooseArrivalWindowEventRecorder chooseArrivalWindowRecorder = this.eventRecorders.getChooseArrivalWindowRecorder();
        e eVar = e.ERROR;
        c cVar = c.Failure;
        String str = this.facilityId;
        if (str == null) {
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String str2 = this.offerId;
        if (str2 == null) {
            str2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        chooseArrivalWindowRecorder.loadMenu(new MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Failure(eVar, cVar, errorType, str, str2, throwable, this.isQrCode, this.isDeepLink));
    }
}
