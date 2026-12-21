package org.jivesoftware.smack.packet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class EmptyResultIQ extends IQ {
    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        return null;
    }

    EmptyResultIQ(IqData iqData) {
        super(iqData, null, null);
    }

    public EmptyResultIQ() {
        super((String) null, (String) null);
        setType(IQ.Type.result);
    }

    public EmptyResultIQ(IQ iq) {
        this(AbstractIqBuilder.createResponse(iq));
    }
}
