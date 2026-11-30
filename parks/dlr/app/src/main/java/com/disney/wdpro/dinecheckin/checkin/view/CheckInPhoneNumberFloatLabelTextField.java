package com.disney.wdpro.dinecheckin.checkin.view;

import android.R;
import android.content.Context;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.profile_ui.ui.validation.CountryPhoneValidator;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.util.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0014J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0014J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$InputFieldActions;", "initialize", "", "initializeEditText", "Landroid/widget/EditText;", "attachListeners", "updateBackground", "showNotValid", "animationEnabled", "", "closeKeyboardAndNotify", "setListener", "InputFieldActions", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInPhoneNumberFloatLabelTextField extends FloatLabelTextField {
    public static final int MAX_LENGTH = 14;
    public static final int MAX_LINES = 1;

    @Nullable
    private InputFieldActions listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$InputFieldActions;", "", "onTextEntered", "", CheckInServiceConstantsKt.PROPERTY_PHONE_NUMBER, "", "isValid", "", "onFocusLost", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface InputFieldActions {
        void onFocusLost(@Nullable String phoneNumber);

        void onTextEntered(@Nullable String phoneNumber, boolean isValid);
    }

    public CheckInPhoneNumberFloatLabelTextField(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachListeners$lambda$0$0(CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField, View view, boolean z) {
        if (z) {
            return;
        }
        checkInPhoneNumberFloatLabelTextField.closeKeyboardAndNotify();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean closeKeyboardAndNotify() {
        u.c(((AbstractFloatLabelTextField) this).editText);
        if (((AbstractFloatLabelTextField) this).editText.getText() == null) {
            return true;
        }
        ((AbstractFloatLabelTextField) this).editText.clearFocus();
        InputFieldActions inputFieldActions = this.listener;
        if (inputFieldActions == null) {
            return true;
        }
        inputFieldActions.onFocusLost(((AbstractFloatLabelTextField) this).editText.getText().toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initialize$lambda$0$0(CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField, TextView textView, int i, KeyEvent keyEvent) {
        return checkInPhoneNumberFloatLabelTextField.closeKeyboardAndNotify();
    }

    protected void attachListeners() {
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.attachListeners();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CheckInPhoneNumberFloatLabelTextField.attachListeners$lambda$0$0(this.a, view, z);
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField$attachListeners$1$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                CheckInPhoneNumberFloatLabelTextField.InputFieldActions inputFieldActions = this.this$0.listener;
                if (inputFieldActions != null) {
                    inputFieldActions.onTextEntered(((AbstractFloatLabelTextField) this.this$0).editText.getText().toString(), this.this$0.validate());
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void initialize() {
        super.initialize();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setInputType(3);
        editText.setMaxLines(1);
        editText.setImeOptions(6);
        editText.addTextChangedListener(new PhoneNumberFormattingTextWatcher(CheckInConstantsKt.DEFAULT_COUNTRY_CODE));
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return CheckInPhoneNumberFloatLabelTextField.initialize$lambda$0$0(this.a, textView, i, keyEvent);
            }
        });
        ((AbstractFloatLabelTextField) this).editTextLayout.setBackgroundResource(R.color.transparent);
        clearValidators();
        addValidator(new CountryPhoneValidator(10, getErrorMessage(), getErrorMessage(), getResources().getString(com.disney.wdpro.profile_ui.R.string.regex_us_ca_phone)));
        addFilter(new InputFilter.LengthFilter(14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected EditText initializeEditText(@Nullable Context context) {
        return new DisneyEditText(getContext()) { // from class: com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField.initializeEditText.1
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onKeyPreIme(int keyCode, KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return (event.getKeyCode() == 4 && event.getAction() == 1) ? CheckInPhoneNumberFloatLabelTextField.this.closeKeyboardAndNotify() : super/*android.view.View*/.onKeyPreIme(keyCode, event);
            }
        };
    }

    public final void setListener(@Nullable InputFieldActions listener) {
        this.listener = listener;
    }

    public void showNotValid(boolean animationEnabled) {
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.showNotValid(animationEnabled);
        ((AbstractFloatLabelTextField) this).editTextLayout.setBackgroundResource(R.color.transparent);
    }

    protected void updateBackground() {
    }
}
