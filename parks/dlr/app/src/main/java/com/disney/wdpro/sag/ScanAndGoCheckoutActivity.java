package com.disney.wdpro.sag;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity;
import com.disney.wdpro.sag.checkout.CheckoutFragment;
import com.disney.wdpro.sag.checkout.PaymentWidgetHandler;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.anim.e;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u0000 12\u00020\u00012\u00020\u00022\u00020\u0003:\u00011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J,\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u0012H\u0016J\"\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J \u0010&\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016J\u001a\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+H\u0016J$\u0010,\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0.H\u0016J\b\u0010/\u001a\u00020\u0014H\u0002J\b\u00100\u001a\u00020\u0014H\u0002R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/wdpro/sag/ScanAndGoCheckoutActivity;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseActivity;", "Lcom/disney/wdpro/sag/checkout/CheckoutFragment$ConfirmAndPurchaseFragmentListener;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "<init>", "()V", "paymentWidgetHandler", "Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "getPaymentWidgetHandler", "()Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;", "setPaymentWidgetHandler", "(Lcom/disney/wdpro/sag/checkout/PaymentWidgetHandler;)V", "onReadyToProcessTimer", "Landroid/os/CountDownTimer;", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "ready", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "successfulCheckout", "onAppliedAmountChange", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onCanModifyAmount", "onCardsProcessed", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "error", "", "canRetry", "onError", "title", "", "subtitle", "onReadyToProcess", "onSessionLoaded", "loaded", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "", "setTimer", "restartTimer", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoCheckoutActivity extends ScanAndGoBaseActivity implements CheckoutFragment.ConfirmAndPurchaseFragmentListener, PaymentFragment.OnPaymentReadyListener {
    private static final long ON_READY_TO_PROCESS_DELAY = 500;
    private static final long ON_READ_TO_PROCESS_TICK_INTERVAL = 100;

    @NotNull
    private static final String STACK_TITLE_KEY = "CHECKOUT_STACK_TITLE";
    public static final int SUCCESSFUL_CHECKOUT = 100;

    @Nullable
    private List<BasicCardDetails> cards;

    @Nullable
    private CountDownTimer onReadyToProcessTimer;

    @Inject
    public PaymentWidgetHandler paymentWidgetHandler;
    private boolean ready;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/ScanAndGoCheckoutActivity$Companion;", "", "<init>", "()V", "SUCCESSFUL_CHECKOUT", "", "STACK_TITLE_KEY", "", "ON_READY_TO_PROCESS_DELAY", "", "ON_READ_TO_PROCESS_TICK_INTERVAL", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "fragment", "Landroidx/fragment/app/Fragment;", "requestCode", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @NotNull Fragment fragment, int requestCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intent intent = new Intent(context, (Class<?>) ScanAndGoCheckoutActivity.class);
            intent.putExtra(ScanAndGoCheckoutActivity.STACK_TITLE_KEY, context.getString(R.string.scanngo_title));
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.addFlags(67108864);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).r(fragment).v(requestCode).withAnimations(new e()).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    private final void restartTimer() {
        CountDownTimer countDownTimer = this.onReadyToProcessTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer.start();
        }
    }

    private final void setTimer() {
        if (this.onReadyToProcessTimer == null) {
            this.onReadyToProcessTimer = new CountDownTimer() { // from class: com.disney.wdpro.sag.ScanAndGoCheckoutActivity.setTimer.1
                {
                    super(500L, ScanAndGoCheckoutActivity.ON_READ_TO_PROCESS_TICK_INTERVAL);
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    ScanAndGoCheckoutActivity.this.getPaymentWidgetHandler().onReadyToProcess(ScanAndGoCheckoutActivity.this.ready, ScanAndGoCheckoutActivity.this.cards);
                    cancel();
                }

                @Override // android.os.CountDownTimer
                public void onTick(long p0) {
                }
            };
        }
    }

    @NotNull
    public final PaymentWidgetHandler getPaymentWidgetHandler() {
        PaymentWidgetHandler paymentWidgetHandler = this.paymentWidgetHandler;
        if (paymentWidgetHandler != null) {
            return paymentWidgetHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentWidgetHandler");
        return null;
    }

    public void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        getPaymentWidgetHandler().onAppliedAmountChange(card);
    }

    public void onCanModifyAmount(boolean ready) {
        getPaymentWidgetHandler().onCanModifyAmount(ready);
    }

    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
        getPaymentWidgetHandler().onCardsProcessed(processed, cards, error);
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(CheckoutFragment.INSTANCE.createNavigationEntry());
        }
    }

    public void onError(@NotNull String title, @NotNull String subtitle, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        getPaymentWidgetHandler().onError(title, subtitle, error);
    }

    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards) {
        this.ready = ready;
        this.cards = cards;
        setTimer();
        restartTimer();
    }

    public void onSessionLoaded(boolean loaded, @Nullable Throwable error) {
        getPaymentWidgetHandler().onSessionLoaded(loaded, error);
    }

    public void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getPaymentWidgetHandler().onUserEvent(event);
    }

    public final void setPaymentWidgetHandler(@NotNull PaymentWidgetHandler paymentWidgetHandler) {
        Intrinsics.checkNotNullParameter(paymentWidgetHandler, "<set-?>");
        this.paymentWidgetHandler = paymentWidgetHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.checkout.CheckoutFragment.ConfirmAndPurchaseFragmentListener
    public void successfulCheckout() {
        setResult(100);
    }

    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getPaymentWidgetHandler().trackAction(event, contextMap);
    }
}
