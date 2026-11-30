package com.disney.wdpro.support.input;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ContentAwareTextField extends FloatLabelTextField {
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

    public ContentAwareTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = R.string.accessibility_common_provided;
    }

    private boolean checkExtraAccessibilityConditions() {
        if (this.evaluateAccessibilityConditions) {
            return this.extraAccessibilityConditions.evaluateConditions();
        }
        return true;
    }

    @Override // com.disney.wdpro.support.input.FloatLabelTextField, com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(ContentDescriptionBuilder contentDescriptionBuilder) {
        if (this.accessibilityExtraResourceAtTheBeginning == 0 || !checkExtraAccessibilityConditions()) {
            String str = this.accessibilityExtraTextAtTheBeginning;
            if (str != null) {
                contentDescriptionBuilder.appendWithSeparator(str);
            }
        } else {
            contentDescriptionBuilder.appendWithSeparator(this.accessibilityExtraResourceAtTheBeginning);
        }
        super.appendAccessibilityTextAtTheBeginning(contentDescriptionBuilder);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheEnd(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextAtTheEnd(contentDescriptionBuilder);
        if (this.accessibilityExtraResourceAtTheEnd == 0 || !checkExtraAccessibilityConditions()) {
            String str = this.accessibilityExtraTextAtTheEnd;
            if (str != null) {
                contentDescriptionBuilder.appendWithSeparator(str);
            }
        } else {
            contentDescriptionBuilder.appendWithSeparator(this.accessibilityExtraResourceAtTheEnd);
        }
        if (!isValid() || this.editText.getText().toString().isEmpty()) {
            return;
        }
        contentDescriptionBuilder.appendWithSeparator(getContext().getString(this.accessibilityProvidedResource));
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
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
