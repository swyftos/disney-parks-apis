package org.jivesoftware.smackx.xdata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class TextSingleFormField extends AbstractSingleStringValueFormField {
    protected TextSingleFormField(Builder builder) {
        super(builder);
    }

    public Builder asBuilder() {
        return new Builder();
    }

    public static final class Builder extends AbstractSingleStringValueFormField.Builder<TextSingleFormField, Builder> {
        @Override // org.jivesoftware.smackx.xdata.FormField.Builder
        public Builder getThis() {
            return this;
        }

        private Builder(TextSingleFormField textSingleFormField) {
            super(textSingleFormField);
        }

        Builder(String str, FormField.Type type) {
            super(str, type);
        }

        @Override // org.jivesoftware.smackx.xdata.FormField.Builder
        public TextSingleFormField build() {
            return new TextSingleFormField(this);
        }
    }
}
