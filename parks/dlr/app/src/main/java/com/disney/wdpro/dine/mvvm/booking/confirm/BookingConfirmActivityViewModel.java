package com.disney.wdpro.dine.mvvm.booking.confirm;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.r0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmNavigator;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 D2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001DBA\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0016H\u0007¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00106R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\b8\u00109R \u0010;\u001a\b\u0012\u0004\u0012\u00020%0:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010?\u001a\u00020\"8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010$\"\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/SpecialRequestStoreHelper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "navigator", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "paymentDpayWidgetHandler", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;)V", "Landroid/os/Bundle;", "bundle", "", "onSaveInstance$dine_ui_release", "(Landroid/os/Bundle;)V", "onSaveInstance", "onRestore$dine_ui_release", "onRestore", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dineConfirmModel", "", "isFromSeatingArea", "startFlow", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;Z)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "getConfirmSession", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "specialRequestsModel", "goBack", "saveSpecialRequests", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;Z)V", "getSavedSpecialRequests", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "onUserInteraction", "()V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmNavigator;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "getDateTimeResourceWrapper", "()Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "getDineAnalyticsHelper", "()Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "getPaymentDpayWidgetHandler", "()Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "Landroidx/lifecycle/r0;", "saveSpecialRequestsLiveData", "Landroidx/lifecycle/r0;", "getSaveSpecialRequestsLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "confirmSession", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "getConfirmSession$dine_ui_release", "setConfirmSession$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;)V", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BookingConfirmActivityViewModel extends BaseViewModel implements SpecialRequestStoreHelper, ConfirmSessionProvider {

    @NotNull
    public static final String CONFIRM_SESSION_KEY = "CONFIRM_SESSION_KEY";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String SAVED_SPECIAL_REQUESTS_KEY = "SAVED_SPECIAL_REQUESTS_KEY";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    public ConfirmSession confirmSession;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final BookingConfirmNavigator navigator;

    @NotNull
    private final PaymentDpayWidgetHandler paymentDpayWidgetHandler;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final r0<SpecialRequestsModel> saveSpecialRequestsLiveData;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel$Companion;", "", "<init>", "()V", BookingConfirmActivityViewModel.SAVED_SPECIAL_REQUESTS_KEY, "", "getSAVED_SPECIAL_REQUESTS_KEY$dine_ui_release$annotations", BookingConfirmActivityViewModel.CONFIRM_SESSION_KEY, "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSAVED_SPECIAL_REQUESTS_KEY$dine_ui_release$annotations() {
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BookingConfirmActivityViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull BookingConfirmNavigator bookingConfirmNavigator, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull PaymentDpayWidgetHandler paymentDpayWidgetHandler) {
        super(stickyEventBus, dineDateTimeResourceWrapper);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(bookingConfirmNavigator, "navigator");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(paymentDpayWidgetHandler, "paymentDpayWidgetHandler");
        this.navigator = bookingConfirmNavigator;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.paymentDpayWidgetHandler = paymentDpayWidgetHandler;
        this.saveSpecialRequestsLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUserInteraction$lambda$0(BookingConfirmActivityViewModel bookingConfirmActivityViewModel) {
        bookingConfirmActivityViewModel.navigator.exitFlow();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void startFlow$default(BookingConfirmActivityViewModel bookingConfirmActivityViewModel, DineConfirmModel dineConfirmModel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        bookingConfirmActivityViewModel.startFlow(dineConfirmModel, z);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider
    @NotNull
    public ConfirmSession getConfirmSession() {
        return getConfirmSession$dine_ui_release();
    }

    @NotNull
    public final ConfirmSession getConfirmSession$dine_ui_release() {
        ConfirmSession confirmSession = this.confirmSession;
        if (confirmSession != null) {
            return confirmSession;
        }
        Intrinsics.throwUninitializedPropertyAccessException("confirmSession");
        return null;
    }

    @NotNull
    public final DineDateTimeResourceWrapper getDateTimeResourceWrapper() {
        return this.dateTimeResourceWrapper;
    }

    @NotNull
    public final DineAnalyticsHelper getDineAnalyticsHelper() {
        return this.dineAnalyticsHelper;
    }

    @NotNull
    public final PaymentDpayWidgetHandler getPaymentDpayWidgetHandler() {
        return this.paymentDpayWidgetHandler;
    }

    @NotNull
    public final r0<SpecialRequestsModel> getSaveSpecialRequestsLiveData$dine_ui_release() {
        return this.saveSpecialRequestsLiveData;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper
    @Nullable
    public SpecialRequestsModel getSavedSpecialRequests() {
        return (SpecialRequestsModel) this.saveSpecialRequestsLiveData.getValue();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onRestore$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onRestore$dine_ui_release(bundle);
        SpecialRequestsModel specialRequestsModel = (SpecialRequestsModel) bundle.getParcelable(SAVED_SPECIAL_REQUESTS_KEY);
        if (specialRequestsModel != null) {
            this.saveSpecialRequestsLiveData.setValue(specialRequestsModel);
        }
        Parcelable parcelable = bundle.getParcelable(CONFIRM_SESSION_KEY);
        Intrinsics.checkNotNull(parcelable);
        setConfirmSession$dine_ui_release((ConfirmSession) parcelable);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onSaveInstance$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onSaveInstance$dine_ui_release(bundle);
        bundle.putParcelable(SAVED_SPECIAL_REQUESTS_KEY, (Parcelable) this.saveSpecialRequestsLiveData.getValue());
        bundle.putParcelable(CONFIRM_SESSION_KEY, getConfirmSession$dine_ui_release());
    }

    @t0(u.a.ON_RESUME)
    public final void onUserInteraction() {
        onUserIdleMaxReached$dine_ui_release(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.b
            public final Object invoke() {
                return BookingConfirmActivityViewModel.onUserInteraction$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper
    public void saveSpecialRequests(@NotNull SpecialRequestsModel specialRequestsModel, boolean goBack) {
        Intrinsics.checkNotNullParameter(specialRequestsModel, "specialRequestsModel");
        if (goBack) {
            this.navigator.navigateBack();
        }
        this.saveSpecialRequestsLiveData.setValue(specialRequestsModel);
    }

    public final void setConfirmSession$dine_ui_release(@NotNull ConfirmSession confirmSession) {
        Intrinsics.checkNotNullParameter(confirmSession, "<set-?>");
        this.confirmSession = confirmSession;
    }

    public final void startFlow(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea) {
        DiningOrderItem item;
        DiningOrderItem item2;
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        setConfirmSession$dine_ui_release(new ConfirmSession(dineConfirmModel, null, 2, null));
        if (isFromSeatingArea) {
            if (Intrinsics.areEqual(dineConfirmModel.getIsPrepaymentRequired(), Boolean.TRUE)) {
                this.navigator.navigateToPartyMix(isFromSeatingArea);
                return;
            }
            DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
            if (diningOrder == null || (item2 = diningOrder.getItem()) == null || !item2.getHasDiningAddOnProducts() || !this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
                this.navigator.navigateToReviewAndConfirm();
                return;
            } else {
                this.navigator.navigateToAddOns(isFromSeatingArea);
                return;
            }
        }
        String id = dineConfirmModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            this.navigator.navigateToSeatingArea();
            return;
        }
        DiningOrder diningOrder2 = dineConfirmModel.getDiningOrder();
        if (diningOrder2 != null && (item = diningOrder2.getItem()) != null && item.getHasDiningAddOnProducts() && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
            this.navigator.navigateToAddOns(isFromSeatingArea);
        } else if (Intrinsics.areEqual(dineConfirmModel.getIsPrepaymentRequired(), Boolean.TRUE)) {
            this.navigator.navigateToPartyMix(isFromSeatingArea);
        } else {
            this.navigator.navigateToReviewAndConfirm();
        }
    }
}
