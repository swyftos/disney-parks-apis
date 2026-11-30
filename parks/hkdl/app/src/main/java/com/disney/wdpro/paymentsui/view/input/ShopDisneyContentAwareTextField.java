package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.util.AttributeSet;
import j70.l;
import k70.d;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class ShopDisneyContentAwareTextField extends ShopDisneyFloatLabelTextField {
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

    public ShopDisneyContentAwareTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = l.accessibility_common_provided;
    }

    private boolean R() {
        if (this.evaluateAccessibilityConditions) {
            throw null;
        }
        return true;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField, com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField
    protected void k(d dVar) {
        if (this.accessibilityExtraResourceAtTheBeginning == 0 || !R()) {
            String str = this.accessibilityExtraTextAtTheBeginning;
            if (str != null) {
                dVar.l(str);
            }
        } else {
            dVar.j(this.accessibilityExtraResourceAtTheBeginning);
        }
        super.k(dVar);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField
    protected void l(d dVar) {
        super.l(dVar);
        if (this.accessibilityExtraResourceAtTheEnd == 0 || !R()) {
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

    @Override // com.disney.wdpro.paymentsui.view.input.ShopDisneyAbstractFloatLabelTextField
    protected void m(d dVar) {
        super.m(dVar);
        if (this.accessibilityExtraResourceBeforeRequired != 0 && R()) {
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
