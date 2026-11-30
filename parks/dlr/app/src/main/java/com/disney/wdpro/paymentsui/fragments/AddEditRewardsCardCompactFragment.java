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
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelKt;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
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
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001DB/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J-\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0003H\u0016¢\u0006\u0004\b1\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00102R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00103R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/OnBackPressedListener;", "", "displaySecCode", "", "iconUrl", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardToEdit", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment$Flow;", "flow", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/model/DisplayCard;Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment$Flow;)V", "", "inject", "()V", "setUpView", "populateData", "adjustRemainingBalanceLabel", "showRemoveCardLabel", "hideErrorLabel", "rewardsCard", "showErrorLabel", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "message", "Landroid/text/SpannableString;", "getFormattedErrorMessage", "(Ljava/lang/String;)Landroid/text/SpannableString;", "navigateToNextStep", "isEditingRewardsCard", "()Z", "removeCard", "saveStoredValueCard", "token", "isCardInWalletOrOrder", "(Ljava/lang/String;)Z", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onBackPressed", "Ljava/lang/String;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment$Flow;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "rewardsCardEventListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "rewardsCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "", "originalAmountOnCard", "D", "Lrm/j;", "currentView", "Lrm/j;", "RewardsCardEventListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddEditRewardsCardCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditRewardsCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,569:1\n25#2,11:570\n59#2:581\n52#2:582\n1#3:583\n*S KotlinDebug\n*F\n+ 1 AddEditRewardsCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment\n*L\n56#1:570,11\n76#1:581\n77#1:582\n*E\n"})
public final class AddEditRewardsCardCompactFragment extends AddEditSVCardCompactFragment implements OnBackPressedListener {

    @Nullable
    private final DisplayCard cardToEdit;

    @Nullable
    private rm.j currentView;

    @NotNull
    private final AddEditSVCardCompactFragment.Flow flow;

    @NotNull
    private final String iconUrl;
    private double originalAmountOnCard;
    private PaymentViewModel paymentViewModel;
    private RewardsCardEntryViewModel rewardsCardEntryViewModel;
    private RewardsCardEventListener rewardsCardEventListener;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nH&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J$\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0019H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onAppliedAmountChange", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "addStoredValueEvent", "navigateBack", "updatePaymentHeader", "paymentHeader", "", "navigateToAddBackupPayment", "pendingNewRewardsCard", "title", "navigateToWalletFromAddStoredValueCardCard", "pendingNewStoredValueCard", "walletHeader", "navigateToPaymentCompactFromAddStoredValueCardAndCleanStack", "onLoading", "loading", "", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RewardsCardEventListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull RewardsCardEventListener rewardsCardEventListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                RewardsCardEventListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onLoading(@NotNull RewardsCardEventListener rewardsCardEventListener, boolean z) {
                RewardsCardEventListener.super.onLoading(z);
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

