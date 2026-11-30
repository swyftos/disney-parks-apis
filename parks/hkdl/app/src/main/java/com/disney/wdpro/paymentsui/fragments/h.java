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
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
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
import p30.z5;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.w;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001,B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/h;", "Lp30/z5;", "", "displaySecCode", "", "iconUrl", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Class;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "w3", "()V", "Lcom/disney/wdpro/paymentsui/fragments/h$a;", "onNewRewardsCardEvent", "Lcom/disney/wdpro/paymentsui/fragments/h$a;", "Lv30/f;", "viewModel", "Lv30/f;", "Lnp/i;", "currentView", "Lnp/i;", "Ljava/lang/String;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditRewardsCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditRewardsCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
public final class h extends z5 {
    private np.i currentView;
    private String iconUrl;
    private a onNewRewardsCardEvent;
    private v30.f viewModel;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/h$a;", "", "Lr30/b;", "card", "", "p", "(Lr30/b;)V", "", "isReady", "x", "(Z)V", "shoudLock", "showDeleteWarning", "Y", "(Ljava/lang/Boolean;Z)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        static /* synthetic */ void y1(a aVar, Boolean bool, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldLockRewardsRadio");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            aVar.Y(bool, z);
        }

        void Y(Boolean shoudLock, boolean showDeleteWarning);

        void p(DisplayCard card);

