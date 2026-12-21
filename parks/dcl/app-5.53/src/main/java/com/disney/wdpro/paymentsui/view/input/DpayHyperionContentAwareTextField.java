package com.disney.wdpro.paymentsui.view.input;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class DpayHyperionContentAwareTextField extends DpayHyperionFloatLabelTextField {
    private int accessibilityExtraResourceAtTheBeginning;
    private int accessibilityExtraResourceAtTheEnd;
    private int accessibilityExtraResourceBeforeRequired;
    private String accessibilityExtraTextAtTheBeginning;
    private String accessibilityExtraTextAtTheEnd;
    private String accessibilityExtraTextBeforeRequired;
    private int accessibilityProvidedResource;
    private boolean evaluateAccessibilityConditions;

    public interface ExtraAccessibilityConditions {
    }

    public void setExtraAccessibilityConditions(ExtraAccessibilityConditions extraAccessibilityConditions) {
    }

    public DpayHyperionContentAwareTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = R.string.accessibility_common_provided;
    }

    public void setAccessibilityExtraResourceBeforeRequired(int i) {
        this.accessibilityExtraResourceBeforeRequired = i;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraResourceAtTheBeginning(int i) {
        this.accessibilityExtraResourceAtTheBeginning = i;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraResourceAtTheEnd(int i) {
        this.accessibilityExtraResourceAtTheEnd = i;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraTextBeforeRequired(String str) {
        this.accessibilityExtraTextBeforeRequired = str;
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

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheEnd(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextAtTheEnd(contentDescriptionBuilder);
        if (this.accessibilityExtraResourceAtTheEnd != 0 && checkExtraAccessibilityConditions()) {
            contentDescriptionBuilder.appendWithSeparator(this.accessibilityExtraResourceAtTheEnd);
        } else {
            String str = this.accessibilityExtraTextAtTheEnd;
            if (str != null) {
                contentDescriptionBuilder.appendWithSeparator(str);
            }
        }
        if (!isValid() || this.editText.getText().toString().isEmpty()) {
            return;
        }
        contentDescriptionBuilder.appendWithSeparator(getContext().getString(this.accessibilityProvidedResource));
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionFloatLabelTextField, com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder contentDescriptionBuilder) {
        if (this.accessibilityExtraResourceAtTheBeginning != 0 && checkExtraAccessibilityConditions()) {
            contentDescriptionBuilder.appendWithSeparator(this.accessibilityExtraResourceAtTheBeginning);
        } else {
            String str = this.accessibilityExtraTextAtTheBeginning;
            if (str != null) {
                contentDescriptionBuilder.appendWithSeparator(str);
            }
        }
        super.appendAccessibilityTextAtTheBeginning(contentDescriptionBuilder);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeRequired(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
        if (this.accessibilityExtraResourceBeforeRequired != 0 && checkExtraAccessibilityConditions()) {
            contentDescriptionBuilder.appendWithSeparator(this.accessibilityExtraResourceBeforeRequired);
            return;
        }
        String str = this.accessibilityExtraTextBeforeRequired;
        if (str != null) {
            contentDescriptionBuilder.appendWithSeparator(str);
        }
    }

    private boolean checkExtraAccessibilityConditions() {
        if (this.evaluateAccessibilityConditions) {
            throw null;
        }
        return true;
    }

    public void setEvaluateAccessibilityConditions(boolean z) {
        this.evaluateAccessibilityConditions = z;
    }

    public void setAccessibilityProvidedResource(int i) {
        this.accessibilityProvidedResource = i;
    }
}
