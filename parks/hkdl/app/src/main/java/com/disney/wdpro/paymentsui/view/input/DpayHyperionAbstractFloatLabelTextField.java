package com.disney.wdpro.paymentsui.view.input;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.support.input.DisneyEditText;
import com.google.common.base.v;
import h4.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pm.j;
import pm.k;
import pm.l;
import v80.b0;
import v80.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DpayHyperionAbstractFloatLabelTextField extends LinearLayout {
    private static final InputFilter[] EMPTY_ARRAY_FILTERS = new InputFilter[0];
    private com.disney.wdpro.support.input.validation.e activatedValidator;
    private int activeBackgroundId;
    private boolean addRequiredToAccessibility;
    private CharSequence announceForAccessibilityErrorPrefix;
    private int clearButtonId;
    protected ImageView closeButtonView;
    private String contentDescriptionPrefix;
    private String contentLabel;
    private Context context;
    private e dataType;
    protected int defaultBackgroundId;
    private int defaultLeftPadding;
    protected EditText editText;
    private int editTextId;
    private int editTextImportantForAccessibility;
    protected RelativeLayout editTextLayout;
    private boolean enableAnnounceForAccessibilityOnError;
    private boolean enabled;
    protected int errorBackgroundId;
    private String errorMessage;
    private String helperText;
    private TextView helperTextView;
    private int hint_color;
    protected Drawable imgCloseButton;
    private boolean innerElementsAccessibilityEnabled;
    protected boolean isClearButtonEnable;
    protected boolean isEmptyAllowed;
    private boolean isFloatingLabelEnable;
    private boolean isLabelShown;
    private boolean isNotValidShown;
    private boolean isNotValidShownOnFocus;
    private String label;
    private int labelFocusColor;
    private int maxLenght;
    private int minLength;
    private List<View.OnFocusChangeListener> onFocusChangeListeners;
    private boolean preventAddingEditTextOnAccessibility;
    private boolean preventAddingLabelOnAccessibility;
    private boolean replaceAsteriskEnabled;
    private String textForAccessibility;
    protected TextView textView;
    private boolean valid;
    protected int validationColor;
    private f validationFieldListener;
    private List<com.disney.wdpro.support.input.validation.e> validators;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            DpayHyperionAbstractFloatLabelTextField.this.G();
            if (!DpayHyperionAbstractFloatLabelTextField.this.isNotValidShown) {
                DpayHyperionAbstractFloatLabelTextField.this.F();
            }
            DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
            dpayHyperionAbstractFloatLabelTextField.J(dpayHyperionAbstractFloatLabelTextField.editText.hasFocus());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
            dpayHyperionAbstractFloatLabelTextField.J(!dpayHyperionAbstractFloatLabelTextField.editText.getText().toString().isEmpty());
            DpayHyperionAbstractFloatLabelTextField.this.u();
        }
    }

    class b implements View.OnFocusChangeListener {
        b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (z) {
                if (!DpayHyperionAbstractFloatLabelTextField.this.isNotValidShown) {
                    DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
                    dpayHyperionAbstractFloatLabelTextField.setBackgroundResource(dpayHyperionAbstractFloatLabelTextField.activeBackgroundId);
                    DpayHyperionAbstractFloatLabelTextField.this.K();
                }
                if (!DpayHyperionAbstractFloatLabelTextField.this.editText.getText().toString().isEmpty()) {
                    DpayHyperionAbstractFloatLabelTextField.this.J(true);
                }
                s.i(DpayHyperionAbstractFloatLabelTextField.this.editText);
            }
            if (!z) {
                DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField2 = DpayHyperionAbstractFloatLabelTextField.this;
                dpayHyperionAbstractFloatLabelTextField2.editText.setImportantForAccessibility(dpayHyperionAbstractFloatLabelTextField2.editTextImportantForAccessibility);
                if (DpayHyperionAbstractFloatLabelTextField.this.N()) {
                    DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField3 = DpayHyperionAbstractFloatLabelTextField.this;
                    dpayHyperionAbstractFloatLabelTextField3.setBackgroundResource(dpayHyperionAbstractFloatLabelTextField3.defaultBackgroundId);
                    DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField4 = DpayHyperionAbstractFloatLabelTextField.this;
                    if (dpayHyperionAbstractFloatLabelTextField4.isEmptyAllowed && dpayHyperionAbstractFloatLabelTextField4.editText.getText().toString().isEmpty()) {
                        DpayHyperionAbstractFloatLabelTextField.this.x();
                    }
                } else {
                    DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField5 = DpayHyperionAbstractFloatLabelTextField.this;
                    dpayHyperionAbstractFloatLabelTextField5.L(true ^ dpayHyperionAbstractFloatLabelTextField5.isNotValidShown);
                }
                DpayHyperionAbstractFloatLabelTextField.this.J(false);
            }
            DpayHyperionAbstractFloatLabelTextField.this.v(z);
            Iterator it = DpayHyperionAbstractFloatLabelTextField.this.onFocusChangeListeners.iterator();
            while (it.hasNext()) {
                ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z);
            }
        }
    }

    class c extends View.AccessibilityDelegate {
        c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                DpayHyperionAbstractFloatLabelTextField.this.v(true);
            }
            view.setContentDescription(new k70.d(DpayHyperionAbstractFloatLabelTextField.this.context).e(DpayHyperionAbstractFloatLabelTextField.this.F()).toString());
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
            if (dpayHyperionAbstractFloatLabelTextField.isClearButtonEnable) {
                dpayHyperionAbstractFloatLabelTextField.o();
                DpayHyperionAbstractFloatLabelTextField.this.J(false);
                DpayHyperionAbstractFloatLabelTextField.this.x();
                DpayHyperionAbstractFloatLabelTextField.this.v(true);
                DpayHyperionAbstractFloatLabelTextField.this.editText.requestFocus();
            }
        }
    }

    public enum e {
        TEXT,
        ALPHANUMERIC,
        NUMERIC,
        NAME,
        PASSWORD
    }

    public interface f {
        void a();
    }

    public DpayHyperionAbstractFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hint_color = getResources().getColor(pm.b.text_hint);
        this.defaultBackgroundId = pm.d.dpay_hyperion_input_box_default;
        this.activeBackgroundId = pm.d.dpay_hyperion_input_box_active;
        this.errorBackgroundId = pm.d.dpay_hyperion_input_box_error;
        this.context = context;
        w(attributeSet);
        if (isInEditMode()) {
            return;
        }
        y();
        n();
    }

    private String D() {
        String str = this.contentLabel;
        return ((str == null || str.isEmpty()) ? this.label : this.contentLabel).replace("\\*$", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        int i;
        if (this.enabled) {
            i = v.b(this.editText.getText().toString()) ? k.DpayInspireFontStyleRoman_L : k.DpayInspireFontStyleRoman_D;
        } else {
            i = k.DpayInspireFontStyleRoman_I;
        }
        this.editText.setTextAppearance(this.context, i);
        this.editText.setTypeface(h.h(this.context, pm.e.inspire_roman));
        this.editText.setHintTextColor(getResources().getColor(this.enabled ? pm.b.text_light_gray : pm.b.text_disabled));
    }

    private void s() {
        RelativeLayout relativeLayout = new RelativeLayout(this.context);
        this.editTextLayout = relativeLayout;
        relativeLayout.setClipChildren(false);
        this.editTextLayout.setImportantForAccessibility(2);
        this.editTextLayout.addView(this.textView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        layoutParams.setMargins(14, 0, 0, 0);
        this.editTextLayout.setPadding(0, 0, 0, 20);
        this.editTextLayout.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        layoutParams2.setMargins(0, 0, 0, 12);
        this.editText.setLayoutParams(layoutParams2);
        this.editTextLayout.addView(this.editText);
        ImageView imageView = new ImageView(this.context);
        this.closeButtonView = imageView;
        imageView.setContentDescription(this.context.getString(j.accessibility_clear_button, D()));
        this.closeButtonView.setImportantForAccessibility(1);
        this.closeButtonView.setImageDrawable(this.imgCloseButton);
        this.closeButtonView.setBackgroundResource(R.color.transparent);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(getResources().getDimensionPixelSize(pm.c.full_screen_close_button_height), getResources().getDimensionPixelSize(pm.c.full_screen_close_button_height));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.addRule(1, this.editTextLayout.getId());
        layoutParams3.setMargins(0, 0, 24, 0);
        this.closeButtonView.setLayoutParams(layoutParams3);
        this.closeButtonView.setClickable(true);
        this.closeButtonView.setOnClickListener(new d());
        this.editTextLayout.addView(this.closeButtonView);
    }

    private void t() {
        this.editText.setGravity(51);
        this.textView.setGravity(3);
        this.textView.setPadding(14, 0, 5, 0);
    }

    private void w(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, l.FloatingLabelTextField);
            try {
                this.isFloatingLabelEnable = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isFloatingLabel, true);
                this.isClearButtonEnable = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isClearButton, true);
                this.isEmptyAllowed = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isEmptyAllowed, false);
                this.enabled = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isEnabled, true);
                this.validationColor = typedArrayObtainStyledAttributes.getColor(l.FloatingLabelTextField_validationColor, -65536);
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(l.FloatingLabelTextField_labelFocusColor, this.hint_color);
                this.dataType = e.values()[typedArrayObtainStyledAttributes.getInt(l.FloatingLabelTextField_dataType, e.TEXT.ordinal())];
                this.isNotValidShownOnFocus = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isNotValidShownOnFocus, false);
                String string = typedArrayObtainStyledAttributes.getString(l.FloatingLabelTextField_floatingLabel);
                this.label = string;
                if (string == null) {
                    this.label = this.context.getString(j.default_label);
                }
                String string2 = typedArrayObtainStyledAttributes.getString(l.FloatingLabelTextField_validationMessage);
                this.errorMessage = string2;
                if (string2 == null) {
                    this.errorMessage = this.context.getString(j.default_validation_error_message, this.label.toLowerCase());
                }
                this.enableAnnounceForAccessibilityOnError = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isAccessibilityOnErrorEnabled, false);
                this.replaceAsteriskEnabled = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_enableReplacingFinalLabelAsteriskWithRequired, false);
                this.preventAddingEditTextOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_preventAddingEditTextOnAccessibility, false);
                this.preventAddingLabelOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_preventAddingLabelOnAccessibility, false);
                this.announceForAccessibilityErrorPrefix = typedArrayObtainStyledAttributes.getString(l.FloatingLabelTextField_announceForAccessibilityErrorPrefix);
                this.helperText = typedArrayObtainStyledAttributes.getString(l.FloatingLabelTextField_helperText);
                this.addRequiredToAccessibility = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_addRequiredToAccessibility, false);
                this.textForAccessibility = typedArrayObtainStyledAttributes.getString(l.FloatingLabelTextField_textForAccessibility);
                this.editTextId = typedArrayObtainStyledAttributes.getResourceId(l.FloatingLabelTextField_editTextId, -1);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    protected EditText A(Context context) {
        return new DisneyEditText(context);
    }

    public boolean B() {
        return this.isEmptyAllowed;
    }

    public boolean C() {
        return this.valid;
    }

    public void E() {
        if (this.isLabelShown) {
            this.textView.setText(this.label);
            F();
        } else if (this.isNotValidShown) {
            this.textView.setText(this.errorMessage);
            L(false);
        }
    }

    public String F() {
        boolean z = false;
        boolean z2 = this.label.contains("*") && this.replaceAsteriskEnabled;
        String str = this.contentLabel;
        String str2 = (str == null || str.isEmpty()) ? this.label : this.contentLabel;
        k70.d dVar = new k70.d(getContext());
        k70.d dVar2 = new k70.d(getContext());
        j(dVar);
        String str3 = this.contentDescriptionPrefix;
        if (str3 != null) {
            dVar.l(str3);
        }
        if (this.addRequiredToAccessibility) {
            if (this.preventAddingLabelOnAccessibility) {
                str2 = "";
            }
            dVar.l(str2);
            l(dVar);
            dVar.a(j.accessibility_required_for_asterisk);
        } else if (z2) {
            dVar.l(this.preventAddingLabelOnAccessibility ? "" : D());
            l(dVar);
            dVar.a(j.accessibility_required_for_asterisk);
        } else {
            if (this.preventAddingLabelOnAccessibility) {
                str2 = "";
            }
            dVar.l(str2);
            l(dVar);
        }
        if (!v.b(this.helperText)) {
            dVar.l(this.helperText);
        }
        m(dVar);
        if (this.enableAnnounceForAccessibilityOnError && this.isNotValidShown) {
            com.disney.wdpro.support.input.validation.a aVar = this.activatedValidator;
            if (aVar != null && (aVar instanceof com.disney.wdpro.support.input.validation.a) && !v.b(aVar.getErrorMessage())) {
                z = true;
            }
            String errorMessage = z ? this.activatedValidator.getErrorMessage() : this.errorMessage;
            if (z && !v.b(this.activatedValidator.getAccessibilityErrorMessage())) {
                dVar.l(this.activatedValidator.getAccessibilityErrorMessage());
            } else if (TextUtils.isEmpty(this.announceForAccessibilityErrorPrefix)) {
                dVar.l(this.context.getString(j.accessibility_error_msg_with_prefix, errorMessage));
            } else {
                dVar.l(this.context.getString(j.accessibility_error_msg_with_prefix, this.announceForAccessibilityErrorPrefix.toString()));
            }
        }
        if (!this.preventAddingEditTextOnAccessibility && getDataType() != e.PASSWORD) {
            String contentDescriptionForEditText = getContentDescriptionForEditText();
            dVar.l(contentDescriptionForEditText);
            dVar2.n(contentDescriptionForEditText);
        } else if (this.preventAddingEditTextOnAccessibility && !v.b(this.textForAccessibility) && !v.b(getContentDescriptionForEditText())) {
            dVar.e(this.textForAccessibility);
        }
        this.editText.setContentDescription(dVar2.toString());
        if (!this.enabled) {
            dVar.j(j.accessibility_disabled_suffix);
        } else if (!this.innerElementsAccessibilityEnabled) {
            dVar.j(j.accessibility_double_tap_to_activate);
        }
        k(dVar);
        String string = dVar.toString();
        setContentDescription(string);
        return string;
    }

    public void H(int i, int i2) {
        this.editText.setTextAppearance(this.context, i);
        this.editText.setTypeface(com.disney.wdpro.support.font.a.f(this.context, i2));
    }

    public void I(int i, int i2) {
        this.textView.setTextAppearance(this.context, i);
        this.textView.setTypeface(com.disney.wdpro.support.font.a.f(this.context, i2));
    }

    protected void J(boolean z) {
        boolean z2 = this.isClearButtonEnable && z;
        this.closeButtonView.setVisibility(z2 ? 0 : 4);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.editText.getLayoutParams();
        if (z2) {
            layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(pm.c.img_close_button_size), 0);
            this.editText.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
            this.editText.setLayoutParams(layoutParams);
        }
    }

    public void K() {
        if (this.isLabelShown) {
            return;
        }
        this.editText.setHint("");
        this.textView.setText(this.label);
        this.editText.setPadding(14, 0, 0, 0);
        this.textView.setTextColor(this.hint_color);
        this.textView.setVisibility(0);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, pm.a.txt_go_up));
        M();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public void L(boolean z) {
        if (this.editText.getText().toString() == null || !this.editText.getText().toString().isEmpty()) {
            this.editText.setHint(this.label);
            this.textView.setText(this.label);
            this.textView.setTextColor(this.validationColor);
            this.textView.setVisibility(0);
            if (z && !this.isNotValidShown) {
                this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, pm.a.txt_go_up));
            }
        } else {
            this.editText.setHintTextColor(this.validationColor);
            x();
        }
        setBackgroundResource(this.errorBackgroundId);
        boolean z2 = this.isNotValidShown;
        this.isNotValidShown = true;
        this.isLabelShown = false;
        this.valid = false;
        String strF = F();
        if (!z2 && this.enableAnnounceForAccessibilityOnError) {
            announceForAccessibility(strF);
        }
        f fVar = this.validationFieldListener;
        if (fVar != null) {
            fVar.a();
        }
    }

    public void M() {
        if (this.editText.hasFocus()) {
            setBackgroundResource(this.activeBackgroundId);
        } else {
            setBackgroundResource(this.defaultBackgroundId);
        }
    }

    public boolean N() {
        this.activatedValidator = null;
        String string = this.editText.getText().toString();
        if (string.isEmpty()) {
            this.valid = this.isEmptyAllowed;
        } else {
            List<com.disney.wdpro.support.input.validation.e> list = this.validators;
            boolean z = list == null || list.isEmpty();
            this.valid = z;
            if (!z) {
                for (com.disney.wdpro.support.input.validation.e eVar : this.validators) {
                    boolean zValidate = eVar.validate(string);
                    this.valid = zValidate;
                    if (!zValidate) {
                        this.activatedValidator = eVar;
                        return false;
                    }
                }
            }
        }
        return this.valid;
    }

    public void g(InputFilter inputFilter) {
        InputFilter[] inputFilterArr = new InputFilter[this.editText.getFilters().length + 1];
        int i = 0;
        if (this.editText.getFilters().length > 0) {
            InputFilter[] filters = this.editText.getFilters();
            int length = filters.length;
            int i2 = 0;
            while (i < length) {
                inputFilterArr[i2] = filters[i];
                i++;
                i2++;
            }
            i = i2;
        }
        inputFilterArr[i] = inputFilter;
        this.editText.setFilters(inputFilterArr);
    }

    protected String getContentDescriptionForEditText() {
        return this.editText.getText().toString();
    }

    public e getDataType() {
        return this.dataType;
    }

    public EditText getEditText() {
        return this.editText;
    }

    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 1;
    }

    public int getErrorBackgroundId() {
        return this.errorBackgroundId;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getLabel() {
        return this.label;
    }

    public int getLabelFocusColor() {
        return this.labelFocusColor;
    }

    public String getLastFiredErrorMessage() {
        com.disney.wdpro.support.input.validation.a aVar = this.activatedValidator;
        return (aVar == null || !(aVar instanceof com.disney.wdpro.support.input.validation.a)) ? this.errorMessage : aVar.getErrorMessage();
    }

    public int getMaxLenght() {
        return this.maxLenght;
    }

    public int getMinLength() {
        return this.minLength;
    }

    public String getText() {
        return (getEditText() == null || getEditText().getText() == null) ? "" : getEditText().getText().toString();
    }

    public int getValidationColor() {
        return this.validationColor;
    }

    public List<com.disney.wdpro.support.input.validation.e> getValidators() {
        return this.validators;
    }

    public void h(View.OnFocusChangeListener onFocusChangeListener) {
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    public void i(com.disney.wdpro.support.input.validation.e eVar) {
        this.validators.add(eVar);
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return getEditText() != null && getEditText().isEnabled();
    }

    protected void j(k70.d dVar) {
    }

    protected void k(k70.d dVar) {
    }

    protected void l(k70.d dVar) {
    }

    protected void m(k70.d dVar) {
    }

    protected void n() {
        this.editText.addTextChangedListener(new a());
        this.editText.setOnFocusChangeListener(new b());
    }

    public void o() {
        this.editText.setText("");
        x();
    }

    public void p() {
        this.editText.setFilters(EMPTY_ARRAY_FILTERS);
    }

    public void q() {
        this.validators.clear();
    }

    public void r() {
        boolean z = this.enableAnnounceForAccessibilityOnError;
        setEnableAnnounceForAccessibilityOnError(false);
        o();
        setEnableAnnounceForAccessibilityOnError(z);
    }

    public void setClearButtonEnable(boolean z) {
        this.isClearButtonEnable = z;
        J(!this.editText.getText().toString().isEmpty());
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        J(z);
        this.editText.setClickable(z);
    }

    public void setContentDescriptionPrefix(String str) {
        this.contentDescriptionPrefix = str;
    }

    public void setContentLabel(String str) {
        this.contentLabel = str;
    }

    public void setEditText(EditText editText) {
        this.editText = editText;
    }

    public void setEditTextIdForAutomation(int i) {
        this.editText.setId(i);
    }

    public void setEditTextImportantForAccessibility(int i) {
        this.editTextImportantForAccessibility = i;
        this.editText.setImportantForAccessibility(i);
    }

    public void setEditTextStyle(int i) {
        H(i, pm.e.inspire_black);
    }

    public void setEmptyAllowed(boolean z) {
        this.isEmptyAllowed = z;
    }

    public void setEnableAnnounceForAccessibilityOnError(boolean z) {
        this.enableAnnounceForAccessibilityOnError = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.enabled = z;
        this.helperTextView.setEnabled(z);
        int i = k.DpayInspireFontStyleRoman_I;
        if (z) {
            i = k.DpayInspireFontStyleRoman_D;
        }
        this.helperTextView.setTextAppearance(this.context, i);
        this.helperTextView.setTypeface(h.h(this.context, pm.e.inspire_roman));
        EditText editText = this.editText;
        if (editText != null) {
            editText.setEnabled(z);
            G();
            J(z && !TextUtils.isEmpty(this.editText.getText()));
            if (z) {
                this.editText.setPadding(this.defaultLeftPadding, 0, 0, 0);
                M();
            } else {
                this.editTextLayout.setBackgroundColor(0);
                this.editText.setPadding(0, 0, 0, 0);
            }
        }
        if (this.isNotValidShown) {
            return;
        }
        F();
    }

    public void setErrorBackgroundId(int i) {
        this.errorBackgroundId = i;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setFloatingLabelEnable(boolean z) {
        this.isFloatingLabelEnable = z;
    }

    public void setHelperText(String str) {
        if (v.b(str)) {
            return;
        }
        this.helperText = str;
        this.helperTextView.setText(str);
        this.helperTextView.setEnabled(this.enabled);
        this.helperTextView.setVisibility(0);
        int i = k.DpayInspireFontStyleRoman_I;
        if (this.enabled) {
            i = k.DpayInspireFontStyleRoman_D;
        }
        this.helperTextView.setTextAppearance(this.context, i);
        this.helperTextView.setTypeface(h.h(this.context, pm.e.inspire_roman));
        F();
    }

    public void setIsNotValidShownOnFocus(boolean z) {
        this.isNotValidShownOnFocus = z;
    }

    public void setLabel(String str) {
        this.label = str;
        this.editText.setHint(str);
        E();
        F();
    }

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(int i) {
        setLabelAnnounceForAccessibilityOnErrorPrefix(this.context.getString(i));
    }

    public void setLabelFocusColor(int i) {
        this.labelFocusColor = i;
    }

    public void setLabelImportantForAccessibility(int i) {
        this.textView.setImportantForAccessibility(i);
    }

    public void setLabelStyle(int i) {
        I(i, pm.e.inspire_black);
    }

    public void setMaxLenght(int i) {
        this.maxLenght = i;
    }

    public void setMinLength(int i) {
        this.minLength = i;
    }

    public void setPreventAddingLabelOnAccessibility(boolean z) {
        this.preventAddingLabelOnAccessibility = z;
    }

    public void setReplaceAsteriskEnabled(boolean z) {
        this.replaceAsteriskEnabled = z;
    }

    public void setText(String str) {
        this.editText.setText(str);
        this.editText.setVisibility(0);
        F();
    }

    public void setValidationColor(int i) {
        this.validationColor = i;
    }

    public void setValidationFieldListener(f fVar) {
        this.validationFieldListener = fVar;
    }

    public void setValidators(List<com.disney.wdpro.support.input.validation.e> list) {
        this.validators = list;
    }

    public void u() {
        int editTextImportantForAccessibilityOnFocus = 2;
        if (!N()) {
            if (this.editText.hasFocus()) {
                if (this.isNotValidShownOnFocus) {
                    L(!this.isNotValidShown);
                } else {
                    K();
                }
            } else if (this.editText.getText().toString().length() < 1) {
                L(!this.isNotValidShown);
            }
            this.editText.setImportantForAccessibility(2);
            return;
        }
        String string = this.editText.getText().toString();
        K();
        EditText editText = this.editText;
        if (editText.hasFocus() && !this.preventAddingEditTextOnAccessibility) {
            editTextImportantForAccessibilityOnFocus = getEditTextImportantForAccessibilityOnFocus();
        } else if (!v.b(string)) {
            editTextImportantForAccessibilityOnFocus = this.editTextImportantForAccessibility;
        }
        editText.setImportantForAccessibility(editTextImportantForAccessibilityOnFocus);
    }

    protected void v(boolean z) {
        this.innerElementsAccessibilityEnabled = z;
        setEditTextImportantForAccessibility(z ? 1 : 2);
        this.closeButtonView.setImportantForAccessibility(z ? 1 : 2);
        setImportantForAccessibility(z ? 2 : 1);
        if (z) {
            this.editText.sendAccessibilityEvent(8);
        } else {
            sendAccessibilityEvent(8);
            this.editText.clearFocus();
        }
    }

    public void x() {
        if (this.textView.getVisibility() == 4 && this.textView.getVisibility() == 8) {
            return;
        }
        this.textView.setText(this.label);
        this.editText.setHint(this.label);
        this.editText.setPadding(14, 0, 0, 20);
        this.textView.setVisibility(4);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, pm.a.txt_go_down));
        M();
        this.isLabelShown = false;
        this.isNotValidShown = false;
        F();
    }

    protected void y() {
        this.valid = true;
        this.isNotValidShown = false;
        this.isLabelShown = false;
        this.validators = new ArrayList();
        this.onFocusChangeListeners = new ArrayList();
        this.clearButtonId = getResources().getIdentifier("ic_close_grey", "drawable", this.context.getPackageName());
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.textView = new TextView(this.context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, b0.d(6.0f, this.context), 0, 0);
        layoutParams.addRule(10);
        this.textView.setLayoutParams(layoutParams);
        this.textView.setPadding(14, 0, 0, 0);
        this.textView.setTextSize(0, getResources().getDimension(pm.c.font_size_12));
        this.textView.setImportantForAccessibility(2);
        this.textView.setTypeface(h.h(this.context, pm.e.inspire_roman));
        this.editText = A(this.context);
        setEditTextImportantForAccessibility(2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(14, 0, 0, 0);
        this.editText.setLayoutParams(layoutParams2);
        this.editText.setPadding(14, 0, 0, 0);
        this.defaultLeftPadding = this.editText.getPaddingLeft();
        Drawable drawable = this.imgCloseButton;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.imgCloseButton.getIntrinsicHeight());
        this.helperTextView = new TextView(this.context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        Resources resources = this.context.getResources();
        layoutParams3.setMargins(resources.getDimensionPixelSize(pm.c.margin_large), resources.getDimensionPixelSize(pm.c.margin_normal), 0, 0);
        this.helperTextView.setLayoutParams(layoutParams3);
        this.helperTextView.setImportantForAccessibility(2);
        this.helperTextView.setText(this.helperText);
        this.helperTextView.setVisibility(v.b(this.helperText) ? 8 : 0);
        this.textView.setText(this.label);
        this.editText.setHint(this.label);
        this.editText.setBackgroundResource(pm.d.dpay_hyperion_edit_text_transparent);
        t();
        setOrientation(1);
        s();
        this.editText.setId(this.editTextId);
        addView(this.editTextLayout);
        addView(this.helperTextView);
        setEnabled(this.enabled);
        setBackgroundResource(R.color.transparent);
        setBackgroundResource(this.defaultBackgroundId);
        J(true ^ this.editText.getText().toString().isEmpty());
        x();
        z();
    }

    protected void z() {
        this.editText.setAccessibilityDelegate(new c());
    }

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public DpayHyperionAbstractFloatLabelTextField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hint_color = getResources().getColor(pm.b.text_hint);
        this.defaultBackgroundId = pm.d.dpay_hyperion_input_box_default;
        this.activeBackgroundId = pm.d.dpay_hyperion_input_box_active;
        this.errorBackgroundId = pm.d.dpay_hyperion_input_box_error;
        this.context = context;
        w(attributeSet);
        if (isInEditMode()) {
            return;
        }
        y();
        n();
    }
}
