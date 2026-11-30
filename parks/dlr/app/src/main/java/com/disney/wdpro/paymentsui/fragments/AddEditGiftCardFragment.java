package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner;
import com.disney.wdpro.paymentsui.barcodescanner.integration.IntentIntegrator;
import com.disney.wdpro.paymentsui.barcodescanner.integration.IntentResult;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.utils.TextViewExtensionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001EB)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010#\u001a\u0004\u0018\u00010\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b%\u0010&J)\u0010,\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010D¨\u0006F"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "", "displaySecCode", "", "iconUrl", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsServiceClass", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Class;)V", "url", "", "createIntentForBrowser", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "hasFocus", "svCardNumberFieldFocusChanger", "(Landroid/view/View;Z)V", "svSecurityCodeFieldChanger", "svNicknameFieldFocusChanger", "showWarning", "selectNumberInputWithErrorDisplayed", "(Z)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "saveCard", "()V", "scanCardWarning", "Z", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment$OnNewGiftCardEvent;", "onNewGiftCardEvent", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment$OnNewGiftCardEvent;", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "navigationWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "Lrm/i;", "currentView", "Lrm/i;", "Ljava/lang/String;", "OnNewGiftCardEvent", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditGiftCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditGiftCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,618:1\n1#2:619\n255#3:620\n255#3:621\n434#4:622\n507#4,5:623\n*S KotlinDebug\n*F\n+ 1 AddEditGiftCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment\n*L\n508#1:620\n531#1:621\n316#1:622\n316#1:623,5\n*E\n"})
public final class AddEditGiftCardFragment extends AddEditSVCardFragment {

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;

    @Nullable
    private rm.i currentView;

