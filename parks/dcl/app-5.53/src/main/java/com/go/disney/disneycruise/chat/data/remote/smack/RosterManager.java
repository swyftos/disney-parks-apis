package com.go.disney.disneycruise.chat.data.remote.smack;

import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smack.roster.Roster;
import org.jivesoftware.smack.roster.RosterEntry;
import org.jivesoftware.smack.roster.RosterListener;
import org.jivesoftware.smack.roster.SubscribeListener;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.parts.Localpart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class RosterManager implements RosterListener, SubscribeListener {
    private final ChatConnectionStatus chatConnectionStatus;
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private XMPPTCPConnection connection;
    private final ContactRepository contactRepository;
    private final MessageRetrySystem messageRetrySystem;
    private Roster roster;
    private final SmackUtils smackUtils;

    @Inject
    public RosterManager(ContactRepository contactRepository, SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, MessageRetrySystem messageRetrySystem, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.contactRepository = contactRepository;
        this.smackUtils = smackUtils;
        this.chatConnectionStatus = chatConnectionStatus;
        this.messageRetrySystem = messageRetrySystem;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        this.connection = connection;
        Roster roster = this.roster;
        if (roster != null) {
            roster.removeRosterListener(this);
            this.roster.removeSubscribeListener(this);
        }
        Roster instanceFor = Roster.getInstanceFor(connection);
        this.roster = instanceFor;
        instanceFor.addRosterListener(this);
        this.roster.setSubscriptionMode(Roster.SubscriptionMode.manual);
        this.roster.addSubscribeListener(this);
    }

    public void shutdown() {
        try {
            Roster roster = this.roster;
            if (roster != null) {
                roster.removeRosterListener(this);
                this.roster.removeSubscribeListener(this);
                this.roster = null;
                this.connection = null;
            }
        } catch (Exception e) {
            LogInstrumentation.e("SMACK - Roster", "error on shutdown(): " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public void fetchRoster() throws SmackException.NotConnectedException, InterruptedException, IOException, SmackException.NotLoggedInException {
        LogInstrumentation.e("SMACK - Roster", "fetchRoster()");
        addStateRoomContactsToRoster();
        storeContactsIfNeeded(getRosterEntries());
    }

    private void addStateRoomContactsToRoster() {
        List<Contact> notInRosterStateroomContacts = this.contactRepository.getNotInRosterStateroomContacts();
        if (CollectionsUtils.isNullOrEmpty(notInRosterStateroomContacts)) {
            return;
        }
        for (Contact contact : notInRosterStateroomContacts) {
            if (addUserToRoster(contact.getId())) {
                this.contactRepository.updateContactRosterStatus(contact.getId(), true);
            }
        }
    }

    private boolean isChatNotConnected() {
        ChatConnectionStatus chatConnectionStatus = this.chatConnectionStatus;
        if (chatConnectionStatus == null) {
            LogInstrumentation.e("SMACK - Roster", "isChatNotConnected: chatConnectionStatus == null");
            return true;
        }
        if (chatConnectionStatus.getConnectionStatus() == null) {
            LogInstrumentation.e("SMACK - Roster", "isChatNotConnected: chatConnectionStatus.getConnectionStatus() == null");
            return true;
        }
        if (1 != this.chatConnectionStatus.getConnectionStatus().intValue()) {
            LogInstrumentation.e("SMACK - Roster", "isChatNotConnected: chatConnectionStatus != AUTHENTICATED");
            return true;
        }
        if (this.roster != null) {
            return false;
        }
        LogInstrumentation.e("SMACK - Roster", "isChatNotConnected: roster == null");
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    private Set<RosterEntry> getRosterEntries() throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        LogInstrumentation.e("SMACK - Roster", "getRosterEntries()");
        if (isChatNotConnected()) {
            throw new SmackException.NotConnectedException();
        }
        this.roster.reloadAndWait();
        return this.roster.getEntries();
    }

    private void storeContactsIfNeeded(final Set<RosterEntry> rosterEntries) throws IOException {
        if (CollectionsUtils.isNullOrEmpty(rosterEntries)) {
            return;
        }
        Iterator<RosterEntry> it = rosterEntries.iterator();
        while (it.hasNext()) {
            this.contactRepository.storeContact(it.next().getJid().getLocalpartOrNull().toString(), true);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    public boolean addUserToRoster(final String localpartJid) throws SmackException.NotConnectedException {
        try {
            LogInstrumentation.e("SMACK - Roster", "addUserToRoster() - " + localpartJid);
            if (isChatNotConnected()) {
                throw new SmackException.NotConnectedException();
            }
            EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid(localpartJid, Message.Type.chat);
            this.roster.createEntry(entityBareJid, localpartJid, (String[]) null);
            Presence presence = new Presence(Presence.Type.available);
            presence.setFrom(this.smackUtils.getUserEntityBareJid());
            presence.setTo(entityBareJid);
            this.connection.sendStanza(presence);
            return true;
        } catch (InterruptedException | SmackException.NotLoggedInException | XMPPException.XMPPErrorException | SmackException.NotConnectedException | SmackException.NoResponseException e) {
            LogInstrumentation.d("SMACK - Roster", "Exception in add user to roster: " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    public void blockContact(final String contactId) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        LogInstrumentation.e("SMACK - Roster", "blockContact() - " + contactId);
        if (isChatNotConnected()) {
            throw new SmackException.NotConnectedException();
        }
        RosterEntry entry = this.roster.getEntry(this.smackUtils.getEntityBareJid(contactId));
        if (entry != null) {
            this.roster.removeEntry(entry);
        }
        this.contactRepository.blockContact(contactId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    public void unblockContact(final String contactId) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        LogInstrumentation.e("SMACK - Roster", "unblockContact() - " + contactId);
        if (isChatNotConnected()) {
            throw new SmackException.NotConnectedException();
        }
        this.roster.createEntry(this.smackUtils.getEntityBareJid(contactId), contactId, (String[]) null);
        this.contactRepository.unblockContact(contactId);
    }

    public void entriesAdded(Collection<Jid> addresses) {
        LogInstrumentation.d("SMACK - Roster", "entries added: " + addresses.size());
        try {
            Iterator<Jid> it = addresses.iterator();
            while (it.hasNext()) {
                Localpart localpartOrNull = it.next().getLocalpartOrNull();
                if (localpartOrNull != null) {
                    this.contactRepository.executeContactStoreAndUpdateProcess(localpartOrNull.toString(), true);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public void entriesUpdated(Collection<Jid> addresses) {
        LogInstrumentation.d("SMACK - Roster", "entries updated: " + addresses.size());
    }

    public void entriesDeleted(Collection<Jid> addresses) {
        LogInstrumentation.d("SMACK - Roster", "entries deleted: " + addresses.size());
    }

    public void presenceChanged(Presence presence) {
        String localPart = this.smackUtils.getLocalPart(presence);
        LogInstrumentation.d("SMACK - Roster", String.format("presence changed: %1s from: %2s", presence.getType().name(), localPart));
        if (localPart == null) {
            LogInstrumentation.e("SMACK - Roster", "something went wrong updating a presence without localpart");
            return;
        }
        this.contactRepository.updateContactStatus(localPart);
        if (Presence.Type.available == presence.getType()) {
            this.messageRetrySystem.sendNotReceivedOneOnOneMessages(localPart);
            this.messageRetrySystem.dispatchGroupChatInvitationWithoutReceivedStatus(localPart);
            this.messageRetrySystem.dispatchGroupChatActionEventWithoutReceivedStatus(localPart);
            this.messageRetrySystem.dispatchNickNameChangeWithoutReceivedStatus(localPart);
        }
    }

    public SubscribeListener.SubscribeAnswer processSubscribe(Jid from, Presence subscribeRequest) {
        if (this.contactRepository.isContactBlocked(from.getLocalpartOrNull().toString())) {
            return SubscribeListener.SubscribeAnswer.Deny;
        }
        return SubscribeListener.SubscribeAnswer.ApproveAndAlsoRequestIfRequired;
    }
}
