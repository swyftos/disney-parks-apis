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
import java.util.Arrays;
import v80.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class OppDineFloatLabelTextField extends FloatLabelTextField {

    public interface a {
    }

    public OppDineFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        s.c(((AbstractFloatLabelTextField) this).editText);
        ((AbstractFloatLabelTextField) this).editText.clearFocus();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean k(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            return j();
        }
        return false;
    }

    protected void appendAccessibilityTextAtTheBeginning(k70.d dVar) {
    }

    protected void appendAccessibilityTextAtTheEnd(k70.d dVar) {
    }

    protected String getContentDescriptionForEditText() {
        return ((AbstractFloatLabelTextField) this).editText.getHint().toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected EditText initializeEditText(Context context) {
        DisneyEditText disneyEditText = new DisneyEditText(getContext()) { // from class: com.disney.wdpro.opp.dine.ui.widget.OppDineFloatLabelTextField.1
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
                return (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) ? OppDineFloatLabelTextField.this.j() : super/*android.view.View*/.onKeyPreIme(i, keyEvent);
            }
        };
        disneyEditText.setImeOptions(6);
        disneyEditText.setMaxLines(1);
        disneyEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.a.k(textView, i, keyEvent);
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

    public void setListener(a aVar) {
    }
}
