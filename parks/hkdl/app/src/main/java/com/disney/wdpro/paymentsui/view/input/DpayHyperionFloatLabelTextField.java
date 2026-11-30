package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import k70.d;
import pm.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DpayHyperionFloatLabelTextField extends DpayHyperionAbstractFloatLabelTextField {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType;

        static {
            int[] iArr = new int[DpayHyperionAbstractFloatLabelTextField.e.values().length];
            $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType = iArr;
            try {
                iArr[DpayHyperionAbstractFloatLabelTextField.e.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.e.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.e.ALPHANUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.e.NUMERIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[DpayHyperionAbstractFloatLabelTextField.e.PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public DpayHyperionFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void O() {
        this.editText.setFilters(new InputFilter[]{new com.disney.wdpro.support.input.filter.b()});
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void j(d dVar) {
        super.j(dVar);
        dVar.a(j.accessibility_float_label_text_field);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void y() {
        super.y();
        int i = a.$SwitchMap$com$disney$wdpro$paymentsui$view$input$DpayHyperionAbstractFloatLabelTextField$DataType[getDataType().ordinal()];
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
            O();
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
