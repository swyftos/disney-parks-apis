package com.disney.wdpro.reservations_linking_ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import s60.d;
import s60.j;

/* JADX INFO: loaded from: classes26.dex */
public class AutoCompleteFloatLabelTextField<T extends ListAdapter & Filterable> extends AbstractFloatLabelTextField {
    public AutoCompleteFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, j.AutoCompleteFloatLabelTextField, 0, 0);
        int i = typedArrayObtainStyledAttributes.getInt(j.AutoCompleteFloatLabelTextField_android_imeOptions, 0);
        if (i != 0) {
            ((AbstractFloatLabelTextField) this).editText.setImeOptions(i);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(j.AutoCompleteFloatLabelTextField_android_inputType, 0);
        if (i2 != 0) {
            ((AbstractFloatLabelTextField) this).editText.setInputType(i2);
        }
        ((AutoCompleteTextView) ((AbstractFloatLabelTextField) this).editText).setThreshold(typedArrayObtainStyledAttributes.getInt(j.AutoCompleteFloatLabelTextField_android_completionThreshold, 1));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(j.AutoCompleteFloatLabelTextField_android_popupBackground);
        if (drawable != null) {
            ((AutoCompleteTextView) ((AbstractFloatLabelTextField) this).editText).setDropDownBackgroundDrawable(drawable);
        } else {
            ((AutoCompleteTextView) ((AbstractFloatLabelTextField) this).editText).setDropDownBackgroundResource(d.list_view_shadow);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void g(TextWatcher textWatcher) {
        ((AbstractFloatLabelTextField) this).editText.addTextChangedListener(textWatcher);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h() {
        super/*android.view.View*/.requestFocus();
        ((AbstractFloatLabelTextField) this).editText.requestFocus();
    }

    protected void initialize() {
        super.initialize();
        showClearButton(false);
    }

    protected EditText initializeEditText(Context context) {
        return new AutoCompleteTextView(context);
    }

    public void setAdapter(T t) {
        ((AutoCompleteTextView) ((AbstractFloatLabelTextField) this).editText).setAdapter(t);
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        ((AutoCompleteTextView) ((AbstractFloatLabelTextField) this).editText).setOnItemClickListener(onItemClickListener);
    }
}
