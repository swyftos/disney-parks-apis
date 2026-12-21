package com.go.disney.disneycruise.chat.presentation.ui.notifications;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$plurals;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.chat.utils.HtmlHelper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.model.GuestServicesContacts;
import com.go.disney.disneycruise.onboard.remote.MessageStatus;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatUnreadMessageNotifier {
    private final Application application;
    private final ChatMessageRepository chatMessageRepository;
    private final GuestData guestData;
    private final Intent onBoardentryPointIntent;
    private final Resources res;

    @Inject
    public ChatUnreadMessageNotifier(Application application, Resources res, ChatMessageRepository chatMessageRepository, GuestData guestData, @Named("OnBoardEntryPointIntent") Intent onBoardentryPointIntent) {
        this.application = application;
        this.res = res;
        this.chatMessageRepository = chatMessageRepository;
        this.guestData = guestData;
        this.onBoardentryPointIntent = onBoardentryPointIntent;
        createNotificationChannel();
    }

    private void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel("dcl_chat_messages", "DCL Chat Messages", 4);
        notificationChannel.enableLights(true);
        notificationChannel.enableVibration(true);
        notificationChannel.setShowBadge(true);
        ((NotificationManager) this.application.getSystemService("notification")).createNotificationChannel(notificationChannel);
    }

    public void notify(Map<String, List<ChatUnreadMessage>> notificationInfoMap, GuestServicesContacts guestServicesContacts, boolean alert) {
        AccessibilityManager accessibilityManager;
        Iterator<List<ChatUnreadMessage>> it;
        String quantityString;
        String string;
        String[] strArr;
        ChatUnreadMessage chatUnreadMessage;
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.application);
        NotificationCompat.InboxStyle inboxStyle = new NotificationCompat.InboxStyle();
        Iterator<List<ChatUnreadMessage>> it2 = notificationInfoMap.values().iterator();
        PendingIntent pendingIntentCreateChatInboxPendingIntent = null;
        int i = 0;
        while (it2.hasNext()) {
            List<ChatUnreadMessage> next = it2.next();
            int size = next.size();
            ChatUnreadMessage chatUnreadMessage2 = next.get(size - 1);
            if (chatUnreadMessage2.isPushReceived() && !chatUnreadMessage2.isPushTracked()) {
                chatUnreadMessage2.setReceiverChatId(Long.toString(this.guestData.getChatNumber()));
                this.chatMessageRepository.trackPushNotification(chatUnreadMessage2, MessageStatus.PN_RECEIVED);
            }
            PendingIntent pendingIntentCreateChatThreadPendingIntent = createChatThreadPendingIntent(chatUnreadMessage2.getChatId(), chatUnreadMessage2.getId());
            if (isDeskContact(chatUnreadMessage2.getChatId(), guestServicesContacts).booleanValue()) {
                it = it2;
                quantityString = this.res.getQuantityString(R$plurals.notification_desk_contact, size, getDeskContactName(chatUnreadMessage2.getChatId(), guestServicesContacts), Integer.valueOf(size));
                string = this.res.getString(R$string.notification_text_chat, chatUnreadMessage2.getText());
            } else {
                it = it2;
                if (chatUnreadMessage2.isGroup()) {
                    quantityString = this.res.getQuantityString(R$plurals.notification_title_group, size, chatUnreadMessage2.getSender(), Integer.valueOf(size));
                    string = this.res.getString(R$string.notification_text_group, chatUnreadMessage2.getSender(), chatUnreadMessage2.getText());
                } else {
                    quantityString = this.res.getQuantityString(R$plurals.notification_title_chat, size, chatUnreadMessage2.getSender(), Integer.valueOf(size));
                    string = this.res.getString(R$string.notification_text_chat, chatUnreadMessage2.getText());
                }
            }
            NotificationCompat.InboxStyle inboxStyle2 = new NotificationCompat.InboxStyle();
            inboxStyle2.setBigContentTitle(quantityString);
            String strPlainText = HtmlHelper.plainText(HtmlHelper.processHtml(string).toString());
            Iterator<ChatUnreadMessage> it3 = next.iterator();
            while (it3.hasNext()) {
                ChatUnreadMessage next2 = it3.next();
                Iterator<ChatUnreadMessage> it4 = it3;
                String[] strArrSplit = HtmlHelper.processHtml(next2.getText()).toString().split("\n");
                int i2 = i;
                int i3 = 0;
                while (i3 < strArrSplit.length) {
                    if (isDeskContact(next2.getChatId(), guestServicesContacts).booleanValue()) {
                        strArr = strArrSplit;
                        chatUnreadMessage = next2;
                        inboxStyle.addLine(this.res.getString(R$string.notification_summary_line_chat, getDeskContactName(next2.getChatId(), guestServicesContacts), strArr[i3]));
                        inboxStyle2.addLine(this.res.getString(R$string.notification_text_chat, strArr[i3]));
                    } else {
                        strArr = strArrSplit;
                        chatUnreadMessage = next2;
                        if (chatUnreadMessage.isGroup()) {
                            inboxStyle.addLine(this.res.getString(R$string.notification_summary_line_group, chatUnreadMessage.getSender(), strArr[i3]));
                            inboxStyle2.addLine(this.res.getString(R$string.notification_text_group, chatUnreadMessage.getSender(), strArr[i3]));
                        } else {
                            inboxStyle.addLine(this.res.getString(R$string.notification_summary_line_chat, chatUnreadMessage.getSender(), strArr[i3]));
                            inboxStyle2.addLine(this.res.getString(R$string.notification_text_chat, strArr[i3]));
                        }
                    }
                    i3++;
                    guestServicesContacts = guestServicesContacts;
                    strArrSplit = strArr;
                    next2 = chatUnreadMessage;
                }
                i = i2 + 1;
                guestServicesContacts = guestServicesContacts;
                it3 = it4;
            }
            notificationManagerCompatFrom.notify(chatUnreadMessage2.getChatId().hashCode(), new NotificationCompat.Builder(this.application, "dcl_chat_messages").setSmallIcon(R$drawable.ic_dcl_notification_white).setContentTitle(quantityString).setContentText(strPlainText).setContentIntent(pendingIntentCreateChatThreadPendingIntent).setStyle(inboxStyle2).setPriority(1).setGroup("com.go.disney.disneycruise.chat_group_key").setGroupAlertBehavior(1).setWhen(System.currentTimeMillis()).setShowWhen(true).setOnlyAlertOnce(alert).setBadgeIconType(2).setCategory("msg").build());
            pendingIntentCreateChatInboxPendingIntent = pendingIntentCreateChatThreadPendingIntent;
            it2 = it;
        }
        String string2 = this.res.getString(R$string.notification_summary_text, Integer.valueOf(i), Integer.valueOf(notificationInfoMap.size()));
        inboxStyle.setSummaryText(string2);
        if (notificationInfoMap.keySet().size() > 1) {
            pendingIntentCreateChatInboxPendingIntent = createChatInboxPendingIntent(notificationInfoMap.keySet().hashCode());
        }
        notificationManagerCompatFrom.notify(287454020, new NotificationCompat.Builder(this.application, "dcl_chat_messages").setDefaults(-1).setSmallIcon(R$drawable.ic_dcl_notification_white).setContentTitle("DCL Chat Messages").setContentText(string2).setContentIntent(pendingIntentCreateChatInboxPendingIntent).setStyle(inboxStyle).setPriority(1).setGroup("com.go.disney.disneycruise.chat_group_key").setGroupSummary(true).setOnlyAlertOnce(!alert).build());
        if (alert && (accessibilityManager = (AccessibilityManager) this.application.getSystemService("accessibility")) != null && accessibilityManager.isEnabled()) {
            announceReceivedMessage(notificationInfoMap, accessibilityManager);
        }
    }

    private Boolean isDeskContact(String chatId, GuestServicesContacts guestServicesContacts) {
        if (guestServicesContacts == null || CollectionUtils.isEmpty(guestServicesContacts.getSections())) {
            return Boolean.FALSE;
        }
        Iterator<GuestServicesContacts.Section> it = guestServicesContacts.getSections().iterator();
        while (it.hasNext()) {
            if (chatId.contains(it.next().getId().toLowerCase())) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    private String getDeskContactName(String chatId, GuestServicesContacts guestServicesContacts) {
        if (guestServicesContacts != null && !CollectionUtils.isEmpty(guestServicesContacts.getSections())) {
            for (GuestServicesContacts.Section section : guestServicesContacts.getSections()) {
                if (chatId.contains(section.getId().toLowerCase())) {
                    return section.getTitle();
                }
            }
            return "Guest Services";
        }
        return "Guest Services";
    }

    private void announceReceivedMessage(Map<String, List<ChatUnreadMessage>> notificationInfoMap, AccessibilityManager manager) {
        String quantityString;
        String string;
        ChatUnreadMessage chatUnreadMessage = null;
        int size = 0;
        for (List<ChatUnreadMessage> list : notificationInfoMap.values()) {
            ChatUnreadMessage chatUnreadMessage2 = list.get(list.size() - 1);
            if (chatUnreadMessage == null || chatUnreadMessage.getTimestamp() < chatUnreadMessage2.getTimestamp()) {
                size = list.size();
                chatUnreadMessage = chatUnreadMessage2;
            }
        }
        if (chatUnreadMessage != null) {
            if (chatUnreadMessage.isGroup()) {
                quantityString = this.res.getQuantityString(R$plurals.notification_title_group, size, chatUnreadMessage.getSender(), Integer.valueOf(size));
                string = this.res.getString(R$string.notification_text_group, chatUnreadMessage.getSender(), chatUnreadMessage.getText());
            } else {
                quantityString = this.res.getQuantityString(R$plurals.notification_title_chat, size, chatUnreadMessage.getSender(), Integer.valueOf(size));
                string = this.res.getString(R$string.notification_text_chat, chatUnreadMessage.getText());
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.getText().add(this.application.getString(R$string.accessibility_message_received, quantityString, string));
            manager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public void remove(String chatId) {
        NotificationManagerCompat.from(this.application).cancel(chatId.hashCode());
    }

    public void removeAll() {
        NotificationManagerCompat.from(this.application).cancel(287454020);
    }

    private PendingIntent createChatThreadPendingIntent(String chatId, String messageId) {
        this.onBoardentryPointIntent.putExtra(AnalyticsConstants.CHAT_PUSH_ACTION, true);
        this.onBoardentryPointIntent.putExtra("chatId", chatId);
        this.onBoardentryPointIntent.putExtra("messageId", messageId);
        this.onBoardentryPointIntent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
        return PendingIntent.getActivity(this.application, chatId.hashCode(), this.onBoardentryPointIntent, 201326592);
    }

    private PendingIntent createChatInboxPendingIntent(int requestCode) {
        this.onBoardentryPointIntent.putExtra("chatId", "notificationsGroup");
        this.onBoardentryPointIntent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
        return PendingIntent.getActivity(this.application, requestCode, this.onBoardentryPointIntent, 201326592);
    }
}
