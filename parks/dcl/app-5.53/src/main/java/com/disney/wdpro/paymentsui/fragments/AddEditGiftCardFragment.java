package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
import com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner;
import com.disney.wdpro.paymentsui.barcodescanner.integration.IntentIntegrator;
import com.disney.wdpro.paymentsui.barcodescanner.integration.IntentResult;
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
import com.disney.wdpro.paymentsui.utils.TextViewExtensionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddEditGiftCardFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00012B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\"\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J$\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0006\u0010/\u001a\u00020\u0019J\u0010\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u0003H\u0002R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "displaySecCode", "", "iconUrl", "", "analyticsServiceClass", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Class;)V", "analyticsService", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "navigationWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "onNewGiftCardEvent", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment$OnNewGiftCardEvent;", "scanCardWarning", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "createIntentForBrowser", "", "url", "getAnalyticsPageName", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onAttach", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "saveCard", "selectNumberInputWithErrorDisplayed", "showWarning", "OnNewGiftCardEvent", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class AddEditGiftCardFragment extends AddEditSVCardFragment {
    public Map<Integer, View> _$_findViewCache;
    private Class<DpayAnalyticsService> analyticsService;
    public View currentView;
    private String iconUrl;
    private DpayAlertDialog navigationWarning;
    private OnNewGiftCardEvent onNewGiftCardEvent;
    private boolean scanCardWarning;
    private GiftCardsEntryViewModel viewModel;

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
    public AddEditGiftCardFragment(Boolean bool, String iconUrl, Class<DpayAnalyticsService> cls) {
        super(bool, CardTypeEnum.GIFT_CARD, cls);
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this._$_findViewCache = new LinkedHashMap();
        this.analyticsService = cls;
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
        GiftCardsEntryViewModel giftCardsEntryViewModel = (GiftCardsEntryViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(GiftCardsEntryViewModel.class);
        this.viewModel = giftCardsEntryViewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.setIconUrl(this.iconUrl);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditGCFrag", AddEditGiftCardFragment.class.getName());
        setCurrentView(super.onCreateView(inflater, container, savedInstanceState));
        TextView textView = (TextView) getCurrentView().findViewById(R.id.svCardPostUsage);
        Intrinsics.checkNotNullExpressionValue(textView, "currentView.svCardPostUsage");
        String string = getString(R.string.payment_gift_post_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_gift_post_label)");
        TextViewExtensionsKt.setTextWithLinkSupport(textView, string, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.onCreateView.1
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
            public final void invoke2(final String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity activity = AddEditGiftCardFragment.this.getActivity();
                if (activity != null) {
                    final AddEditGiftCardFragment addEditGiftCardFragment = AddEditGiftCardFragment.this;
                    DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(activity);
                    DpayAnalyticsService aService$dpay_ui_release = addEditGiftCardFragment.getAService();
                    if (aService$dpay_ui_release != null) {
                        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.MultipleCardSite, aService$dpay_ui_release);
                    }
                    String string2 = activity.getString(R.string.payment_navigate_gift_alert_title);
                    Intrinsics.checkNotNullExpressionValue(string2, "nonNullActivity.getStrin…avigate_gift_alert_title)");
                    dpayAlertDialog.setTitle(string2);
                    String string3 = activity.getString(R.string.payment_delete_alert_ok_btn);
                    Intrinsics.checkNotNullExpressionValue(string3, "nonNullActivity.getStrin…ment_delete_alert_ok_btn)");
                    dpayAlertDialog.setPositiveBtn(string3);
                    String string4 = activity.getString(R.string.payment_delete_alert_cancel_btn);
                    Intrinsics.checkNotNullExpressionValue(string4, "nonNullActivity.getStrin…_delete_alert_cancel_btn)");
                    dpayAlertDialog.setCancelBtn(string4);
                    dpayAlertDialog.onClickPositiveBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$onCreateView$1$1$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            addEditGiftCardFragment.createIntentForBrowser(it);
                            DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
                            if (aService != null) {
                                PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.OpenBrowser, aService);
                            }
                        }
                    });
                    dpayAlertDialog.onClickCancelBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$onCreateView$1$1$1$3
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
                            DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
                            if (aService != null) {
                                PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.CancelBrowserOpen, aService);
                            }
                        }
                    });
                    DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
                    dpayAlertDialog.show();
                    addEditGiftCardFragment.navigationWarning = dpayAlertDialog;
                }
            }
        });
        List<Validator> validators = ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField)).getValidators();
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        validators.add(giftCardsEntryViewModel.getGiftCardValidator());
        List<Validator> validators2 = ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).getValidators();
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel2 = null;
        }
        validators2.add(giftCardsEntryViewModel2.getSecurityCodeValidator());
        ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).setContentLabel(getString(R.string.payment_ean_label_content));
        GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
        if (giftCardsEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel3 = null;
        }
        giftCardsEntryViewModel3.isLoading().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                AddEditGiftCardFragment.onCreateView$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel4 = this.viewModel;
        if (giftCardsEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel4 = null;
        }
        giftCardsEntryViewModel4.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1<DisplayCard, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.onCreateView.3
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
                OnNewGiftCardEvent onNewGiftCardEvent = AddEditGiftCardFragment.this.onNewGiftCardEvent;
                if (onNewGiftCardEvent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                    onNewGiftCardEvent = null;
                }
                onNewGiftCardEvent.addStoredValueEvent(it);
            }
        }));
        GiftCardsEntryViewModel giftCardsEntryViewModel5 = this.viewModel;
        if (giftCardsEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel5 = null;
        }
        giftCardsEntryViewModel5.getReadyToAdd().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardFragment.onCreateView$lambda$2(this.f$0, (Boolean) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel6 = this.viewModel;
        if (giftCardsEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel6 = null;
        }
        giftCardsEntryViewModel6.getTokenizeError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                AddEditGiftCardFragment.onCreateView$lambda$5(this.f$0, (Throwable) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel7 = this.viewModel;
        if (giftCardsEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel7 = null;
        }
        giftCardsEntryViewModel7.getCardBalanceError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda6
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardFragment.onCreateView$lambda$12(this.f$0, (Throwable) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel8 = this.viewModel;
        if (giftCardsEntryViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel8 = null;
        }
        giftCardsEntryViewModel8.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda7
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardFragment.onCreateView$lambda$13(this.f$0, (String) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel9 = this.viewModel;
        if (giftCardsEntryViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel9 = null;
        }
        giftCardsEntryViewModel9.getAppliedCardBalance().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda8
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardFragment.onCreateView$lambda$14(this.f$0, (DisplayCard) obj);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(activity);
            String string2 = activity.getString(R.string.payment_delete_sv_alert_title);
            Intrinsics.checkNotNullExpressionValue(string2, "nonNullActivity.getStrin…nt_delete_sv_alert_title)");
            dpayAlertDialog.setTitle(string2);
            String string3 = activity.getString(R.string.payment_delete_sv_alert_message);
            Intrinsics.checkNotNullExpressionValue(string3, "nonNullActivity.getStrin…_delete_sv_alert_message)");
            dpayAlertDialog.setMessage(string3);
            dpayAlertDialog.onClickPositiveBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$onCreateView$9$1$1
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
                    GiftCardsEntryViewModel giftCardsEntryViewModel10 = this.this$0.viewModel;
                    if (giftCardsEntryViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        giftCardsEntryViewModel10 = null;
                    }
                    giftCardsEntryViewModel10.clearDisplayCard();
                    DpayAnalyticsService aService = this.this$0.getAService();
                    if (aService != null) {
                        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.this$0.getAnalyticsContextMap(), PaymentsAnalyticsEvent.DeleteCard, aService);
                    }
                }
            });
            dpayAlertDialog.onClickCancelBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$onCreateView$9$1$2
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
        if (CardValidator.INSTANCE.getFinancialSettingsHelper().getShouldScanGiftCards()) {
            ((Button) getCurrentView().findViewById(R.id.scanStoredValueCardButton)).setVisibility(0);
            ((Button) getCurrentView().findViewById(R.id.scanStoredValueCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditGiftCardFragment.onCreateView$lambda$17(this.f$0, view);
                }
            });
        }
        return getCurrentView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreateView$lambda$0(AddEditGiftCardFragment this$0, Boolean bool) throws NoWhenBranchMatchedException {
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
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$2(AddEditGiftCardFragment this$0, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            OnNewGiftCardEvent onNewGiftCardEvent = this$0.onNewGiftCardEvent;
            if (onNewGiftCardEvent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                onNewGiftCardEvent = null;
            }
            onNewGiftCardEvent.readyToAdd(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(AddEditGiftCardFragment this$0, Throwable th) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            DpayAnalyticsService aService$dpay_ui_release = this$0.getAService();
            if (aService$dpay_ui_release != null) {
                Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
                Context context = this$0.getContext();
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "GC", context != null ? context.getString(R.string.payment_card_num_error) : null, "GiftRewardCard", "400", aService$dpay_ui_release);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Tokenize GC", "Tokenize failure", linkedHashMap);
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$12(AddEditGiftCardFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = this$0.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = giftCardsEntryViewModel.getErrorCard();
            if (errorCard != null) {
                if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                    DpayAnalyticsService aService$dpay_ui_release = this$0.getAService();
                    if (aService$dpay_ui_release != null) {
                        Map<String, String> analyticsContextMap = this$0.getAnalyticsContextMap();
                        Context context = this$0.getContext();
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, "GC", context != null ? context.getString(R.string.payment_balance_lookup_error) : null, "GiftRewardCard", "602", aService$dpay_ui_release);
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
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, "GC", context4 != null ? context4.getString(R.string.payment_invalid_card_balance) : null, "GiftRewardCard", "603", aService$dpay_ui_release2);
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
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap3, "GC", context7 != null ? context7.getString(R.string.payment_zero_dollar_error) : null, "GiftRewardCard", "601", aService$dpay_ui_release3);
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
                        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this$0.viewModel;
                        if (giftCardsEntryViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            giftCardsEntryViewModel2 = null;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap4, "GC", string, "GiftRewardCard", giftCardsEntryViewModel2.getErrorCodeFromBackend(), aService$dpay_ui_release4);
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
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to get GC Balance", "Balance Inquiry failure", linkedHashMap);
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).showNotValid(true);
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$13(AddEditGiftCardFragment this$0, String str) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnNewGiftCardEvent onNewGiftCardEvent = this$0.onNewGiftCardEvent;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        onNewGiftCardEvent.onScannerTimeout(false);
        ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).setText(str);
        PaymentViewModel payViewModel = this$0.getPayViewModel();
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this$0.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel2 = null;
        }
        String token = giftCardsEntryViewModel2.getToken();
        if (token == null) {
            token = "";
        }
        boolean zIsCardInWalletOrOrder = payViewModel.isCardInWalletOrOrder(token);
        GiftCardsEntryViewModel giftCardsEntryViewModel3 = this$0.viewModel;
        if (giftCardsEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel = giftCardsEntryViewModel3;
        }
        giftCardsEntryViewModel.setDuplicate(zIsCardInWalletOrOrder);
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
    public static final void onCreateView$lambda$14(AddEditGiftCardFragment this$0, DisplayCard displayCard) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnNewGiftCardEvent onNewGiftCardEvent = this$0.onNewGiftCardEvent;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        onNewGiftCardEvent.onScannerTimeout(false);
        PaymentViewModel payViewModel = this$0.getPayViewModel();
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this$0.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel2 = null;
        }
        String token = giftCardsEntryViewModel2.getToken();
        if (token == null) {
            token = "";
        }
        boolean zIsCardInWalletOrOrder = payViewModel.isCardInWalletOrOrder(token);
        GiftCardsEntryViewModel giftCardsEntryViewModel3 = this$0.viewModel;
        if (giftCardsEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel3 = null;
        }
        giftCardsEntryViewModel3.setDuplicate(zIsCardInWalletOrOrder);
        if (!zIsCardInWalletOrOrder) {
            List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
            View currentView = this$0.getCurrentView();
            GiftCardsEntryViewModel giftCardsEntryViewModel4 = this$0.viewModel;
            if (giftCardsEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                giftCardsEntryViewModel = giftCardsEntryViewModel4;
            }
            this$0.loadStoredValueData(listListOfNotNull, currentView, giftCardsEntryViewModel.getIconUrl());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$17(AddEditGiftCardFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DpayAnalyticsService aService$dpay_ui_release = this$0.getAService();
        if (aService$dpay_ui_release != null) {
            aService$dpay_ui_release.trackAction(PaymentsAnalyticsEvent.OpenScanner, MapsKt.emptyMap());
        }
        IntentIntegrator.forSupportFragment(this$0).setDesiredBarcodeFormats(CollectionsKt.listOf("PDF417")).setCaptureActivity(DpayBarcodeScanner.class).setDpayAnalyticsService(this$0.analyticsService).setBeepEnabled(false).initiateScan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createIntentForBrowser(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("http://" + url));
        startActivity(intent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.getShouldLockRadios().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditGiftCardFragment.onViewCreated$lambda$18(this.f$0, (Boolean) obj);
            }
        });
        GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
        if (giftCardsEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel2 = giftCardsEntryViewModel3;
        }
        String securityCode = giftCardsEntryViewModel2.getSecurityCode();
        if (securityCode != null && !StringsKt.isBlank(securityCode)) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setText(securityCode);
        }
        ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditGiftCardFragment.onViewCreated$lambda$22(this.f$0, view2, z);
            }
        });
        ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditGiftCardFragment.onViewCreated$lambda$24(this.f$0, view2, z);
            }
        });
        EditText editText = ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "currentView.svSecurityCodeField.editText");
        EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.onViewCreated.5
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
                GiftCardsEntryViewModel giftCardsEntryViewModel4 = AddEditGiftCardFragment.this.viewModel;
                if (giftCardsEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel4 = null;
                }
                giftCardsEntryViewModel4.updateSecurityCode(securityCode2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$18(AddEditGiftCardFragment this$0, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnNewGiftCardEvent onNewGiftCardEvent = this$0.onNewGiftCardEvent;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        OnNewGiftCardEvent.DefaultImpls.shouldLockGiftRadio$default(onNewGiftCardEvent, bool, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$22(AddEditGiftCardFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        EditText editText;
        Editable text;
        GiftCardsEntryViewModel giftCardsEntryViewModel;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
        if (z) {
            if (this$0.scanCardWarning) {
                GiftCardsEntryViewModel giftCardsEntryViewModel3 = this$0.viewModel;
                if (giftCardsEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    giftCardsEntryViewModel2 = giftCardsEntryViewModel3;
                }
                giftCardsEntryViewModel2.setDuplicate(false);
                KeyboardUtil.showKeyboard(((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).getEditText());
                ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setText(this$0.getResources().getString(R.string.payment_card_num_error));
                ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
                return;
            }
            this$0.scanCardWarning = false;
            GiftCardsEntryViewModel giftCardsEntryViewModel4 = this$0.viewModel;
            if (giftCardsEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                giftCardsEntryViewModel2 = giftCardsEntryViewModel4;
            }
            giftCardsEntryViewModel2.setDuplicate(false);
            KeyboardUtil.showKeyboard(((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).getEditText());
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField)).clear();
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).clear();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField);
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "currentView.svSecurityCodeField");
            this$0.clearFloatingLabel(dpayHyperionContentAwareTextField, this$0.getCurrentView());
            return;
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = (DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svCardNumberField);
        if (dpayHyperionContentAwareTextField2 == null || (editText = dpayHyperionContentAwareTextField2.getEditText()) == null || (text = editText.getText()) == null) {
            return;
        }
        if (text.toString().length() > 0) {
            GiftCardsEntryViewModel giftCardsEntryViewModel5 = this$0.viewModel;
            if (giftCardsEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel5 = null;
            }
            if (!giftCardsEntryViewModel5.getIsDuplicate()) {
                GiftCardsEntryViewModel giftCardsEntryViewModel6 = this$0.viewModel;
                if (giftCardsEntryViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel = null;
                } else {
                    giftCardsEntryViewModel = giftCardsEntryViewModel6;
                }
                String strReplace = new Regex("\\s").replace(text, "");
                CardTypeEnum cardTypeEnum = CardTypeEnum.GIFT_CARD;
                Boolean displaySecCode = this$0.getDisplaySecCode();
                GiftCardsEntryViewModel.getTokenizedCard$dpay_ui_release$default(giftCardsEntryViewModel, strReplace, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, null, 24, null);
                return;
            }
        }
        ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setText(this$0.getResources().getString(R.string.payment_card_num_error));
        ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onViewCreated$lambda$24(AddEditGiftCardFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            KeyboardUtil.showKeyboard(((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText());
            ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).clear();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField);
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "currentView.svSecurityCodeField");
            this$0.clearFloatingLabel(dpayHyperionContentAwareTextField, this$0.getCurrentView());
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueSecCodeErrorLabel)).setVisibility(8);
            return;
        }
        Editable text = ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getEditText().getText();
        if (text != null) {
            if (text.toString().length() > 0 && ((DpayHyperionContentAwareTextField) this$0.getCurrentView().findViewById(R.id.svSecurityCodeField)).getVisibility() == 0) {
                GiftCardsEntryViewModel giftCardsEntryViewModel = this$0.viewModel;
                if (giftCardsEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel = null;
                }
                GiftCardsEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release$default(giftCardsEntryViewModel, text.toString(), null, 2, null);
                return;
            }
            ((TextView) this$0.getCurrentView().findViewById(R.id.storedValueSecCodeErrorLabel)).setVisibility(0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws UninitializedPropertyAccessException {
        Unit unit;
        IntentResult activityResult = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (activityResult != null) {
            String contents = activityResult.getContents();
            if (contents != null) {
                Intrinsics.checkNotNullExpressionValue(contents, "contents");
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField);
                dpayHyperionContentAwareTextField.requestFocus();
                dpayHyperionContentAwareTextField.setText(contents);
                dpayHyperionContentAwareTextField.clearFocus();
                DpayAnalyticsService aService$dpay_ui_release = getAService();
                if (aService$dpay_ui_release != null) {
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsBarcodeScanSuccess(getAnalyticsContextMap(), aService$dpay_ui_release);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            if (resultCode == 86) {
                selectNumberInputWithErrorDisplayed(true);
                DpayAnalyticsService aService$dpay_ui_release2 = getAService();
                if (aService$dpay_ui_release2 != null) {
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsTimeoutBarcodeScan(getAnalyticsContextMap(), aService$dpay_ui_release2);
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            selectNumberInputWithErrorDisplayed(false);
            DpayAnalyticsService aService$dpay_ui_release3 = getAService();
            if (aService$dpay_ui_release3 != null) {
                PaymentsAnalyticsExtensionsKt.trackAnalyticsCancelBarcodeScan(getAnalyticsContextMap(), aService$dpay_ui_release3);
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void selectNumberInputWithErrorDisplayed(boolean showWarning) throws UninitializedPropertyAccessException {
        OnNewGiftCardEvent onNewGiftCardEvent = this.onNewGiftCardEvent;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        onNewGiftCardEvent.onScannerTimeout(showWarning);
        this.scanCardWarning = showWarning;
        ((DpayHyperionContentAwareTextField) getCurrentView().findViewById(R.id.svCardNumberField)).requestFocus();
        new Timer().schedule(new TimerTask() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$selectNumberInputWithErrorDisplayed$$inlined$schedule$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                KeyboardUtil.showKeyboard(((DpayHyperionContentAwareTextField) this.this$0.getCurrentView().findViewById(R.id.svCardNumberField)).getEditText());
            }
        }, 500L);
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnNewGiftCardEvent parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnNewGiftCardEvent) {
                this.onNewGiftCardEvent = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnNewGiftCardEvent");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void saveCard() throws UninitializedPropertyAccessException {
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.saveCard();
    }

    /* JADX INFO: compiled from: AddEditGiftCardFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&J!\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\bH&¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment$OnNewGiftCardEvent;", "", "addStoredValueEvent", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onScannerTimeout", "showWarning", "", "readyToAdd", "isReady", "shouldLockGiftRadio", "shoudLock", "showDeleteWarning", "(Ljava/lang/Boolean;Z)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnNewGiftCardEvent {
        void addStoredValueEvent(DisplayCard card);

        void onScannerTimeout(boolean showWarning);

        void readyToAdd(boolean isReady);

        void shouldLockGiftRadio(Boolean shoudLock, boolean showDeleteWarning);

        /* JADX INFO: compiled from: AddEditGiftCardFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void shouldLockGiftRadio$default(OnNewGiftCardEvent onNewGiftCardEvent, Boolean bool, boolean z, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldLockGiftRadio");
                }
                if ((i & 2) != 0) {
                    z = true;
                }
                onNewGiftCardEvent.shouldLockGiftRadio(bool, z);
            }
        }
    }
}
