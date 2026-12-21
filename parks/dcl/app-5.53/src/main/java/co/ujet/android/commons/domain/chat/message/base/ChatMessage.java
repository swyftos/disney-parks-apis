package co.ujet.android.commons.domain.chat.message.base;

import androidx.annotation.Keep;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.chat.message.ChatMessageStatus;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0017¢\u0006\u0002\u0010\u0002B3\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\fB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\rB\u0019\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0004J\u0011\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0000H\u0096\u0002J\n\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0006\u0010>\u001a\u00020\bJ\b\u0010?\u001a\u00020@H\u0016J\u000e\u0010A\u001a\u0002082\u0006\u0010\u0007\u001a\u00020\bR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "", "()V", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "messageIndex", "", "groupMessageId", "(ILjava/lang/String;Ljava/util/Date;JLjava/lang/Integer;)V", "(ILjava/lang/String;Ljava/util/Date;J)V", "localTimestamp", "(ILjava/util/Date;)V", "getGroupMessageId", "()Ljava/lang/Integer;", "setGroupMessageId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getLocalId", "()I", "setLocalId", "(I)V", "getLocalTimestamp", "()Ljava/util/Date;", "setLocalTimestamp", "(Ljava/util/Date;)V", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "getLogger", "()Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "getMessageIndex", "()Ljava/lang/Long;", "setMessageIndex", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "messageStatus", "Lco/ujet/android/commons/domain/chat/message/ChatMessageStatus;", "getMessageStatus", "()Lco/ujet/android/commons/domain/chat/message/ChatMessageStatus;", "setMessageStatus", "(Lco/ujet/android/commons/domain/chat/message/ChatMessageStatus;)V", "messageSubIndex", "", "getMessageSubIndex", "()Ljava/lang/Double;", "setMessageSubIndex", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getSid", "()Ljava/lang/String;", "setSid", "(Ljava/lang/String;)V", "assignSubIndex", "", "index", "compareTo", "other", "getSenderAgent", "Lco/ujet/android/commons/domain/agent/Agent;", "getTimestamp", "messageByEndUser", "", "setTimestamp", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ChatMessage implements Comparable<ChatMessage> {
    private Integer groupMessageId;
    private int localId;
    private Date localTimestamp;
    private final Logger logger;
    private Long messageIndex;
    private ChatMessageStatus messageStatus;
    private Double messageSubIndex;
    private String sid;
    private Date timestamp;

    public Agent getSenderAgent() {
        return null;
    }

    public boolean messageByEndUser() {
        return false;
    }

    public final int getLocalId() {
        return this.localId;
    }

    public final void setLocalId(int i) {
        this.localId = i;
    }

    public final String getSid() {
        return this.sid;
    }

    public final void setSid(String str) {
        this.sid = str;
    }

    public final Long getMessageIndex() {
        return this.messageIndex;
    }

    public final void setMessageIndex(Long l) {
        this.messageIndex = l;
    }

    public final Double getMessageSubIndex() {
        return this.messageSubIndex;
    }

    public final void setMessageSubIndex(Double d) {
        this.messageSubIndex = d;
    }

    public final Date getLocalTimestamp() {
        return this.localTimestamp;
    }

    public final void setLocalTimestamp(Date date) {
        this.localTimestamp = date;
    }

    public final ChatMessageStatus getMessageStatus() {
        return this.messageStatus;
    }

    public final void setMessageStatus(ChatMessageStatus chatMessageStatus) {
        Intrinsics.checkNotNullParameter(chatMessageStatus, "<set-?>");
        this.messageStatus = chatMessageStatus;
    }

    protected final Logger getLogger() {
        return this.logger;
    }

    public final Integer getGroupMessageId() {
        return this.groupMessageId;
    }

    public final void setGroupMessageId(Integer num) {
        this.groupMessageId = num;
    }

    @Keep
    public ChatMessage() {
        this.messageStatus = ChatMessageStatus.Sending;
        this.logger = (Logger) EntryPointFactory.INSTANCE.provideEntryPoint(Logger.class);
        this.timestamp = new Date();
    }

    public ChatMessage(int i, String str, Date date, long j, Integer num) {
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.messageStatus = ChatMessageStatus.Sending;
        this.logger = (Logger) EntryPointFactory.INSTANCE.provideEntryPoint(Logger.class);
        this.localId = i;
        this.timestamp = date;
        this.sid = str;
        this.messageIndex = Long.valueOf(j);
        this.groupMessageId = num;
    }

    public ChatMessage(int i, String str, Date date, long j) {
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.messageStatus = ChatMessageStatus.Sending;
        this.logger = (Logger) EntryPointFactory.INSTANCE.provideEntryPoint(Logger.class);
        this.localId = i;
        this.timestamp = date;
        this.sid = str;
        this.messageIndex = Long.valueOf(j);
    }

    public ChatMessage(int i, Date date) {
        Intrinsics.checkNotNullParameter(date, "localTimestamp");
        this.messageStatus = ChatMessageStatus.Sending;
        this.logger = (Logger) EntryPointFactory.INSTANCE.provideEntryPoint(Logger.class);
        this.localId = i;
        this.localTimestamp = date;
        this.timestamp = date;
        this.messageIndex = Long.valueOf(date.getTime());
    }

    public final Date getTimestamp() {
        Date date = this.localTimestamp;
        return date == null ? this.timestamp : date;
    }

    public final void setTimestamp(Date timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.timestamp = timestamp;
    }

    @Override // java.lang.Comparable
    public int compareTo(ChatMessage other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Long l = this.messageIndex;
        if (l != null && other.messageIndex == null) {
            return -1;
        }
        if (l == null) {
            return 1;
        }
        Integer num = this.groupMessageId;
        if (num != null && Intrinsics.areEqual(num, other.groupMessageId)) {
            Double d = this.messageSubIndex;
            if (d == null) {
                return 0;
            }
            double dDoubleValue = d.doubleValue();
            Double d2 = other.messageSubIndex;
            return Double.compare(dDoubleValue, d2 != null ? d2.doubleValue() : 0.0d);
        }
        return this.timestamp.compareTo(other.timestamp);
    }

    public final void assignSubIndex(int index) {
        Long l = this.messageIndex;
        this.messageSubIndex = l != null ? Double.valueOf(l.longValue() + (((double) index) / 10.0d)) : null;
    }
}
