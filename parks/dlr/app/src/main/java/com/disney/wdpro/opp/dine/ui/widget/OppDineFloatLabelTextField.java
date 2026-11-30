package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.util.u;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppDineFloatLabelTextField extends FloatLabelTextField {
    private InputFieldActions listener;

    public interface InputFieldActions {
        void onTextEntered(String str);
    }

    public OppDineFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean closeKeyboardAndNotify() {
        u.c(((AbstractFloatLabelTextField) this).editText);
        if (this.listener != null && ((AbstractFloatLabelTextField) this).editText.getText() != null) {
            this.listener.onTextEntered(((AbstractFloatLabelTextField) this).editText.getText().toString());
        }
        ((AbstractFloatLabelTextField) this).editText.clearFocus();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initializeEditText$0(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            return closeKeyboardAndNotify();
        }
        return false;
    }

    protected void appendAccessibilityTextAtTheBeginning(com.disney.wdpro.support.accessibility.d dVar) {
    }

    protected void appendAccessibilityTextAtTheEnd(com.disney.wdpro.support.accessibility.d dVar) {
    }

    protected String getContentDescriptionForEditText() {
        return ((AbstractFloatLabelTextField) this).editText.getHint().toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected EditText initializeEditText(Context context) {
        DisneyEditText disneyEditText = new DisneyEditText(getContext()) { // from class: com.disney.wdpro.opp.dine.ui.widget.OppDineFloatLabelTextField.1
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
                return (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) ? OppDineFloatLabelTextField.this.closeKeyboardAndNotify() : super/*android.view.View*/.onKeyPreIme(i, keyEvent);
            }
        };
        disneyEditText.setImeOptions(6);
        disneyEditText.setMaxLines(1);
        disneyEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.a.lambda$initializeEditText$0(textView, i, keyEvent);
            }
        });
        InputFilter[] filters = disneyEditText.getFilters();
        int length = filters.length;
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, length + 1);
        inputFilterArr[length] = new InputFilter.AllCaps();
        disneyEditText.setFilters(inputFilterArr);
        return disneyEditText;
    }

    public void setHint(String str) {
        ((AbstractFloatLabelTextField) this).editText.setHint(str);
    }

    public void setInvalidCodeErrorMessage(String str) {
        setErrorMessage(str);
    }

    public void setListener(InputFieldActions inputFieldActions) {
        this.listener = inputFieldActions;
    }
}
