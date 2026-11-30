package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.paymentsui.activities.WalletMergeActivity;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustError;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.io.Serializable;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0002POB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J-\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J)\u0010.\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020\t¢\u0006\u0004\b1\u0010\u000eR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u0004\u0018\u0001028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/OnBackPressedListener;", "<init>", "()V", "", "setUpView", "Landroid/view/View;", "viewToActivate", "", "consent", "activateBtn", "(Landroid/view/View;Z)V", "didConsentToReview", "(Z)V", "", "headerMessage", "setHeader", "(Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onBackPressed", "()Z", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "shouldEnable", "disableSelf", "Lrm/d0;", "_binding", "Lrm/d0;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment$OnWalletConsentNavigationListener;", "onWalletConsentNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment$OnWalletConsentNavigationListener;", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "learnMoreAlertDialog", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "getBinding", "()Lrm/d0;", "binding", "Companion", "OnWalletConsentNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletConsentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletConsentFragment.kt\ncom/disney/wdpro/paymentsui/fragments/WalletConsentFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
public final class WalletConsentFragment extends com.disney.wdpro.commons.f implements OnBackPressedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.d0 _binding;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;

    @NotNull
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;

    @Nullable
    private DpayAlertDialog learnMoreAlertDialog;
    private OnWalletConsentNavigationListener onWalletConsentNavigationListener;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final WalletConsentFragment newInstance(@NotNull PaymentDisplayType displayStyle, @Nullable Class<DpayAnalyticsService> analyticsService) {
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            WalletConsentFragment walletConsentFragment = new WalletConsentFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(PaymentsConstants.DISPLAY_STYLE, displayStyle);
            bundle.putSerializable(PaymentsConstants.CLIENT_INTERFACE, analyticsService);
            walletConsentFragment.setArguments(bundle);
            return walletConsentFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment$OnWalletConsentNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onUserEvent", "", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "", "", "updatePaymentHeader", "title", "onLaunchWalletMergeCompleted", "onRejectConsent", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnWalletConsentNavigationListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull OnWalletConsentNavigationListener onWalletConsentNavigationListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                OnWalletConsentNavigationListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onUserEvent(@NotNull OnWalletConsentNavigationListener onWalletConsentNavigationListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                OnWalletConsentNavigationListener.super.onUserEvent(paymentsAnalyticsEvent);
            }

            @Deprecated
            public static void trackAction(@NotNull OnWalletConsentNavigationListener onWalletConsentNavigationListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                Intrinsics.checkNotNullParameter(map, "contextMap");
                OnWalletConsentNavigationListener.super.trackAction(paymentsAnalyticsEvent, map);
            }

            @Deprecated
            public static void updatePaymentHeader(@NotNull OnWalletConsentNavigationListener onWalletConsentNavigationListener, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "title");
                OnWalletConsentNavigationListener.super.updatePaymentHeader(str);
            }
        }

        void onLaunchWalletMergeCompleted();

        void onRejectConsent();

        default void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        default void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        default void updatePaymentHeader(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }
    }

    private final void activateBtn(View viewToActivate, final boolean consent) {
        viewToActivate.setVisibility(0);
        viewToActivate.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.f9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.didConsentToReview(consent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void didConsentToReview(boolean consent) {
        PaymentViewModel paymentViewModel = null;
        if (consent) {
            OnWalletConsentNavigationListener onWalletConsentNavigationListener = this.onWalletConsentNavigationListener;
            if (onWalletConsentNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                onWalletConsentNavigationListener = null;
            }
            onWalletConsentNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentSelectYesWalletSearchPanel, MapsKt.emptyMap());
        } else {
            OnWalletConsentNavigationListener onWalletConsentNavigationListener2 = this.onWalletConsentNavigationListener;
            if (onWalletConsentNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                onWalletConsentNavigationListener2 = null;
            }
            onWalletConsentNavigationListener2.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentSelectNoWalletSearchPanel, MapsKt.emptyMap());
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        cardValidator.setShouldShowWalletMerge(false);
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        paymentViewModel.isLoading().setValue(Boolean.TRUE);
        WalletMergeActivity.Companion companion = WalletMergeActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String walletJwt = cardValidator.getWalletJwt();
        if (walletJwt == null) {
            walletJwt = "";
        }
        startActivityForResult(companion.newInstance(contextRequireContext, walletJwt, consent, this.displayStyle, this.analyticsService), PaymentsConstants.ACTION_WALLET_REFRESH);
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.d0 get_binding() {
        return this._binding;
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final WalletConsentFragment newInstance(@NotNull PaymentDisplayType paymentDisplayType, @Nullable Class<DpayAnalyticsService> cls) {
        return INSTANCE.newInstance(paymentDisplayType, cls);
    }

    private final void setHeader(String headerMessage) {
        OnWalletConsentNavigationListener onWalletConsentNavigationListener = this.onWalletConsentNavigationListener;
        if (onWalletConsentNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
            onWalletConsentNavigationListener = null;
        }
        onWalletConsentNavigationListener.updatePaymentHeader(headerMessage);
    }

    private final void setUpView() {
        String strPaymentCopy;
        String strPaymentCopy2;
        String walletMergeLabel;
        String walletMergeLabel2;
        ContentCopyData contentCopyData;
        String globalByKey;
        String walletLogo;
        ImageView imageView;
        CardValidator cardValidator = CardValidator.INSTANCE;
        ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
        if (contentCopyData2 == null || (strPaymentCopy = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData2, PaymentsConstants.SEARCH_DRAWER_TITLE)) == null) {
            strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_consent_header");
        }
        setHeader(strPaymentCopy);
        rm.d0 d0Var = get_binding();
        if (d0Var != null) {
            TextView textView = d0Var.walletConsentSummaryText;
            ContentCopyData contentCopyData3 = cardValidator.getContentCopyData();
            if (contentCopyData3 == null || (strPaymentCopy2 = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData3, PaymentsConstants.WALLET_PANEL_TITLE)) == null) {
                strPaymentCopy2 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_merge_label");
            }
            textView.setText(strPaymentCopy2);
            d0Var.walletConsentSummaryHeader.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_search_panel_header"));
            d0Var.walletConsentSummaryDescription.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_search_panel_body"));
            ContentCopyData contentCopyData4 = cardValidator.getContentCopyData();
            if (contentCopyData4 != null && (walletLogo = ContentCopyHelperKt.getWalletLogo(contentCopyData4)) != null && cardValidator.getFinancialSettingsHelper().getShowWallet() && (imageView = d0Var.walletLogo) != null) {
                ImageDownloaderUtilKt.getIcon(imageView, walletLogo);
            }
            ContentCopyData contentCopyData5 = cardValidator.getContentCopyData();
            if (contentCopyData5 != null && (walletMergeLabel2 = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData5, PaymentsConstants.WALLET_PANEL_HEADER)) != null && (contentCopyData = cardValidator.getContentCopyData()) != null && (globalByKey = ContentCopyHelperKt.getGlobalByKey(contentCopyData, PaymentsConstants.LEARN_MORE_KEY)) != null) {
                String str = walletMergeLabel2 + " " + globalByKey;
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.paymentsui.fragments.WalletConsentFragment$setUpView$1$2$1$clickableSpan$1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View widget) {
                        String walletMergeLabel3;
                        String walletMergeLabel4;
                        String globalByKey2;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Toast.makeText(this.this$0.requireContext(), "Learn More Click", 0);
                        WalletConsentFragment walletConsentFragment = this.this$0;
                        androidx.fragment.app.r rVarRequireActivity = walletConsentFragment.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                        walletConsentFragment.learnMoreAlertDialog = new DpayAlertDialog(rVarRequireActivity);
                        DpayAlertDialog dpayAlertDialog = this.this$0.learnMoreAlertDialog;
                        if (dpayAlertDialog != null) {
                            CardValidator cardValidator2 = CardValidator.INSTANCE;
                            ContentCopyData contentCopyData6 = cardValidator2.getContentCopyData();
                            if (contentCopyData6 == null || (walletMergeLabel3 = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData6, PaymentsConstants.WALLET_LEARN_MORE_HEADER)) == null) {
                                walletMergeLabel3 = "";
                            }
                            dpayAlertDialog.setTitle(walletMergeLabel3);
                            ContentCopyData contentCopyData7 = cardValidator2.getContentCopyData();
                            if (contentCopyData7 == null || (walletMergeLabel4 = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData7, PaymentsConstants.WALLET_LEARN_MORE_BODY)) == null) {
                                walletMergeLabel4 = "";
                            }
                            dpayAlertDialog.setMessage(walletMergeLabel4);
                            dpayAlertDialog.setCancelBtn("");
                            ContentCopyData contentCopyData8 = cardValidator2.getContentCopyData();
                            if (contentCopyData8 != null && (globalByKey2 = ContentCopyHelperKt.getGlobalByKey(contentCopyData8, PaymentsConstants.CONFIRM)) != null) {
                                dpayAlertDialog.setPositiveBtn(globalByKey2);
                            }
                            dpayAlertDialog.createAlertDialog(false);
                            dpayAlertDialog.show();
                        }
                    }
                }, walletMergeLabel2.length() + 1, str.length(), 33);
                d0Var.walletConsentSummaryHeader.setText(spannableString);
                d0Var.walletConsentSummaryHeader.setMovementMethod(LinkMovementMethod.getInstance());
            }
            ContentCopyData contentCopyData6 = cardValidator.getContentCopyData();
            if (contentCopyData6 != null && (walletMergeLabel = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData6, PaymentsConstants.WALLET_PANEL_BODY)) != null) {
                d0Var.walletConsentSummaryDescription.setText(Html.fromHtml(walletMergeLabel));
            }
            if (this.displayStyle == PaymentDisplayType.HYPERION) {
                Button button = d0Var.walletHyperionConsentReviewCardsButton;
                ContentCopyData contentCopyData7 = cardValidator.getContentCopyData();
                button.setText(contentCopyData7 != null ? ContentCopyHelperKt.getWalletMergeLabel(contentCopyData7, PaymentsConstants.WALLET_BUTTON_YES) : null);
                Intrinsics.checkNotNull(button);
                activateBtn(button, true);
                TextView textView2 = d0Var.walletHyperionConsentRejectCardsButton;
                ContentCopyData contentCopyData8 = cardValidator.getContentCopyData();
                textView2.setText(contentCopyData8 != null ? ContentCopyHelperKt.getWalletMergeLabel(contentCopyData8, PaymentsConstants.WALLET_BUTTON_NO) : null);
                Intrinsics.checkNotNull(textView2);
                activateBtn(textView2, false);
                return;
            }
            Button button2 = d0Var.walletShopDisneyConsentReviewCardsButton;
            ContentCopyData contentCopyData9 = cardValidator.getContentCopyData();
            button2.setText(contentCopyData9 != null ? ContentCopyHelperKt.getWalletMergeLabel(contentCopyData9, PaymentsConstants.WALLET_BUTTON_YES) : null);
            Intrinsics.checkNotNull(button2);
            activateBtn(button2, true);
            TextView textView3 = d0Var.walletShopDisneyConsentRejectCardsButton;
            ContentCopyData contentCopyData10 = cardValidator.getContentCopyData();
            textView3.setText(contentCopyData10 != null ? ContentCopyHelperKt.getWalletMergeLabel(contentCopyData10, PaymentsConstants.WALLET_BUTTON_NO) : null);
            Intrinsics.checkNotNull(textView3);
            activateBtn(textView3, false);
        }
    }

    public final void disableSelf(boolean shouldEnable) {
        rm.d0 d0Var = get_binding();
        if (d0Var != null) {
            LinearLayout linearLayoutB = d0Var.b();
            Intrinsics.checkNotNullExpressionValue(linearLayoutB, "getRoot(...)");
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayoutB, shouldEnable, false, 2, (Object) null);
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        OnWalletConsentNavigationListener onWalletConsentNavigationListener = null;
        OnWalletConsentNavigationListener onWalletConsentNavigationListener2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.isLoading().setValue(Boolean.FALSE);
        if (requestCode == 828) {
            if (data != null && data.getBooleanExtra(PaymentsConstants.ACTION_WALLET_CONSENT_AGREE, false)) {
                OnWalletConsentNavigationListener onWalletConsentNavigationListener3 = this.onWalletConsentNavigationListener;
                if (onWalletConsentNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                } else {
                    onWalletConsentNavigationListener = onWalletConsentNavigationListener3;
                }
                onWalletConsentNavigationListener.onLaunchWalletMergeCompleted();
                return;
            }
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (cardValidator.getWalletMergeFlowCompleted()) {
                OnWalletConsentNavigationListener onWalletConsentNavigationListener4 = this.onWalletConsentNavigationListener;
                if (onWalletConsentNavigationListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                } else {
                    onWalletConsentNavigationListener2 = onWalletConsentNavigationListener4;
                }
                onWalletConsentNavigationListener2.onRejectConsent();
                return;
            }
            if (cardValidator.getAuthTimeout()) {
                PaymentViewModel paymentViewModel3 = this.viewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    paymentViewModel2 = paymentViewModel3;
                }
                paymentViewModel2.setSessionError$dpay_ui_release(new DpayHighTrustError(new Throwable(cardValidator.getAuthTimeoutMessage())));
            }
        }
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnWalletConsentNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnWalletConsentNavigationListener) {
                this.onWalletConsentNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement onWalletConsentNavigationListener");
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.OnBackPressedListener
    public boolean onBackPressed() {
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getWalletLookupError() || cardValidator.getWalletMergeFlowCompleted()) {
            return false;
        }
        cardValidator.setShouldShowWalletMerge(true);
        return false;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(PaymentsConstants.CLIENT_INTERFACE) : null;
        this.analyticsService = serializable instanceof Class ? (Class) serializable : null;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(PaymentsConstants.DISPLAY_STYLE) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (PaymentDisplayType) serializable2;
        this._binding = rm.d0.c(getLayoutInflater(), container, false);
        rm.d0 d0Var = get_binding();
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        setUpView();
        OnWalletConsentNavigationListener onWalletConsentNavigationListener = this.onWalletConsentNavigationListener;
        if (onWalletConsentNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
            onWalletConsentNavigationListener = null;
        }
        onWalletConsentNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentWalletSearchPanel, MapsKt.emptyMap());
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }
}
