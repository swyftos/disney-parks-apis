package uh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.MessageReason;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b!\u0010#R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b\u001a\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&¨\u0006'"}, d2 = {"Luh0/c;", "", "", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "formatType", "text", "inReplyToMessageId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "messageReason", "identifier", "", "wasRevised", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;Ljava/lang/String;Ljava/lang/Boolean;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "f", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "setMessageType", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;)V", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "setFormatType", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;)V", "d", "g", "e", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/MessageReason;", "h", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String entryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private Message.ConversationEntryMessageType messageType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private MessageFormat.FormatType formatType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String text;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final String inReplyToMessageId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final MessageReason messageReason;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final String identifier;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final Boolean wasRevised;

    public c(@NotNull String str, @NotNull Message.ConversationEntryMessageType conversationEntryMessageType, @NotNull MessageFormat.FormatType formatType, @Nullable String str2, @Nullable String str3, @Nullable MessageReason messageReason, @NotNull String str4, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(conversationEntryMessageType, "messageType");
        Intrinsics.checkNotNullParameter(formatType, "formatType");
        Intrinsics.checkNotNullParameter(str4, "identifier");
        this.entryId = str;
        this.messageType = conversationEntryMessageType;
        this.formatType = formatType;
        this.text = str2;
        this.inReplyToMessageId = str3;
        this.messageReason = messageReason;
        this.identifier = str4;
        this.wasRevised = bool;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEntryId() {
        return this.entryId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MessageFormat.FormatType getFormatType() {
        return this.formatType;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getInReplyToMessageId() {
        return this.inReplyToMessageId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final MessageReason getMessageReason() {
        return this.messageReason;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Message.ConversationEntryMessageType getMessageType() {
        return this.messageType;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getWasRevised() {
        return this.wasRevised;
    }
}
