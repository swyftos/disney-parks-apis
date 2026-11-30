package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import com.disney.wdpro.support.accessibility.d;
import h70.l;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class ShopDisneyFloatLabelTextField extends ShopDisneyAbstractFloatLabelTextField {

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$paymentsui$view$input$ShopDisneyAbstractFloatLabelTextField$DataType;

        static {
            int[] iArr = new int[ShopDisneyAbstractFloatLabelTextField.DataType.values().length];
            $SwitchMap$com$disney$wdpro$paymentsui$view$input$ShopDisneyAbstractFloatLabelTextField$DataType = iArr;
            try {
                iArr[ShopDisneyAbstractFloatLabelTextField.DataType.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$ShopDisneyAbstractFloatLabelTextField$DataType[ShopDisneyAbstractFloatLabelTextField.DataType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$ShopDisneyAbstractFloatLabelTextField$DataType[ShopDisneyAbstractFloatLabelTextField.DataType.ALPHANUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$ShopDisneyAbstractFloatLabelTextField$DataType[ShopDisneyAbstractFloatLabelTextField.DataType.NUMERIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$paymentsui$view$input$ShopDisneyAbstractFloatLabelTextField$DataType[ShopDisneyAbstractFloatLabelTextField.DataType.PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ShopDisneyFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void addAlphanumericFilter() {
        this.editText.setFilters(new InputFilter[]{new com.disney.wdpro.support.input.filter.b()});
    }

    @Override // com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(d dVar) {
        super.appendAccessibilityTextAtTheBeginning(dVar);
        dVar.a(l.accessibility_float_label_text_field);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField
    protected void initialize() {
        super.initialize();
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$paymentsui$view$input$ShopDisneyAbstractFloatLabelTextField$DataType[getDataType().ordinal()];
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
