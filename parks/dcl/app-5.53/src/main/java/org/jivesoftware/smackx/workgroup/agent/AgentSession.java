package org.jivesoftware.smackx.workgroup.agent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.filter.AndFilter;
import org.jivesoftware.smack.filter.FromMatchesFilter;
import org.jivesoftware.smack.filter.OrFilter;
import org.jivesoftware.smack.filter.StanzaTypeFilter;
import org.jivesoftware.smack.iqrequest.AbstractIqRequestHandler;
import org.jivesoftware.smack.iqrequest.IQRequestHandler;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smack.packet.PresenceBuilder;
import org.jivesoftware.smack.packet.StandardExtensionElement;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smackx.muc.packet.MUCUser;
import org.jivesoftware.smackx.search.ReportedData;
import org.jivesoftware.smackx.workgroup.MetaData;
import org.jivesoftware.smackx.workgroup.QueueUser;
import org.jivesoftware.smackx.workgroup.WorkgroupInvitation;
import org.jivesoftware.smackx.workgroup.WorkgroupInvitationListener;
import org.jivesoftware.smackx.workgroup.ext.history.AgentChatHistory;
import org.jivesoftware.smackx.workgroup.ext.history.ChatMetadata;
import org.jivesoftware.smackx.workgroup.ext.macros.MacroGroup;
import org.jivesoftware.smackx.workgroup.ext.macros.Macros;
import org.jivesoftware.smackx.workgroup.ext.notes.ChatNotes;
import org.jivesoftware.smackx.workgroup.packet.AgentStatus;
import org.jivesoftware.smackx.workgroup.packet.DepartQueuePacket;
import org.jivesoftware.smackx.workgroup.packet.MonitorPacket;
import org.jivesoftware.smackx.workgroup.packet.OccupantsInfo;
import org.jivesoftware.smackx.workgroup.packet.OfferRequestProvider;
import org.jivesoftware.smackx.workgroup.packet.OfferRevokeProvider;
import org.jivesoftware.smackx.workgroup.packet.QueueDetails;
import org.jivesoftware.smackx.workgroup.packet.QueueOverview;
import org.jivesoftware.smackx.workgroup.packet.RoomInvitation;
import org.jivesoftware.smackx.workgroup.packet.RoomTransfer;
import org.jivesoftware.smackx.workgroup.packet.SessionID;
import org.jivesoftware.smackx.workgroup.packet.Transcript;
import org.jivesoftware.smackx.workgroup.packet.Transcripts;
import org.jivesoftware.smackx.workgroup.settings.GenericSettings;
import org.jivesoftware.smackx.workgroup.settings.SearchSettings;
import org.jivesoftware.smackx.xdata.form.FillableForm;
import org.jivesoftware.smackx.xdata.form.Form;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.parts.Resourcepart;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class AgentSession {
    private static final Logger LOGGER = Logger.getLogger(AgentSession.class.getName());
    private final Agent agent;
    private final XMPPConnection connection;
    private final List<WorkgroupInvitationListener> invitationListeners;
    private int maxChats;
    private final Map<String, List<String>> metaData;
    private final List<OfferListener> offerListeners;
    private final StanzaListener packetListener;
    private Presence.Mode presenceMode;
    private final List<QueueUsersListener> queueUsersListeners;
    private final TranscriptManager transcriptManager;
    private final TranscriptSearchManager transcriptSearchManager;
    private final EntityBareJid workgroupJID;
    private boolean online = false;
    private final Map<Resourcepart, WorkgroupQueue> queues = new HashMap();
    private AgentRoster agentRoster = null;

    public AgentSession(EntityBareJid entityBareJid, XMPPConnection xMPPConnection) {
        if (!xMPPConnection.isAuthenticated()) {
            throw new IllegalStateException("Must login to server before creating workgroup.");
        }
        this.workgroupJID = entityBareJid;
        this.connection = xMPPConnection;
        this.transcriptManager = new TranscriptManager(xMPPConnection);
        this.transcriptSearchManager = new TranscriptSearchManager(xMPPConnection);
        this.maxChats = -1;
        this.metaData = new HashMap();
        this.offerListeners = new ArrayList();
        this.invitationListeners = new ArrayList();
        this.queueUsersListeners = new ArrayList();
        OrFilter orFilter = new OrFilter(new StanzaTypeFilter(Presence.class), new StanzaTypeFilter(Message.class));
        StanzaListener stanzaListener = new StanzaListener() { // from class: org.jivesoftware.smackx.workgroup.agent.AgentSession.1
            @Override // org.jivesoftware.smack.StanzaListener
            public void processStanza(Stanza stanza) {
                try {
                    AgentSession.this.handlePacket(stanza);
                } catch (Exception e) {
                    AgentSession.LOGGER.log(Level.SEVERE, "Error processing packet", (Throwable) e);
                }
            }
        };
        this.packetListener = stanzaListener;
        xMPPConnection.addAsyncStanzaListener(stanzaListener, orFilter);
        IQ.Type type = IQ.Type.set;
        IQRequestHandler.Mode mode = IQRequestHandler.Mode.async;
        xMPPConnection.registerIQRequestHandler(new AbstractIqRequestHandler(OfferRequestProvider.OfferRequestPacket.ELEMENT, "http://jabber.org/protocol/workgroup", type, mode) { // from class: org.jivesoftware.smackx.workgroup.agent.AgentSession.2
            @Override // org.jivesoftware.smack.iqrequest.AbstractIqRequestHandler, org.jivesoftware.smack.iqrequest.IQRequestHandler
            public IQ handleIQRequest(IQ iq) {
                IQ iqCreateResultIQ = IQ.createResultIQ(iq);
                AgentSession.this.fireOfferRequestEvent((OfferRequestProvider.OfferRequestPacket) iq);
                return iqCreateResultIQ;
            }
        });
        xMPPConnection.registerIQRequestHandler(new AbstractIqRequestHandler(OfferRevokeProvider.OfferRevokePacket.ELEMENT, "http://jabber.org/protocol/workgroup", type, mode) { // from class: org.jivesoftware.smackx.workgroup.agent.AgentSession.3
            @Override // org.jivesoftware.smack.iqrequest.AbstractIqRequestHandler, org.jivesoftware.smack.iqrequest.IQRequestHandler
            public IQ handleIQRequest(IQ iq) {
                IQ iqCreateResultIQ = IQ.createResultIQ(iq);
                AgentSession.this.fireOfferRevokeEvent((OfferRevokeProvider.OfferRevokePacket) iq);
                return iqCreateResultIQ;
            }
        });
        this.agent = new Agent(xMPPConnection, entityBareJid);
    }

    public void close() {
        this.connection.removeAsyncStanzaListener(this.packetListener);
    }

    public AgentRoster getAgentRoster() throws SmackException.NotConnectedException, InterruptedException {
        AgentRoster agentRoster;
        if (this.agentRoster == null) {
            this.agentRoster = new AgentRoster(this.connection, this.workgroupJID);
        }
        int i = 0;
        while (true) {
            agentRoster = this.agentRoster;
            if (agentRoster.rosterInitialized || i > 2000) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
            i += XMPPTCPConnection.PacketWriter.QUEUE_SIZE;
        }
        return agentRoster;
    }

    public Presence.Mode getPresenceMode() {
        return this.presenceMode;
    }

    public int getMaxChats() {
        return this.maxChats;
    }

    public boolean isOnline() {
        return this.online;
    }

    public void setMetaData(String str, String str2) throws SmackException, InterruptedException, XMPPException {
        synchronized (this.metaData) {
            try {
                List<String> list = this.metaData.get(str);
                if (list == null || !list.get(0).equals(str2)) {
                    list.set(0, str2);
                    setStatus(this.presenceMode, this.maxChats);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeMetaData(String str) throws SmackException, InterruptedException, XMPPException {
        synchronized (this.metaData) {
            try {
                if (this.metaData.remove(str) != null) {
                    setStatus(this.presenceMode, this.maxChats);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<String> getMetaData(String str) {
        return this.metaData.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnline(boolean z) throws SmackException, InterruptedException, XMPPException {
        if (this.online == z) {
            return;
        }
        if (z) {
            Presence presenceBuild = ((PresenceBuilder) this.connection.getStanzaFactory().buildPresenceStanza().ofType(Presence.Type.available).to((Jid) this.workgroupJID)).build();
            presenceBuild.addExtension(new StandardExtensionElement(AgentStatus.ELEMENT_NAME, "http://jabber.org/protocol/workgroup"));
            this.online = z;
            return;
        }
        this.online = z;
        Presence presenceBuild2 = ((PresenceBuilder) this.connection.getStanzaFactory().buildPresenceStanza().ofType(Presence.Type.unavailable).to((Jid) this.workgroupJID)).build();
        presenceBuild2.addExtension(new StandardExtensionElement(AgentStatus.ELEMENT_NAME, "http://jabber.org/protocol/workgroup"));
        this.connection.sendStanza(presenceBuild2);
    }

    public void setStatus(Presence.Mode mode, int i) throws SmackException, InterruptedException, XMPPException {
        setStatus(mode, i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStatus(Presence.Mode mode, int i, String str) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        if (!this.online) {
            throw new IllegalStateException("Cannot set status when the agent is not online.");
        }
        if (mode == null) {
            mode = Presence.Mode.available;
        }
        this.presenceMode = mode;
        this.maxChats = i;
        PresenceBuilder status = ((PresenceBuilder) this.connection.getStanzaFactory().buildPresenceStanza().ofType(Presence.Type.available).setMode(mode).to((Jid) this.workgroupJID)).setStatus(str);
        StandardExtensionElement.Builder builder = StandardExtensionElement.builder(AgentStatus.ELEMENT_NAME, "http://jabber.org/protocol/workgroup");
        builder.addElement("max_chats", Integer.toString(i));
        status.addExtension(builder.build());
        status.addExtension(new MetaData(this.metaData));
        this.connection.createStanzaCollectorAndSend(new AndFilter(new StanzaTypeFilter(Presence.class), FromMatchesFilter.create(this.workgroupJID)), status.build()).nextResultOrThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStatus(Presence.Mode mode, String str) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        if (!this.online) {
            throw new IllegalStateException("Cannot set status when the agent is not online.");
        }
        if (mode == null) {
            mode = Presence.Mode.available;
        }
        this.presenceMode = mode;
        PresenceBuilder presenceBuilder = (PresenceBuilder) this.connection.getStanzaFactory().buildPresenceStanza().ofType(Presence.Type.available).setMode(mode).to(getWorkgroupJID());
        if (str != null) {
            presenceBuilder.setStatus(str);
        }
        Presence presenceBuild = presenceBuilder.build();
        presenceBuild.addExtension(new MetaData(this.metaData));
        this.connection.createStanzaCollectorAndSend(new AndFilter(new StanzaTypeFilter(Presence.class), FromMatchesFilter.create(this.workgroupJID)), presenceBuild).nextResultOrThrow();
    }

    public void dequeueUser(EntityJid entityJid) throws SmackException.NotConnectedException, InterruptedException, XMPPException {
        this.connection.sendStanza(new DepartQueuePacket(this.workgroupJID, entityJid));
    }

    public Transcripts getTranscripts(Jid jid) throws SmackException, InterruptedException, XMPPException {
        return this.transcriptManager.getTranscripts(this.workgroupJID, jid);
    }

    public Transcript getTranscript(String str) throws SmackException, InterruptedException, XMPPException {
        return this.transcriptManager.getTranscript(this.workgroupJID, str);
    }

    public Form getTranscriptSearchForm() throws SmackException, InterruptedException, XMPPException {
        return this.transcriptSearchManager.getSearchForm(this.workgroupJID.asDomainBareJid());
    }

    public ReportedData searchTranscripts(FillableForm fillableForm) throws SmackException, InterruptedException, XMPPException {
        return this.transcriptSearchManager.submitSearch(this.workgroupJID.asDomainBareJid(), fillableForm);
    }

    public OccupantsInfo getOccupantsInfo(String str) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        OccupantsInfo occupantsInfo = new OccupantsInfo(str);
        occupantsInfo.setType(IQ.Type.get);
        occupantsInfo.setTo(this.workgroupJID);
        return (OccupantsInfo) this.connection.createStanzaCollectorAndSend(occupantsInfo).nextResultOrThrow();
    }

    public Jid getWorkgroupJID() {
        return this.workgroupJID;
    }

    public Agent getAgent() {
        return this.agent;
    }

    public WorkgroupQueue getQueue(String str) {
        try {
            return getQueue(Resourcepart.from(str));
        } catch (XmppStringprepException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public WorkgroupQueue getQueue(Resourcepart resourcepart) {
        return this.queues.get(resourcepart);
    }

    public Iterator<WorkgroupQueue> getQueues() {
        return Collections.unmodifiableMap(new HashMap(this.queues)).values().iterator();
    }

    public void addQueueUsersListener(QueueUsersListener queueUsersListener) {
        synchronized (this.queueUsersListeners) {
            try {
                if (!this.queueUsersListeners.contains(queueUsersListener)) {
                    this.queueUsersListeners.add(queueUsersListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeQueueUsersListener(QueueUsersListener queueUsersListener) {
        synchronized (this.queueUsersListeners) {
            this.queueUsersListeners.remove(queueUsersListener);
        }
    }

    public void addOfferListener(OfferListener offerListener) {
        synchronized (this.offerListeners) {
            try {
                if (!this.offerListeners.contains(offerListener)) {
                    this.offerListeners.add(offerListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeOfferListener(OfferListener offerListener) {
        synchronized (this.offerListeners) {
            this.offerListeners.remove(offerListener);
        }
    }

    public void addInvitationListener(WorkgroupInvitationListener workgroupInvitationListener) {
        synchronized (this.invitationListeners) {
            try {
                if (!this.invitationListeners.contains(workgroupInvitationListener)) {
                    this.invitationListeners.add(workgroupInvitationListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeInvitationListener(WorkgroupInvitationListener workgroupInvitationListener) {
        synchronized (this.invitationListeners) {
            this.invitationListeners.remove(workgroupInvitationListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireOfferRequestEvent(OfferRequestProvider.OfferRequestPacket offerRequestPacket) {
        Offer offer = new Offer(this.connection, this, offerRequestPacket.getUserID(), offerRequestPacket.getUserJID(), getWorkgroupJID(), new Date(new Date().getTime() + ((long) (offerRequestPacket.getTimeout() * 1000))), offerRequestPacket.getSessionID(), offerRequestPacket.getMetaData(), offerRequestPacket.getContent());
        synchronized (this.offerListeners) {
            try {
                Iterator<OfferListener> it = this.offerListeners.iterator();
                while (it.hasNext()) {
                    it.next().offerReceived(offer);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireOfferRevokeEvent(OfferRevokeProvider.OfferRevokePacket offerRevokePacket) {
        RevokedOffer revokedOffer = new RevokedOffer(offerRevokePacket.getUserJID(), offerRevokePacket.getUserID(), getWorkgroupJID(), offerRevokePacket.getSessionID(), offerRevokePacket.getReason(), new Date());
        synchronized (this.offerListeners) {
            try {
                Iterator<OfferListener> it = this.offerListeners.iterator();
                while (it.hasNext()) {
                    it.next().offerRevoked(revokedOffer);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void fireInvitationEvent(Jid jid, String str, String str2, Jid jid2, Map<String, List<String>> map) {
        WorkgroupInvitation workgroupInvitation = new WorkgroupInvitation(this.connection.getUser(), jid, this.workgroupJID, str, str2, jid2, map);
        synchronized (this.invitationListeners) {
            try {
                Iterator<WorkgroupInvitationListener> it = this.invitationListeners.iterator();
                while (it.hasNext()) {
                    it.next().invitationReceived(workgroupInvitation);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void fireQueueUsersEvent(WorkgroupQueue workgroupQueue, WorkgroupQueue.Status status, int i, Date date, Set<QueueUser> set) {
        synchronized (this.queueUsersListeners) {
            try {
                for (QueueUsersListener queueUsersListener : this.queueUsersListeners) {
                    if (status != null) {
                        queueUsersListener.statusUpdated(workgroupQueue, status);
                    }
                    if (i != -1) {
                        queueUsersListener.averageWaitTimeUpdated(workgroupQueue, i);
                    }
                    if (date != null) {
                        queueUsersListener.oldestEntryUpdated(workgroupQueue, date);
                    }
                    if (set != null) {
                        queueUsersListener.usersUpdated(workgroupQueue, set);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePacket(Stanza stanza) {
        if (stanza instanceof Presence) {
            Presence presence = (Presence) stanza;
            Resourcepart resourceOrNull = presence.getFrom().getResourceOrNull();
            WorkgroupQueue workgroupQueue = this.queues.get(resourceOrNull);
            if (workgroupQueue == null) {
                workgroupQueue = new WorkgroupQueue(resourceOrNull);
                this.queues.put(resourceOrNull, workgroupQueue);
            }
            QueueOverview queueOverview = (QueueOverview) presence.getExtensionElement(QueueOverview.ELEMENT_NAME, QueueOverview.NAMESPACE);
            if (queueOverview != null) {
                if (queueOverview.getStatus() == null) {
                    workgroupQueue.setStatus(WorkgroupQueue.Status.CLOSED);
                } else {
                    workgroupQueue.setStatus(queueOverview.getStatus());
                }
                workgroupQueue.setAverageWaitTime(queueOverview.getAverageWaitTime());
                workgroupQueue.setOldestEntry(queueOverview.getOldestEntry());
                fireQueueUsersEvent(workgroupQueue, queueOverview.getStatus(), queueOverview.getAverageWaitTime(), queueOverview.getOldestEntry(), null);
                return;
            }
            QueueDetails queueDetails = (QueueDetails) stanza.getExtensionElement(QueueDetails.ELEMENT_NAME, "http://jabber.org/protocol/workgroup");
            if (queueDetails != null) {
                workgroupQueue.setUsers(queueDetails.getUsers());
                fireQueueUsersEvent(workgroupQueue, null, -1, null, queueDetails.getUsers());
                return;
            }
            WorkgroupQueue workgroupQueue2 = workgroupQueue;
            StandardExtensionElement standardExtensionElement = (StandardExtensionElement) presence.getExtensionElement("notify-agents", "http://jabber.org/protocol/workgroup");
            if (standardExtensionElement != null) {
                int i = Integer.parseInt(standardExtensionElement.getFirstElement("current-chats", "http://jabber.org/protocol/workgroup").getText());
                int i2 = Integer.parseInt(standardExtensionElement.getFirstElement("max-chats", "http://jabber.org/protocol/workgroup").getText());
                workgroupQueue2.setCurrentChats(i);
                workgroupQueue2.setMaxChats(i2);
                return;
            }
            return;
        }
        if (stanza instanceof Message) {
            Message message = (Message) stanza;
            MUCUser mUCUserFrom = MUCUser.from(message);
            MUCUser.Invite invite = mUCUserFrom != null ? mUCUserFrom.getInvite() : null;
            if (invite == null || !this.workgroupJID.equals((CharSequence) invite.getFrom())) {
                return;
            }
            SessionID sessionID = (SessionID) message.getExtensionElement("session", "http://jivesoftware.com/protocol/workgroup");
            String sessionID2 = sessionID != null ? sessionID.getSessionID() : null;
            MetaData metaData = (MetaData) message.getExtensionElement(MetaData.ELEMENT_NAME, "http://jivesoftware.com/protocol/workgroup");
            fireInvitationEvent(message.getFrom(), sessionID2, message.getBody(), message.getFrom(), metaData != null ? metaData.getMetaData() : null);
        }
    }

    public void setNote(String str, String str2) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        ChatNotes chatNotes = new ChatNotes();
        chatNotes.setType(IQ.Type.set);
        chatNotes.setTo(this.workgroupJID);
        chatNotes.setSessionID(str);
        chatNotes.setNotes(str2);
        this.connection.createStanzaCollectorAndSend(chatNotes).nextResultOrThrow();
    }

    public ChatNotes getNote(String str) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        ChatNotes chatNotes = new ChatNotes();
        chatNotes.setType(IQ.Type.get);
        chatNotes.setTo(this.workgroupJID);
        chatNotes.setSessionID(str);
        return (ChatNotes) this.connection.createStanzaCollectorAndSend(chatNotes).nextResultOrThrow();
    }

    public AgentChatHistory getAgentHistory(EntityBareJid entityBareJid, int i, Date date) throws SmackException.NotConnectedException, InterruptedException, XMPPException {
        AgentChatHistory agentChatHistory;
        if (date != null) {
            agentChatHistory = new AgentChatHistory(entityBareJid, i, date);
        } else {
            agentChatHistory = new AgentChatHistory(entityBareJid, i);
        }
        agentChatHistory.setType(IQ.Type.get);
        agentChatHistory.setTo(this.workgroupJID);
        return (AgentChatHistory) this.connection.createStanzaCollectorAndSend(agentChatHistory).nextResult();
    }

    public SearchSettings getSearchSettings() throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        SearchSettings searchSettings = new SearchSettings();
        searchSettings.setType(IQ.Type.get);
        searchSettings.setTo(this.workgroupJID);
        return (SearchSettings) this.connection.createStanzaCollectorAndSend(searchSettings).nextResultOrThrow();
    }

    public MacroGroup getMacros(boolean z) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        Macros macros = new Macros();
        macros.setType(IQ.Type.get);
        macros.setTo(this.workgroupJID);
        macros.setPersonal(!z);
        return ((Macros) this.connection.createStanzaCollectorAndSend(macros).nextResultOrThrow()).getRootGroup();
    }

    public void saveMacros(MacroGroup macroGroup) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        Macros macros = new Macros();
        macros.setType(IQ.Type.set);
        macros.setTo(this.workgroupJID);
        macros.setPersonal(true);
        macros.setPersonalMacroGroup(macroGroup);
        this.connection.createStanzaCollectorAndSend(macros).nextResultOrThrow();
    }

    public Map<String, List<String>> getChatMetadata(String str) throws SmackException.NotConnectedException, InterruptedException, XMPPException {
        ChatMetadata chatMetadata = new ChatMetadata();
        chatMetadata.setType(IQ.Type.get);
        chatMetadata.setTo(this.workgroupJID);
        chatMetadata.setSessionID(str);
        return ((ChatMetadata) this.connection.createStanzaCollectorAndSend(chatMetadata).nextResult()).getMetadata();
    }

    public void sendRoomInvitation(RoomInvitation.Type type, Jid jid, String str, String str2) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        RoomInvitation.RoomInvitationIQ roomInvitationIQ = new RoomInvitation.RoomInvitationIQ(new RoomInvitation(type, jid, str, str2));
        roomInvitationIQ.setType(IQ.Type.set);
        roomInvitationIQ.setTo(this.workgroupJID);
        roomInvitationIQ.setFrom(this.connection.getUser());
        this.connection.createStanzaCollectorAndSend(roomInvitationIQ).nextResultOrThrow();
    }

    public void sendRoomTransfer(RoomTransfer.Type type, String str, String str2, String str3) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        RoomTransfer.RoomTransferIQ roomTransferIQ = new RoomTransfer.RoomTransferIQ(new RoomTransfer(type, str, str2, str3));
        roomTransferIQ.setType(IQ.Type.set);
        roomTransferIQ.setTo(this.workgroupJID);
        roomTransferIQ.setFrom(this.connection.getUser());
        this.connection.createStanzaCollectorAndSend(roomTransferIQ).nextResultOrThrow();
    }

    public GenericSettings getGenericSettings(XMPPConnection xMPPConnection, String str) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        GenericSettings genericSettings = new GenericSettings();
        genericSettings.setType(IQ.Type.get);
        genericSettings.setTo(this.workgroupJID);
        return (GenericSettings) this.connection.createStanzaCollectorAndSend(genericSettings).nextResultOrThrow();
    }

    public boolean hasMonitorPrivileges(XMPPConnection xMPPConnection) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        MonitorPacket monitorPacket = new MonitorPacket();
        monitorPacket.setType(IQ.Type.get);
        monitorPacket.setTo(this.workgroupJID);
        return ((MonitorPacket) this.connection.createStanzaCollectorAndSend(monitorPacket).nextResultOrThrow()).isMonitor();
    }

    public void makeRoomOwner(XMPPConnection xMPPConnection, String str) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        MonitorPacket monitorPacket = new MonitorPacket();
        monitorPacket.setType(IQ.Type.set);
        monitorPacket.setTo(this.workgroupJID);
        monitorPacket.setSessionID(str);
        this.connection.createStanzaCollectorAndSend(monitorPacket).nextResultOrThrow();
    }
}
