package p30;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001d\b&\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0019\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010+J%\u0010/\u001a\u00020\f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130,2\u0006\u0010.\u001a\u00020\u000fH\u0004¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\f2\u0006\u00102\u001a\u000201H\u0004¢\u0006\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010IR\"\u0010K\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010I\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\u001cR.\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0T8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010[R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\\R$\u0010]\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010IR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u0004\u0018\u0001058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010p¨\u0006q"}, d2 = {"Lp30/z5;", "Lcom/disney/wdpro/commons/f;", "", "displaySecCode", "Lg30/a;", "displayCardType", "Ljava/lang/Class;", "Ls30/a;", "analyticsServiceClass", "<init>", "(Ljava/lang/Boolean;Lg30/a;Ljava/lang/Class;)V", "analyticsService", "", "T2", "(Ljava/lang/Class;)V", "", "pan", "U2", "(Ljava/lang/String;)V", "Lr30/b;", "card", "V2", "(Lr30/b;)V", "S2", "()V", "N2", "displaySVSecCode", "R2", "(Ljava/lang/Boolean;)V", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "cards", "imageSrc", "F2", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionContentAwareTextField;", "input", "x2", "(Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionContentAwareTextField;)V", "Lnp/i;", "_binding", "Lnp/i;", "Lv30/c;", "payViewModel", "Lv30/c;", "D2", "()Lv30/c;", "Q2", "(Lv30/c;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "keyDel", "Z", "removingSpace", "Ljava/lang/Boolean;", "Lt30/p;", "deleteWarning", "Lt30/p;", "B2", "()Lt30/p;", "P2", "(Lt30/p;)V", "C2", "()Ljava/lang/Boolean;", "setDisplaySecCode", "", "analyticsContextMap", "Ljava/util/Map;", "z2", "()Ljava/util/Map;", "setAnalyticsContextMap", "(Ljava/util/Map;)V", "Lg30/a;", "Ljava/lang/Class;", "aService", "Ls30/a;", "y2", "()Ls30/a;", "O2", "(Ls30/a;)V", "mBound", "p30/z5$a", "dpayAnalyticsConnection", "Lp30/z5$a;", "A2", "()Lnp/i;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "E2", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddEditSVCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditSVCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,346:1\n1#2:347\n1869#3,2:348\n55#4,4:350\n55#4,4:354\n*S KotlinDebug\n*F\n+ 1 AddEditSVCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment\n*L\n185#1:348,2\n252#1:350,4\n255#1:354,4\n*E\n"})
public abstract class z5 extends com.disney.wdpro.commons.f {
    private np.i _binding;
    private s30.a aService;
    private Map<String, String> analyticsContextMap;
    private Class<s30.a> analyticsService;
    protected t30.p deleteWarning;
    private g30.a displayCardType;
    private Boolean displaySVSecCode;
    private Boolean displaySecCode;
    private final a dpayAnalyticsConnection;
    private boolean keyDel;
    private Boolean mBound;
    protected v30.c payViewModel;
    private boolean removingSpace;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"p30/z5$a", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "arg0", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            z5.this.O2(((s30.a.BinderC0072a) service).getThis$0());
            z5.this.mBound = Boolean.TRUE;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            z5.this.mBound = Boolean.FALSE;
        }
    }

    public z5(Boolean bool, g30.a aVar, Class<s30.a> cls) {
        Intrinsics.checkNotNullParameter(aVar, "displayCardType");
        Boolean bool2 = Boolean.FALSE;
        this.displaySVSecCode = bool2;
        this.displaySecCode = bool;
        this.analyticsContextMap = new LinkedHashMap();
        this.displayCardType = aVar;
        this.analyticsService = cls;
        this.mBound = bool2;
        this.dpayAnalyticsConnection = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(z5 z5Var) {
        z5Var.S2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(np.i iVar) {
        iVar.storedValueInputErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(np.i iVar) {
        if (iVar.svSecurityCodeField.getVisibility() == 0) {
            iVar.storedValueSecCodeErrorLabel.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J2(np.i iVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        iVar.svCardNumberField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K2(np.i iVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        iVar.svSecurityCodeField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L2(z5 z5Var, View view, int i, KeyEvent keyEvent) {
        z5Var.keyDel = i == 67;
        z5Var.removingSpace = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M2(z5 z5Var, String str) {
        Intrinsics.checkNotNullParameter(str, "pan");
        z5Var.U2(str);
        return Unit.INSTANCE;
    }

    private final void N2() {
        np.i iVar = get_binding();
        if (iVar != null) {
            RelativeLayout relativeLayout = iVar.svNicknameInputLayout;
            int i = 0;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            TextView textView = iVar.storedValueNicknameErrorLabel;
            if (textView != null) {
                textView.setVisibility(8);
            }
            iVar.svNicknameField.o();
            iVar.svCardPostUsage.setVisibility(8);
            iVar.svCardNumberField.setVisibility(0);
            iVar.storedValueInputErrorLabel.setVisibility(0);
            iVar.storedValueSecCodeErrorLabel.setVisibility(8);
            iVar.svCardInputLayout.setVisibility(0);
            if (t30.e.INSTANCE.x().s()) {
                iVar.scanStoredValueCardButton.setVisibility(0);
            }
            Boolean bool = this.displaySVSecCode;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
                if (this.displaySVSecCode != null && !zBooleanValue) {
                    i = 8;
                }
                dpayHyperionContentAwareTextField.setVisibility(i);
            }
        }
    }

    private final void R2(Boolean displaySVSecCode) {
        this.displaySVSecCode = displaySVSecCode;
    }

    private final void S2() {
        B2().q();
    }

    private final void T2(Class<s30.a> analyticsService) {
        requireActivity().bindService(new Intent(requireContext(), analyticsService), this.dpayAnalyticsConnection, 1);
    }

    private final void U2(String pan) {
        np.i iVar = get_binding();
        if (iVar != null) {
            if (this.keyDel) {
                if (this.removingSpace) {
                    return;
                }
                if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
                    String strSubstring = pan.substring(0, pan.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    iVar.svCardNumberField.getEditText().setText(strSubstring);
                    iVar.svCardNumberField.getEditText().setSelection(strSubstring.length());
                }
                this.removingSpace = true;
                this.keyDel = false;
                return;
            }
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + " ";
                iVar.svCardNumberField.getEditText().setText(str);
                iVar.svCardNumberField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || !(pan.length() == 5 || pan.length() == 10 || pan.length() == 15)) {
                if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                    return;
                }
                String strD = t30.e.INSTANCE.d(pan);
                iVar.svCardNumberField.getEditText().setText(strD);
                iVar.svCardNumberField.getEditText().setSelection(strD.length());
                return;
            }
            String strSubstring2 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = pan.substring(pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + " " + strSubstring3;
            iVar.svCardNumberField.getEditText().setText(str2);
            iVar.svCardNumberField.getEditText().setSelection(str2.length());
        }
    }

    private final void V2(DisplayCard card) {
        np.i iVar = get_binding();
        if (iVar != null) {
            RelativeLayout relativeLayout = iVar.svNicknameInputLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            TextView textView = iVar.storedValueNicknameErrorLabel;
            if (textView != null) {
                textView.setVisibility(8);
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svCardNumberField;
            if (dpayHyperionContentAwareTextField != null) {
                dpayHyperionContentAwareTextField.setVisibility(8);
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = iVar.svSecurityCodeField;
            if (dpayHyperionContentAwareTextField2 != null) {
                dpayHyperionContentAwareTextField2.setVisibility(8);
            }
            iVar.storedValueInputErrorLabel.setVisibility(8);
            iVar.storedValueSecCodeErrorLabel.setVisibility(8);
            iVar.svCardInputLayout.setVisibility(8);
            iVar.scanStoredValueCardButton.setVisibility(8);
            if (card.getIssuer() != g30.b.GC) {
                LinearLayout linearLayout = iVar.svCardDisplayLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "svCardDisplayLayout");
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = linearLayout.getChildAt(i);
                    StoredValueSummaryView storedValueSummaryView = childAt instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt : null;
                    if (storedValueSummaryView != null) {
                        storedValueSummaryView.K();
                    }
                }
                return;
            }
            LinearLayout linearLayout2 = iVar.svCardDisplayLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "svCardDisplayLayout");
            int childCount2 = linearLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = linearLayout2.getChildAt(i2);
                StoredValueSummaryView storedValueSummaryView2 = childAt2 instanceof StoredValueSummaryView ? (StoredValueSummaryView) childAt2 : null;
                if (storedValueSummaryView2 != null) {
                    storedValueSummaryView2.J();
                }
            }
            TextView textView2 = iVar.svCardPostUsage;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: A2, reason: from getter */
    public final np.i get_binding() {
        return this._binding;
    }

    protected final t30.p B2() {
        t30.p pVar = this.deleteWarning;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
        return null;
    }

    /* JADX INFO: renamed from: C2, reason: from getter */
    protected final Boolean getDisplaySecCode() {
        return this.displaySecCode;
    }

    protected final v30.c D2() {
        v30.c cVar = this.payViewModel;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
        return null;
    }

    public final v30.d E2() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    protected final void F2(List<DisplayCard> cards, String imageSrc) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        np.i iVar = get_binding();
        if (iVar != null && (linearLayout2 = iVar.svCardDisplayLayout) != null) {
            linearLayout2.removeAllViews();
        }
        if (cards.isEmpty()) {
            N2();
            return;
        }
        DisplayCard displayCard = null;
        displayCard = null;
        boolean z = false;
        for (DisplayCard displayCard2 : cards) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            StoredValueSummaryView storedValueSummaryView = new StoredValueSummaryView(contextRequireContext, null);
            storedValueSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            storedValueSummaryView.N(displayCard2, imageSrc, false, false);
            np.i iVar2 = get_binding();
            if (iVar2 != null && (linearLayout = iVar2.svCardDisplayLayout) != null) {
                linearLayout.addView(storedValueSummaryView);
            }
            storedValueSummaryView.B(true, new Function0() { // from class: p30.y5
                public final Object invoke() {
                    return z5.G2(this.a);
                }
            });
            z = true;
        }
        if (!z) {
            N2();
            return;
        }
        if (displayCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstInList");
        } else {
            displayCard = displayCard2;
        }
        V2(displayCard);
    }

    public final void O2(s30.a aVar) {
        this.aService = aVar;
    }

    protected final void P2(t30.p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.deleteWarning = pVar;
    }

    protected final void Q2(v30.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.payViewModel = cVar;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        E2();
        Q2((v30.c) androidx.lifecycle.v1.c(this, (androidx.lifecycle.u1.c) null).a(v30.c.class));
        Class<s30.a> cls = this.analyticsService;
        if (cls != null) {
            T2(cls);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.i.c(inflater, container, false);
        np.i iVar = get_binding();
        RelativeLayout relativeLayoutB = iVar != null ? iVar.b() : null;
        R2(this.displaySecCode);
        final np.i iVar2 = get_binding();
        if (iVar2 != null) {
            iVar2.storedValueNicknameErrorLabel.setText(t30.f0.f(this, "payment_card_name_error"));
            iVar2.storedValueInputErrorLabel.setText(t30.f0.f(this, "payment_card_num_error"));
            iVar2.storedValueSecCodeErrorLabel.setText(t30.f0.f(this, "payment_card_sec_error"));
            iVar2.scanStoredValueCardButton.setText(t30.f0.f(this, "payment_scan_barcode_label"));
            iVar2.svSaveCardToProfile.setText(t30.f0.f(this, "payment_save_to_profile"));
            iVar2.svSaveCardToProfileHint.setText(t30.f0.f(this, "payment_save_card_info"));
            iVar2.walletLimitPrompt.setText(t30.f0.f(this, "payment_wallet_limit_error"));
            iVar2.svNicknameInputLayout.setContentDescription(t30.f0.f(this, "payment_sv_input_label_desc"));
            iVar2.svCardInputLayout.setContentDescription(t30.f0.f(this, "payment_sv_input_label_desc"));
            iVar2.svNicknameField.setLabel(t30.f0.f(this, "payment_sv_nickname_label"));
            iVar2.svNicknameField.setErrorMessage(t30.f0.f(this, "payment_sv_nickname_label"));
            iVar2.svCardNumberField.setLabel(t30.f0.f(this, "payment_sv_input_label"));
            iVar2.svCardNumberField.setErrorMessage(t30.f0.f(this, "payment_sv_input_label"));
            iVar2.svSecurityCodeField.setLabel(t30.f0.f(this, "payment_cvv_label"));
            iVar2.svSecurityCodeField.setErrorMessage(t30.f0.f(this, "payment_cvv_error"));
            iVar2.svCardNumberField.g(new InputFilter.LengthFilter(19));
            Boolean bool = this.displaySVSecCode;
            if (bool != null && !bool.booleanValue()) {
                iVar2.svSecurityCodeField.setVisibility(8);
            }
            iVar2.svCardNumberField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.s5
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    z5.H2(iVar2);
                }
            });
            iVar2.svSecurityCodeField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.t5
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    z5.I2(iVar2);
                }
            });
            EditText editText = iVar2.svSecurityCodeField.getEditText();
            editText.setTypeface(Typeface.DEFAULT);
            editText.setTransformationMethod(new PasswordTransformationMethod());
            editText.setInputType(2);
            if (this.displayCardType == g30.a.GIFT_CARD) {
                editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(8)});
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar2.svSecurityCodeField;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                dpayHyperionContentAwareTextField.setLabel(t30.f0.d(contextRequireContext, "payment_ean_label"));
                TextView textView = iVar2.storedValueSecCodeErrorLabel;
                t30.e.INSTANCE.p();
                textView.setText(t30.f0.f(this, "payment_card_ean_error"));
                return relativeLayoutB;
            }
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        return relativeLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        final np.i iVar = get_binding();
        if (iVar != null) {
            iVar.svCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.u5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return z5.J2(iVar, textView, i, keyEvent);
                }
            });
            iVar.svSecurityCodeField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.v5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return z5.K2(iVar, textView, i, keyEvent);
                }
            });
            iVar.svCardNumberField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: p30.w5
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return z5.L2(this.a, view2, i, keyEvent);
                }
            });
            EditText editText = iVar.svCardNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            t30.w.a(editText, new Function1() { // from class: p30.x5
                public final Object invoke(Object obj) {
                    return z5.M2(this.a, (String) obj);
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = iVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "svSecurityCodeField");
            x2(dpayHyperionContentAwareTextField);
        }
    }

    protected final void x2(DpayHyperionContentAwareTextField input) {
        String strF;
        Intrinsics.checkNotNullParameter(input, "input");
        boolean zB = input.B();
        input.setEmptyAllowed(true);
        input.r();
        input.u();
        input.setEmptyAllowed(zB);
        input.x();
        np.i iVar = get_binding();
        if (iVar != null) {
            iVar.storedValueInputErrorLabel.setText(t30.f0.f(this, "payment_card_num_error"));
            TextView textView = iVar.storedValueSecCodeErrorLabel;
            if (this.displayCardType == g30.a.REWARDS_CARD) {
                strF = t30.f0.f(this, "payment_card_sec_error");
            } else {
                t30.e.INSTANCE.p();
                strF = t30.f0.f(this, "payment_card_ean_error");
            }
            textView.setText(strF);
            iVar.storedValueSecCodeErrorLabel.setVisibility(8);
            iVar.storedValueInputErrorLabel.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final s30.a getAService() {
        return this.aService;
    }

    protected final Map<String, String> z2() {
        return this.analyticsContextMap;
    }
}
