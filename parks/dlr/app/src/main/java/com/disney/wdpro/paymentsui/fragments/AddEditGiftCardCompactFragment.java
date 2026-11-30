package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.method.PasswordTransformationMethod;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.Event;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\b\u0005*\u0001C\u0018\u00002\u00020\u00012\u00020\u0002:\u0001FB/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u0010\u0019R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00101R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/OnBackPressedListener;", "", "displaySecCode", "", "iconUrl", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardToEdit", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment$Flow;", "flow", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/model/DisplayCard;Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment$Flow;)V", "", "adjustRemainingBalanceLabel", "()V", "showRemoveCardLabel", "message", "showErrorLabel", "(Ljava/lang/String;)V", "reportSaveBtnAnalytic", "giftCard", "navigateToNextStep", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "isEditingGiftCard", "()Z", "removeCardFromOrder", "saveStoredValueCard", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onBackPressed", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment$Flow;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "giftCardEventListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lrm/j;", "currentView", "Lrm/j;", "Ljava/lang/String;", "", "originalAmountOnCard", "D", "com/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1", "storedValueSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1;", "GiftCardEventListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditGiftCardCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditGiftCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,602:1\n1#2:603\n*E\n"})
public final class AddEditGiftCardCompactFragment extends AddEditSVCardCompactFragment implements OnBackPressedListener {

    @Nullable
    private final DisplayCard cardToEdit;

    @Nullable
    private rm.j currentView;

    @NotNull
    private final AddEditSVCardCompactFragment.Flow flow;
    private GiftCardEventListener giftCardEventListener;

    @NotNull
    private String iconUrl;
    private double originalAmountOnCard;
    private PaymentViewModel paymentViewModel;

