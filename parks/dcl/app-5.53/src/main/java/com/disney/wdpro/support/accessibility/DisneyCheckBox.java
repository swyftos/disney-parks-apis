package com.disney.wdpro.support.accessibility;

import android.content.Context;
import android.content.res.Resources;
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
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$font;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.R$styleable;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DisneyCheckBoxLinkMovementMethod;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DisneyCheckBox extends RelativeLayout implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private CheckBox checkBox;
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private int componentPosition;
    private CharSequence contentDescription;
    private DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod;
    private int totalItems;

    public DisneyCheckBox(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DisneyCheckBox(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.componentPosition = -1;
        this.totalItems = 0;
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        View.inflate(getContext(), R$layout.view_disney_checkbox, this);
        setImportantForAccessibility(1);
        CheckBox checkBox = (CheckBox) findViewById(R$id.cb_accessibility);
        this.checkBox = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        this.checkBox.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.accessibility.DisneyCheckBox.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                if (event.getEventType() == 1) {
                    DisneyCheckBox.this.announceForAccessibilityCurrentState();
                }
                super.onPopulateAccessibilityEvent(host, event);
            }
        });
        if (!AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
            DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod = (DisneyCheckBoxLinkMovementMethod) DisneyCheckBoxLinkMovementMethod.getInstance();
            this.disneyCheckBoxLinkMovementMethod = disneyCheckBoxLinkMovementMethod;
            this.checkBox.setMovementMethod(disneyCheckBoxLinkMovementMethod);
        }
        initializeAttrs(attrs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void announceForAccessibilityCurrentState() {
        announceForAccessibility(getCheckboxStatus(this.checkBox.isChecked()));
    }

    private void initializeAttrs(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.DisneyCheckBox);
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
        setTypeface(typedArrayObtainStyledAttributes.getResourceId(R$styleable.DisneyCheckBox_font, R$font.twdc_font_roman));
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
        this.checkBox.setCompoundDrawablesWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.DisneyCheckBox_drawableLeft, R$drawable.selector_chkbox), (Resources.Theme) null), (Drawable) null, (Drawable) null, (Drawable) null);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.DisneyCheckBox_onClickEnabled, true)) {
            setOnClickListener(this);
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.DisneyCheckBox_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setCheckBoxWidth(int checkBoxWidth) {
        ViewGroup.LayoutParams layoutParams = this.checkBox.getLayoutParams();
        layoutParams.width = checkBoxWidth;
        this.checkBox.setLayoutParams(layoutParams);
    }

    public CharSequence getText() {
        return this.checkBox.getText();
    }

    private String getCheckboxStatus(boolean checked) {
        String string = getResources().getString(R$string.accessibility_checkbox_checked);
        String string2 = getResources().getString(R$string.accessibility_checkbox_not_checked);
        if (!checked) {
            string = string2;
        }
        return GlueTextUtilKt.asGlueText(string);
    }

    public int getNumberOfItems() {
        return this.totalItems;
    }

    public int getPosition() {
        return this.componentPosition;
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener checkBoxListener) {
        this.checkedChangeListener = checkBoxListener;
    }

    public void setChecked(boolean checked) {
        setCheckedWithOutTalk(checked);
        announceForAccessibilityCurrentState();
    }

    public void setCheckedWithOutTalk(final boolean checked) {
        this.checkBox.setChecked(checked);
    }

    public void setText(CharSequence text) {
        this.checkBox.setText(text);
        DisneyFonts.removeUnderlines(this.checkBox);
    }

    public void setTextStyle(int textStyle) {
        ViewUtil.setTextAppearance(this.checkBox, textStyle);
    }

    public void setTypeface(int font) {
        this.checkBox.setTypeface(DisneyFonts.getTypeface(getContext(), font));
    }

    public void setSpannedText(Spanned text) {
        this.checkBox.setText(text);
        DisneyFonts.removeUnderlines(this.checkBox);
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence contentDescription) {
        this.contentDescription = contentDescription;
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
        contentDescriptionBuilder.appendWithSeparator(GlueTextUtilKt.asGlueText(getContext().getString(R$string.accessibility_checkbox)));
        int i2 = this.componentPosition;
        if (i2 != -1 && (i = this.totalItems) >= 2) {
            contentDescriptionBuilder.appendPosition(i2 + 1, i);
        }
        if (zContains) {
            contentDescriptionBuilder.appendWithSeparator(GlueTextUtilKt.asGlueText(getContext().getString(R$string.accessibility_required_for_asterisk)));
        }
        return contentDescriptionBuilder.toString();
    }

    public void setPosition(int position) {
        this.componentPosition = position;
    }

    public void setTotalItems(int items) {
        this.totalItems = items;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        setChecked(!this.checkBox.isChecked());
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.checkedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, checked);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.checkBox.setEnabled(enabled);
    }

    public void setMovementMethodListener(DisneyCheckBoxLinkMovementMethod.OnLinkMovementMethodListener movementMethodListener) {
        DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod = this.disneyCheckBoxLinkMovementMethod;
        if (disneyCheckBoxLinkMovementMethod != null) {
            disneyCheckBoxLinkMovementMethod.setMovementMethodListener(movementMethodListener);
        }
    }
}
