package yj0;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yj0.a, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u0010R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, d2 = {"Lyj0/a;", "", "", "order", "", "choiceListValueName", "choiceListValueId", "", "isDefaultValue", "label", "choiceListId", "Ljava/util/UUID;", "conversationId", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "Ljava/lang/String;", "c", "d", "Z", "g", "()Z", "e", "Ljava/util/UUID;", "()Ljava/util/UUID;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseChoiceListValue {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int order;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String choiceListValueName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String choiceListValueId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isDefaultValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final String label;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final String choiceListId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final UUID conversationId;

    public DatabaseChoiceListValue(int i, @NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4, @NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(str, "choiceListValueName");
        Intrinsics.checkNotNullParameter(str2, "choiceListValueId");
        Intrinsics.checkNotNullParameter(str3, "label");
        Intrinsics.checkNotNullParameter(str4, "choiceListId");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        this.order = i;
        this.choiceListValueName = str;
        this.choiceListValueId = str2;
        this.isDefaultValue = z;
        this.label = str3;
        this.choiceListId = str4;
        this.conversationId = uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChoiceListId() {
        return this.choiceListId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getChoiceListValueId() {
        return this.choiceListValueId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getChoiceListValueName() {
        return this.choiceListValueName;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final UUID getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseChoiceListValue)) {
            return false;
        }
        DatabaseChoiceListValue databaseChoiceListValue = (DatabaseChoiceListValue) other;
        return this.order == databaseChoiceListValue.order && Intrinsics.areEqual(this.choiceListValueName, databaseChoiceListValue.choiceListValueName) && Intrinsics.areEqual(this.choiceListValueId, databaseChoiceListValue.choiceListValueId) && this.isDefaultValue == databaseChoiceListValue.isDefaultValue && Intrinsics.areEqual(this.label, databaseChoiceListValue.label) && Intrinsics.areEqual(this.choiceListId, databaseChoiceListValue.choiceListId) && Intrinsics.areEqual(this.conversationId, databaseChoiceListValue.conversationId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsDefaultValue() {
        return this.isDefaultValue;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.order) * 31) + this.choiceListValueName.hashCode()) * 31) + this.choiceListValueId.hashCode()) * 31) + Boolean.hashCode(this.isDefaultValue)) * 31) + this.label.hashCode()) * 31) + this.choiceListId.hashCode()) * 31) + this.conversationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseChoiceListValue(order=" + this.order + ", choiceListValueName=" + this.choiceListValueName + ", choiceListValueId=" + this.choiceListValueId + ", isDefaultValue=" + this.isDefaultValue + ", label=" + this.label + ", choiceListId=" + this.choiceListId + ", conversationId=" + this.conversationId + ")";
    }
}
