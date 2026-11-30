package com.disney.wdpro.opp.dine.mvvm.menu.monitoring;

import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\bH&J\b\u0010\r\u001a\u00020\u0003H&J\u001c\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\bH&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u001c\u0010\u0018\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u001c\u0010\u001b\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u001a\u0010\u001c\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initCommonValues", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "offerId", "isQrCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isDeepLink", "parentClass", "Ljava/lang/Class;", "isArrivalWindowOfferIdAvailable", "recordChooseArrivalWindowLoadMenuBegin", "recordDDPBalanceFailure", "throwable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanStatus", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "recordDDPBalanceSuccess", "recordDDPBalanceBegin", "recordLoadMenuSuccess", "inventoryCheckEnabled", "recordThawArrivalWindowEvent", "recordLoadMenuFailure", "errorType", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "recordChooseArrivalWindowLoadMenuFailure", "recordChooseArrivalWindowLoadMenuSuccess", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MenuEventRecorderWrapper {
    void initCommonValues(@Nullable String facilityId, @Nullable String offerId, boolean isQrCode, boolean isDeepLink, @NotNull Class<?> parentClass, boolean isArrivalWindowOfferIdAvailable);

    void recordChooseArrivalWindowLoadMenuBegin();

    void recordChooseArrivalWindowLoadMenuFailure(@Nullable Throwable throwable);

    void recordChooseArrivalWindowLoadMenuFailure(@Nullable Throwable throwable, @Nullable LoadMenuErrorType errorType);

    void recordChooseArrivalWindowLoadMenuSuccess(@Nullable DinePlanStatus dinePlanStatus, boolean inventoryCheckEnabled);

    void recordDDPBalanceBegin();

    void recordDDPBalanceFailure(@Nullable Throwable throwable, @Nullable DinePlanStatus dinePlanStatus);

    void recordDDPBalanceSuccess(@Nullable DinePlanStatus dinePlanStatus);

    void recordLoadMenuFailure(@Nullable LoadMenuErrorType errorType);

    void recordLoadMenuFailure(@Nullable Throwable throwable);

    void recordLoadMenuFailure(@Nullable Throwable throwable, @Nullable LoadMenuErrorType errorType);

    void recordLoadMenuSuccess(@Nullable DinePlanStatus dinePlanStatus, boolean inventoryCheckEnabled);

    void recordThawArrivalWindowEvent();
}