    @NotNull
    private String iconUrl;
    private DpayAlertDialog navigationWarning;
    private OnNewGiftCardEvent onNewGiftCardEvent;
    private boolean scanCardWarning;
    private GiftCardsEntryViewModel viewModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\bH&¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment$OnNewGiftCardEvent;", "", "addStoredValueEvent", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "readyToAdd", "isReady", "", "shouldLockGiftRadio", "shoudLock", "showDeleteWarning", "(Ljava/lang/Boolean;Z)V", "onScannerTimeout", "showWarning", "scrollToCardNumberField", "height", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnNewGiftCardEvent {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void shouldLockGiftRadio$default(OnNewGiftCardEvent onNewGiftCardEvent, Boolean bool, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldLockGiftRadio");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            onNewGiftCardEvent.shouldLockGiftRadio(bool, z);
        }

        void addStoredValueEvent(@NotNull DisplayCard card);

        void onScannerTimeout(boolean showWarning);

        void readyToAdd(boolean isReady);

        void scrollToCardNumberField(int height);

        void shouldLockGiftRadio(@Nullable Boolean shoudLock, boolean showDeleteWarning);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddEditGiftCardFragment(@Nullable Boolean bool, @NotNull String str, @Nullable Class<DpayAnalyticsService> cls) {
        super(bool, CardTypeEnum.GIFT_CARD, cls);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        this.analyticsService = cls;
        this.iconUrl = str;
    }

    private final void createIntentForBrowser(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("http://" + url));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(final AddEditGiftCardFragment addEditGiftCardFragment, final String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        androidx.fragment.app.r activity = addEditGiftCardFragment.getActivity();
        if (activity != null) {
            DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(activity);
            DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
            if (aService != null) {
                PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.MultipleCardSite, aService);
            }
            dpayAlertDialog.setTitle(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_navigate_gift_alert_title"));
            dpayAlertDialog.setPositiveBtn(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_alert_ok_btn"));
            dpayAlertDialog.setCancelBtn(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_alert_cancel_btn"));
            dpayAlertDialog.onClickPositiveBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.k4
                public final Object invoke() {
                    return AddEditGiftCardFragment.onCreateView$lambda$0$0$0$0$1(this.a, str);
                }
            });
            dpayAlertDialog.onClickCancelBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.n3
                public final Object invoke() {
                    return AddEditGiftCardFragment.onCreateView$lambda$0$0$0$0$2(this.a);
                }
            });
            DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
            dpayAlertDialog.show();
            addEditGiftCardFragment.navigationWarning = dpayAlertDialog;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$0$1(AddEditGiftCardFragment addEditGiftCardFragment, String str) {
        addEditGiftCardFragment.createIntentForBrowser(str);
        DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
        if (aService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.OpenBrowser, aService);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$0$2(AddEditGiftCardFragment addEditGiftCardFragment) {
        DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
        if (aService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.CancelBrowserOpen, aService);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreateView$lambda$0$1(rm.i iVar, Boolean bool) throws NoWhenBranchMatchedException {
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
    public static final Unit onCreateView$lambda$0$10$0$0(AddEditGiftCardFragment addEditGiftCardFragment) {
        GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardFragment.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.clearDisplayCard();
        DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
        if (aService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.DeleteCard, aService);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$10$0$1(AddEditGiftCardFragment addEditGiftCardFragment) {
        DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
        if (aService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEvent.KeepCard, aService);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$11(AddEditGiftCardFragment addEditGiftCardFragment, View view) {
        DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
        if (aService != null) {
            aService.trackAction(PaymentsAnalyticsEvent.OpenScanner, MapsKt.emptyMap());
        }
        IntentIntegrator.forSupportFragment(addEditGiftCardFragment).setDesiredBarcodeFormats(CollectionsKt.listOf("PDF417")).setCaptureActivity(DpayBarcodeScanner.class).setDpayAnalyticsService(addEditGiftCardFragment.analyticsService).setBeepEnabled(false).initiateScan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$0$12(rm.i iVar, String str) {
        Intrinsics.checkNotNull(str);
        boolean zMatches = new Regex(PaymentsConstants.NICKNAME_REGEX).matches(str);
        if (zMatches) {
            iVar.storedValueNicknameErrorLabel.setVisibility(8);
            return zMatches;
        }
        iVar.svNicknameField.showNotValid(true);
        iVar.storedValueNicknameErrorLabel.setVisibility(0);
        return zMatches;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$2(rm.i iVar, AddEditGiftCardFragment addEditGiftCardFragment, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        if (iVar.svSaveCardToProfile.isChecked()) {
            CardDetails details = displayCard.getDetails();
            details.setWalletEdit(false);
            details.setSaveToProfile(true);
            details.setIssuer(displayCard.getIssuer());
            details.setCardDisplayNumber(displayCard.getDisplayNumber());
        }
        OnNewGiftCardEvent onNewGiftCardEvent = addEditGiftCardFragment.onNewGiftCardEvent;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        onNewGiftCardEvent.addStoredValueEvent(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$3(AddEditGiftCardFragment addEditGiftCardFragment, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            OnNewGiftCardEvent onNewGiftCardEvent = addEditGiftCardFragment.onNewGiftCardEvent;
            if (onNewGiftCardEvent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                onNewGiftCardEvent = null;
            }
            onNewGiftCardEvent.readyToAdd(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$4(AddEditGiftCardFragment addEditGiftCardFragment, rm.i iVar, Throwable th) {
        if (th != null) {
            DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
            if (aService != null) {
                Map<String, String> analyticsContextMap = addEditGiftCardFragment.getAnalyticsContextMap();
                Context context = addEditGiftCardFragment.getContext();
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_card_num_error") : null, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E400, aService);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditGiftCardFragment).crashHelper.recordCustomEvent("Failed to Tokenize GC", "Tokenize failure", linkedHashMap);
            iVar.svCardNumberField.showNotValid(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$5(AddEditGiftCardFragment addEditGiftCardFragment, rm.i iVar, Throwable th) {
        if (th != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardFragment.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            Map.Entry<String, StoredCardBalance> errorCard = giftCardsEntryViewModel.getErrorCard();
            if (errorCard != null) {
                if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.DECLINE)) {
                    DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
                    if (aService != null) {
                        Map<String, String> analyticsContextMap = addEditGiftCardFragment.getAnalyticsContextMap();
                        Context context = addEditGiftCardFragment.getContext();
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_balance_lookup_error") : null, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E602, aService);
                    }
                    TextView textView = iVar.storedValueInputErrorLabel;
                    Context context2 = addEditGiftCardFragment.getContext();
                    textView.setText(context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout = iVar.svCardInputLayout;
                    Context context3 = addEditGiftCardFragment.getContext();
                    relativeLayout.setContentDescription(context3 != null ? PaymentCopyTextKt.paymentCopy(context3, "payment_balance_lookup_error_content") : null);
                } else if (Intrinsics.areEqual(th.getMessage(), PaymentsConstants.INACTIVE_ACCOUNT)) {
                    DpayAnalyticsService aService2 = addEditGiftCardFragment.getAService();
                    if (aService2 != null) {
                        Map<String, String> analyticsContextMap2 = addEditGiftCardFragment.getAnalyticsContextMap();
                        Context context4 = addEditGiftCardFragment.getContext();
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, context4 != null ? PaymentCopyTextKt.paymentCopy(context4, "payment_invalid_card_balance") : null, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E603, aService2);
                    }
                    TextView textView2 = iVar.storedValueInputErrorLabel;
                    Context context5 = addEditGiftCardFragment.getContext();
                    textView2.setText(context5 != null ? PaymentCopyTextKt.paymentCopy(context5, "payment_invalid_card_balance") : null);
                    RelativeLayout relativeLayout2 = iVar.svCardInputLayout;
                    Context context6 = addEditGiftCardFragment.getContext();
                    relativeLayout2.setContentDescription(context6 != null ? PaymentCopyTextKt.paymentCopy(context6, "payment_invalid_card_balance_content") : null);
                } else if (DoubleExtensionsKt.isNotPositive(errorCard.getValue().getAmount())) {
                    DpayAnalyticsService aService3 = addEditGiftCardFragment.getAService();
                    if (aService3 != null) {
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(addEditGiftCardFragment.getAnalyticsContextMap(), PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, PaymentCopyTextKt.paymentCopy((Fragment) addEditGiftCardFragment, "payment_zero_dollar_error"), PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E601, aService3);
                    }
                    TextView textView3 = iVar.storedValueInputErrorLabel;
                    Context context7 = addEditGiftCardFragment.getContext();
                    textView3.setText(context7 != null ? PaymentCopyTextKt.paymentCopy(context7, "payment_zero_dollar_error") : null);
                    RelativeLayout relativeLayout3 = iVar.svCardInputLayout;
                    Context context8 = addEditGiftCardFragment.getContext();
                    relativeLayout3.setContentDescription(context8 != null ? PaymentCopyTextKt.paymentCopy(context8, "payment_zero_dollar_error_content") : null);
                } else {
                    DpayAnalyticsService aService4 = addEditGiftCardFragment.getAService();
                    if (aService4 != null) {
                        Map<String, String> analyticsContextMap3 = addEditGiftCardFragment.getAnalyticsContextMap();
                        String strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) addEditGiftCardFragment, "payment_balance_lookup_error");
                        GiftCardsEntryViewModel giftCardsEntryViewModel2 = addEditGiftCardFragment.viewModel;
                        if (giftCardsEntryViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            giftCardsEntryViewModel2 = null;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap3, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, strPaymentCopy, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, giftCardsEntryViewModel2.getPaymentErrorCodeFromBackend(), aService4);
                    }
                    TextView textView4 = iVar.storedValueInputErrorLabel;
                    Context context9 = addEditGiftCardFragment.getContext();
                    textView4.setText(context9 != null ? PaymentCopyTextKt.paymentCopy(context9, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout4 = iVar.svCardInputLayout;
                    Context context10 = addEditGiftCardFragment.getContext();
                    relativeLayout4.setContentDescription(context10 != null ? PaymentCopyTextKt.paymentCopy(context10, "payment_balance_lookup_error_content") : null);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditGiftCardFragment).crashHelper.recordCustomEvent("Failed to get GC Balance", "Balance Inquiry failure", linkedHashMap);
            iVar.svCardNumberField.showNotValid(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$6(AddEditGiftCardFragment addEditGiftCardFragment, rm.i iVar, String str) {
        String strPaymentCopy;
        OnNewGiftCardEvent onNewGiftCardEvent = addEditGiftCardFragment.onNewGiftCardEvent;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        onNewGiftCardEvent.onScannerTimeout(false);
        iVar.svCardNumberField.setText(str);
        PaymentViewModel payViewModel = addEditGiftCardFragment.getPayViewModel();
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = addEditGiftCardFragment.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel2 = null;
        }
        String token = giftCardsEntryViewModel2.getToken();
        if (token == null) {
            token = "";
        }
        boolean zIsCardInWalletOrOrder = payViewModel.isCardInWalletOrOrder(token);
        GiftCardsEntryViewModel giftCardsEntryViewModel3 = addEditGiftCardFragment.viewModel;
        if (giftCardsEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            giftCardsEntryViewModel = giftCardsEntryViewModel3;
        }
        giftCardsEntryViewModel.setDuplicate(zIsCardInWalletOrOrder);
        if (zIsCardInWalletOrOrder) {
            TextView textView = iVar.storedValueInputErrorLabel;
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getDuplicateCardLabel(contentCopyData)) == null) {
                Context contextRequireContext = addEditGiftCardFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_duplicate_error");
            }
            textView.setText(strPaymentCopy);
            iVar.svCardNumberField.showNotValid(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$7(AddEditGiftCardFragment addEditGiftCardFragment, rm.i iVar, Boolean bool) {
        PaymentViewModel payViewModel = addEditGiftCardFragment.getPayViewModel();
        if (payViewModel != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardFragment.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            if (ErrorExentionsKt.isCardNicknameInWalletOrOrder(payViewModel, giftCardsEntryViewModel)) {
                GiftCardsEntryViewModel giftCardsEntryViewModel2 = addEditGiftCardFragment.viewModel;
                if (giftCardsEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    giftCardsEntryViewModel2 = null;
                }
                giftCardsEntryViewModel2.setNicknameValid(false);
                iVar.svNicknameField.showNotValid(true);
                TextView textView = iVar.storedValueNicknameErrorLabel;
                Context contextRequireContext = addEditGiftCardFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                textView.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_duplicate_nickname_error"));
                iVar.storedValueNicknameErrorLabel.setVisibility(0);
                DpayAnalyticsService aService = addEditGiftCardFragment.getAService();
                if (aService != null) {
                    Map<String, String> analyticsContextMap = addEditGiftCardFragment.getAnalyticsContextMap();
                    Context context = addEditGiftCardFragment.getContext();
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_duplicate_nickname_error") : null, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E500, aService);
                    return;
                }
                return;
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            iVar.svNicknameField.clear();
            iVar.svNicknameField.showNotValid(true);
            TextView textView2 = iVar.storedValueNicknameErrorLabel;
            Context contextRequireContext2 = addEditGiftCardFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_card_name_error"));
            iVar.storedValueNicknameErrorLabel.setVisibility(0);
            DpayAnalyticsService aService2 = addEditGiftCardFragment.getAService();
            if (aService2 != null) {
                Map<String, String> analyticsContextMap2 = addEditGiftCardFragment.getAnalyticsContextMap();
                Context context2 = addEditGiftCardFragment.getContext();
                PaymentsAnalyticsExtensionsKt.trackAnalyticsInvalidInput(analyticsContextMap2, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_card_name_error") : null, PaymentsAnalyticsEventKt.GIFT_REWARD_CARD, PaymentsAnalyticsEventKt.E500, aService2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$8(rm.i iVar, AddEditGiftCardFragment addEditGiftCardFragment, Throwable th) {
        if (th != null) {
            iVar.svNicknameField.showNotValid(true);
            TextView textView = iVar.storedValueNicknameErrorLabel;
            Context contextRequireContext = addEditGiftCardFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_card_name_error"));
            iVar.storedValueNicknameErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreateView$lambda$0$9(AddEditGiftCardFragment addEditGiftCardFragment, rm.i iVar, DisplayCard displayCard) throws NoWhenBranchMatchedException, IOException {
        String strPaymentCopy;
        CardDetails details;
        String string;
        String nickname;
        OnNewGiftCardEvent onNewGiftCardEvent = addEditGiftCardFragment.onNewGiftCardEvent;
        GiftCardsEntryViewModel giftCardsEntryViewModel = null;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        onNewGiftCardEvent.onScannerTimeout(false);
        PaymentViewModel payViewModel = addEditGiftCardFragment.getPayViewModel();
        GiftCardsEntryViewModel giftCardsEntryViewModel2 = addEditGiftCardFragment.viewModel;
        if (giftCardsEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel2 = null;
        }
        String token = giftCardsEntryViewModel2.getToken();
        if (token == null) {
            token = "";
        }
        boolean zIsCardInWalletOrOrder = payViewModel.isCardInWalletOrOrder(token);
        GiftCardsEntryViewModel giftCardsEntryViewModel3 = addEditGiftCardFragment.viewModel;
        if (giftCardsEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel3 = null;
        }
        giftCardsEntryViewModel3.setDuplicate(zIsCardInWalletOrOrder);
        if (displayCard != null && (details = displayCard.getDetails()) != null) {
            CardDetails details2 = displayCard.getDetails();
            if (details2 == null || (nickname = details2.getNickname()) == null) {
                string = null;
            } else {
                StringBuilder sb = new StringBuilder();
                int length = nickname.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = nickname.charAt(i);
                    if (new Regex(PaymentsConstants.NICKNAME_REGEX).matches(String.valueOf(cCharAt))) {
                        sb.append(cCharAt);
                    }
                }
                string = sb.toString();
            }
            details.setNickname(string);
        }
        if (!zIsCardInWalletOrOrder) {
            List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
            GiftCardsEntryViewModel giftCardsEntryViewModel4 = addEditGiftCardFragment.viewModel;
            if (giftCardsEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                giftCardsEntryViewModel = giftCardsEntryViewModel4;
            }
            addEditGiftCardFragment.loadStoredValueData(listListOfNotNull, giftCardsEntryViewModel.getIconUrl());
            return;
        }
        TextView textView = iVar.storedValueInputErrorLabel;
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getDuplicateCardLabel(contentCopyData)) == null) {
            Context contextRequireContext = addEditGiftCardFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_duplicate_error");
        }
        textView.setText(strPaymentCopy);
        iVar.svCardNumberField.showNotValid(true);
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$0(AddEditGiftCardFragment addEditGiftCardFragment, Boolean bool) {
        OnNewGiftCardEvent onNewGiftCardEvent = addEditGiftCardFragment.onNewGiftCardEvent;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        OnNewGiftCardEvent.shouldLockGiftRadio$default(onNewGiftCardEvent, bool, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$2(AddEditGiftCardFragment addEditGiftCardFragment, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        addEditGiftCardFragment.svCardNumberFieldFocusChanger(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$3(AddEditGiftCardFragment addEditGiftCardFragment, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        addEditGiftCardFragment.svCardNumberFieldFocusChanger(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$4(AddEditGiftCardFragment addEditGiftCardFragment, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        addEditGiftCardFragment.svSecurityCodeFieldChanger(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$5(AddEditGiftCardFragment addEditGiftCardFragment, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        addEditGiftCardFragment.svSecurityCodeFieldChanger(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$6(AddEditGiftCardFragment addEditGiftCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardFragment.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.updateSecurityCode(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$7(AddEditGiftCardFragment addEditGiftCardFragment, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        addEditGiftCardFragment.svNicknameFieldFocusChanger(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$8(AddEditGiftCardFragment addEditGiftCardFragment, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        addEditGiftCardFragment.svNicknameFieldFocusChanger(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$9(AddEditGiftCardFragment addEditGiftCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "nickname");
        GiftCardsEntryViewModel giftCardsEntryViewModel = addEditGiftCardFragment.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.updateNickname(str);
        return Unit.INSTANCE;
    }

    private final void selectNumberInputWithErrorDisplayed(boolean showWarning) {
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        OnNewGiftCardEvent onNewGiftCardEvent = this.onNewGiftCardEvent;
        if (onNewGiftCardEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            onNewGiftCardEvent = null;
        }
        onNewGiftCardEvent.onScannerTimeout(showWarning);
        this.scanCardWarning = showWarning;
        rm.i iVar = this.currentView;
        if (iVar != null && (dpayHyperionContentAwareTextField = iVar.svCardNumberField) != null) {
            dpayHyperionContentAwareTextField.requestFocus();
        }
        new Timer().schedule(new TimerTask() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment$selectNumberInputWithErrorDisplayed$$inlined$schedule$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2;
                EditText editText;
                rm.i iVar2 = this.this$0.currentView;
                if (iVar2 == null || (dpayHyperionContentAwareTextField2 = iVar2.svCardNumberField) == null || (editText = dpayHyperionContentAwareTextField2.getEditText()) == null) {
                    return;
                }
                com.disney.wdpro.support.util.u.i(editText);
            }
        }, 500L);
    }

    private final void svCardNumberFieldFocusChanger(View view, boolean hasFocus) {
        EditText editText;
        Editable text;
        GiftCardsEntryViewModel giftCardsEntryViewModel;
        rm.i iVar = this.currentView;
        if (iVar != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
            OnNewGiftCardEvent onNewGiftCardEvent = null;
            if (!hasFocus) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svCardNumberField;
                if (dpayHyperionContentAwareTextField == null || (editText = dpayHyperionContentAwareTextField.getEditText()) == null || (text = editText.getText()) == null) {
                    return;
                }
                if (text.toString().length() > 0) {
                    GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
                    if (giftCardsEntryViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        giftCardsEntryViewModel3 = null;
                    }
                    if (!giftCardsEntryViewModel3.getIsDuplicate()) {
                        GiftCardsEntryViewModel giftCardsEntryViewModel4 = this.viewModel;
                        if (giftCardsEntryViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            giftCardsEntryViewModel = null;
                        } else {
                            giftCardsEntryViewModel = giftCardsEntryViewModel4;
                        }
                        String strReplace = new Regex("\\s").replace(text, "");
                        CardTypeEnum cardTypeEnum = CardTypeEnum.GIFT_CARD;
                        Boolean displaySecCode = getDisplaySecCode();
                        GiftCardsEntryViewModel.getTokenizedCard$dpay_ui_release$default(giftCardsEntryViewModel, strReplace, cardTypeEnum, displaySecCode != null && displaySecCode.booleanValue(), null, 8, null);
                        return;
                    }
                }
                TextView textView = iVar.storedValueInputErrorLabel;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                textView.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_card_num_error"));
                iVar.storedValueInputErrorLabel.setVisibility(0);
                return;
            }
            if (!this.scanCardWarning) {
                this.scanCardWarning = false;
                GiftCardsEntryViewModel giftCardsEntryViewModel5 = this.viewModel;
                if (giftCardsEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    giftCardsEntryViewModel2 = giftCardsEntryViewModel5;
                }
                giftCardsEntryViewModel2.setDuplicate(false);
                com.disney.wdpro.support.util.u.i(iVar.svCardNumberField.getEditText());
                iVar.svCardNumberField.clear();
                iVar.svSecurityCodeField.clear();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svSecurityCodeField;
                Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "svSecurityCodeField");
                clearFloatingLabel(dpayHyperionContentAwareTextField2);
                return;
            }
            GiftCardsEntryViewModel giftCardsEntryViewModel6 = this.viewModel;
            if (giftCardsEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel6 = null;
            }
            giftCardsEntryViewModel6.setDuplicate(false);
            com.disney.wdpro.support.util.u.i(iVar.svCardNumberField.getEditText());
            TextView textView2 = iVar.storedValueInputErrorLabel;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_card_num_error"));
            iVar.storedValueInputErrorLabel.setVisibility(0);
            OnNewGiftCardEvent onNewGiftCardEvent2 = this.onNewGiftCardEvent;
            if (onNewGiftCardEvent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            } else {
                onNewGiftCardEvent = onNewGiftCardEvent2;
            }
            onNewGiftCardEvent.scrollToCardNumberField((int) view.getY());
        }
    }

    private final void svNicknameFieldFocusChanger(View view, boolean hasFocus) {
        rm.i iVar = this.currentView;
        if (iVar != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = null;
            OnNewGiftCardEvent onNewGiftCardEvent = null;
            if (hasFocus) {
                com.disney.wdpro.support.util.u.i(iVar.svNicknameField.getEditText());
                iVar.svNicknameField.requestFocus();
                iVar.svNicknameField.clear();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svNicknameField;
                Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svNicknameField");
                clearFloatingLabel(dpayHyperionContentAwareTextField);
                iVar.storedValueNicknameErrorLabel.setVisibility(8);
                OnNewGiftCardEvent onNewGiftCardEvent2 = this.onNewGiftCardEvent;
                if (onNewGiftCardEvent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                } else {
                    onNewGiftCardEvent = onNewGiftCardEvent2;
                }
                onNewGiftCardEvent.scrollToCardNumberField((int) view.getY());
                return;
            }
            if (!iVar.svNicknameField.isValid()) {
                iVar.svNicknameField.showNotValid(true);
                return;
            }
            Editable text = iVar.svNicknameField.getEditText().getText();
            if (text == null || text.toString().length() <= 0) {
                return;
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svNicknameField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "svNicknameField");
            if (dpayHyperionContentAwareTextField2.getVisibility() == 0) {
                GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
                if (giftCardsEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    giftCardsEntryViewModel = giftCardsEntryViewModel2;
                }
                giftCardsEntryViewModel.getFilteredNickname$dpay_ui_release(text.toString());
            }
        }
    }

    private final void svSecurityCodeFieldChanger(View view, boolean hasFocus) {
        rm.i iVar = this.currentView;
        if (iVar != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = null;
            OnNewGiftCardEvent onNewGiftCardEvent = null;
            if (hasFocus) {
                com.disney.wdpro.support.util.u.i(iVar.svSecurityCodeField.getEditText());
                iVar.svSecurityCodeField.clear();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
                Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
                clearFloatingLabel(dpayHyperionContentAwareTextField);
                iVar.storedValueSecCodeErrorLabel.setVisibility(8);
                OnNewGiftCardEvent onNewGiftCardEvent2 = this.onNewGiftCardEvent;
                if (onNewGiftCardEvent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                } else {
                    onNewGiftCardEvent = onNewGiftCardEvent2;
                }
                onNewGiftCardEvent.scrollToCardNumberField((int) view.getY());
                return;
            }
            Editable text = iVar.svSecurityCodeField.getEditText().getText();
            if (text != null) {
                if (text.toString().length() > 0) {
                    DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svSecurityCodeField;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "svSecurityCodeField");
                    if (dpayHyperionContentAwareTextField2.getVisibility() == 0) {
                        GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
                        if (giftCardsEntryViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            giftCardsEntryViewModel = giftCardsEntryViewModel2;
                        }
                        giftCardsEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release(text.toString());
                        return;
                    }
                }
                iVar.storedValueSecCodeErrorLabel.setVisibility(0);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Unit unit;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        IntentResult activityResult = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (activityResult != null) {
            String contents = activityResult.getContents();
            if (contents != null) {
                rm.i iVar = this.currentView;
                if (iVar != null && (dpayHyperionContentAwareTextField = iVar.svCardNumberField) != null) {
                    dpayHyperionContentAwareTextField.requestFocus();
                    dpayHyperionContentAwareTextField.setText(contents);
                    dpayHyperionContentAwareTextField.clearFocus();
                }
                DpayAnalyticsService aService = getAService();
                if (aService != null) {
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsBarcodeScanSuccess(getAnalyticsContextMap(), aService);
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
                DpayAnalyticsService aService2 = getAService();
                if (aService2 != null) {
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsTimeoutBarcodeScan(getAnalyticsContextMap(), aService2);
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            selectNumberInputWithErrorDisplayed(false);
            DpayAnalyticsService aService3 = getAService();
            if (aService3 != null) {
                PaymentsAnalyticsExtensionsKt.trackAnalyticsCancelBarcodeScan(getAnalyticsContextMap(), aService3);
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    public void onAttach(@NotNull Context context) {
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

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GiftCardsEntryViewModel giftCardsEntryViewModel = (GiftCardsEntryViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(GiftCardsEntryViewModel.class);
        this.viewModel = giftCardsEntryViewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.setIconUrl(this.iconUrl);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        PaymentViewModel payViewModel;
        PaymentViewModel payViewModel2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditGCFrag", AddEditGiftCardFragment.class.getName());
        super.onCreateView(inflater, container, savedInstanceState);
        final rm.i iVar = get_binding();
        this.currentView = iVar;
        if (iVar != null) {
            TextView textView = iVar.svCardPostUsage;
            Intrinsics.checkNotNullExpressionValue(textView, "svCardPostUsage");
            TextViewExtensionsKt.setTextWithLinkSupport(textView, PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_gift_post_label"), new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.o3
                public final Object invoke(Object obj) {
                    return AddEditGiftCardFragment.onCreateView$lambda$0$0(this.a, (String) obj);
                }
            });
            List<com.disney.wdpro.support.input.validation.e> validators = iVar.svCardNumberField.getValidators();
            GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            validators.add(giftCardsEntryViewModel.getGiftCardValidator());
            CardValidator cardValidator = CardValidator.INSTANCE;
            String eanLabel = cardValidator.getEanLabel();
            if (eanLabel == null) {
                Context context = getContext();
                eanLabel = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_ean_label") : null;
            }
            iVar.svSecurityCodeField.getEditText().setHint(eanLabel + "*");
            List<com.disney.wdpro.support.input.validation.e> validators2 = iVar.svSecurityCodeField.getValidators();
            GiftCardsEntryViewModel giftCardsEntryViewModel2 = this.viewModel;
            if (giftCardsEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel2 = null;
            }
            validators2.add(giftCardsEntryViewModel2.getSecurityCodeValidator());
            iVar.svSecurityCodeField.setContentLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_ean_label_content"));
            GiftCardsEntryViewModel giftCardsEntryViewModel3 = this.viewModel;
            if (giftCardsEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel3 = null;
            }
            giftCardsEntryViewModel3.isLoading().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.t3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                    AddEditGiftCardFragment.onCreateView$lambda$0$1(iVar, (Boolean) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel4 = this.viewModel;
            if (giftCardsEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel4 = null;
            }
            giftCardsEntryViewModel4.getCardToSave().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.u3
                public final Object invoke(Object obj) {
                    return AddEditGiftCardFragment.onCreateView$lambda$0$2(iVar, this, (DisplayCard) obj);
                }
            }));
            GiftCardsEntryViewModel giftCardsEntryViewModel5 = this.viewModel;
            if (giftCardsEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel5 = null;
            }
            giftCardsEntryViewModel5.getReadyToAdd().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.v3
                public final void onChanged(Object obj) {
                    AddEditGiftCardFragment.onCreateView$lambda$0$3(this.a, (Boolean) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel6 = this.viewModel;
            if (giftCardsEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel6 = null;
            }
            giftCardsEntryViewModel6.getTokenizeError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.w3
                public final void onChanged(Object obj) {
                    AddEditGiftCardFragment.onCreateView$lambda$0$4(this.a, iVar, (Throwable) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel7 = this.viewModel;
            if (giftCardsEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel7 = null;
            }
            giftCardsEntryViewModel7.getCardBalanceError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.y3
                public final void onChanged(Object obj) {
                    AddEditGiftCardFragment.onCreateView$lambda$0$5(this.a, iVar, (Throwable) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel8 = this.viewModel;
            if (giftCardsEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel8 = null;
            }
            giftCardsEntryViewModel8.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.z3
                public final void onChanged(Object obj) {
                    AddEditGiftCardFragment.onCreateView$lambda$0$6(this.a, iVar, (String) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel9 = this.viewModel;
            if (giftCardsEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel9 = null;
            }
            giftCardsEntryViewModel9.getWordFilterCheck().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.a4
                public final void onChanged(Object obj) {
                    AddEditGiftCardFragment.onCreateView$lambda$0$7(this.a, iVar, (Boolean) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel10 = this.viewModel;
            if (giftCardsEntryViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel10 = null;
            }
            giftCardsEntryViewModel10.getWordFilterError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.b4
                public final void onChanged(Object obj) {
                    AddEditGiftCardFragment.onCreateView$lambda$0$8(iVar, this, (Throwable) obj);
                }
            });
            GiftCardsEntryViewModel giftCardsEntryViewModel11 = this.viewModel;
            if (giftCardsEntryViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel11 = null;
            }
            giftCardsEntryViewModel11.getAppliedCardBalance().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.c4
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException, IOException {
                    AddEditGiftCardFragment.onCreateView$lambda$0$9(this.a, iVar, (DisplayCard) obj);
                }
            });
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(activity);
                dpayAlertDialog.setTitle(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_sv_alert_title"));
                dpayAlertDialog.setMessage(PaymentCopyTextKt.paymentCopy((Context) activity, "payment_delete_sv_alert_message"));
                dpayAlertDialog.onClickPositiveBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.p3
                    public final Object invoke() {
                        return AddEditGiftCardFragment.onCreateView$lambda$0$10$0$0(this.a);
                    }
                });
                dpayAlertDialog.onClickCancelBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.q3
                    public final Object invoke() {
                        return AddEditGiftCardFragment.onCreateView$lambda$0$10$0$1(this.a);
                    }
                });
                DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
                setDeleteWarning(dpayAlertDialog);
            }
            if (cardValidator.getFinancialSettingsHelper().getShouldScanGiftCards()) {
                iVar.scanStoredValueCardButton.setVisibility(0);
                iVar.scanStoredValueCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.r3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AddEditGiftCardFragment.onCreateView$lambda$0$11(this.a, view);
                    }
                });
            }
            iVar.svNicknameField.addValidator(new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.fragments.s3
                public final boolean validate(String str) {
                    return AddEditGiftCardFragment.onCreateView$lambda$0$12(iVar, str);
                }
            });
            TextView textView2 = iVar.svSaveCardToProfileHint;
            String saveToProfileSubLabel = cardValidator.getSaveToProfileSubLabel();
            if (saveToProfileSubLabel == null) {
                saveToProfileSubLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info");
            }
            textView2.setText(saveToProfileSubLabel);
            textView2.setVisibility(0);
            TextView textView3 = iVar.svSaveCardToProfileDisclaimer;
            String saveToProfileDisclaimer = cardValidator.getSaveToProfileDisclaimer();
            if (saveToProfileDisclaimer == null) {
                saveToProfileDisclaimer = "";
            }
            textView3.setText(saveToProfileDisclaimer);
            textView3.setVisibility(0);
            if (cardValidator.getFinancialSettingsHelper().getShowWallet() && cardValidator.getFinancialSettingsHelper().getGiftWalletLimit() == 0) {
                iVar.saveToProfileLayout.setVisibility(8);
            } else if (cardValidator.getFinancialSettingsHelper().getShowWallet() && (payViewModel2 = getPayViewModel()) != null && CardHelperKt.cannotAddGCToWallet(payViewModel2)) {
                iVar.walletLimitPrompt.setVisibility(0);
                iVar.saveToProfileLayout.setVisibility(0);
                LinearLayout linearLayout = iVar.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "saveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, false, false, 2, (Object) null);
                iVar.svSaveCardToProfileDisclaimer.setVisibility(8);
                iVar.svSaveCardToProfileHint.setVisibility(8);
            } else if (!cardValidator.getFinancialSettingsHelper().getShowWallet() || (payViewModel = getPayViewModel()) == null || CardHelperKt.cannotAddGCToWallet(payViewModel)) {
                LinearLayout linearLayout2 = iVar.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "saveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout2, true, false, 2, (Object) null);
                iVar.walletLimitPrompt.setVisibility(8);
            } else {
                iVar.saveToProfileLayout.setVisibility(0);
                LinearLayout linearLayout3 = iVar.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "saveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout3, true, false, 2, (Object) null);
                iVar.walletLimitPrompt.setVisibility(8);
                iVar.svSaveCardToProfileDisclaimer.setVisibility(0);
                iVar.svSaveCardToProfileHint.setVisibility(0);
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
        rm.i iVar = this.currentView;
        if (iVar != null) {
            GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
            GiftCardsEntryViewModel giftCardsEntryViewModel2 = null;
            if (giftCardsEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                giftCardsEntryViewModel = null;
            }
            giftCardsEntryViewModel.getShouldLockRadios().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.m3
                public final void onChanged(Object obj) {
                    AddEditGiftCardFragment.onViewCreated$lambda$0$0(this.a, (Boolean) obj);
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
                iVar.svSecurityCodeField.setText(securityCode);
            }
            iVar.svCardNumberField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.x3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardFragment.onViewCreated$lambda$0$2(this.a, view2, z);
                }
            });
            iVar.svCardNumberField.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.d4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardFragment.onViewCreated$lambda$0$3(this.a, view2, z);
                }
            });
            iVar.svSecurityCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.e4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardFragment.onViewCreated$lambda$0$4(this.a, view2, z);
                }
            });
            iVar.svSecurityCodeField.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.f4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardFragment.onViewCreated$lambda$0$5(this.a, view2, z);
                }
            });
            EditText editText = iVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g4
                public final Object invoke(Object obj) {
                    return AddEditGiftCardFragment.onViewCreated$lambda$0$6(this.a, (String) obj);
                }
            });
            iVar.svNicknameField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.h4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardFragment.onViewCreated$lambda$0$7(this.a, view2, z);
                }
            });
            iVar.svNicknameField.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.i4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditGiftCardFragment.onViewCreated$lambda$0$8(this.a, view2, z);
                }
            });
            EditText editText2 = iVar.svNicknameField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText2, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.j4
                public final Object invoke(Object obj) {
                    return AddEditGiftCardFragment.onViewCreated$lambda$0$9(this.a, (String) obj);
                }
            });
        }
    }

    public final void saveCard() {
        GiftCardsEntryViewModel giftCardsEntryViewModel = this.viewModel;
        if (giftCardsEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            giftCardsEntryViewModel = null;
        }
        giftCardsEntryViewModel.saveCard();
    }
}
