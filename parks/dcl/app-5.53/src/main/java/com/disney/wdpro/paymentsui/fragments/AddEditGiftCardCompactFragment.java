package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.method.PasswordTransformationMethod;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.Event;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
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

/* JADX INFO: compiled from: AddEditGiftCardCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0005*\u0001C\u0018\u00002\u00020\u00012\u00020\u0002:\u0001FB%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\rJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J+\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010:\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010@R\u0016\u0010A\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "", "", "displaySecCode", "", "iconUrl", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardToEdit", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "adjustRemainingBalanceLabel", "()V", "hideAppliedTotalLabel", "", "value", "showRemainingBalanceLabel", "(Ljava/lang/Double;)V", "showAppliedTotalLabel", "showRemoveCardLabel", "message", "showErrorLabel", "(Ljava/lang/String;)V", "reportSaveBtnAnalytic", "removeCardFromOrder", "saveStoredValueCard", "getAnalyticsPageName", "()Ljava/lang/String;", "initRecap", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "giftCardEventListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Ljava/lang/String;", "originalAmountOnCard", "D", "com/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1", "storedValueSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1;", "GiftCardEventListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class AddEditGiftCardCompactFragment extends AddEditSVCardCompactFragment {
    public Map<Integer, View> _$_findViewCache;
    private final DisplayCard cardToEdit;
    public View currentView;
    private GiftCardEventListener giftCardEventListener;
    private String iconUrl;
    private double originalAmountOnCard;
    private PaymentViewModel paymentViewModel;
    private final AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1 storedValueSummaryViewListener;
    private GiftCardsEntryViewModel viewModel;

    /* JADX INFO: compiled from: AddEditGiftCardCompactFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0010H&¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment$GiftCardEventListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "addStoredValueEvent", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "navigateBack", "onAppliedAmountChange", "onLoading", "loading", "", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "", "updatePaymentHeader", "title", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface GiftCardEventListener extends DpayListener {
        void addStoredValueEvent(DisplayCard card);

        void navigateBack();

        void onAppliedAmountChange(DisplayCard card);

        void onLoading(boolean loading);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        void updatePaymentHeader(String title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4(Boolean bool) {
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
    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1] */
    public AddEditGiftCardCompactFragment(Boolean bool, String iconUrl, DisplayCard displayCard) {
        super(bool);
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this._$_findViewCache = new LinkedHashMap();
        this.cardToEdit = displayCard;
        this.iconUrl = iconUrl;
        this.storedValueSummaryViewListener = new StoredValueTileView.StoredValueTileViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$storedValueSummaryViewListener$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountValidated(DisplayCard card) throws UninitializedPropertyAccessException {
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

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountEntered(DisplayCard card) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(card, "card");
                PaymentViewModel paymentViewModel = this.this$0.paymentViewModel;
                GiftCardsEntryViewModel giftCardsEntryViewModel = null;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel = null;
                }
                paymentViewModel.validateStoredValueCard(card);
                GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.this$0.viewModel;
                if (giftCardsEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    giftCardsEntryViewModel = giftCardsEntryViewModel2;
                }
                giftCardsEntryViewModel.updateSaveButtonStatus();
                this.this$0.adjustRemainingBalanceLabel();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.StoredValueTileViewListener
            public void onAppliedAmountError(DisplayCard card, String message) throws UninitializedPropertyAccessException {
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
        };
    }

    public /* synthetic */ AddEditGiftCardCompactFragment(Boolean bool, String str, DisplayCard displayCard, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, (i & 4) != 0 ? null : displayCard);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final View getCurrentView() throws UninitializedPropertyAccessException {
        View view = this.currentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentView");
        return null;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.currentView = view;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public void onCreate(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        this.viewModel = (GiftCardsEntryViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(GiftCardsEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditGCFrag", AddEditGiftCardCompactFragment.class.getName());
        setCurrentView(super.onCreateView(inflater, container, savedInstanceState));
        ((TextView) getCurrentView().findViewById(R.id.removeCardButton)).setVisibility(this.cardToEdit == null ? 8 : 0);
        List<Validator> validators = ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField)).getValidators();
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        validators.add(giftCardsEntryViewModel.getGiftCardValidator());
        List<Validator> validators2 = ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).getValidators();
        GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
        if (giftCardsEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel3 = null;
        }
        validators2.add(giftCardsEntryViewModel3.getSecurityCodeValidator());
        GiftCardsEntryViewModel giftCardsEntryViewModel4 = this.viewModel;
        if (giftCardsEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel4 = null;
        }
        giftCardsEntryViewModel4.isLoading().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onCreateView$lambda$1(this.f$0, (Boolean) obj);
            }
        });
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        paymentViewModel.remainingAmountToPay().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onCreateView$lambda$2(this.f$0, (Double) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel5 = this.viewModel;
        if (giftCardsEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel5 = null;
        }
        giftCardsEntryViewModel5.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1<DisplayCard, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.onCreateView.3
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
                AddEditGiftCardCompactFragment.this.reportSaveBtnAnalytic();
                GiftCardEventListener giftCardEventListener = AddEditGiftCardCompactFragment.this.giftCardEventListener;
                if (giftCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener = null;
                }
                giftCardEventListener.addStoredValueEvent(it);
            }
        }));
        GiftCardsEntryViewModel giftCardsEntryViewModel6 = this.viewModel;
        if (giftCardsEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel6 = null;
        }
        giftCardsEntryViewModel6.getSaveButtonEnabled().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                AddEditGiftCardCompactFragment.onCreateView$lambda$3(this.f$0, (Boolean) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel7 = this.viewModel;
        if (giftCardsEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel7 = null;
        }
        giftCardsEntryViewModel7.getShouldLockRadios().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                AddEditGiftCardCompactFragment.onCreateView$lambda$4((Boolean) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel8 = this.viewModel;
        if (giftCardsEntryViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel8 = null;
        }
        giftCardsEntryViewModel8.getTokenizeError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onCreateView$lambda$6(this.f$0, (Throwable) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel9 = this.viewModel;
        if (giftCardsEntryViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel9 = null;
        }
        giftCardsEntryViewModel9.getCardBalanceError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda6
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onCreateView$lambda$9(this.f$0, (Throwable) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel10 = this.viewModel;
        if (giftCardsEntryViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel10 = null;
        }
        giftCardsEntryViewModel10.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                AddEditGiftCardCompactFragment.onCreateView$lambda$10(this.f$0, (String) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel11 = this.viewModel;
        if (giftCardsEntryViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel2 = giftCardsEntryViewModel11;
        }
        giftCardsEntryViewModel2.getAppliedCardBalance().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda8
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onCreateView$lambda$13(this.f$0, (DisplayCard) obj);
            }
        });
        ((Button) getCurrentView().findViewById(R.id.svSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda9
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onCreateView$lambda$14(this.f$0, view);
            }
        });
        EditText editText = ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText();
        editText.setTypeface(Typeface.DEFAULT);
        editText.setTransformationMethod(new PasswordTransformationMethod());
        editText.setInputType(2);
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(8)});
        ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).setLabel(getString(R.string.payment_ean_label));
        ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).setContentLabel(getString(R.string.payment_ean_label_content));
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField);
        String eanErrorMessage = ContentCopyHelperKt.getEanErrorMessage(CardValidator.INSTANCE.getContentCopyData());
        if (eanErrorMessage == null) {
            eanErrorMessage = getString(R.string.payment_card_ean_error);
        }
        shopDisneyContentAwareTextField.setErrorMessage(eanErrorMessage);
        return getCurrentView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$1(AddEditGiftCardCompactFragment this$0, Boolean loading) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GiftCardEventListener giftCardEventListener = this$0.giftCardEventListener;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        Intrinsics.checkNotNullExpressionValue(loading, "loading");
        giftCardEventListener.onLoading(loading.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$2(AddEditGiftCardCompactFragment this$0, Double d) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            PaymentViewModel paymentViewModel3 = this$0.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            if (paymentViewModel2.getReadyStatus().getValue() != null) {
                this$0.adjustRemainingBalanceLabel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3(AddEditGiftCardCompactFragment this$0, Boolean enable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Button button = (Button) this$0.getCurrentView().findViewById(R.id.svSavePaymentCard);
        Intrinsics.checkNotNullExpressionValue(enable, "enable");
        button.setEnabled(enable.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$6(AddEditGiftCardCompactFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = this$0.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            if (!Intrinsics.areEqual(giftCardsEntryViewModel.getErrorCodeFromBackend(), "400")) {
                GiftCardEventListener giftCardEventListener = this$0.giftCardEventListener;
                if (giftCardEventListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    giftCardEventListener = null;
                }
                giftCardEventListener.onError("", "", th);
            }
            Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
            Context context = this$0.getContext();
            String string = context != null ? context.getString(R.string.payment_card_num_error) : null;
            AnalyticsHelper analyticsHelper = ((BaseFragment) this$0).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
            PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "GC", string, "GiftRewardCard", "400", analyticsHelper);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField);
            Context context2 = this$0.getContext();
            shopDisneyContentAwareTextField.setHelperText(context2 != null ? context2.getString(R.string.payment_card_num_error) : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Tokenize GC", "Tokenize failure", linkedHashMap);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = (ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField);
            Context context3 = this$0.getContext();
            shopDisneyContentAwareTextField2.setErrorMessage(context3 != null ? context3.getString(R.string.payment_card_num_error) : null);
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$9(AddEditGiftCardCompactFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = this$0.viewModel;
            String string = null;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = giftCardsEntryViewModel.getErrorCard();
            if (errorCard != null) {
                if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                    Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
                    Context context = this$0.getContext();
                    String string2 = context != null ? context.getString(R.string.payment_balance_lookup_error) : null;
                    AnalyticsHelper analyticsHelper = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "GC", string2, "GiftRewardCard", "602", analyticsHelper);
                    Context context2 = this$0.getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.payment_balance_lookup_error);
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), "inactive-account")) {
                    Map<String, String> analyticsContextMap2 = this$0.getAnalyticsContextMap();
                    Context context3 = this$0.getContext();
                    String string3 = context3 != null ? context3.getString(R.string.payment_invalid_card_balance) : null;
                    AnalyticsHelper analyticsHelper2 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, "GC", string3, "GiftRewardCard", "603", analyticsHelper2);
                    Context context4 = this$0.getContext();
                    if (context4 != null) {
                        string = context4.getString(R.string.payment_invalid_card_balance);
                    }
                } else if (errorCard.getValue().getAmount() != null && DoubleExtensionsKt.isNotPositive(errorCard.getValue().getAmount())) {
                    Map<String, String> analyticsContextMap3 = this$0.getAnalyticsContextMap();
                    Context context5 = this$0.getContext();
                    String string4 = context5 != null ? context5.getString(R.string.payment_zero_dollar_error) : null;
                    AnalyticsHelper analyticsHelper3 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper3, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap3, "GC", string4, "GiftRewardCard", "601", analyticsHelper3);
                    Context context6 = this$0.getContext();
                    if (context6 != null) {
                        string = context6.getString(R.string.payment_zero_dollar_error);
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), "system-failure")) {
                    Map<String, String> analyticsContextMap4 = this$0.getAnalyticsContextMap();
                    Context context7 = this$0.getContext();
                    String string5 = context7 != null ? context7.getString(R.string.payment_balance_lookup_error) : null;
                    GiftCardsEntryViewModel giftCardsEntryViewModel2 = this$0.viewModel;
                    if (giftCardsEntryViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        giftCardsEntryViewModel2 = null;
                    }
                    String errorCodeFromBackend = giftCardsEntryViewModel2.getErrorCodeFromBackend();
                    AnalyticsHelper analyticsHelper4 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper4, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap4, "GC", string5, "GiftRewardCard", errorCodeFromBackend, analyticsHelper4);
                    Context context8 = this$0.getContext();
                    if (context8 != null) {
                        string = context8.getString(R.string.payment_balance_lookup_error);
                    }
                } else {
                    Map<String, String> analyticsContextMap5 = this$0.getAnalyticsContextMap();
                    Context context9 = this$0.getContext();
                    String string6 = context9 != null ? context9.getString(R.string.payment_balance_lookup_error) : null;
                    GiftCardsEntryViewModel giftCardsEntryViewModel3 = this$0.viewModel;
                    if (giftCardsEntryViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        giftCardsEntryViewModel3 = null;
                    }
                    String errorCodeFromBackend2 = giftCardsEntryViewModel3.getErrorCodeFromBackend();
                    AnalyticsHelper analyticsHelper5 = ((BaseFragment) this$0).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(analyticsHelper5, "analyticsHelper");
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap5, "GC", string6, "GiftRewardCard", errorCodeFromBackend2, analyticsHelper5);
                    Context context10 = this$0.getContext();
                    if (context10 != null) {
                        string = context10.getString(R.string.payment_balance_lookup_error);
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to get GC Balance", "Balance Inquiry failure", linkedHashMap);
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$10(AddEditGiftCardCompactFragment this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$13(final AddEditGiftCardCompactFragment this$0, final DisplayCard displayCard) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GiftCardsEntryViewModel giftCardsEntryViewModel = this$0.viewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        if (!giftCardsEntryViewModel.getIsEditMode()) {
            PaymentViewModel paymentViewModel = this$0.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            String cardToken = displayCard.getDetails().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "card.details.cardToken");
            if (paymentViewModel.isCardInWalletOrOrder(cardToken)) {
                GiftCardsEntryViewModel giftCardsEntryViewModel3 = this$0.viewModel;
                if (giftCardsEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel3 = null;
                }
                giftCardsEntryViewModel3.setDuplicate(true);
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.svCardNumberField);
                Context context = this$0.getContext();
                shopDisneyContentAwareTextField.setErrorMessage(context != null ? context.getString(R.string.payment_duplicate_error) : null);
                ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
                GiftCardsEntryViewModel giftCardsEntryViewModel4 = this$0.viewModel;
                if (giftCardsEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    giftCardsEntryViewModel2 = giftCardsEntryViewModel4;
                }
                giftCardsEntryViewModel2.disableSaveButton();
                return;
            }
        }
        GiftCardsEntryViewModel giftCardsEntryViewModel5 = this$0.viewModel;
        if (giftCardsEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel5 = null;
        }
        giftCardsEntryViewModel5.setDuplicate(false);
        ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).setHelperText(null);
        if (DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
            PaymentViewModel paymentViewModel2 = this$0.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel2 = null;
            }
            Double d = (Double) paymentViewModel2.remainingAmountToPay().getValue();
            if (d != null) {
                if (d.doubleValue() >= displayCard.getBalance()) {
                    dDoubleValue = displayCard.getBalance();
                } else {
                    dDoubleValue = d.doubleValue();
                }
                displayCard.setAppliedAmount(dDoubleValue);
                if (DoubleExtensionsKt.isNotPositive(d)) {
                    GiftCardEventListener giftCardEventListener = this$0.giftCardEventListener;
                    if (giftCardEventListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        giftCardEventListener = null;
                    }
                    giftCardEventListener.trackAction(PaymentsAnalyticsEvent.giftcardfullvalue, MapsKt.emptyMap());
                } else {
                    GiftCardEventListener giftCardEventListener2 = this$0.giftCardEventListener;
                    if (giftCardEventListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        giftCardEventListener2 = null;
                    }
                    giftCardEventListener2.trackAction(PaymentsAnalyticsEvent.giftcardpartialvalue, MapsKt.emptyMap());
                }
            }
        }
        GiftCardEventListener giftCardEventListener3 = this$0.giftCardEventListener;
        if (giftCardEventListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener3 = null;
        }
        giftCardEventListener3.updatePaymentHeader("Add Gift Card Value");
        List listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
        GiftCardsEntryViewModel giftCardsEntryViewModel6 = this$0.viewModel;
        if (giftCardsEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel6 = null;
        }
        AddEditSVCardCompactFragment.loadStoredValueData$default(this$0, listListOfNotNull, giftCardsEntryViewModel6.getIconUrl(), this$0.storedValueSummaryViewListener, false, 8, null);
        if (displayCard.getIsLocked()) {
            GiftCardEventListener giftCardEventListener4 = this$0.giftCardEventListener;
            if (giftCardEventListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                giftCardEventListener4 = null;
            }
            String string = this$0.getString(R.string.payment_gift_card_locked_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_gift_card_locked_title)");
            String string2 = this$0.getString(R.string.payment_gift_card_locked_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payme…ift_card_locked_subtitle)");
            giftCardEventListener4.onError(string, string2, null);
            ((TextView) this$0.getCurrentView().findViewById(R.id.removeCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda13
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws UninitializedPropertyAccessException {
                    AddEditGiftCardCompactFragment.onCreateView$lambda$13$lambda$12(this.f$0, displayCard, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$13$lambda$12(AddEditGiftCardCompactFragment this$0, DisplayCard card, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        Intrinsics.checkNotNullExpressionValue(card, "card");
        paymentViewModel.unlockGiftCard(card);
        this$0.removeCardFromOrder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$14(AddEditGiftCardCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveStoredValueCard();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        DisplayCard displayCard;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        GiftCardEventListener giftCardEventListener = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        String securityCode = giftCardsEntryViewModel.getSecurityCode();
        if (securityCode != null) {
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setText(securityCode);
        }
        ((TextView) getCurrentView().findViewById(R.id.removeCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda10
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onViewCreated$lambda$17(this.f$0, view2);
            }
        });
        ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda11
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onViewCreated$lambda$19(this.f$0, view2, z);
            }
        });
        ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda12
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.onViewCreated$lambda$20(this.f$0, view2, z);
            }
        });
        EditText editText = ((ShopDisneyContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "currentView.svSecurityCodeField.editText");
        EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment.onViewCreated.5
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
                GiftCardsEntryViewModel giftCardsEntryViewModel2 = AddEditGiftCardCompactFragment.this.viewModel;
                if (giftCardsEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel2 = null;
                }
                giftCardsEntryViewModel2.updateSecurityCode(securityCode2);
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
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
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
        GiftCardEventListener giftCardEventListener5 = this.giftCardEventListener;
        if (giftCardEventListener5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
        } else {
            giftCardEventListener = giftCardEventListener5;
        }
        giftCardEventListener.updatePaymentHeader("Add a Gift Card");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$17(AddEditGiftCardCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.removeCardFromOrder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$19(AddEditGiftCardCompactFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        GiftCardsEntryViewModel giftCardsEntryViewModel;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Editable text = ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "currentView.svCardNumberField.editText.text");
        String strReplace = new Regex("\\s").replace(text, "");
        if (z) {
            KeyboardUtil.showKeyboard(((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).getEditText());
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).clear();
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).clear();
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField);
            Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "currentView.svCardNumberField");
            this$0.clearFloatingLabel(shopDisneyContentAwareTextField, this$0.getCurrentView());
            return;
        }
        if (!CardValidator.INSTANCE.validateSvCardNumber(strReplace)) {
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = (ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField);
            Context context = this$0.getContext();
            shopDisneyContentAwareTextField2.setHelperText(context != null ? context.getString(R.string.payment_card_num_error) : null);
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
            return;
        }
        GiftCardEventListener giftCardEventListener = this$0.giftCardEventListener;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        giftCardEventListener.trackAction(PaymentsAnalyticsEvent.SaveAddedGiftCard, MapsKt.emptyMap());
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this$0.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        } else {
            giftCardsEntryViewModel = giftCardsEntryViewModel2;
        }
        Editable text2 = ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "currentView.svCardNumberField.editText.text");
        String strReplace2 = new Regex("\\s").replace(text2, "");
        CardTypeEnum cardTypeEnum = CardTypeEnum.GIFT_CARD;
        Boolean displaySecCode = this$0.getDisplaySecCode();
        GiftCardsEntryViewModel.getTokenizedCard$dpay_ui_release$default(giftCardsEntryViewModel, strReplace2, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$20(AddEditGiftCardCompactFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Editable text = ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "currentView.svSecurityCodeField.editText.text");
        String strReplace = new Regex("\\s").replace(text, "");
        if (z) {
            KeyboardUtil.showKeyboard(((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText());
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).clear();
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField);
            Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "currentView.svSecurityCodeField");
            this$0.clearFloatingLabel(shopDisneyContentAwareTextField, this$0.getCurrentView());
            return;
        }
        if (!CardValidator.INSTANCE.validateGiftCardEan(strReplace)) {
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).setHelperText(this$0.requireContext().getString(R.string.payment_card_ean_error));
            ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).showNotValid(true);
            return;
        }
        GiftCardsEntryViewModel giftCardsEntryViewModel = this$0.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        GiftCardsEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release$default(giftCardsEntryViewModel, ((ShopDisneyContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText().getText().toString(), null, 2, null);
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        GiftCardEventListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof GiftCardEventListener) {
                this.giftCardEventListener = parentFragment;
                initRecap();
            } else {
                throw new RuntimeException(context + " must implement giftCardEventListener");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void adjustRemainingBalanceLabel() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel.getPayWithSvCards(), IssuerNameEnum.GC) == 0) {
            hideAppliedTotalLabel();
            return;
        }
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        if (!DoubleExtensionsKt.isNotPositive((Double) paymentViewModel3.remainingAmountToPay().getValue())) {
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            showRemainingBalanceLabel((Double) paymentViewModel2.remainingAmountToPay().getValue());
            return;
        }
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel5 = null;
        }
        Collection collection = (Collection) paymentViewModel5.getDisplayCreditCards().getValue();
        if (collection != null && !collection.isEmpty() && !CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired()) {
            showRemoveCardLabel();
            GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
            if (giftCardsEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                giftCardsEntryViewModel = giftCardsEntryViewModel2;
            }
            giftCardsEntryViewModel.disableSaveButton();
            return;
        }
        showAppliedTotalLabel();
    }

    private final void hideAppliedTotalLabel() {
        ((TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel)).setVisibility(8);
    }

    private final void showRemainingBalanceLabel(Double value) {
        ((TextView) _$_findCachedViewById(R.id.appliedBalanceStatusButton)).setVisibility(8);
        TextView textView = (TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel);
        StringBuilder sb = new StringBuilder();
        Context context = textView.getContext();
        sb.append(context != null ? context.getString(R.string.payment_partial_value_applied_prefix) : null);
        sb.append(value);
        sb.append(' ');
        Context context2 = textView.getContext();
        sb.append(context2 != null ? context2.getString(R.string.payment_partial_value_applied_suffix) : null);
        textView.setText(sb.toString());
        textView.setTextColor(textView.getResources().getColor(R.color.payment_dark_label));
        textView.setVisibility(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void showAppliedTotalLabel() throws UninitializedPropertyAccessException {
        ((TextView) _$_findCachedViewById(R.id.appliedBalanceStatusButton)).setVisibility(8);
        TextView textView = (TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel);
        Context context = textView.getContext();
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        textView.setText(context != null ? context.getString(R.string.payment_full_value_applied) : null);
        textView.setTextColor(textView.getResources().getColor(R.color.payment_dark_label));
        textView.setVisibility(0);
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel = giftCardsEntryViewModel2;
        }
        giftCardsEntryViewModel.updateSaveButtonStatus();
    }

    private final void showRemoveCardLabel() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.appliedBalanceStatusButton);
        textView.setVisibility(0);
        SpannableString spannableString = new SpannableString(textView.getResources().getString(R.string.payment_remove_credit_card_button));
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                AddEditGiftCardCompactFragment.showRemoveCardLabel$lambda$27$lambda$26(this.f$0, view);
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel);
        Context context = textView2.getContext();
        textView2.setText(context != null ? context.getString(R.string.payment_remove_credit_card_label) : null);
        textView2.setTextColor(textView2.getResources().getColor(R.color.payment_dark_label));
        textView2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void showRemoveCardLabel$lambda$27$lambda$26(AddEditGiftCardCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.paymentViewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this$0.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel = giftCardsEntryViewModel2;
        }
        giftCardsEntryViewModel.updateSaveButtonStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void showErrorLabel(String message) throws UninitializedPropertyAccessException {
        double dDoubleValue = 0.0d;
        Double dValueOf = Double.valueOf(0.0d);
        ((TextView) _$_findCachedViewById(R.id.appliedBalanceStatusButton)).setVisibility(8);
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        paymentViewModel.adjustRemainingBalance();
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        Double d = (Double) paymentViewModel3.remainingAmountToPay().getValue();
        if (d == null) {
            d = dValueOf;
        }
        double dDoubleValue2 = d.doubleValue();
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
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            Double d2 = (Double) paymentViewModel2.remainingAmountToPay().getValue();
            if (d2 != null) {
                dValueOf = d2;
            }
            dDoubleValue = dValueOf.doubleValue();
        }
        String str = String.format(message, Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        TextView textView = (TextView) _$_findCachedViewById(R.id.appliedBalanceStatusLabel);
        int iIndexOf$default = StringsKt.indexOf$default(message, "\n", 0, false, 6, (Object) null);
        textView.setVisibility(0);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), iIndexOf$default, str.length(), 18);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        textView.setTextColor(textView.getResources().getColor(R.color.payment_error));
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void reportSaveBtnAnalytic() throws UninitializedPropertyAccessException {
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        GiftCardEventListener giftCardEventListener = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        if (giftCardsEntryViewModel.getIsEditMode()) {
            GiftCardEventListener giftCardEventListener2 = this.giftCardEventListener;
            if (giftCardEventListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                giftCardEventListener2 = null;
            }
            giftCardEventListener2.trackAction(PaymentsAnalyticsEvent.GiftCardPaymentReviewed, MapsKt.emptyMap());
        }
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (DoubleExtensionsKt.isNotPositive((Double) paymentViewModel.remainingAmountToPay().getValue())) {
            GiftCardEventListener giftCardEventListener3 = this.giftCardEventListener;
            if (giftCardEventListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            } else {
                giftCardEventListener = giftCardEventListener3;
            }
            giftCardEventListener.trackAction(PaymentsAnalyticsEvent.FullValueGiftCardAdded, MapsKt.emptyMap());
            return;
        }
        GiftCardEventListener giftCardEventListener4 = this.giftCardEventListener;
        if (giftCardEventListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
        } else {
            giftCardEventListener = giftCardEventListener4;
        }
        giftCardEventListener.trackAction(PaymentsAnalyticsEvent.PartialValueGiftCardAdded, MapsKt.emptyMap());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void removeCardFromOrder() throws UninitializedPropertyAccessException {
        GiftCardEventListener giftCardEventListener = this.giftCardEventListener;
        GiftCardEventListener giftCardEventListener2 = null;
        if (giftCardEventListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            giftCardEventListener = null;
        }
        giftCardEventListener.trackAction(PaymentsAnalyticsEvent.GiftCardDeleted, MapsKt.emptyMap());
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void saveStoredValueCard() throws UninitializedPropertyAccessException {
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.saveCard();
    }
}
