package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$attr;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.util.ResourceUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HeaderView extends ConstraintLayout {
    private TextView rightActionButton;
    private TextView titleTextView;
    private TextView upNavigationButton;
    private static final CharSequence PEPTASIA_CODE_CLOSE_ICON = Html.fromHtml("&#58174;");
    private static final CharSequence PEPTASIA_CODE_BACK_ICON = Html.fromHtml("&#58125;");

    public HeaderView(Context context) {
        this(context, null);
    }

    public HeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.headerViewStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.view_header, this);
        this.titleTextView = (TextView) findViewById(R$id.header_title);
        this.upNavigationButton = (TextView) findViewById(R$id.upNavigationButton);
        this.rightActionButton = (TextView) findViewById(R$id.rightActionButton);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.HeaderView, i, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.HeaderView_android_text);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.HeaderView_android_textAppearance, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.HeaderView_upNavigationButtonEnabled, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.HeaderView_upNavigationButtonAsCloseButton, false);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.HeaderView_upNavigationButtonColor);
        typedArrayObtainStyledAttributes.recycle();
        setText(text);
        setTextAppearance(resourceId);
        setUpNavigationButtonEnabled(z);
        setUpNavigationButtonAsCloseButton(z2);
        setUpNavigationButtonColor(colorStateList != null ? colorStateList : ColorStateList.valueOf(-16777216));
        setUpRightButtonColor(colorStateList == null ? ColorStateList.valueOf(-16777216) : colorStateList);
        setImportantForAccessibility(2);
        setFocusable(false);
        this.rightActionButton.setTextAppearance(ResourceUtils.getStyleFromThemeAttribute(getContext(), R$attr.buttonStyleLink));
    }

    public void setText(CharSequence charSequence) {
        this.titleTextView.setText(charSequence);
    }

    public void setText(int i) {
        this.titleTextView.setText(i);
    }

    public void setTextContentDescription(CharSequence charSequence) {
        this.titleTextView.setContentDescription(charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAppearance(int i) {
        this.titleTextView.setTextAppearance(getContext(), i);
    }

    public void setUpNavigationButtonClickable(boolean z) {
        this.upNavigationButton.setEnabled(z);
    }

    public void setUpNavigationButtonEnabled(boolean z) {
        if (z) {
            this.upNavigationButton.setVisibility(0);
        } else {
            this.upNavigationButton.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUpNavigationButtonAsCloseButton(boolean z) {
        if (z) {
            this.upNavigationButton.setText(PEPTASIA_CODE_CLOSE_ICON);
            this.upNavigationButton.setContentDescription(getContext().getString(R$string.accessibility_dismiss_button));
        } else {
            this.upNavigationButton.setText(PEPTASIA_CODE_BACK_ICON);
        }
    }

    public void setOnUpNavigationButtonClickListener(View.OnClickListener onClickListener) {
        this.upNavigationButton.setOnClickListener(onClickListener);
    }

    public TextView getTitleTextView() {
        return this.titleTextView;
    }

    public TextView getUpNavigationButton() {
        return this.upNavigationButton;
    }

    public TextView getRightActionButton() {
        return this.rightActionButton;
    }

    public void setUpNavigationButtonColor(ColorStateList colorStateList) {
        this.upNavigationButton.setTextColor(colorStateList);
    }

    private void setUpRightButtonColor(ColorStateList colorStateList) {
        this.rightActionButton.setTextColor(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super/*android.view.View*/.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(HeaderView.class.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(HeaderView.class.getName());
    }

    public void setRightActionButtonEnable(int i) {
        this.rightActionButton.setVisibility(i);
    }

    public void setRightActionButtonText(String str) {
        this.rightActionButton.setText(Html.fromHtml(str));
    }

    public void setRightActionButtonClickListener(View.OnClickListener onClickListener) {
        this.rightActionButton.setOnClickListener(onClickListener);
    }

    public void setRightActionButtonContentDescription(String str) {
        this.rightActionButton.setContentDescription(str);
    }

    public void setRightActionButtonEnable(boolean z) {
        this.rightActionButton.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$focusTitleInAccessibilityMode$0() {
        this.titleTextView.sendAccessibilityEvent(8);
    }

    public void focusTitleInAccessibilityMode() {
        this.titleTextView.post(new Runnable() { // from class: com.go.disney.disneycruise.widget.HeaderView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$focusTitleInAccessibilityMode$0();
            }
        });
    }

    public void setTitleId(Integer num) {
        this.titleTextView.setId(num.intValue());
    }

    public void focusOnTitleForAccessibility(Long l) {
        this.titleTextView.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.widget.HeaderView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$focusOnTitleForAccessibility$1();
            }
        }, l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$focusOnTitleForAccessibility$1() {
        this.titleTextView.sendAccessibilityEvent(8);
        this.titleTextView.setImportantForAccessibility(1);
    }
}
