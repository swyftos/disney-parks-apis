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
import com.disney.wdpro.support.views.p;
import pm.d;
import pm.e;
import pm.f;
import pm.h;
import pm.j;
import pm.l;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DpayHyperionCheckBox extends RelativeLayout implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    private CheckBox checkBox;
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private int componentPosition;
    private CharSequence contentDescription;
    private p disneyCheckBoxLinkMovementMethod;
    private int totalItems;

    class a extends View.AccessibilityDelegate {
        a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 1) {
                DpayHyperionCheckBox.this.b();
            }
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public DpayHyperionCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        announceForAccessibility(d(this.checkBox.isChecked()));
    }

    private String d(boolean z) {
        return getResources().getString(z ? j.accessibility_checkbox_checked : j.accessibility_checkbox_not_checked);
    }

    private void e(AttributeSet attributeSet) {
        View.inflate(getContext(), h.view_disney_checkbox, this);
        setImportantForAccessibility(1);
        CheckBox checkBox = (CheckBox) findViewById(f.cb_accessibility);
        this.checkBox = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        this.checkBox.setAccessibilityDelegate(new a());
        if (!v80.b.k(getContext()).o()) {
            MovementMethod movementMethod = (p) p.getInstance();
            this.disneyCheckBoxLinkMovementMethod = movementMethod;
            this.checkBox.setMovementMethod(movementMethod);
        }
        f(attributeSet);
    }

    private void f(AttributeSet attributeSet) {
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
            setSpannedText(b0.j(string2.toString()));
        }
        String string3 = typedArrayObtainStyledAttributes.getString(l.DisneyCheckBox_contentDescription);
        if (!TextUtils.isEmpty(string3)) {
            this.contentDescription = string3;
        }
        String string4 = typedArrayObtainStyledAttributes.getString(l.DisneyCheckBox_spannedContentDescription);
        if (!TextUtils.isEmpty(string4)) {
            this.contentDescription = b0.j(string4.toString());
        }
        this.checkBox.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(l.DisneyCheckBox_drawableLeft, d.selector_chkbox_hyperion)), (Drawable) null, (Drawable) null, (Drawable) null);
        if (typedArrayObtainStyledAttributes.getBoolean(l.DisneyCheckBox_onClickEnabled, true)) {
            setOnClickListener(this);
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(l.DisneyCheckBox_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void c(Boolean bool) {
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

    public boolean g() {
        return this.checkBox.isChecked();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        int i;
        k70.d dVar = new k70.d(getContext());
        CharSequence text = this.contentDescription;
        if (text == null) {
            text = getText();
        }
        String strK = b0.k(this.checkBox.getContext(), text);
        boolean zContains = strK.contains("*");
        dVar.e(d(this.checkBox.isChecked()));
        dVar.k((Spannable) b0.j(strK.replaceAll("\\*", "")));
        dVar.j(j.accessibility_checkbox);
        int i2 = this.componentPosition;
        if (i2 != -1 && (i = this.totalItems) >= 2) {
            dVar.i(i2 + 1, i);
        }
        if (zContains) {
            dVar.j(j.accessibility_required_for_asterisk);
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
        b();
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

    public void setMovementMethodListener(p.a aVar) {
        p pVar = this.disneyCheckBoxLinkMovementMethod;
        if (pVar != null) {
            pVar.f(aVar);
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
        com.disney.wdpro.support.font.a.i(this.checkBox);
    }

    public void setText(CharSequence charSequence) {
        this.checkBox.setText(charSequence);
        com.disney.wdpro.support.font.a.i(this.checkBox);
    }

    public void setTextStyle(int i) {
        b0.w(this.checkBox, i);
    }

    public void setTotalItems(int i) {
        this.totalItems = i;
    }

    public void setTypeface(int i) {
        this.checkBox.setTypeface(com.disney.wdpro.support.font.a.f(getContext(), i));
    }

    public DpayHyperionCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.componentPosition = -1;
        this.totalItems = 0;
        e(attributeSet);
    }
}
