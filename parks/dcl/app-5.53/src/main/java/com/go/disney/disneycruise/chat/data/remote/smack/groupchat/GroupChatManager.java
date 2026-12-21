package com.go.disney.disneycruise.chat.data.remote.smack.groupchat;

import android.content.res.Resources;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatMessage;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.inject.Inject;
import org.jivesoftware.smack.MessageListener;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smackx.disco.packet.DiscoverItems;
import org.jivesoftware.smackx.muc.DefaultParticipantStatusListener;
import org.jivesoftware.smackx.muc.InvitationListener;
import org.jivesoftware.smackx.muc.MultiUserChat;
import org.jivesoftware.smackx.muc.MultiUserChatException;
import org.jivesoftware.smackx.muc.packet.MUCUser;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityFullJid;
import org.jxmpp.jid.EntityJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class GroupChatManager extends DefaultParticipantStatusListener implements InvitationListener, MessageListener {
    private static final String DEBUG_TAG = "smack - " + GroupChatManager.class.getSimpleName();
    private final ChatAnalytics chatAnalytics;
    private final ChatConversationRepository chatConversationRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ContactRepository contactRepository;
    private final DeskSelectionRepository deskSelectionRepository;
    private final IncomingMessageManager incomingMessageManager;
    private MessageRetrySystem messageRetrySystem;
    private final Resources resources;
    private final SmackGroupChatHelper smackGroupChatHelper;
    private SmackUtils smackUtils;

    @Inject
    public GroupChatManager(SmackGroupChatHelper smackGroupChatHelper, IncomingMessageManager incomingMessageManager, ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, Resources resources, SmackUtils smackUtils, ChatConversationRepository chatConversationRepository, DeskSelectionRepository deskSelectionRepository, MessageRetrySystem messageRetrySystem, ChatMetricsAnalytics chatMetricsAnalytics, ChatAnalytics chatAnalytics) {
        this.smackGroupChatHelper = smackGroupChatHelper;
        this.incomingMessageManager = incomingMessageManager;
        this.chatMessageRepository = chatMessageRepository;
        this.contactRepository = contactRepository;
        this.resources = resources;
        this.smackUtils = smackUtils;
        this.chatConversationRepository = chatConversationRepository;
        this.deskSelectionRepository = deskSelectionRepository;
        this.messageRetrySystem = messageRetrySystem;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.chatAnalytics = chatAnalytics;
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        this.smackGroupChatHelper.setXmppTcpConnection(connection, this);
    }

    public void shutdown() {
        this.smackGroupChatHelper.shutdown(this);
    }

    public void rejoinRooms() throws SmackException.NotConnectedException, SmackException.NoResponseException, IllegalStateException, InterruptedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        LogInstrumentation.i(DEBUG_TAG, "rejoinRooms()");
        List<String> chatGroupsIdsWithoutWorkgroups = this.contactRepository.getChatGroupsIdsWithoutWorkgroups();
        List<DiscoverItems.Item> hostedRooms = this.smackGroupChatHelper.getHostedRooms();
        for (String str : chatGroupsIdsWithoutWorkgroups) {
            try {
                if (this.smackGroupChatHelper.isGroupChatAlreadyCreated(str, hostedRooms)) {
                    this.smackGroupChatHelper.forceLeaveGroup(str);
                    this.smackGroupChatHelper.joinRoom(str, getLastMessageTimestamp(str), this);
                }
            } catch (Exception e) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong doing a rejoin to room: " + str);
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }
        for (String str2 : this.contactRepository.getWorkgroupChatsIds()) {
            String workGroupId = this.deskSelectionRepository.getWorkGroupId(str2);
            try {
                this.smackGroupChatHelper.forceLeaveGroup(str2);
                this.smackGroupChatHelper.createOrJoinRoom(str2, getLastMessageTimestamp(str2), this);
                this.smackGroupChatHelper.addUserLeaveFromGroupListener(str2, workGroupId);
            } catch (MultiUserChatException.MucAlreadyJoinedException e2) {
                LogInstrumentation.e(DEBUG_TAG, "MucAlreadyJoinedException for workgroupChat " + str2);
                e2.printStackTrace();
            } catch (MultiUserChatException.NotAMucServiceException e3) {
                LogInstrumentation.e(DEBUG_TAG, "something went wrong doing a rejoin to workgroup chat room: " + str2);
                this.chatMetricsAnalytics.recordHandledException(e3);
                e3.printStackTrace();
            }
        }
    }

    private Date getLastMessageTimestamp(final String chatId) {
        ChatMessage lastMessage = this.chatMessageRepository.getLastMessage(chatId);
        if (lastMessage == null) {
            return this.smackUtils.parseDate(this.chatConversationRepository.getConversationMessagesFetchPoint(chatId));
        }
        if (!lastMessage.isPushMessage()) {
            return this.smackUtils.parseDate(!lastMessage.getServerDelayTimestamp().isEmpty() ? lastMessage.getServerDelayTimestamp() : lastMessage.getServerReceivedTimestamp());
        }
        ChatMessage lastNonPushMessage = this.chatMessageRepository.getLastNonPushMessage(chatId);
        Date date = this.smackUtils.parseDate(this.chatConversationRepository.getConversationMessagesFetchPoint(chatId));
        if (lastNonPushMessage != null) {
            Date date2 = this.smackUtils.parseDate(!lastNonPushMessage.getServerDelayTimestamp().isEmpty() ? lastNonPushMessage.getServerDelayTimestamp() : lastNonPushMessage.getServerReceivedTimestamp());
            if (date2.after(date)) {
                return date2;
            }
        }
        return date;
    }

    private boolean isGroupCreated(final String groupId) throws Exception {
        return this.smackGroupChatHelper.isGroupChatAlreadyCreated(groupId, null);
    }

    private boolean alreadyJoined(final String groupId) throws IllegalStateException, SmackException.NotLoggedInException {
        return this.smackGroupChatHelper.alreadyJoined(groupId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smackx.muc.MultiUserChatException$MucNotJoinedException */
    public void leaveGroupChat(final String groupId) throws Exception {
        String stanzaId = "";
        try {
            Message messageCreateMessage = this.smackUtils.createMessage(groupId, "Left", Message.Type.groupchat);
            messageCreateMessage.setSubject("Left");
            stanzaId = messageCreateMessage.getStanzaId();
            insertGroupActionEvent(messageCreateMessage, groupId, this.resources.getString(R$string.chat_group_guest_left));
            this.smackGroupChatHelper.sendMessage(messageCreateMessage, groupId, this.messageRetrySystem);
            this.smackGroupChatHelper.leaveRoom(groupId, this);
            this.contactRepository.updateGuestConversationStatus(groupId, false);
            this.chatConversationRepository.updateMessagesFetchPoint(groupId, this.smackGroupChatHelper.getServerTime());
        } catch (Exception e) {
            this.chatMetricsAnalytics.trackLeaveGroupFailed(stanzaId, groupId, e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            throw e;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smackx.muc.MultiUserChatException$NotAMucServiceException */
    public void rejoinGroupChat(final String groupId) throws Exception {
        String stanzaId = "";
        String conversationMessagesFetchPoint = this.chatConversationRepository.getConversationMessagesFetchPoint(groupId);
        try {
            this.chatConversationRepository.updateMessagesFetchPoint(groupId, this.smackGroupChatHelper.getServerTime());
            this.smackGroupChatHelper.joinRoom(groupId, this.smackUtils.parseDate(conversationMessagesFetchPoint), this);
            Message messageCreateMessage = this.smackUtils.createMessage(groupId, AnalyticsConstants.JOINED, Message.Type.groupchat);
            messageCreateMessage.setSubject(AnalyticsConstants.JOINED);
            stanzaId = messageCreateMessage.getStanzaId();
            this.contactRepository.updateGuestConversationStatus(groupId, true);
            insertGroupActionEvent(messageCreateMessage, groupId, this.resources.getString(R$string.chat_group_guest_rejoined));
            this.smackGroupChatHelper.sendMessage(messageCreateMessage, groupId, this.messageRetrySystem);
        } catch (Exception e) {
            this.chatConversationRepository.updateMessagesFetchPoint(groupId, conversationMessagesFetchPoint);
            this.chatMetricsAnalytics.trackRejoinGroupFailed(stanzaId, groupId, e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            throw e;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smackx.muc.MultiUserChatException$MucAlreadyJoinedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smackx.muc.MultiUserChatException$NotAMucServiceException */
    public void startGroupCreationProcess(final List<String> localPartJids, final String groupId, final String rawMessage) throws Throwable {
        this.contactRepository.saveGroupChatConversation(localPartJids, groupId, true);
        Message messageCreateGroupMessage = this.smackUtils.createGroupMessage(groupId, rawMessage);
        this.chatMessageRepository.storeMessage(messageCreateGroupMessage, groupId, "Sending", MessageType.MESSAGE);
        try {
            if (!isGroupCreated(groupId)) {
                this.smackGroupChatHelper.createGroupChat(groupId, this, this);
                this.chatConversationRepository.updateMessagesFetchPoint(groupId, this.smackGroupChatHelper.getRoomCreationDate(groupId));
            } else if (!alreadyJoined(groupId)) {
                String serverTime = this.smackGroupChatHelper.getServerTime();
                this.smackGroupChatHelper.joinRoom(groupId, this.smackUtils.parseDate(serverTime), this);
                this.chatConversationRepository.updateMessagesFetchPoint(groupId, serverTime);
            }
            this.smackGroupChatHelper.sendGroupChatInvitations(groupId, localPartJids, this.messageRetrySystem);
            this.contactRepository.updateGroupCreationState(true, groupId);
            this.smackGroupChatHelper.sendMessage(messageCreateGroupMessage, groupId, this.messageRetrySystem);
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "something went wrong creating a group chat");
            e.printStackTrace();
            this.chatMessageRepository.updateSingleMessageState(messageCreateGroupMessage.getStanzaId(), "Failed");
            this.chatMetricsAnalytics.trackGroupSendMessageFailed(messageCreateGroupMessage.getStanzaId(), groupId, e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            this.chatAnalytics.trackSendMessageFailedAction();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public void sendGroupChatMessage(final String groupId, final String messageBody) throws SmackException.NotConnectedException, SmackException.NotLoggedInException {
        Message messageCreateGroupMessage = this.smackUtils.createGroupMessage(groupId, messageBody);
        try {
            this.chatMessageRepository.storeMessage(messageCreateGroupMessage, groupId, "Sending", MessageType.MESSAGE);
            this.smackGroupChatHelper.sendMessage(messageCreateGroupMessage, groupId, this.messageRetrySystem);
        } catch (SmackException.NotConnectedException | IllegalStateException | InterruptedException | SmackException.NotLoggedInException e) {
            this.chatMessageRepository.updateSingleMessageState(messageCreateGroupMessage.getStanzaId(), "Failed");
            this.chatMetricsAnalytics.trackGroupSendMessageFailed(messageCreateGroupMessage.getStanzaId(), groupId, e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
            this.chatAnalytics.trackSendMessageFailedAction();
        }
    }

    public void invitationReceived(XMPPConnection conn, MultiUserChat room, EntityJid inviter, String reason, String password, Message message, MUCUser.Invite invitation) throws Throwable {
        if (inviter == null || Strings.isNullOrEmpty(inviter.asEntityBareJidString())) {
            return;
        }
        if (inviter.asEntityBareJidString().contains("workgroup")) {
            onWorkgroupChatInvitationReceived(room, inviter, reason);
        } else {
            onGroupChatInvitationReceived(room, reason);
        }
    }

    private void onGroupChatInvitationReceived(MultiUserChat room, String reason) {
        List<String> arrayList = new ArrayList<>();
        String localDateTimeTz = DateUtils.formatLocalDateTimeTz(new Date(0L));
        String groupId = null;
        try {
            try {
                if (!TextUtils.isEmpty(reason)) {
                    groupId = this.smackGroupChatHelper.getGroupId(room);
                    if (groupId == null) {
                        throw new IllegalStateException("group Id in group chat invitation null");
                    }
                    if (!alreadyJoined(groupId)) {
                        room.addMessageListener(this);
                        room.addParticipantStatusListener(this);
                        localDateTimeTz = this.smackGroupChatHelper.getRoomCreationDate(room);
                        this.smackGroupChatHelper.joinRoom(groupId, this.smackUtils.parseDate(localDateTimeTz), this);
                        arrayList = getGroupChatUsers(reason);
                        arrayList.remove(this.smackUtils.getUserLocalPart());
                        Iterator<String> it = arrayList.iterator();
                        while (it.hasNext()) {
                            this.contactRepository.storeGroupContact(it.next());
                        }
                        if (CollectionsUtils.isNullOrEmpty(arrayList) || TextUtils.isEmpty(groupId)) {
                            return;
                        }
                    } else if (CollectionsUtils.isNullOrEmpty(arrayList) || TextUtils.isEmpty(groupId)) {
                        return;
                    }
                } else if (CollectionsUtils.isNullOrEmpty(arrayList) || TextUtils.isEmpty(null)) {
                    return;
                }
                this.contactRepository.saveGroupChatConversation(arrayList, groupId, true);
                this.contactRepository.updateGroupCreationState(true, groupId);
                this.chatConversationRepository.updateMessagesFetchPoint(groupId, localDateTimeTz);
            } catch (XMPPException.XMPPErrorException | MultiUserChatException.NotAMucServiceException | InterruptedException | SmackException.NotConnectedException | SmackException.NoResponseException | IOException | IllegalStateException | SmackException.NotLoggedInException e) {
                this.chatMetricsAnalytics.recordHandledException(e);
                e.printStackTrace();
                if (CollectionsUtils.isNullOrEmpty(arrayList) || TextUtils.isEmpty(null)) {
                    return;
                }
                this.contactRepository.saveGroupChatConversation(arrayList, null, true);
                this.contactRepository.updateGroupCreationState(true, null);
                this.chatConversationRepository.updateMessagesFetchPoint(null, localDateTimeTz);
            }
        } catch (Throwable th) {
            if (!CollectionsUtils.isNullOrEmpty(arrayList) && !TextUtils.isEmpty(null)) {
                this.contactRepository.saveGroupChatConversation(arrayList, null, true);
                this.contactRepository.updateGroupCreationState(true, null);
                this.chatConversationRepository.updateMessagesFetchPoint(null, localDateTimeTz);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0107  */
    private void onWorkgroupChatInvitationReceived(MultiUserChat room, EntityJid inviter, String reason) throws Throwable {
        String localDateTimeTz = DateUtils.formatLocalDateTimeTz(new Date(0L));
        String str = null;
        try {
            try {
                if (TextUtils.isEmpty(reason)) {
                    if (!Strings.isNullOrEmpty((String) null)) {
                        this.smackGroupChatHelper.addUserLeaveFromGroupListener(null, null);
                    }
                    if (Strings.isNullOrEmpty((String) null) || Strings.isNullOrEmpty((String) null)) {
                        return;
                    }
                    this.chatConversationRepository.saveWorkgroupChatConversation(null, null, true);
                    this.contactRepository.updateGroupCreationState(true, null);
                    this.chatConversationRepository.updateMessagesFetchPoint(null, localDateTimeTz);
                    return;
                }
                String groupId = this.smackGroupChatHelper.getGroupId(room);
                try {
                    try {
                        if (groupId == null) {
                            throw new IllegalStateException("group Id in group chat invitation null");
                        }
                        if (alreadyJoined(groupId)) {
                            if (!Strings.isNullOrEmpty(groupId)) {
                                this.smackGroupChatHelper.addUserLeaveFromGroupListener(groupId, null);
                            }
                            if (Strings.isNullOrEmpty(groupId) || Strings.isNullOrEmpty((String) null)) {
                                return;
                            }
                            this.chatConversationRepository.saveWorkgroupChatConversation(null, groupId, true);
                            this.contactRepository.updateGroupCreationState(true, groupId);
                            this.chatConversationRepository.updateMessagesFetchPoint(groupId, localDateTimeTz);
                            return;
                        }
                        room.addMessageListener(this);
                        room.addParticipantStatusListener(this);
                        String roomCreationDate = this.smackGroupChatHelper.getRoomCreationDate(room);
                        this.smackGroupChatHelper.joinRoom(groupId, this.smackUtils.parseDate(roomCreationDate), this);
                        String strAsEntityBareJidString = inviter.asEntityBareJidString();
                        this.contactRepository.storeWorkgroupContact(groupId, strAsEntityBareJidString, this.deskSelectionRepository.getWorkGroupName(strAsEntityBareJidString));
                        if (!Strings.isNullOrEmpty(groupId)) {
                            this.smackGroupChatHelper.addUserLeaveFromGroupListener(groupId, strAsEntityBareJidString);
                        }
                        if (Strings.isNullOrEmpty(groupId) || Strings.isNullOrEmpty(strAsEntityBareJidString)) {
                            return;
                        }
                        this.chatConversationRepository.saveWorkgroupChatConversation(strAsEntityBareJidString, groupId, true);
                        this.contactRepository.updateGroupCreationState(true, groupId);
                        this.chatConversationRepository.updateMessagesFetchPoint(groupId, roomCreationDate);
                        return;
                    } catch (XMPPException.XMPPErrorException | MultiUserChatException.NotAMucServiceException | InterruptedException | SmackException.NotConnectedException | SmackException.NoResponseException | IllegalStateException | SmackException.NotLoggedInException e) {
                        e = e;
                        str = groupId;
                    }
                } catch (Throwable th) {
                    th = th;
                    str = null;
                    str = groupId;
                    if (!Strings.isNullOrEmpty(str)) {
                        this.smackGroupChatHelper.addUserLeaveFromGroupListener(str, str);
                    }
                    if (!Strings.isNullOrEmpty(str)) {
                        this.chatConversationRepository.saveWorkgroupChatConversation(str, str, true);
                        this.contactRepository.updateGroupCreationState(true, str);
                        this.chatConversationRepository.updateMessagesFetchPoint(str, localDateTimeTz);
                    }
                    throw th;
                }
            } catch (XMPPException.XMPPErrorException | MultiUserChatException.NotAMucServiceException | InterruptedException | SmackException.NotConnectedException | SmackException.NoResponseException | IllegalStateException | SmackException.NotLoggedInException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
        try {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            if (!Strings.isNullOrEmpty(str)) {
                this.smackGroupChatHelper.addUserLeaveFromGroupListener(str, null);
            }
            if (Strings.isNullOrEmpty(str) || Strings.isNullOrEmpty(str)) {
                return;
            }
            this.chatConversationRepository.saveWorkgroupChatConversation(str, str, true);
            this.contactRepository.updateGroupCreationState(true, str);
            this.chatConversationRepository.updateMessagesFetchPoint(str, localDateTimeTz);
        } catch (Throwable th3) {
            th = th3;
            if (!Strings.isNullOrEmpty(str)) {
                this.smackGroupChatHelper.addUserLeaveFromGroupListener(str, str);
            }
            if (!Strings.isNullOrEmpty(str) && !Strings.isNullOrEmpty(str)) {
                this.chatConversationRepository.saveWorkgroupChatConversation(str, str, true);
                this.contactRepository.updateGroupCreationState(true, str);
                this.chatConversationRepository.updateMessagesFetchPoint(str, localDateTimeTz);
            }
            throw th;
        }
    }

    private List<String> getGroupChatUsers(final String rawString) {
        return Lists.newArrayList(rawString.split(Pattern.quote(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR)));
    }

    public void processMessage(Message message) throws Throwable {
        EntityBareJid entityBareJid;
        String senderFromGroupMessage = this.smackUtils.getSenderFromGroupMessage(message);
        if (senderFromGroupMessage == null || (entityBareJid = this.smackUtils.getEntityBareJid(senderFromGroupMessage)) == null) {
            return;
        }
        if (this.smackUtils.getUserJid().equals(entityBareJid.toString())) {
            updateOwnMessageWithServerTimestamp(message);
            return;
        }
        String subject = message.getSubject();
        if (!TextUtils.isEmpty(subject) && (subject.equals(AnalyticsConstants.JOINED) || subject.equals("Left"))) {
            processLeftJoinMessage(message, senderFromGroupMessage, subject.equals(AnalyticsConstants.JOINED));
        } else if (isMessageWithBodySentAfterFetchPoint(message)) {
            this.incomingMessageManager.newIncomingMessage(null, message, null);
        }
    }

    private void processLeftJoinMessage(final Message message, final String localPart, boolean isRejoinMessage) throws Throwable {
        String string;
        String localPart2 = this.smackUtils.getLocalPart(message);
        if (localPart2 == null) {
            LogInstrumentation.e(DEBUG_TAG, "trying to process a left/join message without groupId?!");
            return;
        }
        this.contactRepository.updateGroupChatContactState(localPart2, localPart, isRejoinMessage);
        Contact contact = this.contactRepository.getContact(localPart);
        if (contact != null) {
            String nickname = contact.getNickname();
            if (isRejoinMessage) {
                string = this.resources.getString(R$string.chat_group_user_rejoined, nickname);
            } else {
                string = this.resources.getString(R$string.chat_group_user_left, nickname);
            }
            insertGroupActionEvent(message, localPart2, string);
        }
    }

    private void updateOwnMessageWithServerTimestamp(final Message message) {
        this.chatMessageRepository.updateMessageServerTimestamp(message.getStanzaId(), this.smackUtils.getServerReceivedTimestampUTC(message), this.smackUtils.getServerDelayTimestampUTC(message));
    }

    private void insertGroupActionEvent(Message message, String groupId, String body) throws Throwable {
        message.setBody(body);
        this.chatMessageRepository.storeMessage(message, groupId, MessageType.ACTION_EVENT);
    }

    public void joined(EntityFullJid participant) {
        String str = DEBUG_TAG;
        LogInstrumentation.i(str, "a user joined to group chat");
        String senderFromGroupMessage = this.smackUtils.getSenderFromGroupMessage((Jid) participant);
        if (TextUtils.isEmpty(senderFromGroupMessage)) {
            LogInstrumentation.d(str, "a user joined with empty resource/nickname??!");
        } else {
            if (senderFromGroupMessage.equals(this.smackUtils.getUserEntityBareJid().getLocalpart().toString())) {
                return;
            }
            this.chatMessageRepository.updateGroupChatInvitationToReceived(participant.getLocalpartOrNull().toString(), senderFromGroupMessage);
        }
    }

    public String getServerTime() {
        return this.smackGroupChatHelper.getServerTime();
    }

    private boolean isMessageWithBodySentAfterFetchPoint(final Message message) {
        String localPart = this.smackUtils.getLocalPart(message);
        if (TextUtils.isEmpty(localPart)) {
            return false;
        }
        Date date = this.smackUtils.parseDate(this.chatConversationRepository.getConversationMessagesFetchPoint(localPart));
        SmackUtils smackUtils = this.smackUtils;
        return smackUtils.parseDate(smackUtils.getServerTimestampUTC(message)).after(date);
    }
}
