package com.disney.wdpro.support.input;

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
import com.disney.wdpro.facility.flex.f0;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractFloatLabelTextField extends LinearLayout {
    private static final String ASTERISK = "*";
    private static final String DEF_PACKAGE = "android";
    private static final String DEF_TYPE = "drawable";
    private static final InputFilter[] EMPTY_ARRAY_FILTERS = new InputFilter[0];
    private static final String EMPTY_STRING = "";
    private static final String REGEX_FOR_END_ASTERISK = "\\*$";
    private com.disney.wdpro.support.input.validation.e activatedValidator;
    private int activeBackgroundId;
    private boolean addRequiredToAccessibility;
    private CharSequence announceForAccessibilityErrorPrefix;
    private String cachedLabelKey;
    private String cachedLabelResolved;
    private int clearButtonId;
    protected ImageView closeButtonView;
    private String contentDescriptionPrefix;
    protected Context context;
    private c dataType;
    protected int defaultBackgroundId;
    private int defaultLeftPadding;
    private int docType;
    protected EditText editText;
    private int editTextId;
    private int editTextImportantForAccessibility;
    protected RelativeLayout editTextLayout;
    private boolean enableAnnounceForAccessibilityOnError;
    private boolean enabled;
    private int errorBackgroundId;
    private String errorMessage;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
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
    private d validationFieldListener;
    private List<com.disney.wdpro.support.input.validation.e> validators;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AbstractFloatLabelTextField.this.setEditTextAppearance();
            if (!AbstractFloatLabelTextField.this.isNotValidShown) {
                AbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage();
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
    }

    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                AbstractFloatLabelTextField.this.enableInnerElementsAccessibility(true);
            }
            view.setContentDescription(new com.disney.wdpro.support.accessibility.d(AbstractFloatLabelTextField.this.context).f(AbstractFloatLabelTextField.this.setContentDescriptionWithEditTextMessage()).toString());
        }
    }

    public enum c {
        TEXT,
        ALPHANUMERIC,
        NUMERIC,
        NAME,
        PASSWORD
    }

    public interface d {
    }

    public AbstractFloatLabelTextField(Context context) {
        super(context);
        this.hintColor = l4.h.d(getResources(), h80.c.text_hint, (Resources.Theme) null);
        this.docType = 0;
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", DEF_TYPE, DEF_PACKAGE);
        this.imgCloseButton = l4.h.f(getResources(), this.clearButtonId, (Resources.Theme) null);
        this.errorBackgroundId = h80.e.inputlib_default_edit_text_error;
        this.context = context;
        initializeGlueText();
        initialize();
        attachListeners();
    }

    private void attachOnFocusChangedListener() {
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.input.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.lambda$attachOnFocusChangedListener$0(view, z);
            }
        });
    }

    private void attachTextChangedListener() {
        this.editText.addTextChangedListener(new a());
    }

    private void createClearButtonWithAccessibility() {
        RelativeLayout relativeLayout = new RelativeLayout(this.context);
        this.editTextLayout = relativeLayout;
        relativeLayout.setImportantForAccessibility(2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        this.editText.setLayoutParams(layoutParams);
        this.editTextLayout.addView(this.editText);
        this.closeButtonView = new ImageView(this.context);
        this.closeButtonView.setContentDescription(com.disney.wdpro.commons.utils.m.e(this.context.getString(h80.l.accessibility_clear_button), new Object[]{labelWithoutEndAsterisk()}));
        this.closeButtonView.setImportantForAccessibility(1);
        this.closeButtonView.setImageDrawable(this.imgCloseButton);
        this.closeButtonView.setBackgroundResource(R.color.transparent);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(getResources().getDimensionPixelSize(h80.d.img_close_button_size), getResources().getDimensionPixelSize(h80.d.img_close_button_size));
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, this.editText.getId());
        this.closeButtonView.setLayoutParams(layoutParams2);
        this.closeButtonView.setPadding(0, 0, 0, getResources().getDimensionPixelSize(h80.d.padding_bottom_close_button_size));
        this.closeButtonView.setClickable(true);
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.input.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$createClearButtonWithAccessibility$1(view);
            }
        });
        this.editTextLayout.addView(this.closeButtonView);
    }

    private void createDefaultLayout() {
        this.editText.setGravity(51);
        this.textView.setGravity(3);
        this.textView.setPadding(5, 0, 5, 0);
    }

    private void displayValidationStatusInvalid() {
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
    }

    private void displayValidationStatusValid() {
        String string = this.editText.getText().toString();
        if (string.isEmpty()) {
            hideLabel();
        } else {
            showLabel();
        }
        int editTextImportantForAccessibilityOnFocus = y.b(string) ? 2 : this.editTextImportantForAccessibility;
        EditText editText = this.editText;
        if (editText.hasFocus() && !this.preventAddingEditTextOnAccessibility) {
            editTextImportantForAccessibilityOnFocus = getEditTextImportantForAccessibilityOnFocus();
        }
        editText.setImportantForAccessibility(editTextImportantForAccessibilityOnFocus);
    }

    private CharSequence filterDefault(Character ch, CharSequence charSequence, int i, int i2) {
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

    private CharSequence filterSpannableStringBuilder(Character ch, CharSequence charSequence, int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (charSequence.charAt(i3) == ch.charValue()) {
                spannableStringBuilder.delete(i3, i3 + 1);
            }
        }
        return charSequence;
    }

    private void getAttributes(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, h80.n.FloatingLabelTextField);
            try {
                this.isFloatingLabelEnable = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_isFloatingLabel, true);
                this.isClearButtonEnable = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_isClearButton, true);
                this.isEmptyAllowed = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_isEmptyAllowed, false);
                this.enabled = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_isEnabled, true);
                this.validationColor = typedArrayObtainStyledAttributes.getColor(h80.n.FloatingLabelTextField_validationColor, -65536);
                this.labelFocusColor = typedArrayObtainStyledAttributes.getColor(h80.n.FloatingLabelTextField_labelFocusColor, this.hintColor);
                this.dataType = c.values()[typedArrayObtainStyledAttributes.getInt(h80.n.FloatingLabelTextField_dataType, c.TEXT.ordinal())];
                this.isNotValidShownOnFocus = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_isNotValidShownOnFocus, false);
                this.activeBackgroundId = typedArrayObtainStyledAttributes.getInt(h80.n.FloatingLabelTextField_activeLayoutBackgroundId, getResources().getIdentifier("textfield_multiline_activated_holo_light", DEF_TYPE, DEF_PACKAGE));
                this.defaultBackgroundId = typedArrayObtainStyledAttributes.getInt(h80.n.FloatingLabelTextField_defaultLayoutBackgroundId, getResources().getIdentifier("textfield_multiline_default_holo_light", DEF_TYPE, DEF_PACKAGE));
                this.docType = typedArrayObtainStyledAttributes.getInt(h80.n.FloatingLabelTextField_gluetextdoc, 0);
                String string = typedArrayObtainStyledAttributes.getString(h80.n.FloatingLabelTextField_floatingLabel);
                this.label = string;
                if (string == null) {
                    this.label = this.context.getString(h80.l.default_label);
                } else {
                    this.label = resolveGlueText(string);
                }
                String string2 = typedArrayObtainStyledAttributes.getString(h80.n.FloatingLabelTextField_validationMessage);
                this.errorMessage = string2;
                if (string2 == null) {
                    this.errorMessage = com.disney.wdpro.commons.utils.m.e(this.context.getString(h80.l.default_validation_error_message), new Object[]{this.label.toLowerCase(Locale.US)});
                } else {
                    this.errorMessage = resolveGlueText(string2);
                }
                this.enableAnnounceForAccessibilityOnError = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_isAccessibilityOnErrorEnabled, false);
                this.replaceAsteriskEnabled = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_enableReplacingFinalLabelAsteriskWithRequired, false);
                this.preventAddingEditTextOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_preventAddingEditTextOnAccessibility, false);
                this.preventAddingLabelOnAccessibility = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_preventAddingLabelOnAccessibility, false);
                this.announceForAccessibilityErrorPrefix = typedArrayObtainStyledAttributes.getString(h80.n.FloatingLabelTextField_announceForAccessibilityErrorPrefix);
                this.helperText = typedArrayObtainStyledAttributes.getString(h80.n.FloatingLabelTextField_helperText);
                this.addRequiredToAccessibility = typedArrayObtainStyledAttributes.getBoolean(h80.n.FloatingLabelTextField_addRequiredToAccessibility, false);
                this.textForAccessibility = typedArrayObtainStyledAttributes.getString(h80.n.FloatingLabelTextField_textForAccessibility);
                this.editTextId = typedArrayObtainStyledAttributes.getResourceId(h80.n.FloatingLabelTextField_editTextId, -1);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private void hideLabel() {
        if (this.textView.getVisibility() != 4) {
            this.textView.setText(this.label);
            this.textView.setVisibility(4);
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, h80.a.txt_go_down));
            updateBackground();
            this.isLabelShown = false;
            this.isNotValidShown = false;
            setContentDescriptionWithEditTextMessage();
        }
    }

    private void initializeGlueText() {
        if (isInEditMode()) {
            return;
        }
        try {
            Object applicationContext = this.context.getApplicationContext();
            if (applicationContext instanceof h80.p) {
                ((h80.p) applicationContext).w().a(this);
            }
        } catch (Exception unused) {
        }
    }

    private String labelWithoutEndAsterisk() {
        return this.label.replaceAll(REGEX_FOR_END_ASTERISK, EMPTY_STRING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CharSequence lambda$addFilter$2(Character ch, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        return charSequence instanceof SpannableStringBuilder ? filterSpannableStringBuilder(ch, charSequence, i, i2) : filterDefault(ch, charSequence, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$attachOnFocusChangedListener$0(View view, boolean z) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createClearButtonWithAccessibility$1(View view) {
        if (this.isClearButtonEnable) {
            clear();
            showClearButton(false);
            hideLabel();
            enableInnerElementsAccessibility(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLabelOnClearButton$3(View view) {
        if (this.isClearButtonEnable) {
            clear();
            showClearButton(false);
            showLabelWithAnimationOff();
        }
    }

    private String resolveGlueText(String str) {
        String str2;
        if (str != null && !str.isEmpty() && this.glueTextUtil != null) {
            if (str.equals(this.cachedLabelKey) && (str2 = this.cachedLabelResolved) != null) {
                return str2;
            }
            if (!str.equals(this.cachedLabelResolved)) {
                String strB = com.disney.wdpro.facility.flex.m.b(this.glueTextUtil, str, this.docType);
                if (!strB.equals(str)) {
                    this.cachedLabelKey = str;
                    this.cachedLabelResolved = strB;
                    return strB;
                }
            }
        }
        return str;
    }

    private void setAccessibilityErrorMsg(com.disney.wdpro.support.accessibility.d dVar) {
        com.disney.wdpro.support.input.validation.e eVar = this.activatedValidator;
        boolean z = (eVar instanceof com.disney.wdpro.support.input.validation.a) && !y.b(((com.disney.wdpro.support.input.validation.a) eVar).getErrorMessage());
        String errorMessage = z ? ((com.disney.wdpro.support.input.validation.a) this.activatedValidator).getErrorMessage() : this.errorMessage;
        if (z && !y.b(((com.disney.wdpro.support.input.validation.a) this.activatedValidator).getAccessibilityErrorMessage())) {
            dVar.m(((com.disney.wdpro.support.input.validation.a) this.activatedValidator).getAccessibilityErrorMessage());
        } else if (TextUtils.isEmpty(this.announceForAccessibilityErrorPrefix)) {
            dVar.m(com.disney.wdpro.commons.utils.m.e(this.context.getString(h80.l.accessibility_error_msg_with_prefix), new Object[]{errorMessage}));
        } else {
            dVar.m(com.disney.wdpro.commons.utils.m.e(this.context.getString(h80.l.accessibility_error_msg_with_prefix), new Object[]{this.announceForAccessibilityErrorPrefix.toString()}));
        }
    }

    private void setContentDescriptionForCloseButton() {
        if (this.closeButtonView != null) {
            this.closeButtonView.setContentDescription(com.disney.wdpro.commons.utils.m.e(this.context.getString(h80.l.accessibility_clear_button), new Object[]{labelWithoutEndAsterisk()}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEditTextAppearance() {
        int i;
        if (this.enabled) {
            i = y.b(this.editText.getText().toString()) ? h80.m.TWDCFont_Light_B2_L : h80.m.TWDCFont_Light_B2_D;
        } else {
            i = h80.m.TWDCFont_Light_B2_I;
        }
        this.editText.setTextAppearance(i);
        this.editText.setTypeface(com.disney.wdpro.support.font.a.e(this.context));
        this.editText.setHintTextColor(l4.h.d(getResources(), this.enabled ? h80.c.text_light_gray : h80.c.text_disabled, (Resources.Theme) null));
    }

    private void setRequiredToAccessibility(com.disney.wdpro.support.accessibility.d dVar) {
        boolean z = this.addRequiredToAccessibility;
        String strLabelWithoutEndAsterisk = EMPTY_STRING;
        if (z) {
            if (!this.preventAddingLabelOnAccessibility) {
                strLabelWithoutEndAsterisk = this.label;
            }
            dVar.m(strLabelWithoutEndAsterisk);
            appendAccessibilityTextBeforeRequired(dVar);
            dVar.f(com.disney.wdpro.commons.utils.m.a(this.context.getString(h80.l.accessibility_required_for_asterisk)));
            return;
        }
        if (!this.replaceAsteriskEnabled) {
            if (!this.preventAddingLabelOnAccessibility) {
                strLabelWithoutEndAsterisk = this.label;
            }
            dVar.m(strLabelWithoutEndAsterisk);
            appendAccessibilityTextBeforeRequired(dVar);
            return;
        }
        if (!this.preventAddingLabelOnAccessibility) {
            strLabelWithoutEndAsterisk = labelWithoutEndAsterisk();
        }
        dVar.m(strLabelWithoutEndAsterisk);
        appendAccessibilityTextBeforeRequired(dVar);
        dVar.f(com.disney.wdpro.commons.utils.m.a(this.context.getString(h80.l.accessibility_required_for_asterisk)));
    }

    private void showLabel() {
        if (this.isLabelShown) {
            return;
        }
        this.textView.setText(this.label);
        this.textView.setTextColor(this.hintColor);
        this.textView.setVisibility(0);
        this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, h80.a.txt_go_up));
        updateBackground();
        this.isLabelShown = true;
        this.isNotValidShown = false;
    }

    public void addFilter(Character... chArr) {
        for (final Character ch : chArr) {
            addFilter(new InputFilter() { // from class: com.disney.wdpro.support.input.b
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    return this.a.lambda$addFilter$2(ch, charSequence, i, i2, spanned, i3, i4);
                }
            });
        }
    }

    public void addOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.onFocusChangeListeners.add(onFocusChangeListener);
    }

    public void addValidator(com.disney.wdpro.support.input.validation.e eVar) {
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
        attachTextChangedListener();
        attachOnFocusChangedListener();
    }

    public void clear() {
        this.editText.setText(EMPTY_STRING);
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
        if (validate()) {
            displayValidationStatusValid();
        } else {
            displayValidationStatusInvalid();
        }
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

    public c getDataType() {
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
        com.disney.wdpro.support.input.validation.e eVar = this.activatedValidator;
        return eVar instanceof com.disney.wdpro.support.input.validation.a ? ((com.disney.wdpro.support.input.validation.a) eVar).getErrorMessage() : this.errorMessage;
    }

    public int getMaxLenght() {
        return this.maxLenght;
    }

    public int getMinLength() {
        return this.minLength;
    }

    public String getText() {
        return (getEditText() == null || getEditText().getText() == null) ? EMPTY_STRING : getEditText().getText().toString();
    }

    public TextView getTextView() {
        return this.textView;
    }

    public int getValidationColor() {
        return this.validationColor;
    }

    public List<com.disney.wdpro.support.input.validation.e> getValidators() {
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
        layoutParams.setMargins(0, f0.f(6.0f, this.context), 0, 0);
        this.textView.setLayoutParams(layoutParams);
        this.textView.setTextSize(0, getResources().getDimension(h80.d.font_size_12));
        this.textView.setImportantForAccessibility(2);
        this.textView.setTypeface(com.disney.wdpro.support.font.a.g(this.context));
        this.editText = initializeEditText(this.context);
        setEditTextImportantForAccessibility(2);
        this.defaultLeftPadding = this.editText.getPaddingLeft();
        Drawable drawable = this.imgCloseButton;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.imgCloseButton.getIntrinsicHeight());
        this.helperTextView = new TextView(this.context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        Resources resources = this.context.getResources();
        layoutParams2.setMargins(resources.getDimensionPixelSize(h80.d.margin_large), resources.getDimensionPixelSize(h80.d.margin_normal), 0, 0);
        this.helperTextView.setLayoutParams(layoutParams2);
        this.helperTextView.setImportantForAccessibility(2);
        this.helperTextView.setText(this.helperText);
        this.helperTextView.setVisibility(y.b(this.helperText) ? 8 : 0);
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
        this.editText.setBackgroundResource(R.color.transparent);
        this.editTextLayout.setBackgroundResource(this.defaultBackgroundId);
        showClearButton(true ^ this.editText.getText().toString().isEmpty());
        validate();
        initializeAccessibility();
    }

    protected void initializeAccessibility() {
        this.editText.setAccessibilityDelegate(new b());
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

    public void setButtonIdForAutomation(int i) {
        this.closeButtonView.setId(i);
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

    public void setContentDescriptionEditTextForAutomation(String str) {
        this.editText.setContentDescription(str);
    }

    public void setContentDescriptionPrefix(String str) {
        this.contentDescriptionPrefix = str;
    }

    public String setContentDescriptionWithEditTextMessage() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(getContext());
        appendAccessibilityTextAtTheBeginning(dVar);
        String str = this.contentDescriptionPrefix;
        if (str != null) {
            dVar.m(str);
        }
        setRequiredToAccessibility(dVar);
        if (!y.b(this.helperText)) {
            dVar.m(this.helperText);
        }
        appendAccessibilityTextBeforeValue(dVar);
        if (this.enableAnnounceForAccessibilityOnError && this.isNotValidShown) {
            setAccessibilityErrorMsg(dVar);
        }
        if (!this.preventAddingEditTextOnAccessibility && getDataType() != c.PASSWORD) {
            String contentDescriptionForEditText = getContentDescriptionForEditText();
            dVar.m(contentDescriptionForEditText);
            dVar2.o(contentDescriptionForEditText);
        } else if (this.preventAddingEditTextOnAccessibility && !y.b(this.textForAccessibility) && !y.b(getContentDescriptionForEditText())) {
            dVar.f(this.textForAccessibility);
        }
        this.editText.setContentDescription(dVar2.toString());
        if (!this.enabled) {
            dVar.m(com.disney.wdpro.commons.utils.m.a(this.context.getString(h80.l.accessibility_disabled_suffix)));
        } else if (!this.innerElementsAccessibilityEnabled) {
            dVar.m(com.disney.wdpro.commons.utils.m.a(this.context.getString(h80.l.cb_accessibility_double_tap_to_activate)));
        }
        appendAccessibilityTextAtTheEnd(dVar);
        String string = dVar.toString();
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
        setEditTextStyle(i, h80.f.twdc_font_roman);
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
        int i = h80.m.TWDCFont_Light_C2_I;
        if (z) {
            i = h80.m.TWDCFont_Light_C2_D;
        }
        this.helperTextView.setTextAppearance(i);
        this.helperTextView.setTypeface(com.disney.wdpro.support.font.a.e(this.context));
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
            return;
        }
        this.helperText = str;
        this.helperTextView.setText(str);
        this.helperTextView.setEnabled(this.enabled);
        this.helperTextView.setVisibility(0);
        int i = h80.m.TWDCFont_Light_C2_I;
        if (this.enabled) {
            i = h80.m.TWDCFont_Light_C2_D;
        }
        this.helperTextView.setTextAppearance(i);
        this.helperTextView.setTypeface(com.disney.wdpro.support.font.a.e(this.context));
        setContentDescriptionWithEditTextMessage();
    }

    public void setIsNotValidShownOnFocus(boolean z) {
        this.isNotValidShownOnFocus = z;
    }

    public void setLabel(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String strResolveGlueText = resolveGlueText(str);
        this.label = strResolveGlueText;
        this.editText.setHint(strResolveGlueText);
        this.errorMessage = com.disney.wdpro.commons.utils.m.e(this.context.getString(h80.l.default_validation_error_message), new Object[]{this.label.toLowerCase(Locale.US)});
        refreshFloatingLabel();
        setContentDescriptionWithEditTextMessage();
        setContentDescriptionForCloseButton();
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
        setLabelStyle(i, h80.f.twdc_font_roman);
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

    public void setValidationFieldListener(d dVar) {
    }

    public void setValidators(List<com.disney.wdpro.support.input.validation.e> list) {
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
            layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(h80.d.img_close_button_size), 0);
            this.editText.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
            this.editText.setLayoutParams(layoutParams);
        }
    }

    public void showLabelOnClearButton() {
        this.closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.input.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$showLabelOnClearButton$3(view);
            }
        });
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

    public void showNotValid(boolean z) {
        com.disney.wdpro.support.input.validation.e eVar = this.activatedValidator;
        this.textView.setText((!(eVar instanceof com.disney.wdpro.support.input.validation.a) || y.b(((com.disney.wdpro.support.input.validation.a) eVar).getErrorMessage())) ? this.errorMessage : ((com.disney.wdpro.support.input.validation.a) this.activatedValidator).getErrorMessage());
        this.textView.setTextColor(this.validationColor);
        this.textView.setVisibility(0);
        if (z && !this.isNotValidShown) {
            this.textView.startAnimation(AnimationUtils.loadAnimation(this.context, h80.a.txt_go_up));
        }
        this.editTextLayout.setBackgroundResource(this.errorBackgroundId);
        boolean z2 = this.isNotValidShown;
        this.isNotValidShown = true;
        this.isLabelShown = false;
        this.valid = false;
        String contentDescriptionWithEditTextMessage = setContentDescriptionWithEditTextMessage();
        if (z2 || !this.enableAnnounceForAccessibilityOnError) {
            return;
        }
        announceForAccessibility(contentDescriptionWithEditTextMessage);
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

    public void setEditTextStyle(int i, int i2) {
        this.editText.setTextAppearance(i);
        this.editText.setTypeface(com.disney.wdpro.support.font.a.h(this.context, i2));
    }

    public void setLabelAnnounceForAccessibilityOnErrorPrefix(CharSequence charSequence) {
        this.announceForAccessibilityErrorPrefix = charSequence;
    }

    public void setLabelStyle(int i, int i2) {
        this.textView.setTextAppearance(i);
        this.textView.setTypeface(com.disney.wdpro.support.font.a.h(this.context, i2));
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

    public AbstractFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hintColor = l4.h.d(getResources(), h80.c.text_hint, (Resources.Theme) null);
        this.docType = 0;
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", DEF_TYPE, DEF_PACKAGE);
        this.imgCloseButton = l4.h.f(getResources(), this.clearButtonId, (Resources.Theme) null);
        this.errorBackgroundId = h80.e.inputlib_default_edit_text_error;
        this.context = context;
        initializeGlueText();
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }

    public AbstractFloatLabelTextField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hintColor = l4.h.d(getResources(), h80.c.text_hint, (Resources.Theme) null);
        this.docType = 0;
        this.clearButtonId = getResources().getIdentifier("ic_clear_holo_light", DEF_TYPE, DEF_PACKAGE);
        this.imgCloseButton = l4.h.f(getResources(), this.clearButtonId, (Resources.Theme) null);
        this.errorBackgroundId = h80.e.inputlib_default_edit_text_error;
        this.context = context;
        initializeGlueText();
        getAttributes(attributeSet);
        if (isInEditMode()) {
            return;
        }
        initialize();
        attachListeners();
    }
}