        void updatePaymentHeader(@NotNull String paymentHeader);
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
    public AddEditRewardsCardCompactFragment(@Nullable Boolean bool, @NotNull String str, @Nullable DisplayCard displayCard, @NotNull AddEditSVCardCompactFragment.Flow flow) {
        super(bool);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.iconUrl = str;
        this.cardToEdit = displayCard;
        this.flow = flow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustRemainingBalanceLabel() {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel = null;
        PaymentViewModel paymentViewModel2 = null;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        List<DisplayCard> payWithSvCards = paymentViewModel.getPayWithSvCards();
        IssuerNameEnum issuerNameEnum = IssuerNameEnum.SV;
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
        if (collection == null || collection.isEmpty() || CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
            showAppliedTotalLabel$dpay_ui_release(issuerNameEnum);
            RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            } else {
                rewardsCardEntryViewModel = rewardsCardEntryViewModel3;
            }
            rewardsCardEntryViewModel.updateSaveButtonStatus();
            return;
        }
        showRemoveCardLabel();
        RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
        } else {
            rewardsCardEntryViewModel2 = rewardsCardEntryViewModel4;
        }
        rewardsCardEntryViewModel2.disableSaveButton();
    }

    private final SpannableString getFormattedErrorMessage(String message) {
        int iIndexOf$default = StringsKt.indexOf$default(message, "\n", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            iIndexOf$default = 0;
        }
        SpannableString spannableString = new SpannableString(message);
        spannableString.setSpan(new StyleSpan(1), iIndexOf$default, message.length(), 18);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideErrorLabel() {
        TextView textView;
        rm.j jVar = this.currentView;
        if (jVar == null || (textView = jVar.appliedBalanceStatusLabel) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    private final void inject() {
        this.rewardsCardEntryViewModel = (RewardsCardEntryViewModel) androidx.lifecycle.v1.d(this, getViewModelFactory()).a(RewardsCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
        DisplayCard displayCard = this.cardToEdit;
        if (displayCard != null) {
            this.originalAmountOnCard = displayCard.getAppliedAmount();
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel = null;
            }
            rewardsCardEntryViewModel.setCardToEdit(displayCard, getDisplaySecCode());
        }
    }

    private final boolean isCardInWalletOrOrder(String token) {
        List mutableList;
        List mutableList2;
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list == null || (mutableList2 = CollectionsKt.toMutableList(list)) == null || !CardHelperKt.isCardInList(mutableList2, token)) {
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            List list2 = (List) paymentViewModel2.getWalletCards().getValue();
            if (list2 == null || (mutableList = CollectionsKt.toMutableList(list2)) == null || !CardHelperKt.isCardInList(mutableList, token)) {
                return false;
            }
        }
        return true;
    }

    private final boolean isEditingRewardsCard() {
        return this.cardToEdit != null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    private final void navigateToNextStep(DisplayCard rewardsCard) {
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        PaymentViewModel paymentViewModel3;
        RewardsCardEventListener rewardsCardEventListener;
        RewardsCardEventListener rewardsCardEventListener2 = null;
        if (isEditingRewardsCard()) {
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            if (!paymentViewModel4.isCardPresentInStoredValueCards(rewardsCard)) {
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
                    paymentViewModel3.addStoredValueCard(rewardsCard);
                    rewardsCardEventListener = this.rewardsCardEventListener;
                    if (rewardsCardEventListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    } else {
                        rewardsCardEventListener2 = rewardsCardEventListener;
                    }
                    rewardsCardEventListener2.navigateToPaymentCompactFromAddStoredValueCardAndCleanStack();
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
                if (!paymentViewModel2.hasCreditCardSelected() || !CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                    paymentViewModel3 = this.paymentViewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel3 = null;
                    }
                    paymentViewModel3.addStoredValueCard(rewardsCard);
                    rewardsCardEventListener = this.rewardsCardEventListener;
                    if (rewardsCardEventListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    } else {
                        rewardsCardEventListener2 = rewardsCardEventListener;
                    }
                    rewardsCardEventListener2.navigateToPaymentCompactFromAddStoredValueCardAndCleanStack();
                    return;
                }
                PaymentViewModel paymentViewModel5 = this.paymentViewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel5 = null;
                }
                if (paymentViewModel5.shouldNavigateToTheWalletFromAddStoredValueCard()) {
                    RewardsCardEventListener rewardsCardEventListener3 = this.rewardsCardEventListener;
                    if (rewardsCardEventListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    } else {
                        rewardsCardEventListener2 = rewardsCardEventListener3;
                    }
                    rewardsCardEventListener2.navigateToWalletFromAddStoredValueCardCard(rewardsCard, PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_backup_payment"), PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_select_one_of_your_saved_payment_methods"));
                    return;
                }
                RewardsCardEventListener rewardsCardEventListener4 = this.rewardsCardEventListener;
                if (rewardsCardEventListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                } else {
                    rewardsCardEventListener2 = rewardsCardEventListener4;
                }
                rewardsCardEventListener2.navigateToAddBackupPayment(rewardsCard, PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_enter_backup_payment"));
                return;
            }
        }
        rewardsCard.setTouched(true);
        rewardsCard.setSelected(true);
        PaymentViewModel paymentViewModel6 = this.paymentViewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel6 = null;
        }
        paymentViewModel6.addStoredValueCard(rewardsCard);
        RewardsCardEventListener rewardsCardEventListener5 = this.rewardsCardEventListener;
        if (rewardsCardEventListener5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
        } else {
            rewardsCardEventListener2 = rewardsCardEventListener5;
        }
        rewardsCardEventListener2.navigateBack();
    }

    private final void populateData() {
        final rm.j jVar = this.currentView;
        if (jVar != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
            RewardsCardEventListener rewardsCardEventListener = null;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel = null;
            }
            String securityCode = rewardsCardEntryViewModel.getSecurityCode();
            if (securityCode != null) {
                jVar.svSecurityCodeField.setText(securityCode);
            }
            jVar.svCardNumberField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.o4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddEditRewardsCardCompactFragment.populateData$lambda$0$1(jVar, this, view, z);
                }
            });
            jVar.svSecurityCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.p4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddEditRewardsCardCompactFragment.populateData$lambda$0$2(jVar, this, view, z);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.q4
                public final Object invoke(Object obj) {
                    return AddEditRewardsCardCompactFragment.populateData$lambda$0$3(this.a, (String) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel2 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel2 = null;
            }
            if (rewardsCardEntryViewModel2.getIsEditMode()) {
                RewardsCardEventListener rewardsCardEventListener2 = this.rewardsCardEventListener;
                if (rewardsCardEventListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                } else {
                    rewardsCardEventListener = rewardsCardEventListener2;
                }
                rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.editredemptioncard, MapsKt.emptyMap());
                return;
            }
            RewardsCardEventListener rewardsCardEventListener3 = this.rewardsCardEventListener;
            if (rewardsCardEventListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            } else {
                rewardsCardEventListener = rewardsCardEventListener3;
            }
            rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.checkoutpaymentaddredemptioncard, MapsKt.emptyMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$0$1(rm.j jVar, AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, View view, boolean z) {
        RewardsCardEntryViewModel rewardsCardEntryViewModel;
        TextView textView;
        CharSequence text;
        Editable text2 = jVar.svCardNumberField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String strReplace = new Regex("\\s").replace(text2, "");
        if (z) {
            com.disney.wdpro.support.util.u.i(jVar.svCardNumberField.getEditText());
            jVar.svCardNumberField.clear();
            jVar.svSecurityCodeField.clear();
            return;
        }
        if (!CardValidator.INSTANCE.validateSvCardNumber(strReplace)) {
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Context context = addEditRewardsCardCompactFragment.getContext();
            shopDisneyContentAwareTextField.setHelperText(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_card_num_error") : null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.SaveAddedDRCCard;
        RewardsCardEventListener rewardsCardEventListener = addEditRewardsCardCompactFragment.rewardsCardEventListener;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        rm.j jVar2 = addEditRewardsCardCompactFragment.get_binding();
        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithPaymentPromptMessage(linkedHashMap, paymentsAnalyticsEvent, rewardsCardEventListener, (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null || (text = textView.getText()) == null) ? null : text.toString());
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        } else {
            rewardsCardEntryViewModel = rewardsCardEntryViewModel2;
        }
        CardTypeEnum cardTypeEnum = CardTypeEnum.REWARDS_CARD;
        Boolean displaySecCode = addEditRewardsCardCompactFragment.getDisplaySecCode();
        RewardsCardEntryViewModel.getTokenizedCard$dpay_ui_release$default(rewardsCardEntryViewModel, strReplace, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$0$2(rm.j jVar, AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, View view, boolean z) {
        if (z) {
            com.disney.wdpro.support.util.u.i(jVar.svSecurityCodeField.getEditText());
            jVar.svSecurityCodeField.clear();
            return;
        }
        RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release(jVar.svSecurityCodeField.getEditText().getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateData$lambda$0$3(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.updateSecurityCode(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeCard() {
        RewardsCardEventListener rewardsCardEventListener = this.rewardsCardEventListener;
        RewardsCardEventListener rewardsCardEventListener2 = null;
        PaymentViewModel paymentViewModel = null;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.RemoveRedemptionCard, MapsKt.emptyMap());
        if (this.flow == AddEditSVCardCompactFragment.Flow.EDIT_FROM_WALLET) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            } else {
                paymentViewModel = paymentViewModel2;
            }
            paymentViewModel.processRemoveRewardsCardFromWallet();
            return;
        }
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel3 = null;
        }
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        String token = rewardsCardEntryViewModel.getToken();
        if (token == null) {
            token = "";
        }
        paymentViewModel3.removeStoredValueCard(token);
        RewardsCardEventListener rewardsCardEventListener3 = this.rewardsCardEventListener;
        if (rewardsCardEventListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
        } else {
            rewardsCardEventListener2 = rewardsCardEventListener3;
        }
        rewardsCardEventListener2.navigateBack();
    }

    private final void saveStoredValueCard() {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.saveCard();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setUpView() throws NoWhenBranchMatchedException {
        final rm.j jVar = this.currentView;
        if (jVar != null) {
            List<com.disney.wdpro.support.input.validation.e> validators = jVar.svCardNumberField.getValidators();
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel = null;
            }
            validators.add(rewardsCardEntryViewModel.getRewardsCardValidator());
            List<com.disney.wdpro.support.input.validation.e> validators2 = jVar.svSecurityCodeField.getValidators();
            RewardsCardEntryViewModel rewardsCardEntryViewModel2 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel2 = null;
            }
            validators2.add(rewardsCardEntryViewModel2.getSecurityCodeValidator());
            int i = WhenMappings.$EnumSwitchMapping$0[this.flow.ordinal()];
            if (i == 1) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_redemption_card"));
                RewardsCardEventListener rewardsCardEventListener = this.rewardsCardEventListener;
                if (rewardsCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener = null;
                }
                rewardsCardEventListener.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_rewards_redemption_card"));
            } else if (i == 2) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_card_from_wallet_label"));
                RewardsCardEventListener rewardsCardEventListener2 = this.rewardsCardEventListener;
                if (rewardsCardEventListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener2 = null;
                }
                rewardsCardEventListener2.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_rewards_redemption_card"));
            } else if (i == 3) {
                jVar.removeCardButton.setVisibility(8);
                RewardsCardEventListener rewardsCardEventListener3 = this.rewardsCardEventListener;
                if (rewardsCardEventListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener3 = null;
                }
                rewardsCardEventListener3.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_rewards_redemption_card"));
                PaymentViewModel paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                if (paymentViewModel.isUserLoggedIn()) {
                    PaymentViewModel paymentViewModel2 = this.paymentViewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel2 = null;
                    }
                    if (paymentViewModel2.isDrrcPresentInTheWallet()) {
                        jVar.storedValueCardSaveToProfile.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_replace_existing_drrc"));
                    }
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
                RewardsCardEventListener rewardsCardEventListener4 = this.rewardsCardEventListener;
                if (rewardsCardEventListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener4 = null;
                }
                rewardsCardEventListener4.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_rewards_redemption_card"));
            }
            jVar.removeCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.l4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.removeCard();
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel3 = null;
            }
            rewardsCardEntryViewModel3.getSaveButtonEnabled().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.s4
                public final void onChanged(Object obj) {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$3(jVar, (Boolean) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel4 = null;
            }
            rewardsCardEntryViewModel4.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.t4
                public final Object invoke(Object obj) {
                    return AddEditRewardsCardCompactFragment.setUpView$lambda$0$4(jVar, this, (DisplayCard) obj);
                }
            }));
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel3 = null;
            }
            paymentViewModel3.getOnRemoveWalletCardProcessed().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.u4
                public final Object invoke(Object obj) {
                    return AddEditRewardsCardCompactFragment.setUpView$lambda$0$5(this.a, (Unit) obj);
                }
            }));
            RewardsCardEntryViewModel rewardsCardEntryViewModel5 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel5 = null;
            }
            rewardsCardEntryViewModel5.isLoading().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.v4
                public final void onChanged(Object obj) {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$6(this.a, (Boolean) obj);
                }
            });
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            paymentViewModel4.remainingAmountToPay().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.w4
                public final void onChanged(Object obj) {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$7(this.a, (Double) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel6 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel6 = null;
            }
            rewardsCardEntryViewModel6.getTokenizeError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.x4
                public final void onChanged(Object obj) {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$8(this.a, jVar, (Throwable) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel7 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel7 = null;
            }
            rewardsCardEntryViewModel7.getCardBalanceError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.y4
                public final void onChanged(Object obj) {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$9(this.a, jVar, (Throwable) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel8 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel8 = null;
            }
            rewardsCardEntryViewModel8.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.z4
                public final void onChanged(Object obj) {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$10(jVar, (String) obj);
                }
            });
            RewardsCardEntryViewModel rewardsCardEntryViewModel9 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel9 = null;
            }
            rewardsCardEntryViewModel9.getAppliedCardBalance().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.m4
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException, IOException {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$11(this.a, jVar, (DisplayCard) obj);
                }
            });
            jVar.svSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.r4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditRewardsCardCompactFragment.setUpView$lambda$0$12(this.a, view);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            editText.setTypeface(Typeface.DEFAULT);
            editText.setTransformationMethod(new PasswordTransformationMethod());
            editText.setInputType(2);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
            CardValidator cardValidator2 = CardValidator.INSTANCE;
            if (cardValidator2.getFinancialSettingsHelper().getShowWallet() && cardValidator2.getFinancialSettingsHelper().getRewardsWalletLimit() == 0) {
                jVar.storedValueCardSaveToProfileLayout.setVisibility(8);
                return;
            }
            LinearLayout linearLayout = jVar.storedValueCardSaveToProfileLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "storedValueCardSaveToProfileLayout");
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, true, false, 2, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$10(rm.j jVar, String str) {
        jVar.svCardNumberField.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setUpView$lambda$0$11(final AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, rm.j jVar, DisplayCard displayCard) throws NoWhenBranchMatchedException, IOException {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
        PaymentViewModel paymentViewModel = null;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        if (!rewardsCardEntryViewModel.getIsEditMode()) {
            String cardToken = displayCard.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
            if (addEditRewardsCardCompactFragment.isCardInWalletOrOrder(cardToken)) {
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
                Context context = addEditRewardsCardCompactFragment.getContext();
                shopDisneyContentAwareTextField.setErrorMessage(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_duplicate_error") : null);
                RewardsCardEntryViewModel rewardsCardEntryViewModel3 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    rewardsCardEntryViewModel3 = null;
                }
                rewardsCardEntryViewModel3.setDuplicate(true);
                jVar.svCardNumberField.showNotValid(true);
                RewardsCardEntryViewModel rewardsCardEntryViewModel4 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                } else {
                    rewardsCardEntryViewModel2 = rewardsCardEntryViewModel4;
                }
                rewardsCardEntryViewModel2.disableSaveButton();
                return;
            }
        }
        RewardsCardEntryViewModel rewardsCardEntryViewModel5 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel5 = null;
        }
        rewardsCardEntryViewModel5.setDuplicate(false);
        jVar.svCardNumberField.setHelperText(null);
        if (DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
            PaymentViewModel paymentViewModel2 = addEditRewardsCardCompactFragment.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            Double d = (Double) paymentViewModel2.remainingAmountToPay().getValue();
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                if (dDoubleValue >= displayCard.getBalance()) {
                    dDoubleValue = displayCard.getBalance();
                }
                displayCard.setAppliedAmount(dDoubleValue);
            }
        }
        List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
        RewardsCardEntryViewModel rewardsCardEntryViewModel6 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel6 = null;
        }
        String iconUrl = rewardsCardEntryViewModel6.getIconUrl();
        StoredValueTileView.StoredValueTileViewListener storedValueTileViewListener = new StoredValueTileView.StoredValueTileViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$setUpView$1$12$2
            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountEntered(DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                PaymentViewModel paymentViewModel3 = this.this$0.paymentViewModel;
                RewardsCardEntryViewModel rewardsCardEntryViewModel7 = null;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel3 = null;
                }
                PaymentViewModel.validateStoredValueCard$default(paymentViewModel3, card, false, 2, null);
                RewardsCardEntryViewModel rewardsCardEntryViewModel8 = this.this$0.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                } else {
                    rewardsCardEntryViewModel7 = rewardsCardEntryViewModel8;
                }
                rewardsCardEntryViewModel7.updateSaveButtonStatus();
                this.this$0.adjustRemainingBalanceLabel();
            }

            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountError(DisplayCard card, String message) {
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(message, "message");
                this.this$0.showErrorLabel(card);
                RewardsCardEntryViewModel rewardsCardEntryViewModel7 = this.this$0.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    rewardsCardEntryViewModel7 = null;
                }
                rewardsCardEntryViewModel7.disableSaveButton();
            }

            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountValidated(DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                this.this$0.hideErrorLabel();
                AddEditRewardsCardCompactFragment.RewardsCardEventListener rewardsCardEventListener = this.this$0.rewardsCardEventListener;
                if (rewardsCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener = null;
                }
                rewardsCardEventListener.onAppliedAmountChange(card);
            }
        };
        PaymentViewModel paymentViewModel3 = addEditRewardsCardCompactFragment.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
        } else {
            paymentViewModel = paymentViewModel3;
        }
        addEditRewardsCardCompactFragment.loadStoredValueData(listListOfNotNull, iconUrl, storedValueTileViewListener, !PaymentViewModelKt.canAddMoreStoredValueCards(paymentViewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$12(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, View view) {
        RewardsCardEventListener rewardsCardEventListener = addEditRewardsCardCompactFragment.rewardsCardEventListener;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.SaveAddedCard, MapsKt.emptyMap());
        addEditRewardsCardCompactFragment.saveStoredValueCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$3(rm.j jVar, Boolean bool) {
        Button button = jVar.svSavePaymentCard;
        Intrinsics.checkNotNull(bool);
        button.setEnabled(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$0$4(rm.j jVar, AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        if (jVar.storedValueCardSaveToProfile.isChecked()) {
            CardDetails details = displayCard.getDetails();
            details.setWalletEdit(false);
            details.setSaveToProfile(true);
            details.setIssuer(displayCard.getIssuer());
            details.setCardDisplayNumber(displayCard.getDisplayNumber());
            details.setTerms(CardValidator.INSTANCE.getCurrentTermsObj());
        }
        addEditRewardsCardCompactFragment.navigateToNextStep(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$0$5(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        RewardsCardEventListener rewardsCardEventListener = addEditRewardsCardCompactFragment.rewardsCardEventListener;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        rewardsCardEventListener.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$6(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, Boolean bool) {
        RewardsCardEventListener rewardsCardEventListener = addEditRewardsCardCompactFragment.rewardsCardEventListener;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        Intrinsics.checkNotNull(bool);
        rewardsCardEventListener.onLoading(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$7(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, Double d) {
        PaymentViewModel paymentViewModel = addEditRewardsCardCompactFragment.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            PaymentViewModel paymentViewModel3 = addEditRewardsCardCompactFragment.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            if (paymentViewModel2.getReadyStatus().getValue() != null) {
                addEditRewardsCardCompactFragment.adjustRemainingBalanceLabel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$8(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, rm.j jVar, Throwable th) {
        if (th != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel = null;
            }
            if (!Intrinsics.areEqual(rewardsCardEntryViewModel.getPaymentErrorCodeFromBackend(), PaymentsAnalyticsEventKt.E400)) {
                RewardsCardEventListener rewardsCardEventListener = addEditRewardsCardCompactFragment.rewardsCardEventListener;
                if (rewardsCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener = null;
                }
                rewardsCardEventListener.onError("", "", th);
            }
            Map<String, String> analyticsContextMap = addEditRewardsCardCompactFragment.getAnalyticsContextMap();
            Context context = addEditRewardsCardCompactFragment.getContext();
            String strPaymentCopy = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_card_num_error") : null;
            com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
            PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E400, kVar);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Context context2 = addEditRewardsCardCompactFragment.getContext();
            shopDisneyContentAwareTextField.setHelperText(context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_card_num_error") : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).crashHelper.recordCustomEvent("Failed to Tokenize RC", "Tokenize failure", linkedHashMap);
            jVar.svCardNumberField.showNotValid(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$0$9(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, rm.j jVar, Throwable th) {
        if (th != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
            String strPaymentCopy = null;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = rewardsCardEntryViewModel.getErrorCard();
            if (errorCard == null) {
                Map<String, String> analyticsContextMap = addEditRewardsCardCompactFragment.getAnalyticsContextMap();
                String strPaymentCopy2 = PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardCompactFragment, "payment_balance_lookup_error");
                RewardsCardEntryViewModel rewardsCardEntryViewModel2 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    rewardsCardEntryViewModel2 = null;
                }
                String paymentErrorCodeFromBackend = rewardsCardEntryViewModel2.getPaymentErrorCodeFromBackend();
                com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy2, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, paymentErrorCodeFromBackend, kVar);
                Context context = addEditRewardsCardCompactFragment.getContext();
                if (context != null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context, "payment_balance_lookup_error");
                }
            } else if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.DECLINE)) {
                Map<String, String> analyticsContextMap2 = addEditRewardsCardCompactFragment.getAnalyticsContextMap();
                Context context2 = addEditRewardsCardCompactFragment.getContext();
                String strPaymentCopy3 = context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_balance_lookup_error") : null;
                com.disney.wdpro.analytics.k kVar2 = ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(kVar2, "analyticsHelper");
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy3, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E602, kVar2);
                Context context3 = addEditRewardsCardCompactFragment.getContext();
                if (context3 != null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context3, "payment_balance_lookup_error");
                }
            } else if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.INACTIVE_ACCOUNT)) {
                Map<String, String> analyticsContextMap3 = addEditRewardsCardCompactFragment.getAnalyticsContextMap();
                String strPaymentCopy4 = PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardCompactFragment, "payment_invalid_card_balance");
                com.disney.wdpro.analytics.k kVar3 = ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(kVar3, "analyticsHelper");
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap3, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy4, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E603, kVar3);
                Context context4 = addEditRewardsCardCompactFragment.getContext();
                if (context4 != null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context4, "payment_invalid_card_balance");
                }
            } else if (errorCard.getValue().getAmount() != null && DoubleExtensionsKt.isNotPositive(errorCard.getValue().getAmount())) {
                Map<String, String> analyticsContextMap4 = addEditRewardsCardCompactFragment.getAnalyticsContextMap();
                String strPaymentCopy5 = PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardCompactFragment, "payment_zero_dollar_error");
                com.disney.wdpro.analytics.k kVar4 = ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(kVar4, "analyticsHelper");
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap4, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy5, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E601, kVar4);
                Context context5 = addEditRewardsCardCompactFragment.getContext();
                if (context5 != null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context5, "payment_zero_dollar_error");
                }
            } else if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.SYSTEM_FAILURE)) {
                Map<String, String> analyticsContextMap5 = addEditRewardsCardCompactFragment.getAnalyticsContextMap();
                String strPaymentCopy6 = PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardCompactFragment, "payment_balance_lookup_error");
                RewardsCardEntryViewModel rewardsCardEntryViewModel3 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    rewardsCardEntryViewModel3 = null;
                }
                String paymentErrorCodeFromBackend2 = rewardsCardEntryViewModel3.getPaymentErrorCodeFromBackend();
                com.disney.wdpro.analytics.k kVar5 = ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(kVar5, "analyticsHelper");
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap5, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy6, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, paymentErrorCodeFromBackend2, kVar5);
                Context context6 = addEditRewardsCardCompactFragment.getContext();
                if (context6 != null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context6, "payment_balance_lookup_error");
                }
            } else {
                Map<String, String> analyticsContextMap6 = addEditRewardsCardCompactFragment.getAnalyticsContextMap();
                String strPaymentCopy7 = PaymentCopyTextKt.paymentCopy((Fragment) addEditRewardsCardCompactFragment, "payment_balance_lookup_error");
                RewardsCardEntryViewModel rewardsCardEntryViewModel4 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    rewardsCardEntryViewModel4 = null;
                }
                String paymentErrorCodeFromBackend3 = rewardsCardEntryViewModel4.getPaymentErrorCodeFromBackend();
                com.disney.wdpro.analytics.k kVar6 = ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(kVar6, "analyticsHelper");
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap6, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, strPaymentCopy7, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, paymentErrorCodeFromBackend3, kVar6);
                Context context7 = addEditRewardsCardCompactFragment.getContext();
                if (context7 != null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context7, "payment_balance_lookup_error");
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditRewardsCardCompactFragment).crashHelper.recordCustomEvent("Failed to get RC Balance", "Balance Inquiry failure", linkedHashMap);
            jVar.svCardNumberField.showNotValid(true, strPaymentCopy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorLabel(DisplayCard rewardsCard) {
        String str;
        TextView textView;
        TextView textView2;
        TextView textView3;
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.isOrderAmountExceeded(rewardsCard)) {
            str = "payment_rewards_value_applied_overage_error";
        } else {
            str = cardValidator.isBalanceExceeded(rewardsCard) ? "payment_rewards_value_applied_balance_error" : "payment_rewards_value_applied_invalid_error";
        }
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        PaymentViewModel paymentViewModel = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        DisplayCard displayCard = (DisplayCard) rewardsCardEntryViewModel.getAppliedCardBalance().getValue();
        double balance = displayCard != null ? displayCard.getBalance() : 0.0d;
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
        } else {
            paymentViewModel = paymentViewModel2;
        }
        Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
        if (dDoubleValue <= balance) {
            balance = dDoubleValue;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, str, Double.valueOf(balance));
        rm.j jVar = this.currentView;
        if (jVar != null && (textView3 = jVar.appliedBalanceStatusLabel) != null) {
            textView3.setText(getFormattedErrorMessage(strPaymentCopy));
        }
        rm.j jVar2 = this.currentView;
        if (jVar2 != null && (textView2 = jVar2.appliedBalanceStatusLabel) != null) {
            textView2.setTextColor(androidx.core.content.a.getColor(requireContext(), com.disney.wdpro.b.payment_error));
        }
        rm.j jVar3 = this.currentView;
        if (jVar3 == null || (textView = jVar3.appliedBalanceStatusLabel) == null) {
            return;
        }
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
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.n4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditRewardsCardCompactFragment.showRemoveCardLabel$lambda$0$0(this.a, view);
                }
            });
        }
        rm.j jVar2 = this.currentView;
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        Context context = textView.getContext();
        textView.setText(context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_remove_credit_card_label_sv") : null);
        textView.setTextColor(textView.getResources().getColor(com.disney.wdpro.b.payment_dark_label));
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRemoveCardLabel$lambda$0$0(AddEditRewardsCardCompactFragment addEditRewardsCardCompactFragment, View view) {
        PaymentViewModel paymentViewModel = addEditRewardsCardCompactFragment.paymentViewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = addEditRewardsCardCompactFragment.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
        } else {
            rewardsCardEntryViewModel = rewardsCardEntryViewModel2;
        }
        rewardsCardEntryViewModel.updateSaveButtonStatus();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        RewardsCardEventListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof RewardsCardEventListener)) {
                throw new RuntimeException("Parent fragment must implement " + RewardsCardEventListener.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof RewardsCardEventListener)) {
                throw new RuntimeException(getContext() + " must implement " + RewardsCardEventListener.class.getSimpleName());
            }
            RewardsCardEventListener rewardsCardEventListenerRequireActivity = requireActivity();
            if (rewardsCardEventListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener");
            }
            parentFragment = rewardsCardEventListenerRequireActivity;
        }
        this.rewardsCardEventListener = parentFragment;
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.setIconUrl(this.iconUrl);
        setUpView();
        populateData();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.OnBackPressedListener
    public boolean onBackPressed() {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        if (rewardsCardEntryViewModel.getIsEditMode()) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel2 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel2 = null;
            }
            DisplayCard displayCard = (DisplayCard) rewardsCardEntryViewModel2.getAppliedCardBalance().getValue();
            if (displayCard != null) {
                displayCard.setAppliedAmount(displayCard.getOriginalAmountOnCard());
                RewardsCardEventListener rewardsCardEventListener = this.rewardsCardEventListener;
                if (rewardsCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener = null;
                }
                rewardsCardEventListener.onAppliedAmountChange(displayCard);
                PaymentViewModel paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                PaymentViewModel.validateStoredValueCard$default(paymentViewModel, displayCard, false, 2, null);
            }
        } else {
            RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel3 = null;
            }
            DisplayCard displayCard2 = (DisplayCard) rewardsCardEntryViewModel3.getAppliedCardBalance().getValue();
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
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        rm.j jVar = get_binding();
        this.currentView = jVar;
        if (jVar != null) {
            return jVar.b();
        }
        return null;
    }

    public /* synthetic */ AddEditRewardsCardCompactFragment(Boolean bool, String str, DisplayCard displayCard, AddEditSVCardCompactFragment.Flow flow, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, (i & 4) != 0 ? null : displayCard, (i & 8) != 0 ? AddEditSVCardCompactFragment.Flow.ADD_NEW_CARD_TO_ORDER : flow);
    }
}
