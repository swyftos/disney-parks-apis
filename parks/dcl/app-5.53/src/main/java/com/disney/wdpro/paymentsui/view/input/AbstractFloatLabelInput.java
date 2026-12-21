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
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AbstractFloatLabelInput.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0004¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\nJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020'¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\nJ\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001bH\u0014¢\u0006\u0004\b-\u0010\u001dJ\u000f\u0010.\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020'H\u0016¢\u0006\u0004\b0\u0010)J\u000f\u00101\u001a\u00020'H\u0016¢\u0006\u0004\b1\u0010)J\u0015\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020'¢\u0006\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010<\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010/\"\u0004\b?\u0010@R\u0016\u00102\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\"\u0010C\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010/\"\u0004\bE\u0010@R\"\u0010F\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bF\u0010=\u001a\u0004\bG\u0010/\"\u0004\bH\u0010@R\"\u0010I\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010/\"\u0004\bK\u0010@R\"\u0010L\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bL\u0010N\"\u0004\bO\u0010\u001dR\"\u0010Q\u001a\u00020P8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010MR\"\u0010X\u001a\u00020'8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bX\u0010A\u001a\u0004\bY\u0010)\"\u0004\bZ\u00104R \u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001e0[8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\"\u0010`\u001a\u00020'8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b`\u0010A\u001a\u0004\ba\u0010)\"\u0004\bb\u00104R\u0016\u0010c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010MR\"\u0010d\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bd\u0010M\u001a\u0004\be\u0010N\"\u0004\bf\u0010\u001dR\u0016\u0010g\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010=R\u0016\u0010h\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010=R\u0016\u0010i\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010MR(\u0010j\u001a\b\u0012\u0004\u0012\u00020#0[8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bj\u0010]\u001a\u0004\bk\u0010_\"\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010MR\u0014\u0010o\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bo\u0010=R\u0014\u0010p\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\bp\u0010=R\u0014\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s¨\u0006t"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "hideLabel", "()V", "showLabel", "showErrorLabel", "getAttributes", "(Landroid/util/AttributeSet;)V", "initialize", "Landroid/view/View;", "child", "", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "hideChildHint", "validate", "displayValidationStatus", "", "resetLabel", "(Z)V", "Lcom/disney/wdpro/support/input/validation/AbstractValidator;", "v", "addValidatorToChild", "(Lcom/disney/wdpro/support/input/validation/AbstractValidator;)V", "removeAllValidators", "Landroid/view/View$OnFocusChangeListener;", "onFocusChangeListener", "addOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "", "createContentDescription", "()Ljava/lang/String;", "createContentDescriptionForChild", "initializeAccessibility", "enable", "toggleAccessibilityOnFocus", "getInputType", "()I", "getAccessibilityLabel", "childContentDescription", "labelText", "setLabelText", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "labelTextView", "Landroid/widget/TextView;", "getLabelTextView", "()Landroid/widget/TextView;", "setLabelTextView", "(Landroid/widget/TextView;)V", "labelErrorColor", "I", "getLabelErrorColor", "setLabelErrorColor", "(I)V", "Ljava/lang/String;", "childHint", "labelColor", "getLabelColor", "setLabelColor", "labelFont", "getLabelFont", "setLabelFont", "labelBottomMargin", "getLabelBottomMargin", "setLabelBottomMargin", "isRequired", "Z", "()Z", "setRequired", "Landroid/widget/EditText;", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "setEditText", "(Landroid/widget/EditText;)V", "errorShown", "errorMessage", "getErrorMessage", "setErrorMessage", "", "validators", "Ljava/util/List;", "getValidators", "()Ljava/util/List;", "errorText", "getErrorText", "setErrorText", "valid", "dirty", "getDirty", "setDirty", "childColor", "childHintColor", "showErrorIcon", "onFocusChangeListeners", "getOnFocusChangeListeners", "setOnFocusChangeListeners", "(Ljava/util/List;)V", "collapseLabel", "numberPassword", "textPassword", "Landroid/text/TextWatcher;", "textWatcher", "Landroid/text/TextWatcher;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AbstractFloatLabelInput extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;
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
    private final List<AbstractValidator> validators;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected final TextView getLabelTextView() throws UninitializedPropertyAccessException {
        TextView textView = this.labelTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
        return null;
    }

    protected final void setLabelTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.labelTextView = textView;
    }

    protected final int getLabelErrorColor() {
        return this.labelErrorColor;
    }

    protected final void setLabelErrorColor(int i) {
        this.labelErrorColor = i;
    }

    protected final int getLabelColor() {
        return this.labelColor;
    }

    protected final void setLabelColor(int i) {
        this.labelColor = i;
    }

    protected final int getLabelFont() {
        return this.labelFont;
    }

    protected final void setLabelFont(int i) {
        this.labelFont = i;
    }

    protected final int getLabelBottomMargin() {
        return this.labelBottomMargin;
    }

    protected final void setLabelBottomMargin(int i) {
        this.labelBottomMargin = i;
    }

    protected final void setRequired(boolean z) {
        this.isRequired = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected final EditText getEditText() throws UninitializedPropertyAccessException {
        EditText editText = this.editText;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editText");
        return null;
    }

    protected final void setEditText(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.editText = editText;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected final String getErrorMessage() throws UninitializedPropertyAccessException {
        String str = this.errorMessage;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorMessage");
        return null;
    }

    protected final void setErrorMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage = str;
    }

    protected final List<AbstractValidator> getValidators() {
        return this.validators;
    }

    protected final String getErrorText() {
        return this.errorText;
    }

    protected final void setErrorText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorText = str;
    }

    protected final boolean getDirty() {
        return this.dirty;
    }

    protected final void setDirty(boolean z) {
        this.dirty = z;
    }

    protected final List<View.OnFocusChangeListener> getOnFocusChangeListeners() {
        return this.onFocusChangeListeners;
    }

    protected final void setOnFocusChangeListeners(List<View.OnFocusChangeListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onFocusChangeListeners = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFloatLabelInput(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this._$_findViewCache = new LinkedHashMap();
        this.labelFont = R.font.inspire_roman;
        this.labelBottomMargin = 6;
        this.validators = new ArrayList();
        this.errorText = "";
        this.valid = true;
        this.showErrorIcon = true;
        this.onFocusChangeListeners = new ArrayList();
        this.numberPassword = 18;
        this.textPassword = 129;
        this.textWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput$textWatcher$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(s, "s");
                Editable text = this.this$0.getEditText().getText();
                Intrinsics.checkNotNullExpressionValue(text, "editText.text");
                if (text.length() == 0) {
                    this.this$0.showLabel();
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(s, "s");
                if (before == 0 && this.this$0.getDirty()) {
                    this.this$0.hideChildHint();
                }
                if (this.this$0.errorShown) {
                    this.this$0.resetLabel(true);
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable == null || StringsKt.isBlank(editable)) {
                    this.this$0.hideLabel();
                }
            }
        };
        getAttributes(attrs);
        initialize();
    }

    public final void getAttributes(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.AbstractFloatLabelInput);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr….AbstractFloatLabelInput)");
        try {
            this.labelErrorColor = typedArrayObtainStyledAttributes.getColor(R.styleable.AbstractFloatLabelInput_labelErrorColor, ContextCompat.getColor(getContext(), R.color.payment_hyper_link));
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.AbstractFloatLabelInput_labelText);
            String str = "";
            if (string == null) {
                string = "";
            }
            this.labelText = string;
            this.labelColor = typedArrayObtainStyledAttributes.getColor(R.styleable.AbstractFloatLabelInput_labelColor, ContextCompat.getColor(getContext(), R.color.payment_card_text));
            this.labelFont = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AbstractFloatLabelInput_labelFont, this.labelFont);
            this.labelBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AbstractFloatLabelInput_labelBottomMargin, 6);
            this.isRequired = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AbstractFloatLabelInput_requiredField, false);
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.AbstractFloatLabelInput_errorMessage);
            if (string2 != null) {
                str = string2;
            }
            setErrorMessage(str);
            this.showErrorIcon = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AbstractFloatLabelInput_showErrorIcon, true);
            this.collapseLabel = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AbstractFloatLabelInput_collapseLabel, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void initialize() {
        setOrientation(1);
        setLabelTextView(new TextView(getContext()));
        getLabelTextView().setTextColor(this.labelColor);
        getLabelTextView().setTypeface(ResourcesCompat.getFont(getContext(), this.labelFont));
        getLabelTextView().setTextSize(2, 12.0f);
        getLabelTextView().setSingleLine(true);
        getLabelTextView().setImportantForAccessibility(2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = this.labelBottomMargin;
        getLabelTextView().setLayoutParams(layoutParams);
        addView(getLabelTextView());
        getLabelTextView().setVisibility(this.collapseLabel ? 8 : 4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) throws UninitializedPropertyAccessException {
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
            getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) throws UninitializedPropertyAccessException {
                    AbstractFloatLabelInput.addView$lambda$1(this.f$0, view, z);
                }
            });
            this.childColor = getEditText().getCurrentTextColor();
            this.childHintColor = getEditText().getCurrentHintTextColor();
            initializeAccessibility();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void addView$lambda$1(AbstractFloatLabelInput this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator<T> it = this$0.onFocusChangeListeners.iterator();
        while (it.hasNext()) {
            ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z);
        }
        if (!z) {
            this$0.displayValidationStatus();
        } else {
            this$0.dirty = true;
        }
        this$0.toggleAccessibilityOnFocus(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLabel() {
        if (getLabelTextView().isShown()) {
            this.errorShown = false;
            getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), com.disney.wdpro.support.R.anim.txt_go_down));
            getLabelTextView().setVisibility(this.collapseLabel ? 8 : 4);
            String str = this.childHint;
            if (str != null) {
                getEditText().setHint(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void showLabel() throws UninitializedPropertyAccessException {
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
            getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), com.disney.wdpro.support.R.anim.txt_go_up));
        }
    }

    private final void showErrorLabel() {
        if (this.errorShown && Intrinsics.areEqual(getLabelTextView().getText(), this.errorText)) {
            return;
        }
        getLabelTextView().setText(this.errorText);
        if (this.showErrorIcon) {
            getLabelTextView().setCompoundDrawablesWithIntrinsicBounds(R.drawable.error_icon, 0, 0, 0);
            getLabelTextView().setCompoundDrawablePadding(getResources().getDimensionPixelOffset(R.dimen.margin_2));
        }
        getLabelTextView().setTextColor(this.labelErrorColor);
        getEditText().setTextColor(this.labelErrorColor);
        getEditText().setHintTextColor(this.labelErrorColor);
        this.errorShown = true;
        getLabelTextView().setVisibility(0);
        getLabelTextView().startAnimation(AnimationUtils.loadAnimation(getContext(), com.disney.wdpro.support.R.anim.txt_go_up));
    }

    protected final void hideChildHint() {
        if (getEditText().getHint() != null) {
            getEditText().setHint("");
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
        for (AbstractValidator abstractValidator : this.validators) {
            if (!abstractValidator.validate(getEditText().getText().toString())) {
                String errorMessage = abstractValidator.getErrorMessage();
                Intrinsics.checkNotNullExpressionValue(errorMessage, "v.errorMessage");
                this.errorText = errorMessage;
                this.valid = false;
                return;
            }
        }
        this.valid = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void displayValidationStatus() throws UninitializedPropertyAccessException {
        if (this.dirty) {
            validate();
            if (this.valid) {
                showLabel();
            } else {
                showErrorLabel();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void resetLabel(boolean showLabel) throws UninitializedPropertyAccessException {
        this.valid = true;
        if (showLabel) {
            showLabel();
        } else {
            hideLabel();
        }
    }

    public final void addValidatorToChild(AbstractValidator v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.validators.add(v);
    }

    public final void removeAllValidators() {
        this.validators.clear();
    }

    public final void addOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        Intrinsics.checkNotNullParameter(onFocusChangeListener, "onFocusChangeListener");
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String createContentDescription() throws UninitializedPropertyAccessException {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        String strCreateContentDescriptionForChild = createContentDescriptionForChild();
        contentDescriptionBuilder.appendWithSeparator(strCreateContentDescriptionForChild);
        contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_double_tap_to_activate);
        setContentDescription(contentDescriptionBuilder.toString());
        return strCreateContentDescriptionForChild;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String createContentDescriptionForChild() throws UninitializedPropertyAccessException {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        contentDescriptionBuilder.appendWithSeparator(getInputType());
        contentDescriptionBuilder.appendWithSeparator(new Regex("\\*$").replace(getAccessibilityLabel(), " Required"));
        if (getEditText().getInputType() != this.numberPassword && getEditText().getInputType() != this.textPassword) {
            contentDescriptionBuilder.splitAndAppend(childContentDescription());
        }
        String string = contentDescriptionBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "editTextBuilder.toString()");
        return string;
    }

    public void initializeAccessibility() {
        setImportantForAccessibility(1);
        getEditText().setImportantForAccessibility(2);
        getEditText().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput.initializeAccessibility.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                if (event.getEventType() == 1) {
                    AbstractFloatLabelInput.this.toggleAccessibilityOnFocus(true);
                }
                host.setContentDescription(AbstractFloatLabelInput.this.createContentDescription());
            }
        });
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
            getEditText().clearFocus();
        }
    }

    public int getInputType() {
        return R.string.accessibility_float_label_text_field;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public String getAccessibilityLabel() throws UninitializedPropertyAccessException {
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

    public String childContentDescription() {
        return getEditText().getText().toString();
    }

    public final void setLabelText(String labelText) {
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        this.labelText = labelText;
        getLabelTextView().setText(labelText);
    }
}
