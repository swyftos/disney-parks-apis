package org.jivesoftware.smack.packet;

/* JADX INFO: loaded from: classes7.dex */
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
