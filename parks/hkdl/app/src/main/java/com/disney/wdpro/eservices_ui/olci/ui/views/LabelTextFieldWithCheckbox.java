package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import xr.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class LabelTextFieldWithCheckbox extends LinearLayout implements View.OnFocusChangeListener, CompoundButton.OnCheckedChangeListener, TextWatcher {
    private bs.c binding;
    private List<a> checkboxListeners;
    private boolean checkboxPressed;
    private List<b> focusListeners;
    private int inputType;
    private List<c> textChangeListeners;

    public interface a {
        void a(boolean z);
    }

    public interface b {
        void a(boolean z);
    }

    public interface c {
        void a(String str);
    }

    public LabelTextFieldWithCheckbox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context, context.getTheme().obtainStyledAttributes(attributeSet, d.LabelTextFieldWithCheckbox, 0, 0));
    }

    private void d(boolean z) {
        if (this.binding.textfield.hasFocus() || !z) {
            return;
        }
        this.binding.textfield.getEditText().requestFocus();
        g();
    }

    private void e(Context context, TypedArray typedArray) {
        setOrientation(0);
        this.focusListeners = new ArrayList();
        this.checkboxListeners = new ArrayList();
        this.textChangeListeners = new ArrayList();
        bs.c cVarB = bs.c.b(LayoutInflater.from(context), this);
        this.binding = cVarB;
        cVarB.textfield.addOnFocusChangeListener(this);
        this.binding.textfield.getEditText().addTextChangedListener(this);
        this.binding.textfield.setEnableAnnounceForAccessibilityOnError(true);
        this.binding.textfield.setImportantForAccessibility(1);
        this.binding.textfield.setFocusableInTouchMode(true);
        this.binding.checkbox.setOnCheckedChangeListener(this);
        if (typedArray != null) {
            String string = typedArray.getString(d.LabelTextFieldWithCheckbox_text);
            String string2 = typedArray.getString(d.LabelTextFieldWithCheckbox_floatingLabel);
            this.inputType = typedArray.getInteger(d.LabelTextFieldWithCheckbox_inputType, 0);
            setText(string);
            setFloatingLabel(string2);
            setCheckBoxContentDescription(string2);
        }
        b();
    }

    private void g() {
        ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
    }

    private int getInputType() {
        return this.inputType;
    }

    private void h() {
        List<a> list = this.checkboxListeners;
        this.checkboxListeners = null;
        this.binding.checkbox.setCheckedWithOutTalk(true);
        this.checkboxListeners = list;
    }

    private void setCheckBoxContentDescription(String str) {
        this.binding.checkbox.setContentDescription(str);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!f()) {
            h();
        }
        if (wr.b.a(this.textChangeListeners)) {
            return;
        }
        Iterator<c> it = this.textChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().a(editable.toString());
        }
    }

    public void b() {
        setEmptyAllowed(true);
        if (getInputType() == 0) {
            this.binding.textfield.getEditText().setInputType(32);
            this.binding.textfield.setMaxLenght(getContext().getResources().getInteger(xr.b.max_email_length));
        } else if (getInputType() == 1) {
            this.binding.textfield.getEditText().setInputType(3);
            this.binding.textfield.getEditText().addTextChangedListener(new PhoneNumberFormattingTextWatcher(Locale.US.getCountry()));
            this.binding.textfield.getEditText().setImeOptions(6);
            this.binding.textfield.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(14)});
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public boolean f() {
        return TextUtils.isEmpty(this.binding.textfield.getText());
    }

    public EditText getEditText() {
        return this.binding.textfield.getEditText();
    }

    public String getText() {
        return this.binding.textfield.getText();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.checkboxPressed = true;
        if (z) {
            d(compoundButton.isPressed());
        } else {
            this.binding.textfield.j();
        }
        if (!wr.b.a(this.checkboxListeners)) {
            Iterator<a> it = this.checkboxListeners.iterator();
            while (it.hasNext()) {
                it.next().a(z);
            }
        }
        if (z) {
            this.binding.textfield.getEditText().setSelection(this.binding.textfield.getText().length());
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            setChecked(true);
        } else if (f() && this.binding.checkbox.f() && !this.checkboxPressed) {
            setChecked(false);
        }
        if (!wr.b.a(this.focusListeners)) {
            Iterator<b> it = this.focusListeners.iterator();
            while (it.hasNext()) {
                it.next().a(z);
            }
        }
        this.checkboxPressed = false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void setChecked(boolean z) {
        if (this.binding.checkbox.f() != z) {
            this.binding.checkbox.setChecked(z);
        }
    }

    public void setEmptyAllowed(boolean z) {
        this.binding.textfield.setEmptyAllowed(z);
    }

    public void setFloatingLabel(String str) {
        this.binding.textfield.setLabel(str);
        setCheckBoxContentDescription(str);
    }

    public void setText(String str) {
        this.binding.textfield.setText(str);
    }
}
