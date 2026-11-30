package org.jivesoftware.smackx.workgroup.agent;

import java.util.Collection;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smackx.workgroup.packet.AgentInfo;
import org.jivesoftware.smackx.workgroup.packet.AgentWorkgroups;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: classes7.dex */
public class Agent {
    private XMPPConnection connection;
    private final EntityBareJid workgroupJID;

    public static Collection<String> getWorkgroups(Jid jid, Jid jid2, XMPPConnection xMPPConnection) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        AgentWorkgroups agentWorkgroups = new AgentWorkgroups(jid2);
        agentWorkgroups.setTo(jid);
        return ((AgentWorkgroups) xMPPConnection.createStanzaCollectorAndSend(agentWorkgroups).nextResultOrThrow()).getWorkgroups();
    }

    Agent(XMPPConnection xMPPConnection, EntityBareJid entityBareJid) {
        this.connection = xMPPConnection;
        this.workgroupJID = entityBareJid;
    }

    public Jid getUser() {
        return this.connection.getUser();
    }

    public String getName() throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        AgentInfo agentInfo = new AgentInfo();
        agentInfo.setType(IQ.Type.get);
        agentInfo.setTo(this.workgroupJID);
        agentInfo.setFrom(getUser());
        return ((AgentInfo) this.connection.createStanzaCollectorAndSend(agentInfo).nextResultOrThrow()).getName();
    }

    public void setName(String str) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        AgentInfo agentInfo = new AgentInfo();
        agentInfo.setType(IQ.Type.set);
        agentInfo.setTo(this.workgroupJID);
        agentInfo.setFrom(getUser());
        agentInfo.setName(str);
        this.connection.createStanzaCollectorAndSend(agentInfo).nextResultOrThrow();
    }
}
