package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import com.disney.wdpro.R$drawable;
import com.disney.wdpro.R$font;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$layout;
import com.disney.wdpro.R$string;
import com.disney.wdpro.R$styleable;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DisneyCheckBoxLinkMovementMethod;

/* JADX INFO: loaded from: classes4.dex */
public class DpayHyperionCheckBox extends RelativeLayout implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private CheckBox checkBox;
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private int componentPosition;
    private CharSequence contentDescription;
    private DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod;
    private int totalItems;

    public DpayHyperionCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DpayHyperionCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.componentPosition = -1;
        this.totalItems = 0;
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        View.inflate(getContext(), R$layout.view_disney_checkbox, this);
        setImportantForAccessibility(1);
        CheckBox checkBox = (CheckBox) findViewById(R$id.cb_accessibility);
        this.checkBox = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        this.checkBox.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                if (accessibilityEvent.getEventType() == 1) {
                    DpayHyperionCheckBox.this.announceForAccessibilityCurrentState();
                }
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        });
        if (!AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
            DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod = (DisneyCheckBoxLinkMovementMethod) DisneyCheckBoxLinkMovementMethod.getInstance();
            this.disneyCheckBoxLinkMovementMethod = disneyCheckBoxLinkMovementMethod;
            this.checkBox.setMovementMethod(disneyCheckBoxLinkMovementMethod);
        }
        initializeAttrs(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void announceForAccessibilityCurrentState() {
        announceForAccessibility(getCheckboxStatus(this.checkBox.isChecked()));
    }

    private void initializeAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.DisneyCheckBox);
        setPosition(typedArrayObtainStyledAttributes.getInt(R$styleable.DisneyCheckBox_position, -1));
        setTotalItems(typedArrayObtainStyledAttributes.getInt(R$styleable.DisneyCheckBox_totalItems, 0));
        setCheckedWithOutTalk(typedArrayObtainStyledAttributes.getBoolean(R$styleable.DisneyCheckBox_checked, false));
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.DisneyCheckBox_text);
        if (!TextUtils.isEmpty(string)) {
            setText(string);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.DisneyCheckBox_textStyle, -1);
        if (resourceId != -1) {
            setTextStyle(resourceId);
        }
        setTypeface(typedArrayObtainStyledAttributes.getResourceId(R$styleable.DisneyCheckBox_font, R$font.inspire_medium));
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.DisneyCheckBox_spannedText);
        if (!TextUtils.isEmpty(string2)) {
            setSpannedText(ViewUtil.getHtmlText(string2.toString()));
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.DisneyCheckBox_contentDescription);
        if (!TextUtils.isEmpty(string3)) {
            this.contentDescription = string3;
        }
        String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.DisneyCheckBox_spannedContentDescription);
        if (!TextUtils.isEmpty(string4)) {
            this.contentDescription = ViewUtil.getHtmlText(string4.toString());
        }
        this.checkBox.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(R$styleable.DisneyCheckBox_drawableLeft, R$drawable.selector_chkbox_hyperion)), (Drawable) null, (Drawable) null, (Drawable) null);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.DisneyCheckBox_onClickEnabled, true)) {
            setOnClickListener(this);
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.DisneyCheckBox_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setCheckBoxWidth(int i) {
        ViewGroup.LayoutParams layoutParams = this.checkBox.getLayoutParams();
        layoutParams.width = i;
        this.checkBox.setLayoutParams(layoutParams);
    }

    public CharSequence getText() {
        return this.checkBox.getText();
    }

    public void enableCheckBox(Boolean bool) {
        setEnabled(bool.booleanValue());
        setClickable(bool.booleanValue());
        this.checkBox.setEnabled(bool.booleanValue());
        this.checkBox.setClickable(bool.booleanValue());
        if (bool.booleanValue()) {
            this.checkBox.setAlpha(0.7f);
        } else {
            this.checkBox.setAlpha(1.0f);
        }
    }

    private String getCheckboxStatus(boolean z) {
        return getResources().getString(z ? R$string.accessibility_checkbox_checked : R$string.accessibility_checkbox_not_checked);
    }

    public int getNumberOfItems() {
        return this.totalItems;
    }

    public int getPosition() {
        return this.componentPosition;
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.checkedChangeListener = onCheckedChangeListener;
    }

    public void setChecked(boolean z) {
        setCheckedWithOutTalk(z);
        announceForAccessibilityCurrentState();
    }

    public void setCheckedWithOutTalk(boolean z) {
        this.checkBox.setChecked(z);
    }

    public void setText(CharSequence charSequence) {
        this.checkBox.setText(charSequence);
        DisneyFonts.removeUnderlines(this.checkBox);
    }

    public void setTextStyle(int i) {
        ViewUtil.setTextAppearance(this.checkBox, i);
    }

    public void setTypeface(int i) {
        this.checkBox.setTypeface(DisneyFonts.getTypeface(getContext(), i));
    }

    public void setSpannedText(Spanned spanned) {
        this.checkBox.setText(spanned);
        DisneyFonts.removeUnderlines(this.checkBox);
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        this.contentDescription = charSequence;
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        int i;
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        CharSequence text = this.contentDescription;
        if (text == null) {
            text = getText();
        }
        String hyperlinkAnnouncementAccessibility = ViewUtil.getHyperlinkAnnouncementAccessibility(this.checkBox.getContext(), text);
        boolean zContains = hyperlinkAnnouncementAccessibility.contains("*");
        contentDescriptionBuilder.append(getCheckboxStatus(this.checkBox.isChecked()));
        contentDescriptionBuilder.appendWithSeparator((Spannable) ViewUtil.getHtmlText(hyperlinkAnnouncementAccessibility.replaceAll("\\*", "")));
        contentDescriptionBuilder.appendWithSeparator(R$string.accessibility_checkbox);
        int i2 = this.componentPosition;
        if (i2 != -1 && (i = this.totalItems) >= 2) {
            contentDescriptionBuilder.appendPosition(i2 + 1, i);
        }
        if (zContains) {
            contentDescriptionBuilder.appendWithSeparator(R$string.accessibility_required_for_asterisk);
        }
        return contentDescriptionBuilder.toString();
    }

    public void setPosition(int i) {
        this.componentPosition = i;
    }

    public void setTotalItems(int i) {
        this.totalItems = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        setChecked(!this.checkBox.isChecked());
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.checkedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.checkBox.setEnabled(z);
    }

    public void setMovementMethodListener(DisneyCheckBoxLinkMovementMethod.OnLinkMovementMethodListener onLinkMovementMethodListener) {
        DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod = this.disneyCheckBoxLinkMovementMethod;
        if (disneyCheckBoxLinkMovementMethod != null) {
            disneyCheckBoxLinkMovementMethod.setMovementMethodListener(onLinkMovementMethodListener);
        }
    }
}
