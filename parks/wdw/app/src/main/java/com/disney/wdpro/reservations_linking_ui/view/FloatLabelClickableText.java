package com.disney.wdpro.reservations_linking_ui.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;

/* JADX INFO: loaded from: classes26.dex */
public class FloatLabelClickableText extends AbstractFloatLabelTextField {

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            FloatLabelClickableText.this.showClearButton(false);
        }
    }

    public FloatLabelClickableText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    protected void initialize() {
        super.initialize();
        showClearButton(false);
        ((AbstractFloatLabelTextField) this).editText.setInputType(0);
        ((AbstractFloatLabelTextField) this).editText.addTextChangedListener(new a());
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        ((AbstractFloatLabelTextField) this).editText.setOnClickListener(onClickListener);
    }

    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        ((AbstractFloatLabelTextField) this).editText.setOnFocusChangeListener(onFocusChangeListener);
    }
}
