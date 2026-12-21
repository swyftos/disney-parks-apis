package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$attr;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class IconLink extends LinearLayout {
    private TextView descriptionTextView;
    private TextView iconTextView;

    public IconLink(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.iconLinkStyle);
    }

    public IconLink(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.view_icon_link, this);
        this.iconTextView = (TextView) findViewById(R$id.icon_textView);
        this.descriptionTextView = (TextView) findViewById(R$id.description_textView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.IconLink, i, 0);
        applyStyledAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void applyStyledAttributes(TypedArray typedArray) {
        CharSequence text = typedArray.getText(R$styleable.IconLink_iconCode);
        ColorStateList colorStateList = typedArray.getColorStateList(R$styleable.IconLink_iconColor);
        int iApplyDimension = (int) TypedValue.applyDimension(2, 12.0f, getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        float dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.IconLink_iconSize, iApplyDimension);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(R$styleable.IconLink_iconEndMargin, iApplyDimension2);
        CharSequence text2 = typedArray.getText(R$styleable.IconLink_android_text);
        int resourceId = typedArray.getResourceId(R$styleable.IconLink_android_textAppearance, -1);
        setIconCode(text);
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        setIconColor(colorStateList);
        setIconSize(dimensionPixelSize);
        setIconMargin(dimensionPixelSize2);
        setText(text2);
        setTextAppearance(resourceId);
        setTextAppearance(resourceId);
        setOrientation(0);
        setFocusable(true);
    }

    public final void setIconCode(CharSequence charSequence) {
        this.iconTextView.setText(charSequence);
    }

    public final void setIconColor(ColorStateList colorStateList) {
        this.iconTextView.setTextColor(colorStateList);
    }

    public final void setIconSize(float f) {
        this.iconTextView.setTextSize(0, f);
    }

    public final void setIconMargin(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, i, 0);
        this.iconTextView.setLayoutParams(layoutParams);
    }

    public final void setText(CharSequence charSequence) {
        this.descriptionTextView.setText(charSequence);
        sendAccessibilityEvent(2);
    }

    public final void setTextAppearance(int i) {
        this.descriptionTextView.setTextAppearance(getContext(), i);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        accessibilityNodeInfo.setText(this.descriptionTextView.getText());
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.iconTextView.setEnabled(z);
        this.descriptionTextView.setEnabled(z);
    }
}
