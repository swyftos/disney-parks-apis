package org.jivesoftware.smack.packet;

import java.util.Objects;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class ErrorIQ extends IQ {
    public static final String ELEMENT = "error";
    private final IQ request;

    private ErrorIQ(Builder builder, QName qName) {
        super(builder, qName);
        Objects.requireNonNull(builder.getError(), "Must provide an stanza error when building error IQs");
        this.request = builder.request;
    }

    public static ErrorIQ createErrorResponse(IQ iq, StanzaError stanzaError) {
        Builder builder = new Builder(stanzaError, iq);
        builder.setError(stanzaError);
        return builder.build();
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        IQ iq = this.request;
        if (iq == null) {
            return null;
        }
        return iq.getIQChildElementBuilder(iQChildElementXmlStringBuilder);
    }

    public static Builder builder(StanzaError stanzaError) {
        return new Builder(stanzaError, IqData.EMPTY.ofType(IQ.Type.error));
    }

    public static Builder builder(StanzaError stanzaError, IqData iqData) {
        return new Builder(stanzaError, iqData);
    }

    public static final class Builder extends IqBuilder<Builder, ErrorIQ> {
        private IQ request;

        @Override // org.jivesoftware.smack.packet.StanzaBuilder
        public Builder getThis() {
            return this;
        }

        Builder(StanzaError stanzaError, IqData iqData) {
            super(iqData);
            if (iqData.getType() != IQ.Type.error) {
                throw new IllegalArgumentException("Error IQs must be of type 'error'");
            }
            Objects.requireNonNull(stanzaError, "Must provide an stanza error when building error IQs");
            setError(stanzaError);
        }

        Builder(StanzaError stanzaError, IQ iq) {
            this(stanzaError, AbstractIqBuilder.createErrorResponse(iq));
            this.request = iq;
        }

        @Override // org.jivesoftware.smack.packet.IqBuilder, org.jivesoftware.smack.packet.StanzaBuilder
        public ErrorIQ build() {
            IQ iq = this.request;
            return new ErrorIQ(this, iq != null ? iq.getChildElementQName() : null);
        }
    }
}
