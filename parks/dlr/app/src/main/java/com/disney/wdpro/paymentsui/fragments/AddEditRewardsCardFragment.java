package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001,B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "", "displaySecCode", "", "iconUrl", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Class;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "saveCard", "()V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment$OnNewRewardsCardEvent;", "onNewRewardsCardEvent", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment$OnNewRewardsCardEvent;", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "Lrm/i;", "currentView", "Lrm/i;", "Ljava/lang/String;", "OnNewRewardsCardEvent", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditRewardsCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditRewardsCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
public final class AddEditRewardsCardFragment extends AddEditSVCardFragment {

    @Nullable
    private rm.i currentView;

    @NotNull
    private String iconUrl;
    private OnNewRewardsCardEvent onNewRewardsCardEvent;
    private RewardsCardEntryViewModel viewModel;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\bH&¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment$OnNewRewardsCardEvent;", "", "addStoredValueEvent", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "readyToAdd", "isReady", "", "shouldLockRewardsRadio", "shoudLock", "showDeleteWarning", "(Ljava/lang/Boolean;Z)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnNewRewardsCardEvent {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void shouldLockRewardsRadio$default(OnNewRewardsCardEvent onNewRewardsCardEvent, Boolean bool, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldLockRewardsRadio");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            onNewRewardsCardEvent.shouldLockRewardsRadio(bool, z);
        }

        void addStoredValueEvent(@NotNull DisplayCard card);

        void readyToAdd(boolean isReady);

        void shouldLockRewardsRadio(@Nullable Boolean shoudLock, boolean showDeleteWarning);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddEditRewardsCardFragment(@Nullable Boolean bool, @NotNull String str, @Nullable Class<DpayAnalyticsService> cls) {
        super(bool, CardTypeEnum.REWARDS_CARD, cls);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        this.iconUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(rm.i iVar, AddEditRewardsCardFragment addEditRewardsCardFragment, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        if (iVar.svSaveCardToProfile.isChecked()) {
            CardDetails details = displayCard.getDetails();
            details.setWalletEdit(false);
            details.setSaveToProfile(true);
            details.setIssuer(displayCard.getIssuer());
            details.setCardDisplayNumber(displayCard.getDisplayNumber());
            details.setTerms(CardValidator.INSTANCE.getCurrentTermsObj());
        }
        OnNewRewardsCardEvent onNewRewardsCardEvent = addEditRewardsCardFragment.onNewRewardsCardEvent;
        if (onNewRewardsCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
            onNewRewardsCardEvent = null;
        }
        onNewRewardsCardEvent.addStoredValueEvent(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$1(AddEditRewardsCardFragment addEditRewardsCardFragment, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            OnNewRewardsCardEvent onNewRewardsCardEvent = addEditRewardsCardFragment.onNewRewardsCardEvent;
            if (onNewRewardsCardEvent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
                onNewRewardsCardEvent = null;
            }
            onNewRewardsCardEvent.readyToAdd(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreateView$lambda$0$2(rm.i iVar, Boolean bool) throws NoWhenBranchMatchedException {
        int i;
        Loader loader = iVar.loadingSvCardSpinner;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            i = 0;
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            i = 8;
        }
        loader.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$3(AddEditRewardsCardFragment addEditRewardsCardFragment, rm.i iVar, Throwable th) {
        if (th != null) {
            DpayAnalyticsService aService = addEditRewardsCardFragment.getAService();
            if (aService != null) {
                Map<String, String> analyticsContextMap = addEditRewardsCardFragment.getAnalyticsContextMap();
                Context context = addEditRewardsCardFragment.getContext();
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_card_num_error") : null, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E400, aService);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditRewardsCardFragment).crashHelper.recordCustomEvent("Failed to Tokenize RC", "Tokenize failure", linkedHashMap);
            iVar.svCardNumberField.showNotValid(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$4(AddEditRewardsCardFragment addEditRewardsCardFragment, rm.i iVar, Throwable th) {
        if (th != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardFragment.viewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = rewardsCardEntryViewModel.getErrorCard();
            if (errorCard != null) {
                if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.DECLINE)) {
                    DpayAnalyticsService aService = addEditRewardsCardFragment.getAService();
                    if (aService != null) {
                        Map<String, String> analyticsContextMap = addEditRewardsCardFragment.getAnalyticsContextMap();
                        Context context = addEditRewardsCardFragment.getContext();
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_balance_lookup_error") : null, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E602, aService);
                    }
                    TextView textView = iVar.storedValueInputErrorLabel;
                    Context context2 = addEditRewardsCardFragment.getContext();
                    textView.setText(context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout = iVar.svCardInputLayout;
                    Context context3 = addEditRewardsCardFragment.getContext();
                    relativeLayout.setContentDescription(context3 != null ? PaymentCopyTextKt.paymentCopy(context3, "payment_balance_lookup_error_content") : null);
                } else if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.INACTIVE_ACCOUNT)) {
                    DpayAnalyticsService aService2 = addEditRewardsCardFragment.getAService();
                    if (aService2 != null) {
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(addEditRewardsCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardFragment, "payment_invalid_card_balance"), PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E603, aService2);
                    }
                    TextView textView2 = iVar.storedValueInputErrorLabel;
                    Context context4 = addEditRewardsCardFragment.getContext();
                    textView2.setText(context4 != null ? PaymentCopyTextKt.paymentCopy(context4, "payment_invalid_card_balance") : null);
                    RelativeLayout relativeLayout2 = iVar.svCardInputLayout;
                    Context context5 = addEditRewardsCardFragment.getContext();
                    relativeLayout2.setContentDescription(context5 != null ? PaymentCopyTextKt.paymentCopy(context5, "payment_invalid_card_balance_content") : null);
                } else if (DoubleExtensionsKt.isNotPositive(errorCard.getValue().getAmount())) {
                    DpayAnalyticsService aService3 = addEditRewardsCardFragment.getAService();
                    if (aService3 != null) {
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(addEditRewardsCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardFragment, "payment_zero_dollar_error"), PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E601, aService3);
                    }
                    TextView textView3 = iVar.storedValueInputErrorLabel;
                    Context context6 = addEditRewardsCardFragment.getContext();
                    textView3.setText(context6 != null ? PaymentCopyTextKt.paymentCopy(context6, "payment_zero_dollar_error") : null);
                    RelativeLayout relativeLayout3 = iVar.svCardInputLayout;
                    Context context7 = addEditRewardsCardFragment.getContext();
                    relativeLayout3.setContentDescription(context7 != null ? PaymentCopyTextKt.paymentCopy(context7, "payment_zero_dollar_error_content") : null);
                } else {
                    DpayAnalyticsService aService4 = addEditRewardsCardFragment.getAService();
                    if (aService4 != null) {
                        Map<String, String> analyticsContextMap2 = addEditRewardsCardFragment.getAnalyticsContextMap();
                        String strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardFragment, "payment_balance_lookup_error");
                        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = addEditRewardsCardFragment.viewModel;
                        if (rewardsCardEntryViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            rewardsCardEntryViewModel2 = null;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, rewardsCardEntryViewModel2.getPaymentErrorCodeFromBackend(), aService4);
                    }
                    TextView textView4 = iVar.storedValueInputErrorLabel;
                    Context context8 = addEditRewardsCardFragment.getContext();
                    textView4.setText(context8 != null ? PaymentCopyTextKt.paymentCopy(context8, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout4 = iVar.svCardInputLayout;
                    Context context9 = addEditRewardsCardFragment.getContext();
                    relativeLayout4.setContentDescription(context9 != null ? PaymentCopyTextKt.paymentCopy(context9, "payment_balance_lookup_error_content") : null);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditRewardsCardFragment).crashHelper.recordCustomEvent("Failed to get RC Balance", "Balance Inquiry failure", linkedHashMap);
            iVar.svCardNumberField.showNotValid(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$5(rm.i iVar, AddEditRewardsCardFragment addEditRewardsCardFragment, String str) {
        String strPaymentCopy;
        iVar.svCardNumberField.setText(str);
        PaymentViewModel payViewModel = addEditRewardsCardFragment.getPayViewModel();
        RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardFragment.viewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        String token = rewardsCardEntryViewModel.getToken();
        if (token == null) {
            token = "";
        }
        boolean zIsCardInWalletOrOrder = payViewModel.isCardInWalletOrOrder(token);
        RewardsCardEntryViewModel rewardsCardEntryViewModel3 = addEditRewardsCardFragment.viewModel;
        if (rewardsCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            rewardsCardEntryViewModel2 = rewardsCardEntryViewModel3;
        }
        rewardsCardEntryViewModel2.setDuplicate(zIsCardInWalletOrOrder);
        if (zIsCardInWalletOrOrder) {
            TextView textView = iVar.storedValueInputErrorLabel;
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getDuplicateCardLabel(contentCopyData)) == null) {
                Context contextRequireContext = addEditRewardsCardFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_duplicate_error");
            }
            textView.setText(strPaymentCopy);
            iVar.svCardNumberField.showNotValid(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreateView$lambda$0$6(AddEditRewardsCardFragment addEditRewardsCardFragment, rm.i iVar, DisplayCard displayCard) throws NoWhenBranchMatchedException, IOException {
        String strPaymentCopy;
        PaymentViewModel payViewModel = addEditRewardsCardFragment.getPayViewModel();
        RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardFragment.viewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        String token = rewardsCardEntryViewModel.getToken();
        if (token == null) {
            token = "";
        }
        boolean zIsCardInWalletOrOrder = payViewModel.isCardInWalletOrOrder(token);
        RewardsCardEntryViewModel rewardsCardEntryViewModel3 = addEditRewardsCardFragment.viewModel;
        if (rewardsCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel3 = null;
        }
        rewardsCardEntryViewModel3.setDuplicate(zIsCardInWalletOrOrder);
        if (!zIsCardInWalletOrOrder) {
            List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
            RewardsCardEntryViewModel rewardsCardEntryViewModel4 = addEditRewardsCardFragment.viewModel;
            if (rewardsCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                rewardsCardEntryViewModel2 = rewardsCardEntryViewModel4;
            }
            addEditRewardsCardFragment.loadStoredValueData(listListOfNotNull, rewardsCardEntryViewModel2.getIconUrl());
            return;
        }
        TextView textView = iVar.storedValueInputErrorLabel;
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getDuplicateCardLabel(contentCopyData)) == null) {
            Context contextRequireContext = addEditRewardsCardFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_duplicate_error");
        }
        textView.setText(strPaymentCopy);
        iVar.svCardNumberField.showNotValid(true);
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$7$0$0(AddEditRewardsCardFragment addEditRewardsCardFragment) {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardFragment.viewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.clearDisplayCard();
        DpayAnalyticsService aService = addEditRewardsCardFragment.getAService();
        if (aService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditRewardsCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.DeleteCard, aService);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$7$0$1(AddEditRewardsCardFragment addEditRewardsCardFragment) {
        DpayAnalyticsService aService = addEditRewardsCardFragment.getAService();
        if (aService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditRewardsCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.KeepCard, aService);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$0(AddEditRewardsCardFragment addEditRewardsCardFragment, Boolean bool) {
        OnNewRewardsCardEvent onNewRewardsCardEvent = addEditRewardsCardFragment.onNewRewardsCardEvent;
        if (onNewRewardsCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
            onNewRewardsCardEvent = null;
        }
        OnNewRewardsCardEvent.shouldLockRewardsRadio$default(onNewRewardsCardEvent, bool, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$2(AddEditRewardsCardFragment addEditRewardsCardFragment, rm.i iVar, View view, boolean z) {
        EditText editText;
        Editable text;
        RewardsCardEntryViewModel rewardsCardEntryViewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (z) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel3 = addEditRewardsCardFragment.viewModel;
            if (rewardsCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                rewardsCardEntryViewModel2 = rewardsCardEntryViewModel3;
            }
            rewardsCardEntryViewModel2.setDuplicate(false);
            com.disney.wdpro.support.util.u.i(iVar.svCardNumberField.getEditText());
            iVar.svCardNumberField.clear();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
            addEditRewardsCardFragment.clearFloatingLabel(dpayHyperionContentAwareTextField);
            return;
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svCardNumberField;
        if (dpayHyperionContentAwareTextField2 == null || (editText = dpayHyperionContentAwareTextField2.getEditText()) == null || (text = editText.getText()) == null) {
            return;
        }
        if (text.length() > 0) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel4 = addEditRewardsCardFragment.viewModel;
            if (rewardsCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel4 = null;
            }
            if (!rewardsCardEntryViewModel4.getIsDuplicate()) {
                RewardsCardEntryViewModel rewardsCardEntryViewModel5 = addEditRewardsCardFragment.viewModel;
                if (rewardsCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    rewardsCardEntryViewModel = null;
                } else {
                    rewardsCardEntryViewModel = rewardsCardEntryViewModel5;
                }
                String strReplace = new Regex("\\s").replace(text, "");
                CardTypeEnum cardTypeEnum = CardTypeEnum.REWARDS_CARD;
                Boolean displaySecCode = addEditRewardsCardFragment.getDisplaySecCode();
                RewardsCardEntryViewModel.getTokenizedCard$dpay_ui_release$default(rewardsCardEntryViewModel, strReplace, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, 8, null);
                return;
            }
        }
        TextView textView = iVar.storedValueInputErrorLabel;
        Context contextRequireContext = addEditRewardsCardFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_card_num_error"));
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$3(rm.i iVar, AddEditRewardsCardFragment addEditRewardsCardFragment, View view, boolean z) {
        if (z) {
            com.disney.wdpro.support.util.u.i(iVar.svSecurityCodeField.getEditText());
            iVar.svSecurityCodeField.clear();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
            addEditRewardsCardFragment.clearFloatingLabel(dpayHyperionContentAwareTextField);
            return;
        }
        Editable text = iVar.svSecurityCodeField.getEditText().getText();
        if (text != null) {
            if (text.toString().length() <= 0 || iVar.svSecurityCodeField.getVisibility() != 0) {
                iVar.storedValueSecCodeErrorLabel.setVisibility(0);
                return;
            }
            RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardFragment.viewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel = null;
            }
            rewardsCardEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release(text.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$4(AddEditRewardsCardFragment addEditRewardsCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardFragment.viewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.updateSecurityCode(str);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnNewRewardsCardEvent parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnNewRewardsCardEvent) {
                this.onNewRewardsCardEvent = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnNewRewardsCardEvent");
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RewardsCardEntryViewModel rewardsCardEntryViewModel = (RewardsCardEntryViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(RewardsCardEntryViewModel.class);
        this.viewModel = rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.setIconUrl(this.iconUrl);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditRCFrag", AddEditRewardsCardFragment.class.getName());
        super.onCreateView(inflater, container, savedInstanceState);
        final rm.i iVar = get_binding();
        this.currentView = iVar;
        if (iVar != null) {
            List<com.disney.wdpro.support.input.validation.e> validators = iVar.svCardNumberField.getValidators();
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this.viewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel = null;
            }
            validators.add(rewardsCardEntryViewModel.getRewardsCardValidator());
            CardValidator cardValidator = CardValidator.INSTANCE;
            String svSecCodeLabel = cardValidator.getSvSecCodeLabel();
            if (svSecCodeLabel == null) {
                Context context = getContext();
                svSecCodeLabel = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_cvv_label") : null;
            }
            iVar.svSecurityCodeField.getEditText().setHint(svSecCodeLabel + "*");
            List<com.disney.wdpro.support.input.validation.e> validators2 = iVar.svSecurityCodeField.getValidators();
            RewardsCardEntryViewModel rewardsCardEntryViewModel2 = this.viewModel;
            if (rewardsCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel2 = null;
            }
            validators2.add(rewardsCardEntryViewModel2.getSecurityCodeValidator());
            RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this.viewModel;
            if (rewardsCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel3 = null;
            }
            rewardsCardEntryViewModel3.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.h5
                public final Object invoke(Object obj) {
                    return AddEditRewardsCardFragment.onCreateView$lambda$0$0(iVar, this, (DisplayCard) obj);
                }
            }));
            RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this.viewModel;
            if (rewardsCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel4 = null;
            }
            rewardsCardEntryViewModel4.getReadyToAdd().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.i5
                public final void onChanged(Object obj) {
                    AddEditRewardsCardFragment.onCreateView$lambda$0$1(this.a, (Boolean) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel5 = this.viewModel;
            if (rewardsCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel5 = null;
            }
            rewardsCardEntryViewModel5.isLoading().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.j5
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                    AddEditRewardsCardFragment.onCreateView$lambda$0$2(iVar, (Boolean) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel6 = this.viewModel;
            if (rewardsCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel6 = null;
            }
            rewardsCardEntryViewModel6.getTokenizeError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.k5
                public final void onChanged(Object obj) {
                    AddEditRewardsCardFragment.onCreateView$lambda$0$3(this.a, iVar, (Throwable) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel7 = this.viewModel;
            if (rewardsCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel7 = null;
            }
            rewardsCardEntryViewModel7.getCardBalanceError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.l5
                public final void onChanged(Object obj) {
                    AddEditRewardsCardFragment.onCreateView$lambda$0$4(this.a, iVar, (Throwable) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel8 = this.viewModel;
            if (rewardsCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel8 = null;
            }
            rewardsCardEntryViewModel8.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.m5
                public final void onChanged(Object obj) {
                    AddEditRewardsCardFragment.onCreateView$lambda$0$5(iVar, this, (String) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel9 = this.viewModel;
            if (rewardsCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel9 = null;
            }
            rewardsCardEntryViewModel9.getAppliedCardBalance().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.b5
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException, IOException {
                    AddEditRewardsCardFragment.onCreateView$lambda$0$6(this.a, iVar, (DisplayCard) obj);
                }
            });
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(activity);
                dpayAlertDialog.setTitle(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_sv_alert_title"));
                dpayAlertDialog.setMessage(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_sv_alert_message"));
                dpayAlertDialog.onClickPositiveBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.c5
                    public final Object invoke() {
                        return AddEditRewardsCardFragment.onCreateView$lambda$0$7$0$0(this.a);
                    }
                });
                dpayAlertDialog.onClickCancelBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.d5
                    public final Object invoke() {
                        return AddEditRewardsCardFragment.onCreateView$lambda$0$7$0$1(this.a);
                    }
                });
                DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
                setDeleteWarning(dpayAlertDialog);
            }
            if (getPayViewModel().isDrrcPresentInTheWallet()) {
                iVar.svSaveCardToProfile.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_replace_existing_drrc"));
            }
            TextView textView = iVar.svSaveCardToProfileHint;
            String saveToProfileSubLabel = cardValidator.getSaveToProfileSubLabel();
            if (saveToProfileSubLabel == null) {
                saveToProfileSubLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info");
            }
            textView.setText(saveToProfileSubLabel);
            textView.setVisibility(0);
            TextView textView2 = iVar.svSaveCardToProfileDisclaimer;
            String saveToProfileDisclaimer = cardValidator.getSaveToProfileDisclaimer();
            if (saveToProfileDisclaimer == null) {
                saveToProfileDisclaimer = "";
            }
            textView2.setText(saveToProfileDisclaimer);
            textView2.setVisibility(0);
            if (cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                iVar.saveToProfileLayout.setVisibility(0);
                if (cardValidator.getFinancialSettingsHelper().getRewardsWalletLimit() == 0) {
                    iVar.saveToProfileLayout.setVisibility(8);
                } else {
                    LinearLayout linearLayout = iVar.saveToProfileLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout, "saveToProfileLayout");
                    DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, true, false, 2, (Object) null);
                    iVar.walletLimitPrompt.setVisibility(8);
                }
            }
        }
        rm.i iVar2 = this.currentView;
        if (iVar2 != null) {
            return iVar2.b();
        }
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final rm.i iVar = this.currentView;
        if (iVar != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this.viewModel;
            RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel = null;
            }
            rewardsCardEntryViewModel.getShouldLockRadios().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.a5
                public final void onChanged(Object obj) {
                    AddEditRewardsCardFragment.onViewCreated$lambda$0$0(this.a, (Boolean) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this.viewModel;
            if (rewardsCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                rewardsCardEntryViewModel2 = rewardsCardEntryViewModel3;
            }
            String securityCode = rewardsCardEntryViewModel2.getSecurityCode();
            if (securityCode != null) {
                iVar.svSecurityCodeField.setText(securityCode);
            }
            iVar.svCardNumberField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.e5
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditRewardsCardFragment.onViewCreated$lambda$0$2(this.a, iVar, view2, z);
                }
            });
            iVar.svSecurityCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.f5
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditRewardsCardFragment.onViewCreated$lambda$0$3(iVar, this, view2, z);
                }
            });
            EditText editText = iVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g5
                public final Object invoke(Object obj) {
                    return AddEditRewardsCardFragment.onViewCreated$lambda$0$4(this.a, (String) obj);
                }
            });
            iVar.svNicknameField.setVisibility(8);
        }
    }

    public final void saveCard() {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.viewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.saveCard();
    }
}
