package com.disney.wdpro.dine.mvvm.booking.confirm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.e;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.dash.dao.p0;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity;
import com.disney.wdpro.dine.mvvm.common.view.ext.ActivityExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.permissions.p;
import com.disney.wdpro.support.permissions.r;
import com.disney.wdpro.support.permissions.z;
import com.squareup.otto.Subscribe;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import jm.f;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 [2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001[B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J-\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J3\u0010.\u001a\u00020\b2\u0006\u0010(\u001a\u00020$2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020$H\u0016¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020$2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J!\u0010>\u001a\u00020\b2\u0006\u0010;\u001a\u00020$2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?R(\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity;", "Lcom/disney/wdpro/dine/mvvm/common/view/DineStackActivity;", "Lj70/b;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "outState", "onSaveInstanceState", "onUserInteraction", "", "requestCode", "", "", p0.DOC_PERMISSIONS_ID, "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onPanelClosed", "onYesCancel", "onNoReturn", "onPanelOpened", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onAppliedAmountChange", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "ready", "onCanModifyAmount", "(Z)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "cards", "", "error", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onReadyToProcess", "(ZLjava/util/List;)V", "loaded", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "onUserEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "isAvailable", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardTypeToPreSelect", "canUseNavLink", "(ZLcom/disney/wdpro/payments/models/enums/CardTypeEnum;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel;", "bookingActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getBookingActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setBookingActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "paymentDpayWidgetHandler", "Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "getPaymentDpayWidgetHandler", "()Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;", "setPaymentDpayWidgetHandler", "(Lcom/disney/wdpro/dine/mvvm/dpay/PaymentDpayWidgetHandler;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityNavigator;", "bookingConfirmActivityNavigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityNavigator;", "getBookingConfirmActivityNavigator", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityNavigator;", "setBookingConfirmActivityNavigator", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityNavigator;)V", "dineConfirmActivityViewModel$delegate", "Lkotlin/Lazy;", "getDineConfirmActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivityViewModel;", "dineConfirmActivityViewModel", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingConfirmActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingConfirmActivity.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity\n+ 2 ActivityExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/view/ext/ActivityExtensionsKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,165:1\n64#2,6:166\n64#2,6:172\n19#3,3:178\n22#3:182\n19#4:181\n*S KotlinDebug\n*F\n+ 1 BookingConfirmActivity.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity\n*L\n104#1:166,6\n110#1:172,6\n45#1:178,3\n45#1:182\n45#1:181\n*E\n"})
public final class BookingConfirmActivity extends DineStackActivity implements j70.b, PaymentFragment.OnPaymentReadyListener {

    @NotNull
    private static final String ARG_DINE_CONFIRM_MODEL = "BookingConfirmActivity.ArgDineConfirmModel";

    @NotNull
    private static final String ARG_IS_FROM_SEATING_AREA = "BookingConfirmActivity.ArgIsFromSeatingArea";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public k<BookingConfirmActivityViewModel> bookingActivityViewModelFactory;

    @Inject
    public BookingConfirmActivityNavigator bookingConfirmActivityNavigator;

    /* JADX INFO: renamed from: dineConfirmActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dineConfirmActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.a
        public final Object invoke() {
            return BookingConfirmActivity.dineConfirmActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public PaymentDpayWidgetHandler paymentDpayWidgetHandler;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/BookingConfirmActivity$Companion;", "", "<init>", "()V", "ARG_DINE_CONFIRM_MODEL", "", "ARG_IS_FROM_SEATING_AREA", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "isFromSeatingArea", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, DineConfirmModel dineConfirmModel, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.createIntent(context, dineConfirmModel, z);
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
            Intent intent = new Intent(context, (Class<?>) BookingConfirmActivity.class);
            intent.putExtra(BookingConfirmActivity.ARG_DINE_CONFIRM_MODEL, dineConfirmModel);
            intent.putExtra(BookingConfirmActivity.ARG_IS_FROM_SEATING_AREA, isFromSeatingArea);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookingConfirmActivityViewModel dineConfirmActivityViewModel_delegate$lambda$0(BookingConfirmActivity bookingConfirmActivity) {
        return (BookingConfirmActivityViewModel) v1.f(bookingConfirmActivity, bookingConfirmActivity.getBookingActivityViewModelFactory()).a(BookingConfirmActivityViewModel.class);
    }

    private final BookingConfirmActivityViewModel getDineConfirmActivityViewModel() {
        return (BookingConfirmActivityViewModel) this.dineConfirmActivityViewModel.getValue();
    }

    public void canUseNavLink(boolean isAvailable, @Nullable CardTypeEnum cardTypeToPreSelect) {
    }

    public /* bridge */ void displayErrorMessage(@NotNull String str) {
        super.displayErrorMessage(str);
    }

    public void finish() {
        super.finish();
        ActivityExtensionsKt.overridePendingTransitionExitNextAnimation(this);
    }

    @NotNull
    public final k<BookingConfirmActivityViewModel> getBookingActivityViewModelFactory() {
        k<BookingConfirmActivityViewModel> kVar = this.bookingActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bookingActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final BookingConfirmActivityNavigator getBookingConfirmActivityNavigator() {
        BookingConfirmActivityNavigator bookingConfirmActivityNavigator = this.bookingConfirmActivityNavigator;
        if (bookingConfirmActivityNavigator != null) {
            return bookingConfirmActivityNavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bookingConfirmActivityNavigator");
        return null;
    }

    @NotNull
    public final PaymentDpayWidgetHandler getPaymentDpayWidgetHandler() {
        PaymentDpayWidgetHandler paymentDpayWidgetHandler = this.paymentDpayWidgetHandler;
        if (paymentDpayWidgetHandler != null) {
            return paymentDpayWidgetHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentDpayWidgetHandler");
        return null;
    }

    public /* bridge */ void isViewCompact(boolean z) {
        super.isViewCompact(z);
    }

    public void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    public /* bridge */ void onCameraRequest() {
        super.onCameraRequest();
    }

    public void onCanModifyAmount(boolean ready) {
    }

    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
        getPaymentDpayWidgetHandler().onCardsProcessed(processed, cards, error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hideDismissNavigation();
        disableAutoDismissNavigation();
        enableConfirmPanel();
        attachActionListener(this);
        getLifecycle().a(getDineConfirmActivityViewModel());
        if (savedInstanceState != null) {
            getDineConfirmActivityViewModel().onRestore$dine_ui_release(savedInstanceState);
            return;
        }
        ActivityExtensionsKt.overridePendingTransitionEnterNextAnimation(this);
        Bundle extras = getIntent().getExtras();
        Object obj = extras != null ? extras.get(ARG_DINE_CONFIRM_MODEL) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel");
        DineConfirmModel dineConfirmModel = (DineConfirmModel) obj;
        Bundle extras2 = getIntent().getExtras();
        getDineConfirmActivityViewModel().startFlow(dineConfirmModel, Intrinsics.areEqual(extras2 != null ? Boolean.valueOf(extras2.getBoolean(ARG_IS_FROM_SEATING_AREA)) : null, Boolean.TRUE));
    }

    public /* bridge */ void onError(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        super/*com.disney.wdpro.paymentsui.utils.DpayListener*/.onError(str, str2, th);
    }

    public /* bridge */ void onLoading(boolean z) {
        super.onLoading(z);
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        onLoginDataEvent(loginEvent);
    }

    public void onNoReturn() {
        for (Fragment fragment : getSupportFragmentManager().E0()) {
            if (fragment.isResumed() && (fragment instanceof AddOnFragment)) {
                ((AddOnFragment) fragment).trackActionLeave(false);
            }
        }
    }

    public /* bridge */ void onOneClickPaymentEvent(@NotNull DisplayCard displayCard) {
        super.onOneClickPaymentEvent(displayCard);
    }

    public void onPanelClosed() {
    }

    public void onPanelOpened() {
    }

    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards) {
        getPaymentDpayWidgetHandler().onReadyToProcess(ready, cards);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, p0.DOC_PERMISSIONS_ID);
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super/*androidx.fragment.app.r*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1000) {
            r rVar = new r((Map) null, (Map) null, false, 7, (DefaultConstructorMarker) null);
            f fVar = f.CAMERA;
            String string = getString(R.string.permission_denied_camera_title);
            String string2 = getString(R.string.permission_denied_camera_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            rVar.a(fVar, new p(string, string2));
            com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
            z.l(this, permissions, grantResults, rVar, kVar, getBookingConfirmActivityNavigator());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getDineConfirmActivityViewModel().onSaveInstance$dine_ui_release(outState);
    }

    public void onSessionLoaded(boolean loaded, @Nullable Throwable error) {
        getPaymentDpayWidgetHandler().onSessionLoaded(loaded, error);
    }

    public /* bridge */ void onTimerStarted(double d) {
        super.onTimerStarted(d);
    }

    public void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getPaymentDpayWidgetHandler().onUserEvent(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        getDineConfirmActivityViewModel().onUserInteraction();
    }

    public void onYesCancel() {
        for (Fragment fragment : getSupportFragmentManager().E0()) {
            if (fragment.isResumed() && (fragment instanceof AddOnFragment)) {
                ((AddOnFragment) fragment).trackActionLeave(true);
            }
        }
    }

    public /* bridge */ void sessionNeedsExtending() {
        super.sessionNeedsExtending();
    }

    public final void setBookingActivityViewModelFactory(@NotNull k<BookingConfirmActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.bookingActivityViewModelFactory = kVar;
    }

    public final void setBookingConfirmActivityNavigator(@NotNull BookingConfirmActivityNavigator bookingConfirmActivityNavigator) {
        Intrinsics.checkNotNullParameter(bookingConfirmActivityNavigator, "<set-?>");
        this.bookingConfirmActivityNavigator = bookingConfirmActivityNavigator;
    }

    public final void setPaymentDpayWidgetHandler(@NotNull PaymentDpayWidgetHandler paymentDpayWidgetHandler) {
        Intrinsics.checkNotNullParameter(paymentDpayWidgetHandler, "<set-?>");
        this.paymentDpayWidgetHandler = paymentDpayWidgetHandler;
    }

    public /* bridge */ void trackAction(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
        super.trackAction(paymentsAnalyticsEvent, map);
    }

    public /* bridge */ void updatePaymentHeader(@NotNull String str) {
        super.updatePaymentHeader(str);
    }
}
