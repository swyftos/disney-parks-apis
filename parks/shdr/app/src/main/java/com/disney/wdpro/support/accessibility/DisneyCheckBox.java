package com.disney.wdpro.support.accessibility;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DisneyCheckBoxLinkMovementMethod;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class DisneyCheckBox extends RelativeLayout implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private static final String ASTERISK = "*";
    private static final String ASTERISK_REGEX = "\\*";
    private static final String EMPTY_STRING = "";
    private static final int MIN_NUMBER_TO_ANNOUNCE_POSITION = 2;
    public static final int NO_POSITION = -1;
    private CheckBox checkBox;
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private int componentPosition;
    private CharSequence contentDescription;
    private DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod;
    private int totalItems;

    public DisneyCheckBox(Context context) {
        this(context, null, 0);
    }

    public DisneyCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DisneyCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.componentPosition = -1;
        this.totalItems = 0;
        init(attributeSet);
    }

    private String getCheckboxStatus(boolean z) {
        return getResources().getString(z ? R.string.accessibility_checkbox_checked : R.string.accessibility_checkbox_unchecked);
    }

    private void init(AttributeSet attributeSet) {
        View.inflate(getContext(), R.layout.view_disney_checkbox, this);
        setImportantForAccessibility(1);
        setOnClickListener(this);
        CheckBox checkBox = (CheckBox) findViewById(R.id.cb_accessibility);
        this.checkBox = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        if (!AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
            DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod = (DisneyCheckBoxLinkMovementMethod) DisneyCheckBoxLinkMovementMethod.getInstance();
            this.disneyCheckBoxLinkMovementMethod = disneyCheckBoxLinkMovementMethod;
            this.checkBox.setMovementMethod(disneyCheckBoxLinkMovementMethod);
        }
        initializeAttrs(attributeSet);
    }

    private void initializeAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.DisneyCheckBox);
        setPosition(typedArrayObtainStyledAttributes.getInt(R.styleable.DisneyCheckBox_position, -1));
        setTotalItems(typedArrayObtainStyledAttributes.getInt(R.styleable.DisneyCheckBox_totalItems, 0));
        setCheckedWithOutTalk(typedArrayObtainStyledAttributes.getBoolean(R.styleable.DisneyCheckBox_checked, false));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.DisneyCheckBox_text);
        if (!TextUtils.isEmpty(string)) {
            setText(string);
        }
        setTypeface(typedArrayObtainStyledAttributes.getResourceId(R.styleable.DisneyCheckBox_font, R.font.avenir_black));
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.DisneyCheckBox_spannedText);
        if (!TextUtils.isEmpty(string2)) {
            setSpannedText(ViewUtil.getHtmlText(string2.toString()));
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.DisneyCheckBox_contentDescription);
        if (!TextUtils.isEmpty(string3)) {
            setContentDescription(string3);
        }
        String string4 = typedArrayObtainStyledAttributes.getString(R.styleable.DisneyCheckBox_spannedContentDescription);
        if (!TextUtils.isEmpty(string4)) {
            setContentDescription(ViewUtil.getHtmlText(string4.toString()));
        }
        this.checkBox.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(R.styleable.DisneyCheckBox_drawableLeft, R.drawable.selector_chkbox)), (Drawable) null, (Drawable) null, (Drawable) null);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getNumberOfItems() {
        return this.totalItems;
    }

    public int getPosition() {
        return this.componentPosition;
    }

    public CharSequence getText() {
        return this.checkBox.getText();
    }

    public boolean isChecked() {
        return this.checkBox.isChecked();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    @SensorsDataInstrumented
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.checkedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(compoundButton);
    }

    @Override // android.view.View.OnClickListener
    @SensorsDataInstrumented
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        setChecked(!this.checkBox.isChecked());
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setChecked(boolean z) {
        setCheckedWithOutTalk(z);
        announceForAccessibility(getCheckboxStatus(z));
    }

    public void setCheckedWithOutTalk(boolean z) {
        this.checkBox.setChecked(z);
        updateContentDescription();
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        this.contentDescription = charSequence;
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        String hyperlinkAnnouncementAccessibility = ViewUtil.getHyperlinkAnnouncementAccessibility(this.checkBox.getContext(), charSequence);
        boolean zContains = hyperlinkAnnouncementAccessibility.contains(ASTERISK);
        contentDescriptionBuilder.append(ViewUtil.getHtmlText(hyperlinkAnnouncementAccessibility.replaceAll(ASTERISK_REGEX, "")));
        contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_checkbox);
        int i = this.componentPosition;
        if (i != -1 && this.totalItems >= 2) {
            contentDescriptionBuilder.append(Integer.toString(i + 1));
            contentDescriptionBuilder.append(R.string.accessibility_of_suffix);
            contentDescriptionBuilder.append(Integer.toString(this.totalItems));
        }
        contentDescriptionBuilder.appendWithSeparator(getCheckboxStatus(this.checkBox.isChecked()));
        if (zContains) {
            contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_required_for_asterisk);
        }
        super.setContentDescription(contentDescriptionBuilder.toCharSequence());
    }

    public void setMovementMethodListener(DisneyCheckBoxLinkMovementMethod.OnLinkMovementMethodListener onLinkMovementMethodListener) {
        DisneyCheckBoxLinkMovementMethod disneyCheckBoxLinkMovementMethod = this.disneyCheckBoxLinkMovementMethod;
        if (disneyCheckBoxLinkMovementMethod != null) {
            disneyCheckBoxLinkMovementMethod.setMovementMethodListener(onLinkMovementMethodListener);
        }
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.checkedChangeListener = onCheckedChangeListener;
    }

    public void setPosition(int i) {
        this.componentPosition = i;
    }

    public void setSpannedText(Spanned spanned) {
        this.checkBox.setText(spanned);
        DisneyFonts.removeUnderlines(this.checkBox);
        setContentDescription(spanned);
    }

    public void setText(CharSequence charSequence) {
        this.checkBox.setText(charSequence);
        DisneyFonts.removeUnderlines(this.checkBox);
        setContentDescription(charSequence);
    }

    public void setTextStyle(int i) {
        ViewUtil.setTextAppearance(this.checkBox, i);
    }

    public void setTotalItems(int i) {
        this.totalItems = i;
    }

    public void setTypeface(int i) {
        this.checkBox.setTypeface(DisneyFonts.getTypeface(getContext(), i));
    }

    public void updateContentDescription() {
        CharSequence charSequence = this.contentDescription;
        if (charSequence != null) {
            setContentDescription(charSequence);
        }
    }
}
