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
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.R$color;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.R$drawable;
import com.disney.wdpro.R$font;
import com.disney.wdpro.R$string;
import com.disney.wdpro.R$style;
import com.disney.wdpro.R$styleable;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class DpayHyperionAbstractFloatLabelTextField extends LinearLayout {
    private static final InputFilter[] EMPTY_ARRAY_FILTERS = new InputFilter[0];
    private Validator activatedValidator;
    private int activeBackgroundId;
    private boolean addRequiredToAccessibility;
    private CharSequence announceForAccessibilityErrorPrefix;
    private int clearButtonId;
    protected ImageView closeButtonView;
    private String contentDescriptionPrefix;
    private String contentLabel;
    private Context context;
    private DataType dataType;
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
    private ValidationFieldListener validationFieldListener;
    private List<Validator> validators;

    public enum DataType {
        TEXT,
        ALPHANUMERIC,
        NUMERIC,
        NAME,
        PASSWORD
    }

    public interface ValidationFieldListener {
        void onValidationErrorFired();
    }

    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected void appendAccessibilityTextAtTheEnd(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected void appendAccessibilityTextBeforeRequired(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 1;
    }

    public DpayHyperionAbstractFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hint_color = getResources().getColor(R$color.text_hint);
        this.defaultBackgroundId = R$drawable.dpay_hyperion_input_box_default;
        this.activeBackgroundId = R$drawable.dpay_hyperion_input_box_active;
        this.errorBackgroundId = R$drawable.dpay_hyperion_input_box_error;
        this.context = context;
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    public DpayHyperionAbstractFloatLabelTextField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hint_color = getResources().getColor(R$color.text_hint);
        this.defaultBackgroundId = R$drawable.dpay_hyperion_input_box_default;
        this.activeBackgroundId = R$drawable.dpay_hyperion_input_box_active;
        this.errorBackgroundId = R$drawable.dpay_hyperion_input_box_error;
        this.context = context;
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    private void getAttributes(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, R$styleable.FloatingLabelTextField);
            try {
                this.isFloatingLabelEnable = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_isFloatingLabel, true);
                this.isClearButtonEnable = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_isClearButton, true);
                this.isEmptyAllowed = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_isEmptyAllowed, false);
                this.enabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_isEnabled, true);
                this.validationColor = typedArrayObtainStyledAttributes.getColor(R$styleable.FloatingLabelTextField_validationColor, -65536);
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(R$styleable.FloatingLabelTextField_labelFocusColor, this.hint_color);
                this.dataType = DataType.values()[typedArrayObtainStyledAttributes.getInt(R$styleable.FloatingLabelTextField_dataType, DataType.TEXT.ordinal())];
                this.isNotValidShownOnFocus = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_isNotValidShownOnFocus, false);
                String string = typedArrayObtainStyledAttributes.getString(R$styleable.FloatingLabelTextField_floatingLabel);
                this.label = string;
                if (string == null) {
                    this.label = this.context.getString(R$string.default_label);
                }
                String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.FloatingLabelTextField_validationMessage);
                this.errorMessage = string2;
                if (string2 == null) {
                    this.errorMessage = this.context.getString(R$string.default_validation_error_message, this.label.toLowerCase(Locale.US));
                }
                this.enableAnnounceForAccessibilityOnError = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_isAccessibilityOnErrorEnabled, false);
                this.replaceAsteriskEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_enableReplacingFinalLabelAsteriskWithRequired, false);
                this.preventAddingEditTextOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_preventAddingEditTextOnAccessibility, false);
                this.preventAddingLabelOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_preventAddingLabelOnAccessibility, false);
                this.announceForAccessibilityErrorPrefix = typedArrayObtainStyledAttributes.getString(R$styleable.FloatingLabelTextField_announceForAccessibilityErrorPrefix);
                this.helperText = typedArrayObtainStyledAttributes.getString(R$styleable.FloatingLabelTextField_helperText);
                this.addRequiredToAccessibility = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingLabelTextField_addRequiredToAccessibility, false);
                this.textForAccessibility = typedArrayObtainStyledAttributes.getString(R$styleable.FloatingLabelTextField_textForAccessibility);
                this.editTextId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.FloatingLabelTextField_editTextId, -1);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    protected void initialize() {
        this.valid = true;
        this.isNotValidShown = false;
        this.isLabelShown = false;
        this.validators = new ArrayList();
        this.onFocusChangeListeners = new ArrayList();
        this.clearButtonId = getResources().getIdentifier("ic_close_grey", "drawable", this.context.getPackageName());
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.textView = new TextView(this.context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, ViewUtil.convertDpToPixel(6.0f, this.context), 0, 0);
        layoutParams.addRule(10);
        this.textView.setLayoutParams(layoutParams);
        this.textView.setPadding(14, 0, 0, 0);
        this.textView.setTextSize(0, getResources().getDimension(R$dimen.font_size_12));
        this.textView.setImportantForAccessibility(2);
        this.textView.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
        this.editText = initializeEditText(this.context);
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
        layoutParams3.setMargins(resources.getDimensionPixelSize(R$dimen.margin_large), resources.getDimensionPixelSize(R$dimen.margin_normal), 0, 0);
        this.helperTextView.setLayoutParams(layoutParams3);
        this.helperTextView.setImportantForAccessibility(2);
        this.helperTextView.setText(this.helperText);
        this.helperTextView.setVisibility(Strings.isNullOrEmpty(this.helperText) ? 8 : 0);
        this.textView.setText(this.label);
        this.editText.setHint(this.label);
        this.editText.setBackgroundResource(R$drawable.dpay_hyperion_edit_text_transparent);
        createDefaultLayout();
        setOrientation(1);
        createClearButtonWithAccessibility();
        this.editText.setId(this.editTextId);
        addView(this.editTextLayout);
        addView(this.helperTextView);
        setEnabled(this.enabled);
        setBackgroundResource(R.color.transparent);
        setBackgroundResource(this.defaultBackgroundId);
        showClearButton(true ^ this.editText.getText().toString().isEmpty());
        hideLabel();
        initializeAccessibility();
    }

    protected void attachListeners() {
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
                dpayHyperionAbstractFloatLabelTextField.showClearButton(!dpayHyperionAbstractFloatLabelTextField.editText.getText().toString().isEmpty());
                DpayHyperionAbstractFloatLabelTextField.this.displayValidationStatus();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                DpayHyperionAbstractFloatLabelTextField.this.setEditTextAppearance();
                if (!DpayHyperionAbstractFloatLabelTextField.this.isNotValidShown) {
                    DpayHyperionAbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage();
                }
                DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
                dpayHyperionAbstractFloatLabelTextField.showClearButton(dpayHyperionAbstractFloatLabelTextField.editText.hasFocus());
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    if (!DpayHyperionAbstractFloatLabelTextField.this.isNotValidShown) {
                        DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
                        dpayHyperionAbstractFloatLabelTextField.setBackgroundResource(dpayHyperionAbstractFloatLabelTextField.activeBackgroundId);
                        DpayHyperionAbstractFloatLabelTextField.this.showLabel();
                    }
                    if (!DpayHyperionAbstractFloatLabelTextField.this.editText.getText().toString().isEmpty()) {
                        DpayHyperionAbstractFloatLabelTextField.this.showClearButton(true);
                    }
                    KeyboardUtil.showKeyboard(DpayHyperionAbstractFloatLabelTextField.this.editText);
                }
                if (!z) {
                    DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField2 = DpayHyperionAbstractFloatLabelTextField.this;
                    dpayHyperionAbstractFloatLabelTextField2.editText.setImportantForAccessibility(dpayHyperionAbstractFloatLabelTextField2.editTextImportantForAccessibility);
                    if (DpayHyperionAbstractFloatLabelTextField.this.validate()) {
                        DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField3 = DpayHyperionAbstractFloatLabelTextField.this;
                        dpayHyperionAbstractFloatLabelTextField3.setBackgroundResource(dpayHyperionAbstractFloatLabelTextField3.defaultBackgroundId);
                        DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField4 = DpayHyperionAbstractFloatLabelTextField.this;
                        if (dpayHyperionAbstractFloatLabelTextField4.isEmptyAllowed && dpayHyperionAbstractFloatLabelTextField4.editText.getText().toString().isEmpty()) {
                            DpayHyperionAbstractFloatLabelTextField.this.hideLabel();
                        }
                    } else {
                        DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField5 = DpayHyperionAbstractFloatLabelTextField.this;
                        dpayHyperionAbstractFloatLabelTextField5.showNotValid(true ^ dpayHyperionAbstractFloatLabelTextField5.isNotValidShown);
                    }
                    DpayHyperionAbstractFloatLabelTextField.this.showClearButton(false);
                }
                DpayHyperionAbstractFloatLabelTextField.this.enableInnerElementsAccessibility(z);
                Iterator it = DpayHyperionAbstractFloatLabelTextField.this.onFocusChangeListeners.iterator();
                while (it.hasNext()) {
                    ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z);
                }
            }
        });
    }

    protected void initializeAccessibility() {
        this.editText.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.3
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    DpayHyperionAbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                }
                view.setContentDescription(new ContentDescriptionBuilder(DpayHyperionAbstractFloatLabelTextField.this.context).append(DpayHyperionAbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage()).toString());
            }
        });
    }

    protected void enableInnerElementsAccessibility(boolean z) {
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

    private void createClearButtonWithAccessibility() {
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
        imageView.setContentDescription(this.context.getString(R$string.accessibility_clear_button, labelWithoutEndAsterisk()));
        this.closeButtonView.setImportantForAccessibility(1);
        this.closeButtonView.setImageDrawable(this.imgCloseButton);
        this.closeButtonView.setBackgroundResource(R.color.transparent);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(getResources().getDimensionPixelSize(R$dimen.full_screen_close_button_height), getResources().getDimensionPixelSize(R$dimen.full_screen_close_button_height));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.addRule(1, this.editTextLayout.getId());
        layoutParams3.setMargins(0, 0, 24, 0);
        this.closeButtonView.setLayoutParams(layoutParams3);
        this.closeButtonView.setClickable(true);
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField = DpayHyperionAbstractFloatLabelTextField.this;
                if (dpayHyperionAbstractFloatLabelTextField.isClearButtonEnable) {
                    dpayHyperionAbstractFloatLabelTextField.clear();
                    DpayHyperionAbstractFloatLabelTextField.this.showClearButton(false);
                    DpayHyperionAbstractFloatLabelTextField.this.hideLabel();
                    DpayHyperionAbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                    DpayHyperionAbstractFloatLabelTextField.this.editText.requestFocus();
                }
            }
        });
        this.editTextLayout.addView(this.closeButtonView);
    }

    public void displayValidationStatus() {
        int editTextImportantForAccessibilityOnFocus = 2;
        if (!validate()) {
            if (this.editText.hasFocus()) {
                if (this.isNotValidShownOnFocus) {
                    showNotValid(!this.isNotValidShown);
                } else {
                    showLabel();
                }
            } else if (this.editText.getText().toString().length() < 1) {
                showNotValid(!this.isNotValidShown);
            }
            this.editText.setImportantForAccessibility(2);
            return;
        }
        String string = this.editText.getText().toString();
        showLabel();
        EditText editText = this.editText;
        if (editText.hasFocus() && !this.preventAddingEditTextOnAccessibility) {
            editTextImportantForAccessibilityOnFocus = getEditTextImportantForAccessibilityOnFocus();
        } else if (!Strings.isNullOrEmpty(string)) {
            editTextImportantForAccessibilityOnFocus = this.editTextImportantForAccessibility;
        }
        editText.setImportantForAccessibility(editTextImportantForAccessibilityOnFocus);
    }

    public void addValidator(Validator validator) {
        this.validators.add(validator);
    }

    public void addFilter(InputFilter inputFilter) {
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

    public void clearFilters() {
        this.editText.setFilters(EMPTY_ARRAY_FILTERS);
    }

    public void clearValidators() {
        this.validators.clear();
    }

    public void showNotValid(boolean z) {
        if (this.editText.getText().toString() != null && this.editText.getText().toString().isEmpty()) {
            this.editText.setHintTextColor(this.validationColor);
            hideLabel();
        } else {
            this.editText.setHint(this.label);
            this.textView.setText(this.label);
            this.textView.setTextColor(this.validationColor);
            this.textView.setVisibility(0);
            if (z && !this.isNotValidShown) {
                this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R$anim.txt_go_up));
            }
        }
        setBackgroundResource(this.errorBackgroundId);
        boolean z2 = this.isNotValidShown;
        this.isNotValidShown = true;
        this.isLabelShown = false;
        this.valid = false;
        String contentDescriptionWithEditTextMessage = setContentDescriptionWithEditTextMessage();
        if (!z2 && this.enableAnnounceForAccessibilityOnError) {
            announceForAccessibility(contentDescriptionWithEditTextMessage);
        }
        ValidationFieldListener validationFieldListener = this.validationFieldListener;
        if (validationFieldListener != null) {
            validationFieldListener.onValidationErrorFired();
        }
    }

    public void clearWithoutAnnouncingAccessibilityError() {
        boolean z = this.enableAnnounceForAccessibilityOnError;
        setEnableAnnounceForAccessibilityOnError(false);
        clear();
        setEnableAnnounceForAccessibilityOnError(z);
    }

    public void clear() {
        this.editText.setText("");
        hideLabel();
    }

    public void setContentLabel(String str) {
        this.contentLabel = str;
    }

    public void showLabel() {
        if (this.isLabelShown) {
            return;
        }
        this.editText.setHint("");
        this.textView.setText(this.label);
        this.editText.setPadding(14, 0, 0, 0);
        this.textView.setTextColor(this.hint_color);
        this.textView.setVisibility(0);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R$anim.txt_go_up));
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public void hideLabel() {
        if (this.textView.getVisibility() == 4 && this.textView.getVisibility() == 8) {
            return;
        }
        this.textView.setText(this.label);
        this.editText.setHint(this.label);
        this.editText.setPadding(14, 0, 0, 20);
        this.textView.setVisibility(4);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R$anim.txt_go_down));
        updateBackground();
        this.isLabelShown = false;
        this.isNotValidShown = false;
        setContentDescriptionWithEditTextMessage();
    }

    private void createDefaultLayout() {
        this.editText.setGravity(51);
        this.textView.setGravity(3);
        this.textView.setPadding(14, 0, 5, 0);
    }

    protected void showClearButton(boolean z) {
        boolean z2 = this.isClearButtonEnable && z;
        this.closeButtonView.setVisibility(z2 ? 0 : 4);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.editText.getLayoutParams();
        if (z2) {
            layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(R$dimen.img_close_button_size), 0);
            this.editText.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
            this.editText.setLayoutParams(layoutParams);
        }
    }

    public boolean validate() {
        this.activatedValidator = null;
        String string = this.editText.getText().toString();
        if (string.isEmpty()) {
            this.valid = this.isEmptyAllowed;
        } else {
            List<Validator> list = this.validators;
            boolean z = list == null || list.isEmpty();
            this.valid = z;
            if (!z) {
                for (Validator validator : this.validators) {
                    boolean zValidate = validator.validate(string);
                    this.valid = zValidate;
                    if (!zValidate) {
                        this.activatedValidator = validator;
                        return false;
                    }
                }
            }
        }
        return this.valid;
    }

    public int getMinLength() {
        return this.minLength;
    }

    public void setMinLength(int i) {
        this.minLength = i;
    }

    public int getMaxLenght() {
        return this.maxLenght;
    }

    public void setMaxLenght(int i) {
        this.maxLenght = i;
    }

    public void setFloatingLabelEnable(boolean z) {
        this.isFloatingLabelEnable = z;
    }

    public void setClearButtonEnable(boolean z) {
        this.isClearButtonEnable = z;
        showClearButton(!this.editText.getText().toString().isEmpty());
    }

    public DataType getDataType() {
        return this.dataType;
    }

    public List<Validator> getValidators() {
        return this.validators;
    }

    public void setValidators(List<Validator> list) {
        this.validators = list;
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String str) {
        this.label = str;
        this.editText.setHint(str);
        refreshFloatingLabel();
        setContentDescriptionWithEditTextMessage();
    }

    public void refreshFloatingLabel() {
        if (this.isLabelShown) {
            this.textView.setText(this.label);
            setContentDescriptionWithEditTextMessage();
        } else if (this.isNotValidShown) {
            this.textView.setText(this.errorMessage);
            showNotValid(false);
        }
    }

    public boolean isEmptyAllowed() {
        return this.isEmptyAllowed;
    }

    public void setEmptyAllowed(boolean z) {
        this.isEmptyAllowed = z;
    }

    public EditText getEditText() {
        return this.editText;
    }

    public void setEditText(EditText editText) {
        this.editText = editText;
    }

    public String getLastFiredErrorMessage() {
        Validator validator = this.activatedValidator;
        return (validator == null || !(validator instanceof AbstractValidator)) ? this.errorMessage : ((AbstractValidator) validator).getErrorMessage();
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public int getValidationColor() {
        return this.validationColor;
    }

    public void setValidationColor(int i) {
        this.validationColor = i;
    }

    public int getLabelFocusColor() {
        return this.labelFocusColor;
    }

    public void setLabelFocusColor(int i) {
        this.labelFocusColor = i;
    }

    public int getErrorBackgroundId() {
        return this.errorBackgroundId;
    }

    public void setErrorBackgroundId(int i) {
        this.errorBackgroundId = i;
    }

    public String getText() {
        if (getEditText() != null && getEditText().getText() != null) {
            return getEditText().getText().toString();
        }
        return "";
    }

    public boolean isValid() {
        return this.valid;
    }

    public void setContentDescriptionPrefix(String str) {
        this.contentDescriptionPrefix = str;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.enabled = z;
        this.helperTextView.setEnabled(z);
        int i = R$style.DpayInspireFontStyleRoman_I;
        if (z) {
            i = R$style.DpayInspireFontStyleRoman_D;
        }
        this.helperTextView.setTextAppearance(this.context, i);
        this.helperTextView.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
        EditText editText = this.editText;
        if (editText != null) {
            editText.setEnabled(z);
            setEditTextAppearance();
            showClearButton(z && !TextUtils.isEmpty(this.editText.getText()));
            if (z) {
                this.editText.setPadding(this.defaultLeftPadding, 0, 0, 0);
                updateBackground();
            } else {
                this.editTextLayout.setBackgroundColor(0);
                this.editText.setPadding(0, 0, 0, 0);
            }
        }
        if (this.isNotValidShown) {
            return;
        }
        setContentDescriptionWithEditTextMessage();
    }

    public void updateBackground() {
        if (this.editText.hasFocus()) {
            setBackgroundResource(this.activeBackgroundId);
        } else {
            setBackgroundResource(this.defaultBackgroundId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEditTextAppearance() {
        int i;
        if (this.enabled) {
            if (Strings.isNullOrEmpty(this.editText.getText().toString())) {
                i = R$style.DpayInspireFontStyleRoman_L;
            } else {
                i = R$style.DpayInspireFontStyleRoman_D;
            }
        } else {
            i = R$style.DpayInspireFontStyleRoman_I;
        }
        this.editText.setTextAppearance(this.context, i);
        this.editText.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
        this.editText.setHintTextColor(getResources().getColor(this.enabled ? R$color.text_light_gray : R$color.text_disabled));
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return getEditText() != null && getEditText().isEnabled();
    }

    protected EditText initializeEditText(Context context) {
        return new DisneyEditText(context);
    }

    public void setText(String str) {
        this.editText.setText(str);
        this.editText.setVisibility(0);
        setContentDescriptionWithEditTextMessage();
    }

    public void setHelperText(String str) {
        if (Strings.isNullOrEmpty(str)) {
            return;
        }
        this.helperText = str;
        this.helperTextView.setText(str);
        this.helperTextView.setEnabled(this.enabled);
        this.helperTextView.setVisibility(0);
        int i = R$style.DpayInspireFontStyleRoman_I;
        if (this.enabled) {
            i = R$style.DpayInspireFontStyleRoman_D;
        }
        this.helperTextView.setTextAppearance(this.context, i);
        this.helperTextView.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
        setContentDescriptionWithEditTextMessage();
    }

    public String setContentDescriptionWithEditTextMessage() {
        boolean z = false;
        boolean z2 = this.label.contains("*") && this.replaceAsteriskEnabled;
        String str = this.contentLabel;
        String str2 = (str == null || str.isEmpty()) ? this.label : this.contentLabel;
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        ContentDescriptionBuilder contentDescriptionBuilder2 = new ContentDescriptionBuilder(getContext());
        appendAccessibilityTextAtTheBeginning(contentDescriptionBuilder);
        String str3 = this.contentDescriptionPrefix;
        if (str3 != null) {
            contentDescriptionBuilder.appendWithSeparator(str3);
        }
        if (this.addRequiredToAccessibility) {
            if (this.preventAddingLabelOnAccessibility) {
                str2 = "";
            }
            contentDescriptionBuilder.appendWithSeparator(str2);
            appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
            contentDescriptionBuilder.append(R$string.accessibility_required_for_asterisk);
        } else if (z2) {
            contentDescriptionBuilder.appendWithSeparator(this.preventAddingLabelOnAccessibility ? "" : labelWithoutEndAsterisk());
            appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
            contentDescriptionBuilder.append(R$string.accessibility_required_for_asterisk);
        } else {
            if (this.preventAddingLabelOnAccessibility) {
                str2 = "";
            }
            contentDescriptionBuilder.appendWithSeparator(str2);
            appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
        }
        if (!Strings.isNullOrEmpty(this.helperText)) {
            contentDescriptionBuilder.appendWithSeparator(this.helperText);
        }
        appendAccessibilityTextBeforeValue(contentDescriptionBuilder);
        if (this.enableAnnounceForAccessibilityOnError && this.isNotValidShown) {
            Validator validator = this.activatedValidator;
            if (validator != null && (validator instanceof AbstractValidator) && !Strings.isNullOrEmpty(((AbstractValidator) validator).getErrorMessage())) {
                z = true;
            }
            String errorMessage = z ? ((AbstractValidator) this.activatedValidator).getErrorMessage() : this.errorMessage;
            if (z && !Strings.isNullOrEmpty(((AbstractValidator) this.activatedValidator).getAccessibilityErrorMessage())) {
                contentDescriptionBuilder.appendWithSeparator(((AbstractValidator) this.activatedValidator).getAccessibilityErrorMessage());
            } else if (!TextUtils.isEmpty(this.announceForAccessibilityErrorPrefix)) {
                contentDescriptionBuilder.appendWithSeparator(this.context.getString(R$string.accessibility_error_msg_with_prefix, this.announceForAccessibilityErrorPrefix.toString()));
            } else {
                contentDescriptionBuilder.appendWithSeparator(this.context.getString(R$string.accessibility_error_msg_with_prefix, errorMessage));
            }
        }
        if (!this.preventAddingEditTextOnAccessibility && getDataType() != DataType.PASSWORD) {
            String contentDescriptionForEditText = getContentDescriptionForEditText();
            contentDescriptionBuilder.appendWithSeparator(contentDescriptionForEditText);
            contentDescriptionBuilder2.splitAndAppend(contentDescriptionForEditText);
        } else if (this.preventAddingEditTextOnAccessibility && !Strings.isNullOrEmpty(this.textForAccessibility) && !Strings.isNullOrEmpty(getContentDescriptionForEditText())) {
            contentDescriptionBuilder.append(this.textForAccessibility);
        }
        this.editText.setContentDescription(contentDescriptionBuilder2.toString());
        if (!this.enabled) {
            contentDescriptionBuilder.appendWithSeparator(R$string.accessibility_disabled_suffix);
        } else if (!this.innerElementsAccessibilityEnabled) {
            contentDescriptionBuilder.appendWithSeparator(R$string.accessibility_double_tap_to_activate);
        }
        appendAccessibilityTextAtTheEnd(contentDescriptionBuilder);
        String string = contentDescriptionBuilder.toString();
        setContentDescription(string);
        return string;
    }

    protected String getContentDescriptionForEditText() {
        return this.editText.getText().toString();
    }

    public void setIsNotValidShownOnFocus(boolean z) {
        this.isNotValidShownOnFocus = z;
    }

    public void addOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        showClearButton(z);
        this.editText.setClickable(z);
    }

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(int i) {
        setLabelAnnounceForAccessibilityOnErrorPrefix(this.context.getString(i));
    }

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public void setEnableAnnounceForAccessibilityOnError(boolean z) {
        this.enableAnnounceForAccessibilityOnError = z;
    }

    public void setReplaceAsteriskEnabled(boolean z) {
        this.replaceAsteriskEnabled = z;
    }

    public void setLabelImportantForAccessibility(int i) {
        this.textView.setImportantForAccessibility(i);
    }

    public void setEditTextImportantForAccessibility(int i) {
        this.editTextImportantForAccessibility = i;
        this.editText.setImportantForAccessibility(i);
    }

    public void setEditTextStyle(int i) {
        setEditTextStyle(i, R$font.inspire_black);
    }

    public void setEditTextStyle(int i, int i2) {
        this.editText.setTextAppearance(this.context, i);
        this.editText.setTypeface(DisneyFonts.getTypeface(this.context, i2));
    }

    public void setLabelStyle(int i) {
        setLabelStyle(i, R$font.inspire_black);
    }

    public void setLabelStyle(int i, int i2) {
        this.textView.setTextAppearance(this.context, i);
        this.textView.setTypeface(DisneyFonts.getTypeface(this.context, i2));
    }

    public void setPreventAddingLabelOnAccessibility(boolean z) {
        this.preventAddingLabelOnAccessibility = z;
    }

    public void setValidationFieldListener(ValidationFieldListener validationFieldListener) {
        this.validationFieldListener = validationFieldListener;
    }

    public void setEditTextIdForAutomation(int i) {
        this.editText.setId(i);
    }

    private String labelWithoutEndAsterisk() {
        String str = this.contentLabel;
        return ((str == null || str.isEmpty()) ? this.label : this.contentLabel).replace("\\*$", "");
    }
}
