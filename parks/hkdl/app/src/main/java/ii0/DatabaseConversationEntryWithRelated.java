package ii0;

import java.util.List;
import ki0.DatabaseConversationUpdatedWithRelated;
import ki0.DatabaseEntriesWithRelated;
import ki0.DatabaseRoutingResult;
import ki0.DatabaseRoutingWorkResult;
import ki0.DatabaseSessionStatusChanged;
import ki0.DatabaseUnknownEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import li0.DatabaseMessageWithRelated;

/* JADX INFO: renamed from: ii0.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\b\u0080\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b%\u0010.R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b3\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\b,\u0010>R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b2\u00101R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lii0/f;", "", "Lii0/d;", "conversationEntry", "Lii0/o;", "sender", "Lli0/e;", "abstractMessage", "", "Lki0/h;", "entries", "_reply", "reply", "Lki0/l;", "routingResult", "Lki0/n;", "routingWorkResult", "Lki0/p;", "sessionStatusChanged", "Lki0/e;", "conversationUpdated", "Lti0/a;", "relatedStreamingTokens", "Lki0/r;", "unknownEntry", "<init>", "(Lii0/d;Lii0/o;Lli0/e;Ljava/util/List;Lli0/e;Lli0/e;Lki0/l;Lki0/n;Lki0/p;Lki0/e;Ljava/util/List;Lki0/r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lii0/d;", "b", "()Lii0/d;", "Lii0/o;", "i", "()Lii0/o;", "c", "Lli0/e;", "()Lli0/e;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "f", "g", "Lki0/l;", "()Lki0/l;", "h", "Lki0/n;", "()Lki0/n;", "Lki0/p;", "j", "()Lki0/p;", "Lki0/e;", "()Lki0/e;", "k", "l", "Lki0/r;", "getUnknownEntry", "()Lki0/r;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseConversationEntryWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final DatabaseConversationEntry conversationEntry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final DatabaseParticipant sender;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final DatabaseMessageWithRelated abstractMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final List<DatabaseEntriesWithRelated> entries;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final DatabaseMessageWithRelated _reply;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final DatabaseMessageWithRelated reply;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final DatabaseRoutingResult routingResult;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final DatabaseRoutingWorkResult routingWorkResult;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final DatabaseSessionStatusChanged sessionStatusChanged;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final DatabaseConversationUpdatedWithRelated conversationUpdated;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final List<ti0.a> relatedStreamingTokens;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final DatabaseUnknownEntry unknownEntry;

    public DatabaseConversationEntryWithRelated(DatabaseConversationEntry databaseConversationEntry, DatabaseParticipant databaseParticipant, DatabaseMessageWithRelated eVar, List<DatabaseEntriesWithRelated> list, DatabaseMessageWithRelated eVar2, DatabaseMessageWithRelated eVar3, DatabaseRoutingResult databaseRoutingResult, DatabaseRoutingWorkResult databaseRoutingWorkResult, DatabaseSessionStatusChanged databaseSessionStatusChanged, DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated, List<ti0.a> list2, DatabaseUnknownEntry databaseUnknownEntry) {
        Intrinsics.checkNotNullParameter(databaseConversationEntry, "conversationEntry");
        Intrinsics.checkNotNullParameter(databaseParticipant, "sender");
        this.conversationEntry = databaseConversationEntry;
        this.sender = databaseParticipant;
        this.abstractMessage = eVar;
        this.entries = list;
        this._reply = eVar2;
        this.reply = eVar3;
        this.routingResult = databaseRoutingResult;
        this.routingWorkResult = databaseRoutingWorkResult;
        this.sessionStatusChanged = databaseSessionStatusChanged;
        this.conversationUpdated = databaseConversationUpdatedWithRelated;
        this.relatedStreamingTokens = list2;
        this.unknownEntry = databaseUnknownEntry;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DatabaseMessageWithRelated getAbstractMessage() {
        return this.abstractMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DatabaseConversationEntry getConversationEntry() {
        return this.conversationEntry;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DatabaseConversationUpdatedWithRelated getConversationUpdated() {
        return this.conversationUpdated;
    }

    public final List<DatabaseEntriesWithRelated> d() {
        return this.entries;
    }

    public final List<ti0.a> e() {
        return this.relatedStreamingTokens;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConversationEntryWithRelated)) {
            return false;
        }
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) other;
        return Intrinsics.areEqual(this.conversationEntry, databaseConversationEntryWithRelated.conversationEntry) && Intrinsics.areEqual(this.sender, databaseConversationEntryWithRelated.sender) && Intrinsics.areEqual(this.abstractMessage, databaseConversationEntryWithRelated.abstractMessage) && Intrinsics.areEqual(this.entries, databaseConversationEntryWithRelated.entries) && Intrinsics.areEqual(this._reply, databaseConversationEntryWithRelated._reply) && Intrinsics.areEqual(this.reply, databaseConversationEntryWithRelated.reply) && Intrinsics.areEqual(this.routingResult, databaseConversationEntryWithRelated.routingResult) && Intrinsics.areEqual(this.routingWorkResult, databaseConversationEntryWithRelated.routingWorkResult) && Intrinsics.areEqual(this.sessionStatusChanged, databaseConversationEntryWithRelated.sessionStatusChanged) && Intrinsics.areEqual(this.conversationUpdated, databaseConversationEntryWithRelated.conversationUpdated) && Intrinsics.areEqual(this.relatedStreamingTokens, databaseConversationEntryWithRelated.relatedStreamingTokens) && Intrinsics.areEqual(this.unknownEntry, databaseConversationEntryWithRelated.unknownEntry);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DatabaseMessageWithRelated getReply() {
        return this.reply;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final DatabaseRoutingResult getRoutingResult() {
        return this.routingResult;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final DatabaseRoutingWorkResult getRoutingWorkResult() {
        return this.routingWorkResult;
    }

    public int hashCode() {
        int iHashCode = ((this.conversationEntry.hashCode() * 31) + this.sender.hashCode()) * 31;
        DatabaseMessageWithRelated eVar = this.abstractMessage;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        List<DatabaseEntriesWithRelated> list = this.entries;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        DatabaseMessageWithRelated eVar2 = this._reply;
        int iHashCode4 = (iHashCode3 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        DatabaseMessageWithRelated eVar3 = this.reply;
        int iHashCode5 = (iHashCode4 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31;
        DatabaseRoutingResult databaseRoutingResult = this.routingResult;
        int iHashCode6 = (iHashCode5 + (databaseRoutingResult == null ? 0 : databaseRoutingResult.hashCode())) * 31;
        DatabaseRoutingWorkResult databaseRoutingWorkResult = this.routingWorkResult;
        int iHashCode7 = (iHashCode6 + (databaseRoutingWorkResult == null ? 0 : databaseRoutingWorkResult.hashCode())) * 31;
        DatabaseSessionStatusChanged databaseSessionStatusChanged = this.sessionStatusChanged;
        int iHashCode8 = (iHashCode7 + (databaseSessionStatusChanged == null ? 0 : databaseSessionStatusChanged.hashCode())) * 31;
        DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = this.conversationUpdated;
        int iHashCode9 = (iHashCode8 + (databaseConversationUpdatedWithRelated == null ? 0 : databaseConversationUpdatedWithRelated.hashCode())) * 31;
        List<ti0.a> list2 = this.relatedStreamingTokens;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DatabaseUnknownEntry databaseUnknownEntry = this.unknownEntry;
        return iHashCode10 + (databaseUnknownEntry != null ? databaseUnknownEntry.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final DatabaseParticipant getSender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final DatabaseSessionStatusChanged getSessionStatusChanged() {
        return this.sessionStatusChanged;
    }

    public String toString() {
        return "DatabaseConversationEntryWithRelated(conversationEntry=" + this.conversationEntry + ", sender=" + this.sender + ", abstractMessage=" + this.abstractMessage + ", entries=" + this.entries + ", _reply=" + this._reply + ", reply=" + this.reply + ", routingResult=" + this.routingResult + ", routingWorkResult=" + this.routingWorkResult + ", sessionStatusChanged=" + this.sessionStatusChanged + ", conversationUpdated=" + this.conversationUpdated + ", relatedStreamingTokens=" + this.relatedStreamingTokens + ", unknownEntry=" + this.unknownEntry + ")";
    }
}