    @NotNull
    private final AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1 storedValueSummaryViewListener;
    private GiftCardsEntryViewModel viewModel;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\u0003H&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0018H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onAppliedAmountChange", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "addStoredValueEvent", "updatePaymentHeader", "title", "", "navigateToAddBackupPayment", "pendingNewRewardsCard", "navigateBack", "navigateToWalletFromAddStoredValueCardCard", "pendingNewStoredValueCard", "walletHeader", "navigateToPaymentCompactFromAddStoredValueCardAndCleanStack", "onLoading", "loading", "", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface GiftCardEventListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull GiftCardEventListener giftCardEventListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                GiftCardEventListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onLoading(@NotNull GiftCardEventListener giftCardEventListener, boolean z) {
                GiftCardEventListener.super.onLoading(z);
            }
        }

        void addStoredValueEvent(@Nullable DisplayCard card);

        void navigateBack();

        void navigateToAddBackupPayment(@NotNull DisplayCard pendingNewRewardsCard, @NotNull String title);

        void navigateToPaymentCompactFromAddStoredValueCardAndCleanStack();

        void navigateToWalletFromAddStoredValueCardCard(@NotNull DisplayCard pendingNewStoredValueCard, @NotNull String title, @NotNull String walletHeader);

        void onAppliedAmountChange(@NotNull DisplayCard card);

        default void onLoading(boolean loading) {
        }

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);

        void updatePaymentHeader(@NotNull String title);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AddEditSVCardCompactFragment.Flow.values().length];
            try {
                iArr[AddEditSVCardCompactFragment.Flow.EDIT_FROM_PAYMENT_DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AddEditSVCardCompactFragment.Flow.EDIT_FROM_WALLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AddEditSVCardCompactFragment.Flow.ADD_NEW_CARD_TO_ORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AddEditSVCardCompactFragment.Flow.ADD_SAVED_CARD_TO_ORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1] */
    public AddEditGiftCardCompactFragment(@Nullable Boolean bool, @NotNull String str, @Nullable DisplayCard displayCard, @NotNull AddEditSVCardCompactFragment.Flow flow) {
        super(bool);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.cardToEdit = displayCard;
        this.flow = flow;
        this.iconUrl = str;
        this.storedValueSummaryViewListener = new StoredValueTileView.StoredValueTileViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1
            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountEntered(DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                PaymentViewModel paymentViewModel = this.this$0.paymentViewModel;
                GiftCardsEntryViewModel giftCardsEntryViewModel = null;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                PaymentViewModel.validateStoredValueCard$default(paymentViewModel, card, false, 2, null);
                GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.this$0.viewModel;
                if (giftCardsEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    giftCardsEntryViewModel = giftCardsEntryViewModel2;
                }
                giftCardsEntryViewModel.updateSaveButtonStatus();
                this.this$0.adjustRemainingBalanceLabel();
            }

            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountError(DisplayCard card, String message) {
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(message, "message");
                this.this$0.showErrorLabel(message);
                GiftCardsEntryViewModel giftCardsEntryViewModel = this.this$0.viewModel;
                if (giftCardsEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel = null;
                }
                giftCardsEntryViewModel.disableSaveButton();
            }

            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountValidated(DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                GiftCardsEntryViewModel giftCardsEntryViewModel = this.this$0.viewModel;
                AddEditGiftCardCompactFragment.GiftCardEventListener giftCardEventListener = null;
                if (giftCardsEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel = null;
                }
                giftCardsEntryViewModel.setTouched(true);
                AddEditGiftCardCompactFragment.GiftCardEventListener giftCardEventListener2 = this.this$0.giftCardEventListener;
                if (giftCardEventListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                } else {
                    giftCardEventListener = giftCardEventListener2;
                }
                giftCardEventListener.onAppliedAmountChange(card);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustRemainingBalanceLabel() {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        PaymentViewModel paymentViewModel2 = null;
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        List<DisplayCard> payWithSvCards = paymentViewModel.getPayWithSvCards();
        IssuerNameEnum issuerNameEnum = IssuerNameEnum.GC;
        if (DisplayCardExtensionsKt.howManyOfWhatType(payWithSvCards, issuerNameEnum) == 0) {
            hideAppliedTotalLabel$dpay_ui_release();
            return;
        }
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel3 = null;
        }
        if (!DoubleExtensionsKt.isNotPositive((Double) paymentViewModel3.remainingAmountToPay().getValue())) {
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            showRemainingBalanceLabel$dpay_ui_release((Double) paymentViewModel2.remainingAmountToPay().getValue());
            return;
        }
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel5 = null;
        }
        Collection collection = (Collection) paymentViewModel5.getDisplayCreditCards().getValue();
        if (collection == null || collection.isEmpty() || CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired()) {
            showAppliedTotalLabel$dpay_ui_release(issuerNameEnum);
            GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
            if (giftCardsEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                giftCardsEntryViewModel = giftCardsEntryViewModel3;
            }
            giftCardsEntryViewModel.updateSaveButtonStatus();
            return;
        }
        showRemoveCardLabel();
        GiftCardsEntryViewModel giftCardsEntryViewModel4 = this.viewModel;
        if (giftCardsEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel2 = giftCardsEntryViewModel4;
        }
        giftCardsEntryViewModel2.disableSaveButton();
    }

    private final boolean isEditingGiftCard() {
        return this.cardToEdit != null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    private final void navigateToNextStep(DisplayCard giftCard) {
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        PaymentViewModel paymentViewModel3;
        GiftCardEventListener giftCardEventListener;
        GiftCardEventListener giftCardEventListener2 = null;
        if (isEditingGiftCard()) {
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            if (!paymentViewModel4.isCardPresentInStoredValueCards(giftCard)) {
                paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                if (DoubleExtensionsKt.isNotPositive((Double) paymentViewModel.remainingAmountToPay().getValue())) {
                    paymentViewModel2 = this.paymentViewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel2 = null;
                    }
                    if (!paymentViewModel2.hasCreditCardSelected()) {
                    }
                    paymentViewModel3 = this.paymentViewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel3 = null;
                    }
                    paymentViewModel3.addStoredValueCard(giftCard);
                    giftCardEventListener = this.giftCardEventListener;
                    if (giftCardEventListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    } else {
                        giftCardEventListener2 = giftCardEventListener;
                    }
                    giftCardEventListener2.navigateToPaymentCompactFromAddStoredValueCardAndCleanStack();
                    return;
                }
            }
        } else {
            paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            if (DoubleExtensionsKt.isNotPositive((Double) paymentViewModel.remainingAmountToPay().getValue())) {
                paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel2 = null;
                }
                if (!paymentViewModel2.hasCreditCardSelected() || !CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired()) {
                    paymentViewModel3 = this.paymentViewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel3 = null;
                    }
                    paymentViewModel3.addStoredValueCard(giftCard);
                    giftCardEventListener = this.giftCardEventListener;
                    if (giftCardEventListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    } else {
                        giftCardEventListener2 = giftCardEventListener;
                    }
                    giftCardEventListener2.navigateToPaymentCompactFromAddStoredValueCardAndCleanStack();
                    return;
                }
                PaymentViewModel paymentViewModel5 = this.paymentViewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel5 = null;
                }
                if (paymentViewModel5.shouldNavigateToTheWalletFromAddStoredValueCard()) {
                    GiftCardEventListener giftCardEventListener3 = this.giftCardEventListener;
                    if (giftCardEventListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    } else {
                        giftCardEventListener2 = giftCardEventListener3;
                    }
                    giftCardEventListener2.navigateToWalletFromAddStoredValueCardCard(giftCard, PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_backup_payment"), PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_select_one_of_your_saved_payment_methods"));
                    return;
                }
                GiftCardEventListener giftCardEventListener4 = this.giftCardEventListener;
                if (giftCardEventListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                } else {
                    giftCardEventListener2 = giftCardEventListener4;
                }
                giftCardEventListener2.navigateToAddBackupPayment(giftCard, PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_enter_backup_payment"));
                return;
            }
        }
        giftCard.setTouched(true);
        giftCard.setSelected(true);
        PaymentViewModel paymentViewModel6 = this.paymentViewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel6 = null;
        }
        paymentViewModel6.addStoredValueCard(giftCard);
        GiftCardEventListener giftCardEventListener5 = this.giftCardEventListener;
        if (giftCardEventListener5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
        } else {
            giftCardEventListener2 = giftCardEventListener5;
        }
        giftCardEventListener2.navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreateView$lambda$0$10(final AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, rm.j jVar, final DisplayCard displayCard) throws NoWhenBranchMatchedException, IOException {
        GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardCompactFragment.viewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        if (!giftCardsEntryViewModel.getIsEditMode()) {
            PaymentViewModel paymentViewModel = addEditGiftCardCompactFragment.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            String cardToken = displayCard.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
            if (paymentViewModel.isCardInWalletOrOrder(cardToken)) {
                GiftCardsEntryViewModel giftCardsEntryViewModel3 = addEditGiftCardCompactFragment.viewModel;
                if (giftCardsEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel3 = null;
                }
                giftCardsEntryViewModel3.setDuplicate(true);
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
                Context context = addEditGiftCardCompactFragment.getContext();
                shopDisneyContentAwareTextField.setErrorMessage(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_duplicate_error") : null);
                jVar.svCardNumberField.showNotValid(true);
                GiftCardsEntryViewModel giftCardsEntryViewModel4 = addEditGiftCardCompactFragment.viewModel;
                if (giftCardsEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    giftCardsEntryViewModel2 = giftCardsEntryViewModel4;
                }
                giftCardsEntryViewModel2.disableSaveButton();
                return;
            }
        }
        GiftCardsEntryViewModel giftCardsEntryViewModel5 = addEditGiftCardCompactFragment.viewModel;
        if (giftCardsEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel5 = null;
        }
        giftCardsEntryViewModel5.setDuplicate(false);
        jVar.svCardNumberField.setHelperText(null);
        if (DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
            PaymentViewModel paymentViewModel2 = addEditGiftCardCompactFragment.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            Double d = (Double) paymentViewModel2.remainingAmountToPay().getValue();
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                displayCard.setAppliedAmount(dDoubleValue >= displayCard.getBalance() ? displayCard.getBalance() : dDoubleValue);
                if (DoubleExtensionsKt.isNotPositive(Double.valueOf(dDoubleValue))) {
                    GiftCardEventListener giftCardEventListener = addEditGiftCardCompactFragment.giftCardEventListener;
                    if (giftCardEventListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        giftCardEventListener = null;
                    }
                    giftCardEventListener.trackAction(PaymentsAnalyticsEvent.giftcardfullvalue, MapsKt.emptyMap());
                } else {
                    GiftCardEventListener giftCardEventListener2 = addEditGiftCardCompactFragment.giftCardEventListener;
                    if (giftCardEventListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        giftCardEventListener2 = null;
                    }
                    giftCardEventListener2.trackAction(PaymentsAnalyticsEvent.giftcardpartialvalue, MapsKt.emptyMap());
                }
            }
        }
        List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
        GiftCardsEntryViewModel giftCardsEntryViewModel6 = addEditGiftCardCompactFragment.viewModel;
        if (giftCardsEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel6 = null;
        }
        String iconUrl = giftCardsEntryViewModel6.getIconUrl();
        AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1 addEditGiftCardCompactFragment$storedValueSummaryViewListener$1 = addEditGiftCardCompactFragment.storedValueSummaryViewListener;
        PaymentViewModel paymentViewModel3 = addEditGiftCardCompactFragment.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel3 = null;
        }
        addEditGiftCardCompactFragment.loadStoredValueData(listListOfNotNull, iconUrl, addEditGiftCardCompactFragment$storedValueSummaryViewListener$1, true ^ PaymentViewModelKt.canAddMoreStoredValueCards(paymentViewModel3));
        if (displayCard.isLocked()) {
            GiftCardEventListener giftCardEventListener3 = addEditGiftCardCompactFragment.giftCardEventListener;
            if (giftCardEventListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                giftCardEventListener3 = null;
            }
            giftCardEventListener3.onError(PaymentCopyTextKt.paymentCopy((Fragment) addEditGiftCardCompactFragment, "payment_gift_card_locked_title"), PaymentCopyTextKt.paymentCopy((Fragment) addEditGiftCardCompactFragment, "payment_gift_card_locked_subtitle"), null);
            jVar.removeCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.y2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$10$1(this.a, displayCard, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$10$1(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, DisplayCard displayCard, View view) {
        PaymentViewModel paymentViewModel = addEditGiftCardCompactFragment.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        Intrinsics.checkNotNull(displayCard);
        paymentViewModel.unlockGiftCard(displayCard);
        addEditGiftCardCompactFragment.removeCardFromOrder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$11(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, View view) {
        GiftCardEventListener giftCardEventListener = addEditGiftCardCompactFragment.giftCardEventListener;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        giftCardEventListener.trackAction(PaymentsAnalyticsEvent.SaveAddedCard, MapsKt.emptyMap());
        addEditGiftCardCompactFragment.saveStoredValueCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$2(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, Boolean bool) {
        GiftCardEventListener giftCardEventListener = addEditGiftCardCompactFragment.giftCardEventListener;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        Intrinsics.checkNotNull(bool);
        giftCardEventListener.onLoading(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$3(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, Double d) {
        PaymentViewModel paymentViewModel = addEditGiftCardCompactFragment.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            PaymentViewModel paymentViewModel3 = addEditGiftCardCompactFragment.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            if (paymentViewModel2.getReadyStatus().getValue() != null) {
                addEditGiftCardCompactFragment.adjustRemainingBalanceLabel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$4(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        addEditGiftCardCompactFragment.reportSaveBtnAnalytic();
        GiftCardEventListener giftCardEventListener = addEditGiftCardCompactFragment.giftCardEventListener;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        giftCardEventListener.addStoredValueEvent(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$5(rm.j jVar, Boolean bool) {
        Button button = jVar.svSavePaymentCard;
        Intrinsics.checkNotNull(bool);
        button.setEnabled(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$6(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$7(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, rm.j jVar, Throwable th) {
        if (th != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardCompactFragment.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            if (!Intrinsics.areEqual(giftCardsEntryViewModel.getPaymentErrorCodeFromBackend(), PaymentsAnalyticsEventKt.E400)) {
                GiftCardEventListener giftCardEventListener = addEditGiftCardCompactFragment.giftCardEventListener;
                if (giftCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener = null;
                }
                giftCardEventListener.onError("", "", th);
            }
            Map<String, String> analyticsContextMap = addEditGiftCardCompactFragment.getAnalyticsContextMap();
            Context context = addEditGiftCardCompactFragment.getContext();
            String strPaymentCopy = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_card_num_error") : null;
            com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
            PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, strPaymentCopy, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E400, kVar);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Context context2 = addEditGiftCardCompactFragment.getContext();
            shopDisneyContentAwareTextField.setHelperText(context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_card_num_error") : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).crashHelper.recordCustomEvent("Failed to Tokenize GC", "Tokenize failure", linkedHashMap);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = jVar.svCardNumberField;
            Context context3 = addEditGiftCardCompactFragment.getContext();
            shopDisneyContentAwareTextField2.setErrorMessage(context3 != null ? PaymentCopyTextKt.paymentCopy(context3, "payment_card_num_error") : null);
            jVar.svCardNumberField.showNotValid(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$8(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, rm.j jVar, Throwable th) {
        if (th != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardCompactFragment.viewModel;
            String strPaymentCopy = null;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = giftCardsEntryViewModel.getErrorCard();
            if (errorCard != null) {
                if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.DECLINE)) {
                    Map<String, String> analyticsContextMap = addEditGiftCardCompactFragment.getAnalyticsContextMap();
                    Context context = addEditGiftCardCompactFragment.getContext();
                    String strPaymentCopy2 = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_balance_lookup_error") : null;
                    com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, strPaymentCopy2, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E602, kVar);
                    Context context2 = addEditGiftCardCompactFragment.getContext();
                    if (context2 != null) {
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(context2, "payment_balance_lookup_error");
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.INACTIVE_ACCOUNT)) {
                    Map<String, String> analyticsContextMap2 = addEditGiftCardCompactFragment.getAnalyticsContextMap();
                    Context context3 = addEditGiftCardCompactFragment.getContext();
                    String strPaymentCopy3 = context3 != null ? PaymentCopyTextKt.paymentCopy(context3, "payment_invalid_card_balance") : null;
                    com.disney.wdpro.analytics.k kVar2 = ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(kVar2, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, strPaymentCopy3, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E603, kVar2);
                    Context context4 = addEditGiftCardCompactFragment.getContext();
                    if (context4 != null) {
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(context4, "payment_invalid_card_balance");
                    }
                } else if (errorCard.getValue().getAmount() != null && DoubleExtensionsKt.isNotPositive(errorCard.getValue().getAmount())) {
                    Map<String, String> analyticsContextMap3 = addEditGiftCardCompactFragment.getAnalyticsContextMap();
                    String strPaymentCopy4 = PaymentCopyTextKt.paymentCopy((Fragment) addEditGiftCardCompactFragment, "zeroDollarErrorContent");
                    com.disney.wdpro.analytics.k kVar3 = ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(kVar3, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap3, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, strPaymentCopy4, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E601, kVar3);
                    Context context5 = addEditGiftCardCompactFragment.getContext();
                    if (context5 != null) {
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(context5, "payment_zero_dollar_error");
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.SYSTEM_FAILURE)) {
                    Map<String, String> analyticsContextMap4 = addEditGiftCardCompactFragment.getAnalyticsContextMap();
                    String strPaymentCopy5 = PaymentCopyTextKt.paymentCopy((Fragment) addEditGiftCardCompactFragment, "payment_balance_lookup_error");
                    GiftCardsEntryViewModel giftCardsEntryViewModel2 = addEditGiftCardCompactFragment.viewModel;
                    if (giftCardsEntryViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        giftCardsEntryViewModel2 = null;
                    }
                    String paymentErrorCodeFromBackend = giftCardsEntryViewModel2.getPaymentErrorCodeFromBackend();
                    com.disney.wdpro.analytics.k kVar4 = ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(kVar4, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap4, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, strPaymentCopy5, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, paymentErrorCodeFromBackend, kVar4);
                    Context context6 = addEditGiftCardCompactFragment.getContext();
                    if (context6 != null) {
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(context6, "payment_balance_lookup_error");
                    }
                } else {
                    Map<String, String> analyticsContextMap5 = addEditGiftCardCompactFragment.getAnalyticsContextMap();
                    String strPaymentCopy6 = PaymentCopyTextKt.paymentCopy((Fragment) addEditGiftCardCompactFragment, "payment_balance_lookup_error");
                    GiftCardsEntryViewModel giftCardsEntryViewModel3 = addEditGiftCardCompactFragment.viewModel;
                    if (giftCardsEntryViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        giftCardsEntryViewModel3 = null;
                    }
                    String paymentErrorCodeFromBackend2 = giftCardsEntryViewModel3.getPaymentErrorCodeFromBackend();
                    com.disney.wdpro.analytics.k kVar5 = ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(kVar5, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap5, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, strPaymentCopy6, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, paymentErrorCodeFromBackend2, kVar5);
                    Context context7 = addEditGiftCardCompactFragment.getContext();
                    if (context7 != null) {
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(context7, "payment_balance_lookup_error");
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditGiftCardCompactFragment).crashHelper.recordCustomEvent("Failed to get GC Balance", "Balance Inquiry failure", linkedHashMap);
            jVar.svCardNumberField.showNotValid(true, strPaymentCopy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$9(rm.j jVar, String str) {
        jVar.svCardNumberField.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$2(rm.j jVar, AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, View view, boolean z) {
        GiftCardsEntryViewModel giftCardsEntryViewModel;
        Editable text = jVar.svCardNumberField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String strReplace = new Regex("\\s").replace(text, "");
        if (z) {
            com.disney.wdpro.support.util.u.i(jVar.svCardNumberField.getEditText());
            jVar.svCardNumberField.clear();
            jVar.svSecurityCodeField.clear();
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "svCardNumberField");
            addEditGiftCardCompactFragment.clearFloatingLabel(shopDisneyContentAwareTextField);
            return;
        }
        if (!CardValidator.INSTANCE.validateSvCardNumber(strReplace)) {
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = jVar.svCardNumberField;
            Context context = addEditGiftCardCompactFragment.getContext();
            shopDisneyContentAwareTextField2.setHelperText(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_card_num_error") : null);
            jVar.svCardNumberField.showNotValid(true);
            return;
        }
        GiftCardEventListener giftCardEventListener = addEditGiftCardCompactFragment.giftCardEventListener;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        giftCardEventListener.trackAction(PaymentsAnalyticsEvent.SaveAddedGiftCard, MapsKt.emptyMap());
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = addEditGiftCardCompactFragment.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        } else {
            giftCardsEntryViewModel = giftCardsEntryViewModel2;
        }
        Editable text2 = jVar.svCardNumberField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String strReplace2 = new Regex("\\s").replace(text2, "");
        CardTypeEnum cardTypeEnum = CardTypeEnum.GIFT_CARD;
        Boolean displaySecCode = addEditGiftCardCompactFragment.getDisplaySecCode();
        GiftCardsEntryViewModel.getTokenizedCard$dpay_ui_release$default(giftCardsEntryViewModel, strReplace2, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$3(rm.j jVar, AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, View view, boolean z) {
        Editable text = jVar.svSecurityCodeField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String strReplace = new Regex("\\s").replace(text, "");
        if (z) {
            com.disney.wdpro.support.util.u.i(jVar.svSecurityCodeField.getEditText());
            jVar.svSecurityCodeField.clear();
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "svSecurityCodeField");
            addEditGiftCardCompactFragment.clearFloatingLabel(shopDisneyContentAwareTextField);
            return;
        }
        if (CardValidator.INSTANCE.validateGiftCardEan(strReplace)) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardCompactFragment.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            giftCardsEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release(jVar.svSecurityCodeField.getEditText().getText().toString());
            return;
        }
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = jVar.svSecurityCodeField;
        Context contextRequireContext = addEditGiftCardCompactFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        shopDisneyContentAwareTextField2.setHelperText(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_card_ean_error"));
        jVar.svSecurityCodeField.showNotValid(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$4(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardCompactFragment.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.updateSecurityCode(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeCardFromOrder() {
        GiftCardEventListener giftCardEventListener = this.giftCardEventListener;
        GiftCardEventListener giftCardEventListener2 = null;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        giftCardEventListener.trackAction(PaymentsAnalyticsEvent.GiftCardDeleted, MapsKt.emptyMap());
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        String token = giftCardsEntryViewModel.getToken();
        if (token == null) {
            token = "";
        }
        paymentViewModel.removeStoredValueCard(token);
        GiftCardEventListener giftCardEventListener3 = this.giftCardEventListener;
        if (giftCardEventListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
        } else {
            giftCardEventListener2 = giftCardEventListener3;
        }
        giftCardEventListener2.navigateBack();
    }

    private final void reportSaveBtnAnalytic() {
        TextView textView;
        CharSequence text;
        TextView textView2;
        CharSequence text2;
        TextView textView3;
        CharSequence text3;
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        String string = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        if (giftCardsEntryViewModel.getIsEditMode()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.GiftCardPaymentReviewed;
            GiftCardEventListener giftCardEventListener = this.giftCardEventListener;
            if (giftCardEventListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                giftCardEventListener = null;
            }
            rm.j jVar = get_binding();
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithPaymentPromptMessage(linkedHashMap, paymentsAnalyticsEvent, giftCardEventListener, (jVar == null || (textView3 = jVar.appliedBalanceStatusLabel) == null || (text3 = textView3.getText()) == null) ? null : text3.toString());
        }
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (DoubleExtensionsKt.isNotPositive((Double) paymentViewModel.remainingAmountToPay().getValue())) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            PaymentsAnalyticsEvent paymentsAnalyticsEvent2 = PaymentsAnalyticsEvent.FullValueGiftCardAdded;
            GiftCardEventListener giftCardEventListener2 = this.giftCardEventListener;
            if (giftCardEventListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                giftCardEventListener2 = null;
            }
            rm.j jVar2 = get_binding();
            if (jVar2 != null && (textView2 = jVar2.appliedBalanceStatusLabel) != null && (text2 = textView2.getText()) != null) {
                string = text2.toString();
            }
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithPaymentPromptMessage(linkedHashMap2, paymentsAnalyticsEvent2, giftCardEventListener2, string);
            return;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        PaymentsAnalyticsEvent paymentsAnalyticsEvent3 = PaymentsAnalyticsEvent.PartialValueGiftCardAdded;
        GiftCardEventListener giftCardEventListener3 = this.giftCardEventListener;
        if (giftCardEventListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener3 = null;
        }
        rm.j jVar3 = get_binding();
        if (jVar3 != null && (textView = jVar3.appliedBalanceStatusLabel) != null && (text = textView.getText()) != null) {
            string = text.toString();
        }
        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithPaymentPromptMessage(linkedHashMap3, paymentsAnalyticsEvent3, giftCardEventListener3, string);
    }

    private final void saveStoredValueCard() {
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.saveCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorLabel(String message) {
        TextView textView;
        TextView textView2;
        rm.j jVar = this.currentView;
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(8);
        }
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        paymentViewModel.adjustRemainingBalance();
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel3 = null;
        }
        Double d = (Double) paymentViewModel3.remainingAmountToPay().getValue();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = d != null ? d.doubleValue() : 0.0d;
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel2 = null;
        }
        DisplayCard displayCard = (DisplayCard) giftCardsEntryViewModel2.getAppliedCardBalance().getValue();
        if (dDoubleValue2 > (displayCard != null ? displayCard.getBalance() : 0.0d)) {
            GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
            if (giftCardsEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                giftCardsEntryViewModel = giftCardsEntryViewModel3;
            }
            DisplayCard displayCard2 = (DisplayCard) giftCardsEntryViewModel.getAppliedCardBalance().getValue();
            if (displayCard2 != null) {
                dDoubleValue = displayCard2.getBalance();
            }
        } else {
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            Double d2 = (Double) paymentViewModel2.remainingAmountToPay().getValue();
            if (d2 != null) {
                dDoubleValue = d2.doubleValue();
            }
        }
        String strApplyContentTemplateArgs = PaymentCopyTextKt.applyContentTemplateArgs(message, Double.valueOf(dDoubleValue));
        rm.j jVar2 = this.currentView;
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        int iIndexOf$default = StringsKt.indexOf$default(strApplyContentTemplateArgs, "\n", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            iIndexOf$default = 0;
        }
        textView.setVisibility(0);
        SpannableString spannableString = new SpannableString(strApplyContentTemplateArgs);
        spannableString.setSpan(new StyleSpan(1), iIndexOf$default, strApplyContentTemplateArgs.length(), 18);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        textView.setTextColor(textView.getResources().getColor(com.disney.wdpro.b.payment_error));
        textView.setVisibility(0);
    }

    private final void showRemoveCardLabel() {
        TextView textView;
        TextView textView2;
        rm.j jVar = this.currentView;
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(0);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView2.setText(PaymentCopyTextKt.paymentCopyAsHtml(contextRequireContext, "payment_remove_credit_card_button", new Object[0]), TextView.BufferType.SPANNABLE);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.w2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditGiftCardCompactFragment.showRemoveCardLabel$lambda$0$0(this.a, view);
                }
            });
        }
        rm.j jVar2 = this.currentView;
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        Context context = textView.getContext();
        textView.setText(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_remove_credit_card_label") : null);
        textView.setTextColor(textView.getResources().getColor(com.disney.wdpro.b.payment_dark_label));
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRemoveCardLabel$lambda$0$0(AddEditGiftCardCompactFragment addEditGiftCardCompactFragment, View view) {
        PaymentViewModel paymentViewModel = addEditGiftCardCompactFragment.paymentViewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = addEditGiftCardCompactFragment.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel = giftCardsEntryViewModel2;
        }
        giftCardsEntryViewModel.updateSaveButtonStatus();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        GiftCardEventListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof GiftCardEventListener) {
                this.giftCardEventListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement giftCardEventListener");
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.OnBackPressedListener
    public boolean onBackPressed() {
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        if (giftCardsEntryViewModel.getIsEditMode()) {
            GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
            if (giftCardsEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel2 = null;
            }
            DisplayCard displayCard = (DisplayCard) giftCardsEntryViewModel2.getAppliedCardBalance().getValue();
            if (displayCard != null) {
                displayCard.setAppliedAmount(displayCard.getOriginalAmountOnCard());
                GiftCardEventListener giftCardEventListener = this.giftCardEventListener;
                if (giftCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener = null;
                }
                giftCardEventListener.onAppliedAmountChange(displayCard);
                PaymentViewModel paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                PaymentViewModel.validateStoredValueCard$default(paymentViewModel, displayCard, false, 2, null);
            }
        } else {
            GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
            if (giftCardsEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel3 = null;
            }
            DisplayCard displayCard2 = (DisplayCard) giftCardsEntryViewModel3.getAppliedCardBalance().getValue();
            if (displayCard2 != null) {
                PaymentViewModel paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel2 = null;
                }
                PaymentViewModel.invalidateStoredValueCard$default(paymentViewModel2, displayCard2, false, 2, null);
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (GiftCardsEntryViewModel) androidx.lifecycle.v1.d(this, getViewModelFactory()).a(GiftCardsEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.setIconUrl(this.iconUrl);
        DisplayCard displayCard = this.cardToEdit;
        if (displayCard != null) {
            this.originalAmountOnCard = displayCard.getAppliedAmount();
            GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
            if (giftCardsEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                giftCardsEntryViewModel2 = giftCardsEntryViewModel3;
            }
            giftCardsEntryViewModel2.setCardToEdit(displayCard, getDisplaySecCode());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:97:0x0297  */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        String strPaymentCopy;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditGCFrag", AddEditGiftCardCompactFragment.class.getName());
        super.onCreateView(inflater, container, savedInstanceState);
        final rm.j jVar = get_binding();
        this.currentView = jVar;
        if (jVar != null) {
            jVar.removeCardButton.setVisibility(this.cardToEdit == null ? 8 : 0);
            int i = WhenMappings.$EnumSwitchMapping$0[this.flow.ordinal()];
            if (i == 1) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_card_label"));
                GiftCardEventListener giftCardEventListener = this.giftCardEventListener;
                if (giftCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener = null;
                }
                giftCardEventListener.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_gift_card"));
            } else if (i == 2) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_card_from_wallet_label"));
                GiftCardEventListener giftCardEventListener2 = this.giftCardEventListener;
                if (giftCardEventListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener2 = null;
                }
                giftCardEventListener2.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_gift_card"));
            } else if (i == 3) {
                jVar.removeCardButton.setVisibility(8);
                GiftCardEventListener giftCardEventListener3 = this.giftCardEventListener;
                if (giftCardEventListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener3 = null;
                }
                giftCardEventListener3.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_gift_card"));
                PaymentViewModel paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                if (paymentViewModel.isUserLoggedIn()) {
                    TextView textView = jVar.creditSaveCardToProfileHint;
                    CardValidator cardValidator = CardValidator.INSTANCE;
                    String saveToProfileSubLabel = cardValidator.getSaveToProfileSubLabel();
                    if (saveToProfileSubLabel == null) {
                        saveToProfileSubLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info");
                    }
                    textView.setText(saveToProfileSubLabel);
                    textView.setVisibility(0);
                    TextView textView2 = jVar.creditSaveCardToProfileDisclaimer;
                    String saveToProfileDisclaimer = cardValidator.getSaveToProfileDisclaimer();
                    if (saveToProfileDisclaimer == null) {
                        saveToProfileDisclaimer = "";
                    }
                    textView2.setText(saveToProfileDisclaimer);
                    textView2.setVisibility(0);
                    jVar.storedValueCardSaveToProfile.setVisibility(0);
                }
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                jVar.removeCardButton.setVisibility(8);
                GiftCardEventListener giftCardEventListener4 = this.giftCardEventListener;
                if (giftCardEventListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener4 = null;
                }
                giftCardEventListener4.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_gift_card"));
            }
            List<com.disney.wdpro.support.input.validation.e> validators = jVar.svCardNumberField.getValidators();
            GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            validators.add(giftCardsEntryViewModel.getGiftCardValidator());
            List<com.disney.wdpro.support.input.validation.e> validators2 = jVar.svSecurityCodeField.getValidators();
            GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
            if (giftCardsEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel2 = null;
            }
            validators2.add(giftCardsEntryViewModel2.getSecurityCodeValidator());
            GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
            if (giftCardsEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel3 = null;
            }
            giftCardsEntryViewModel3.isLoading().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.d3
                public final void onChanged(Object obj) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$2(this.a, (Boolean) obj);
                }
            });
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            paymentViewModel2.remainingAmountToPay().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.e3
                public final void onChanged(Object obj) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$3(this.a, (Double) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel4 = this.viewModel;
            if (giftCardsEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel4 = null;
            }
            giftCardsEntryViewModel4.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.f3
                public final Object invoke(Object obj) {
                    return AddEditGiftCardCompactFragment.onCreateView$lambda$0$4(this.a, (DisplayCard) obj);
                }
            }));
            GiftCardsEntryViewModel giftCardsEntryViewModel5 = this.viewModel;
            if (giftCardsEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel5 = null;
            }
            giftCardsEntryViewModel5.getSaveButtonEnabled().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.g3
                public final void onChanged(Object obj) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$5(jVar, (Boolean) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel6 = this.viewModel;
            if (giftCardsEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel6 = null;
            }
            giftCardsEntryViewModel6.getShouldLockRadios().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.h3
                public final void onChanged(Object obj) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$6((Boolean) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel7 = this.viewModel;
            if (giftCardsEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel7 = null;
            }
            giftCardsEntryViewModel7.getTokenizeError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.i3
                public final void onChanged(Object obj) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$7(this.a, jVar, (Throwable) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel8 = this.viewModel;
            if (giftCardsEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel8 = null;
            }
            giftCardsEntryViewModel8.getCardBalanceError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.j3
                public final void onChanged(Object obj) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$8(this.a, jVar, (Throwable) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel9 = this.viewModel;
            if (giftCardsEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel9 = null;
            }
            giftCardsEntryViewModel9.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.k3
                public final void onChanged(Object obj) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$9(jVar, (String) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel10 = this.viewModel;
            if (giftCardsEntryViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel10 = null;
            }
            giftCardsEntryViewModel10.getAppliedCardBalance().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.l3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException, IOException {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$10(this.a, jVar, (DisplayCard) obj);
                }
            });
            jVar.svSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.x2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$0$11(this.a, view);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            editText.setTypeface(Typeface.DEFAULT);
            editText.setTransformationMethod(new PasswordTransformationMethod());
            editText.setInputType(2);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(8)});
            jVar.svSecurityCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_ean_label"));
            jVar.svSecurityCodeField.setContentLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_ean_label_content"));
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svSecurityCodeField;
            CardValidator cardValidator2 = CardValidator.INSTANCE;
            ContentCopyData contentCopyData = cardValidator2.getContentCopyData();
            if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getEanErrorMessage(contentCopyData)) == null) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_ean_error");
            }
            shopDisneyContentAwareTextField.setErrorMessage(strPaymentCopy);
            if (cardValidator2.getFinancialSettingsHelper().getShowWallet() && cardValidator2.getFinancialSettingsHelper().getGiftWalletLimit() == 0) {
                jVar.storedValueCardSaveToProfileLayout.setVisibility(8);
            } else if (cardValidator2.getFinancialSettingsHelper().getShowWallet()) {
                PaymentViewModel paymentViewModel3 = this.paymentViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel3 = null;
                }
                if (PaymentViewModelKt.canAddMoreGiftCards(paymentViewModel3)) {
                    LinearLayout linearLayout = jVar.storedValueCardSaveToProfileLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout, "storedValueCardSaveToProfileLayout");
                    DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, true, false, 2, (Object) null);
                } else {
                    LinearLayout linearLayout2 = jVar.storedValueCardSaveToProfileLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout2, "storedValueCardSaveToProfileLayout");
                    DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout2, false, false, 2, (Object) null);
                }
            } else {
                LinearLayout linearLayout3 = jVar.storedValueCardSaveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "storedValueCardSaveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout3, true, false, 2, (Object) null);
            }
        }
        rm.j jVar2 = this.currentView;
        if (jVar2 != null) {
            return jVar2.b();
        }
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        DisplayCard displayCard;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final rm.j jVar = this.currentView;
        GiftCardEventListener giftCardEventListener = null;
        if (jVar != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            String securityCode = giftCardsEntryViewModel.getSecurityCode();
            if (securityCode != null) {
                jVar.svSecurityCodeField.setText(securityCode);
            }
            jVar.removeCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.z2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.removeCardFromOrder();
                }
            });
            jVar.svCardNumberField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.a3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardCompactFragment.onViewCreated$lambda$0$2(jVar, this, view2, z);
                }
            });
            jVar.svSecurityCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.b3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardCompactFragment.onViewCreated$lambda$0$3(jVar, this, view2, z);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.c3
                public final Object invoke(Object obj) {
                    return AddEditGiftCardCompactFragment.onViewCreated$lambda$0$4(this.a, (String) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
            if (giftCardsEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel2 = null;
            }
            if (giftCardsEntryViewModel2.getIsEditMode()) {
                GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
                if (giftCardsEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel3 = null;
                }
                Event event = (Event) giftCardsEntryViewModel3.getCardToSave().getValue();
                Double dValueOf = (event == null || (displayCard = (DisplayCard) event.peekContent()) == null) ? null : Double.valueOf(displayCard.getAppliedAmount());
                PaymentViewModel paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                if (Intrinsics.areEqual(dValueOf, paymentViewModel.getOrderAmount())) {
                    GiftCardEventListener giftCardEventListener2 = this.giftCardEventListener;
                    if (giftCardEventListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        giftCardEventListener2 = null;
                    }
                    giftCardEventListener2.trackAction(PaymentsAnalyticsEvent.giftcardreviewpayment, MapsKt.emptyMap());
                } else {
                    GiftCardEventListener giftCardEventListener3 = this.giftCardEventListener;
                    if (giftCardEventListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        giftCardEventListener3 = null;
                    }
                    giftCardEventListener3.trackAction(PaymentsAnalyticsEvent.giftcardreviewpaymentpartial, MapsKt.emptyMap());
                }
            } else {
                GiftCardEventListener giftCardEventListener4 = this.giftCardEventListener;
                if (giftCardEventListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener4 = null;
                }
                giftCardEventListener4.trackAction(PaymentsAnalyticsEvent.checkoutpaymentaddgiftcard, MapsKt.emptyMap());
            }
        }
        GiftCardEventListener giftCardEventListener5 = this.giftCardEventListener;
        if (giftCardEventListener5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
        } else {
            giftCardEventListener = giftCardEventListener5;
        }
        giftCardEventListener.updatePaymentHeader("Add a Gift Card");
    }

    public /* synthetic */ AddEditGiftCardCompactFragment(Boolean bool, String str, DisplayCard displayCard, AddEditSVCardCompactFragment.Flow flow, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, (i & 4) != 0 ? null : displayCard, (i & 8) != 0 ? AddEditSVCardCompactFragment.Flow.ADD_NEW_CARD_TO_ORDER : flow);
    }
}