        void x(boolean isReady);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Boolean bool, String str, Class<s30.a> cls) {
        super(bool, g30.a.REWARDS_CARD, cls);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        this.iconUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j3(np.i iVar, h hVar, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        if (iVar.svSaveCardToProfile.g()) {
            com.disney.wdpro.payments.models.c details = displayCard.getDetails();
            details.g0(false);
            details.j(true);
            details.i(displayCard.getIssuer());
            details.J(displayCard.getDisplayNumber());
            details.b0(t30.e.INSTANCE.q());
        }
        a aVar = hVar.onNewRewardsCardEvent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
            aVar = null;
        }
        aVar.p(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k3(h hVar, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            a aVar = hVar.onNewRewardsCardEvent;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
                aVar = null;
            }
            aVar.x(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void l3(np.i iVar, Boolean bool) throws NoWhenBranchMatchedException {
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
    public static final void m3(h hVar, np.i iVar, Throwable th) {
        if (th != null) {
            s30.a aVarY2 = hVar.getAService();
            if (aVarY2 != null) {
                Map<String, String> mapZ2 = hVar.z2();
                Context context = hVar.getContext();
                g0.A(mapZ2, "RC", context != null ? f0.d(context, "payment_card_num_error") : null, "GiftRewardCard", "400", aVarY2);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) hVar).crashHelper.recordCustomEvent("Failed to Tokenize RC", "Tokenize failure", linkedHashMap);
            iVar.svCardNumberField.L(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n3(h hVar, np.i iVar, Throwable th) {
        if (th != null) {
            v30.f fVar = hVar.viewModel;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar = null;
            }
            Map.Entry<String, com.disney.wdpro.payments.models.o> entryL = fVar.L();
            if (entryL != null) {
                if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                    s30.a aVarY2 = hVar.getAService();
                    if (aVarY2 != null) {
                        Map<String, String> mapZ2 = hVar.z2();
                        Context context = hVar.getContext();
                        g0.A(mapZ2, "RC", context != null ? f0.d(context, "payment_balance_lookup_error") : null, "GiftRewardCard", "602", aVarY2);
                    }
                    TextView textView = iVar.storedValueInputErrorLabel;
                    Context context2 = hVar.getContext();
                    textView.setText(context2 != null ? f0.d(context2, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout = iVar.svCardInputLayout;
                    Context context3 = hVar.getContext();
                    relativeLayout.setContentDescription(context3 != null ? f0.d(context3, "payment_balance_lookup_error_content") : null);
                } else if (Intrinsics.areEqual(th.getMessage(), "inactive-account")) {
                    s30.a aVarY3 = hVar.getAService();
                    if (aVarY3 != null) {
                        g0.A(hVar.z2(), "RC", f0.f(hVar, "payment_invalid_card_balance"), "GiftRewardCard", "603", aVarY3);
                    }
                    TextView textView2 = iVar.storedValueInputErrorLabel;
                    Context context4 = hVar.getContext();
                    textView2.setText(context4 != null ? f0.d(context4, "payment_invalid_card_balance") : null);
                    RelativeLayout relativeLayout2 = iVar.svCardInputLayout;
                    Context context5 = hVar.getContext();
                    relativeLayout2.setContentDescription(context5 != null ? f0.d(context5, "payment_invalid_card_balance_content") : null);
                } else if (t30.k.b(entryL.getValue().a())) {
                    s30.a aVarY4 = hVar.getAService();
                    if (aVarY4 != null) {
                        g0.A(hVar.z2(), "RC", f0.f(hVar, "payment_zero_dollar_error"), "GiftRewardCard", "601", aVarY4);
                    }
                    TextView textView3 = iVar.storedValueInputErrorLabel;
                    Context context6 = hVar.getContext();
                    textView3.setText(context6 != null ? f0.d(context6, "payment_zero_dollar_error") : null);
                    RelativeLayout relativeLayout3 = iVar.svCardInputLayout;
                    Context context7 = hVar.getContext();
                    relativeLayout3.setContentDescription(context7 != null ? f0.d(context7, "payment_zero_dollar_error_content") : null);
                } else {
                    s30.a aVarY5 = hVar.getAService();
                    if (aVarY5 != null) {
                        Map<String, String> mapZ3 = hVar.z2();
                        String strF = f0.f(hVar, "payment_balance_lookup_error");
                        v30.f fVar2 = hVar.viewModel;
                        if (fVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            fVar2 = null;
                        }
                        g0.A(mapZ3, "RC", strF, "GiftRewardCard", fVar2.getErrorCodeFromBackend(), aVarY5);
                    }
                    TextView textView4 = iVar.storedValueInputErrorLabel;
                    Context context8 = hVar.getContext();
                    textView4.setText(context8 != null ? f0.d(context8, "payment_balance_lookup_error") : null);
                    RelativeLayout relativeLayout4 = iVar.svCardInputLayout;
                    Context context9 = hVar.getContext();
                    relativeLayout4.setContentDescription(context9 != null ? f0.d(context9, "payment_balance_lookup_error_content") : null);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) hVar).crashHelper.recordCustomEvent("Failed to get RC Balance", "Balance Inquiry failure", linkedHashMap);
            iVar.svCardNumberField.L(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(np.i iVar, h hVar, String str) {
        iVar.svCardNumberField.setText(str);
        v30.c cVarD2 = hVar.D2();
        v30.f fVar = hVar.viewModel;
        v30.f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fVar = null;
        }
        String strV = fVar.V();
        if (strV == null) {
            strV = "";
        }
        boolean zO0 = cVarD2.O0(strV);
        v30.f fVar3 = hVar.viewModel;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            fVar2 = fVar3;
        }
        fVar2.g0(zO0);
        if (zO0) {
            TextView textView = iVar.storedValueInputErrorLabel;
            t30.e.INSTANCE.p();
            Context contextRequireContext = hVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(f0.d(contextRequireContext, "payment_duplicate_error"));
            iVar.svCardNumberField.L(true);
            iVar.storedValueInputErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(h hVar, np.i iVar, DisplayCard displayCard) {
        v30.c cVarD2 = hVar.D2();
        v30.f fVar = hVar.viewModel;
        v30.f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fVar = null;
        }
        String strV = fVar.V();
        if (strV == null) {
            strV = "";
        }
        boolean zO0 = cVarD2.O0(strV);
        v30.f fVar3 = hVar.viewModel;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fVar3 = null;
        }
        fVar3.g0(zO0);
        if (!zO0) {
            List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
            v30.f fVar4 = hVar.viewModel;
            if (fVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                fVar2 = fVar4;
            }
            hVar.F2(listListOfNotNull, fVar2.M());
            return;
        }
        TextView textView = iVar.storedValueInputErrorLabel;
        t30.e.INSTANCE.p();
        Context contextRequireContext = hVar.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(f0.d(contextRequireContext, "payment_duplicate_error"));
        iVar.svCardNumberField.L(true);
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q3(h hVar) {
        v30.f fVar = hVar.viewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fVar = null;
        }
        fVar.F();
        s30.a aVarY2 = hVar.getAService();
        if (aVarY2 != null) {
            g0.a(hVar.z2(), n30.c.DeleteCard, aVarY2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r3(h hVar) {
        s30.a aVarY2 = hVar.getAService();
        if (aVarY2 != null) {
            g0.a(hVar.z2(), n30.c.KeepCard, aVarY2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(h hVar, Boolean bool) {
        a aVar = hVar.onNewRewardsCardEvent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onNewRewardsCardEvent");
            aVar = null;
        }
        a.y1(aVar, bool, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(h hVar, np.i iVar, View view, boolean z) {
        EditText editText;
        Editable text;
        v30.f fVar;
        v30.f fVar2 = null;
        if (z) {
            v30.f fVar3 = hVar.viewModel;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                fVar2 = fVar3;
            }
            fVar2.g0(false);
            v80.s.i(iVar.svCardNumberField.getEditText());
            iVar.svCardNumberField.o();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
            hVar.x2(dpayHyperionContentAwareTextField);
            return;
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svCardNumberField;
        if (dpayHyperionContentAwareTextField2 == null || (editText = dpayHyperionContentAwareTextField2.getEditText()) == null || (text = editText.getText()) == null) {
            return;
        }
        if (text.length() > 0) {
            v30.f fVar4 = hVar.viewModel;
            if (fVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar4 = null;
            }
            if (!fVar4.getIsDuplicate()) {
                v30.f fVar5 = hVar.viewModel;
                if (fVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fVar = null;
                } else {
                    fVar = fVar5;
                }
                String strReplace = new Regex("\\s").replace(text, "");
                g30.a aVar = g30.a.REWARDS_CARD;
                Boolean boolC2 = hVar.getDisplaySecCode();
                v30.f.u0(fVar, strReplace, aVar, boolC2 != null && boolC2.booleanValue(), null, 8, null);
                return;
            }
        }
        TextView textView = iVar.storedValueInputErrorLabel;
        Context contextRequireContext = hVar.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(f0.d(contextRequireContext, "payment_card_num_error"));
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u3(np.i iVar, h hVar, View view, boolean z) {
        if (z) {
            v80.s.i(iVar.svSecurityCodeField.getEditText());
            iVar.svSecurityCodeField.o();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
            hVar.x2(dpayHyperionContentAwareTextField);
            return;
        }
        Editable text = iVar.svSecurityCodeField.getEditText().getText();
        if (text != null) {
            if (text.toString().length() <= 0 || iVar.svSecurityCodeField.getVisibility() != 0) {
                iVar.storedValueSecCodeErrorLabel.setVisibility(0);
                return;
            }
            v30.f fVar = hVar.viewModel;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar = null;
            }
            fVar.q0(text.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v3(h hVar, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        v30.f fVar = hVar.viewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fVar = null;
        }
        fVar.p0(str);
        return Unit.INSTANCE;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof a) {
                this.onNewRewardsCardEvent = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnNewRewardsCardEvent");
        }
    }

    @Override // p30.z5
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        v30.f fVar = (v30.f) v1.d(requireActivity(), getViewModelFactory()).a(v30.f.class);
        this.viewModel = fVar;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fVar = null;
        }
        fVar.i0(this.iconUrl);
    }

    @Override // p30.z5
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditRCFrag", h.class.getName());
        super.onCreateView(inflater, container, savedInstanceState);
        final np.i iVarA2 = get_binding();
        this.currentView = iVarA2;
        if (iVarA2 != null) {
            List<com.disney.wdpro.support.input.validation.e> validators = iVarA2.svCardNumberField.getValidators();
            v30.f fVar = this.viewModel;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar = null;
            }
            validators.add(fVar.getRewardsCardValidator());
            t30.e eVar = t30.e.INSTANCE;
            String strH = eVar.H();
            if (strH == null) {
                Context context = getContext();
                strH = context != null ? f0.d(context, "payment_cvv_label") : null;
            }
            iVarA2.svSecurityCodeField.getEditText().setHint(strH + "*");
            List<com.disney.wdpro.support.input.validation.e> validators2 = iVarA2.svSecurityCodeField.getValidators();
            v30.f fVar2 = this.viewModel;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar2 = null;
            }
            validators2.add(fVar2.getSecurityCodeValidator());
            v30.f fVar3 = this.viewModel;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar3 = null;
            }
            fVar3.J().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.h5
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.h.j3(iVarA2, this, (DisplayCard) obj);
                }
            }));
            v30.f fVar4 = this.viewModel;
            if (fVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar4 = null;
            }
            fVar4.R().observe(getViewLifecycleOwner(), new s0() { // from class: p30.i5
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.h.k3(this.a, (Boolean) obj);
                }
            });
            v30.f fVar5 = this.viewModel;
            if (fVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar5 = null;
            }
            fVar5.b0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.j5
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                    com.disney.wdpro.paymentsui.fragments.h.l3(iVarA2, (Boolean) obj);
                }
            });
            v30.f fVar6 = this.viewModel;
            if (fVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar6 = null;
            }
            fVar6.W().observe(getViewLifecycleOwner(), new s0() { // from class: p30.k5
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.h.m3(this.a, iVarA2, (Throwable) obj);
                }
            });
            v30.f fVar7 = this.viewModel;
            if (fVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar7 = null;
            }
            fVar7.I().observe(getViewLifecycleOwner(), new s0() { // from class: p30.l5
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.h.n3(this.a, iVarA2, (Throwable) obj);
                }
            });
            v30.f fVar8 = this.viewModel;
            if (fVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar8 = null;
            }
            fVar8.K().observe(getViewLifecycleOwner(), new s0() { // from class: p30.m5
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.h.o3(iVarA2, this, (String) obj);
                }
            });
            v30.f fVar9 = this.viewModel;
            if (fVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar9 = null;
            }
            fVar9.H().observe(getViewLifecycleOwner(), new s0() { // from class: p30.b5
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.h.p3(this.a, iVarA2, (DisplayCard) obj);
                }
            });
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                t30.p pVar = new t30.p(activity);
                pVar.p(f0.d(activity, "payment_delete_sv_alert_title"));
                pVar.n(f0.d(activity, "payment_delete_sv_alert_message"));
                pVar.l(new Function0() { // from class: p30.c5
                    public final Object invoke() {
                        return com.disney.wdpro.paymentsui.fragments.h.q3(this.a);
                    }
                });
                pVar.j(new Function0() { // from class: p30.d5
                    public final Object invoke() {
                        return com.disney.wdpro.paymentsui.fragments.h.r3(this.a);
                    }
                });
                t30.p.f(pVar, false, 1, null);
                P2(pVar);
            }
            if (D2().S0()) {
                iVarA2.svSaveCardToProfile.setText(f0.f(this, "payment_replace_existing_drrc"));
            }
            TextView textView = iVarA2.svSaveCardToProfileHint;
            String strC = eVar.C();
            if (strC == null) {
                strC = f0.f(this, "payment_save_card_info");
            }
            textView.setText(strC);
            textView.setVisibility(0);
            TextView textView2 = iVarA2.svSaveCardToProfileDisclaimer;
            String strA = eVar.A();
            if (strA == null) {
                strA = "";
            }
            textView2.setText(strA);
            textView2.setVisibility(0);
            if (eVar.x().u()) {
                iVarA2.saveToProfileLayout.setVisibility(0);
                if (eVar.x().r() == 0) {
                    iVarA2.saveToProfileLayout.setVisibility(8);
                } else {
                    LinearLayout linearLayout = iVarA2.saveToProfileLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout, "saveToProfileLayout");
                    t30.u.e(linearLayout, true, false, 2, null);
                    iVarA2.walletLimitPrompt.setVisibility(8);
                }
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
        final np.i iVar = this.currentView;
        if (iVar != null) {
            v30.f fVar = this.viewModel;
            v30.f fVar2 = null;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                fVar = null;
            }
            fVar.U().observe(getViewLifecycleOwner(), new s0() { // from class: p30.a5
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.h.s3(this.a, (Boolean) obj);
                }
            });
            v30.f fVar3 = this.viewModel;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                fVar2 = fVar3;
            }
            String strT = fVar2.T();
            if (strT != null) {
                iVar.svSecurityCodeField.setText(strT);
            }
            iVar.svCardNumberField.h(new View.OnFocusChangeListener() { // from class: p30.e5
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.h.t3(this.a, iVar, view2, z);
                }
            });
            iVar.svSecurityCodeField.h(new View.OnFocusChangeListener() { // from class: p30.f5
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.h.u3(iVar, this, view2, z);
                }
            });
            EditText editText = iVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            w.a(editText, new Function1() { // from class: p30.g5
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.h.v3(this.a, (String) obj);
                }
            });
            iVar.svNicknameField.setVisibility(8);
        }
    }

    public final void w3() {
        v30.f fVar = this.viewModel;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fVar = null;
        }
        fVar.e0();
    }
}
