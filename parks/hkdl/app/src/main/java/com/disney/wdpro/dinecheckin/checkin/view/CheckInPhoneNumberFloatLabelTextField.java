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
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField;
import com.disney.wdpro.profile_ui.ui.validation.CountryPhoneValidator;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.FloatLabelTextField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v80.s;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001dB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "n", "()Z", "", "initialize", "()V", "Landroid/widget/EditText;", "initializeEditText", "(Landroid/content/Context;)Landroid/widget/EditText;", "attachListeners", "updateBackground", "animationEnabled", "showNotValid", "(Z)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$b;", "listener", "setListener", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$b;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$b;", "Companion", "b", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInPhoneNumberFloatLabelTextField extends FloatLabelTextField {
    private b listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$b;", "", "", "phoneNumber", "", "isValid", "", "D", "(Ljava/lang/String;Z)V", "n", "(Ljava/lang/String;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void D(String phoneNumber, boolean isValid);

        void n(String phoneNumber);
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/disney/wdpro/dinecheckin/checkin/view/CheckInPhoneNumberFloatLabelTextField$c", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            b bVar = CheckInPhoneNumberFloatLabelTextField.this.listener;
            if (bVar != null) {
                bVar.D(((AbstractFloatLabelTextField) CheckInPhoneNumberFloatLabelTextField.this).editText.getText().toString(), CheckInPhoneNumberFloatLabelTextField.this.validate());
            }
        }
    }

    public CheckInPhoneNumberFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField, View view, boolean z) {
        if (z) {
            return;
        }
        checkInPhoneNumberFloatLabelTextField.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n() {
        s.c(((AbstractFloatLabelTextField) this).editText);
        if (((AbstractFloatLabelTextField) this).editText.getText() == null) {
            return true;
        }
        ((AbstractFloatLabelTextField) this).editText.clearFocus();
        b bVar = this.listener;
        if (bVar == null) {
            return true;
        }
        bVar.n(((AbstractFloatLabelTextField) this).editText.getText().toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(CheckInPhoneNumberFloatLabelTextField checkInPhoneNumberFloatLabelTextField, TextView textView, int i, KeyEvent keyEvent) {
        return checkInPhoneNumberFloatLabelTextField.n();
    }

    protected void attachListeners() {
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.attachListeners();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: tp.g
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CheckInPhoneNumberFloatLabelTextField.m(this.a, view, z);
            }
        });
        editText.addTextChangedListener(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void initialize() {
        super.initialize();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setInputType(3);
        editText.setMaxLines(1);
        editText.setImeOptions(6);
        editText.addTextChangedListener(new PhoneNumberFormattingTextWatcher("US"));
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tp.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return CheckInPhoneNumberFloatLabelTextField.o(this.a, textView, i, keyEvent);
            }
        });
        ((AbstractFloatLabelTextField) this).editTextLayout.setBackgroundResource(R.color.transparent);
        clearValidators();
        addValidator(new CountryPhoneValidator(10, getErrorMessage(), getErrorMessage(), getResources().getString(com.disney.wdpro.profile_ui.R.string.regex_us_ca_phone)));
        addFilter(new InputFilter.LengthFilter(14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected EditText initializeEditText(Context context) {
        return new DisneyEditText(getContext()) { // from class: com.disney.wdpro.dinecheckin.checkin.view.CheckInPhoneNumberFloatLabelTextField.initializeEditText.1
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onKeyPreIme(int keyCode, KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return (event.getKeyCode() == 4 && event.getAction() == 1) ? CheckInPhoneNumberFloatLabelTextField.this.n() : super/*android.view.View*/.onKeyPreIme(keyCode, event);
            }
        };
    }

    public final void setListener(b listener) {
        this.listener = listener;
    }

    public void showNotValid(boolean animationEnabled) {
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.showNotValid(animationEnabled);
        ((AbstractFloatLabelTextField) this).editTextLayout.setBackgroundResource(R.color.transparent);
    }

    protected void updateBackground() {
    }
}
