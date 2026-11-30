package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import com.disney.wdpro.d;
import com.disney.wdpro.e;
import com.disney.wdpro.f;
import com.disney.wdpro.h;
import com.disney.wdpro.j;
import com.disney.wdpro.l;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.views.q;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DpayHyperionCheckBox extends RelativeLayout implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private static final String ASTERISK = "*";
    private static final String ASTERISK_REGEX = "\\*";
    private static final String EMPTY_STRING = "";
    private static final int MIN_NUMBER_TO_ANNOUNCE_POSITION = 2;
    public static final int NO_POSITION = -1;
    public static final int NO_STYLE = -1;
    private CheckBox checkBox;
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private int componentPosition;
    private CharSequence contentDescription;
    private q disneyCheckBoxLinkMovementMethod;
    private int totalItems;

    public DpayHyperionCheckBox(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void announceForAccessibilityCurrentState() {
        announceForAccessibility(getCheckboxStatus(this.checkBox.isChecked()));
    }

    private String getCheckboxStatus(boolean z) {
        return getResources().getString(z ? j.accessibility_checkbox_checked : j.accessibility_checkbox_not_checked);
    }

    private void init(AttributeSet attributeSet) {
        View.inflate(getContext(), h.view_disney_checkbox, this);
        setImportantForAccessibility(1);
        CheckBox checkBox = (CheckBox) findViewById(f.cb_accessibility);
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
        if (!com.disney.wdpro.support.util.b.r(getContext()).w()) {
            MovementMethod movementMethod = (q) q.getInstance();
            this.disneyCheckBoxLinkMovementMethod = movementMethod;
            this.checkBox.setMovementMethod(movementMethod);
        }
        initializeAttrs(attributeSet);
    }

    private void initializeAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, l.DisneyCheckBox);
        setPosition(typedArrayObtainStyledAttributes.getInt(l.DisneyCheckBox_position, -1));
        setTotalItems(typedArrayObtainStyledAttributes.getInt(l.DisneyCheckBox_totalItems, 0));
        setCheckedWithOutTalk(typedArrayObtainStyledAttributes.getBoolean(l.DisneyCheckBox_checked, false));
        String string = typedArrayObtainStyledAttributes.getString(l.DisneyCheckBox_text);
        if (!TextUtils.isEmpty(string)) {
            setText(string);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(l.DisneyCheckBox_textStyle, -1);
        if (resourceId != -1) {
            setTextStyle(resourceId);
        }
        setTypeface(typedArrayObtainStyledAttributes.getResourceId(l.DisneyCheckBox_font, e.inspire_medium));
        String string2 = typedArrayObtainStyledAttributes.getString(l.DisneyCheckBox_spannedText);
        if (!TextUtils.isEmpty(string2)) {
            setSpannedText(e0.j(string2.toString()));
        }
        String string3 = typedArrayObtainStyledAttributes.getString(l.DisneyCheckBox_contentDescription);
        if (!TextUtils.isEmpty(string3)) {
            this.contentDescription = string3;
        }
        String string4 = typedArrayObtainStyledAttributes.getString(l.DisneyCheckBox_spannedContentDescription);
        if (!TextUtils.isEmpty(string4)) {
            this.contentDescription = e0.j(string4.toString());
        }
        this.checkBox.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(l.DisneyCheckBox_drawableLeft, d.selector_chkbox_hyperion)), (Drawable) null, (Drawable) null, (Drawable) null);
        if (typedArrayObtainStyledAttributes.getBoolean(l.DisneyCheckBox_onClickEnabled, true)) {
            setOnClickListener(this);
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(l.DisneyCheckBox_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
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

    @Override // android.view.View
    public CharSequence getContentDescription() {
        int i;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        CharSequence text = this.contentDescription;
        if (text == null) {
            text = getText();
        }
        String strK = e0.k(this.checkBox.getContext(), text);
        boolean zContains = strK.contains(ASTERISK);
        dVar.f(getCheckboxStatus(this.checkBox.isChecked()));
        dVar.l((Spannable) e0.j(strK.replaceAll(ASTERISK_REGEX, "")));
        dVar.k(j.accessibility_checkbox);
        int i2 = this.componentPosition;
        if (i2 != -1 && (i = this.totalItems) >= 2) {
            dVar.j(i2 + 1, i);
        }
        if (zContains) {
            dVar.k(j.accessibility_required_for_asterisk);
        }
        return dVar.toString();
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
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.checkedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        setChecked(!this.checkBox.isChecked());
    }

    public void setCheckBoxWidth(int i) {
        ViewGroup.LayoutParams layoutParams = this.checkBox.getLayoutParams();
        layoutParams.width = i;
        this.checkBox.setLayoutParams(layoutParams);
    }

    public void setChecked(boolean z) {
        setCheckedWithOutTalk(z);
        announceForAccessibilityCurrentState();
    }

    public void setCheckedWithOutTalk(boolean z) {
        this.checkBox.setChecked(z);
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        this.contentDescription = charSequence;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.checkBox.setEnabled(z);
    }

    public void setMovementMethodListener(q.a aVar) {
        q qVar = this.disneyCheckBoxLinkMovementMethod;
        if (qVar != null) {
            qVar.f(aVar);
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
        com.disney.wdpro.support.font.a.k(this.checkBox);
    }

    public void setText(CharSequence charSequence) {
        this.checkBox.setText(charSequence);
        com.disney.wdpro.support.font.a.k(this.checkBox);
    }

    public void setTextStyle(int i) {
        e0.w(this.checkBox, i);
    }

    public void setTotalItems(int i) {
        this.totalItems = i;
    }

    public void setTypeface(int i) {
        this.checkBox.setTypeface(com.disney.wdpro.support.font.a.h(getContext(), i));
    }

    @Deprecated
    public void updateContentDescription() {
    }

    public DpayHyperionCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DpayHyperionCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.componentPosition = -1;
        this.totalItems = 0;
        init(attributeSet);
    }
}
