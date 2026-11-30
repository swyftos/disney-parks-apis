package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.activities.WalletMergeActivity;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import np.d0;
import t30.f0;
import t30.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0002LMB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J-\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J)\u0010,\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u0004\u0018\u00010.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/t;", "Lcom/disney/wdpro/commons/f;", "", "<init>", "()V", "", "y2", "Landroid/view/View;", "viewToActivate", "", "consent", "s2", "(Landroid/view/View;Z)V", "u2", "(Z)V", "", "headerMessage", "x2", "(Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lnp/d0;", "_binding", "Lnp/d0;", "Lv30/c;", "viewModel", "Lv30/c;", "Ln30/a;", "displayStyle", "Ln30/a;", "Lcom/disney/wdpro/paymentsui/fragments/t$b;", "onWalletConsentNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/t$b;", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "Ljava/lang/Class;", "Lt30/p;", "learnMoreAlertDialog", "Lt30/p;", "v2", "()Lnp/d0;", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "w2", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "Companion", "b", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletConsentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletConsentFragment.kt\ncom/disney/wdpro/paymentsui/fragments/WalletConsentFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
public final class t extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private d0 _binding;
    private Class<s30.a> analyticsService;
    private n30.a displayStyle = n30.a.HYPERION;
    private t30.p learnMoreAlertDialog;
    private b onWalletConsentNavigationListener;
    private v30.c viewModel;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.t$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/t$a;", "", "<init>", "()V", "Ln30/a;", "displayStyle", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "Lcom/disney/wdpro/paymentsui/fragments/t;", "a", "(Ln30/a;Ljava/lang/Class;)Lcom/disney/wdpro/paymentsui/fragments/t;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final t a(n30.a displayStyle, Class<s30.a> analyticsService) {
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            t tVar = new t();
            Bundle bundle = new Bundle();
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putSerializable("clientInterface", analyticsService);
            tVar.setArguments(bundle);
            return tVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/t$b;", "Lt30/v;", "Ln30/c;", "event", "", "", "contextMap", "", "a", "(Ln30/c;Ljava/util/Map;)V", "title", "b", "(Ljava/lang/String;)V", "t", "()V", "F", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b extends v {
        void F();

        default void a(n30.c event, Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        default void b(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }

        void t();
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/t$c", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWalletConsentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletConsentFragment.kt\ncom/disney/wdpro/paymentsui/fragments/WalletConsentFragment$setUpView$1$2$1$clickableSpan$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
    public static final class c extends ClickableSpan {
        c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            Toast.makeText(t.this.requireContext(), "Learn More Click", 0);
            t tVar = t.this;
            androidx.fragment.app.r rVarRequireActivity = tVar.requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            tVar.learnMoreAlertDialog = new t30.p(rVarRequireActivity);
            t30.p pVar = t.this.learnMoreAlertDialog;
            if (pVar != null) {
                t30.e eVar = t30.e.INSTANCE;
                eVar.p();
                pVar.p("");
                eVar.p();
                pVar.n("");
                pVar.m("");
                eVar.p();
                pVar.e(false);
                pVar.q();
            }
        }
    }

    private final void s2(View viewToActivate, final boolean consent) {
        viewToActivate.setVisibility(0);
        viewToActivate.setOnClickListener(new View.OnClickListener() { // from class: p30.e9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.disney.wdpro.paymentsui.fragments.t.t2(this.a, consent, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t2(t tVar, boolean z, View view) {
        tVar.u2(z);
    }

    private final void u2(boolean consent) {
        v30.c cVar = null;
        if (consent) {
            b bVar = this.onWalletConsentNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                bVar = null;
            }
            bVar.a(n30.c.CheckoutPaymentSelectYesWalletSearchPanel, MapsKt.emptyMap());
        } else {
            b bVar2 = this.onWalletConsentNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                bVar2 = null;
            }
            bVar2.a(n30.c.CheckoutPaymentSelectNoWalletSearchPanel, MapsKt.emptyMap());
        }
        t30.e eVar = t30.e.INSTANCE;
        eVar.j0(false);
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar2;
        }
        cVar.T0().setValue(Boolean.TRUE);
        WalletMergeActivity.Companion companion = WalletMergeActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String strK = eVar.K();
        if (strK == null) {
            strK = "";
        }
        startActivityForResult(companion.a(contextRequireContext, strK, consent, this.displayStyle, this.analyticsService), 828);
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    private final d0 get_binding() {
        return this._binding;
    }

    private final void x2(String headerMessage) {
        b bVar = this.onWalletConsentNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
            bVar = null;
        }
        bVar.b(headerMessage);
    }

    private final void y2() {
        t30.e eVar = t30.e.INSTANCE;
        eVar.p();
        x2(f0.f(this, "payment_wallet_consent_header"));
        d0 d0Var = get_binding();
        if (d0Var != null) {
            TextView textView = d0Var.walletConsentSummaryText;
            eVar.p();
            textView.setText(f0.f(this, "payment_wallet_merge_label"));
            d0Var.walletConsentSummaryHeader.setText(f0.f(this, "payment_search_panel_header"));
            d0Var.walletConsentSummaryDescription.setText(f0.f(this, "payment_search_panel_body"));
            eVar.p();
            eVar.p();
            eVar.p();
            if (this.displayStyle == n30.a.HYPERION) {
                Button button = d0Var.walletHyperionConsentReviewCardsButton;
                eVar.p();
                button.setText((CharSequence) null);
                Intrinsics.checkNotNull(button);
                s2(button, true);
                TextView textView2 = d0Var.walletHyperionConsentRejectCardsButton;
                eVar.p();
                textView2.setText((CharSequence) null);
                Intrinsics.checkNotNull(textView2);
                s2(textView2, false);
                return;
            }
            Button button2 = d0Var.walletShopDisneyConsentReviewCardsButton;
            eVar.p();
            button2.setText((CharSequence) null);
            Intrinsics.checkNotNull(button2);
            s2(button2, true);
            TextView textView3 = d0Var.walletShopDisneyConsentRejectCardsButton;
            eVar.p();
            textView3.setText((CharSequence) null);
            Intrinsics.checkNotNull(textView3);
            s2(textView3, false);
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        v30.c cVar = this.viewModel;
        v30.c cVar2 = null;
        b bVar = null;
        b bVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.T0().setValue(Boolean.FALSE);
        if (requestCode == 828) {
            if (data != null && data.getBooleanExtra("hasProvidedConsent", false)) {
                b bVar3 = this.onWalletConsentNavigationListener;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                } else {
                    bVar = bVar3;
                }
                bVar.t();
                return;
            }
            t30.e eVar = t30.e.INSTANCE;
            if (eVar.M()) {
                b bVar4 = this.onWalletConsentNavigationListener;
                if (bVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
                } else {
                    bVar2 = bVar4;
                }
                bVar2.F();
                return;
            }
            if (eVar.i()) {
                v30.c cVar3 = this.viewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    cVar2 = cVar3;
                }
                cVar2.s1(new t30.t(new Throwable(eVar.j())));
            }
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        b parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof b) {
                this.onWalletConsentNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement onWalletConsentNavigationListener");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        w2();
        this.viewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("clientInterface") : null;
        this.analyticsService = serializable instanceof Class ? (Class) serializable : null;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("displayStlye") : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (n30.a) serializable2;
        this._binding = d0.c(getLayoutInflater(), container, false);
        d0 d0Var = get_binding();
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        y2();
        b bVar = this.onWalletConsentNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onWalletConsentNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.CheckoutPaymentWalletSearchPanel, MapsKt.emptyMap());
    }

    public final v30.d w2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
