package sh0;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: sh0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lsh0/a;", "", "", "name", "choiceListId", "Ljava/util/UUID;", "conversationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Ljava/util/UUID;", "()Ljava/util/UUID;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseChoiceListCrossRef {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String choiceListId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID conversationId;

    public DatabaseChoiceListCrossRef(@NotNull String str, @NotNull String str2, @NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "choiceListId");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        this.name = str;
        this.choiceListId = str2;
        this.conversationId = uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChoiceListId() {
        return this.choiceListId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseChoiceListCrossRef)) {
            return false;
        }
        DatabaseChoiceListCrossRef databaseChoiceListCrossRef = (DatabaseChoiceListCrossRef) other;
        return Intrinsics.areEqual(this.name, databaseChoiceListCrossRef.name) && Intrinsics.areEqual(this.choiceListId, databaseChoiceListCrossRef.choiceListId) && Intrinsics.areEqual(this.conversationId, databaseChoiceListCrossRef.conversationId);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.choiceListId.hashCode()) * 31) + this.conversationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseChoiceListCrossRef(name=" + this.name + ", choiceListId=" + this.choiceListId + ", conversationId=" + this.conversationId + ")";
    }
}
