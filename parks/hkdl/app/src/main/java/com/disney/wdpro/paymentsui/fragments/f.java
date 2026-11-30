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
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner;
import com.disney.wdpro.paymentsui.utils.TextViewExtensionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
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
import p30.z5;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.w;
import t30.x;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001EB)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010#\u001a\u0004\u0018\u00010\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b%\u0010&J)\u0010,\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010D¨\u0006F"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/f;", "Lp30/z5;", "", "displaySecCode", "", "iconUrl", "Ljava/lang/Class;", "Ls30/a;", "analyticsServiceClass", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Class;)V", "url", "", "w3", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "hasFocus", "Y3", "(Landroid/view/View;Z)V", "a4", "Z3", "showWarning", "X3", "(Z)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "W3", "()V", "scanCardWarning", "Z", "Lcom/disney/wdpro/paymentsui/fragments/f$a;", "onNewGiftCardEvent", "Lcom/disney/wdpro/paymentsui/fragments/f$a;", "analyticsService", "Ljava/lang/Class;", "Lv30/b;", "viewModel", "Lv30/b;", "Lt30/p;", "navigationWarning", "Lt30/p;", "Lnp/i;", "currentView", "Lnp/i;", "Ljava/lang/String;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditGiftCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditGiftCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,618:1\n1#2:619\n255#3:620\n255#3:621\n434#4:622\n507#4,5:623\n*S KotlinDebug\n*F\n+ 1 AddEditGiftCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment\n*L\n508#1:620\n531#1:621\n316#1:622\n316#1:623,5\n*E\n"})
public final class f extends z5 {
    private Class<s30.a> analyticsService;
    private np.i currentView;
    private String iconUrl;
    private t30.p navigationWarning;
    private a onNewGiftCardEvent;
    private boolean scanCardWarning;
    private v30.b viewModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/f$a;", "", "Lr30/b;", "card", "", "p", "(Lr30/b;)V", "", "isReady", "x", "(Z)V", "shoudLock", "showDeleteWarning", "C1", "(Ljava/lang/Boolean;Z)V", "showWarning", "D", "", "height", "o0", "(I)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        static /* synthetic */ void q1(a aVar, Boolean bool, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldLockGiftRadio");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            aVar.C1(bool, z);
        }

        void C1(Boolean shoudLock, boolean showDeleteWarning);

        void D(boolean showWarning);

        void o0(int height);

        void p(DisplayCard card);

