package org.jivesoftware.smackx.xdata;

import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JidSingleFormField extends SingleValueFormField {
    private final Jid value;

    protected JidSingleFormField(Builder builder) {
        super(builder);
        this.value = builder.value;
    }

    @Override // org.jivesoftware.smackx.xdata.SingleValueFormField
    public Jid getValue() {
        return this.value;
    }

    public Builder asBuilder() {
        return new Builder();
    }

    public static final class Builder extends SingleValueFormField.Builder<JidSingleFormField, Builder> {
        private Jid value;

        @Override // org.jivesoftware.smackx.xdata.FormField.Builder
        public Builder getThis() {
            return this;
        }

        private Builder(JidSingleFormField jidSingleFormField) {
            super(jidSingleFormField);
            this.value = jidSingleFormField.getValue();
        }

        Builder(String str) {
            super(str, FormField.Type.jid_single);
        }

        @Override // org.jivesoftware.smackx.xdata.SingleValueFormField.Builder, org.jivesoftware.smackx.xdata.FormField.Builder
        protected void resetInternal() {
            super.resetInternal();
            this.value = null;
        }

        public Builder setValue(Jid jid) {
            this.value = jid;
            this.rawValue = new FormField.Value(jid);
            return getThis();
        }

        public Builder setValue(FormField.Value value) throws XmppStringprepException {
            this.value = JidCreate.from(value.getValue());
            this.rawValue = value;
            return this;
        }

        @Override // org.jivesoftware.smackx.xdata.FormField.Builder
        public JidSingleFormField build() {
            return new JidSingleFormField(this);
        }
    }
}
