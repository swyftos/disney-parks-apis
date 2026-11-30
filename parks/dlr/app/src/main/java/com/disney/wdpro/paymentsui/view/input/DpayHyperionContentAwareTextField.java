package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.j;
import com.disney.wdpro.support.accessibility.d;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DpayHyperionContentAwareTextField extends DpayHyperionFloatLabelTextField {
    private static final int NO_RESOURCE = 0;
    private int accessibilityExtraResourceAtTheBeginning;
    private int accessibilityExtraResourceAtTheEnd;
    private int accessibilityExtraResourceBeforeRequired;
    private String accessibilityExtraTextAtTheBeginning;
    private String accessibilityExtraTextAtTheEnd;
    private String accessibilityExtraTextBeforeRequired;
    private int accessibilityProvidedResource;
    private boolean evaluateAccessibilityConditions;
    private ExtraAccessibilityConditions extraAccessibilityConditions;

    public interface ExtraAccessibilityConditions {
        boolean evaluateConditions();
    }

    public DpayHyperionContentAwareTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = j.accessibility_common_provided;
    }

    private boolean checkExtraAccessibilityConditions() {
        if (this.evaluateAccessibilityConditions) {
            return this.extraAccessibilityConditions.evaluateConditions();
        }
        return true;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionFloatLabelTextField, com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(d dVar) {
        if (this.accessibilityExtraResourceAtTheBeginning == 0 || !checkExtraAccessibilityConditions()) {
            String str = this.accessibilityExtraTextAtTheBeginning;
            if (str != null) {
                dVar.m(str);
            }
        } else {
            dVar.k(this.accessibilityExtraResourceAtTheBeginning);
        }
        super.appendAccessibilityTextAtTheBeginning(dVar);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheEnd(d dVar) {
        super.appendAccessibilityTextAtTheEnd(dVar);
        if (this.accessibilityExtraResourceAtTheEnd == 0 || !checkExtraAccessibilityConditions()) {
            String str = this.accessibilityExtraTextAtTheEnd;
            if (str != null) {
                dVar.m(str);
            }
        } else {
            dVar.k(this.accessibilityExtraResourceAtTheEnd);
        }
        if (!isValid() || this.editText.getText().toString().isEmpty()) {
            return;
        }
        dVar.m(getContext().getString(this.accessibilityProvidedResource));
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeRequired(d dVar) {
        super.appendAccessibilityTextBeforeRequired(dVar);
        if (this.accessibilityExtraResourceBeforeRequired != 0 && checkExtraAccessibilityConditions()) {
            dVar.k(this.accessibilityExtraResourceBeforeRequired);
            return;
        }
        String str = this.accessibilityExtraTextBeforeRequired;
        if (str != null) {
            dVar.m(str);
        }
    }

    public boolean isEmpty() {
        return getEditText().getText().toString().trim().isEmpty();
    }

    public void setAccessibilityExtraResourceAtTheBeginning(int i) {
        this.accessibilityExtraResourceAtTheBeginning = i;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraResourceAtTheEnd(int i) {
        this.accessibilityExtraResourceAtTheEnd = i;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraResourceBeforeRequired(int i) {
        this.accessibilityExtraResourceBeforeRequired = i;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraTextAtTheBeginning(String str) {
        this.accessibilityExtraTextAtTheBeginning = str;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraTextAtTheEnd(String str) {
        this.accessibilityExtraTextAtTheEnd = str;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraTextBeforeRequired(String str) {
        this.accessibilityExtraTextBeforeRequired = str;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityProvidedResource(int i) {
        this.accessibilityProvidedResource = i;
    }

    public void setEvaluateAccessibilityConditions(boolean z) {
        this.evaluateAccessibilityConditions = z;
    }

    public void setExtraAccessibilityConditions(ExtraAccessibilityConditions extraAccessibilityConditions) {
        this.extraAccessibilityConditions = extraAccessibilityConditions;
    }
}
