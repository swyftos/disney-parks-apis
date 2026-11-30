package sh0;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: sh0.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lsh0/c;", "", "Ljava/util/UUID;", "identifier", "", "subject", "<init>", "(Ljava/util/UUID;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseConversationParticipantCrossRef {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID identifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String subject;

    public DatabaseConversationParticipantCrossRef(@NotNull UUID uuid, @NotNull String str) {
        Intrinsics.checkNotNullParameter(uuid, "identifier");
        Intrinsics.checkNotNullParameter(str, "subject");
        this.identifier = uuid;
        this.subject = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final UUID getIdentifier() {
        return this.identifier;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConversationParticipantCrossRef)) {
            return false;
        }
        DatabaseConversationParticipantCrossRef databaseConversationParticipantCrossRef = (DatabaseConversationParticipantCrossRef) other;
        return Intrinsics.areEqual(this.identifier, databaseConversationParticipantCrossRef.identifier) && Intrinsics.areEqual(this.subject, databaseConversationParticipantCrossRef.subject);
    }

    public int hashCode() {
        return (this.identifier.hashCode() * 31) + this.subject.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseConversationParticipantCrossRef(identifier=" + this.identifier + ", subject=" + this.subject + ")";
    }
}
