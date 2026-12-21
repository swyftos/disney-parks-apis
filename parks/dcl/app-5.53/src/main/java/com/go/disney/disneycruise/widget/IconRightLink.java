package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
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
public class IconRightLink extends LinearLayout {
    private final TextView descriptionTextView;
    private final TextView iconTextView;

    public IconRightLink(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.iconRightLinkStyle);
    }

    public IconRightLink(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.view_icon_right_button, this);
        this.iconTextView = (TextView) findViewById(R$id.icon_textView);
        this.descriptionTextView = (TextView) findViewById(R$id.description_textView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.IconLink, i, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.IconLink_iconCode);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.IconLink_iconColor);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R$styleable.IconLink_android_text);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.IconLink_android_textAppearance, -1);
        typedArrayObtainStyledAttributes.recycle();
        setIconCode(text);
        setIconColor(colorStateList == null ? ColorStateList.valueOf(-16777216) : colorStateList);
        setText(text2);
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
