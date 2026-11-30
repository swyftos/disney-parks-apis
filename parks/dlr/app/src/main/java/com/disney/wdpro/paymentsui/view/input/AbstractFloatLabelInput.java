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
import com.disney.wdpro.c;
import com.disney.wdpro.d;
import com.disney.wdpro.e;
import com.disney.wdpro.j;
import com.disney.wdpro.l;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0004¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eJ\u0015\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020-¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u0010\u000eJ\u0017\u00103\u001a\u00020\f2\u0006\u00102\u001a\u00020\u001dH\u0014¢\u0006\u0004\b3\u0010\"J\u000f\u00104\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020-H\u0016¢\u0006\u0004\b6\u0010/J\u000f\u00107\u001a\u00020-H\u0016¢\u0006\u0004\b7\u0010/J\u0015\u00109\u001a\u00020\f2\u0006\u00108\u001a\u00020-¢\u0006\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010B\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u00105\"\u0004\bE\u0010FR\u0016\u00108\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\"\u0010I\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010C\u001a\u0004\bJ\u00105\"\u0004\bK\u0010FR\"\u0010L\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bL\u0010C\u001a\u0004\bM\u00105\"\u0004\bN\u0010FR\"\u0010O\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bO\u0010C\u001a\u0004\bP\u00105\"\u0004\bQ\u0010FR\"\u0010R\u001a\u00020\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bR\u0010\u001f\"\u0004\bT\u0010\"R\"\u0010V\u001a\u00020U8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010SR\"\u0010]\u001a\u00020-8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b]\u0010G\u001a\u0004\b^\u0010/\"\u0004\b_\u0010:R \u0010a\u001a\b\u0012\u0004\u0012\u00020#0`8\u0004X\u0084\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\"\u0010e\u001a\u00020-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\be\u0010G\u001a\u0004\bf\u0010/\"\u0004\bg\u0010:R\u0016\u0010h\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010SR\"\u0010i\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010S\u001a\u0004\bj\u0010\u001f\"\u0004\bk\u0010\"R\u0016\u0010l\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010CR\u0016\u0010m\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010CR\u0016\u0010n\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010SR(\u0010o\u001a\b\u0012\u0004\u0012\u00020)0`8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bo\u0010b\u001a\u0004\bp\u0010d\"\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010SR\u0014\u0010t\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010CR\u0014\u0010u\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010CR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006y"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "hideLabel", "()V", "showLabel", "showErrorLabel", "getAttributes", "(Landroid/util/AttributeSet;)V", "initialize", "Landroid/view/View;", "child", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "hideChildHint", "validate", "", "isValid", "()Z", "displayValidationStatus", "resetLabel", "(Z)V", "Lcom/disney/wdpro/support/input/validation/a;", "v", "addValidatorToChild", "(Lcom/disney/wdpro/support/input/validation/a;)V", "removeValidator", "removeAllValidators", "Landroid/view/View$OnFocusChangeListener;", "onFocusChangeListener", "addOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "", "createContentDescription", "()Ljava/lang/String;", "createContentDescriptionForChild", "initializeAccessibility", "enable", "toggleAccessibilityOnFocus", "getInputType", "()I", "getAccessibilityLabel", "childContentDescription", "labelText", "setLabelText", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "labelTextView", "Landroid/widget/TextView;", "getLabelTextView", "()Landroid/widget/TextView;", "setLabelTextView", "(Landroid/widget/TextView;)V", "labelErrorColor", "I", "getLabelErrorColor", "setLabelErrorColor", "(I)V", "Ljava/lang/String;", "childHint", "labelColor", "getLabelColor", "setLabelColor", "labelFont", "getLabelFont", "setLabelFont", "labelBottomMargin", "getLabelBottomMargin", "setLabelBottomMargin", "isRequired", "Z", "setRequired", "Landroid/widget/EditText;", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "setEditText", "(Landroid/widget/EditText;)V", "errorShown", "errorMessage", "getErrorMessage", "setErrorMessage", "", "validators", "Ljava/util/List;", "getValidators", "()Ljava/util/List;", "errorText", "getErrorText", "setErrorText", "valid", "dirty", "getDirty$dpay_ui_release", "setDirty$dpay_ui_release", "childColor", "childHintColor", "showErrorIcon", "onFocusChangeListeners", "getOnFocusChangeListeners", "setOnFocusChangeListeners", "(Ljava/util/List;)V", "collapseLabel", "numberPassword", "textPassword", "Landroid/text/TextWatcher;", "textWatcher", "Landroid/text/TextWatcher;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractFloatLabelInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractFloatLabelInput.kt\ncom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,339:1\n1869#2,2:340\n*S KotlinDebug\n*F\n+ 1 AbstractFloatLabelInput.kt\ncom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput\n*L\n121#1:340,2\n*E\n"})
public class AbstractFloatLabelInput extends LinearLayout {
    private int childColor;

