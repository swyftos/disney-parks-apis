package com.go.disney.disneycruise.chat.presentation.ui.notifications;

import android.os.Bundle;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.model.MessageType;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatNotificationsManager {
    private final ChatMarkerManager chatMarkerManager;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ChatUnreadMessageNotifier chatUnreadMessageNotifier;
    private final DeskSelectionRepository deskSelectionRepository;
    private final GtmConfig gtmConfig;
    private final SmackUtils smackUtils;
    private final SmackConfigValues smackValues;
    private final UserDataValues userDataValues;

    @Inject
    public ChatNotificationsManager(ChatMessageRepository chatMessageRepository, DeskSelectionRepository deskSelectionRepository, ChatUnreadMessageNotifier chatUnreadMessageNotifier, UserDataValues userDataValues, SmackUtils smackUtils, SmackConfigValues smackValues, GtmConfig gtmConfig, ChatMetricsAnalytics chatMetricsAnalytics, ChatMarkerManager chatMarkerManager) {
        this.chatMessageRepository = chatMessageRepository;
        this.deskSelectionRepository = deskSelectionRepository;
        this.chatUnreadMessageNotifier = chatUnreadMessageNotifier;
        this.userDataValues = userDataValues;
        this.smackUtils = smackUtils;
        this.smackValues = smackValues;
        this.gtmConfig = gtmConfig;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.chatMarkerManager = chatMarkerManager;
    }

    public boolean canHandleNotificationPayload(Bundle data) {
        try {
            JsonObject asJsonObject = JsonParser.parseString(data.getString("extra", "")).getAsJsonObject();
            return (asJsonObject == null || asJsonObject.get("type") == null || !asJsonObject.get("type").getAsString().equals("chat")) ? false : true;
        } catch (Exception e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            return false;
        }
    }

    private ChatUnreadMessage parseChatMessage(Bundle data) {
        JsonObject asJsonObject = JsonParser.parseString(data.getString("extra", "")).getAsJsonObject();
        String asString = asJsonObject.get("messageId").getAsString();
        String strRemoveJidDomain = removeJidDomain(asJsonObject.get("fromJID").getAsString());
        String asString2 = asJsonObject.get("fromName").getAsString();
        String asString3 = asJsonObject.get("messageBody").getAsString();
        long time = OnBoardDateUtils.getCurrentDate().getTime();
        boolean zStartsWith = asString2.startsWith("Group Chat - ");
        String strReplace = asString2.replace("Group Chat - ", "");
        ChatUnreadMessage chatUnreadMessage = new ChatUnreadMessage();
        chatUnreadMessage.setId(asString);
        chatUnreadMessage.setChatId(strRemoveJidDomain);
        chatUnreadMessage.setSender(strReplace);
        chatUnreadMessage.setText(asString3);
        chatUnreadMessage.setTimestamp(time);
        chatUnreadMessage.setGroup(zStartsWith);
        return chatUnreadMessage;
    }

    private String removeJidDomain(String jid) {
        return jid.replace("@" + this.smackValues.getDomain(), "").replace("@" + this.smackValues.getGroupChatDomain(), "");
    }

    public void handlePushNotification(Bundle data) throws Throwable {
        ChatUnreadMessage chatMessage = parseChatMessage(data);
        Message messageCreateMessage = this.smackUtils.createMessage(chatMessage.getChatId(), chatMessage.getText(), chatMessage.isGroup() ? Message.Type.groupchat : Message.Type.chat, chatMessage.getId(), true);
        this.chatMessageRepository.storeMessage(messageCreateMessage, chatMessage.getChatId(), "Delivered", MessageType.MESSAGE, chatMessage.getSender());
        this.chatMarkerManager.persistAndNotifyNewMessageStatus(messageCreateMessage, "Delivered");
        refreshUnreadMessagesNotification(true);
    }

    public void handlePushNotification(Message message, String chatId) throws Throwable {
        this.chatMessageRepository.storeMessage(message, chatId, "Delivered", MessageType.MESSAGE);
        this.chatMarkerManager.persistAndNotifyNewMessageStatus(message, "Delivered");
        refreshUnreadMessagesNotification(true);
    }

    public void removeUnreadConversation(String chatId) {
        this.chatUnreadMessageNotifier.remove(chatId);
        refreshUnreadMessagesNotification(false);
    }

    public void refreshUnreadMessagesNotification(boolean alert) {
        List<ChatUnreadMessage> unreadMessages = this.chatMessageRepository.getUnreadMessages(this.userDataValues.getUserLocalPart());
        if (CollectionsUtils.isNullOrEmpty(unreadMessages)) {
            this.chatUnreadMessageNotifier.removeAll();
        } else {
            if (!alert || this.gtmConfig.isAvoidShowOnboardNotification()) {
                return;
            }
            this.chatUnreadMessageNotifier.notify(groupByChatId(unreadMessages), this.deskSelectionRepository.getDeskContacts(), true);
        }
    }

    private Map<String, List<ChatUnreadMessage>> groupByChatId(List<ChatUnreadMessage> unreadMessages) {
        HashMap mapNewHashMap = Maps.newHashMap();
        for (ChatUnreadMessage chatUnreadMessage : unreadMessages) {
            List listNewArrayList = (List) mapNewHashMap.get(chatUnreadMessage.getChatId());
            if (listNewArrayList == null) {
                listNewArrayList = Lists.newArrayList();
            }
            listNewArrayList.add(chatUnreadMessage);
            mapNewHashMap.put(chatUnreadMessage.getChatId(), listNewArrayList);
        }
        return mapNewHashMap;
    }
}
