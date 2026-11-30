package com.disney.wdpro.support.input;

import android.content.Context;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class FloatLabelTextField extends AbstractFloatLabelTextField {

    /* JADX INFO: renamed from: com.disney.wdpro.support.input.FloatLabelTextField$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$input$AbstractFloatLabelTextField$DataType;

        static {
            int[] iArr = new int[AbstractFloatLabelTextField.DataType.values().length];
            $SwitchMap$com$disney$wdpro$support$input$AbstractFloatLabelTextField$DataType = iArr;
            try {
                iArr[AbstractFloatLabelTextField.DataType.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$input$AbstractFloatLabelTextField$DataType[AbstractFloatLabelTextField.DataType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$input$AbstractFloatLabelTextField$DataType[AbstractFloatLabelTextField.DataType.ALPHANUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$input$AbstractFloatLabelTextField$DataType[AbstractFloatLabelTextField.DataType.NUMERIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$input$AbstractFloatLabelTextField$DataType[AbstractFloatLabelTextField.DataType.PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public FloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void addAlphanumericFilter() {
        this.editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.disney.wdpro.support.input.FloatLabelTextField.1
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (charSequence instanceof SpannableStringBuilder) {
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
                    for (int i5 = i2 - 1; i5 >= i; i5--) {
                        if (!Character.isLetterOrDigit(charSequence.charAt(i5))) {
                            spannableStringBuilder.delete(i5, i5 + 1);
                        }
                    }
                    return charSequence;
                }
                StringBuilder sb = new StringBuilder();
                while (i < i2) {
                    char cCharAt = charSequence.charAt(i);
                    if (Character.isLetterOrDigit(charSequence.charAt(i))) {
                        sb.append(cCharAt);
                    }
                    i++;
                }
                return sb.toString();
            }
        }});
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextAtTheBeginning(contentDescriptionBuilder);
        contentDescriptionBuilder.append(R.string.accessibility_float_label_text_field);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void initialize() {
        super.initialize();
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$support$input$AbstractFloatLabelTextField$DataType[getDataType().ordinal()];
        if (i == 1) {
            this.editText.setInputType(540673);
            return;
        }
        if (i == 2) {
            this.editText.setInputType(16385);
            return;
        }
        if (i == 3) {
            this.editText.setInputType(540672);
            addAlphanumericFilter();
        } else if (i == 4) {
            getEditText().setInputType(2);
        } else {
            if (i != 5) {
                return;
            }
            getEditText().setInputType(129);
            getEditText().setTransformationMethod(new PasswordTransformationMethod());
        }
    }
}
