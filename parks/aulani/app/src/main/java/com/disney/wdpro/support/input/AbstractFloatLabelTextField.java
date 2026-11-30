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
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class AbstractFloatLabelTextField extends LinearLayout {
    private static final String ASTERISK = "*";
    private static final String DEF_PACKAGE = "android";
    private static final String DEF_TYPE = "drawable";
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
    private int hintColor;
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
    private List<View.OnFocusChangeListener> onFocusChangeListeners;
    private boolean preventAddingEditTextOnAccessibility;
    private boolean preventAddingLabelOnAccessibility;
    private boolean replaceAsteriskEnabled;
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

    public interface ValidationFieldListener {
        void onValidationErrorFired();
    }

    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder builder) {
    }

    protected void appendAccessibilityTextAtTheEnd(ContentDescriptionBuilder builder) {
    }

    protected void appendAccessibilityTextBeforeRequired(ContentDescriptionBuilder builder) {
    }

    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder builder) {
    }

    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 1;
    }

    public enum TextViewDrawableSides {
        TEXTVIEW_DRAWABLE_LEFT(0),
        TEXTVIEW_DRAWABLE_TOP(1),
        TEXTVIEW_DRAWABLE_RIGHT(2),
        TEXTVIEW_DRAWABLE_BOTTOM(3);

        private int side;

        TextViewDrawableSides(int side) {
            this.side = side;
        }

        public int getSideIndex() {
            return this.side;
        }
    }

    public AbstractFloatLabelTextField(Context context) {
        super(context);
        this.hintColor = ResourcesCompat.getColor(getResources(), R.color.text_hint, (Resources.Theme) null);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", DEF_TYPE, DEF_PACKAGE);
        this.imgCloseButton = ResourcesCompat.getDrawable(getResources(), this.clearButtonId, (Resources.Theme) null);
        this.errorBackgroundId = R.drawable.inputlib_default_edit_text_error;
        this.context = context;
        initialize();
        attachListeners();
    }

    public AbstractFloatLabelTextField(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.hintColor = ResourcesCompat.getColor(getResources(), R.color.text_hint, (Resources.Theme) null);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", DEF_TYPE, DEF_PACKAGE);
        this.imgCloseButton = ResourcesCompat.getDrawable(getResources(), this.clearButtonId, (Resources.Theme) null);
        this.errorBackgroundId = R.drawable.inputlib_default_edit_text_error;
        this.context = context;
        getAttributes(attrs);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    public AbstractFloatLabelTextField(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.hintColor = ResourcesCompat.getColor(getResources(), R.color.text_hint, (Resources.Theme) null);
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", DEF_TYPE, DEF_PACKAGE);
        this.imgCloseButton = ResourcesCompat.getDrawable(getResources(), this.clearButtonId, (Resources.Theme) null);
        this.errorBackgroundId = R.drawable.inputlib_default_edit_text_error;
        this.context = context;
        getAttributes(attrs);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    private void getAttributes(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attrs, R.styleable.FloatingLabelTextField);
            try {
                this.isFloatingLabelEnable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isFloatingLabel, true);
                this.isClearButtonEnable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isClearButton, true);
                this.isEmptyAllowed = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isEmptyAllowed, false);
                this.enabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isEnabled, true);
                this.validationColor = typedArrayObtainStyledAttributes.getColor(R.styleable.FloatingLabelTextField_validationColor, -65536);
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(R.styleable.FloatingLabelTextField_labelFocusColor, this.hintColor);
                this.dataType = DataType.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingLabelTextField_dataType, DataType.TEXT.ordinal())];
                this.isNotValidShownOnFocus = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingLabelTextField_isNotValidShownOnFocus, false);
                this.activeBackgroundId = typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingLabelTextField_activeLayoutBackgroundId, getResources().getIdentifier("textfield_multiline_activated_holo_light", DEF_TYPE, DEF_PACKAGE));
                this.defaultBackgroundId = typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingLabelTextField_defaultLayoutBackgroundId, getResources().getIdentifier("textfield_multiline_default_holo_light", DEF_TYPE, DEF_PACKAGE));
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
        this.textView.setText(this.label);
        this.editText.setHint(this.label);
        createDefaultLayout();
        setOrientation(1);
        addView(this.textView);
        createClearButtonWithAccessibility();
        this.editText.setId(this.editTextId);
        addView(this.editTextLayout);
        addView(this.helperTextView);
        this.textView.setVisibility(4);
        setEnabled(this.enabled);
        this.editText.setBackgroundResource(android.R.color.transparent);
        this.editTextLayout.setBackgroundResource(this.defaultBackgroundId);
        showClearButton(true ^ this.editText.getText().toString().isEmpty());
        validate();
        initializeAccessibility();
    }

    protected void attachListeners() {
        attachTextChangedListener();
        attachOnFocusChangedListener();
    }

    private void attachTextChangedListener() {
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                AbstractFloatLabelTextField abstractFloatLabelTextField = AbstractFloatLabelTextField.this;
                abstractFloatLabelTextField.showClearButton(!abstractFloatLabelTextField.editText.getText().toString().isEmpty());
                AbstractFloatLabelTextField.this.displayValidationStatus();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable textEditable) {
                AbstractFloatLabelTextField.this.setEditTextAppearance();
                if (!AbstractFloatLabelTextField.this.isNotValidShown) {
                    AbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage();
                }
                AbstractFloatLabelTextField abstractFloatLabelTextField = AbstractFloatLabelTextField.this;
                abstractFloatLabelTextField.showClearButton(abstractFloatLabelTextField.editText.hasFocus());
            }
        });
    }

    private void attachOnFocusChangedListener() {
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m109x1c0b9edf(view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$attachOnFocusChangedListener$0$com-disney-wdpro-support-input-AbstractFloatLabelTextField, reason: not valid java name */
    /* synthetic */ void m109x1c0b9edf(View view, boolean z) {
        if (z) {
            if (!this.isNotValidShown) {
                this.editTextLayout.setBackgroundResource(this.activeBackgroundId);
            }
            if (!this.editText.getText().toString().isEmpty()) {
                showClearButton(true);
            }
        } else {
            this.editText.setImportantForAccessibility(this.editTextImportantForAccessibility);
            if (validate()) {
                this.editTextLayout.setBackgroundResource(this.defaultBackgroundId);
            } else {
                showNotValid(true ^ this.isNotValidShown);
            }
            showClearButton(false);
        }
        enableInnerElementsAccessibility(z);
        Iterator<View.OnFocusChangeListener> it = this.onFocusChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().onFocusChange(view, z);
        }
    }

    protected void initializeAccessibility() {
        this.editText.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField.2
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                super.onPopulateAccessibilityEvent(host, event);
                if (event.getEventType() == 1) {
                    AbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                }
                host.setContentDescription(new ContentDescriptionBuilder(AbstractFloatLabelTextField.this.context).append(AbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage()).toString());
            }
        });
    }

    protected void enableInnerElementsAccessibility(boolean enable) {
        this.innerElementsAccessibilityEnabled = enable;
        setEditTextImportantForAccessibility(enable ? 1 : 2);
        this.closeButtonView.setImportantForAccessibility(enable ? 1 : 2);
        setImportantForAccessibility(enable ? 2 : 1);
        if (enable) {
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
        imageView.setContentDescription(this.context.getString(R.string.accessibility_clear_button, labelWithoutEndAsterisk()));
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
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m110x4c3fb2d(view);
            }
        });
        this.editTextLayout.addView(this.closeButtonView);
    }

    /* JADX INFO: renamed from: lambda$createClearButtonWithAccessibility$1$com-disney-wdpro-support-input-AbstractFloatLabelTextField, reason: not valid java name */
    /* synthetic */ void m110x4c3fb2d(View view) {
        if (this.isClearButtonEnable) {
            clear();
            showClearButton(false);
            hideLabel();
            enableInnerElementsAccessibility(true);
        }
    }

    public void displayValidationStatus() {
        if (validate()) {
            displayValidationStatusValid();
        } else {
            displayValidationStatusInvalid();
        }
    }

    private void displayValidationStatusValid() {
        String string = this.editText.getText().toString();
        if (string.isEmpty()) {
            hideLabel();
        } else {
            showLabel();
        }
        int editTextImportantForAccessibilityOnFocus = Strings.isNullOrEmpty(string) ? 2 : this.editTextImportantForAccessibility;
        EditText editText = this.editText;
        if (editText.hasFocus() && !this.preventAddingEditTextOnAccessibility) {
            editTextImportantForAccessibilityOnFocus = getEditTextImportantForAccessibilityOnFocus();
        }
        editText.setImportantForAccessibility(editTextImportantForAccessibilityOnFocus);
    }

    private void displayValidationStatusInvalid() {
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
    }

    protected boolean shouldDisplayErrorWhenHasNoFocus() {
        return !this.editText.getText().toString().isEmpty();
    }

    public void addValidator(Validator newValidator) {
        this.validators.add(newValidator);
    }

    public void addFilter(final Character... filters) {
        for (final Character ch : filters) {
            addFilter(new InputFilter() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField$$ExternalSyntheticLambda1
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    return this.f$0.m108xade8712(ch, charSequence, i, i2, spanned, i3, i4);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$addFilter$2$com-disney-wdpro-support-input-AbstractFloatLabelTextField, reason: not valid java name */
    /* synthetic */ CharSequence m108xade8712(Character ch, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (charSequence instanceof SpannableStringBuilder) {
            return filterSpannableStringBuilder(ch, charSequence, i, i2);
        }
        return filterDefault(ch, charSequence, i, i2);
    }

    private CharSequence filterSpannableStringBuilder(Character a, CharSequence source, int start, int end) {
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) source;
        for (int i = end - 1; i >= start; i--) {
            if (source.charAt(i) == a.charValue()) {
                spannableStringBuilder.delete(i, i + 1);
            }
        }
        return source;
    }

    private CharSequence filterDefault(Character a, CharSequence source, int start, int end) {
        StringBuilder sb = new StringBuilder();
        while (start < end) {
            char cCharAt = source.charAt(start);
            if (source.charAt(start) != a.charValue()) {
                sb.append(cCharAt);
            }
            start++;
        }
        return sb.toString();
    }

    public void addFilter(InputFilter filter) {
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
        inputFilterArr[i] = filter;
        this.editText.setFilters(inputFilterArr);
    }

    public void clearFilters() {
        this.editText.setFilters(EMPTY_ARRAY_FILTERS);
    }

    public void clearValidators() {
        this.validators.clear();
    }

    public void showNotValid(boolean animationEnabled) {
        Validator validator = this.activatedValidator;
        this.textView.setText((!(validator instanceof AbstractValidator) || Strings.isNullOrEmpty(((AbstractValidator) validator).getErrorMessage())) ? this.errorMessage : ((AbstractValidator) this.activatedValidator).getErrorMessage());
        this.textView.setTextColor(this.validationColor);
        this.textView.setVisibility(0);
        if (animationEnabled && !this.isNotValidShown) {
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.txt_go_up));
        }
        this.editTextLayout.setBackgroundResource(this.errorBackgroundId);
        boolean z = this.isNotValidShown;
        this.isNotValidShown = true;
        this.isLabelShown = false;
        this.valid = false;
        String contentDescriptionWithEditTextMessage = setContentDescriptionWithEditTextMessage();
        if (!z && this.enableAnnounceForAccessibilityOnError) {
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
    }

    private void showLabel() {
        if (this.isLabelShown) {
            return;
        }
        this.textView.setText(this.label);
        this.textView.setTextColor(this.hintColor);
        this.textView.setVisibility(0);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.txt_go_up));
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public void showLabelWithAnimationOff() {
        if (this.isLabelShown) {
            return;
        }
        this.textView.setText(this.label);
        this.textView.setTextColor(this.hintColor);
        this.textView.setVisibility(0);
        this.textView.clearAnimation();
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public void showLabelOnClearButton() {
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.input.AbstractFloatLabelTextField$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m111x7f21d047(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showLabelOnClearButton$3$com-disney-wdpro-support-input-AbstractFloatLabelTextField, reason: not valid java name */
    /* synthetic */ void m111x7f21d047(View view) {
        if (this.isClearButtonEnable) {
            clear();
            showClearButton(false);
            showLabelWithAnimationOff();
        }
    }

    private void hideLabel() {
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

    private void createDefaultLayout() {
        this.editText.setGravity(51);
        this.textView.setGravity(3);
        this.textView.setPadding(5, 0, 5, 0);
    }

    protected void showClearButton(boolean show) {
        boolean z = this.isClearButtonEnable && show;
        this.closeButtonView.setVisibility(z ? 0 : 4);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.editText.getLayoutParams();
        if (z) {
            layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.img_close_button_size), 0);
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

    public boolean isPreventAddingLabelOnAccessibility() {
        return this.preventAddingLabelOnAccessibility;
    }

    public void setMinLength(int minLength) {
        this.minLength = minLength;
    }

    public int getMaxLenght() {
        return this.maxLenght;
    }

    public void setMaxLenght(int maxLenght) {
        this.maxLenght = maxLenght;
    }

    public boolean isFloatingLabelEnable() {
        return this.isFloatingLabelEnable;
    }

    public void setFloatingLabelEnable(boolean isFloatingLabelEnable) {
        this.isFloatingLabelEnable = isFloatingLabelEnable;
    }

    public boolean isClearButtonEnable() {
        return this.isClearButtonEnable;
    }

    public void setClearButtonEnable(boolean isClearButtonEnable) {
        this.isClearButtonEnable = isClearButtonEnable;
        showClearButton(!this.editText.getText().toString().isEmpty());
    }

    public DataType getDataType() {
        return this.dataType;
    }

    public List<Validator> getValidators() {
        return this.validators;
    }

    public void setValidators(List<Validator> validators) {
        this.validators = validators;
    }

    public String getLabel() {
        return this.label;
    }

    public void setLabel(String label) {
        this.label = label;
        this.editText.setHint(label);
        refreshFloatingLabel();
        setContentDescriptionWithEditTextMessage();
        setContentDescriptionForCloseButton();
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

    public void setEmptyAllowed(boolean isEmptyAllowed) {
        this.isEmptyAllowed = isEmptyAllowed;
    }

    public EditText getEditText() {
        return this.editText;
    }

    public TextView getTextView() {
        return this.textView;
    }

    public void setEditText(EditText editText) {
        this.editText = editText;
    }

    public String getLastFiredErrorMessage() {
        Validator validator = this.activatedValidator;
        return validator instanceof AbstractValidator ? ((AbstractValidator) validator).getErrorMessage() : this.errorMessage;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public int getValidationColor() {
        return this.validationColor;
    }

    public void setValidationColor(int validationColor) {
        this.validationColor = validationColor;
    }

    public int getLabelFocusColor() {
        return this.labelFocusColor;
    }

    public void setLabelFocusColor(int labelFocusColor) {
        this.labelFocusColor = labelFocusColor;
    }

    public int getErrorBackgroundId() {
        return this.errorBackgroundId;
    }

    public void setErrorBackgroundId(int errorBackgroundId) {
        this.errorBackgroundId = errorBackgroundId;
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

    public void setContentDescriptionPrefix(String contentDescriptionPrefix) {
        this.contentDescriptionPrefix = contentDescriptionPrefix;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        this.helperTextView.setEnabled(enabled);
        int i = R.style.Avenir_Roman_C2_I;
        if (enabled) {
            i = R.style.Avenir_Roman_C2_D;
        }
        this.helperTextView.setTextAppearance(i);
        this.helperTextView.setTypeface(DisneyFonts.getAvenirRomanTypeface(this.context));
        EditText editText = this.editText;
        if (editText != null) {
            editText.setEnabled(enabled);
            setEditTextAppearance();
            showClearButton(enabled && !TextUtils.isEmpty(this.editText.getText()));
            if (enabled) {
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
                i = R.style.Avenir_Roman_B2_L;
            } else {
                i = R.style.Avenir_Roman_B2_D;
            }
        } else {
            i = R.style.Avenir_Roman_B2_I;
        }
        this.editText.setTextAppearance(i);
        this.editText.setTypeface(DisneyFonts.getAvenirRomanTypeface(this.context));
        this.editText.setHintTextColor(ResourcesCompat.getColor(getResources(), this.enabled ? R.color.text_light_gray : R.color.text_disabled, (Resources.Theme) null));
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return getEditText() != null && getEditText().isEnabled();
    }

    protected EditText initializeEditText(Context context) {
        return new DisneyEditText(context);
    }

    public void setText(String text) {
        this.editText.setText(text);
        this.editText.setVisibility(0);
        setContentDescriptionWithEditTextMessage();
    }

    public void setHelperText(String helperText) {
        if (Strings.isNullOrEmpty(helperText)) {
            return;
        }
        this.helperText = helperText;
        this.helperTextView.setText(helperText);
        this.helperTextView.setEnabled(this.enabled);
        this.helperTextView.setVisibility(0);
        int i = R.style.Avenir_Roman_C2_I;
        if (this.enabled) {
            i = R.style.Avenir_Roman_C2_D;
        }
        this.helperTextView.setTextAppearance(i);
        this.helperTextView.setTypeface(DisneyFonts.getAvenirRomanTypeface(this.context));
        setContentDescriptionWithEditTextMessage();
    }

    public String setContentDescriptionWithEditTextMessage() {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        ContentDescriptionBuilder contentDescriptionBuilder2 = new ContentDescriptionBuilder(getContext());
        appendAccessibilityTextAtTheBeginning(contentDescriptionBuilder);
        String str = this.contentDescriptionPrefix;
        if (str != null) {
            contentDescriptionBuilder.appendWithSeparator(str);
        }
        setRequiredToAccessibility(contentDescriptionBuilder);
        if (!Strings.isNullOrEmpty(this.helperText)) {
            contentDescriptionBuilder.appendWithSeparator(this.helperText);
        }
        appendAccessibilityTextBeforeValue(contentDescriptionBuilder);
        if (this.enableAnnounceForAccessibilityOnError && this.isNotValidShown) {
            setAccessibilityErrorMsg(contentDescriptionBuilder);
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

    private void setRequiredToAccessibility(ContentDescriptionBuilder mainBuilder) {
        if (this.addRequiredToAccessibility) {
            mainBuilder.appendWithSeparator(this.preventAddingLabelOnAccessibility ? "" : this.label);
            appendAccessibilityTextBeforeRequired(mainBuilder);
            mainBuilder.append(R.string.accessibility_required_for_asterisk);
        } else if (this.replaceAsteriskEnabled) {
            mainBuilder.appendWithSeparator(this.preventAddingLabelOnAccessibility ? "" : labelWithoutEndAsterisk());
            appendAccessibilityTextBeforeRequired(mainBuilder);
            mainBuilder.append(R.string.accessibility_required_for_asterisk);
        } else {
            mainBuilder.appendWithSeparator(this.preventAddingLabelOnAccessibility ? "" : this.label);
            appendAccessibilityTextBeforeRequired(mainBuilder);
        }
    }

    private void setAccessibilityErrorMsg(ContentDescriptionBuilder mainBuilder) {
        Validator validator = this.activatedValidator;
        boolean z = (validator instanceof AbstractValidator) && !Strings.isNullOrEmpty(((AbstractValidator) validator).getErrorMessage());
        String errorMessage = z ? ((AbstractValidator) this.activatedValidator).getErrorMessage() : this.errorMessage;
        if (z && !Strings.isNullOrEmpty(((AbstractValidator) this.activatedValidator).getAccessibilityErrorMessage())) {
            mainBuilder.appendWithSeparator(((AbstractValidator) this.activatedValidator).getAccessibilityErrorMessage());
        } else if (!TextUtils.isEmpty(this.announceForAccessibilityErrorPrefix)) {
            mainBuilder.appendWithSeparator(this.context.getString(R.string.accessibility_error_msg_with_prefix, this.announceForAccessibilityErrorPrefix.toString()));
        } else {
            mainBuilder.appendWithSeparator(this.context.getString(R.string.accessibility_error_msg_with_prefix, errorMessage));
        }
    }

    protected String getContentDescriptionForEditText() {
        return this.editText.getText().toString();
    }

    public void setIsNotValidShownOnFocus(boolean isNotValidShownOnFocus) {
        this.isNotValidShownOnFocus = isNotValidShownOnFocus;
    }

    public void addOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    public void clearOnFocusChangeListeners() {
        this.onFocusChangeListeners.clear();
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        super.setClickable(clickable);
        showClearButton(clickable);
        this.editText.setClickable(clickable);
    }

    public void showOneTimeError(String temporalErrorMsg) {
        displayValidationStatus();
        String errorMessage = getErrorMessage();
        setErrorMessage(temporalErrorMsg);
        showNotValid(true);
        setErrorMessage(errorMessage);
    }

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(int resource) {
        setLabelAnnounceForAccessibilityOnErrorPrefix(this.context.getString(resource));
    }

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public void setEnableAnnounceForAccessibilityOnError(boolean enabled) {
        this.enableAnnounceForAccessibilityOnError = enabled;
    }

    public void setReplaceAsteriskEnabled(boolean enabled) {
        this.replaceAsteriskEnabled = enabled;
    }

    public void setLabelImportantForAccessibility(int mode) {
        this.textView.setImportantForAccessibility(mode);
    }

    public void setEditTextImportantForAccessibility(int mode) {
        this.editTextImportantForAccessibility = mode;
        this.editText.setImportantForAccessibility(mode);
    }

    public void setEditTextStyle(int style) {
        setEditTextStyle(style, R.font.avenir_black);
    }

    public void setEditTextStyle(int style, int font) {
        this.editText.setTextAppearance(style);
        this.editText.setTypeface(DisneyFonts.getTypeface(this.context, font));
    }

    public void setLabelStyle(int style) {
        setLabelStyle(style, R.font.avenir_black);
    }

    public void setLabelStyle(int style, int font) {
        this.textView.setTextAppearance(style);
        this.textView.setTypeface(DisneyFonts.getTypeface(this.context, font));
    }

    public void setPreventAddingLabelOnAccessibility(boolean preventAddingLabelOnAccessibility) {
        this.preventAddingLabelOnAccessibility = preventAddingLabelOnAccessibility;
    }

    public void setValidationFieldListener(ValidationFieldListener validationFieldListener) {
        this.validationFieldListener = validationFieldListener;
    }

    public void setEditTextIdForAutomation(int id) {
        this.editText.setId(id);
    }

    public void setContentDescriptionEditTextForAutomation(String contentDesc) {
        this.editText.setContentDescription(contentDesc);
    }

    public void setButtonIdForAutomation(int id) {
        this.closeButtonView.setId(id);
    }

    private String labelWithoutEndAsterisk() {
        return this.label.replaceAll(REGEX_FOR_END_ASTERISK, "");
    }

    private void setContentDescriptionForCloseButton() {
        ImageView imageView = this.closeButtonView;
        if (imageView != null) {
            imageView.setContentDescription(this.context.getString(R.string.accessibility_clear_button, labelWithoutEndAsterisk()));
        }
    }
}
