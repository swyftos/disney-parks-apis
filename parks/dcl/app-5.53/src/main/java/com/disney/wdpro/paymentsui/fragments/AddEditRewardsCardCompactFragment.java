package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.method.PasswordTransformationMethod;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.KeyboardUtil;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddEditRewardsCardCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002;<B/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u000f\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\r¢\u0006\u0004\b'\u0010\u000fJ\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "", "", "displaySecCode", "", "iconUrl", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardToEdit", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$Flow;", "flow", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/model/DisplayCard;Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$Flow;)V", "", "inject", "()V", "Landroid/view/View;", "view", "setUpView", "(Landroid/view/View;)V", "populateData", "hideErrorLabel", "rewardsCard", "showErrorLabel", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "message", "Landroid/text/SpannableString;", "getFormattedErrorMessage", "(Ljava/lang/String;)Landroid/text/SpannableString;", "navigateToNextStep", "isEditingRewardsCard", "()Z", "removeCard", "saveStoredValueCard", "token", "isCardInWalletOrOrder", "(Ljava/lang/String;)Z", "getAnalyticsPageName", "()Ljava/lang/String;", "initRecap", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$Flow;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "rewardsCardEventListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "rewardsCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "", "originalAmountOnCard", "D", "Flow", "RewardsCardEventListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddEditRewardsCardCompactFragment extends AddEditSVCardCompactFragment {
    public Map<Integer, View> _$_findViewCache;
    private final DisplayCard cardToEdit;
    private final Flow flow;
    private final String iconUrl;
    private double originalAmountOnCard;
    private PaymentViewModel paymentViewModel;
    private RewardsCardEntryViewModel rewardsCardEntryViewModel;
    private RewardsCardEventListener rewardsCardEventListener;

    /* JADX INFO: compiled from: AddEditRewardsCardCompactFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$Flow;", "", "(Ljava/lang/String;I)V", "EDIT_FROM_WALLET", "EDIT_FROM_PAYMENT_DETAILS", "ADD_NEW_CARD_TO_ORDER", "ADD_SAVED_CARD_TO_ORDER", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Flow {
        EDIT_FROM_WALLET,
        EDIT_FROM_PAYMENT_DETAILS,
        ADD_NEW_CARD_TO_ORDER,
        ADD_SAVED_CARD_TO_ORDER
    }

    /* JADX INFO: compiled from: AddEditRewardsCardCompactFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment$RewardsCardEventListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "", "navigateBack", "()V", "", "paymentHeader", "updatePaymentHeader", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "pendingNewRewardsCard", "title", "navigateToAddBackupPayment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "walletHeader", "navigateToWalletFromAddRewardsCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;Ljava/lang/String;)V", "navigateToPaymentCompactFromAddRewardsCardAndCleanStack", "", "loading", "onLoading", "(Z)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface RewardsCardEventListener extends DpayListener {
        void navigateBack();

        void navigateToAddBackupPayment(DisplayCard pendingNewRewardsCard, String title);

        void navigateToPaymentCompactFromAddRewardsCardAndCleanStack();

        void navigateToWalletFromAddRewardsCard(DisplayCard pendingNewRewardsCard, String title, String walletHeader);

        void onLoading(boolean loading);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        void updatePaymentHeader(String paymentHeader);
    }

    /* JADX INFO: compiled from: AddEditRewardsCardCompactFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Flow.values().length];
            try {
                iArr[Flow.EDIT_FROM_PAYMENT_DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Flow.EDIT_FROM_WALLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Flow.ADD_NEW_CARD_TO_ORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Flow.ADD_SAVED_CARD_TO_ORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void initRecap() {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddEditRewardsCardCompactFragment(Boolean bool, String iconUrl, DisplayCard displayCard, Flow flow) {
        super(bool);
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(flow, "flow");
        this._$_findViewCache = new LinkedHashMap();
        this.iconUrl = iconUrl;
        this.cardToEdit = displayCard;
        this.flow = flow;
    }

    public /* synthetic */ AddEditRewardsCardCompactFragment(Boolean bool, String str, DisplayCard displayCard, Flow flow, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, (i & 4) != 0 ? null : displayCard, (i & 8) != 0 ? Flow.ADD_NEW_CARD_TO_ORDER : flow);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityCreated(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        RewardsCardEventListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof RewardsCardEventListener)) {
                throw new RuntimeException("Parent fragment must implement " + RewardsCardEventListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof RewardsCardEventListener) {
            RewardsCardEventListener rewardsCardEventListenerRequireActivity = requireActivity();
            if (rewardsCardEventListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.RewardsCardEventListener");
            }
            parentFragment = rewardsCardEventListenerRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + RewardsCardEventListener.class.getSimpleName());
        }
        this.rewardsCardEventListener = parentFragment;
        initRecap();
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.setIconUrl(this.iconUrl);
        View view = getView();
        if (view != null) {
            setUpView(view);
            populateData(view);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void inject() throws UninitializedPropertyAccessException {
        FragmentUtilsKt.getPaymentsComponent(this).inject(this);
        this.rewardsCardEntryViewModel = (RewardsCardEntryViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(RewardsCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void setUpView(final View view) throws UninitializedPropertyAccessException {
        List<Validator> validators = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getValidators();
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        validators.add(rewardsCardEntryViewModel.getRewardsCardValidator());
        List<Validator> validators2 = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getValidators();
        RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel3 = null;
        }
        validators2.add(rewardsCardEntryViewModel3.getSecurityCodeValidator());
        int i = WhenMappings.$EnumSwitchMapping$0[this.flow.ordinal()];
        if (i == 1) {
            ((TextView) view.findViewById(R.id.removeCardButton)).setVisibility(0);
            ((TextView) view.findViewById(R.id.removeCardButton)).setText(getString(R.string.payment_remove_redemption_card));
            RewardsCardEventListener rewardsCardEventListener = this.rewardsCardEventListener;
            if (rewardsCardEventListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                rewardsCardEventListener = null;
            }
            String string = getString(R.string.payment_edit_rewards_redemption_card);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payme…_rewards_redemption_card)");
            rewardsCardEventListener.updatePaymentHeader(string);
        } else if (i == 2) {
            ((TextView) view.findViewById(R.id.removeCardButton)).setVisibility(0);
            ((TextView) view.findViewById(R.id.removeCardButton)).setText(getString(R.string.payment_remove_card_from_wallet_label));
            RewardsCardEventListener rewardsCardEventListener2 = this.rewardsCardEventListener;
            if (rewardsCardEventListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                rewardsCardEventListener2 = null;
            }
            String string2 = getString(R.string.payment_edit_rewards_redemption_card);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payme…_rewards_redemption_card)");
            rewardsCardEventListener2.updatePaymentHeader(string2);
        } else if (i == 3) {
            ((TextView) view.findViewById(R.id.removeCardButton)).setVisibility(8);
            RewardsCardEventListener rewardsCardEventListener3 = this.rewardsCardEventListener;
            if (rewardsCardEventListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                rewardsCardEventListener3 = null;
            }
            String string3 = getString(R.string.payment_add_rewards_redemption_card);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payme…_rewards_redemption_card)");
            rewardsCardEventListener3.updatePaymentHeader(string3);
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            if (paymentViewModel.isUserLoggedIn()) {
                PaymentViewModel paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel2 = null;
                }
                if (paymentViewModel2.isDrrcPresentInTheWallet()) {
                    ((CheckBox) view.findViewById(R.id.rewardsCardSaveToProfile)).setText(getString(R.string.payment_replace_existing_drrc));
                }
                TextView textView = (TextView) view.findViewById(R.id.creditSaveCardToProfileHint);
                CardValidator cardValidator = CardValidator.INSTANCE;
                String saveToProfileSubLabel = cardValidator.getSaveToProfileSubLabel();
                if (saveToProfileSubLabel == null) {
                    saveToProfileSubLabel = getString(R.string.payment_save_card_info);
                }
                textView.setText(saveToProfileSubLabel);
                textView.setVisibility(0);
                TextView textView2 = (TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer);
                String saveToProfileDisclaimer = cardValidator.getSaveToProfileDisclaimer();
                if (saveToProfileDisclaimer == null) {
                    saveToProfileDisclaimer = "";
                }
                textView2.setText(saveToProfileDisclaimer);
                textView2.setVisibility(0);
                ((CheckBox) view.findViewById(R.id.rewardsCardSaveToProfile)).setVisibility(0);
            }
        } else if (i == 4) {
            ((TextView) view.findViewById(R.id.removeCardButton)).setVisibility(8);
            RewardsCardEventListener rewardsCardEventListener4 = this.rewardsCardEventListener;
            if (rewardsCardEventListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                rewardsCardEventListener4 = null;
            }
            String string4 = getString(R.string.payment_add_rewards_redemption_card);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.payme…_rewards_redemption_card)");
            rewardsCardEventListener4.updatePaymentHeader(string4);
        }
        ((TextView) view.findViewById(R.id.removeCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.setUpView$lambda$4(this.f$0, view2);
            }
        });
        ((Button) view.findViewById(R.id.svSavePaymentCard)).setText(getString(R.string.payment_continue_button));
        RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel4 = null;
        }
        rewardsCardEntryViewModel4.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1<DisplayCard, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.setUpView.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DisplayCard displayCard) throws UninitializedPropertyAccessException {
                invoke2(displayCard);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DisplayCard it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                if (((CheckBox) view.findViewById(R.id.rewardsCardSaveToProfile)).isChecked()) {
                    CardDetails details = it.getDetails();
                    details.setWalletEdit(false);
                    details.setSaveToProfile(true);
                    details.setIssuer(it.getIssuer());
                    details.setCardDisplayNumber(it.getDisplayNumber());
                }
                this.navigateToNextStep(it);
            }
        }));
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getOnRemoveWalletCardProcessed().observe(getViewLifecycleOwner(), new EventObserver(new Function1<Unit, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.setUpView.5
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) throws UninitializedPropertyAccessException {
                invoke2(unit);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Unit it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                RewardsCardEventListener rewardsCardEventListener5 = AddEditRewardsCardCompactFragment.this.rewardsCardEventListener;
                if (rewardsCardEventListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener5 = null;
                }
                rewardsCardEventListener5.navigateBack();
            }
        }));
        RewardsCardEntryViewModel rewardsCardEntryViewModel5 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel5 = null;
        }
        rewardsCardEntryViewModel5.isLoading().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.setUpView$lambda$5(this.f$0, (Boolean) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel6 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel6 = null;
        }
        rewardsCardEntryViewModel6.getTokenizeError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.setUpView$lambda$7(this.f$0, view, (Throwable) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel7 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel7 = null;
        }
        rewardsCardEntryViewModel7.getCardBalanceError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.setUpView$lambda$11(this.f$0, view, (Throwable) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel8 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel8 = null;
        }
        rewardsCardEntryViewModel8.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                AddEditRewardsCardCompactFragment.setUpView$lambda$12(view, (String) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel9 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel9 = null;
        }
        rewardsCardEntryViewModel9.getAppliedCardBalance().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda7
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.setUpView$lambda$14(this.f$0, view, (DisplayCard) obj);
            }
        });
        ((Button) view.findViewById(R.id.svSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda8
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.setUpView$lambda$15(this.f$0, view2);
            }
        });
        EditText editText = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getEditText();
        editText.setTypeface(Typeface.DEFAULT);
        editText.setTransformationMethod(new PasswordTransformationMethod());
        editText.setInputType(2);
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        Button button = (Button) view.findViewById(R.id.svSavePaymentCard);
        if (button == null) {
            return;
        }
        RewardsCardEntryViewModel rewardsCardEntryViewModel10 = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
        } else {
            rewardsCardEntryViewModel2 = rewardsCardEntryViewModel10;
        }
        button.setEnabled(rewardsCardEntryViewModel2.getIsEditMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$4(AddEditRewardsCardCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.removeCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$5(AddEditRewardsCardCompactFragment this$0, Boolean loading) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RewardsCardEventListener rewardsCardEventListener = this$0.rewardsCardEventListener;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        Intrinsics.checkNotNullExpressionValue(loading, "loading");
        rewardsCardEventListener.onLoading(loading.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$7(AddEditRewardsCardCompactFragment this$0, View view, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (th != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel = null;
            }
            if (!Intrinsics.areEqual(rewardsCardEntryViewModel.getErrorCodeFromBackend(), "400")) {
                RewardsCardEventListener rewardsCardEventListener = this$0.rewardsCardEventListener;
                if (rewardsCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                    rewardsCardEventListener = null;
                }
                rewardsCardEventListener.onError("", "", th);
            }
            Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
            Context context = this$0.getContext();
            String string = context != null ? context.getString(R.string.payment_card_num_error) : null;
            AnalyticsHelper analyticsHelper = ((BaseFragment) this$0).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
            PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "RC", string, "GiftRewardCard", "400", analyticsHelper);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField);
            Context context2 = this$0.getContext();
            shopDisneyContentAwareTextField.setHelperText(context2 != null ? context2.getString(R.string.payment_card_num_error) : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Tokenize RC", "Tokenize failure", linkedHashMap);
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).showNotValid(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    public static final void setUpView$lambda$11(AddEditRewardsCardCompactFragment this$0, View view, Throwable th) throws UninitializedPropertyAccessException {
        String string;
        Unit unit;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        if (th != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.rewardsCardEntryViewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                rewardsCardEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = rewardsCardEntryViewModel.getErrorCard();
            if (errorCard != null) {
                if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                    Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
                    Context context = this$0.getContext();
                    String string2 = context != null ? context.getString(R.string.payment_balance_lookup_error) : null;
                    AnalyticsHelper analyticsHelper = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "RC", string2, "GiftRewardCard", "602", analyticsHelper);
                    Context context2 = this$0.getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.payment_balance_lookup_error);
                    } else {
                        string = null;
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), "inactive-account")) {
                    Map<String, String> analyticsContextMap2 = this$0.getAnalyticsContextMap();
                    Context context3 = this$0.getContext();
                    String string3 = context3 != null ? context3.getString(R.string.payment_invalid_card_balance) : null;
                    AnalyticsHelper analyticsHelper2 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, "RC", string3, "GiftRewardCard", "603", analyticsHelper2);
                    Context context4 = this$0.getContext();
                    if (context4 != null) {
                        string = context4.getString(R.string.payment_invalid_card_balance);
                    } else {
                        string = null;
                    }
                } else if (errorCard.getValue().getAmount() != null && DoubleExtensionsKt.isNotPositive(errorCard.getValue().getAmount())) {
                    Map<String, String> analyticsContextMap3 = this$0.getAnalyticsContextMap();
                    Context context5 = this$0.getContext();
                    String string4 = context5 != null ? context5.getString(R.string.payment_zero_dollar_error) : null;
                    AnalyticsHelper analyticsHelper3 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper3, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap3, "RC", string4, "GiftRewardCard", "601", analyticsHelper3);
                    Context context6 = this$0.getContext();
                    if (context6 != null) {
                        string = context6.getString(R.string.payment_zero_dollar_error);
                    } else {
                        string = null;
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), "system-failure")) {
                    Map<String, String> analyticsContextMap4 = this$0.getAnalyticsContextMap();
                    Context context7 = this$0.getContext();
                    String string5 = context7 != null ? context7.getString(R.string.payment_balance_lookup_error) : null;
                    RewardsCardEntryViewModel rewardsCardEntryViewModel2 = this$0.rewardsCardEntryViewModel;
                    if (rewardsCardEntryViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                        rewardsCardEntryViewModel2 = null;
                    }
                    String errorCodeFromBackend = rewardsCardEntryViewModel2.getErrorCodeFromBackend();
                    AnalyticsHelper analyticsHelper4 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper4, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap4, "RC", string5, "GiftRewardCard", errorCodeFromBackend, analyticsHelper4);
                    Context context8 = this$0.getContext();
                    if (context8 != null) {
                        string = context8.getString(R.string.payment_balance_lookup_error);
                    } else {
                        string = null;
                    }
                } else {
                    Map<String, String> analyticsContextMap5 = this$0.getAnalyticsContextMap();
                    Context context9 = this$0.getContext();
                    String string6 = context9 != null ? context9.getString(R.string.payment_balance_lookup_error) : null;
                    RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this$0.rewardsCardEntryViewModel;
                    if (rewardsCardEntryViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                        rewardsCardEntryViewModel3 = null;
                    }
                    String errorCodeFromBackend2 = rewardsCardEntryViewModel3.getErrorCodeFromBackend();
                    AnalyticsHelper analyticsHelper5 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper5, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap5, "RC", string6, "GiftRewardCard", errorCodeFromBackend2, analyticsHelper5);
                    Context context10 = this$0.getContext();
                    if (context10 != null) {
                        string = context10.getString(R.string.payment_balance_lookup_error);
                    } else {
                        string = null;
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                string = null;
                unit = null;
            }
            if (unit == null) {
                Map<String, String> analyticsContextMap6 = this$0.getAnalyticsContextMap();
                Context context11 = this$0.getContext();
                String string7 = context11 != null ? context11.getString(R.string.payment_balance_lookup_error) : null;
                RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this$0.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    rewardsCardEntryViewModel4 = null;
                }
                String errorCodeFromBackend3 = rewardsCardEntryViewModel4.getErrorCodeFromBackend();
                AnalyticsHelper analyticsHelper6 = ((BaseFragment) this$0).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper6, "analyticsHelper");
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap6, "RC", string7, "GiftRewardCard", errorCodeFromBackend3, analyticsHelper6);
                Context context12 = this$0.getContext();
                string = context12 != null ? context12.getString(R.string.payment_balance_lookup_error) : null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to get RC Balance", "Balance Inquiry failure", linkedHashMap);
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).showNotValid(true, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$12(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$14(final AddEditRewardsCardCompactFragment this$0, final View view, DisplayCard displayCard) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.rewardsCardEntryViewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        if (!rewardsCardEntryViewModel.getIsEditMode()) {
            String cardToken = displayCard.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "card.details.cardToken");
            if (this$0.isCardInWalletOrOrder(cardToken)) {
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField);
                Context context = this$0.getContext();
                shopDisneyContentAwareTextField.setErrorMessage(context != null ? context.getString(R.string.payment_duplicate_error) : null);
                RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this$0.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                } else {
                    rewardsCardEntryViewModel2 = rewardsCardEntryViewModel3;
                }
                rewardsCardEntryViewModel2.setDuplicate(true);
                ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).showNotValid(true);
                ((Button) view.findViewById(R.id.svSavePaymentCard)).setEnabled(false);
                return;
            }
        }
        RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this$0.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel4 = null;
        }
        rewardsCardEntryViewModel4.setDuplicate(false);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).setHelperText(null);
        if (DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
            PaymentViewModel paymentViewModel = this$0.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            Double d = (Double) paymentViewModel.remainingAmountToPay().getValue();
            if (d != null) {
                if (d.doubleValue() >= displayCard.getBalance()) {
                    dDoubleValue = displayCard.getBalance();
                } else {
                    dDoubleValue = d.doubleValue();
                }
                displayCard.setAppliedAmount(dDoubleValue);
            }
        }
        List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
        RewardsCardEntryViewModel rewardsCardEntryViewModel5 = this$0.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
        } else {
            rewardsCardEntryViewModel2 = rewardsCardEntryViewModel5;
        }
        this$0.loadStoredValueData(listListOfNotNull, rewardsCardEntryViewModel2.getIconUrl(), new StoredValueTileView.StoredValueTileViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$setUpView$10$2
            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountEntered(DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
            }

            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountValidated(DisplayCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                this.this$0.hideErrorLabel();
                ((Button) view.findViewById(R.id.svSavePaymentCard)).setEnabled(true);
            }

            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountError(DisplayCard card, String message) {
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(message, "message");
                this.this$0.showErrorLabel(card);
                ((Button) view.findViewById(R.id.svSavePaymentCard)).setEnabled(false);
            }
        }, this$0.flow == Flow.EDIT_FROM_WALLET);
        Button button = (Button) view.findViewById(R.id.svSavePaymentCard);
        if (button == null) {
            return;
        }
        button.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$15(AddEditRewardsCardCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RewardsCardEventListener rewardsCardEventListener = this$0.rewardsCardEventListener;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.SaveAddedCard, MapsKt.emptyMap());
        this$0.saveStoredValueCard();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void populateData(final View view) throws UninitializedPropertyAccessException {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        RewardsCardEventListener rewardsCardEventListener = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        String securityCode = rewardsCardEntryViewModel.getSecurityCode();
        if (securityCode != null) {
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setText(securityCode);
        }
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.populateData$lambda$19(view, this, view2, z);
            }
        });
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditRewardsCardCompactFragment.populateData$lambda$20(view, this, view2, z);
            }
        });
        EditText editText = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "view.svSecurityCodeField.editText");
        EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment.populateData.4
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) throws UninitializedPropertyAccessException {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String securityCode2) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(securityCode2, "securityCode");
                RewardsCardEntryViewModel rewardsCardEntryViewModel2 = AddEditRewardsCardCompactFragment.this.rewardsCardEntryViewModel;
                if (rewardsCardEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
                    rewardsCardEntryViewModel2 = null;
                }
                rewardsCardEntryViewModel2.updateSecurityCode(securityCode2);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void populateData$lambda$19(View view, AddEditRewardsCardCompactFragment this$0, View view2, boolean z) throws UninitializedPropertyAccessException {
        RewardsCardEntryViewModel rewardsCardEntryViewModel;
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Editable text = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "view.svCardNumberField.editText.text");
        String strReplace = new Regex("\\s").replace(text, "");
        if (z) {
            KeyboardUtil.showKeyboard(((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText());
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).clear();
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).clear();
            return;
        }
        if (!CardValidator.INSTANCE.validateSvCardNumber(strReplace)) {
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField);
            Context context = this$0.getContext();
            shopDisneyContentAwareTextField.setHelperText(context != null ? context.getString(R.string.payment_card_num_error) : null);
            return;
        }
        RewardsCardEventListener rewardsCardEventListener = this$0.rewardsCardEventListener;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.SaveAddedDRCCard, MapsKt.emptyMap());
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = this$0.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        } else {
            rewardsCardEntryViewModel = rewardsCardEntryViewModel2;
        }
        CardTypeEnum cardTypeEnum = CardTypeEnum.REWARDS_CARD;
        Boolean displaySecCode = this$0.getDisplaySecCode();
        RewardsCardEntryViewModel.getTokenizedCard$dpay_ui_release$default(rewardsCardEntryViewModel, strReplace, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void populateData$lambda$20(View view, AddEditRewardsCardCompactFragment this$0, View view2, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            KeyboardUtil.showKeyboard(((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getEditText());
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).clear();
            return;
        }
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        RewardsCardEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release$default(rewardsCardEntryViewModel, ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getEditText().getText().toString(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideErrorLabel() {
        ((TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel)).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorLabel(DisplayCard rewardsCard) {
        int i;
        TextView textView = (TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel);
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.isOrderAmountExceeded(rewardsCard)) {
            i = R.string.payment_rewards_value_applied_overage_error;
        } else {
            i = cardValidator.isBalanceExceeded(rewardsCard) ? R.string.payment_rewards_value_applied_balance_error : R.string.payment_rewards_value_applied_invalid_error;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(when {\n       …_invalid_error\n        })");
        textView.setText(getFormattedErrorMessage(string));
        ((TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel)).setTextColor(ContextCompat.getColor(requireContext(), R.color.payment_error));
        ((TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel)).setVisibility(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final SpannableString getFormattedErrorMessage(String message) throws UninitializedPropertyAccessException {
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
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        Double dValueOf = (Double) paymentViewModel.remainingAmountToPay().getValue();
        if (dValueOf == null) {
            dValueOf = Double.valueOf(0.0d);
        }
        double dDoubleValue = dValueOf.doubleValue();
        if (dDoubleValue <= balance) {
            balance = dDoubleValue;
        }
        String str = String.format(message, Arrays.copyOf(new Object[]{Double.valueOf(balance)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), StringsKt.indexOf$default(str, "\n", 0, false, 6, (Object) null), str.length(), 18);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void navigateToNextStep(DisplayCard rewardsCard) throws UninitializedPropertyAccessException {
        RewardsCardEventListener rewardsCardEventListener = null;
        if (isEditingRewardsCard()) {
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            if (paymentViewModel.isCardPresentInStoredValueCards(rewardsCard)) {
                PaymentViewModel paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel2 = null;
                }
                paymentViewModel2.addStoredValueCard(rewardsCard);
                RewardsCardEventListener rewardsCardEventListener2 = this.rewardsCardEventListener;
                if (rewardsCardEventListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
                } else {
                    rewardsCardEventListener = rewardsCardEventListener2;
                }
                rewardsCardEventListener.navigateBack();
                return;
            }
        }
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        if (paymentViewModel3.hasCreditCardSelected()) {
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel4 = null;
            }
            paymentViewModel4.addStoredValueCard(rewardsCard);
            RewardsCardEventListener rewardsCardEventListener3 = this.rewardsCardEventListener;
            if (rewardsCardEventListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            } else {
                rewardsCardEventListener = rewardsCardEventListener3;
            }
            rewardsCardEventListener.navigateToPaymentCompactFromAddRewardsCardAndCleanStack();
            return;
        }
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel5 = null;
        }
        if (paymentViewModel5.shouldNavigateToTheWalletFromAddRewardsCard()) {
            RewardsCardEventListener rewardsCardEventListener4 = this.rewardsCardEventListener;
            if (rewardsCardEventListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            } else {
                rewardsCardEventListener = rewardsCardEventListener4;
            }
            String string = getString(R.string.payment_add_backup_payment);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_add_backup_payment)");
            String string2 = getString(R.string.payment_select_one_of_your_saved_payment_methods);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payme…ur_saved_payment_methods)");
            rewardsCardEventListener.navigateToWalletFromAddRewardsCard(rewardsCard, string, string2);
            return;
        }
        RewardsCardEventListener rewardsCardEventListener5 = this.rewardsCardEventListener;
        if (rewardsCardEventListener5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
        } else {
            rewardsCardEventListener = rewardsCardEventListener5;
        }
        String string3 = getString(R.string.payment_enter_backup_payment);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payment_enter_backup_payment)");
        rewardsCardEventListener.navigateToAddBackupPayment(rewardsCard, string3);
    }

    private final boolean isEditingRewardsCard() {
        return this.cardToEdit != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void removeCard() throws UninitializedPropertyAccessException {
        RewardsCardEventListener rewardsCardEventListener = this.rewardsCardEventListener;
        RewardsCardEventListener rewardsCardEventListener2 = null;
        PaymentViewModel paymentViewModel = null;
        if (rewardsCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEventListener");
            rewardsCardEventListener = null;
        }
        rewardsCardEventListener.trackAction(PaymentsAnalyticsEvent.RemoveRedemptionCard, MapsKt.emptyMap());
        if (this.flow == Flow.EDIT_FROM_WALLET) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            paymentViewModel.processRemoveRewardsCardFromWallet();
            return;
        }
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void saveStoredValueCard() throws UninitializedPropertyAccessException {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsCardEntryViewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.saveCard();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final boolean isCardInWalletOrOrder(String token) throws UninitializedPropertyAccessException {
        List mutableList;
        List mutableList2;
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
        if (list == null || (mutableList2 = CollectionsKt.toMutableList((Collection) list)) == null || !CardHelperKt.isCardInList(mutableList2, token)) {
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            List list2 = (List) paymentViewModel2.getWalletCards().getValue();
            if (list2 == null || (mutableList = CollectionsKt.toMutableList((Collection) list2)) == null || !CardHelperKt.isCardInList(mutableList, token)) {
                return false;
            }
        }
        return true;
    }
}
