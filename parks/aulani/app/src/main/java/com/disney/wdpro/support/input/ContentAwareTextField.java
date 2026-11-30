package com.disney.wdpro.support.input;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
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

    public ContentAwareTextField(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.accessibilityExtraResourceBeforeRequired = 0;
        this.accessibilityExtraResourceAtTheBeginning = 0;
        this.accessibilityExtraResourceAtTheEnd = 0;
        this.evaluateAccessibilityConditions = false;
        this.accessibilityProvidedResource = R.string.accessibility_common_provided;
    }

    public boolean isEmpty() {
        return getEditText().getText().toString().trim().isEmpty();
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
            return this.extraAccessibilityConditions.evaluateConditions();
        }
        return true;
    }

    public void setExtraAccessibilityConditions(ExtraAccessibilityConditions evaluateAccessibilityConditions) {
        this.extraAccessibilityConditions = evaluateAccessibilityConditions;
    }

    public void setEvaluateAccessibilityConditions(boolean evaluateAccessibilityConditions) {
        this.evaluateAccessibilityConditions = evaluateAccessibilityConditions;
    }

    public void setAccessibilityProvidedResource(int accessibilityProvidedResource) {
        this.accessibilityProvidedResource = accessibilityProvidedResource;
    }
}
