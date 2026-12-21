package com.go.disney.disneycruise.chat.data.remote.smack;

import android.text.TextUtils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.DelayTimestampExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.ServerReceivedTimestampExtension;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.ServerSentTimestampExtension;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import org.jivesoftware.smack.filter.MessageTypeFilter;
import org.jivesoftware.smack.filter.MessageWithBodiesFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Presence;
import org.jxmpp.jid.DomainBareJid;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityFullJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;
import org.jxmpp.stringprep.XmppStringprepException;
import org.jxmpp.util.XmppDateTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class SmackUtils {
    private static final String DEBUG_TAG = "SMACK - " + SmackUtils.class.getSimpleName();
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private SmackConfigValues smackConfigValues;

    @Inject
    public SmackUtils(SmackConfigValues smackConfigValues, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.smackConfigValues = smackConfigValues;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public String getSenderFromGroupMessage(final Message message) {
        try {
            Jid from = message.getFrom();
            if (from == null) {
                throw new IllegalStateException("From element in Message is null.");
            }
            return getSenderFromGroupMessage(from);
        } catch (IllegalStateException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    public String getSenderFromGroupMessage(final Jid from) {
        String string = null;
        try {
            string = from.getResourceOrThrow().toString();
            return string.split("@")[0];
        } catch (IllegalStateException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return string;
        }
    }

    public String createGroupId(final List<String> localPartJids) throws NoSuchAlgorithmException {
        localPartJids.add(this.smackConfigValues.getUserLocalpart());
        Collections.sort(localPartJids);
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = localPartJids.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        localPartJids.remove(this.smackConfigValues.getUserLocalpart());
        return hash(sb.toString());
    }

    private String hash(String input) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        messageDigest.update(input.getBytes());
        return byteArrayToHexString(messageDigest.digest());
    }

    private String byteArrayToHexString(byte[] rawHash) {
        StringBuilder sb = new StringBuilder();
        for (byte b : rawHash) {
            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
        }
        return sb.toString();
    }

    public EntityBareJid getEntityBareJid(final String localPart, final Message.Type type) {
        String groupChatDomain;
        try {
            if (Message.Type.chat.equals(type)) {
                groupChatDomain = this.smackConfigValues.getDomain();
            } else {
                groupChatDomain = this.smackConfigValues.getGroupChatDomain();
            }
            return JidCreate.entityBareFrom(String.format("%s@%s", localPart, groupChatDomain));
        } catch (XmppStringprepException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    public EntityBareJid getUserEntityBareJid() {
        return getEntityBareJid(this.smackConfigValues.getUserJid(), Message.Type.chat);
    }

    public String getUserLocalPart() {
        return this.smackConfigValues.getUserLocalpart();
    }

    public EntityBareJid getEntityBareJid(final String localPart) {
        return getEntityBareJid(localPart, Message.Type.chat);
    }

    public EntityFullJid getUserEntityFullJid(final String groupId) {
        return getEntityFullJid(this.smackConfigValues.getUserJid(), groupId);
    }

    public EntityFullJid getEntityFullJid(final String userLocalPart, final String groupId) {
        try {
            String groupChatDomain = this.smackConfigValues.getGroupChatDomain();
            EntityBareJid entityBareJid = getEntityBareJid(userLocalPart, Message.Type.chat);
            if (entityBareJid == null) {
                return null;
            }
            return JidCreate.entityFullFrom(groupId, groupChatDomain, entityBareJid.toString());
        } catch (XmppStringprepException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    public DomainBareJid getGroupChatDomainBareJid() {
        try {
            return JidCreate.domainBareFrom(this.smackConfigValues.getGroupChatDomain());
        } catch (XmppStringprepException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    public DomainBareJid getChatDomainBareJid() {
        try {
            return JidCreate.domainBareFrom(this.smackConfigValues.getDomain());
        } catch (XmppStringprepException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    public String getLocalPart(final Message message) {
        try {
            return getLocalPart(message.getFrom());
        } catch (IllegalStateException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    public String getLocalPart(final Presence presence) {
        try {
            return getLocalPart(presence.getFrom());
        } catch (IllegalStateException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    String getToLocalPart(final Message message) {
        try {
            return getLocalPart(message.getTo());
        } catch (IllegalStateException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    private String getLocalPart(Jid from) throws IllegalStateException {
        if (from == null) {
            throw new IllegalStateException("From element in Message is null.");
        }
        return from.getLocalpartOrThrow().toString();
    }

    public boolean isS2GMessage(final Message message) {
        if (MessageTypeFilter.NORMAL.accept(message) && MessageWithBodiesFilter.INSTANCE.accept(message)) {
            try {
                Jid from = message.getFrom();
                if (from == null) {
                    return false;
                }
                return from.getDomain().toString().equalsIgnoreCase(this.smackConfigValues.getDomain());
            } catch (Exception e) {
                this.chatMetricsAnalytics.recordHandledException(e);
            }
        }
        return false;
    }

    public boolean isValidConversationMessage(final Message message) {
        if (MessageWithBodiesFilter.INSTANCE.accept(message)) {
            return MessageTypeFilter.CHAT.accept(message) || MessageTypeFilter.GROUPCHAT.accept(message) || isS2GMessage(message);
        }
        return false;
    }

    public Message createMessage(final String chatId, final String body, Message.Type chatType, final String messageId, boolean incomingMessage) {
        Message message = new Message();
        message.setType(chatType);
        message.setBody(body);
        Message.Type type = Message.Type.chat;
        if (type.equals(chatType)) {
            EntityBareJid entityBareJid = getEntityBareJid(chatId, type);
            if (incomingMessage) {
                message.setTo(getUserEntityBareJid());
                message.setFrom(entityBareJid);
            } else {
                message.setTo(entityBareJid);
                message.setFrom(getUserEntityBareJid());
            }
            message.setStanzaId();
        } else if (incomingMessage) {
            message.setTo(getEntityFullJid(this.smackConfigValues.getUserJid(), chatId));
            message.setFrom(getEntityBareJid(chatId, Message.Type.groupchat));
        } else {
            message.setTo(getEntityBareJid(chatId, Message.Type.groupchat));
            message.setFrom(getEntityFullJid(this.smackConfigValues.getUserJid(), chatId));
        }
        if (!TextUtils.isEmpty(messageId)) {
            message.setStanzaId(messageId);
        }
        return message;
    }

    public Message createMessage(final String chatId, final String body, Message.Type chatType) {
        return createMessage(chatId, body, chatType, null, false);
    }

    public Message createGroupMessage(final String groupId, final String messageBody) {
        new Message().setStanzaId();
        return createMessage(groupId, messageBody, Message.Type.groupchat);
    }

    public long getLocalMessageTimestamp(final Message message) {
        long stringDateDiff;
        long time;
        long time2 = OnBoardDateUtils.getCurrentDate().getTime();
        String serverReceivedTimestamp = ServerReceivedTimestampExtension.getServerReceivedTimestamp(message);
        String strConvertIsoFormatToUTC = convertIsoFormatToUTC(DelayTimestampExtension.INSTANCE.getDelayTimestamp(message));
        String serverSentTimestamp = ServerSentTimestampExtension.getServerSentTimestamp(message);
        if (TextUtils.isEmpty(serverReceivedTimestamp) && TextUtils.isEmpty(strConvertIsoFormatToUTC)) {
            return time2;
        }
        if (!strConvertIsoFormatToUTC.isBlank()) {
            serverReceivedTimestamp = strConvertIsoFormatToUTC;
        }
        if (this.smackConfigValues.useServerTimestamp()) {
            stringDateDiff = DateUtils.getDifferenceFromNow(DateUtils.parseUTCStringToEpoch(serverReceivedTimestamp));
            time = OnBoardDateUtils.getCurrentDate().getTime();
        } else {
            stringDateDiff = DateUtils.getStringDateDiff(serverReceivedTimestamp, serverSentTimestamp);
            time = OnBoardDateUtils.getCurrentDate().getTime();
        }
        return time - stringDateDiff;
    }

    public String getServerReceivedTimestampUTC(final Message message) {
        String customServerTimeToStandardOne = formatCustomServerTimeToStandardOne(ServerReceivedTimestampExtension.getServerReceivedTimestamp(message));
        return TextUtils.isEmpty(customServerTimeToStandardOne) ? DateUtils.formatLocalDateTimeTz(new Date(0L)) : customServerTimeToStandardOne;
    }

    public String getServerDelayTimestampUTC(final Message message) {
        String customServerTimeToStandardOne = formatCustomServerTimeToStandardOne(DelayTimestampExtension.INSTANCE.getDelayTimestamp(message));
        return TextUtils.isEmpty(customServerTimeToStandardOne) ? "" : customServerTimeToStandardOne;
    }

    public String getServerTimestampUTC(final Message message) {
        String delayTimestamp = DelayTimestampExtension.INSTANCE.getDelayTimestamp(message);
        String serverReceivedTimestamp = ServerReceivedTimestampExtension.getServerReceivedTimestamp(message);
        if (!delayTimestamp.isEmpty()) {
            String customServerTimeToStandardOne = formatCustomServerTimeToStandardOne(delayTimestamp);
            return TextUtils.isEmpty(customServerTimeToStandardOne) ? "" : customServerTimeToStandardOne;
        }
        String customServerTimeToStandardOne2 = formatCustomServerTimeToStandardOne(serverReceivedTimestamp);
        return TextUtils.isEmpty(customServerTimeToStandardOne2) ? DateUtils.formatLocalDateTimeTz(new Date(0L)) : customServerTimeToStandardOne2;
    }

    private String formatCustomServerTimeToStandardOne(final String customStringServerTime) {
        return TextUtils.isEmpty(customStringServerTime) ? customStringServerTime : customStringServerTime.replace(" ", "T").replace("TUTC", "Z");
    }

    public String convertIsoFormatToUTC(String isoTimestamp) {
        if (isoTimestamp.isEmpty()) {
            return isoTimestamp;
        }
        try {
            return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS 'UTC'").withZone(ZoneId.of(WebConstants.TIME_ZONE)).format(Instant.parse(isoTimestamp));
        } catch (DateTimeParseException e) {
            LogInstrumentation.d(DEBUG_TAG, e.toString());
            return "";
        }
    }

    public Date parseDate(final String stringUTCDate) {
        Date date = new Date(0L);
        try {
            return XmppDateTime.parseDate(stringUTCDate);
        } catch (ParseException e) {
            LogInstrumentation.e(DEBUG_TAG, String.format("Couldn't parse the string UTC Date: %1s to Date object. Returning Date(0)", stringUTCDate));
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return date;
        }
    }

    public String getUserJid() {
        return this.smackConfigValues.getUserJid();
    }

    public String createMessageToString(final Message message, String userMessage) {
        return GsonInstrumentation.toJson(new Gson(), new MessageInfo(message.getError() != null ? message.getError().toString() : null, message.getFrom() != null ? message.getFrom().toString() : null, message.getLanguage(), message.getTo() != null ? message.getTo().toString() : null, message.getSubject(), message.getThread(), message.getType() != null ? message.getType().toString() : null, userMessage, message.getBodyLanguages() != null ? message.getBodyLanguages().toString() : null, message.getStanzaId()));
    }

    private static class MessageInfo {
        final String body;
        final String bodyLanguages;
        final String error;
        final String from;
        final String language;
        final String packetID;
        final String stanzaId;
        final String subject;
        final String thread;
        final String to;
        final String type;

        MessageInfo(String error, String from, String language, String to, String subject, String thread, String type, String body, String bodyLanguages, String stanzaId) {
            this.error = error;
            this.from = from;
            this.language = language;
            this.to = to;
            this.subject = subject;
            this.thread = thread;
            this.type = type;
            this.body = body;
            this.bodyLanguages = bodyLanguages;
            this.packetID = stanzaId;
            this.stanzaId = stanzaId;
        }
    }
}