        void x(boolean isReady);
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"kotlin/concurrent/TimersKt$timerTask$1", "Ljava/util/TimerTask;", "", "run", "()V", "kotlin-stdlib"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\nkotlin/concurrent/TimersKt$timerTask$1\n+ 2 AddEditGiftCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment\n*L\n1#1,148:1\n576#2,4:149\n*E\n"})
    public static final class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
            EditText editText;
            np.i iVar = f.this.currentView;
            if (iVar == null || (dpayHyperionContentAwareTextField = iVar.svCardNumberField) == null || (editText = dpayHyperionContentAwareTextField.getEditText()) == null) {
                return;
            }
            v80.s.i(editText);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Boolean bool, String str, Class<s30.a> cls) {
        super(bool, g30.a.GIFT_CARD, cls);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        this.analyticsService = cls;
        this.iconUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void A3(np.i iVar, Boolean bool) throws NoWhenBranchMatchedException {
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
    public static final Unit B3(f fVar) {
        v30.b bVar = fVar.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.F();
        s30.a aVarY2 = fVar.getAService();
        if (aVarY2 != null) {
            g0.a(fVar.z2(), n30.c.DeleteCard, aVarY2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C3(f fVar) {
        s30.a aVarY2 = fVar.getAService();
        if (aVarY2 != null) {
            g0.a(fVar.z2(), n30.c.KeepCard, aVarY2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D3(f fVar, View view) {
        s30.a aVarY2 = fVar.getAService();
        if (aVarY2 != null) {
            aVarY2.b(n30.c.OpenScanner, MapsKt.emptyMap());
        }
        m30.a.d(fVar).m(CollectionsKt.listOf("PDF417")).l(DpayBarcodeScanner.class).n(fVar.analyticsService).k(false).g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E3(np.i iVar, String str) {
        Intrinsics.checkNotNull(str);
        boolean zMatches = new Regex("^[a-zA-Z0-9À-ÏÑ-ÖÙ-Ýà-ïñ-öù-ýÿŸůŮđĐłŁẅẄßœŒæÆǣǢǽǼæ̀Æ̀æ̂Æ̂æ̃Æ̃øØŵŴŷŶẁẀẃẂóÓćĆńŃśŚźŹőŐűŰăĂŏŎčČřŘšŠžŽėĖżŻąĄşŞęĘįĮĽ !@#$%^&,./?+\\-'\\\\]*$").matches(str);
        if (zMatches) {
            iVar.storedValueNicknameErrorLabel.setVisibility(8);
            return zMatches;
        }
        iVar.svNicknameField.L(true);
        iVar.storedValueNicknameErrorLabel.setVisibility(0);
        return zMatches;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F3(np.i iVar, f fVar, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        if (iVar.svSaveCardToProfile.g()) {
            com.disney.wdpro.payments.models.c details = displayCard.getDetails();
            details.g0(false);
            details.j(true);
            details.i(displayCard.getIssuer());
            details.J(displayCard.getDisplayNumber());
        }
        a aVar = fVar.onNewGiftCardEvent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            aVar = null;
        }
        aVar.p(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3(f fVar, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            a aVar = fVar.onNewGiftCardEvent;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                aVar = null;
            }
            aVar.x(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(f fVar, np.i iVar, Throwable th) {
        if (th != null) {
            s30.a aVarY2 = fVar.getAService();
            if (aVarY2 != null) {
                Map<String, String> mapZ2 = fVar.z2();
                Context context = fVar.getContext();
                g0.A(mapZ2, "GC", context != null ? f0.d(context, "payment_card_num_error") : null, "GiftRewardCard", "400", aVarY2);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) fVar).crashHelper.recordCustomEvent("Failed to Tokenize GC", "Tokenize failure", linkedHashMap);
            iVar.svCardNumberField.L(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I3(f fVar, np.i iVar, Throwable th) {
        if (th != null) {
            v30.b bVar = fVar.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            Map.Entry<String, com.disney.wdpro.payments.models.o> entryL = bVar.L();
            if (entryL != null) {
                if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                    s30.a aVarY2 = fVar.getAService();
                    if (aVarY2 != null) {
                        Map<String, String> mapZ2 = fVar.z2();
                        Context context = fVar.getContext();
                        g0.A(mapZ2, "GC", context != null ? f0.d(context, "payment_balance_lookup_error") : null, "GiftRewardCard", "602", aVarY2);
                    }
                    TextView textView = iVar.storedValueInputErrorLabel;
                    Context context2 = fVar.getContext();
                    textView.setText(context2 != null ? f0.d(context2, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout = iVar.svCardInputLayout;
                    Context context3 = fVar.getContext();
                    relativeLayout.setContentDescription(context3 != null ? f0.d(context3, "payment_balance_lookup_error_content") : null);
                } else if (Intrinsics.areEqual(th.getMessage(), "inactive-account")) {
                    s30.a aVarY3 = fVar.getAService();
                    if (aVarY3 != null) {
                        Map<String, String> mapZ3 = fVar.z2();
                        Context context4 = fVar.getContext();
                        g0.A(mapZ3, "GC", context4 != null ? f0.d(context4, "payment_invalid_card_balance") : null, "GiftRewardCard", "603", aVarY3);
                    }
                    TextView textView2 = iVar.storedValueInputErrorLabel;
                    Context context5 = fVar.getContext();
                    textView2.setText(context5 != null ? f0.d(context5, "payment_invalid_card_balance") : null);
                    RelativeLayout relativeLayout2 = iVar.svCardInputLayout;
                    Context context6 = fVar.getContext();
                    relativeLayout2.setContentDescription(context6 != null ? f0.d(context6, "payment_invalid_card_balance_content") : null);
                } else if (t30.k.b(entryL.getValue().a())) {
                    s30.a aVarY4 = fVar.getAService();
                    if (aVarY4 != null) {
                        g0.A(fVar.z2(), "GC", f0.f(fVar, "payment_zero_dollar_error"), "GiftRewardCard", "601", aVarY4);
                    }
                    TextView textView3 = iVar.storedValueInputErrorLabel;
                    Context context7 = fVar.getContext();
                    textView3.setText(context7 != null ? f0.d(context7, "payment_zero_dollar_error") : null);
                    RelativeLayout relativeLayout3 = iVar.svCardInputLayout;
                    Context context8 = fVar.getContext();
                    relativeLayout3.setContentDescription(context8 != null ? f0.d(context8, "payment_zero_dollar_error_content") : null);
                } else {
                    s30.a aVarY5 = fVar.getAService();
                    if (aVarY5 != null) {
                        Map<String, String> mapZ4 = fVar.z2();
                        String strF = f0.f(fVar, "payment_balance_lookup_error");
                        v30.b bVar2 = fVar.viewModel;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            bVar2 = null;
                        }
                        g0.A(mapZ4, "GC", strF, "GiftRewardCard", bVar2.getErrorCodeFromBackend(), aVarY5);
                    }
                    TextView textView4 = iVar.storedValueInputErrorLabel;
                    Context context9 = fVar.getContext();
                    textView4.setText(context9 != null ? f0.d(context9, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout4 = iVar.svCardInputLayout;
                    Context context10 = fVar.getContext();
                    relativeLayout4.setContentDescription(context10 != null ? f0.d(context10, "payment_balance_lookup_error_content") : null);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) fVar).crashHelper.recordCustomEvent("Failed to get GC Balance", "Balance Inquiry failure", linkedHashMap);
            iVar.svCardNumberField.L(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(f fVar, np.i iVar, String str) {
        a aVar = fVar.onNewGiftCardEvent;
        v30.b bVar = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            aVar = null;
        }
        aVar.D(false);
        iVar.svCardNumberField.setText(str);
        v30.c cVarD2 = fVar.D2();
        v30.b bVar2 = fVar.viewModel;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar2 = null;
        }
        String strV = bVar2.V();
        if (strV == null) {
            strV = "";
        }
        boolean zO0 = cVarD2.O0(strV);
        v30.b bVar3 = fVar.viewModel;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bVar = bVar3;
        }
        bVar.g0(zO0);
        if (zO0) {
            TextView textView = iVar.storedValueInputErrorLabel;
            t30.e.INSTANCE.p();
            Context contextRequireContext = fVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(f0.d(contextRequireContext, "payment_duplicate_error"));
            iVar.svCardNumberField.L(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K3(f fVar, np.i iVar, Boolean bool) {
        v30.c cVarD2 = fVar.D2();
        if (cVarD2 != null) {
            v30.b bVar = fVar.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            if (x.d(cVarD2, bVar)) {
                v30.b bVar2 = fVar.viewModel;
                if (bVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    bVar2 = null;
                }
                bVar2.k0(false);
                iVar.svNicknameField.L(true);
                TextView textView = iVar.storedValueNicknameErrorLabel;
                Context contextRequireContext = fVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                textView.setText(f0.d(contextRequireContext, "payment_duplicate_nickname_error"));
                iVar.storedValueNicknameErrorLabel.setVisibility(0);
                s30.a aVarY2 = fVar.getAService();
                if (aVarY2 != null) {
                    Map<String, String> mapZ2 = fVar.z2();
                    Context context = fVar.getContext();
                    g0.A(mapZ2, "GC", context != null ? f0.d(context, "payment_duplicate_nickname_error") : null, "GiftRewardCard", "500", aVarY2);
                    return;
                }
                return;
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            iVar.svNicknameField.o();
            iVar.svNicknameField.L(true);
            TextView textView2 = iVar.storedValueNicknameErrorLabel;
            Context contextRequireContext2 = fVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(f0.d(contextRequireContext2, "payment_card_name_error"));
            iVar.storedValueNicknameErrorLabel.setVisibility(0);
            s30.a aVarY3 = fVar.getAService();
            if (aVarY3 != null) {
                Map<String, String> mapZ3 = fVar.z2();
                Context context2 = fVar.getContext();
                g0.A(mapZ3, "GC", context2 != null ? f0.d(context2, "payment_card_name_error") : null, "GiftRewardCard", "500", aVarY3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L3(np.i iVar, f fVar, Throwable th) {
        if (th != null) {
            iVar.svNicknameField.L(true);
            TextView textView = iVar.storedValueNicknameErrorLabel;
            Context contextRequireContext = fVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(f0.d(contextRequireContext, "payment_card_name_error"));
            iVar.storedValueNicknameErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M3(f fVar, np.i iVar, DisplayCard displayCard) throws IOException {
        com.disney.wdpro.payments.models.c details;
        String string;
        String strR;
        a aVar = fVar.onNewGiftCardEvent;
        v30.b bVar = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            aVar = null;
        }
        aVar.D(false);
        v30.c cVarD2 = fVar.D2();
        v30.b bVar2 = fVar.viewModel;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar2 = null;
        }
        String strV = bVar2.V();
        if (strV == null) {
            strV = "";
        }
        boolean zO0 = cVarD2.O0(strV);
        v30.b bVar3 = fVar.viewModel;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar3 = null;
        }
        bVar3.g0(zO0);
        if (displayCard != null && (details = displayCard.getDetails()) != null) {
            com.disney.wdpro.payments.models.c details2 = displayCard.getDetails();
            if (details2 == null || (strR = details2.r()) == null) {
                string = null;
            } else {
                StringBuilder sb = new StringBuilder();
                int length = strR.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = strR.charAt(i);
                    if (new Regex("^[a-zA-Z0-9À-ÏÑ-ÖÙ-Ýà-ïñ-öù-ýÿŸůŮđĐłŁẅẄßœŒæÆǣǢǽǼæ̀Æ̀æ̂Æ̂æ̃Æ̃øØŵŴŷŶẁẀẃẂóÓćĆńŃśŚźŹőŐűŰăĂŏŎčČřŘšŠžŽėĖżŻąĄşŞęĘįĮĽ !@#$%^&,./?+\\-'\\\\]*$").matches(String.valueOf(cCharAt))) {
                        sb.append(cCharAt);
                    }
                }
                string = sb.toString();
            }
            details.R(string);
        }
        if (!zO0) {
            List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
            v30.b bVar4 = fVar.viewModel;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bVar = bVar4;
            }
            fVar.F2(listListOfNotNull, bVar.M());
            return;
        }
        TextView textView = iVar.storedValueInputErrorLabel;
        t30.e.INSTANCE.p();
        Context contextRequireContext = fVar.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(f0.d(contextRequireContext, "payment_duplicate_error"));
        iVar.svCardNumberField.L(true);
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N3(f fVar, Boolean bool) {
        a aVar = fVar.onNewGiftCardEvent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            aVar = null;
        }
        a.q1(aVar, bool, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(f fVar, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        fVar.Y3(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P3(f fVar, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        fVar.Y3(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(f fVar, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        fVar.a4(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R3(f fVar, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        fVar.a4(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S3(f fVar, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        v30.b bVar = fVar.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.p0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T3(f fVar, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        fVar.Z3(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(f fVar, View view, boolean z) {
        Intrinsics.checkNotNull(view);
        fVar.Z3(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V3(f fVar, String str) {
        Intrinsics.checkNotNullParameter(str, "nickname");
        v30.b bVar = fVar.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.n0(str);
        return Unit.INSTANCE;
    }

    private final void X3(boolean showWarning) {
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        a aVar = this.onNewGiftCardEvent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            aVar = null;
        }
        aVar.D(showWarning);
        this.scanCardWarning = showWarning;
        np.i iVar = this.currentView;
        if (iVar != null && (dpayHyperionContentAwareTextField = iVar.svCardNumberField) != null) {
            dpayHyperionContentAwareTextField.requestFocus();
        }
        new Timer().schedule(new b(), 500L);
    }

    private final void Y3(View view, boolean hasFocus) {
        EditText editText;
        Editable text;
        v30.b bVar;
        np.i iVar = this.currentView;
        if (iVar != null) {
            v30.b bVar2 = null;
            a aVar = null;
            if (!hasFocus) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svCardNumberField;
                if (dpayHyperionContentAwareTextField == null || (editText = dpayHyperionContentAwareTextField.getEditText()) == null || (text = editText.getText()) == null) {
                    return;
                }
                if (text.toString().length() > 0) {
                    v30.b bVar3 = this.viewModel;
                    if (bVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        bVar3 = null;
                    }
                    if (!bVar3.getIsDuplicate()) {
                        v30.b bVar4 = this.viewModel;
                        if (bVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            bVar = null;
                        } else {
                            bVar = bVar4;
                        }
                        String strReplace = new Regex("\\s").replace(text, "");
                        g30.a aVar2 = g30.a.GIFT_CARD;
                        Boolean boolC2 = getDisplaySecCode();
                        v30.b.v0(bVar, strReplace, aVar2, boolC2 != null && boolC2.booleanValue(), null, 8, null);
                        return;
                    }
                }
                TextView textView = iVar.storedValueInputErrorLabel;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                textView.setText(f0.d(contextRequireContext, "payment_card_num_error"));
                iVar.storedValueInputErrorLabel.setVisibility(0);
                return;
            }
            if (!this.scanCardWarning) {
                this.scanCardWarning = false;
                v30.b bVar5 = this.viewModel;
                if (bVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bVar2 = bVar5;
                }
                bVar2.g0(false);
                v80.s.i(iVar.svCardNumberField.getEditText());
                iVar.svCardNumberField.o();
                iVar.svSecurityCodeField.o();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svSecurityCodeField;
                Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "svSecurityCodeField");
                x2(dpayHyperionContentAwareTextField2);
                return;
            }
            v30.b bVar6 = this.viewModel;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar6 = null;
            }
            bVar6.g0(false);
            v80.s.i(iVar.svCardNumberField.getEditText());
            TextView textView2 = iVar.storedValueInputErrorLabel;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(f0.d(contextRequireContext2, "payment_card_num_error"));
            iVar.storedValueInputErrorLabel.setVisibility(0);
            a aVar3 = this.onNewGiftCardEvent;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
            } else {
                aVar = aVar3;
            }
            aVar.o0((int) view.getY());
        }
    }

    private final void Z3(View view, boolean hasFocus) {
        np.i iVar = this.currentView;
        if (iVar != null) {
            v30.b bVar = null;
            a aVar = null;
            if (hasFocus) {
                v80.s.i(iVar.svNicknameField.getEditText());
                iVar.svNicknameField.requestFocus();
                iVar.svNicknameField.o();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svNicknameField;
                Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svNicknameField");
                x2(dpayHyperionContentAwareTextField);
                iVar.storedValueNicknameErrorLabel.setVisibility(8);
                a aVar2 = this.onNewGiftCardEvent;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                } else {
                    aVar = aVar2;
                }
                aVar.o0((int) view.getY());
                return;
            }
            if (!iVar.svNicknameField.C()) {
                iVar.svNicknameField.L(true);
                return;
            }
            Editable text = iVar.svNicknameField.getEditText().getText();
            if (text == null || text.toString().length() <= 0) {
                return;
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svNicknameField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "svNicknameField");
            if (dpayHyperionContentAwareTextField2.getVisibility() == 0) {
                v30.b bVar2 = this.viewModel;
                if (bVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bVar = bVar2;
                }
                bVar.r0(text.toString());
            }
        }
    }

    private final void a4(View view, boolean hasFocus) {
        np.i iVar = this.currentView;
        if (iVar != null) {
            v30.b bVar = null;
            a aVar = null;
            if (hasFocus) {
                v80.s.i(iVar.svSecurityCodeField.getEditText());
                iVar.svSecurityCodeField.o();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
                Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
                x2(dpayHyperionContentAwareTextField);
                iVar.storedValueSecCodeErrorLabel.setVisibility(8);
                a aVar2 = this.onNewGiftCardEvent;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onNewGiftCardEvent");
                } else {
                    aVar = aVar2;
                }
                aVar.o0((int) view.getY());
                return;
            }
            Editable text = iVar.svSecurityCodeField.getEditText().getText();
            if (text != null) {
                if (text.toString().length() > 0) {
                    DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svSecurityCodeField;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "svSecurityCodeField");
                    if (dpayHyperionContentAwareTextField2.getVisibility() == 0) {
                        v30.b bVar2 = this.viewModel;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            bVar = bVar2;
                        }
                        bVar.q0(text.toString());
                        return;
                    }
                }
                iVar.storedValueSecCodeErrorLabel.setVisibility(0);
            }
        }
    }

    private final void w3(String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("http://" + url));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x3(final f fVar, final String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        androidx.fragment.app.r activity = fVar.getActivity();
        if (activity != null) {
            t30.p pVar = new t30.p(activity);
            s30.a aVarY2 = fVar.getAService();
            if (aVarY2 != null) {
                g0.a(fVar.z2(), n30.c.MultipleCardSite, aVarY2);
            }
            pVar.p(f0.d(activity, "payment_navigate_gift_alert_title"));
            pVar.o(f0.d(activity, "payment_delete_alert_ok_btn"));
            pVar.m(f0.d(activity, "payment_delete_alert_cancel_btn"));
            pVar.l(new Function0() { // from class: p30.b4
                public final Object invoke() {
                    return com.disney.wdpro.paymentsui.fragments.f.y3(this.a, str);
                }
            });
            pVar.j(new Function0() { // from class: p30.c4
                public final Object invoke() {
                    return com.disney.wdpro.paymentsui.fragments.f.z3(this.a);
                }
            });
            t30.p.f(pVar, false, 1, null);
            pVar.q();
            fVar.navigationWarning = pVar;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y3(f fVar, String str) {
        fVar.w3(str);
        s30.a aVarY2 = fVar.getAService();
        if (aVarY2 != null) {
            g0.a(fVar.z2(), n30.c.OpenBrowser, aVarY2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z3(f fVar) {
        s30.a aVarY2 = fVar.getAService();
        if (aVarY2 != null) {
            g0.a(fVar.z2(), n30.c.CancelBrowserOpen, aVarY2);
        }
        return Unit.INSTANCE;
    }

    public final void W3() {
        v30.b bVar = this.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.e0();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Unit unit;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        m30.b bVarI = m30.a.i(requestCode, resultCode, data);
        if (bVarI != null) {
            String strA = bVarI.a();
            if (strA != null) {
                np.i iVar = this.currentView;
                if (iVar != null && (dpayHyperionContentAwareTextField = iVar.svCardNumberField) != null) {
                    dpayHyperionContentAwareTextField.requestFocus();
                    dpayHyperionContentAwareTextField.setText(strA);
                    dpayHyperionContentAwareTextField.clearFocus();
                }
                s30.a aVarY2 = getAService();
                if (aVarY2 != null) {
                    g0.x(z2(), aVarY2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            if (resultCode == 86) {
                X3(true);
                s30.a aVarY3 = getAService();
                if (aVarY3 != null) {
                    g0.H(z2(), aVarY3);
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            X3(false);
            s30.a aVarY4 = getAService();
            if (aVarY4 != null) {
                g0.y(z2(), aVarY4);
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof a) {
                this.onNewGiftCardEvent = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnNewGiftCardEvent");
        }
    }

    @Override // p30.z5
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        v30.b bVar = (v30.b) v1.d(requireActivity(), getViewModelFactory()).a(v30.b.class);
        this.viewModel = bVar;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.i0(this.iconUrl);
    }

    @Override // p30.z5
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        v30.c cVarD2;
        v30.c cVarD3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditGCFrag", f.class.getName());
        super.onCreateView(inflater, container, savedInstanceState);
        final np.i iVarA2 = get_binding();
        this.currentView = iVarA2;
        if (iVarA2 != null) {
            TextView textView = iVarA2.svCardPostUsage;
            Intrinsics.checkNotNullExpressionValue(textView, "svCardPostUsage");
            TextViewExtensionsKt.c(textView, f0.f(this, "payment_gift_post_label"), new Function1() { // from class: p30.k4
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.f.x3(this.a, (String) obj);
                }
            });
            List<com.disney.wdpro.support.input.validation.e> validators = iVarA2.svCardNumberField.getValidators();
            v30.b bVar = this.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            validators.add(bVar.getGiftCardValidator());
            t30.e eVar = t30.e.INSTANCE;
            String strV = eVar.v();
            if (strV == null) {
                Context context = getContext();
                strV = context != null ? f0.d(context, "payment_ean_label") : null;
            }
            iVarA2.svSecurityCodeField.getEditText().setHint(strV + "*");
            List<com.disney.wdpro.support.input.validation.e> validators2 = iVarA2.svSecurityCodeField.getValidators();
            v30.b bVar2 = this.viewModel;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar2 = null;
            }
            validators2.add(bVar2.getSecurityCodeValidator());
            iVarA2.svSecurityCodeField.setContentLabel(f0.f(this, "payment_ean_label_content"));
            v30.b bVar3 = this.viewModel;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar3 = null;
            }
            bVar3.b0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.r3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                    com.disney.wdpro.paymentsui.fragments.f.A3(iVarA2, (Boolean) obj);
                }
            });
            v30.b bVar4 = this.viewModel;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar4 = null;
            }
            bVar4.J().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.s3
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.f.F3(iVarA2, this, (DisplayCard) obj);
                }
            }));
            v30.b bVar5 = this.viewModel;
            if (bVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar5 = null;
            }
            bVar5.R().observe(getViewLifecycleOwner(), new s0() { // from class: p30.t3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.f.G3(this.a, (Boolean) obj);
                }
            });
            v30.b bVar6 = this.viewModel;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar6 = null;
            }
            bVar6.W().observe(getViewLifecycleOwner(), new s0() { // from class: p30.u3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.f.H3(this.a, iVarA2, (Throwable) obj);
                }
            });
            v30.b bVar7 = this.viewModel;
            if (bVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar7 = null;
            }
            bVar7.I().observe(getViewLifecycleOwner(), new s0() { // from class: p30.v3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.f.I3(this.a, iVarA2, (Throwable) obj);
                }
            });
            v30.b bVar8 = this.viewModel;
            if (bVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar8 = null;
            }
            bVar8.K().observe(getViewLifecycleOwner(), new s0() { // from class: p30.w3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.f.J3(this.a, iVarA2, (String) obj);
                }
            });
            v30.b bVar9 = this.viewModel;
            if (bVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar9 = null;
            }
            bVar9.X().observe(getViewLifecycleOwner(), new s0() { // from class: p30.y3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.f.K3(this.a, iVarA2, (Boolean) obj);
                }
            });
            v30.b bVar10 = this.viewModel;
            if (bVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar10 = null;
            }
            bVar10.Y().observe(getViewLifecycleOwner(), new s0() { // from class: p30.z3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.f.L3(iVarA2, this, (Throwable) obj);
                }
            });
            v30.b bVar11 = this.viewModel;
            if (bVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar11 = null;
            }
            bVar11.H().observe(getViewLifecycleOwner(), new s0() { // from class: p30.a4
                public final void onChanged(Object obj) throws IOException {
                    com.disney.wdpro.paymentsui.fragments.f.M3(this.a, iVarA2, (DisplayCard) obj);
                }
            });
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                t30.p pVar = new t30.p(activity);
                pVar.p(f0.d(activity, "payment_delete_sv_alert_title"));
                pVar.n(f0.d(activity, "payment_delete_sv_alert_message"));
                pVar.l(new Function0() { // from class: p30.n3
                    public final Object invoke() {
                        return com.disney.wdpro.paymentsui.fragments.f.B3(this.a);
                    }
                });
                pVar.j(new Function0() { // from class: p30.o3
                    public final Object invoke() {
                        return com.disney.wdpro.paymentsui.fragments.f.C3(this.a);
                    }
                });
                t30.p.f(pVar, false, 1, null);
                P2(pVar);
            }
            if (eVar.x().s()) {
                iVarA2.scanStoredValueCardButton.setVisibility(0);
                iVarA2.scanStoredValueCardButton.setOnClickListener(new View.OnClickListener() { // from class: p30.p3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.disney.wdpro.paymentsui.fragments.f.D3(this.a, view);
                    }
                });
            }
            iVarA2.svNicknameField.i(new com.disney.wdpro.support.input.validation.e() { // from class: p30.q3
                public final boolean validate(String str) {
                    return com.disney.wdpro.paymentsui.fragments.f.E3(iVarA2, str);
                }
            });
            TextView textView2 = iVarA2.svSaveCardToProfileHint;
            String strC = eVar.C();
            if (strC == null) {
                strC = f0.f(this, "payment_save_card_info");
            }
            textView2.setText(strC);
            textView2.setVisibility(0);
            TextView textView3 = iVarA2.svSaveCardToProfileDisclaimer;
            String strA = eVar.A();
            if (strA == null) {
                strA = "";
            }
            textView3.setText(strA);
            textView3.setVisibility(0);
            if (eVar.x().u() && eVar.x().m() == 0) {
                iVarA2.saveToProfileLayout.setVisibility(8);
            } else if (eVar.x().u() && (cVarD3 = D2()) != null && t30.d.e(cVarD3)) {
                iVarA2.walletLimitPrompt.setVisibility(0);
                iVarA2.saveToProfileLayout.setVisibility(0);
                LinearLayout linearLayout = iVarA2.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "saveToProfileLayout");
                t30.u.e(linearLayout, false, false, 2, null);
                iVarA2.svSaveCardToProfileDisclaimer.setVisibility(8);
                iVarA2.svSaveCardToProfileHint.setVisibility(8);
            } else if (!eVar.x().u() || (cVarD2 = D2()) == null || t30.d.e(cVarD2)) {
                LinearLayout linearLayout2 = iVarA2.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "saveToProfileLayout");
                t30.u.e(linearLayout2, true, false, 2, null);
                iVarA2.walletLimitPrompt.setVisibility(8);
            } else {
                iVarA2.saveToProfileLayout.setVisibility(0);
                LinearLayout linearLayout3 = iVarA2.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "saveToProfileLayout");
                t30.u.e(linearLayout3, true, false, 2, null);
                iVarA2.walletLimitPrompt.setVisibility(8);
                iVarA2.svSaveCardToProfileDisclaimer.setVisibility(0);
                iVarA2.svSaveCardToProfileHint.setVisibility(0);
            }
        }
        np.i iVar = this.currentView;
        if (iVar != null) {
            return iVar.b();
        }
        return null;
    }

    @Override // p30.z5
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        np.i iVar = this.currentView;
        if (iVar != null) {
            v30.b bVar = this.viewModel;
            v30.b bVar2 = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            bVar.U().observe(getViewLifecycleOwner(), new s0() { // from class: p30.m3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.f.N3(this.a, (Boolean) obj);
                }
            });
            v30.b bVar3 = this.viewModel;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bVar2 = bVar3;
            }
            String strT = bVar2.T();
            if (strT != null && !StringsKt.isBlank(strT)) {
                iVar.svSecurityCodeField.setText(strT);
            }
            iVar.svCardNumberField.h(new View.OnFocusChangeListener() { // from class: p30.x3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.f.O3(this.a, view2, z);
                }
            });
            iVar.svCardNumberField.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p30.d4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.f.P3(this.a, view2, z);
                }
            });
            iVar.svSecurityCodeField.h(new View.OnFocusChangeListener() { // from class: p30.e4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.f.Q3(this.a, view2, z);
                }
            });
            iVar.svSecurityCodeField.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p30.f4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.f.R3(this.a, view2, z);
                }
            });
            EditText editText = iVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            w.a(editText, new Function1() { // from class: p30.g4
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.f.S3(this.a, (String) obj);
                }
            });
            iVar.svNicknameField.h(new View.OnFocusChangeListener() { // from class: p30.h4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.f.T3(this.a, view2, z);
                }
            });
            iVar.svNicknameField.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p30.i4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.f.U3(this.a, view2, z);
                }
            });
            EditText editText2 = iVar.svNicknameField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            w.a(editText2, new Function1() { // from class: p30.j4
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.f.V3(this.a, (String) obj);
                }
            });
        }
    }
}
