package di0;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: di0.c, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Ldi0/c;", "", "Ljava/util/UUID;", "identifier", "", "outboundHighWatermarkEntryId", "<init>", "(Ljava/util/UUID;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConversationOutboundHighWatermarkUpdate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID identifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String outboundHighWatermarkEntryId;

    public ConversationOutboundHighWatermarkUpdate(@NotNull UUID uuid, @NotNull String str) {
        Intrinsics.checkNotNullParameter(uuid, "identifier");
        Intrinsics.checkNotNullParameter(str, "outboundHighWatermarkEntryId");
        this.identifier = uuid;
        this.outboundHighWatermarkEntryId = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public UUID getIdentifier() {
        return this.identifier;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOutboundHighWatermarkEntryId() {
        return this.outboundHighWatermarkEntryId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationOutboundHighWatermarkUpdate)) {
            return false;
        }
        ConversationOutboundHighWatermarkUpdate conversationOutboundHighWatermarkUpdate = (ConversationOutboundHighWatermarkUpdate) other;
        return Intrinsics.areEqual(this.identifier, conversationOutboundHighWatermarkUpdate.identifier) && Intrinsics.areEqual(this.outboundHighWatermarkEntryId, conversationOutboundHighWatermarkUpdate.outboundHighWatermarkEntryId);
    }

    public int hashCode() {
        return (this.identifier.hashCode() * 31) + this.outboundHighWatermarkEntryId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConversationOutboundHighWatermarkUpdate(identifier=" + this.identifier + ", outboundHighWatermarkEntryId=" + this.outboundHighWatermarkEntryId + ")";
    }
}
