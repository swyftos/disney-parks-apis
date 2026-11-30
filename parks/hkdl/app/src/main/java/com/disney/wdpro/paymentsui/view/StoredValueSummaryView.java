package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import np.x;
import pm.l;
import r30.DisplayCard;
import t30.c0;
import t30.f0;
import t30.k;
import t30.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0002]a\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001dB\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0014J1\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010\u0014J\r\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u000e\u0010\u0014J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010\u0014J\u000f\u0010,\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u000f¢\u0006\u0004\b.\u0010\u0014J!\u00100\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010/\u001a\u00020\u001cH\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000f¢\u0006\u0004\b2\u0010\u0014J\r\u00103\u001a\u00020\u000f¢\u0006\u0004\b3\u0010\u0014J#\u00107\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u001c2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b7\u00108J\u001b\u00109\u001a\u00020\u000f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u00020\u000f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f05¢\u0006\u0004\b;\u0010:J\u001f\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010C\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DR\"\u0010E\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010FR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010`\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010\\R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006e"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView;", "Landroid/widget/LinearLayout;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/view/View$OnFocusChangeListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lnp/x;", "getBinding", "()Lnp/x;", "Landroid/view/View;", "v", "", "R", "(Landroid/view/View;)V", "r", "y", "()V", "z", "F", "E", "Lr30/b;", "card", "", "imageSrc", "", "isCvvRequired", "showApplied", "N", "(Lr30/b;Ljava/lang/String;ZZ)V", "Landroid/widget/CompoundButton;", "buttonView", "isChecked", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "Lg30/b;", "issuer", "I", "(Lg30/b;)V", "D", "u", "getDisplayCard", "()Lr30/b;", "Q", "hasFocus", "onFocusChange", "(Landroid/view/View;Z)V", "J", "K", "visible", "Lkotlin/Function0;", "listener", "B", "(ZLkotlin/jvm/functions/Function0;)V", "setAppliedAmountListener", "(Lkotlin/jvm/functions/Function0;)V", "setCvvListener", "show", "L", "(ZLr30/b;)V", "", "balanceToDisplay", "Landroid/widget/TextView;", "viewToUpdate", "A", "(DLandroid/widget/TextView;)V", "shouldFocusOnCVV", "Z", "getShouldFocusOnCVV", "()Z", "setShouldFocusOnCVV", "(Z)V", "amountEnabled", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$a;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$a;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$a;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$a;)V", "Lr30/b;", "cntxt", "Landroid/content/Context;", "binding", "Lnp/x;", "cvvFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "Landroid/text/TextWatcher;", "cvvWatcher", "Landroid/text/TextWatcher;", "com/disney/wdpro/paymentsui/view/g", "cvvValidator", "Lcom/disney/wdpro/paymentsui/view/g;", "appliedAmountWatcher", "com/disney/wdpro/paymentsui/view/e", "appliedAmountValidator", "Lcom/disney/wdpro/paymentsui/view/e;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nStoredValueSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueSummaryView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueSummaryView\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,564:1\n434#2:565\n507#2,5:566\n1#3:571\n*S KotlinDebug\n*F\n+ 1 StoredValueSummaryView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueSummaryView\n*L\n139#1:565\n139#1:566,5\n*E\n"})
public final class StoredValueSummaryView extends LinearLayout implements CompoundButton.OnCheckedChangeListener, View.OnFocusChangeListener {
    private boolean amountEnabled;
    private final e appliedAmountValidator;
    private final TextWatcher appliedAmountWatcher;
    private x binding;
    private DisplayCard card;
    private Context cntxt;
    private final View.OnFocusChangeListener cvvFocusChangeListener;
    private final g cvvValidator;
    private final TextWatcher cvvWatcher;
    private boolean shouldFocusOnCVV;
    public a summaryViewListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\n¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$a;", "", "Lr30/b;", "card", "", "zeroAmountExcepted", "", "e", "(Lr30/b;Z)V", "b", "(Lr30/b;)V", "a", "d", "c", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(DisplayCard card);

        void b(DisplayCard card);

