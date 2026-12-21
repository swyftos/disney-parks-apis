package com.go.disney.disneycruise.chat.data.remote.smack.groupchat;

import android.text.TextUtils;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element.ChatMarkersElements$MarkableExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupChatStanzaListener;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupInvitationAckFromServer;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupInvitationStanzaListener;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupMessageAckFromServer;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener.GroupMessageStanzaListener;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.inject.Inject;
import org.jivesoftware.smack.MessageListener;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.filter.AndFilter;
import org.jivesoftware.smack.filter.MessageTypeFilter;
import org.jivesoftware.smack.filter.NotFilter;
import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.filter.StanzaTypeFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smackx.disco.ServiceDiscoveryManager;
import org.jivesoftware.smackx.disco.packet.DiscoverItems;
import org.jivesoftware.smackx.muc.Affiliate;
import org.jivesoftware.smackx.muc.InvitationListener;
import org.jivesoftware.smackx.muc.MucEnterConfiguration;
import org.jivesoftware.smackx.muc.MultiUserChat;
import org.jivesoftware.smackx.muc.MultiUserChatException;
import org.jivesoftware.smackx.muc.MultiUserChatManager;
import org.jivesoftware.smackx.muc.ParticipantStatusListener;
import org.jivesoftware.smackx.muc.packet.MUCUser;
import org.jivesoftware.smackx.time.EntityTimeManager;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityFullJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.parts.Localpart;
import org.jxmpp.jid.parts.Resourcepart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class SmackGroupChatHelper {
    private final ChatConnectionStatus chatConnectionStatus;
    private final ChatConversationRepository chatConversationRepository;
    private ChatMessageRepository chatMessageRepository;
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private XMPPTCPConnection connection;
    private List<String> groupChatListenerIds = new LinkedList();
    private MultiUserChatManager manager;
    private final SmackConfigValues smackConfigValues;
    private final SmackUtils smackUtils;
    private final WorkgroupQueueRepository workgroupQueueRepository;
    private static final StanzaFilter INVITATION_FILTER = new AndFilter(new StanzaFilter[]{StanzaTypeFilter.MESSAGE, new StanzaExtensionFilter(new MUCUser()), new NotFilter(MessageTypeFilter.ERROR)});
    private static final String DEBUG_TAG = "SMACK - " + SmackGroupChatHelper.class.getSimpleName();

    @Inject
    public SmackGroupChatHelper(SmackConfigValues smackConfigValues, SmackUtils smackUtils, ChatConnectionStatus chatConnectionStatus, ChatMessageRepository chatMessageRepository, ChatMetricsAnalytics chatMetricsAnalytics, ChatConversationRepository chatConversationRepository, WorkgroupQueueRepository workgroupQueueRepository) {
        this.smackConfigValues = smackConfigValues;
        this.smackUtils = smackUtils;
        this.chatConnectionStatus = chatConnectionStatus;
        this.chatMessageRepository = chatMessageRepository;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.chatConversationRepository = chatConversationRepository;
        this.workgroupQueueRepository = workgroupQueueRepository;
    }

    void setXmppTcpConnection(final XMPPTCPConnection connection, final InvitationListener listener) {
        this.connection = connection;
        MultiUserChatManager multiUserChatManager = this.manager;
        if (multiUserChatManager != null) {
            multiUserChatManager.removeInvitationListener(listener);
        }
        this.groupChatListenerIds.clear();
        MultiUserChatManager instanceFor = MultiUserChatManager.getInstanceFor(connection);
        this.manager = instanceFor;
        instanceFor.addInvitationListener(listener);
    }

    public void shutdown(final InvitationListener listener) {
        try {
            MultiUserChatManager multiUserChatManager = this.manager;
            if (multiUserChatManager != null) {
                multiUserChatManager.removeInvitationListener(listener);
                this.manager = null;
            }
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "error on shutdown(): " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    private MultiUserChat getMultiUserChat(final String groupId) throws IllegalStateException, SmackException.NotLoggedInException {
        EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid(groupId, Message.Type.groupchat);
        if (this.manager == null) {
            throw new IllegalStateException();
        }
        if (1 != this.chatConnectionStatus.getConnectionStatus().intValue()) {
            LogInstrumentation.e(DEBUG_TAG, "chatConnectionStatus != AUTHENTICATED");
            throw new SmackException.NotLoggedInException();
        }
        return this.manager.getMultiUserChat(entityBareJid);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    boolean isGroupChatAlreadyCreated(final String groupId, List<DiscoverItems.Item> hostedRooms) throws SmackException.NotConnectedException, SmackException.NoResponseException, IllegalStateException, InterruptedException, XMPPException.XMPPErrorException {
        if (this.manager == null) {
            throw new IllegalStateException();
        }
        EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid(groupId, Message.Type.groupchat);
        if (hostedRooms == null) {
            hostedRooms = getHostedRooms();
        }
        Iterator<DiscoverItems.Item> it = hostedRooms.iterator();
        while (it.hasNext()) {
            if (it.next().getEntityID().equals(entityBareJid)) {
                LogInstrumentation.d(DEBUG_TAG, String.format("groupId: %1s, found in hosted rooms", groupId));
                return true;
            }
        }
        return false;
    }

    List<DiscoverItems.Item> getHostedRooms() throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        LogInstrumentation.d(DEBUG_TAG, "getting hosted rooms by the user");
        return ServiceDiscoveryManager.getInstanceFor(this.connection).discoverItems(this.smackUtils.getGroupChatDomainBareJid()).getItems();
    }

    boolean alreadyJoined(final String groupId) throws IllegalStateException, SmackException.NotLoggedInException {
        return getMultiUserChat(groupId).isJoined();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    void createGroupChat(final String groupId, final MessageListener messageListener, final ParticipantStatusListener statusListener) throws SmackException.NotConnectedException, SmackException.NoResponseException, IllegalStateException, InterruptedException, MultiUserChatException.NotAMucServiceException, MultiUserChatException.MucAlreadyJoinedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        MultiUserChat multiUserChat = getMultiUserChat(groupId);
        if (multiUserChat.isJoined()) {
            return;
        }
        multiUserChat.createOrJoin(Resourcepart.fromOrThrowUnchecked(this.smackConfigValues.getUserGroupChatNickname()));
        configureRoom(multiUserChat);
        multiUserChat.addMessageListener(messageListener);
        multiUserChat.addParticipantStatusListener(statusListener);
    }

    private void configureRoom(MultiUserChat multiUserChat) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        multiUserChat.sendConfigurationForm(multiUserChat.getConfigurationForm().getFillableForm());
    }

    void sendGroupChatInvitations(final String groupId, final List<String> localPartJids, final GroupInvitationAckFromServer groupInvitationAckFromServer) throws Exception {
        String strLocalPartJidsSeparatedString = localPartJidsSeparatedString(localPartJids);
        Iterator<String> it = localPartJids.iterator();
        while (it.hasNext()) {
            sendGroupChatInvitation(null, it.next(), groupId, strLocalPartJidsSeparatedString, groupInvitationAckFromServer);
        }
    }

    public void sendGroupChatInvitation(final String stanzaId, final String localPartJid, final String groupId, final String stringGroupUser, final GroupInvitationAckFromServer groupInvitationAckFromServer) throws Exception {
        MultiUserChat multiUserChat = getMultiUserChat(groupId);
        LogInstrumentation.d(DEBUG_TAG, String.format("requesting to OF list of owners of the group with Id: %1s to know if I can send invitation to %2s.", groupId, localPartJid));
        if (!Resourcepart.fromOrThrowUnchecked(this.smackConfigValues.getUserGroupChatNickname()).equals(((Affiliate) multiUserChat.getOwners().get(0)).getNick())) {
            this.chatMessageRepository.deleteGroupInvitationMessage(groupId, localPartJid);
            return;
        }
        EntityBareJid entityBareJid = this.smackUtils.getEntityBareJid(localPartJid);
        Message message = new Message();
        if (stanzaId == null) {
            stanzaId = message.setStanzaId();
        }
        message.setStanzaId(stanzaId);
        message.addExtension(ChatMarkersElements$MarkableExtension.INSTANCE);
        this.chatMessageRepository.saveGroupInvitationMessage(message.getStanzaId(), groupId, localPartJid, stringGroupUser);
        acknowledgementFromServer(message, new GroupInvitationStanzaListener(groupInvitationAckFromServer, message));
        multiUserChat.invite(message, entityBareJid, stringGroupUser);
    }

    private String localPartJidsSeparatedString(final List<String> localPartJids) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.smackConfigValues.getUserLocalpart());
        for (String str : localPartJids) {
            sb.append(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR);
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    void joinRoom(final String groupId, final Date messagesHistoryDate, MessageListener messageListener) throws SmackException.NotConnectedException, SmackException.NoResponseException, IllegalStateException, MultiUserChatException.NotAMucServiceException, InterruptedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        MultiUserChat multiUserChat = getMultiUserChat(groupId);
        multiUserChat.addMessageListener(messageListener);
        MucEnterConfiguration.Builder enterConfigurationBuilder = multiUserChat.getEnterConfigurationBuilder(Resourcepart.fromOrThrowUnchecked(this.smackConfigValues.getUserGroupChatNickname()));
        enterConfigurationBuilder.requestHistorySince(messagesHistoryDate);
        multiUserChat.join(enterConfigurationBuilder.build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    void createOrJoinRoom(final String groupId, final Date messagesHistoryDate, MessageListener messageListener) throws SmackException.NotConnectedException, SmackException.NoResponseException, IllegalStateException, MultiUserChatException.NotAMucServiceException, InterruptedException, MultiUserChatException.MucAlreadyJoinedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        MultiUserChat multiUserChat = getMultiUserChat(groupId);
        multiUserChat.addMessageListener(messageListener);
        MucEnterConfiguration.Builder enterConfigurationBuilder = multiUserChat.getEnterConfigurationBuilder(Resourcepart.fromOrThrowUnchecked(this.smackConfigValues.getUserGroupChatNickname()));
        enterConfigurationBuilder.requestHistorySince(messagesHistoryDate);
        MultiUserChat.MucCreateConfigFormHandle mucCreateConfigFormHandleCreateOrJoin = multiUserChat.createOrJoin(enterConfigurationBuilder.build());
        if (mucCreateConfigFormHandleCreateOrJoin != null) {
            mucCreateConfigFormHandleCreateOrJoin.makeInstant();
        }
    }

    String getRoomCreationDate(final MultiUserChat room) {
        String localDateTimeTz = DateUtils.formatLocalDateTimeTz(new Date(0L));
        try {
            MultiUserChatManager multiUserChatManager = this.manager;
            if (multiUserChatManager == null) {
                throw new IllegalStateException();
            }
            return multiUserChatManager.getRoomInfo(room.getRoom()).getForm().getField("x-muc#roominfo_creationdate").getFirstValue();
        } catch (SmackException.NoResponseException | XMPPException.XMPPErrorException | InterruptedException | SmackException.NotConnectedException | IllegalStateException | NullPointerException e) {
            LogInstrumentation.e(DEBUG_TAG, "couldn't get room creation date, returning Date(0) UTC in String format.");
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return localDateTimeTz;
        }
    }

    String getRoomCreationDate(final String groupId) {
        String localDateTimeTz = DateUtils.formatLocalDateTimeTz(new Date(0L));
        try {
            return getRoomCreationDate(getMultiUserChat(groupId));
        } catch (SmackException.NotLoggedInException e) {
            LogInstrumentation.e(DEBUG_TAG, "couldn't get room creation date, returning Date(0) UTC in String format.");
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return localDateTimeTz;
        }
    }

    void forceLeaveGroup(final String groupId) throws SmackException.NotConnectedException, InterruptedException {
        Presence presence = new Presence(Presence.Type.unavailable);
        presence.setTo(this.smackUtils.getUserEntityFullJid(groupId));
        presence.setFrom(this.connection.getUser());
        this.connection.sendStanza(presence);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    void leaveRoom(final String groupId, final MessageListener messageListener) throws SmackException.NotConnectedException, IllegalStateException, SmackException.NoResponseException, InterruptedException, MultiUserChatException.MucNotJoinedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        MultiUserChat multiUserChat = getMultiUserChat(groupId);
        multiUserChat.removeMessageListener(messageListener);
        multiUserChat.leave();
    }

    public void sendMessage(final Message message, final String groupId, final GroupMessageAckFromServer groupMessageAckFromServer) throws SmackException.NotConnectedException, IllegalStateException, InterruptedException, SmackException.NotLoggedInException {
        MultiUserChat multiUserChat = getMultiUserChat(groupId);
        if (groupMessageAckFromServer != null) {
            acknowledgementFromServer(message, new GroupMessageStanzaListener(groupMessageAckFromServer, message));
        }
        multiUserChat.sendMessage(message);
    }

    String getGroupId(final MultiUserChat room) {
        Localpart localpartOrNull = room.getRoom().getLocalpartOrNull();
        if (localpartOrNull == null) {
            return null;
        }
        return localpartOrNull.toString();
    }

    private void acknowledgementFromServer(final Message message, final GroupChatStanzaListener groupChatStanzaListener) {
        try {
            this.connection.addStanzaIdAcknowledgedListener(message.getStanzaId(), groupChatStanzaListener);
        } catch (Exception e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
    }

    String getServerTime() {
        String localDateTimeTz = DateUtils.formatLocalDateTimeTz(new Date(0L));
        try {
            return EntityTimeManager.getInstanceFor(this.connection).getTime(this.smackUtils.getChatDomainBareJid()).getUtc();
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "couldn't get serverTime! using local device current time.");
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return localDateTimeTz;
        }
    }

    private boolean workgroupHasListener(String groupId) {
        Iterator<String> it = this.groupChatListenerIds.iterator();
        while (it.hasNext()) {
            if (it.next().equals(groupId)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public void addUserLeaveFromGroupListener(final String groupId, final String workgroupId) {
        try {
            if (workgroupHasListener(groupId)) {
                return;
            }
            MultiUserChat multiUserChat = getMultiUserChat(groupId);
            this.groupChatListenerIds.add(groupId);
            updateWorkGroupChatState(groupId, workgroupId);
            multiUserChat.addParticipantStatusListener(new ParticipantStatusListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.groupchat.SmackGroupChatHelper.1
                public void adminGranted(EntityFullJid participant) {
                }

                public void adminRevoked(EntityFullJid participant) {
                }

                public void banned(EntityFullJid participant, Jid actor, String reason) {
                }

                public void kicked(EntityFullJid participant, Jid actor, String reason) {
                }

                public void membershipGranted(EntityFullJid participant) {
                }

                public void membershipRevoked(EntityFullJid participant) {
                }

                public void moderatorGranted(EntityFullJid participant) {
                }

                public void moderatorRevoked(EntityFullJid participant) {
                }

                public void nicknameChanged(EntityFullJid participant, Resourcepart newNickname) {
                }

                public void ownershipGranted(EntityFullJid participant) {
                }

                public void ownershipRevoked(EntityFullJid participant) {
                }

                public void voiceGranted(EntityFullJid participant) {
                }

                public void voiceRevoked(EntityFullJid participant) {
                }

                public void joined(EntityFullJid participant) {
                    SmackGroupChatHelper.this.updateWorkGroupChatState(groupId, workgroupId);
                    SmackGroupChatHelper.this.chatMetricsAnalytics.trackCrewMemberStartedChatWithGuestEvent();
                    SmackGroupChatHelper.this.chatMetricsAnalytics.updateQueuePositionTimestamp(ChatUtils.getWorkgroup(groupId), 0L);
                }

                public void left(EntityFullJid participant) {
                    SmackGroupChatHelper.this.updateWorkGroupChatState(groupId, workgroupId);
                    SmackGroupChatHelper.this.chatMetricsAnalytics.trackGuestServicesChatEndedEvent();
                }
            });
        } catch (SmackException.NotLoggedInException e) {
            LogInstrumentation.e(DEBUG_TAG, "couldn't get getMultiUserChat! using groupId.");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWorkGroupChatState(String groupId, String workgroupId) {
        LogInstrumentation.d(DEBUG_TAG, "Update Work Group Chat State groupId " + groupId + ",  workgroupId " + workgroupId);
        if (hasWorkgroupAgentActive(groupId)) {
            this.chatConversationRepository.saveStateChatConversation(groupId, workgroupId, true, true);
            this.workgroupQueueRepository.deleteWorkgroupQueue(workgroupId);
        } else {
            this.chatConversationRepository.saveStateChatConversation(groupId, workgroupId, false, true);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public boolean hasWorkgroupAgentActive(final String groupId) {
        String workgroupFromChatId = getWorkgroupFromChatId(groupId);
        try {
            MultiUserChat multiUserChat = getMultiUserChat(groupId);
            LogInstrumentation.d(DEBUG_TAG, "Eval " + groupId + " with" + multiUserChat.getOccupants() + "occupants.");
            for (EntityFullJid entityFullJid : multiUserChat.getOccupants()) {
                String string = entityFullJid.getResourceOrEmpty().toString();
                String str = DEBUG_TAG;
                LogInstrumentation.d(str, "Eval " + groupId + " with occupant " + string);
                if (!TextUtils.isEmpty(string) && !string.contains("@") && !string.equals(workgroupFromChatId)) {
                    if (Presence.Type.available.equals(multiUserChat.getOccupantPresence(entityFullJid).getType())) {
                        LogInstrumentation.d(str, "Agent " + string + " is active in chat " + groupId);
                        return true;
                    }
                    LogInstrumentation.d(str, "Agent " + string + " is not active in chat " + groupId);
                }
            }
        } catch (SmackException.NotLoggedInException e) {
            e.printStackTrace();
        }
        LogInstrumentation.e(DEBUG_TAG, "No Agent active in chat " + groupId);
        return false;
    }

    public String getWorkgroupFromChatId(String chatId) {
        return ChatUtils.getWorkgroup(chatId);
    }
}
