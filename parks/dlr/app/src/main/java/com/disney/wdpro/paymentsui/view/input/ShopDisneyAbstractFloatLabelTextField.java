package com.disney.wdpro.paymentsui.view.input;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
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
import com.disney.wdpro.c;
import com.disney.wdpro.d;
import com.disney.wdpro.j;
import com.disney.wdpro.k;
import com.disney.wdpro.l;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.validation.e;
import com.disney.wdpro.support.util.e0;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l4.h;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class ShopDisneyAbstractFloatLabelTextField extends LinearLayout {
    private static final String ASTERISK = "*";
    private static final InputFilter[] EMPTY_ARRAY_FILTERS = new InputFilter[0];
    private static final String EMPTY_STRING = "";
    private static final String REGEX_FOR_END_ASTERISK = "\\*$";
    private e activatedValidator;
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
    private ValidationFieldListener validationFieldListener;
    private List<e> validators;

    public enum DataType {
        TEXT,
        ALPHANUMERIC,
        NUMERIC,
        NAME,
        PASSWORD
    }

    public enum TextViewDrawableSides {
        TEXTVIEW_DRAWABLE_LEFT(0),
        TEXTVIEW_DRAWABLE_TOP(1),
        TEXTVIEW_DRAWABLE_RIGHT(2),
        TEXTVIEW_DRAWABLE_BOTTOM(3);

        private int side;

        TextViewDrawableSides(int i) {
            this.side = i;
        }

        public int getSideIndex() {
            return this.side;
        }
    }

    public interface ValidationFieldListener {
        void onValidationErrorFired();
    }

    public ShopDisneyAbstractFloatLabelTextField(Context context) {
        super(context);
        this.hint_color = getResources().getColor(com.disney.wdpro.b.payment_inspire_label_color);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", "drawable", "android");
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.defaultBackgroundId = d.shop_disney_input_default;
        this.activeBackgroundId = d.shop_disney_input_active;
        this.errorBackgroundId = d.shop_disney_input_error;
        this.context = context;
        initialize();
        attachListeners();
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
        imageView.setContentDescription(this.context.getString(j.accessibility_clear_button, labelWithoutEndAsterisk()));
        this.closeButtonView.setImportantForAccessibility(1);
        this.closeButtonView.setImageDrawable(this.imgCloseButton);
        this.closeButtonView.setBackgroundResource(R.color.transparent);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(getResources().getDimensionPixelSize(c.img_close_button_size), getResources().getDimensionPixelSize(c.img_close_button_size));
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, this.editText.getId());
        this.closeButtonView.setLayoutParams(layoutParams2);
        this.closeButtonView.setPadding(0, 0, 0, getResources().getDimensionPixelSize(c.padding_bottom_close_button_size));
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

    private void createDefaultLayout() {
        this.editText.setGravity(51);
        this.textView.setGravity(3);
        this.textView.setPadding(0, 0, 5, 0);
    }

    private void getAttributes(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, l.FloatingLabelTextField);
            try {
                this.isFloatingLabelEnable = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isFloatingLabel, true);
                this.isClearButtonEnable = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isClearButton, true);
                this.isEmptyAllowed = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isEmptyAllowed, false);
                this.enabled = typedArrayObtainStyledAttributes.getBoolean(l.FloatingLabelTextField_isEnabled, true);
                this.validationColor = typedArrayObtainStyledAttributes.getColor(l.FloatingLabelTextField_validationColor, -65536);
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(l.FloatingLabelTextField_labelFocusColor, getResources().getColor(com.disney.wdpro.b.payment_inspire_label_color));
                this.dataType = DataType.values()[typedArrayObtainStyledAttributes.getInt(l.FloatingLabelTextField_dataType, DataType.TEXT.ordinal())];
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

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLabel() {
        setHelperText(null);
        if (this.textView.getVisibility() != 4) {
            this.textView.setText(this.label);
            this.textView.setVisibility(4);
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, com.disney.wdpro.a.txt_go_down));
            updateBackground();
            this.isLabelShown = false;
            this.isNotValidShown = false;
            setContentDescriptionWithEditTextMessage();
        }
    }

    private String labelWithoutEndAsterisk() {
        String str = this.contentLabel;
        return ((str == null || str.isEmpty()) ? this.label : this.contentLabel).replace(REGEX_FOR_END_ASTERISK, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEditTextAppearance() {
        int i;
        if (this.enabled) {
            i = y.b(this.editText.getText().toString()) ? k.DpayInspireFontStyleRoman_L : k.DpayInspireFontStyleRoman_D;
        } else {
            i = k.DpayInspireFontStyleRoman_I;
        }
        this.editText.setTextAppearance(this.context, i);
        this.editText.setTypeface(h.h(this.context, com.disney.wdpro.e.inspire_roman));
        this.editText.setHintTextColor(getResources().getColor(this.enabled ? com.disney.wdpro.b.text_light_gray : com.disney.wdpro.b.text_disabled));
    }

    private void showLabel() {
        setHelperText(null);
        if (this.isLabelShown) {
            return;
        }
        this.textView.setText(this.label);
        this.textView.setTextColor(this.hint_color);
        this.textView.setVisibility(0);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, com.disney.wdpro.a.txt_go_up));
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public void addFilter(Character... chArr) {
        for (final Character ch : chArr) {
            addFilter(new InputFilter() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.5
                @Override // android.text.InputFilter
                public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    if (charSequence instanceof SpannableStringBuilder) {
                        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
                        for (int i5 = i2 - 1; i5 >= i; i5--) {
                            if (charSequence.charAt(i5) == ch.charValue()) {
                                spannableStringBuilder.delete(i5, i5 + 1);
                            }
                        }
                        return charSequence;
                    }
                    StringBuilder sb = new StringBuilder();
                    while (i < i2) {
                        char cCharAt = charSequence.charAt(i);
                        if (charSequence.charAt(i) != ch.charValue()) {
                            sb.append(cCharAt);
                        }
                        i++;
                    }
                    return sb.toString();
                }
            });
        }
    }

    public void addOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    public void addValidator(e eVar) {
        this.validators.add(eVar);
    }

    protected void appendAccessibilityTextAtTheBeginning(com.disney.wdpro.support.accessibility.d dVar) {
    }

    protected void appendAccessibilityTextAtTheEnd(com.disney.wdpro.support.accessibility.d dVar) {
    }

    protected void appendAccessibilityTextBeforeRequired(com.disney.wdpro.support.accessibility.d dVar) {
    }

    protected void appendAccessibilityTextBeforeValue(com.disney.wdpro.support.accessibility.d dVar) {
    }

    protected void attachListeners() {
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ShopDisneyAbstractFloatLabelTextField.this.setEditTextAppearance();
                if (!ShopDisneyAbstractFloatLabelTextField.this.isNotValidShown) {
                    ShopDisneyAbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage();
                }
                ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField = ShopDisneyAbstractFloatLabelTextField.this;
                shopDisneyAbstractFloatLabelTextField.showClearButton(shopDisneyAbstractFloatLabelTextField.editText.hasFocus());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField = ShopDisneyAbstractFloatLabelTextField.this;
                shopDisneyAbstractFloatLabelTextField.showClearButton(!shopDisneyAbstractFloatLabelTextField.editText.getText().toString().isEmpty());
                ShopDisneyAbstractFloatLabelTextField.this.displayValidationStatus();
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

    public void clear() {
        this.editText.setText("");
        setHelperText(null);
    }

    public void clearFilters() {
        this.editText.setFilters(EMPTY_ARRAY_FILTERS);
    }

    public void clearOnFocusChangeListeners() {
        this.onFocusChangeListeners.clear();
    }

    public void clearValidators() {
        this.validators.clear();
    }

    public void clearWithoutAnnouncingAccessibilityError() {
        boolean z = this.enableAnnounceForAccessibilityOnError;
        setEnableAnnounceForAccessibilityOnError(false);
        clear();
        setEnableAnnounceForAccessibilityOnError(z);
    }

    public void displayValidationStatus() {
        int editTextImportantForAccessibilityOnFocus = 2;
        if (!validate()) {
            if (this.editText.hasFocus()) {
                if (this.isNotValidShownOnFocus) {
                    showNotValid(!this.isNotValidShown);
                } else if (this.editText.getText().toString().isEmpty()) {
                    hideLabel();
                } else {
                    showLabel();
                }
            } else if (shouldDisplayErrorWhenHasNoFocus()) {
                showNotValid(!this.isNotValidShown);
            }
            this.editText.setImportantForAccessibility(2);
            return;
        }
        this.editText.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_card_text));
        String string = this.editText.getText().toString();
        if (string.isEmpty()) {
            hideLabel();
        } else {
            showLabel();
        }
        EditText editText = this.editText;
        if (editText.hasFocus() && !this.preventAddingEditTextOnAccessibility) {
            editTextImportantForAccessibilityOnFocus = getEditTextImportantForAccessibilityOnFocus();
        } else if (!y.b(string)) {
            editTextImportantForAccessibilityOnFocus = this.editTextImportantForAccessibility;
        }
        editText.setImportantForAccessibility(editTextImportantForAccessibilityOnFocus);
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

    protected String getContentDescriptionForEditText() {
        return this.editText.getText().toString();
    }

    public DataType getDataType() {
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

    public int getMaxLength() {
        return this.maxLength;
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

    public List<e> getValidators() {
        return this.validators;
    }

    protected void initialize() {
        this.valid = true;
        this.isNotValidShown = false;
        this.isLabelShown = false;
        this.validators = new ArrayList();
        this.onFocusChangeListeners = new ArrayList();
        this.textView = new TextView(this.context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, e0.d(6.0f, this.context), 0, 5);
        this.textView.setLayoutParams(layoutParams);
        this.textView.setTextSize(0, getResources().getDimension(c.font_size_12));
        this.textView.setImportantForAccessibility(2);
        this.textView.setTypeface(h.h(this.context, com.disney.wdpro.e.inspire_roman));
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
        this.helperTextView.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_error_inspire));
        this.helperTextView.setCompoundDrawablesWithIntrinsicBounds(d.warning_icon_red_sd, 0, 0, 0);
        this.helperTextView.setCompoundDrawablePadding(resources.getDimensionPixelOffset(c.margin_2));
        this.helperTextView.setVisibility(y.b(this.helperText) ? 8 : 0);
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

    protected void initializeAccessibility() {
        this.editText.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.3
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    ShopDisneyAbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                }
                view.setContentDescription(new com.disney.wdpro.support.accessibility.d(ShopDisneyAbstractFloatLabelTextField.this.context).f(ShopDisneyAbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage()).toString());
            }
        });
    }

    protected EditText initializeEditText(Context context) {
        return new DisneyEditText(context);
    }

    public boolean isClearButtonEnable() {
        return this.isClearButtonEnable;
    }

    public boolean isEmptyAllowed() {
        return this.isEmptyAllowed;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return getEditText() != null && getEditText().isEnabled();
    }

    public boolean isFloatingLabelEnable() {
        return this.isFloatingLabelEnable;
    }

    public boolean isPreventAddingLabelOnAccessibility() {
        return this.preventAddingLabelOnAccessibility;
    }

    public boolean isValid() {
        return this.valid;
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

    public void setClearButtonEnable(boolean z) {
        this.isClearButtonEnable = z;
        showClearButton(!this.editText.getText().toString().isEmpty());
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        showClearButton(z);
        this.editText.setClickable(z);
    }

    public void setContentDescriptionPrefix(String str) {
        this.contentDescriptionPrefix = str;
    }

    public String setContentDescriptionWithEditTextMessage() {
        boolean z = false;
        boolean z2 = this.label.contains(ASTERISK) && this.replaceAsteriskEnabled;
        String str = this.contentLabel;
        String str2 = (str == null || str.isEmpty()) ? this.label : this.contentLabel;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(getContext());
        appendAccessibilityTextAtTheBeginning(dVar);
        String str3 = this.contentDescriptionPrefix;
        if (str3 != null) {
            dVar.m(str3);
        }
        if (this.addRequiredToAccessibility) {
            if (this.preventAddingLabelOnAccessibility) {
                str2 = "";
            }
            dVar.m(str2);
            appendAccessibilityTextBeforeRequired(dVar);
            dVar.a(j.accessibility_required_for_asterisk);
        } else if (z2) {
            dVar.m(this.preventAddingLabelOnAccessibility ? "" : labelWithoutEndAsterisk());
            appendAccessibilityTextBeforeRequired(dVar);
            dVar.a(j.accessibility_required_for_asterisk);
        } else {
            if (this.preventAddingLabelOnAccessibility) {
                str2 = "";
            }
            dVar.m(str2);
            appendAccessibilityTextBeforeRequired(dVar);
        }
        if (!y.b(this.helperText)) {
            dVar.m(this.helperText);
        }
        appendAccessibilityTextBeforeValue(dVar);
        if (this.enableAnnounceForAccessibilityOnError && this.isNotValidShown) {
            com.disney.wdpro.support.input.validation.a aVar = this.activatedValidator;
            if (aVar != null && (aVar instanceof com.disney.wdpro.support.input.validation.a) && !y.b(aVar.getErrorMessage())) {
                z = true;
            }
            String errorMessage = z ? this.activatedValidator.getErrorMessage() : this.errorMessage;
            if (z && !y.b(this.activatedValidator.getAccessibilityErrorMessage())) {
                dVar.m(this.activatedValidator.getAccessibilityErrorMessage());
            } else if (TextUtils.isEmpty(this.announceForAccessibilityErrorPrefix)) {
                dVar.m(this.context.getString(j.accessibility_error_msg_with_prefix, errorMessage));
            } else {
                dVar.m(this.context.getString(j.accessibility_error_msg_with_prefix, this.announceForAccessibilityErrorPrefix.toString()));
            }
        }
        if (!this.preventAddingEditTextOnAccessibility && getDataType() != DataType.PASSWORD) {
            String contentDescriptionForEditText = getContentDescriptionForEditText();
            dVar.m(contentDescriptionForEditText);
            dVar2.o(contentDescriptionForEditText);
        } else if (this.preventAddingEditTextOnAccessibility && !y.b(this.textForAccessibility) && !y.b(getContentDescriptionForEditText())) {
            dVar.f(this.textForAccessibility);
        }
        this.editText.setContentDescription(dVar2.toString());
        if (!this.enabled) {
            dVar.k(j.accessibility_disabled_suffix);
        } else if (!this.innerElementsAccessibilityEnabled) {
            dVar.k(j.accessibility_double_tap_to_activate);
        }
        appendAccessibilityTextAtTheEnd(dVar);
        String string = dVar.toString();
        setContentDescription(string);
        return string;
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

    public void setEditTextStyle() {
        this.editText.setTypeface(h.h(this.context, com.disney.wdpro.e.inspire_roman));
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
        if (y.b(this.helperText)) {
            this.helperTextView.setVisibility(8);
        } else {
            this.helperTextView.setText(this.helperText);
            this.helperTextView.setEnabled(z);
            this.helperTextView.setVisibility(0);
            this.helperTextView.setTextSize(10.0f);
            this.helperTextView.setTypeface(h.h(this.context, com.disney.wdpro.e.inspire_roman));
            setContentDescriptionWithEditTextMessage();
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
        if (y.b(str)) {
            this.helperTextView.setVisibility(8);
            return;
        }
        this.helperText = str;
        this.helperTextView.setText(str);
        this.helperTextView.setEnabled(this.enabled);
        this.helperTextView.setVisibility(0);
        this.helperTextView.setTextSize(10.0f);
        this.helperTextView.setTypeface(h.h(this.context, com.disney.wdpro.e.inspire_roman));
        setContentDescriptionWithEditTextMessage();
    }

    public void setIsNotValidShownOnFocus(boolean z) {
        this.isNotValidShownOnFocus = z;
    }

    public void setLabel(String str) {
        this.label = str;
        this.editText.setHint(str);
        refreshFloatingLabel();
        setContentDescriptionWithEditTextMessage();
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
        setLabelStyle(i, com.disney.wdpro.e.inspire_black);
    }

    public void setMaxLength(int i) {
        this.maxLength = i;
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
        setContentDescriptionWithEditTextMessage();
    }

    public void setValidationColor(int i) {
        this.validationColor = i;
    }

    public void setValidationFieldListener(ValidationFieldListener validationFieldListener) {
        this.validationFieldListener = validationFieldListener;
    }

    public void setValidators(List<e> list) {
        this.validators = list;
    }

    protected boolean shouldDisplayErrorWhenHasNoFocus() {
        return !this.editText.getText().toString().isEmpty();
    }

    protected void showClearButton(boolean z) {
        boolean z2 = this.isClearButtonEnable && z;
        this.closeButtonView.setVisibility(z2 ? 0 : 4);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.editText.getLayoutParams();
        if (z2) {
            layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(c.img_close_button_size), 0);
            this.editText.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
            this.editText.setLayoutParams(layoutParams);
        }
    }

    public void showLabelOnClearButton() {
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ShopDisneyAbstractFloatLabelTextField shopDisneyAbstractFloatLabelTextField = ShopDisneyAbstractFloatLabelTextField.this;
                if (shopDisneyAbstractFloatLabelTextField.isClearButtonEnable) {
                    shopDisneyAbstractFloatLabelTextField.clear();
                    ShopDisneyAbstractFloatLabelTextField.this.showClearButton(false);
                    ShopDisneyAbstractFloatLabelTextField.this.showLabelWithAnimationOff();
                }
            }
        });
    }

    public void showLabelWithAnimationOff() {
        setHelperText(null);
        if (this.isLabelShown) {
            return;
        }
        this.textView.setText(this.label);
        this.textView.setTextColor(this.hint_color);
        this.textView.setVisibility(0);
        this.textView.clearAnimation();
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public void showNotValid(boolean z) {
        showNotValid(z, null);
    }

    public void showOneTimeError(String str) {
        displayValidationStatus();
        String errorMessage = getErrorMessage();
        setErrorMessage(str);
        showNotValid(true);
        setErrorMessage(errorMessage);
    }

    protected void updateBackground() {
        if (this.editText.hasFocus()) {
            this.editTextLayout.setBackgroundResource(this.activeBackgroundId);
        } else {
            this.editTextLayout.setBackgroundResource(this.defaultBackgroundId);
        }
    }

    public boolean validate() {
        this.activatedValidator = null;
        String string = this.editText.getText().toString();
        if (string.isEmpty()) {
            this.valid = this.isEmptyAllowed;
        } else {
            List<e> list = this.validators;
            boolean z = list == null || list.isEmpty();
            this.valid = z;
            if (!z) {
                for (e eVar : this.validators) {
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

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public void setLabelStyle(int i, int i2) {
        this.textView.setTextAppearance(this.context, i);
        this.textView.setTypeface(com.disney.wdpro.support.font.a.h(this.context, i2));
    }

    public void showNotValid(boolean z, String str) {
        com.disney.wdpro.support.input.validation.a aVar = this.activatedValidator;
        boolean z2 = (aVar == null || !(aVar instanceof com.disney.wdpro.support.input.validation.a) || y.b(aVar.getErrorMessage())) ? false : true;
        if (str == null) {
            str = z2 ? this.activatedValidator.getErrorMessage() : this.errorMessage;
        }
        setHelperText(str);
        this.textView.setText(this.label);
        this.textView.setTextColor(this.validationColor);
        this.editText.setTextColor(this.validationColor);
        this.textView.setVisibility(0);
        if (z && !this.isNotValidShown) {
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, com.disney.wdpro.a.txt_go_up));
        }
        this.editTextLayout.setBackgroundResource(this.errorBackgroundId);
        boolean z3 = this.isNotValidShown;
        this.isNotValidShown = true;
        this.isLabelShown = false;
        this.valid = false;
        String contentDescriptionWithEditTextMessage = setContentDescriptionWithEditTextMessage();
        if (!z3 && this.enableAnnounceForAccessibilityOnError) {
            announceForAccessibility(contentDescriptionWithEditTextMessage);
        }
        ValidationFieldListener validationFieldListener = this.validationFieldListener;
        if (validationFieldListener != null) {
            validationFieldListener.onValidationErrorFired();
        }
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

    public ShopDisneyAbstractFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hint_color = getResources().getColor(com.disney.wdpro.b.payment_inspire_label_color);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", "drawable", "android");
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.defaultBackgroundId = d.shop_disney_input_default;
        this.activeBackgroundId = d.shop_disney_input_active;
        this.errorBackgroundId = d.shop_disney_input_error;
        this.context = context;
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    public ShopDisneyAbstractFloatLabelTextField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hint_color = getResources().getColor(com.disney.wdpro.b.payment_inspire_label_color);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", "drawable", "android");
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.defaultBackgroundId = d.shop_disney_input_default;
        this.activeBackgroundId = d.shop_disney_input_active;
        this.errorBackgroundId = d.shop_disney_input_error;
        this.context = context;
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }
}