    @Nullable
    private String childHint;
    private int childHintColor;
    private boolean collapseLabel;
    private boolean dirty;
    protected EditText editText;
    protected String errorMessage;
    private boolean errorShown;

    @NotNull
    private String errorText;
    private boolean isRequired;
    private int labelBottomMargin;
    private int labelColor;
    private int labelErrorColor;
    private int labelFont;
    private String labelText;
    protected TextView labelTextView;
    private final int numberPassword;

    @NotNull
    private List<View.OnFocusChangeListener> onFocusChangeListeners;
    private boolean showErrorIcon;
    private final int textPassword;

    @NotNull
    private final TextWatcher textWatcher;
    private boolean valid;

    @NotNull
    private final List<com.disney.wdpro.support.input.validation.a> validators;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFloatLabelInput(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.labelFont = e.inspire_roman;
        this.labelBottomMargin = 6;
        this.validators = new ArrayList();
        this.errorText = "";
        this.valid = true;
        this.showErrorIcon = true;
        this.onFocusChangeListeners = new ArrayList();
        this.numberPassword = 18;
        this.textPassword = 129;
        this.textWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput$textWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable == null || StringsKt.isBlank(editable)) {
                    this.this$0.hideLabel();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
                Editable text = this.this$0.getEditText().getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    this.this$0.showLabel();
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (before == 0 && this.this$0.getDirty()) {
                    this.this$0.hideChildHint();
                }
                if (this.this$0.errorShown) {
                    this.this$0.resetLabel(true);
                }
            }
        };
        initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addView$lambda$0(AbstractFloatLabelInput abstractFloatLabelInput, View view, boolean z) {
        Iterator<T> it = abstractFloatLabelInput.onFocusChangeListeners.iterator();
        while (it.hasNext()) {
            ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z);
        }
        if (z) {
            abstractFloatLabelInput.dirty = true;
        } else {
            abstractFloatLabelInput.displayValidationStatus();
            abstractFloatLabelInput.dirty = false;
        }
        abstractFloatLabelInput.toggleAccessibilityOnFocus(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLabel() {
        if (getLabelTextView().isShown()) {
            this.errorShown = false;
            getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), h70.a.txt_go_down));
            getLabelTextView().setVisibility(this.collapseLabel ? 8 : 4);
            String str = this.childHint;
            if (str != null) {
                getEditText().setHint(str);
            }
        }
    }

    private final void showErrorLabel() {
        if (this.errorShown && Intrinsics.areEqual(getLabelTextView().getText(), this.errorText)) {
            return;
        }
        getLabelTextView().setText(this.errorText);
        if (this.showErrorIcon) {
            getLabelTextView().setCompoundDrawablesWithIntrinsicBounds(d.error_icon, 0, 0, 0);
            getLabelTextView().setCompoundDrawablePadding(getResources().getDimensionPixelOffset(c.margin_2));
        }
        getLabelTextView().setTextColor(this.labelErrorColor);
        getEditText().setTextColor(this.labelErrorColor);
        getEditText().setHintTextColor(this.labelErrorColor);
        this.errorShown = true;
        getLabelTextView().setVisibility(0);
        getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), h70.a.txt_go_up));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLabel() {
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
            getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), h70.a.txt_go_up));
        }
    }

    public final void addOnFocusChangeListener(@NotNull View.OnFocusChangeListener onFocusChangeListener) {
        Intrinsics.checkNotNullParameter(onFocusChangeListener, "onFocusChangeListener");
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    public final void addValidatorToChild(@NotNull com.disney.wdpro.support.input.validation.a v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.validators.add(v);
    }

    @Override // android.view.ViewGroup
    public void addView(@NotNull View child, int index, @NotNull ViewGroup.LayoutParams params) {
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
                    AbstractFloatLabelInput.addView$lambda$0(this.a, view, z);
                }
            });
            this.childColor = getEditText().getCurrentTextColor();
            this.childHintColor = getEditText().getCurrentHintTextColor();
            initializeAccessibility();
        }
    }

    @NotNull
    public String childContentDescription() {
        return getEditText().getText().toString();
    }

    @NotNull
    public final String createContentDescription() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        String strCreateContentDescriptionForChild = createContentDescriptionForChild();
        dVar.m(strCreateContentDescriptionForChild);
        dVar.k(j.accessibility_double_tap_to_activate);
        setContentDescription(dVar.toString());
        return strCreateContentDescriptionForChild;
    }

    @NotNull
    public final String createContentDescriptionForChild() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.k(getInputType());
        dVar.m(new Regex("\\*$").replace(getAccessibilityLabel(), " Required"));
        if (getEditText().getInputType() != this.numberPassword && getEditText().getInputType() != this.textPassword) {
            dVar.o(childContentDescription());
        }
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void displayValidationStatus() {
        if (this.dirty) {
            validate();
            if (this.valid) {
                showLabel();
            } else {
                showErrorLabel();
            }
        }
    }

    @NotNull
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

    public final void getAttributes(@NotNull AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, l.AbstractFloatLabelInput);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.labelErrorColor = typedArrayObtainStyledAttributes.getColor(l.AbstractFloatLabelInput_labelErrorColor, androidx.core.content.a.getColor(getContext(), com.disney.wdpro.b.payment_hyper_link));
            String string = typedArrayObtainStyledAttributes.getString(l.AbstractFloatLabelInput_labelText);
            String str = "";
            if (string == null) {
                string = "";
            }
            this.labelText = string;
            this.labelColor = typedArrayObtainStyledAttributes.getColor(l.AbstractFloatLabelInput_labelColor, androidx.core.content.a.getColor(getContext(), com.disney.wdpro.b.payment_card_text));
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

    /* JADX INFO: renamed from: getDirty$dpay_ui_release, reason: from getter */
    public final boolean getDirty() {
        return this.dirty;
    }

    @NotNull
    protected final EditText getEditText() {
        EditText editText = this.editText;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editText");
        return null;
    }

    @NotNull
    protected final String getErrorMessage() {
        String str = this.errorMessage;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorMessage");
        return null;
    }

    @NotNull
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

    @NotNull
    protected final TextView getLabelTextView() {
        TextView textView = this.labelTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
        return null;
    }

    @NotNull
    protected final List<View.OnFocusChangeListener> getOnFocusChangeListeners() {
        return this.onFocusChangeListeners;
    }

    @NotNull
    protected final List<com.disney.wdpro.support.input.validation.a> getValidators() {
        return this.validators;
    }

    protected final void hideChildHint() {
        if (getEditText().getHint() != null) {
            getEditText().setHint("");
        }
    }

    public final void initialize() {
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

    public void initializeAccessibility() {
        setImportantForAccessibility(1);
        getEditText().setImportantForAccessibility(2);
        getEditText().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput.initializeAccessibility.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, ExperienceConstants.HOST);
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                if (event.getEventType() == 1) {
                    AbstractFloatLabelInput.this.toggleAccessibilityOnFocus(true);
                }
                host.setContentDescription(AbstractFloatLabelInput.this.createContentDescription());
            }
        });
    }

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    protected final boolean getIsRequired() {
        return this.isRequired;
    }

    /* JADX INFO: renamed from: isValid, reason: from getter */
    public final boolean getValid() {
        return this.valid;
    }

    public final void removeAllValidators() {
        this.validators.clear();
    }

    public final void removeValidator(@NotNull com.disney.wdpro.support.input.validation.a v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.validators.remove(v);
    }

    public final void resetLabel(boolean showLabel) {
        this.valid = true;
        if (showLabel) {
            showLabel();
        } else {
            hideLabel();
        }
    }

    public final void setDirty$dpay_ui_release(boolean z) {
        this.dirty = z;
    }

    protected final void setEditText(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.editText = editText;
    }

    protected final void setErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage = str;
    }

    protected final void setErrorText(@NotNull String str) {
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

    public final void setLabelText(@NotNull String labelText) {
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        this.labelText = labelText;
        getLabelTextView().setText(labelText);
    }

    protected final void setLabelTextView(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.labelTextView = textView;
    }

    protected final void setOnFocusChangeListeners(@NotNull List<View.OnFocusChangeListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onFocusChangeListeners = list;
    }

    protected final void setRequired(boolean z) {
        this.isRequired = z;
    }

    protected void toggleAccessibilityOnFocus(boolean enable) {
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

    public final void validate() {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFloatLabelInput(@NotNull Context context, @NotNull AttributeSet attributeSet) {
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
        this.textWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput$textWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable == null || StringsKt.isBlank(editable)) {
                    this.this$0.hideLabel();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
                Editable text = this.this$0.getEditText().getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    this.this$0.showLabel();
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (before == 0 && this.this$0.getDirty()) {
                    this.this$0.hideChildHint();
                }
                if (this.this$0.errorShown) {
                    this.this$0.resetLabel(true);
                }
            }
        };
        getAttributes(attributeSet);
        initialize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFloatLabelInput(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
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
        this.textWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput$textWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable == null || StringsKt.isBlank(editable)) {
                    this.this$0.hideLabel();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
                Editable text = this.this$0.getEditText().getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() == 0) {
                    this.this$0.showLabel();
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (before == 0 && this.this$0.getDirty()) {
                    this.this$0.hideChildHint();
                }
                if (this.this$0.errorShown) {
                    this.this$0.resetLabel(true);
                }
            }
        };
        getAttributes(attributeSet);
        initialize();
    }
}
