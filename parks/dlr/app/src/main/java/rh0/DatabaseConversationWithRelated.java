package rh0;

import ei0.DatabasePreChatFieldWithRelated;
import gi0.DatabaseActiveParticipant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: rh0.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b%\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010(R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b\u001d\u0010$R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b)\u0010(R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b!\u0010$R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b+\u0010$¨\u0006,"}, d2 = {"Lrh0/i;", "", "Lrh0/c;", "conversation", "", "Lrh0/q;", "participants", "Lei0/c;", "preChatFields", "Lrh0/f;", "inboundHighWatermarkEntry", "outboundHighWatermarkEntry", "Lgi0/a;", "activeParticipants", "lastActivity", "clientMenuEntries", "unreadMessages", "<init>", "(Lrh0/c;Ljava/util/List;Ljava/util/List;Lrh0/f;Lrh0/f;Ljava/util/List;Lrh0/f;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lrh0/c;", "c", "()Lrh0/c;", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", "h", "d", "Lrh0/f;", "()Lrh0/f;", "e", "f", "i", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseConversationWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final DatabaseConversation conversation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseParticipantWithRelated> participants;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabasePreChatFieldWithRelated> preChatFields;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseConversationEntryWithRelated inboundHighWatermarkEntry;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseConversationEntryWithRelated outboundHighWatermarkEntry;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseActiveParticipant> activeParticipants;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseConversationEntryWithRelated lastActivity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseConversationEntryWithRelated> clientMenuEntries;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseConversationEntryWithRelated> unreadMessages;

    public DatabaseConversationWithRelated(@NotNull DatabaseConversation databaseConversation, @NotNull List<DatabaseParticipantWithRelated> list, @NotNull List<DatabasePreChatFieldWithRelated> list2, @Nullable DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated, @Nullable DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated2, @NotNull List<DatabaseActiveParticipant> list3, @Nullable DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated3, @NotNull List<DatabaseConversationEntryWithRelated> list4, @NotNull List<DatabaseConversationEntryWithRelated> list5) {
        Intrinsics.checkNotNullParameter(databaseConversation, "conversation");
        Intrinsics.checkNotNullParameter(list, "participants");
        Intrinsics.checkNotNullParameter(list2, "preChatFields");
        Intrinsics.checkNotNullParameter(list3, "activeParticipants");
        Intrinsics.checkNotNullParameter(list4, "clientMenuEntries");
        Intrinsics.checkNotNullParameter(list5, "unreadMessages");
        this.conversation = databaseConversation;
        this.participants = list;
        this.preChatFields = list2;
        this.inboundHighWatermarkEntry = databaseConversationEntryWithRelated;
        this.outboundHighWatermarkEntry = databaseConversationEntryWithRelated2;
        this.activeParticipants = list3;
        this.lastActivity = databaseConversationEntryWithRelated3;
        this.clientMenuEntries = list4;
        this.unreadMessages = list5;
    }

    @NotNull
    public final List<DatabaseActiveParticipant> a() {
        return this.activeParticipants;
    }

    @NotNull
    public final List<DatabaseConversationEntryWithRelated> b() {
        return this.clientMenuEntries;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final DatabaseConversation getConversation() {
        return this.conversation;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final DatabaseConversationEntryWithRelated getInboundHighWatermarkEntry() {
        return this.inboundHighWatermarkEntry;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final DatabaseConversationEntryWithRelated getLastActivity() {
        return this.lastActivity;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConversationWithRelated)) {
            return false;
        }
        DatabaseConversationWithRelated databaseConversationWithRelated = (DatabaseConversationWithRelated) other;
        return Intrinsics.areEqual(this.conversation, databaseConversationWithRelated.conversation) && Intrinsics.areEqual(this.participants, databaseConversationWithRelated.participants) && Intrinsics.areEqual(this.preChatFields, databaseConversationWithRelated.preChatFields) && Intrinsics.areEqual(this.inboundHighWatermarkEntry, databaseConversationWithRelated.inboundHighWatermarkEntry) && Intrinsics.areEqual(this.outboundHighWatermarkEntry, databaseConversationWithRelated.outboundHighWatermarkEntry) && Intrinsics.areEqual(this.activeParticipants, databaseConversationWithRelated.activeParticipants) && Intrinsics.areEqual(this.lastActivity, databaseConversationWithRelated.lastActivity) && Intrinsics.areEqual(this.clientMenuEntries, databaseConversationWithRelated.clientMenuEntries) && Intrinsics.areEqual(this.unreadMessages, databaseConversationWithRelated.unreadMessages);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final DatabaseConversationEntryWithRelated getOutboundHighWatermarkEntry() {
        return this.outboundHighWatermarkEntry;
    }

    @NotNull
    public final List<DatabaseParticipantWithRelated> g() {
        return this.participants;
    }

    @NotNull
    public final List<DatabasePreChatFieldWithRelated> h() {
        return this.preChatFields;
    }

    public int hashCode() {
        int iHashCode = ((((this.conversation.hashCode() * 31) + this.participants.hashCode()) * 31) + this.preChatFields.hashCode()) * 31;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated = this.inboundHighWatermarkEntry;
        int iHashCode2 = (iHashCode + (databaseConversationEntryWithRelated == null ? 0 : databaseConversationEntryWithRelated.hashCode())) * 31;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated2 = this.outboundHighWatermarkEntry;
        int iHashCode3 = (((iHashCode2 + (databaseConversationEntryWithRelated2 == null ? 0 : databaseConversationEntryWithRelated2.hashCode())) * 31) + this.activeParticipants.hashCode()) * 31;
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated3 = this.lastActivity;
        return ((((iHashCode3 + (databaseConversationEntryWithRelated3 != null ? databaseConversationEntryWithRelated3.hashCode() : 0)) * 31) + this.clientMenuEntries.hashCode()) * 31) + this.unreadMessages.hashCode();
    }

    @NotNull
    public final List<DatabaseConversationEntryWithRelated> i() {
        return this.unreadMessages;
    }

    @NotNull
    public String toString() {
        return "DatabaseConversationWithRelated(conversation=" + this.conversation + ", participants=" + this.participants + ", preChatFields=" + this.preChatFields + ", inboundHighWatermarkEntry=" + this.inboundHighWatermarkEntry + ", outboundHighWatermarkEntry=" + this.outboundHighWatermarkEntry + ", activeParticipants=" + this.activeParticipants + ", lastActivity=" + this.lastActivity + ", clientMenuEntries=" + this.clientMenuEntries + ", unreadMessages=" + this.unreadMessages + ")";
    }
}
