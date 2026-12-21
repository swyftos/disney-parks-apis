package com.disney.wdpro.support.input;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ContentAwareTextField extends FloatLabelTextField {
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

    public void setExtraAccessibilityConditions(ExtraAccessibilityConditions evaluateAccessibilityConditions) {
    }

    public ContentAwareTextField(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = R$string.accessibility_common_provided;
    }

    public void setAccessibilityExtraResourceBeforeRequired(int accessibilityExtraResourceBeforeRequired) {
        this.accessibilityExtraResourceBeforeRequired = accessibilityExtraResourceBeforeRequired;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraResourceAtTheBeginning(int accessibilityExtraResourceAtTheBeginning) {
        this.accessibilityExtraResourceAtTheBeginning = accessibilityExtraResourceAtTheBeginning;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraResourceAtTheEnd(int accessibilityExtraResourceAtTheEnd) {
        this.accessibilityExtraResourceAtTheEnd = accessibilityExtraResourceAtTheEnd;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraTextBeforeRequired(String accessibilityExtraTextBeforeRequired) {
        this.accessibilityExtraTextBeforeRequired = accessibilityExtraTextBeforeRequired;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraTextAtTheBeginning(String accessibilityExtraTextAtTheBeginning) {
        this.accessibilityExtraTextAtTheBeginning = accessibilityExtraTextAtTheBeginning;
        setContentDescriptionWithEditTextMessage();
    }

    public void setAccessibilityExtraTextAtTheEnd(String accessibilityExtraTextAtTheEnd) {
        this.accessibilityExtraTextAtTheEnd = accessibilityExtraTextAtTheEnd;
        setContentDescriptionWithEditTextMessage();
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheEnd(ContentDescriptionBuilder builder) {
        super.appendAccessibilityTextAtTheEnd(builder);
        if (this.accessibilityExtraResourceAtTheEnd != 0 && checkExtraAccessibilityConditions()) {
            builder.appendWithSeparator(this.accessibilityExtraResourceAtTheEnd);
        } else {
            String str = this.accessibilityExtraTextAtTheEnd;
            if (str != null) {
                builder.appendWithSeparator(str);
            }
        }
        if (!isValid() || this.editText.getText().toString().isEmpty()) {
            return;
        }
        builder.appendWithSeparator(getContext().getString(this.accessibilityProvidedResource));
    }

    @Override // com.disney.wdpro.support.input.FloatLabelTextField, com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder builder) {
        if (this.accessibilityExtraResourceAtTheBeginning != 0 && checkExtraAccessibilityConditions()) {
            builder.appendWithSeparator(this.accessibilityExtraResourceAtTheBeginning);
        } else {
            String str = this.accessibilityExtraTextAtTheBeginning;
            if (str != null) {
                builder.appendWithSeparator(str);
            }
        }
        super.appendAccessibilityTextAtTheBeginning(builder);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeRequired(ContentDescriptionBuilder builder) {
        super.appendAccessibilityTextBeforeRequired(builder);
        if (this.accessibilityExtraResourceBeforeRequired != 0 && checkExtraAccessibilityConditions()) {
            builder.appendWithSeparator(this.accessibilityExtraResourceBeforeRequired);
            return;
        }
        String str = this.accessibilityExtraTextBeforeRequired;
        if (str != null) {
            builder.appendWithSeparator(str);
        }
    }

    private boolean checkExtraAccessibilityConditions() {
        if (this.evaluateAccessibilityConditions) {
            throw null;
        }
        return true;
    }

    public void setEvaluateAccessibilityConditions(boolean evaluateAccessibilityConditions) {
        this.evaluateAccessibilityConditions = evaluateAccessibilityConditions;
    }

    public void setAccessibilityProvidedResource(int accessibilityProvidedResource) {
        this.accessibilityProvidedResource = accessibilityProvidedResource;
    }
}
