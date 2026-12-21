package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.PurchasePinModel;
import com.go.disney.disneycruise.common.model.PurchasePinViewState;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchasePinView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00010'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00106R\u0014\u0010=\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00106R\u0014\u0010>\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108¨\u0006@"}, d2 = {"Lcom/go/disney/disneycruise/common/view/PurchasePinView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "setErrorTextAccessibilityFocus", "()V", "initInteractionListeners", "", "hasFocus", "handlePinKeyboardChange", "(Z)V", "color", "setDefaultHintTextColor", "(I)V", "setAccessibilityFocusToPinEntryArea", "", "contentDescription", "setPinEntryContentDescription", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;", "purchasePinViewState", "render", "(Lcom/go/disney/disneycruise/common/model/PurchasePinViewState;)V", "Landroid/view/View$OnClickListener;", "onViewClickListener", "setOnHelpClickListener", "(Landroid/view/View$OnClickListener;)V", "isFirstLoad", "Z", "isPinError", "Landroid/view/inputmethod/InputMethodManager;", "inputMethodManager", "Landroid/view/inputmethod/InputMethodManager;", "", "purchasePinListener", "Ljava/lang/Object;", "getPurchasePinListener", "()Ljava/lang/Object;", "setPurchasePinListener", "(Ljava/lang/Object;)V", "Lcom/google/android/material/textfield/TextInputLayout;", "til_purchase_pin", "Lcom/google/android/material/textfield/TextInputLayout;", "Landroid/widget/TextView;", "tv_purchase_pin_help", "Landroid/widget/TextView;", "purchasePinLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/go/disney/disneycruise/common/view/TipSelectorOtherAmountEditText;", "ed_purchase_pin", "Lcom/go/disney/disneycruise/common/view/TipSelectorOtherAmountEditText;", "tv_bottom_error_text", "tv_bottom_error_icon", "pin_entry_container", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PurchasePinView extends ConstraintLayout {
    private final TipSelectorOtherAmountEditText ed_purchase_pin;
    private final InputMethodManager inputMethodManager;
    private boolean isFirstLoad;
    private boolean isPinError;
    private final ConstraintLayout pin_entry_container;
    private final ConstraintLayout purchasePinLayout;
    private Object purchasePinListener;
    private final TextInputLayout til_purchase_pin;
    private final TextView tv_bottom_error_icon;
    private final TextView tv_bottom_error_text;
    private final TextView tv_purchase_pin_help;
    public static final int $stable = 8;

    public final Object getPurchasePinListener() {
        return this.purchasePinListener;
    }

    public final void setPurchasePinListener(Object obj) {
        this.purchasePinListener = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PurchasePinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.isFirstLoad = true;
        this.inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        LayoutInflater.from(getContext()).inflate(R$layout.view_confirm_tip_purchase_pin, (ViewGroup) this, true);
        this.til_purchase_pin = findViewById(R$id.til_purchase_pin);
        this.tv_purchase_pin_help = (TextView) findViewById(R$id.tv_purchase_pin_help);
        this.purchasePinLayout = findViewById(R$id.purchasePinLayout);
        this.ed_purchase_pin = (TipSelectorOtherAmountEditText) findViewById(R$id.ed_purchase_pin);
        this.tv_bottom_error_text = (TextView) findViewById(R$id.tv_bottom_error_text);
        this.tv_bottom_error_icon = (TextView) findViewById(R$id.tv_bottom_error_icon);
        this.pin_entry_container = findViewById(R$id.pin_entry_container);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.PurchasePinView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        initInteractionListeners();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void render(PurchasePinViewState purchasePinViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(purchasePinViewState, "purchasePinViewState");
        if (!(purchasePinViewState instanceof PurchasePinModel)) {
            throw new NoWhenBranchMatchedException();
        }
        PurchasePinModel purchasePinModel = (PurchasePinModel) purchasePinViewState;
        String hintText = purchasePinModel.getHintText();
        if (hintText != null) {
            this.til_purchase_pin.setHint(hintText);
        }
        String helpText = purchasePinModel.getHelpText();
        if (helpText != null) {
            this.tv_purchase_pin_help.setText(helpText);
        }
        CharSequence pinText = purchasePinModel.getPinText();
        if (pinText != null) {
            this.ed_purchase_pin.setText(pinText);
        }
        Integer topMargin = purchasePinModel.getTopMargin();
        if (topMargin != null) {
            int iIntValue = topMargin.intValue();
            ConstraintLayout.LayoutParams layoutParams = this.purchasePinLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = getResources().getDimensionPixelSize(iIntValue);
            this.purchasePinLayout.setLayoutParams(layoutParams2);
        }
        Integer bottomMargin = purchasePinModel.getBottomMargin();
        if (bottomMargin != null) {
            int iIntValue2 = bottomMargin.intValue();
            ConstraintLayout.LayoutParams layoutParams3 = this.purchasePinLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3;
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = getResources().getDimensionPixelSize(iIntValue2);
            this.purchasePinLayout.setLayoutParams(layoutParams4);
        }
        if (purchasePinModel.getErrorText() != null) {
            this.isPinError = true;
            if (!this.ed_purchase_pin.hasFocus()) {
                this.ed_purchase_pin.requestFocus();
            }
            setDefaultHintTextColor(R$color.polaris_polymer_red);
            this.til_purchase_pin.setBoxStrokeColorStateList(getContext().getColorStateList(R$color.purchase_pin_box_stroke_color_error));
            this.til_purchase_pin.setBoxStrokeWidth(getContext().getResources().getDimensionPixelSize(R$dimen.margin_3));
            this.tv_bottom_error_text.setText(purchasePinModel.getErrorText());
            this.tv_bottom_error_icon.setVisibility(0);
            this.tv_bottom_error_text.setVisibility(0);
            if (Intrinsics.areEqual(purchasePinModel.getIsLocalError(), Boolean.FALSE)) {
                this.ed_purchase_pin.clearFocus();
            }
        } else {
            this.isPinError = false;
            if (!this.isFirstLoad && (this.ed_purchase_pin.length() == 4 || this.ed_purchase_pin.length() == 0)) {
                this.ed_purchase_pin.requestFocus();
            }
            setDefaultHintTextColor(R$color.snowball_grey_default);
            this.til_purchase_pin.setBoxStrokeColorStateList(getContext().getColorStateList(R$color.purchase_pin_box_stroke_color));
            this.til_purchase_pin.setBoxStrokeWidth(0);
            this.tv_bottom_error_icon.setVisibility(8);
            this.tv_bottom_error_text.setVisibility(8);
            this.isFirstLoad = false;
        }
        setPinEntryContentDescription(purchasePinModel.getPinEditTextContentDescription());
        this.tv_purchase_pin_help.setContentDescription(purchasePinModel.getHelpLinkContentDescription());
        setErrorTextAccessibilityFocus();
    }

    private final void setErrorTextAccessibilityFocus() {
        AccessibilityUtils.INSTANCE.setAccessibilityFocus(this.tv_bottom_error_text, 500L, true);
    }

    private final void initInteractionListeners() {
        this.ed_purchase_pin.addTextChangedListener(new TextWatcher() { // from class: com.go.disney.disneycruise.common.view.PurchasePinView.initInteractionListeners.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Object purchasePinListener = PurchasePinView.this.getPurchasePinListener();
                if (purchasePinListener == null || !(purchasePinListener instanceof HalfStackListener)) {
                    return;
                }
                ((HalfStackListener) purchasePinListener).onItemClicked(new PurchasePinModel(null, null, String.valueOf(s), null, Boolean.FALSE, null, null, null, Boolean.TRUE, null, null, 1771, null));
            }
        });
        this.ed_purchase_pin.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.go.disney.disneycruise.common.view.PurchasePinView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.handlePinKeyboardChange(z);
            }
        });
        this.ed_purchase_pin.setOnKeyListener(new View.OnKeyListener() { // from class: com.go.disney.disneycruise.common.view.PurchasePinView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return PurchasePinView.initInteractionListeners$lambda$8(this.f$0, view, i, keyEvent);
            }
        });
        this.ed_purchase_pin.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.go.disney.disneycruise.common.view.PurchasePinView$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return PurchasePinView.initInteractionListeners$lambda$9(this.f$0, textView, i, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initInteractionListeners$lambda$8(PurchasePinView purchasePinView, View view, int i, KeyEvent keyEvent) {
        if (i == 4) {
            view.clearFocus();
            purchasePinView.handlePinKeyboardChange(false);
            purchasePinView.setAccessibilityFocusToPinEntryArea();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initInteractionListeners$lambda$9(PurchasePinView purchasePinView, TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            InputMethodManager inputMethodManager = purchasePinView.inputMethodManager;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(purchasePinView.ed_purchase_pin.getWindowToken(), 0);
            }
            textView.clearFocus();
            purchasePinView.handlePinKeyboardChange(false);
            purchasePinView.setAccessibilityFocusToPinEntryArea();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePinKeyboardChange(boolean hasFocus) {
        InputMethodManager inputMethodManager;
        Editable text = this.ed_purchase_pin.getText();
        if (text == null || text.length() == 0) {
            setDefaultHintTextColor(R$color.snowball_grey_default);
        }
        Object obj = this.purchasePinListener;
        if (obj == null || !(obj instanceof HalfStackListener)) {
            return;
        }
        HalfStackListener halfStackListener = (HalfStackListener) obj;
        boolean z = true;
        if (hasFocus && (inputMethodManager = this.inputMethodManager) != null && inputMethodManager.isActive()) {
            z = false;
        }
        halfStackListener.onItemClicked(new PurchasePinModel(null, null, null, null, Boolean.valueOf(z), null, null, null, Boolean.FALSE, null, null, 1775, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setDefaultHintTextColor(int color) {
        this.til_purchase_pin.setDefaultHintTextColor(getContext().getColorStateList(color));
    }

    public final void setOnHelpClickListener(View.OnClickListener onViewClickListener) {
        Intrinsics.checkNotNullParameter(onViewClickListener, "onViewClickListener");
        TextView textView = this.tv_purchase_pin_help;
        if (textView != null) {
            textView.setOnClickListener(onViewClickListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setAccessibilityFocusToPinEntryArea() {
        if (AccessibilityUtil.getInstance(getContext()).isScreenReaderEnabled()) {
            AccessibilityUtils.INSTANCE.setAccessibilityFocus(this.pin_entry_container, 500L, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setPinEntryContentDescription(String contentDescription) {
        this.pin_entry_container.setContentDescription(getContext().getString(R$string.accessibility_edit_box_text_entry, contentDescription));
    }
}
