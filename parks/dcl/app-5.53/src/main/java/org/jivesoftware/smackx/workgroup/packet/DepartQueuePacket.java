package org.jivesoftware.smackx.workgroup.packet;

import org.jivesoftware.smack.packet.IQ;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class DepartQueuePacket extends IQ {
    private final EntityJid user;

    public DepartQueuePacket(EntityBareJid entityBareJid) {
        this(entityBareJid, null);
    }

    public DepartQueuePacket(EntityBareJid entityBareJid, EntityJid entityJid) {
        super("depart-queue", "http://jabber.org/protocol/workgroup");
        this.user = entityJid;
        setTo(entityBareJid);
        setType(IQ.Type.set);
        setFrom(entityJid);
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.rightAngleBracket();
        if (this.user != null) {
            iQChildElementXmlStringBuilder.append("<jid>").append((CharSequence) this.user).append("</jid>");
        }
        return iQChildElementXmlStringBuilder;
    }
}
