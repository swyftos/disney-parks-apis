package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import h4.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import pm.d;
import pm.e;
import pm.j;
import pm.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0004¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\nJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020#¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\nJ\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001bH\u0014¢\u0006\u0004\b)\u0010\u001eJ\u000f\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020#H\u0016¢\u0006\u0004\b,\u0010%J\u000f\u0010-\u001a\u00020#H\u0016¢\u0006\u0004\b-\u0010%J\u0015\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020#¢\u0006\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010+\"\u0004\b;\u0010<R\u0016\u0010.\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010=R\"\u0010?\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b@\u0010+\"\u0004\bA\u0010<R\"\u0010B\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bB\u00109\u001a\u0004\bC\u0010+\"\u0004\bD\u0010<R\"\u0010E\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u00109\u001a\u0004\bF\u0010+\"\u0004\bG\u0010<R\"\u0010H\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bH\u0010J\"\u0004\bK\u0010\u001eR\"\u0010M\u001a\u00020L8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010IR\"\u0010T\u001a\u00020#8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bT\u0010=\u001a\u0004\bU\u0010%\"\u0004\bV\u00100R \u0010X\u001a\b\u0012\u0004\u0012\u00020\u001f0W8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\"\u0010\\\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010=\u001a\u0004\b]\u0010%\"\u0004\b^\u00100R\u0016\u0010_\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010IR\"\u0010`\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010I\u001a\u0004\ba\u0010J\"\u0004\bb\u0010\u001eR\u0016\u0010c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u00109R\u0016\u0010d\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u00109R\u0016\u0010e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010IR(\u0010g\u001a\b\u0012\u0004\u0012\u00020f0W8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010Y\u001a\u0004\bh\u0010[\"\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010IR\u0014\u0010l\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u00109R\u0014\u0010m\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u00109R\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006q"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "m", "()V", "r", "q", "k", "(Landroid/util/AttributeSet;)V", "n", "Landroid/view/View;", "child", "", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "l", "t", "j", "", "showLabel", "p", "(Z)V", "Lcom/disney/wdpro/support/input/validation/a;", "v", "e", "(Lcom/disney/wdpro/support/input/validation/a;)V", "", "h", "()Ljava/lang/String;", "i", "o", "enable", "s", "getInputType", "()I", "getAccessibilityLabel", "g", "labelText", "setLabelText", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "labelTextView", "Landroid/widget/TextView;", "getLabelTextView", "()Landroid/widget/TextView;", "setLabelTextView", "(Landroid/widget/TextView;)V", "labelErrorColor", "I", "getLabelErrorColor", "setLabelErrorColor", "(I)V", "Ljava/lang/String;", "childHint", "labelColor", "getLabelColor", "setLabelColor", "labelFont", "getLabelFont", "setLabelFont", "labelBottomMargin", "getLabelBottomMargin", "setLabelBottomMargin", "isRequired", "Z", "()Z", "setRequired", "Landroid/widget/EditText;", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "setEditText", "(Landroid/widget/EditText;)V", "errorShown", "errorMessage", "getErrorMessage", "setErrorMessage", "", "validators", "Ljava/util/List;", "getValidators", "()Ljava/util/List;", "errorText", "getErrorText", "setErrorText", "valid", "dirty", "getDirty$dpay_ui_release", "setDirty$dpay_ui_release", "childColor", "childHintColor", "showErrorIcon", "Landroid/view/View$OnFocusChangeListener;", "onFocusChangeListeners", "getOnFocusChangeListeners", "setOnFocusChangeListeners", "(Ljava/util/List;)V", "collapseLabel", "numberPassword", "textPassword", "Landroid/text/TextWatcher;", "textWatcher", "Landroid/text/TextWatcher;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractFloatLabelInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractFloatLabelInput.kt\ncom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,339:1\n1869#2,2:340\n*S KotlinDebug\n*F\n+ 1 AbstractFloatLabelInput.kt\ncom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput\n*L\n121#1:340,2\n*E\n"})
public class AbstractFloatLabelInput extends LinearLayout {
    private int childColor;
    private String childHint;
    private int childHintColor;
    private boolean collapseLabel;
    private boolean dirty;
    protected EditText editText;
    protected String errorMessage;
    private boolean errorShown;
    private String errorText;
    private boolean isRequired;
    private int labelBottomMargin;
    private int labelColor;
    private int labelErrorColor;
    private int labelFont;
    private String labelText;
    protected TextView labelTextView;
    private final int numberPassword;
    private List<View.OnFocusChangeListener> onFocusChangeListeners;
    private boolean showErrorIcon;
    private final int textPassword;
    private final TextWatcher textWatcher;
    private boolean valid;
    private final List<com.disney.wdpro.support.input.validation.a> validators;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput$a", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityEvent;", "event", "", "onPopulateAccessibilityEvent", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends View.AccessibilityDelegate {
        a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(event, "event");
            super.onPopulateAccessibilityEvent(host, event);
            if (event.getEventType() == 1) {
                AbstractFloatLabelInput.this.s(true);
            }
            host.setContentDescription(AbstractFloatLabelInput.this.h());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFloatLabelInput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.labelFont = e.inspire_roman;
        this.labelBottomMargin = 6;
        this.validators = new ArrayList();
        this.errorText = "";
        this.valid = true;
        this.showErrorIcon = true;
        this.onFocusChangeListeners = new ArrayList();
        this.numberPassword = 18;
        this.textPassword = 129;
        this.textWatcher = new b(this);
        k(attributeSet);
        n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(AbstractFloatLabelInput abstractFloatLabelInput, View view, boolean z) {
        Iterator<T> it = abstractFloatLabelInput.onFocusChangeListeners.iterator();
        while (it.hasNext()) {
            ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z);
        }
        if (z) {
            abstractFloatLabelInput.dirty = true;
        } else {
            abstractFloatLabelInput.j();
            abstractFloatLabelInput.dirty = false;
        }
        abstractFloatLabelInput.s(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        if (getLabelTextView().isShown()) {
            this.errorShown = false;
            getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), j70.a.txt_go_down));
            getLabelTextView().setVisibility(this.collapseLabel ? 8 : 4);
            String str = this.childHint;
            if (str != null) {
                getEditText().setHint(str);
            }
        }
    }

    private final void q() {
        if (this.errorShown && Intrinsics.areEqual(getLabelTextView().getText(), this.errorText)) {
            return;
        }
        getLabelTextView().setText(this.errorText);
        if (this.showErrorIcon) {
            getLabelTextView().setCompoundDrawablesWithIntrinsicBounds(d.error_icon, 0, 0, 0);
            getLabelTextView().setCompoundDrawablePadding(getResources().getDimensionPixelOffset(pm.c.margin_2));
        }
        getLabelTextView().setTextColor(this.labelErrorColor);
        getEditText().setTextColor(this.labelErrorColor);
        getEditText().setHintTextColor(this.labelErrorColor);
        this.errorShown = true;
        getLabelTextView().setVisibility(0);
        getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), j70.a.txt_go_up));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        if (!getLabelTextView().isShown() || this.errorShown) {
            TextView labelTextView = getLabelTextView();
            String str = this.labelText;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("labelText");
                str = null;
            }
            labelTextView.setText(str);
            getLabelTextView().setTextColor(this.labelColor);
            getEditText().setTextColor(this.childColor);
            getEditText().setHintTextColor(this.childHintColor);
            getLabelTextView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.errorShown = false;
            getLabelTextView().setVisibility(0);
            getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), j70.a.txt_go_up));
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        String string;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        super.addView(child, index, params);
        if (child instanceof EditText) {
            EditText editText = (EditText) child;
            String str = null;
            if (editText.getHint() != null) {
                string = editText.getHint().toString();
            } else {
                string = this.labelText;
                if (string == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("labelText");
                    string = null;
                }
            }
            this.childHint = string;
            TextView labelTextView = getLabelTextView();
            String str2 = this.labelText;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("labelText");
            } else {
                str = str2;
            }
            labelTextView.setText(str);
            setEditText(editText);
            getEditText().addTextChangedListener(this.textWatcher);
            getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.input.a
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AbstractFloatLabelInput.f(this.a, view, z);
                }
            });
            this.childColor = getEditText().getCurrentTextColor();
            this.childHintColor = getEditText().getCurrentHintTextColor();
            o();
        }
    }

    public final void e(com.disney.wdpro.support.input.validation.a v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.validators.add(v);
    }

    public String g() {
        return getEditText().getText().toString();
    }

    public String getAccessibilityLabel() {
        String str;
        Editable text = getEditText().getText();
        if ((text == null || text.length() == 0) && (str = this.childHint) != null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        String str2 = this.labelText;
        if (str2 != null) {
            return str2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("labelText");
        return null;
    }

    /* JADX INFO: renamed from: getDirty$dpay_ui_release, reason: from getter */
    public final boolean getDirty() {
        return this.dirty;
    }

    protected final EditText getEditText() {
        EditText editText = this.editText;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editText");
        return null;
    }

    protected final String getErrorMessage() {
        String str = this.errorMessage;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorMessage");
        return null;
    }

    protected final String getErrorText() {
        return this.errorText;
    }

    public int getInputType() {
        return j.accessibility_float_label_text_field;
    }

    protected final int getLabelBottomMargin() {
        return this.labelBottomMargin;
    }

    protected final int getLabelColor() {
        return this.labelColor;
    }

    protected final int getLabelErrorColor() {
        return this.labelErrorColor;
    }

    protected final int getLabelFont() {
        return this.labelFont;
    }

    protected final TextView getLabelTextView() {
        TextView textView = this.labelTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
        return null;
    }

    protected final List<View.OnFocusChangeListener> getOnFocusChangeListeners() {
        return this.onFocusChangeListeners;
    }

    protected final List<com.disney.wdpro.support.input.validation.a> getValidators() {
        return this.validators;
    }

    public final String h() {
        k70.d dVar = new k70.d(getContext());
        String strI = i();
        dVar.l(strI);
        dVar.j(j.accessibility_double_tap_to_activate);
        setContentDescription(dVar.toString());
        return strI;
    }

    public final String i() {
        k70.d dVar = new k70.d(getContext());
        dVar.j(getInputType());
        dVar.l(new Regex("\\*$").replace(getAccessibilityLabel(), " Required"));
        if (getEditText().getInputType() != this.numberPassword && getEditText().getInputType() != this.textPassword) {
            dVar.n(g());
        }
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void j() {
        if (this.dirty) {
            t();
            if (this.valid) {
                r();
            } else {
                q();
            }
        }
    }

    public final void k(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, l.AbstractFloatLabelInput);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.labelErrorColor = typedArrayObtainStyledAttributes.getColor(l.AbstractFloatLabelInput_labelErrorColor, androidx.core.content.a.getColor(getContext(), pm.b.payment_hyper_link));
            String string = typedArrayObtainStyledAttributes.getString(l.AbstractFloatLabelInput_labelText);
            String str = "";
            if (string == null) {
                string = "";
            }
            this.labelText = string;
            this.labelColor = typedArrayObtainStyledAttributes.getColor(l.AbstractFloatLabelInput_labelColor, androidx.core.content.a.getColor(getContext(), pm.b.payment_card_text));
            this.labelFont = typedArrayObtainStyledAttributes.getResourceId(l.AbstractFloatLabelInput_labelFont, this.labelFont);
            this.labelBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.AbstractFloatLabelInput_labelBottomMargin, 6);
            this.isRequired = typedArrayObtainStyledAttributes.getBoolean(l.AbstractFloatLabelInput_requiredField, false);
            String string2 = typedArrayObtainStyledAttributes.getString(l.AbstractFloatLabelInput_errorMessage);
            if (string2 != null) {
                str = string2;
            }
            setErrorMessage(str);
            this.showErrorIcon = typedArrayObtainStyledAttributes.getBoolean(l.AbstractFloatLabelInput_showErrorIcon, true);
            this.collapseLabel = typedArrayObtainStyledAttributes.getBoolean(l.AbstractFloatLabelInput_collapseLabel, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    protected final void l() {
        if (getEditText().getHint() != null) {
            getEditText().setHint("");
        }
    }

    public final void n() {
        setOrientation(1);
        setLabelTextView(new TextView(getContext()));
        getLabelTextView().setTextColor(this.labelColor);
        getLabelTextView().setTypeface(h.h(getContext(), this.labelFont));
        getLabelTextView().setTextSize(2, 12.0f);
        getLabelTextView().setSingleLine(true);
        getLabelTextView().setImportantForAccessibility(2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = this.labelBottomMargin;
        getLabelTextView().setLayoutParams(layoutParams);
        addView(getLabelTextView());
        getLabelTextView().setVisibility(this.collapseLabel ? 8 : 4);
    }

    public void o() {
        setImportantForAccessibility(1);
        getEditText().setImportantForAccessibility(2);
        getEditText().setAccessibilityDelegate(new a());
    }

    public final void p(boolean showLabel) {
        this.valid = true;
        if (showLabel) {
            r();
        } else {
            m();
        }
    }

    protected void s(boolean enable) {
        if (enable) {
            getEditText().setImportantForAccessibility(1);
            setImportantForAccessibility(2);
            getEditText().sendAccessibilityEvent(8);
        } else {
            getEditText().setImportantForAccessibility(2);
            setImportantForAccessibility(1);
            sendAccessibilityEvent(8);
        }
    }

    public final void setDirty$dpay_ui_release(boolean z) {
        this.dirty = z;
    }

    protected final void setEditText(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.editText = editText;
    }

    protected final void setErrorMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage = str;
    }

    protected final void setErrorText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorText = str;
    }

    protected final void setLabelBottomMargin(int i) {
        this.labelBottomMargin = i;
    }

    protected final void setLabelColor(int i) {
        this.labelColor = i;
    }

    protected final void setLabelErrorColor(int i) {
        this.labelErrorColor = i;
    }

    protected final void setLabelFont(int i) {
        this.labelFont = i;
    }

    public final void setLabelText(String labelText) {
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        this.labelText = labelText;
        getLabelTextView().setText(labelText);
    }

    protected final void setLabelTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.labelTextView = textView;
    }

    protected final void setOnFocusChangeListeners(List<View.OnFocusChangeListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onFocusChangeListeners = list;
    }

    protected final void setRequired(boolean z) {
        this.isRequired = z;
    }

    public final void t() {
        this.errorText = "";
        if (this.isRequired) {
            Editable text = getEditText().getText();
            Intrinsics.checkNotNull(text);
            if (StringsKt.isBlank(text)) {
                this.errorText = getErrorMessage();
                this.valid = false;
                return;
            }
        }
        for (com.disney.wdpro.support.input.validation.a aVar : this.validators) {
            if (!aVar.validate(getEditText().getText().toString())) {
                String errorMessage = aVar.getErrorMessage();
                Intrinsics.checkNotNullExpressionValue(errorMessage, "getErrorMessage(...)");
                this.errorText = errorMessage;
                this.valid = false;
                return;
            }
        }
        this.valid = true;
    }
}
