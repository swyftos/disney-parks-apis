package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: AddEditRewardsCardFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001$B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J$\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0006\u0010#\u001a\u00020\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "displaySecCode", "", "iconUrl", "", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Class;)V", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "onNewRewardsCardEvent", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment$OnNewRewardsCardEvent;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "getAnalyticsPageName", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "saveCard", "OnNewRewardsCardEvent", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class AddEditRewardsCardFragment extends AddEditSVCardFragment {
    public Map<Integer, View> _$_findViewCache;
    public View currentView;
    private String iconUrl;
    private OnNewRewardsCardEvent onNewRewardsCardEvent;
    private RewardsCardEntryViewModel viewModel;

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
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

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddEditRewardsCardFragment(Boolean bool, String iconUrl, Class<DpayAnalyticsService> cls) {
        super(bool, CardTypeEnum.REWARDS_CARD, cls);
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this._$_findViewCache = new LinkedHashMap();
        this.iconUrl = iconUrl;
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

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public void onCreate(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        RewardsCardEntryViewModel rewardsCardEntryViewModel = (RewardsCardEntryViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(RewardsCardEntryViewModel.class);
        this.viewModel = rewardsCardEntryViewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.setIconUrl(this.iconUrl);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditRCFrag", AddEditRewardsCardFragment.class.getName());
        setCurrentView(super.onCreateView(inflater, container, savedInstanceState));
        List<Validator> validators = ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField)).getValidators();
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.viewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        validators.add(rewardsCardEntryViewModel.getRewardsCardValidator());
        List<Validator> validators2 = ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).getValidators();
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
        rewardsCardEntryViewModel3.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1<DisplayCard, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.onCreateView.1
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
                OnNewRewardsCardEvent onNewRewardsCardEvent = AddEditRewardsCardFragment.this.onNewRewardsCardEvent;
                if (onNewRewardsCardEvent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
                    onNewRewardsCardEvent = null;
                }
                onNewRewardsCardEvent.addStoredValueEvent(it);
            }
        }));
        RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this.viewModel;
        if (rewardsCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel4 = null;
        }
        rewardsCardEntryViewModel4.getReadyToAdd().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardFragment.onCreateView$lambda$1(this.f$0, (Boolean) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel5 = this.viewModel;
        if (rewardsCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel5 = null;
        }
        rewardsCardEntryViewModel5.isLoading().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                AddEditRewardsCardFragment.onCreateView$lambda$2(this.f$0, (Boolean) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel6 = this.viewModel;
        if (rewardsCardEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel6 = null;
        }
        rewardsCardEntryViewModel6.getTokenizeError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                AddEditRewardsCardFragment.onCreateView$lambda$5(this.f$0, (Throwable) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel7 = this.viewModel;
        if (rewardsCardEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel7 = null;
        }
        rewardsCardEntryViewModel7.getCardBalanceError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda6
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardFragment.onCreateView$lambda$12(this.f$0, (Throwable) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel8 = this.viewModel;
        if (rewardsCardEntryViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel8 = null;
        }
        rewardsCardEntryViewModel8.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda7
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardFragment.onCreateView$lambda$13(this.f$0, (String) obj);
            }
        });
        RewardsCardEntryViewModel rewardsCardEntryViewModel9 = this.viewModel;
        if (rewardsCardEntryViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel9 = null;
        }
        rewardsCardEntryViewModel9.getAppliedCardBalance().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda8
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardFragment.onCreateView$lambda$14(this.f$0, (DisplayCard) obj);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(activity);
            String string = activity.getString(R.string.payment_delete_sv_alert_title);
            Intrinsics.checkNotNullExpressionValue(string, "nonNullActivity.getStrin…nt_delete_sv_alert_title)");
            dpayAlertDialog.setTitle(string);
            String string2 = activity.getString(R.string.payment_delete_sv_alert_message);
            Intrinsics.checkNotNullExpressionValue(string2, "nonNullActivity.getStrin…_delete_sv_alert_message)");
            dpayAlertDialog.setMessage(string2);
            dpayAlertDialog.onClickPositiveBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$onCreateView$8$1$1
                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws UninitializedPropertyAccessException {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() throws UninitializedPropertyAccessException {
                    RewardsCardEntryViewModel rewardsCardEntryViewModel10 = this.this$0.viewModel;
                    if (rewardsCardEntryViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        rewardsCardEntryViewModel10 = null;
                    }
                    rewardsCardEntryViewModel10.clearDisplayCard();
                    DpayAnalyticsService aService = this.this$0.getAService();
                    if (aService != null) {
                        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.this$0.getAnalyticsContextMap(), PaymentsAnalyticsEvent.DeleteCard, aService);
                    }
                }
            });
            dpayAlertDialog.onClickCancelBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$onCreateView$8$1$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DpayAnalyticsService aService = this.this$0.getAService();
                    if (aService != null) {
                        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.this$0.getAnalyticsContextMap(), PaymentsAnalyticsEvent.KeepCard, aService);
                    }
                }
            });
            DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
            setDeleteWarning(dpayAlertDialog);
        }
        return getCurrentView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$1(AddEditRewardsCardFragment this$0, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            OnNewRewardsCardEvent onNewRewardsCardEvent = this$0.onNewRewardsCardEvent;
            if (onNewRewardsCardEvent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
                onNewRewardsCardEvent = null;
            }
            onNewRewardsCardEvent.readyToAdd(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreateView$lambda$2(AddEditRewardsCardFragment this$0, Boolean bool) throws NoWhenBranchMatchedException {
        int i;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Loader loaderFindViewById = this$0.getCurrentView().findViewById(R.id.loadingSvCardSpinner);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            i = 0;
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            i = 8;
        }
        loaderFindViewById.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(AddEditRewardsCardFragment this$0, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            DpayAnalyticsService aService$dpay_ui_release = this$0.getAService();
            if (aService$dpay_ui_release != null) {
                Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
                Context context = this$0.getContext();
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "RC", context != null ? context.getString(R.string.payment_card_num_error) : null, "GiftRewardCard", "400", aService$dpay_ui_release);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Tokenize RC", "Tokenize failure", linkedHashMap);
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$12(AddEditRewardsCardFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.viewModel;
            if (rewardsCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = rewardsCardEntryViewModel.getErrorCard();
            if (errorCard != null) {
                if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                    DpayAnalyticsService aService$dpay_ui_release = this$0.getAService();
                    if (aService$dpay_ui_release != null) {
                        Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
                        Context context = this$0.getContext();
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "RC", context != null ? context.getString(R.string.payment_balance_lookup_error) : null, "GiftRewardCard", "602", aService$dpay_ui_release);
                    }
                    TextView textView = (TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel);
                    Context context2 = this$0.getContext();
                    textView.setText(context2 != null ? context2.getString(R.string.payment_balance_lookup_error) : null);
                    RelativeLayout relativeLayout = (RelativeLayout) this$0.getCurrentView().findViewById(R.id.svCardInputLayout);
                    Context context3 = this$0.getContext();
                    relativeLayout.setContentDescription(context3 != null ? context3.getString(R.string.payment_balance_lookup_error_content) : null);
                } else if (Intrinsics.areEqual(th.getMessage(), "inactive-account")) {
                    DpayAnalyticsService aService$dpay_ui_release2 = this$0.getAService();
                    if (aService$dpay_ui_release2 != null) {
                        Map<String, String> analyticsContextMap2 = this$0.getAnalyticsContextMap();
                        Context context4 = this$0.getContext();
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, "RC", context4 != null ? context4.getString(R.string.payment_invalid_card_balance) : null, "GiftRewardCard", "603", aService$dpay_ui_release2);
                    }
                    TextView textView2 = (TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel);
                    Context context5 = this$0.getContext();
                    textView2.setText(context5 != null ? context5.getString(R.string.payment_invalid_card_balance) : null);
                    RelativeLayout relativeLayout2 = (RelativeLayout) this$0.getCurrentView().findViewById(R.id.svCardInputLayout);
                    Context context6 = this$0.getContext();
                    relativeLayout2.setContentDescription(context6 != null ? context6.getString(R.string.payment_invalid_card_balance_content) : null);
                } else if (DoubleExtensionsKt.isNotPositive(errorCard.getValue().getAmount())) {
                    DpayAnalyticsService aService$dpay_ui_release3 = this$0.getAService();
                    if (aService$dpay_ui_release3 != null) {
                        Map<String, String> analyticsContextMap3 = this$0.getAnalyticsContextMap();
                        Context context7 = this$0.getContext();
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap3, "RC", context7 != null ? context7.getString(R.string.payment_zero_dollar_error) : null, "GiftRewardCard", "601", aService$dpay_ui_release3);
                    }
                    TextView textView3 = (TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel);
                    Context context8 = this$0.getContext();
                    textView3.setText(context8 != null ? context8.getString(R.string.payment_zero_dollar_error) : null);
                    RelativeLayout relativeLayout3 = (RelativeLayout) this$0.getCurrentView().findViewById(R.id.svCardInputLayout);
                    Context context9 = this$0.getContext();
                    relativeLayout3.setContentDescription(context9 != null ? context9.getString(R.string.payment_zero_dollar_error_content) : null);
                } else {
                    DpayAnalyticsService aService$dpay_ui_release4 = this$0.getAService();
                    if (aService$dpay_ui_release4 != null) {
                        Map<String, String> analyticsContextMap4 = this$0.getAnalyticsContextMap();
                        Context context10 = this$0.getContext();
                        String string = context10 != null ? context10.getString(R.string.payment_balance_lookup_error) : null;
                        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = this$0.viewModel;
                        if (rewardsCardEntryViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            rewardsCardEntryViewModel2 = null;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap4, "RC", string, "GiftRewardCard", rewardsCardEntryViewModel2.getErrorCodeFromBackend(), aService$dpay_ui_release4);
                    }
                    TextView textView4 = (TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel);
                    Context context11 = this$0.getContext();
                    textView4.setText(context11 != null ? context11.getString(R.string.payment_balance_lookup_error) : null);
                    RelativeLayout relativeLayout4 = (RelativeLayout) this$0.getCurrentView().findViewById(R.id.svCardInputLayout);
                    Context context12 = this$0.getContext();
                    relativeLayout4.setContentDescription(context12 != null ? context12.getString(R.string.payment_balance_lookup_error_content) : null);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to get RC Balance", "Balance Inquiry failure", linkedHashMap);
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$13(AddEditRewardsCardFragment this$0, String str) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).setText(str);
        PaymentViewModel payViewModel = this$0.getPayViewModel();
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.viewModel;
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
        RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this$0.viewModel;
        if (rewardsCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            rewardsCardEntryViewModel2 = rewardsCardEntryViewModel3;
        }
        rewardsCardEntryViewModel2.setDuplicate(zIsCardInWalletOrOrder);
        if (zIsCardInWalletOrOrder) {
            TextView textView = (TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel);
            String duplicateCardLabel = ContentCopyHelperKt.getDuplicateCardLabel(CardValidator.INSTANCE.getContentCopyData());
            if (duplicateCardLabel == null) {
                duplicateCardLabel = this$0.getResources().getString(R.string.payment_duplicate_error);
            }
            textView.setText(duplicateCardLabel);
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$14(AddEditRewardsCardFragment this$0, DisplayCard displayCard) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel payViewModel = this$0.getPayViewModel();
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.viewModel;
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
        RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this$0.viewModel;
        if (rewardsCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel3 = null;
        }
        rewardsCardEntryViewModel3.setDuplicate(zIsCardInWalletOrOrder);
        if (!zIsCardInWalletOrOrder) {
            List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
            View currentView = this$0.getCurrentView();
            RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this$0.viewModel;
            if (rewardsCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                rewardsCardEntryViewModel2 = rewardsCardEntryViewModel4;
            }
            this$0.loadStoredValueData(listListOfNotNull, currentView, rewardsCardEntryViewModel2.getIconUrl());
            return;
        }
        TextView textView = (TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel);
        String duplicateCardLabel = ContentCopyHelperKt.getDuplicateCardLabel(CardValidator.INSTANCE.getContentCopyData());
        if (duplicateCardLabel == null) {
            duplicateCardLabel = this$0.getResources().getString(R.string.payment_duplicate_error);
        }
        textView.setText(duplicateCardLabel);
        ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
        ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.viewModel;
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.getShouldLockRadios().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditRewardsCardFragment.onViewCreated$lambda$17(this.f$0, (Boolean) obj);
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
            ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).setText(securityCode);
        }
        ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditRewardsCardFragment.onViewCreated$lambda$21(this.f$0, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditRewardsCardFragment.onViewCreated$lambda$23(this.f$0, view2, z);
            }
        });
        EditText editText = ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "currentView.svSecurityCodeField.editText");
        EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.onViewCreated.5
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
                RewardsCardEntryViewModel rewardsCardEntryViewModel4 = AddEditRewardsCardFragment.this.viewModel;
                if (rewardsCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    rewardsCardEntryViewModel4 = null;
                }
                rewardsCardEntryViewModel4.updateSecurityCode(securityCode2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$17(AddEditRewardsCardFragment this$0, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnNewRewardsCardEvent onNewRewardsCardEvent = this$0.onNewRewardsCardEvent;
        if (onNewRewardsCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
            onNewRewardsCardEvent = null;
        }
        OnNewRewardsCardEvent.DefaultImpls.shouldLockRewardsRadio$default(onNewRewardsCardEvent, bool, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$21(AddEditRewardsCardFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        EditText editText;
        Editable text;
        RewardsCardEntryViewModel rewardsCardEntryViewModel;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RewardsCardEntryViewModel rewardsCardEntryViewModel2 = null;
        if (z) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel3 = this$0.viewModel;
            if (rewardsCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                rewardsCardEntryViewModel2 = rewardsCardEntryViewModel3;
            }
            rewardsCardEntryViewModel2.setDuplicate(false);
            KeyboardUtil.showKeyboard(((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).getEditText());
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).clear();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField);
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "currentView.svSecurityCodeField");
            this$0.clearFloatingLabel(dpayHyperionContentAwareTextField, this$0.getCurrentView());
            return;
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = (DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField);
        if (dpayHyperionContentAwareTextField2 == null || (editText = dpayHyperionContentAwareTextField2.getEditText()) == null || (text = editText.getText()) == null) {
            return;
        }
        if (text.length() > 0) {
            RewardsCardEntryViewModel rewardsCardEntryViewModel4 = this$0.viewModel;
            if (rewardsCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                rewardsCardEntryViewModel4 = null;
            }
            if (!rewardsCardEntryViewModel4.getIsDuplicate()) {
                RewardsCardEntryViewModel rewardsCardEntryViewModel5 = this$0.viewModel;
                if (rewardsCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    rewardsCardEntryViewModel = null;
                } else {
                    rewardsCardEntryViewModel = rewardsCardEntryViewModel5;
                }
                String strReplace = new Regex("\\s").replace(text, "");
                CardTypeEnum cardTypeEnum = CardTypeEnum.REWARDS_CARD;
                Boolean displaySecCode = this$0.getDisplaySecCode();
                RewardsCardEntryViewModel.getTokenizedCard$dpay_ui_release$default(rewardsCardEntryViewModel, strReplace, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, null, 24, null);
                return;
            }
        }
        ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setText(this$0.getResources().getString(R.string.payment_card_num_error));
        ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$23(AddEditRewardsCardFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            KeyboardUtil.showKeyboard(((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText());
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).clear();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField);
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "currentView.svSecurityCodeField");
            this$0.clearFloatingLabel(dpayHyperionContentAwareTextField, this$0.getCurrentView());
            return;
        }
        Editable text = ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText().getText();
        if (text != null) {
            if (text.toString().length() > 0 && ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getVisibility() == 0) {
                RewardsCardEntryViewModel rewardsCardEntryViewModel = this$0.viewModel;
                if (rewardsCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    rewardsCardEntryViewModel = null;
                }
                RewardsCardEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release$default(rewardsCardEntryViewModel, text.toString(), null, 2, null);
                return;
            }
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueSecCodeErrorLabel)).setVisibility(0);
        }
    }

    public void onAttach(Context context) {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void saveCard() throws UninitializedPropertyAccessException {
        RewardsCardEntryViewModel rewardsCardEntryViewModel = this.viewModel;
        if (rewardsCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            rewardsCardEntryViewModel = null;
        }
        rewardsCardEntryViewModel.saveCard();
    }

    /* JADX INFO: compiled from: AddEditRewardsCardFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\bH&¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment$OnNewRewardsCardEvent;", "", "addStoredValueEvent", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "readyToAdd", "isReady", "", "shouldLockRewardsRadio", "shoudLock", "showDeleteWarning", "(Ljava/lang/Boolean;Z)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnNewRewardsCardEvent {
        void addStoredValueEvent(DisplayCard card);

        void readyToAdd(boolean isReady);

        void shouldLockRewardsRadio(Boolean shoudLock, boolean showDeleteWarning);

        /* JADX INFO: compiled from: AddEditRewardsCardFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void shouldLockRewardsRadio$default(OnNewRewardsCardEvent onNewRewardsCardEvent, Boolean bool, boolean z, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldLockRewardsRadio");
                }
                if ((i & 2) != 0) {
                    z = true;
                }
                onNewRewardsCardEvent.shouldLockRewardsRadio(bool, z);
            }
        }
    }
}