        default void c(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        void d(DisplayCard card);

        void e(DisplayCard card, boolean zeroAmountExcepted);
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.b.values().length];
            try {
                iArr[g30.b.SV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueSummaryView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cvvFocusChangeListener = new View.OnFocusChangeListener() { // from class: u30.s
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                StoredValueSummaryView.t(this.a, view, z);
            }
        };
        this.cvvWatcher = new h(this);
        this.cvvValidator = new g(this);
        this.appliedAmountWatcher = new f(this);
        this.appliedAmountValidator = new e(this);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        this.cntxt = context;
        x xVarC = x.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(xVarC, "inflate(...)");
        this.binding = xVarC;
        x xVar = null;
        if (xVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVarC = null;
        }
        addView(xVarC.b());
        x xVar2 = this.binding;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar2 = null;
        }
        RelativeLayout relativeLayoutB = xVar2.b();
        if (relativeLayoutB != null) {
            relativeLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: u30.t
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return StoredValueSummaryView.l(this.a, context, view, motionEvent);
                }
            });
        }
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.appliedAmountInputTxt.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: u30.u
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return StoredValueSummaryView.m(this.a, textView, i, keyEvent);
            }
        });
        x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        xVar4.cvvInputTxt.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: u30.v
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return StoredValueSummaryView.n(this.a, textView, i, keyEvent);
            }
        });
        x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        xVar5.appliedAmountInputTxt.setImportantForAccessibility(4);
        x xVar6 = this.binding;
        if (xVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar6 = null;
        }
        xVar6.adjustStoredValueAmountButton.setText(f0.d(context, "payment_edit_card_amount"));
        x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar7 = null;
        }
        xVar7.declineErrorMessage.setText(f0.d(context, "payment_remove_sv_card_decline_label"));
        x xVar8 = this.binding;
        if (xVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar8 = null;
        }
        xVar8.appliedAmountErrorLabel.setText(f0.d(context, "payment_amount_error"));
        x xVar9 = this.binding;
        if (xVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar9 = null;
        }
        xVar9.cardSummaryDeleteButton.setContentDescription(f0.d(context, "payment_delete_button"));
        x xVar10 = this.binding;
        if (xVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar = xVar10;
        }
        xVar.appliedAmountInputTxt.setLabel(f0.d(context, "payment_details_value_applied"));
    }

    private final void A(double balanceToDisplay, TextView viewToUpdate) {
        String str;
        DisplayCard displayCard = this.card;
        g30.b issuer = displayCard != null ? displayCard.getIssuer() : null;
        if ((issuer == null ? -1 : b.$EnumSwitchMapping$0[issuer.ordinal()]) == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(k.c(balanceToDisplay, 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(k.c(balanceToDisplay, 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = "$" + str2;
        }
        viewToUpdate.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(Function0 function0, View view) {
        function0.invoke();
    }

    private final void L(boolean show, DisplayCard card) {
        TextView textView;
        g30.b issuer = card.getIssuer();
        g30.b bVar = g30.b.SV;
        x xVar = null;
        if (issuer == bVar) {
            String strH = t30.e.INSTANCE.H();
            if (strH == null) {
                Context context = getContext();
                strH = context != null ? f0.d(context, "payment_cvv_label") : null;
            }
            x xVar2 = this.binding;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar2 = null;
            }
            xVar2.cvvInputTxt.setHint(strH + "*");
        } else {
            String strV = t30.e.INSTANCE.v();
            if (strV == null) {
                Context context2 = getContext();
                strV = context2 != null ? f0.d(context2, "payment_ean_label") : null;
            }
            x xVar3 = this.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            xVar3.cvvInputTxt.setHint(strV + "*");
        }
        if (!show) {
            x xVar4 = this.binding;
            if (xVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar4 = null;
            }
            xVar4.cvvLayout.setVisibility(8);
            x xVar5 = this.binding;
            if (xVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar5 = null;
            }
            xVar5.cvvInputLabel.setVisibility(8);
            x xVar6 = this.binding;
            if (xVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar6;
            }
            xVar.cvvInputTxt.removeTextChangedListener(this.cvvWatcher);
            return;
        }
        x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar7 = null;
        }
        xVar7.cvvLayout.setVisibility(0);
        x xVar8 = this.binding;
        if (xVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar8 = null;
        }
        xVar8.cvvInputLabel.setVisibility(0);
        String strX = card.getDetails().x();
        if (strX == null || strX.length() == 0) {
            this.shouldFocusOnCVV = true;
            if (card.getIssuer() == bVar) {
                g gVar = this.cvvValidator;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                gVar.setErrorMessage(f0.d(context3, "payment_cvv_error"));
                x xVar9 = this.binding;
                if (xVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar9 = null;
                }
                textView = xVar9.cvvErrorMessage;
                Context context4 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView.setText(f0.d(context4, "payment_cvv_missing"));
            } else {
                g gVar2 = this.cvvValidator;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                gVar2.setErrorMessage(f0.d(context5, "payment_card_ean_error"));
                x xVar10 = this.binding;
                if (xVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar10 = null;
                }
                textView = xVar10.cvvErrorMessage;
                Context context6 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                textView.setText(f0.d(context6, "payment_card_ean_error"));
            }
            Intrinsics.checkNotNull(textView);
        } else {
            x xVar11 = this.binding;
            if (xVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar11 = null;
            }
            xVar11.cvvInputTxt.setText(card.getDetails().x());
            this.cvvValidator.validate(card.getDetails().x());
        }
        x xVar12 = this.binding;
        if (xVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar12 = null;
        }
        xVar12.cvvInputLabel.setOnClickListener(new View.OnClickListener() { // from class: u30.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StoredValueSummaryView.M(this.a, view);
            }
        });
        x xVar13 = this.binding;
        if (xVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar13 = null;
        }
        xVar13.cvvInputTxt.addTextChangedListener(this.cvvWatcher);
        x xVar14 = this.binding;
        if (xVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar = xVar14;
        }
        xVar.cvvInputTxt.setOnFocusChangeListener(this.cvvFocusChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(StoredValueSummaryView storedValueSummaryView, View view) {
        storedValueSummaryView.z();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void O(StoredValueSummaryView storedValueSummaryView, DisplayCard displayCard, String str, boolean z, boolean z2, int i, Object obj) throws NoWhenBranchMatchedException, IOException {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        storedValueSummaryView.N(displayCard, str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(Button button, StoredValueSummaryView storedValueSummaryView, View view) {
        button.setVisibility(8);
        storedValueSummaryView.v();
    }

    public static /* synthetic */ void S(StoredValueSummaryView storedValueSummaryView, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        storedValueSummaryView.R(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(StoredValueSummaryView storedValueSummaryView, Context context, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        Rect rect = new Rect();
        x xVar = storedValueSummaryView.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = xVar.appliedAmountInputTxt;
        if (dpayHyperionContentAwareTextField != null) {
            dpayHyperionContentAwareTextField.getGlobalVisibleRect(rect);
        }
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        storedValueSummaryView.r(view);
        if (context == null || !(view instanceof EditText)) {
            return true;
        }
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((EditText) view).getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(StoredValueSummaryView storedValueSummaryView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        s(storedValueSummaryView, null, 1, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(StoredValueSummaryView storedValueSummaryView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        S(storedValueSummaryView, null, 1, null);
        return false;
    }

    public static /* synthetic */ void s(StoredValueSummaryView storedValueSummaryView, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        storedValueSummaryView.r(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(StoredValueSummaryView storedValueSummaryView, View view, boolean z) {
        DisplayCard displayCard;
        if (z || (displayCard = storedValueSummaryView.card) == null) {
            return;
        }
        storedValueSummaryView.getSummaryViewListener().a(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(StoredValueSummaryView storedValueSummaryView, View view) {
        storedValueSummaryView.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(StoredValueSummaryView storedValueSummaryView) {
        x xVar = storedValueSummaryView.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        if (xVar.appliedAmountInputTxt.C()) {
            x xVar3 = storedValueSummaryView.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            DpayHyperionCheckBox dpayHyperionCheckBox = xVar3.giftCardSelectCardChkBx;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox, "giftCardSelectCardChkBx");
            u.f(dpayHyperionCheckBox, true, false, 2, null);
            x xVar4 = storedValueSummaryView.binding;
            if (xVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar2 = xVar4;
            }
            xVar2.appliedAmountErrorLabel.setVisibility(8);
            return;
        }
        x xVar5 = storedValueSummaryView.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        TextView textView = xVar5.appliedAmountErrorLabel;
        textView.setVisibility(0);
        textView.setText(storedValueSummaryView.appliedAmountValidator.getErrorMessage());
        x xVar6 = storedValueSummaryView.binding;
        if (xVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar6 = null;
        }
        DpayHyperionCheckBox dpayHyperionCheckBox2 = xVar6.giftCardSelectCardChkBx;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox2, "giftCardSelectCardChkBx");
        u.f(dpayHyperionCheckBox2, false, false, 2, null);
    }

    public final void B(boolean visible, final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cardSummaryDeleteButton.setVisibility(visible ? 0 : 8);
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.cardSummaryDeleteButton.setOnClickListener(new View.OnClickListener() { // from class: u30.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StoredValueSummaryView.C(listener, view);
            }
        });
    }

    public final void D() {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            displayCard.B(true);
        }
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cardSummaryDeleteButton.setVisibility(8);
        u();
        x xVar2 = this.binding;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar2 = null;
        }
        xVar2.appliedAmountInputTxt.setClickable(false);
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        LinearLayout linearLayout = xVar3.appliedAmountLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "appliedAmountLayout");
        u.e(linearLayout, true, false, 2, null);
    }

    public final void E() {
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountInputTxt.u();
    }

    public final void F() {
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cvvInputLabel.j();
    }

    public final void I(g30.b issuer) {
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.declineErrorLine.setVisibility(0);
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.declineErrorLayout.setVisibility(0);
        t30.e.INSTANCE.p();
    }

    public final void J() {
        com.disney.wdpro.payments.models.c details;
        String strR;
        DisplayCard displayCard = this.card;
        x xVar = null;
        if (displayCard != null && (details = displayCard.getDetails()) != null && (strR = details.r()) != null && !StringsKt.isBlank(strR)) {
            x xVar2 = this.binding;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar2 = null;
            }
            xVar2.giftCardTokenLabel.setText(strR);
        }
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.giftCardTokenLabel.setVisibility(0);
        x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar = xVar4;
        }
        xVar.rewardsCardTokenLabel.setVisibility(8);
    }

    public final void K() {
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        TextView textView = xVar.rewardsCardTokenLabel;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(f0.d(context, "payment_rewards_card"));
        textView.setVisibility(0);
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.giftCardTokenLabel.setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void N(DisplayCard card, String imageSrc, boolean isCvvRequired, boolean showApplied) throws NoWhenBranchMatchedException, IOException {
        String strD;
        String strD2;
        String strD3;
        Double dValueOf = Double.valueOf(0.0d);
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        this.card = card;
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        AppCompatImageView appCompatImageView = xVar.storedValueImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "storedValueImageHolder");
        AsyncTaskInstrumentation.execute(new c0(appCompatImageView), new String[]{imageSrc});
        xVar.storedValueTokenTxtView.setText(card.getDisplayNumber());
        TextView textView = xVar.storedValueTokenTxtView;
        String displayNumber = card.getDisplayNumber();
        StringBuilder sb = new StringBuilder();
        int length = displayNumber.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = displayNumber.charAt(i);
            if (cCharAt != '*') {
                sb.append(cCharAt);
            }
        }
        textView.setContentDescription(sb.toString());
        String str = "";
        if (showApplied) {
            if (!card.getWasRemoved()) {
                dValueOf = Double.valueOf(card.getAppliedAmount());
            }
            t30.e eVar = t30.e.INSTANCE;
            eVar.p();
            TextView textView2 = xVar.currentBalanceLabel;
            Context context = this.cntxt;
            if (context == null || (strD2 = f0.d(context, "payment_applied_value_hint")) == null) {
                strD2 = "";
            }
            textView2.setText(strD2);
            eVar.p();
            TextView textView3 = xVar.totalBalanceLabel;
            Context context2 = this.cntxt;
            if (context2 == null || (strD3 = f0.d(context2, "payment_current_balance")) == null) {
                strD3 = "";
            }
            textView3.setText(strD3);
            if (card.getDetails().k().booleanValue()) {
                x xVar2 = this.binding;
                if (xVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar2 = null;
                }
                xVar2.totalBalanceNumberField.setText("");
                x xVar3 = this.binding;
                if (xVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar3 = null;
                }
                xVar3.totalBalanceNumberFieldOverflow.setText("");
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(k.c(card.getBalance(), 2))}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                if (str2.length() <= 4) {
                    double balance = card.getBalance();
                    TextView textView4 = xVar.totalBalanceNumberField;
                    Intrinsics.checkNotNullExpressionValue(textView4, "totalBalanceNumberField");
                    A(balance, textView4);
                } else {
                    double balance2 = card.getBalance();
                    TextView textView5 = xVar.totalBalanceNumberFieldOverflow;
                    Intrinsics.checkNotNullExpressionValue(textView5, "totalBalanceNumberFieldOverflow");
                    A(balance2, textView5);
                }
            }
        } else {
            if (showApplied) {
                throw new NoWhenBranchMatchedException();
            }
            if (!card.getWasRemoved()) {
                dValueOf = Double.valueOf(card.getBalance());
            }
            t30.e.INSTANCE.p();
            TextView textView6 = xVar.currentBalanceLabel;
            Context context3 = this.cntxt;
            if (context3 != null && (strD = f0.d(context3, "payment_current_balance")) != null) {
                str = strD;
            }
            textView6.setText(str);
            xVar.totalBalanceLayout.setVisibility(8);
        }
        double dDoubleValue = dValueOf.doubleValue();
        x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        TextView textView7 = xVar4.currentBalanceNumberField;
        Intrinsics.checkNotNullExpressionValue(textView7, "currentBalanceNumberField");
        A(dDoubleValue, textView7);
        Editable text = xVar.appliedAmountInputTxt.getEditText().getText();
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(card.getAppliedAmount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        text.insert(0, str3);
        if (showApplied) {
            xVar.giftCardSelectCardChkBx.setChecked(!k.b(dValueOf));
            xVar.giftCardSelectCardChkBx.setOnCheckedChangeListener(this);
            if (xVar.giftCardSelectCardChkBx.g()) {
                final Button button = xVar.adjustStoredValueAmountButton;
                button.setOnClickListener(new View.OnClickListener() { // from class: u30.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        StoredValueSummaryView.P(button, this, view);
                    }
                });
                button.setVisibility(0);
                Intrinsics.checkNotNull(button);
            } else {
                xVar.adjustStoredValueAmountButton.setVisibility(8);
            }
        } else {
            xVar.giftCardSelectCardChkBx.setVisibility(8);
        }
        if (xVar.giftCardSelectCardChkBx.g()) {
            L(isCvvRequired, card);
        }
    }

    public final void Q() {
        e eVar = this.appliedAmountValidator;
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        String text = xVar.appliedAmountInputTxt.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        String text2 = xVar3.appliedAmountInputTxt.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        eVar.validate(StringsKt.substring(text, StringsKt.getIndices(text2)));
        x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        Editable text3 = xVar4.appliedAmountInputTxt.getEditText().getText();
        x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar5;
        }
        int length = xVar2.appliedAmountInputTxt.getText().length();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        DisplayCard displayCard = this.card;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(displayCard != null ? displayCard.getAppliedAmount() : 0.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        text3.replace(0, length, str);
    }

    public final void R(View v) {
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cvvInputLabel.j();
        F();
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.cvvInputLabel.clearFocus();
        if (v != null) {
            v.clearFocus();
        }
    }

    public final x getBinding() {
        x xVar = this.binding;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    public final boolean getShouldFocusOnCVV() {
        return this.shouldFocusOnCVV;
    }

    public final a getSummaryViewListener() {
        a aVar = this.summaryViewListener;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        Button button;
        Button button2;
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            x xVar = null;
            if (isChecked) {
                x xVar2 = this.binding;
                if (xVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    xVar = xVar2;
                }
                if (xVar != null && (button = xVar.adjustStoredValueAmountButton) != null) {
                    button.setVisibility(8);
                }
                displayCard.t(displayCard.getOriginalAmountOnCard());
            } else {
                x xVar3 = this.binding;
                if (xVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar3 = null;
                }
                if (xVar3 != null && (button2 = xVar3.adjustStoredValueAmountButton) != null) {
                    button2.setVisibility(8);
                }
                if (!k.b(Double.valueOf(displayCard.getAppliedAmount()))) {
                    x xVar4 = this.binding;
                    if (xVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        xVar = xVar4;
                    }
                    if (xVar.appliedAmountInputTxt.C()) {
                        displayCard.x(displayCard.getAppliedAmount());
                    }
                }
                displayCard.t(0.0d);
            }
            displayCard.C(!isChecked);
            displayCard.u(isChecked);
            getSummaryViewListener().e(displayCard, true);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v, boolean hasFocus) {
        DisplayCard displayCard;
        if (hasFocus || (displayCard = this.card) == null) {
            return;
        }
        displayCard.s(false);
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        if (!xVar.appliedAmountInputTxt.C()) {
            displayCard.t(displayCard.getOriginalAmountOnCard());
        } else {
            u();
            getSummaryViewListener().e(displayCard, false);
        }
    }

    public final void r(View v) {
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountInputTxt.u();
        if (this.amountEnabled) {
            x xVar3 = this.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            if (xVar3.appliedAmountInputTxt.C()) {
                x xVar4 = this.binding;
                if (xVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar4 = null;
                }
                xVar4.giftCardSelectCardChkBx.setChecked(true);
                E();
                x xVar5 = this.binding;
                if (xVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    xVar2 = xVar5;
                }
                xVar2.appliedAmountInputTxt.clearFocus();
                u();
                if (v != null) {
                    v.clearFocus();
                }
            }
        }
    }

    public final void setAppliedAmountListener(final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setOnClickListener(new View.OnClickListener() { // from class: u30.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StoredValueSummaryView.G(listener, view);
            }
        });
    }

    public final void setCvvListener(final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setOnClickListener(new View.OnClickListener() { // from class: u30.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StoredValueSummaryView.H(listener, view);
            }
        });
    }

    public final void setShouldFocusOnCVV(boolean z) {
        this.shouldFocusOnCVV = z;
    }

    public final void setSummaryViewListener(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.summaryViewListener = aVar;
    }

    public final void u() {
        this.amountEnabled = false;
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setVisibility(8);
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.appliedAmountInputTxt.getEditText().removeTextChangedListener(this.appliedAmountWatcher);
        x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        xVar4.appliedAmountInputTxt.setOnFocusChangeListener(null);
        x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        if (xVar5.giftCardSelectCardChkBx.g()) {
            x xVar6 = this.binding;
            if (xVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar2 = xVar6;
            }
            xVar2.adjustStoredValueAmountButton.setVisibility(0);
            return;
        }
        x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar7;
        }
        xVar2.adjustStoredValueAmountButton.setVisibility(8);
    }

    public final void v() {
        this.amountEnabled = true;
        x xVar = this.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setVisibility(0);
        x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.appliedAmountInputTxt.setOnClickListener(new View.OnClickListener() { // from class: u30.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StoredValueSummaryView.w(this.a, view);
            }
        });
        x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        xVar4.appliedAmountInputTxt.getEditText().addTextChangedListener(this.appliedAmountWatcher);
        x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        xVar5.appliedAmountInputTxt.getEditText().setInputType(3);
        x xVar6 = this.binding;
        if (xVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar6 = null;
        }
        xVar6.appliedAmountInputTxt.i(this.appliedAmountValidator);
        x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar7 = null;
        }
        xVar7.appliedAmountInputTxt.getEditText().setOnFocusChangeListener(this);
        x xVar8 = this.binding;
        if (xVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar8;
        }
        xVar2.appliedAmountInputTxt.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: u30.o
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
            public final void a() {
                StoredValueSummaryView.x(this.a);
            }
        });
        y();
    }

    public final void y() {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            displayCard.C(false);
        }
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountInputTxt.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    public final void z() {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            displayCard.C(false);
        }
        DisplayCard displayCard2 = this.card;
        if (displayCard2 != null) {
            displayCard2.A(true);
        }
        x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cvvInputTxt.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }
}
