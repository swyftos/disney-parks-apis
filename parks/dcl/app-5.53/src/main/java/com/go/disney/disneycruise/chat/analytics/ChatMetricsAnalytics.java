package com.go.disney.disneycruise.chat.analytics;

import android.text.TextUtils;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.cache.ChatMetricsAnalitycsLocalData;
import com.go.disney.disneycruise.chat.cache.QueuePositionTimestampsSharedPreferences;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegistrationState;
import com.go.disney.disneycruise.onboard.folio.analytics.FolioMetricsConstants;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.google.common.base.Strings;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class ChatMetricsAnalytics {
    private final AppMetricsHelper appMetricsHelper;
    private final ChatConnectionStatus chatConnectionStatus;
    private final ChatMetricsAnalitycsLocalData chatMetricsAnalitycsLocalData;
    private final FcmTokenData fcmTokenData;
    private final GlobalEagleRepository globalEagleRepository;
    private final GuestData guestData;
    private Set<String> messagesToSend = new HashSet();
    private final QueuePositionTimestampsSharedPreferences positionTimestampsPreferences;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final SmackConfigValues smackConfigValues;
    private final Set<String> unsentRecords;
    private final VoyageShipData voyageShipData;

    @Inject
    public ChatMetricsAnalytics(AppMetricsHelper appMetricsHelper, SmackConfigValues smackConfigValues, VoyageShipData voyageShipData, ShipConnectivityLiveData shipConnectivityLiveData, ChatConnectionStatus chatConnectionStatus, GuestData guestData, FcmTokenData fcmTokenData, GlobalEagleRepository globalEagleRepository, ChatMetricsAnalitycsLocalData chatMetricsAnalitycsLocalData, QueuePositionTimestampsSharedPreferences positionTimestampsPreferences) {
        this.appMetricsHelper = appMetricsHelper;
        this.smackConfigValues = smackConfigValues;
        this.voyageShipData = voyageShipData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.chatConnectionStatus = chatConnectionStatus;
        this.guestData = guestData;
        this.fcmTokenData = fcmTokenData;
        this.globalEagleRepository = globalEagleRepository;
        this.chatMetricsAnalitycsLocalData = chatMetricsAnalitycsLocalData;
        appMetricsHelper.setCustomAttribute("appVersion", smackConfigValues.getVersionName());
        this.positionTimestampsPreferences = positionTimestampsPreferences;
        this.unsentRecords = new HashSet();
    }

    private int getVoyageDayNumber() {
        List<String> voyageDays = this.voyageShipData.getVoyageDays();
        String currentLocalDate = OnBoardDateUtils.formatCurrentLocalDate();
        for (int i = 0; i < voyageDays.size(); i++) {
            if (voyageDays.get(i).equals(currentLocalDate)) {
                return i + 1;
            }
        }
        return 0;
    }

    private int getGhostPackageStatus() {
        if (this.globalEagleRepository.getRegistrationStateLiveData().getValue() == null) {
            return 0;
        }
        return ((GlobalEagleRegistrationState) this.globalEagleRepository.getRegistrationStateLiveData().getValue()).ordinal();
    }

    private void trackCustomEvent(final String eventType, final String eventName, Map<String, Object> eventAttributes) {
        trackCustomEvent(eventType, eventName, eventAttributes, false);
    }

    private void trackCustomEvent(final String eventType, final String eventName, Map<String, Object> eventAttributes, boolean forceSave) {
        Object value = this.shipConnectivityLiveData.getValue();
        String str = WebConstants.HYBRID_PLUGIN_CMD_OFFLINE;
        Object obj = (value == null || !((Boolean) this.shipConnectivityLiveData.getValue()).booleanValue()) ? WebConstants.HYBRID_PLUGIN_CMD_OFFLINE : "online";
        if (this.chatConnectionStatus.getConnectionStatus() != null && this.chatConnectionStatus.getConnectionStatus().intValue() == 1) {
            str = "online";
        }
        eventAttributes.put(DestinationInfoFragment.ARGS_KEY_VOYAGE_DAY, Integer.valueOf(getVoyageDayNumber()));
        eventAttributes.put("shipConnectionStatus", obj);
        eventAttributes.put("chatConnectionStatus", str);
        eventAttributes.put("jid", this.smackConfigValues.getUserLocalpart());
        eventAttributes.put("stateroom", String.valueOf(this.guestData.getStateroom()));
        eventAttributes.put("pushNotificationToken", TextUtils.isEmpty(this.fcmTokenData.getToken()) ? "False" : "True");
        eventAttributes.put("ghostPackage", Integer.valueOf(getGhostPackageStatus()));
        if (forceSave) {
            saveUnsentRecord(eventType, eventName, eventAttributes);
        } else {
            if (this.appMetricsHelper.recordCustomEvent(eventType, eventName, eventAttributes) || !eventName.equals("receiver.received")) {
                return;
            }
            saveMessageReceived(eventAttributes);
        }
    }

    private void saveMessageReceived(Map<String, Object> eventAttributes) {
        this.messagesToSend.add(GsonInstrumentation.toJson(new Gson(), eventAttributes));
        this.chatMetricsAnalitycsLocalData.saveMessageInBackground(this.messagesToSend);
    }

    public void trackReceivedMessageSuccessInBackground() {
        Set<String> messagesToSend = getMessagesToSend();
        if (messagesToSend.isEmpty()) {
            return;
        }
        Gson gson = new Gson();
        for (String str : messagesToSend) {
            if (this.appMetricsHelper.recordCustomEvent("OpenfireStreamEvent", "receiver.received", (Map) GsonInstrumentation.fromJson(gson, str, new TypeToken<HashMap<String, Object>>() { // from class: com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics.1
            }.getType()))) {
                this.messagesToSend.remove(str);
            }
        }
        this.chatMetricsAnalitycsLocalData.saveMessageInBackground(this.messagesToSend);
    }

    private Set<String> getMessagesToSend() {
        return this.messagesToSend != null ? new HashSet(this.messagesToSend) : this.chatMetricsAnalitycsLocalData.getMessageSavedInBackground();
    }

    private void saveUnsentRecord(String eventType, String eventName, Map<String, Object> eventAttributes) {
        eventAttributes.put("eventType", eventType);
        eventAttributes.put("eventName", eventName);
        this.unsentRecords.add(GsonInstrumentation.toJson(new Gson(), eventAttributes));
        this.chatMetricsAnalitycsLocalData.saveUnsentRecords(this.unsentRecords);
    }

    public void trackUnsentRecords() {
        Set<String> unsentRecords = getUnsentRecords();
        if (unsentRecords.isEmpty()) {
            return;
        }
        Iterator<String> it = unsentRecords.iterator();
        while (it.hasNext()) {
            validateAndTrackUnsentRecord(it.next());
        }
        this.chatMetricsAnalitycsLocalData.saveUnsentRecords(this.unsentRecords);
    }

    private void validateAndTrackUnsentRecord(String record) {
        Map<String, ? extends Object> map = (Map) GsonInstrumentation.fromJson(new Gson(), record, new TypeToken<HashMap<String, Object>>() { // from class: com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics.2
        }.getType());
        if (map.containsKey("eventType") && map.containsKey("eventName")) {
            if (this.appMetricsHelper.recordCustomEvent(map.remove("eventType").toString(), map.remove("eventName").toString(), map)) {
                this.unsentRecords.remove(record);
            }
        }
    }

    private Set<String> getUnsentRecords() {
        return this.unsentRecords != null ? new HashSet(this.unsentRecords) : this.chatMetricsAnalitycsLocalData.getUnsentRecords();
    }

    private void trackCustomEvent(final String eventType, final String eventName, final String eventInfo) {
        HashMap map = new HashMap();
        map.put(FolioMetricsConstants.KEY_EVENT_INFO, eventInfo);
        trackCustomEvent(eventType, eventName, map);
    }

    public void trackOFConnectionCustomEvent(final String eventName, final String eventInfo) {
        trackCustomEvent("OpenfireStreamEvent", eventName, eventInfo);
    }

    public void trackOFConnectionErrorEvent(final String eventInfo) {
        trackCustomEvent("OpenfireStreamEvent", "connectionError", eventInfo);
    }

    public void trackUserConnectedToOF() {
        trackCustomEvent("OpenfireStreamEvent", "userConnected", new HashMap());
    }

    public void trackOneOnOneSendMessageFailed(final String stanzaId, final String stanza, final String destinationJid, final String eventInfo) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("stanza", stanza);
        if (destinationJid == null) {
            destinationJid = "";
        }
        map.put("destinationJid", destinationJid);
        Map.Entry<String, String> entry = ChatMetricsConstants.CHAT_TYPE_SINGLE;
        map.put(entry.getKey(), entry.getValue());
        map.put(FolioMetricsConstants.KEY_EVENT_INFO, eventInfo);
        trackCustomEvent("OpenfireStreamEvent", "message.sending.failed", map);
    }

    public void trackSentMessageSuccess(final String stanzaId, final String stanza, final String destinationJid, final Message.Type chatType) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("stanza", stanza);
        if (destinationJid == null) {
            destinationJid = "";
        }
        map.put("destinationJid", destinationJid);
        if (Message.Type.chat.equals(chatType)) {
            Map.Entry<String, String> entry = ChatMetricsConstants.CHAT_TYPE_SINGLE;
            map.put(entry.getKey(), entry.getValue());
        } else {
            Map.Entry<String, String> entry2 = ChatMetricsConstants.CHAT_TYPE_GROUP;
            map.put(entry2.getKey(), entry2.getValue());
        }
        trackCustomEvent("OpenfireStreamEvent", "sender.sent", map);
    }

    public void trackReceivedMessage(final String stanzaId, final String stanza, final String destinationJid, final String chatType, final String eventName) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("stanza", stanza);
        if (destinationJid == null) {
            destinationJid = "";
        }
        map.put("destinationJid", destinationJid);
        map.put(ChatMetricsConstants.CHAT_TYPE_SINGLE.getKey(), chatType);
        trackCustomEvent("OpenfireStreamEvent", eventName, map);
    }

    public void trackReadMessageSuccess(final String stanzaId, final String destinationJid, final String chatType) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        if (destinationJid == null) {
            destinationJid = "";
        }
        map.put("destinationJid", destinationJid);
        map.put(ChatMetricsConstants.CHAT_TYPE_SINGLE.getKey(), chatType);
        trackCustomEvent("OpenfireStreamEvent", "receiver.read", map);
    }

    public String getChatType(Message.Type type, String localPart) {
        if (Strings.isNullOrEmpty(localPart)) {
            return "";
        }
        if (containsOnlyLetters(localPart)) {
            return localPart;
        }
        if (Message.Type.chat.equals(type)) {
            return "single";
        }
        if (Message.Type.groupchat.equals(type)) {
            return "group";
        }
        if (Message.Type.error.equals(type)) {
            return AnalyticsConstants.WEB_FLOW_ERROR;
        }
        return null;
    }

    private boolean containsOnlyLetters(String strNum) {
        return strNum.matches("^[a-zA-Z]*$");
    }

    public void trackOneOnOneMarkerReceivedNotSent(final String stanzaId, final String owner) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("destinationJid", owner);
        trackCustomEvent("OpenfireStreamEvent", "markerReceivedSentFailed", map);
    }

    public void trackOneOnOneMarkerDisplayedNotSent(final String stanzaId, final String owner) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("destinationJid", owner);
        trackCustomEvent("OpenfireStreamEvent", "markerReadSentFailed", map);
    }

    public void trackGroupSendMessageFailed(final String stanzaId, final String groupId, final String eventInfo) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("destinationJid", groupId);
        Map.Entry<String, String> entry = ChatMetricsConstants.CHAT_TYPE_GROUP;
        map.put(entry.getKey(), entry.getValue());
        map.put(FolioMetricsConstants.KEY_EVENT_INFO, eventInfo);
        trackCustomEvent("OpenfireStreamEvent", "message.sending.failed", map);
    }

    public void trackGroupMarkerReceivedNotSent(final String stanzaId, final String owner) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("destinationJid", owner);
        trackCustomEvent("OpenfireStreamEvent", "markerReceivedSentFailed", map);
    }

    public void trackGroupMarkerDisplayedNotSent(final String stanzaId, final String owner) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("destinationJid", owner);
        trackCustomEvent("OpenfireStreamEvent", "markerReadSentFailed", map);
    }

    public void trackLeaveGroupFailed(final String stanzaId, final String groupId, final String eventInfo) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("destinationJid", groupId);
        map.put(FolioMetricsConstants.KEY_EVENT_INFO, eventInfo);
        trackCustomEvent("OpenfireStreamEvent", "leaveGroupFailed", map);
    }

    public void trackRejoinGroupFailed(final String stanzaId, final String groupId, final String eventInfo) {
        HashMap map = new HashMap();
        map.put("chatMessageId", stanzaId);
        map.put("destinationJid", groupId);
        map.put(FolioMetricsConstants.KEY_EVENT_INFO, eventInfo);
        trackCustomEvent("OpenfireStreamEvent", "rejoinGroupFailed", map);
    }

    public void trackQueuePositionEvent(final int positionInQueue, final int positionInQueueDuration, final String deskName) {
        HashMap map = new HashMap();
        map.put("positionInQueue", Integer.valueOf(positionInQueue));
        map.put("lastPositionDuration", Integer.valueOf(positionInQueueDuration));
        map.put("deskName", deskName);
        trackCustomEvent("workgroupQueueEvent", "queuePositionEvent", map);
    }

    public void trackGuestServicesContactsListEvent() {
        trackCustomEvent("guestServicesContactsListEvent", "contentDataFailedEvent", new HashMap());
    }

    public void trackJoinQueueEvent() {
        trackCustomEvent("workgroupQueueEvent", "joinQueueEvent", new HashMap());
    }

    public void trackGuestRemoveFromQueueEvent() {
        trackCustomEvent("workgroupQueueEvent", "guestRemoveFromQueueEvent", new HashMap());
    }

    public void trackCrewMemberStartedChatWithGuestEvent() {
        trackCustomEvent("workgroupQueueEvent", "crewMemberStartedChatWithGuestEvent", new HashMap());
    }

    public void trackGuestServicesChatEndedEvent() {
        trackCustomEvent("workgroupQueueEvent", "guestServicesChatEndedEvent", new HashMap());
    }

    public void trackGuestRejoinedQueueEvent() {
        trackCustomEvent("workgroupQueueEvent", "guestRejoinedQueueEvent", new HashMap());
    }

    public void trackDisconnectedFromOpenFireOnQueue() {
        trackCustomEvent("workgroupQueueEvent", "disconnectedFromOpenFireOnQueue", new HashMap(), true);
    }

    public void recordHandledException(Exception e) {
        this.appMetricsHelper.recordHandledException(e);
    }

    public void recordHandledException(Exception e, Map<String, Object> attrs) {
        this.appMetricsHelper.recordHandledException(e, attrs);
    }

    public Long getQueuePositionTimestamp(String workgroupId) {
        return getTimestampsAsMap(this.positionTimestampsPreferences.getQueuePositionTimestamps()).getOrDefault(workgroupId, 0L);
    }

    public void updateQueuePositionTimestamp(String workgroupId, long queuePositionTimestamp) {
        Map<String, Long> timestampsAsMap = getTimestampsAsMap(this.positionTimestampsPreferences.getQueuePositionTimestamps());
        if (timestampsAsMap.containsKey(workgroupId)) {
            timestampsAsMap.replace(workgroupId, Long.valueOf(queuePositionTimestamp));
        } else {
            timestampsAsMap.put(workgroupId, Long.valueOf(queuePositionTimestamp));
        }
        savePositionTimestamps(timestampsAsMap);
    }

    private Map<String, Long> getTimestampsAsMap(String timestamps) {
        Map<String, Long> map = (Map) GsonInstrumentation.fromJson(new Gson(), timestamps, new TypeToken<HashMap<String, Long>>() { // from class: com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics.3
        }.getType());
        return map == null ? new HashMap() : map;
    }

    private void savePositionTimestamps(Map<String, Long> queuePositionTimestamps) {
        this.positionTimestampsPreferences.setQueuePositionTimestamps(GsonInstrumentation.toJson(new Gson(), queuePositionTimestamps));
    }

    public void trackUserNotConnectedToOF(UserDataValues userDataValues, String errorMessage, String eventName) {
        HashMap map = new HashMap();
        map.put("ofToken", userDataValues.getOpenfireToken());
        map.put("isAuthenticated", Boolean.valueOf(userDataValues.isUserAuthenticated()));
        map.put("guestID", Long.valueOf(userDataValues.getGuestId()));
        map.put("stateroom", Long.valueOf(userDataValues.getStateroom()));
        map.put("isPrimary", Boolean.valueOf(userDataValues.isPrimary()));
        map.put(AnalyticsConstants.WEB_FLOW_ERROR, errorMessage);
        trackCustomEvent("OpenfireStreamEvent", eventName, map);
    }
}
