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
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.databinding.CustomLabeltexfieldBinding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class LabelTextFieldWithCheckbox extends LinearLayout implements View.OnFocusChangeListener, CompoundButton.OnCheckedChangeListener, TextWatcher {
    private static final int INPUT_TYPE_EMAIL = 0;
    private static final int INPUT_TYPE_MOBILE = 1;
    private static final int MAX_LENGTH_PHONE = 14;
    private CustomLabeltexfieldBinding binding;
    private List<CheckboxChangeListener> checkboxListeners;
    private boolean checkboxPressed;
    private List<FocusChangeListener> focusListeners;
    private int inputType;
    private List<TextChangeListener> textChangeListeners;

    public interface CheckboxChangeListener {
        void onCheckedChanged(boolean z);
    }

    public interface FocusChangeListener {
        void onFocusChanged(boolean z);
    }

    public interface TextChangeListener {
        void onTextChanged(String str);
    }

    public LabelTextFieldWithCheckbox(Context context) {
        super(context);
        init(context);
    }

    private void focusTextField(boolean z) {
        if (this.binding.textfield.hasFocus() || !z) {
            return;
        }
        this.binding.textfield.getEditText().requestFocus();
        openKeyboard();
    }

    private String formatEditTextLabelContentDescription(String str) {
        Context context = getContext();
        return context.getString(R.string.accessibility_float_label_text_field).concat(context.getString(R.string.accessibility_label_separator)).concat(this.binding.textfield.getLabel()).concat(TextUtils.isEmpty(str) ? context.getString(R.string.empty_string) : context.getString(R.string.accessibility_label_separator)).concat(TextUtils.isEmpty(str) ? context.getString(R.string.empty_string) : context.getString(R.string.accessibility_error_banner_title, str)).concat(TextUtils.isEmpty(this.binding.textfield.getText()) ? context.getString(R.string.empty_string) : context.getString(R.string.accessibility_label_separator)).concat(this.binding.textfield.getText());
    }

    private int getInputType() {
        return this.inputType;
    }

    private void init(Context context) {
        init(context, null);
    }

    private void openKeyboard() {
        ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
    }

    private void setCheckBoxContentDescription(String str) {
        this.binding.checkbox.setContentDescription(str);
    }

    private void setCheckedWithoutInvokingListener() {
        List<CheckboxChangeListener> list = this.checkboxListeners;
        this.checkboxListeners = null;
        this.binding.checkbox.setCheckedWithOutTalk(true);
        this.checkboxListeners = list;
    }

    public void addCheckboxChangeListener(CheckboxChangeListener checkboxChangeListener) {
        this.checkboxListeners.add(checkboxChangeListener);
    }

    public void addFocusChangeListener(FocusChangeListener focusChangeListener) {
        this.focusListeners.add(focusChangeListener);
    }

    public void addTextWatcher(TextChangeListener textChangeListener) {
        this.textChangeListeners.add(textChangeListener);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!isEmpty()) {
            setCheckedWithoutInvokingListener();
        }
        if (ListUtils.isEmpty(this.textChangeListeners)) {
            return;
        }
        Iterator<TextChangeListener> it = this.textChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().onTextChanged(editable.toString());
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void configureInputType() {
        setEmptyAllowed(true);
        if (getInputType() == 0) {
            this.binding.textfield.getEditText().setInputType(32);
            this.binding.textfield.setMaxLenght(getContext().getResources().getInteger(R.integer.max_email_length));
        } else if (getInputType() == 1) {
            this.binding.textfield.getEditText().setInputType(3);
            this.binding.textfield.getEditText().addTextChangedListener(new PhoneNumberFormattingTextWatcher(Locale.US.getCountry()));
            this.binding.textfield.getEditText().setImeOptions(6);
            this.binding.textfield.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(14)});
        }
    }

    public void displayValidationLabel() {
        this.binding.textfield.displayValidationStatus();
    }

    public EditText getEditText() {
        return this.binding.textfield.getEditText();
    }

    public String getText() {
        return this.binding.textfield.getText();
    }

    public boolean isChecked() {
        return this.binding.checkbox.f();
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.binding.textfield.getText());
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.checkboxPressed = true;
        if (z) {
            focusTextField(compoundButton.isPressed());
        } else {
            this.binding.textfield.clearText();
        }
        if (!ListUtils.isEmpty(this.checkboxListeners)) {
            Iterator<CheckboxChangeListener> it = this.checkboxListeners.iterator();
            while (it.hasNext()) {
                it.next().onCheckedChanged(z);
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
        } else if (isEmpty() && this.binding.checkbox.f() && !this.checkboxPressed) {
            setChecked(false);
        }
        if (!ListUtils.isEmpty(this.focusListeners)) {
            Iterator<FocusChangeListener> it = this.focusListeners.iterator();
            while (it.hasNext()) {
                it.next().onFocusChanged(z);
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

    public void showOneTimeError(String str) {
        this.binding.textfield.showOneTimeError(str);
        this.binding.textfield.setContentDescription(formatEditTextLabelContentDescription(str));
    }

    public int size() {
        return this.binding.textfield.getText().length();
    }

    private void init(Context context, TypedArray typedArray) {
        setOrientation(0);
        this.focusListeners = new ArrayList();
        this.checkboxListeners = new ArrayList();
        this.textChangeListeners = new ArrayList();
        CustomLabeltexfieldBinding customLabeltexfieldBindingInflate = CustomLabeltexfieldBinding.inflate(LayoutInflater.from(context), this);
        this.binding = customLabeltexfieldBindingInflate;
        customLabeltexfieldBindingInflate.textfield.addOnFocusChangeListener(this);
        this.binding.textfield.getEditText().addTextChangedListener(this);
        this.binding.textfield.setEnableAnnounceForAccessibilityOnError(true);
        this.binding.textfield.setImportantForAccessibility(1);
        this.binding.textfield.setFocusableInTouchMode(true);
        this.binding.checkbox.setOnCheckedChangeListener(this);
        if (typedArray != null) {
            String string = typedArray.getString(R.styleable.LabelTextFieldWithCheckbox_text);
            String string2 = typedArray.getString(R.styleable.LabelTextFieldWithCheckbox_floatingLabel);
            this.inputType = typedArray.getInteger(R.styleable.LabelTextFieldWithCheckbox_inputType, 0);
            setText(string);
            setFloatingLabel(string2);
            setCheckBoxContentDescription(string2);
        }
        configureInputType();
    }

    public LabelTextFieldWithCheckbox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.LabelTextFieldWithCheckbox, 0, 0));
    }
}
