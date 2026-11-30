package com.disney.wdpro.support.input;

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
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.base.Strings;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public abstract class AbstractFloatLabelTextField extends LinearLayout {
    private static final String ASTERISK = "*";
    private static final InputFilter[] EMPTY_ARRAY_FILTERS = new InputFilter[0];
    private static final String EMPTY_STRING = "";
    private static final String REGEX_FOR_END_ASTERISK = "\\*$";
    private Validator activatedValidator;
    private int activeBackgroundId;
    private boolean addRequiredToAccessibility;
    private CharSequence announceForAccessibilityErrorPrefix;
    private int clearButtonId;
    protected ImageView closeButtonView;
    private String contentDescriptionPrefix;
    private Context context;
    private DataType dataType;
    protected int defaultBackgroundId;
    private int defaultLeftPadding;
    private EditBackgroundType editBackgroundType;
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
    private int maxLenght;
    private int minLength;
    private boolean nextStepArrowEnabled;
    private List<View.OnFocusChangeListener> onFocusChangeListeners;
    private boolean preventAddingEditTextOnAccessibility;
    private boolean preventAddingLabelOnAccessibility;
    private boolean replaceAsteriskEnabled;
    private ImageView tableCellArrowView;
    private String textForAccessibility;
    private TextView textView;
    private boolean valid;
    private int validationColor;
    private ValidationFieldListener validationFieldListener;
    private List<Validator> validators;

    public enum DataType {
        TEXT,
        ALPHANUMERIC,
        NUMERIC,
        NAME,
        PASSWORD
    }

    public enum EditBackgroundType {
        NORMAL,
        ROUND_CORNER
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

    public AbstractFloatLabelTextField(Context context) {
        super(context);
        this.hint_color = getResources().getColor(R.color.text_hint);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", "drawable", "android");
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.defaultBackgroundId = getResources().getIdentifier("textfield_multiline_default_holo_light", "drawable", "android");
        this.activeBackgroundId = getResources().getIdentifier("textfield_multiline_activated_holo_light", "drawable", "android");
        this.errorBackgroundId = R.drawable.inputlib_default_edit_text_error;
        this.context = context;
        initialize();
        attachListeners();
    }

    public AbstractFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hint_color = getResources().getColor(R.color.text_hint);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", "drawable", "android");
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.defaultBackgroundId = getResources().getIdentifier("textfield_multiline_default_holo_light", "drawable", "android");
        this.activeBackgroundId = getResources().getIdentifier("textfield_multiline_activated_holo_light", "drawable", "android");
        this.errorBackgroundId = R.drawable.inputlib_default_edit_text_error;
        this.context = context;
        getAttributes(attributeSet);
        if (EditBackgroundType.ROUND_CORNER.equals(this.editBackgroundType)) {
            int i = R.drawable.round_corner_edittext_background;
            this.defaultBackgroundId = i;
            this.activeBackgroundId = i;
            this.errorBackgroundId = R.drawable.round_corner_edittext_error_background;
        }
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    public AbstractFloatLabelTextField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hint_color = getResources().getColor(R.color.text_hint);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", "drawable", "android");
        this.imgCloseButton = getResources().getDrawable(this.clearButtonId);
        this.defaultBackgroundId = getResources().getIdentifier("textfield_multiline_default_holo_light", "drawable", "android");
        this.activeBackgroundId = getResources().getIdentifier("textfield_multiline_activated_holo_light", "drawable", "android");
        this.errorBackgroundId = R.drawable.inputlib_default_edit_text_error;
        this.context = context;
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    private void addEditText() {
        createClearButtonWithAccessibility();
        this.editText.setId(this.editTextId);
        addView(this.editTextLayout);
        addView(this.helperTextView);
    }

    private void addTextView() {
        this.textView.setText(this.label);
        this.editText.setHint(this.label);
        addView(this.textView);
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
        imageView.setContentDescription(this.context.getString(R.string.accessibility_clear_button));
        this.closeButtonView.setImportantForAccessibility(1);
        this.closeButtonView.setImageDrawable(this.imgCloseButton);
        this.closeButtonView.setBackgroundResource(android.R.color.transparent);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.img_close_button_size), getResources().getDimensionPixelSize(R.dimen.img_close_button_size));
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, this.editText.getId());
        this.closeButtonView.setLayoutParams(layoutParams2);
        this.closeButtonView.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.padding_bottom_close_button_size));
        this.closeButtonView.setClickable(true);
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.4
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                AbstractFloatLabelTextField abstractFloatLabelTextField = AbstractFloatLabelTextField.this;
                if (abstractFloatLabelTextField.isClearButtonEnable) {
                    abstractFloatLabelTextField.clear();
                    AbstractFloatLabelTextField.this.showClearButton(false);
                    AbstractFloatLabelTextField.this.hideLabel();
                    AbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.editTextLayout.addView(this.closeButtonView);
        if (this.nextStepArrowEnabled) {
            createTableCellArrow();
        }
    }

    private void createDefaultLayout() {
        this.editText.setGravity(51);
        this.textView.setGravity(3);
        this.textView.setPadding(5, 0, 5, 0);
    }

    private void createTableCellArrow() {
        ImageView imageView = new ImageView(this.context);
        this.tableCellArrowView = imageView;
        imageView.setContentDescription(this.context.getString(R.string.accessibility_clear_button));
        this.tableCellArrowView.setImportantForAccessibility(1);
        this.tableCellArrowView.setImageDrawable(getResources().getDrawable(R.drawable.table_cell_arrow));
        this.tableCellArrowView.setBackgroundResource(android.R.color.transparent);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.img_close_button_size), getResources().getDimensionPixelSize(R.dimen.img_close_button_size));
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.addRule(1, this.editText.getId());
        this.tableCellArrowView.setLayoutParams(layoutParams);
        this.tableCellArrowView.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.padding_bottom_close_button_size));
        this.editTextLayout.addView(this.tableCellArrowView);
    }

    private int dpToPx(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableInnerElementsAccessibility(boolean z) {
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

    private void getAttributes(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, R.styleable.FloatingLabelTextField);
            try {
                this.isFloatingLabelEnable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isFloatingLabel, true);
                this.isClearButtonEnable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isClearButton, true);
                this.isEmptyAllowed = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isEmptyAllowed, false);
                this.enabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isEnabled, true);
                this.validationColor = typedArrayObtainStyledAttributes.getColor(R.styleable.FloatingLabelTextField_validationColor, -65536);
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(R.styleable.FloatingLabelTextField_labelFocusColor, this.hint_color);
                this.dataType = DataType.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingLabelTextField_dataType, DataType.TEXT.ordinal())];
                this.isNotValidShownOnFocus = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isNotValidShownOnFocus, false);
                String string = typedArrayObtainStyledAttributes.getString(R.styleable.FloatingLabelTextField_floatingLabel);
                this.label = string;
                if (string == null) {
                    this.label = this.context.getString(R.string.default_label);
                }
                String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.FloatingLabelTextField_validationMessage);
                this.errorMessage = string2;
                if (string2 == null) {
                    this.errorMessage = this.context.getString(R.string.default_validation_error_message, this.label.toLowerCase(Locale.US));
                }
                this.enableAnnounceForAccessibilityOnError = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isAccessibilityOnErrorEnabled, false);
                this.replaceAsteriskEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_enableReplacingFinalLabelAsteriskWithRequired, false);
                this.preventAddingEditTextOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_preventAddingEditTextOnAccessibility, false);
                this.preventAddingLabelOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_preventAddingLabelOnAccessibility, false);
                this.announceForAccessibilityErrorPrefix = typedArrayObtainStyledAttributes.getString(R.styleable.FloatingLabelTextField_announceForAccessibilityErrorPrefix);
                this.helperText = typedArrayObtainStyledAttributes.getString(R.styleable.FloatingLabelTextField_helperText);
                this.addRequiredToAccessibility = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_addRequiredToAccessibility, false);
                this.textForAccessibility = typedArrayObtainStyledAttributes.getString(R.styleable.FloatingLabelTextField_textForAccessibility);
                this.editTextId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.FloatingLabelTextField_editTextId, -1);
                this.editBackgroundType = EditBackgroundType.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingLabelTextField_editBackgroundType, EditBackgroundType.NORMAL.ordinal())];
                this.nextStepArrowEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_nextStepArrowEnabled, false);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLabel() {
        if (this.textView.getVisibility() != 4) {
            this.textView.setText(this.label);
            this.textView.setVisibility(4);
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.txt_go_down));
            updateBackground();
            this.isLabelShown = false;
            this.isNotValidShown = false;
            setContentDescriptionWithEditTextMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEditTextAppearance() {
        int i;
        if (this.enabled) {
            i = Strings.isNullOrEmpty(this.editText.getText().toString()) ? R.style.Avenir_Roman_B2_L : R.style.Avenir_Roman_B2_D;
        } else {
            i = R.style.Avenir_Roman_B2_I;
        }
        this.editText.setTextAppearance(this.context, i);
        this.editText.setTypeface(DisneyFonts.getAvenirRomanTypeface(this.context));
        this.editText.setHintTextColor(getResources().getColor(this.enabled ? R.color.text_light_gray : R.color.text_disabled));
    }

    private void showLabel() {
        if (this.isLabelShown || EditBackgroundType.ROUND_CORNER.equals(getEditBackgroundType())) {
            return;
        }
        this.textView.setText(this.label);
        this.textView.setTextColor(this.hint_color);
        this.textView.setVisibility(0);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.txt_go_up));
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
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

    public void addFilter(Character... chArr) {
        for (final Character ch : chArr) {
            addFilter(new InputFilter() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.5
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

    public void addValidator(Validator validator) {
        this.validators.add(validator);
    }

    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected void appendAccessibilityTextAtTheEnd(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected void appendAccessibilityTextBeforeRequired(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder contentDescriptionBuilder) {
    }

    protected void attachListeners() {
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                AbstractFloatLabelTextField.this.setEditTextAppearance();
                if (!AbstractFloatLabelTextField.this.isNotValidShown) {
                    AbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage();
                }
                if (editable.toString().isEmpty()) {
                    return;
                }
                AbstractFloatLabelTextField abstractFloatLabelTextField = AbstractFloatLabelTextField.this;
                abstractFloatLabelTextField.showClearButton(abstractFloatLabelTextField.editText.hasFocus());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AbstractFloatLabelTextField abstractFloatLabelTextField = AbstractFloatLabelTextField.this;
                abstractFloatLabelTextField.showClearButton(!abstractFloatLabelTextField.editText.getText().toString().isEmpty());
                AbstractFloatLabelTextField.this.displayValidationStatus();
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    if (!AbstractFloatLabelTextField.this.isNotValidShown) {
                        AbstractFloatLabelTextField abstractFloatLabelTextField = AbstractFloatLabelTextField.this;
                        abstractFloatLabelTextField.editTextLayout.setBackgroundResource(abstractFloatLabelTextField.activeBackgroundId);
                    }
                    if (!AbstractFloatLabelTextField.this.editText.getText().toString().isEmpty()) {
                        AbstractFloatLabelTextField.this.showClearButton(true);
                    }
                }
                if (!z) {
                    AbstractFloatLabelTextField abstractFloatLabelTextField2 = AbstractFloatLabelTextField.this;
                    abstractFloatLabelTextField2.editText.setImportantForAccessibility(abstractFloatLabelTextField2.editTextImportantForAccessibility);
                    if (AbstractFloatLabelTextField.this.validate()) {
                        AbstractFloatLabelTextField abstractFloatLabelTextField3 = AbstractFloatLabelTextField.this;
                        abstractFloatLabelTextField3.editTextLayout.setBackgroundResource(abstractFloatLabelTextField3.defaultBackgroundId);
                    } else {
                        AbstractFloatLabelTextField abstractFloatLabelTextField4 = AbstractFloatLabelTextField.this;
                        abstractFloatLabelTextField4.showNotValid(true ^ abstractFloatLabelTextField4.isNotValidShown);
                    }
                    AbstractFloatLabelTextField.this.showClearButton(false);
                }
                AbstractFloatLabelTextField.this.enableInnerElementsAccessibility(z);
                Iterator it = AbstractFloatLabelTextField.this.onFocusChangeListeners.iterator();
                while (it.hasNext()) {
                    ((View.OnFocusChangeListener) it.next()).onFocusChange(view, z);
                }
            }
        });
    }

    public void clear() {
        this.editText.setText("");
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
        String string = this.editText.getText().toString();
        if (string.isEmpty()) {
            hideLabel();
        } else {
            showLabel();
        }
        EditText editText = this.editText;
        if (editText.hasFocus() && !this.preventAddingEditTextOnAccessibility) {
            editTextImportantForAccessibilityOnFocus = getEditTextImportantForAccessibilityOnFocus();
        } else if (!Strings.isNullOrEmpty(string)) {
            editTextImportantForAccessibilityOnFocus = this.editTextImportantForAccessibility;
        }
        editText.setImportantForAccessibility(editTextImportantForAccessibilityOnFocus);
    }

    protected String getContentDescriptionForEditText() {
        return this.editText.getText().toString();
    }

    public DataType getDataType() {
        return this.dataType;
    }

    public EditBackgroundType getEditBackgroundType() {
        return this.editBackgroundType;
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
        Validator validator = this.activatedValidator;
        return (validator == null || !(validator instanceof AbstractValidator)) ? this.errorMessage : ((AbstractValidator) validator).getErrorMessage();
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

    public List<Validator> getValidators() {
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
        layoutParams.setMargins(0, ViewUtil.convertDpToPixel(6.0f, this.context), 0, 0);
        this.textView.setLayoutParams(layoutParams);
        this.textView.setTextSize(0, getResources().getDimension(R.dimen.font_size_12));
        this.textView.setImportantForAccessibility(2);
        this.textView.setTypeface(DisneyFonts.getAvenirBlackTypeface(this.context));
        this.editText = initializeEditText(this.context);
        setEditTextImportantForAccessibility(2);
        this.defaultLeftPadding = this.editText.getPaddingLeft();
        Drawable drawable = this.imgCloseButton;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.imgCloseButton.getIntrinsicHeight());
        this.helperTextView = new TextView(this.context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        Resources resources = this.context.getResources();
        layoutParams2.setMargins(resources.getDimensionPixelSize(R.dimen.margin_large), resources.getDimensionPixelSize(R.dimen.margin_normal), 0, 0);
        this.helperTextView.setLayoutParams(layoutParams2);
        this.helperTextView.setImportantForAccessibility(2);
        this.helperTextView.setText(this.helperText);
        this.helperTextView.setVisibility(Strings.isNullOrEmpty(this.helperText) ? 8 : 0);
        setOrientation(1);
        createDefaultLayout();
        if (EditBackgroundType.ROUND_CORNER.equals(this.editBackgroundType)) {
            addEditText();
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.editText.getLayoutParams();
            layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.edit_text_height);
            this.editText.setLayoutParams(layoutParams3);
            this.editText.setGravity(16);
            addView(this.textView);
        } else {
            addTextView();
            addEditText();
        }
        this.textView.setVisibility(4);
        setEnabled(this.enabled);
        this.editText.setBackgroundResource(android.R.color.transparent);
        this.editTextLayout.setBackgroundResource(this.defaultBackgroundId);
        showClearButton(true ^ this.editText.getText().toString().isEmpty());
        validate();
        initializeAccessibility();
    }

    protected void initializeAccessibility() {
        this.editText.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.3
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    AbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                }
                view.setContentDescription(new ContentDescriptionBuilder(AbstractFloatLabelTextField.this.context).append(AbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage()).toString());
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
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        ContentDescriptionBuilder contentDescriptionBuilder2 = new ContentDescriptionBuilder(getContext());
        appendAccessibilityTextAtTheBeginning(contentDescriptionBuilder);
        String str = this.contentDescriptionPrefix;
        if (str != null) {
            contentDescriptionBuilder.appendWithSeparator(str);
        }
        if (this.addRequiredToAccessibility) {
            contentDescriptionBuilder.appendWithSeparator(this.preventAddingLabelOnAccessibility ? "" : this.label);
            appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
            contentDescriptionBuilder.append(R.string.accessibility_required_for_asterisk);
        } else if (z2) {
            contentDescriptionBuilder.appendWithSeparator(this.preventAddingLabelOnAccessibility ? "" : this.label.replaceAll(REGEX_FOR_END_ASTERISK, ""));
            appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
            contentDescriptionBuilder.append(R.string.accessibility_required_for_asterisk);
        } else {
            contentDescriptionBuilder.appendWithSeparator(this.preventAddingLabelOnAccessibility ? "" : this.label);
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
            } else if (TextUtils.isEmpty(this.announceForAccessibilityErrorPrefix)) {
                contentDescriptionBuilder.appendWithSeparator(errorMessage);
            } else {
                contentDescriptionBuilder.appendWithSeparator(this.announceForAccessibilityErrorPrefix.toString());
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
            contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_disabled_suffix);
        } else if (!this.innerElementsAccessibilityEnabled) {
            contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_double_tap_to_activate);
        }
        appendAccessibilityTextAtTheEnd(contentDescriptionBuilder);
        String string = contentDescriptionBuilder.toString();
        setContentDescription(string);
        return string;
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
        setEditTextStyle(i, R.font.avenir_black);
    }

    public void setEditTextStyle(int i, int i2) {
        this.editText.setTextAppearance(this.context, i);
        this.editText.setTypeface(DisneyFonts.getTypeface(this.context, i2));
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
        int i = R.style.Avenir_Roman_C2_I;
        if (z) {
            i = R.style.Avenir_Roman_C2_D;
        }
        this.helperTextView.setTextAppearance(this.context, i);
        this.helperTextView.setTypeface(DisneyFonts.getAvenirRomanTypeface(this.context));
        EditText editText = this.editText;
        if (editText != null) {
            editText.setEnabled(z);
            setEditTextAppearance();
            showClearButton(false);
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
        if (Strings.isNullOrEmpty(str)) {
            return;
        }
        this.helperText = str;
        this.helperTextView.setText(str);
        this.helperTextView.setEnabled(this.enabled);
        this.helperTextView.setVisibility(0);
        int i = R.style.Avenir_Roman_C2_I;
        if (this.enabled) {
            i = R.style.Avenir_Roman_C2_D;
        }
        this.helperTextView.setTextAppearance(this.context, i);
        this.helperTextView.setTypeface(DisneyFonts.getAvenirRomanTypeface(this.context));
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

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public void setLabelFocusColor(int i) {
        this.labelFocusColor = i;
    }

    public void setLabelImportantForAccessibility(int i) {
        this.textView.setImportantForAccessibility(i);
    }

    public void setLabelStyle(int i) {
        setLabelStyle(i, R.font.avenir_black);
    }

    public void setLabelStyle(int i, int i2) {
        this.textView.setTextAppearance(this.context, i);
        this.textView.setTypeface(DisneyFonts.getTypeface(this.context, i2));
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
        setContentDescriptionWithEditTextMessage();
    }

    public void setValidationColor(int i) {
        this.validationColor = i;
    }

    public void setValidationFieldListener(ValidationFieldListener validationFieldListener) {
        this.validationFieldListener = validationFieldListener;
    }

    public void setValidators(List<Validator> list) {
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
            layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.img_close_button_size), 0);
            this.editText.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
            this.editText.setLayoutParams(layoutParams);
        }
    }

    public void showLabelOnClearButton() {
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.6
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                AbstractFloatLabelTextField abstractFloatLabelTextField = AbstractFloatLabelTextField.this;
                if (abstractFloatLabelTextField.isClearButtonEnable) {
                    abstractFloatLabelTextField.clear();
                    AbstractFloatLabelTextField.this.showClearButton(false);
                    AbstractFloatLabelTextField.this.showLabelWithAnimationOff();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    public void showLabelWithAnimationOff() {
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
        Validator validator = this.activatedValidator;
        this.textView.setText((validator == null || !(validator instanceof AbstractValidator) || Strings.isNullOrEmpty(((AbstractValidator) validator).getErrorMessage())) ? this.errorMessage : ((AbstractValidator) this.activatedValidator).getErrorMessage());
        this.textView.setTextColor(this.validationColor);
        this.textView.setVisibility(0);
        if (z && !this.isNotValidShown) {
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.txt_go_up));
        }
        this.editTextLayout.setBackgroundResource(this.errorBackgroundId);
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
}
