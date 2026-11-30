package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import hq.c;
import hq.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0013H\u0016J\u0012\u0010\u001b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEventsImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/monitoring/MobileOrderDinePlanCartEvents;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;)V", "applicabilityBeginEvent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchProfileSuccess", "fetchProfileError", "error", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "orderTotalBegin", "orderTotalSuccess", "orderTotalFailure", "inventorCheckHalfStack", "action", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applicabilityFailure", "isCustomApplicability", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "applicabilitySuccess", "customApplicability", "upsellSuccess", "upsellId", "upsellFailure", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanCartEventsImpl implements MobileOrderDinePlanCartEvents {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderCartEventRecorder eventRecorder;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    @Inject
    public MobileOrderDinePlanCartEventsImpl(@NotNull MobileOrderCartEventRecorder mobileOrderCartEventRecorder, @NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderCartEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        this.eventRecorder = mobileOrderCartEventRecorder;
        this.repository = mobileOrderDinePlanCartRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void applicabilityBeginEvent() {
        this.eventRecorder.applicability(new MobileOrderCartEventRecorder.Applicability.Begin((c) null, (e) null, y.e(this.repository.getFacilityId()), this.repository.getCart().couponsModifiedByUser(), 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void applicabilityFailure(boolean isCustomApplicability, @Nullable Throwable error) {
        this.eventRecorder.applicability(new MobileOrderCartEventRecorder.Applicability.Failure(y.e(this.repository.getFacilityId()), error, isCustomApplicability));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void applicabilitySuccess(boolean customApplicability) {
        this.eventRecorder.applicability(new MobileOrderCartEventRecorder.Applicability.Success(y.e(this.repository.getFacilityId()), customApplicability));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void fetchProfileError(@Nullable Throwable error) {
        new MobileOrderCartEventRecorder.FetchProfileParams.Failure((c) null, (e) null, y.e(this.repository.getFacilityId()), (MobileOrderCartEventRecorder.ErrorType) null, error, 11, (DefaultConstructorMarker) null);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void fetchProfileSuccess() {
        this.eventRecorder.fetchProfile(new MobileOrderCartEventRecorder.FetchProfileParams.Success((c) null, (e) null, y.e(this.repository.getFacilityId()), 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void inventorCheckHalfStack(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.eventRecorder.inventorCheckHalfStack(action, y.e(this.repository.getFacilityId()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void orderTotalBegin() {
        this.eventRecorder.orderTotal(new MobileOrderCartEventRecorder.OrderTotalParams.Begin((c) null, (e) null, y.e(this.repository.getFacilityId()), (String) null, 11, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void orderTotalFailure(@Nullable Throwable error) {
        MobileOrderCartEventRecorder mobileOrderCartEventRecorder = this.eventRecorder;
        String strE = y.e(this.repository.getFacilityId());
        MobileOrderCartEventRecorder.ErrorType errorType = MobileOrderCartEventRecorder.ErrorType.Services;
        String message = error != null ? error.getMessage() : null;
        if (message == null) {
            message = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderCartEventRecorder.orderTotal(new MobileOrderCartEventRecorder.OrderTotalParams.Failure((c) null, (e) null, strE, errorType, message, error, (String) null, 67, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void orderTotalSuccess() {
        this.eventRecorder.orderTotal(new MobileOrderCartEventRecorder.OrderTotalParams.Success((c) null, (e) null, y.e(this.repository.getFacilityId()), this.repository.getAppSessionId(), Boolean.valueOf(this.repository.isDinePlanOnly()), 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void upsellFailure(@Nullable Throwable error) {
        this.eventRecorder.upsell(new MobileOrderCartEventRecorder.Upsell.Failure(y.e(this.repository.getFacilityId()), error, this.repository.isDinePlanOnly()));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.monitoring.MobileOrderDinePlanCartEvents
    public void upsellSuccess(@NotNull String upsellId) {
        Intrinsics.checkNotNullParameter(upsellId, "upsellId");
        this.eventRecorder.upsell(new MobileOrderCartEventRecorder.Upsell.Success(y.e(this.repository.getFacilityId()), upsellId, this.repository.isDinePlanOnly()));
    }
}
