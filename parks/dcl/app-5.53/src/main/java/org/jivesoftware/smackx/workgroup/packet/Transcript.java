package org.jivesoftware.smackx.workgroup.packet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.Stanza;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Transcript extends IQ {
    private final List<Stanza> packets;
    private final String sessionID;

    public Transcript(String str) {
        this(str, new ArrayList());
    }

    public Transcript(String str, List<Stanza> list) {
        super("transcript", "http://jabber.org/protocol/workgroup");
        this.sessionID = str;
        this.packets = list;
    }

    public String getSessionID() {
        return this.sessionID;
    }

    public List<Stanza> getPackets() {
        return Collections.unmodifiableList(this.packets);
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.append(" sessionID=\"").append((CharSequence) this.sessionID).append("\">");
        Iterator<Stanza> it = this.packets.iterator();
        while (it.hasNext()) {
            iQChildElementXmlStringBuilder.append(it.next().toXML());
        }
        return iQChildElementXmlStringBuilder;
    }
}
