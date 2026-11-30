package com.disney.wdpro.support.input;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AutoCompleteFloatLabelTextField extends FloatLabelTextField {
    public AutoCompleteFloatLabelTextField(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected EditText initializeEditText(Context context) {
        AutoCompleteTextView autoCompleteTextView = new AutoCompleteTextView(context);
        autoCompleteTextView.setImeOptions(5);
        return autoCompleteTextView;
    }

    public void setAutoCompleteOptions(List<String> autoCompleteOptions) {
        ((AutoCompleteTextView) this.editText).setAdapter(new ArrayAdapter(getContext(), R.layout.simple_dropdown_item_1line, new ArrayList(autoCompleteOptions)));
    }

    @Deprecated
    public void setAutoCompleteOptions(List<String> autoCompleteOptions, Context context) {
        ((AutoCompleteTextView) this.editText).setAdapter(new ArrayAdapter(context, R.layout.simple_dropdown_item_1line, new ArrayList(autoCompleteOptions)));
    }
}
