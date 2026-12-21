package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import com.disney.wdpro.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.input.filter.AlphanumericInputFilter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class DpayHyperionFloatLabelTextField extends DpayHyperionAbstractFloatLabelTextField {
    public DpayHyperionFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void initialize() {
        super.initialize();
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[getDataType().ordinal()];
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

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.view.input.DpayHyperionFloatLabelTextField$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType;

        static {
            int[] iArr = new int[DpayHyperionAbstractFloatLabelTextField.DataType.values().length];
            $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType = iArr;
            try {
                iArr[DpayHyperionAbstractFloatLabelTextField.DataType.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.DataType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.DataType.ALPHANUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.DataType.NUMERIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.DataType.PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextAtTheBeginning(contentDescriptionBuilder);
        contentDescriptionBuilder.append(R.string.accessibility_float_label_text_field);
    }

    private void addAlphanumericFilter() {
        this.editText.setFilters(new InputFilter[]{new AlphanumericInputFilter()});
    }
}
