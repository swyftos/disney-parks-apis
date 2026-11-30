package com.disney.wdpro.support.input;

import android.content.Context;
import android.util.AttributeSet;
import j70.l;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class ContentAwareTextField extends FloatLabelTextField {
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

    public ContentAwareTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = l.accessibility_common_provided;
    }

    private boolean h() {
        if (this.evaluateAccessibilityConditions) {
            throw null;
        }
        return true;
    }

    @Override // com.disney.wdpro.support.input.FloatLabelTextField, com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(k70.d dVar) {
        if (this.accessibilityExtraResourceAtTheBeginning == 0 || !h()) {
            String str = this.accessibilityExtraTextAtTheBeginning;
            if (str != null) {
                dVar.l(str);
            }
        } else {
            dVar.j(this.accessibilityExtraResourceAtTheBeginning);
        }
        super.appendAccessibilityTextAtTheBeginning(dVar);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheEnd(k70.d dVar) {
        super.appendAccessibilityTextAtTheEnd(dVar);
        if (this.accessibilityExtraResourceAtTheEnd == 0 || !h()) {
            String str = this.accessibilityExtraTextAtTheEnd;
            if (str != null) {
                dVar.l(str);
            }
        } else {
            dVar.j(this.accessibilityExtraResourceAtTheEnd);
        }
        if (!isValid() || this.editText.getText().toString().isEmpty()) {
            return;
        }
        dVar.l(getContext().getString(this.accessibilityProvidedResource));
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeRequired(k70.d dVar) {
        super.appendAccessibilityTextBeforeRequired(dVar);
        if (this.accessibilityExtraResourceBeforeRequired != 0 && h()) {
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

    public void setExtraAccessibilityConditions(a aVar) {
    }
}
