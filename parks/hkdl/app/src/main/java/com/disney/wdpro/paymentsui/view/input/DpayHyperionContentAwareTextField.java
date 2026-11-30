package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.util.AttributeSet;
import k70.d;
import pm.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DpayHyperionContentAwareTextField extends DpayHyperionFloatLabelTextField {
    private int accessibilityExtraResourceAtTheBeginning;
    private int accessibilityExtraResourceAtTheEnd;
    private int accessibilityExtraResourceBeforeRequired;
    private String accessibilityExtraTextAtTheBeginning;
    private String accessibilityExtraTextAtTheEnd;
    private String accessibilityExtraTextBeforeRequired;
    private int accessibilityProvidedResource;
    private boolean evaluateAccessibilityConditions;

    public interface a {
    }

    public DpayHyperionContentAwareTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = j.accessibility_common_provided;
    }

    private boolean P() {
        if (this.evaluateAccessibilityConditions) {
            throw null;
        }
        return true;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionFloatLabelTextField, com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void j(d dVar) {
        if (this.accessibilityExtraResourceAtTheBeginning == 0 || !P()) {
            String str = this.accessibilityExtraTextAtTheBeginning;
            if (str != null) {
                dVar.l(str);
            }
        } else {
            dVar.j(this.accessibilityExtraResourceAtTheBeginning);
        }
        super.j(dVar);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void k(d dVar) {
        super.k(dVar);
        if (this.accessibilityExtraResourceAtTheEnd == 0 || !P()) {
            String str = this.accessibilityExtraTextAtTheEnd;
            if (str != null) {
                dVar.l(str);
            }
        } else {
            dVar.j(this.accessibilityExtraResourceAtTheEnd);
        }
        if (!C() || this.editText.getText().toString().isEmpty()) {
            return;
        }
        dVar.l(getContext().getString(this.accessibilityProvidedResource));
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void l(d dVar) {
        super.l(dVar);
        if (this.accessibilityExtraResourceBeforeRequired != 0 && P()) {
            dVar.j(this.accessibilityExtraResourceBeforeRequired);
            return;
        }
        String str = this.accessibilityExtraTextBeforeRequired;
        if (str != null) {
            dVar.l(str);
        }
    }

    public void setAccessibilityExtraResourceAtTheBeginning(int i) {
        this.accessibilityExtraResourceAtTheBeginning = i;
        F();
    }

    public void setAccessibilityExtraResourceAtTheEnd(int i) {
        this.accessibilityExtraResourceAtTheEnd = i;
        F();
    }

    public void setAccessibilityExtraResourceBeforeRequired(int i) {
        this.accessibilityExtraResourceBeforeRequired = i;
        F();
    }

    public void setAccessibilityExtraTextAtTheBeginning(String str) {
        this.accessibilityExtraTextAtTheBeginning = str;
        F();
    }

    public void setAccessibilityExtraTextAtTheEnd(String str) {
        this.accessibilityExtraTextAtTheEnd = str;
        F();
    }

    public void setAccessibilityExtraTextBeforeRequired(String str) {
        this.accessibilityExtraTextBeforeRequired = str;
        F();
    }

    public void setAccessibilityProvidedResource(int i) {
        this.accessibilityProvidedResource = i;
    }

    public void setEvaluateAccessibilityConditions(boolean z) {
        this.evaluateAccessibilityConditions = z;
    }

    public void setExtraAccessibilityConditions(a aVar) {
    }
}
