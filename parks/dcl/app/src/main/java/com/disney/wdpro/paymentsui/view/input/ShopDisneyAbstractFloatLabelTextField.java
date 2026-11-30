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
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.base.Strings;
import com.twilio.voice.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ShopDisneyAbstractFloatLabelTextField extends LinearLayout {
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
    protected EditText editText;
    private int editTextId;
    private int editTextImportantForAccessibility;
    protected RelativeLayout editTextLayout;
    private boolean enableAnnounceForAccessibilityOnError;
    private boolean enabled;
    private int errorBackgroundId;
    private String errorMessage;
    private String helperText;
    private TextView helperTextView;
    private int hint_color;
    protected Drawable imgCloseButton;
    private boolean innerElementsAccessibilityEnabled;
    protected boolean isClearButtonEnable;
    private boolean isEmptyAllowed;
    private boolean isFloatingLabelEnable;
    private boolean isLabelShown;
    private boolean isNotValidShown;
    private boolean isNotValidShownOnFocus;
    private String label;
    private int labelFocusColor;
    private int maxLength;
    private int minLength;
    private List<View.OnFocusChangeListener> onFocusChangeListeners;
    private boolean preventAddingEditTextOnAccessibility;
    private boolean preventAddingLabelOnAccessibility;
    private boolean replaceAsteriskEnabled;
    private String textForAccessibility;
    private TextView textView;
    private boolean valid;
    private int validationColor;
    private List<Validator> validators;

    public enum DataType {
        TEXT,
        ALPHANUMERIC,
        NUMERIC,
        NAME,
        PASSWORD
    }

    public interface ValidationFieldListener {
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

    public void setValidationFieldListener(ValidationFieldListener validationFieldListener) {
    }

    public ShopDisneyAbstractFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hint_color = getResources().getColor(R$color.payment_inspire_label_color);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", "drawable", Constants.PLATFORM_ANDROID);
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.defaultBackgroundId = R$drawable.shop_disney_input_default;
        this.activeBackgroundId = R$drawable.shop_disney_input_active;
        this.errorBackgroundId = R$drawable.shop_disney_input_error;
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
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(R$styleable.FloatingLabelTextField_labelFocusColor, getResources().getColor(R$color.payment_inspire_label_color));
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
        this.textView = new TextView(this.context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, ViewUtil.convertDpToPixel(6.0f, this.context), 0, 5);
        this.textView.setLayoutParams(layoutParams);
        this.textView.setTextSize(0, getResources().getDimension(R$dimen.font_size_12));
        this.textView.setImportantForAccessibility(2);
        this.textView.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
        this.editText = initializeEditText(this.context);
        setEditTextImportantForAccessibility(2);
        Drawable drawable = this.imgCloseButton;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.imgCloseButton.getIntrinsicHeight());
        this.helperTextView = new TextView(this.context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        Resources resources = this.context.getResources();
        layoutParams2.setMargins(0, 6, 0, 0);
        this.helperTextView.setLayoutParams(layoutParams2);
        this.helperTextView.setImportantForAccessibility(2);
        this.helperTextView.setText(this.helperText);
        this.helperTextView.setTextColor(getResources().getColor(R$color.payment_error_inspire));
        this.helperTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.warning_icon_red_sd, 0, 0, 0);
        this.helperTextView.setCompoundDrawablePadding(resources.getDimensionPixelOffset(R$dimen.margin_2));
        this.helperTextView.setVisibility(Strings.isNullOrEmpty(this.helperText) ? 8 : 0);
        this.textView.setText(this.label);
        this.editText.setHint(this.label);
        createDefaultLayout();
        setOrientation(1);
        addView(this.textView);
        createClearButtonWithAccessibility();
        this.editText.setId(this.editTextId);
        setEditTextStyle();
        addView(this.editTextLayout);
        addView(this.helperTextView);
        this.textView.setVisibility(4);
        setEnabled(this.enabled);
        this.editText.setBackgroundResource(R.color.transparent);
        this.editTextLayout.setBackgroundResource(this.defaultBackgroundId);
        showClearButton(true ^ this.editText.getText().toString().isEmpty());
        validate();
        initializeAccessibility();
    }

    protected void attachListeners() {
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField = ShopDisneyAbstractFloatLabelTextField.this;
                shopDisneyAbstractFloatLabelTextField.showClearButton(!shopDisneyAbstractFloatLabelTextField.editText.getText().toString().isEmpty());
                ShopDisneyAbstractFloatLabelTextField.this.displayValidationStatus();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ShopDisneyAbstractFloatLabelTextField.this.setEditTextAppearance();
                if (!ShopDisneyAbstractFloatLabelTextField.this.isNotValidShown) {
                    ShopDisneyAbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage();
                }
                ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField = ShopDisneyAbstractFloatLabelTextField.this;
                shopDisneyAbstractFloatLabelTextField.showClearButton(shopDisneyAbstractFloatLabelTextField.editText.hasFocus());
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    if (!ShopDisneyAbstractFloatLabelTextField.this.isNotValidShown) {
                        ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField = ShopDisneyAbstractFloatLabelTextField.this;
                        shopDisneyAbstractFloatLabelTextField.editTextLayout.setBackgroundResource(shopDisneyAbstractFloatLabelTextField.activeBackgroundId);
                    }
                    if (!ShopDisneyAbstractFloatLabelTextField.this.editText.getText().toString().isEmpty()) {
                        ShopDisneyAbstractFloatLabelTextField.this.showClearButton(true);
                    }
                }
                if (!z) {
                    ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField2 = ShopDisneyAbstractFloatLabelTextField.this;
                    shopDisneyAbstractFloatLabelTextField2.editText.setImportantForAccessibility(shopDisneyAbstractFloatLabelTextField2.editTextImportantForAccessibility);
                    if (ShopDisneyAbstractFloatLabelTextField.this.validate()) {
                        ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField3 = ShopDisneyAbstractFloatLabelTextField.this;
                        shopDisneyAbstractFloatLabelTextField3.editTextLayout.setBackgroundResource(shopDisneyAbstractFloatLabelTextField3.defaultBackgroundId);
                    } else {
                        ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField4 = ShopDisneyAbstractFloatLabelTextField.this;
                        shopDisneyAbstractFloatLabelTextField4.showNotValid(true ^ shopDisneyAbstractFloatLabelTextField4.isNotValidShown);
                    }
                    ShopDisneyAbstractFloatLabelTextField.this.showClearButton(false);
                }
                ShopDisneyAbstractFloatLabelTextField.this.enableInnerElementsAccessibility(z);
                Iterator it = ShopDisneyAbstractFloatLabelTextField.this.onFocusChangeListeners.iterator();
                while (it.hasNext()) {
                    ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z);
                }
            }
        });
    }

    protected void initializeAccessibility() {
        this.editText.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.3
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    ShopDisneyAbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                }
                view.setContentDescription(new ContentDescriptionBuilder(ShopDisneyAbstractFloatLabelTextField.this.context).append(ShopDisneyAbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage()).toString());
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
        relativeLayout.setImportantForAccessibility(2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        this.editText.setLayoutParams(layoutParams);
        this.editTextLayout.addView(this.editText);
        ImageView imageView = new ImageView(this.context);
        this.closeButtonView = imageView;
        imageView.setContentDescription(this.context.getString(R$string.accessibility_clear_button, labelWithoutEndAsterisk()));
        this.closeButtonView.setImportantForAccessibility(1);
        this.closeButtonView.setImageDrawable(this.imgCloseButton);
        this.closeButtonView.setBackgroundResource(R.color.transparent);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(getResources().getDimensionPixelSize(R$dimen.img_close_button_size), getResources().getDimensionPixelSize(R$dimen.img_close_button_size));
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, this.editText.getId());
        this.closeButtonView.setLayoutParams(layoutParams2);
        this.closeButtonView.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R$dimen.padding_bottom_close_button_size));
        this.closeButtonView.setClickable(true);
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField = ShopDisneyAbstractFloatLabelTextField.this;
                if (shopDisneyAbstractFloatLabelTextField.isClearButtonEnable) {
                    shopDisneyAbstractFloatLabelTextField.clear();
                    ShopDisneyAbstractFloatLabelTextField.this.showClearButton(false);
                    ShopDisneyAbstractFloatLabelTextField.this.hideLabel();
                    ShopDisneyAbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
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
                } else if (!this.editText.getText().toString().isEmpty()) {
                    showLabel();
                } else {
                    hideLabel();
                }
            } else if (shouldDisplayErrorWhenHasNoFocus()) {
                showNotValid(!this.isNotValidShown);
            }
            this.editText.setImportantForAccessibility(2);
            return;
        }
        this.editText.setTextColor(getResources().getColor(R$color.payment_dark_text));
        String string = this.editText.getText().toString();
        if (!string.isEmpty()) {
            showLabel();
        } else {
            hideLabel();
        }
        EditText editText = this.editText;
        if (editText.hasFocus() && !this.preventAddingEditTextOnAccessibility) {
            editTextImportantForAccessibilityOnFocus = getEditTextImportantForAccessibilityOnFocus();
        } else if (!Strings.isNullOrEmpty(string)) {
            editTextImportantForAccessibilityOnFocus = this.editTextImportantForAccessibility;
        }
        editText.setImportantForAccessibility(editTextImportantForAccessibilityOnFocus);
    }

    protected boolean shouldDisplayErrorWhenHasNoFocus() {
        return !this.editText.getText().toString().isEmpty();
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

    public void showNotValid(boolean z) {
        showNotValid(z, null);
    }

    public void showNotValid(boolean z, String str) {
        Validator validator = this.activatedValidator;
        boolean z2 = (validator == null || !(validator instanceof AbstractValidator) || Strings.isNullOrEmpty(((AbstractValidator) validator).getErrorMessage())) ? false : true;
        if (str == null) {
            str = z2 ? ((AbstractValidator) this.activatedValidator).getErrorMessage() : this.errorMessage;
        }
        setHelperText(str);
        this.textView.setText(this.label);
        this.textView.setTextColor(this.validationColor);
        this.editText.setTextColor(this.validationColor);
        this.textView.setVisibility(0);
        if (z && !this.isNotValidShown) {
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R$anim.txt_go_up));
        }
        this.editTextLayout.setBackgroundResource(this.errorBackgroundId);
        boolean z3 = this.isNotValidShown;
        this.isNotValidShown = true;
        this.isLabelShown = false;
        this.valid = false;
        String contentDescriptionWithEditTextMessage = setContentDescriptionWithEditTextMessage();
        if (z3 || !this.enableAnnounceForAccessibilityOnError) {
            return;
        }
        announceForAccessibility(contentDescriptionWithEditTextMessage);
    }

    public void clearWithoutAnnouncingAccessibilityError() {
        boolean z = this.enableAnnounceForAccessibilityOnError;
        setEnableAnnounceForAccessibilityOnError(false);
        clear();
        setEnableAnnounceForAccessibilityOnError(z);
    }

    public void clear() {
        this.editText.setText("");
        setHelperText(null);
    }

    private void showLabel() {
        setHelperText(null);
        if (this.isLabelShown) {
            return;
        }
        this.textView.setText(this.label);
        this.textView.setTextColor(this.hint_color);
        this.textView.setVisibility(0);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R$anim.txt_go_up));
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLabel() {
        setHelperText(null);
        if (this.textView.getVisibility() != 4) {
            this.textView.setText(this.label);
            this.textView.setVisibility(4);
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R$anim.txt_go_down));
            updateBackground();
            this.isLabelShown = false;
            this.isNotValidShown = false;
            setContentDescriptionWithEditTextMessage();
        }
    }

    private void createDefaultLayout() {
        this.editText.setGravity(51);
        this.textView.setGravity(3);
        this.textView.setPadding(0, 0, 5, 0);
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

    public int getMaxLength() {
        return this.maxLength;
    }

    public void setMaxLength(int i) {
        this.maxLength = i;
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

    public void setContentLabel(String str) {
        this.contentLabel = str;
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
        if (!Strings.isNullOrEmpty(this.helperText)) {
            this.helperTextView.setText(this.helperText);
            this.helperTextView.setEnabled(z);
            this.helperTextView.setVisibility(0);
            this.helperTextView.setTextSize(10.0f);
            this.helperTextView.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
            setContentDescriptionWithEditTextMessage();
        } else {
            this.helperTextView.setVisibility(8);
        }
        EditText editText = this.editText;
        if (editText != null) {
            editText.setEnabled(z);
            setEditTextAppearance();
            showClearButton(z && !TextUtils.isEmpty(this.editText.getText()));
            if (z) {
                this.editText.setPadding(0, 3, 0, 0);
                updateBackground();
            } else {
                this.editTextLayout.setBackgroundColor(0);
                this.editText.setPadding(0, 3, 0, 0);
            }
        }
        if (this.isNotValidShown) {
            return;
        }
        setContentDescriptionWithEditTextMessage();
    }

    protected void updateBackground() {
        if (this.editText.hasFocus()) {
            this.editTextLayout.setBackgroundResource(this.activeBackgroundId);
        } else {
            this.editTextLayout.setBackgroundResource(this.defaultBackgroundId);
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
        if (!Strings.isNullOrEmpty(str)) {
            this.helperText = str;
            this.helperTextView.setText(str);
            this.helperTextView.setEnabled(this.enabled);
            this.helperTextView.setVisibility(0);
            this.helperTextView.setTextSize(10.0f);
            this.helperTextView.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
            setContentDescriptionWithEditTextMessage();
            return;
        }
        this.helperTextView.setVisibility(8);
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

    public void setEditTextStyle() {
        this.editText.setTypeface(ResourcesCompat.getFont(this.context, R$font.inspire_roman));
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

    public void setEditTextIdForAutomation(int i) {
        this.editText.setId(i);
    }

    private String labelWithoutEndAsterisk() {
        String str = this.contentLabel;
        return ((str == null || str.isEmpty()) ? this.label : this.contentLabel).replace("\\*$", "");
    }
}
