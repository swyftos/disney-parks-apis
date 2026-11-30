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
import bp.m;
import com.disney.wdpro.profile_ui.ui.validation.FieldMatchValidator;
import com.disney.wdpro.support.views.p;
import h4.h;
import j70.e;
import j70.f;
import j70.g;
import j70.i;
import j70.l;
import j70.n;
import k70.d;
import v80.b;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DisneyCheckBox extends RelativeLayout implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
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
                DisneyCheckBox.this.b();
            }
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public DisneyCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        announceForAccessibility(c(this.checkBox.isChecked()));
    }

    private String c(boolean z) {
        String string = getResources().getString(l.accessibility_checkbox_checked);
        String string2 = getResources().getString(l.accessibility_checkbox_not_checked);
        if (!z) {
            string = string2;
        }
        return m.a(string);
    }

    private void d(AttributeSet attributeSet) {
        View.inflate(getContext(), i.view_disney_checkbox, this);
        setImportantForAccessibility(1);
        CheckBox checkBox = (CheckBox) findViewById(g.cb_accessibility);
        this.checkBox = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        this.checkBox.setAccessibilityDelegate(new a());
        if (!b.k(getContext()).o()) {
            p pVar = (p) p.getInstance();
            this.disneyCheckBoxLinkMovementMethod = pVar;
            this.checkBox.setMovementMethod(pVar);
        }
        e(attributeSet);
    }

    private void e(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, n.DisneyCheckBox);
        setPosition(typedArrayObtainStyledAttributes.getInt(n.DisneyCheckBox_position, -1));
        setTotalItems(typedArrayObtainStyledAttributes.getInt(n.DisneyCheckBox_totalItems, 0));
        setCheckedWithOutTalk(typedArrayObtainStyledAttributes.getBoolean(n.DisneyCheckBox_checked, false));
        String string = typedArrayObtainStyledAttributes.getString(n.DisneyCheckBox_text);
        if (!TextUtils.isEmpty(string)) {
            setText(string);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.DisneyCheckBox_textStyle, -1);
        if (resourceId != -1) {
            setTextStyle(resourceId);
        }
        setTypeface(typedArrayObtainStyledAttributes.getResourceId(n.DisneyCheckBox_font, f.twdc_font_roman));
        String string2 = typedArrayObtainStyledAttributes.getString(n.DisneyCheckBox_spannedText);
        if (!TextUtils.isEmpty(string2)) {
            setSpannedText(b0.j(string2.toString()));
        }
        String string3 = typedArrayObtainStyledAttributes.getString(n.DisneyCheckBox_contentDescription);
        if (!TextUtils.isEmpty(string3)) {
            this.contentDescription = string3;
        }
        String string4 = typedArrayObtainStyledAttributes.getString(n.DisneyCheckBox_spannedContentDescription);
        if (!TextUtils.isEmpty(string4)) {
            this.contentDescription = b0.j(string4.toString());
        }
        this.checkBox.setCompoundDrawablesWithIntrinsicBounds(h.f(getResources(), typedArrayObtainStyledAttributes.getResourceId(n.DisneyCheckBox_drawableLeft, e.selector_chkbox), (Resources.Theme) null), (Drawable) null, (Drawable) null, (Drawable) null);
        if (typedArrayObtainStyledAttributes.getBoolean(n.DisneyCheckBox_onClickEnabled, true)) {
            setOnClickListener(this);
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(n.DisneyCheckBox_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean f() {
        return this.checkBox.isChecked();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        int i;
        d dVar = new d(getContext());
        CharSequence text = this.contentDescription;
        if (text == null) {
            text = getText();
        }
        String strK = b0.k(this.checkBox.getContext(), text);
        boolean zContains = strK.contains("*");
        dVar.e(c(this.checkBox.isChecked()));
        dVar.k((Spannable) b0.j(strK.replaceAll(FieldMatchValidator.ASTERISK_REGEX, "")));
        dVar.l(m.a(getContext().getString(l.accessibility_checkbox)));
        int i2 = this.componentPosition;
        if (i2 != -1 && (i = this.totalItems) >= 2) {
            dVar.i(i2 + 1, i);
        }
        if (zContains) {
            dVar.l(m.a(getContext().getString(l.accessibility_required_for_asterisk)));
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

    public DisneyCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.componentPosition = -1;
        this.totalItems = 0;
        d(attributeSet);
    }
}
