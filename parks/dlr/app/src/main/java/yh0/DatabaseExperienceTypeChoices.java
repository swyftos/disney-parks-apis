package yh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yh0.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001f"}, d2 = {"Lyh0/b;", "", "", "id", "parentEntryId", "message", "targetType", "targetProperty", "sourceType", "sourceProperty", "optionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "d", "c", "h", "e", "g", "f", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseExperienceTypeChoices {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String message;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final String targetType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final String targetProperty;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final String sourceType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final String sourceProperty;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    private final String optionType;

    public DatabaseExperienceTypeChoices(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "parentEntryId");
        Intrinsics.checkNotNullParameter(str4, "targetType");
        Intrinsics.checkNotNullParameter(str6, "sourceType");
        this.id = str;
        this.parentEntryId = str2;
        this.message = str3;
        this.targetType = str4;
        this.targetProperty = str5;
        this.sourceType = str6;
        this.sourceProperty = str7;
        this.optionType = str8;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOptionType() {
        return this.optionType;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSourceProperty() {
        return this.sourceProperty;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseExperienceTypeChoices)) {
            return false;
        }
        DatabaseExperienceTypeChoices databaseExperienceTypeChoices = (DatabaseExperienceTypeChoices) other;
        return Intrinsics.areEqual(this.id, databaseExperienceTypeChoices.id) && Intrinsics.areEqual(this.parentEntryId, databaseExperienceTypeChoices.parentEntryId) && Intrinsics.areEqual(this.message, databaseExperienceTypeChoices.message) && Intrinsics.areEqual(this.targetType, databaseExperienceTypeChoices.targetType) && Intrinsics.areEqual(this.targetProperty, databaseExperienceTypeChoices.targetProperty) && Intrinsics.areEqual(this.sourceType, databaseExperienceTypeChoices.sourceType) && Intrinsics.areEqual(this.sourceProperty, databaseExperienceTypeChoices.sourceProperty) && Intrinsics.areEqual(this.optionType, databaseExperienceTypeChoices.optionType);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSourceType() {
        return this.sourceType;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTargetProperty() {
        return this.targetProperty;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTargetType() {
        return this.targetType;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.parentEntryId.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.targetType.hashCode()) * 31;
        String str2 = this.targetProperty;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sourceType.hashCode()) * 31;
        String str3 = this.sourceProperty;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.optionType;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DatabaseExperienceTypeChoices(id=" + this.id + ", parentEntryId=" + this.parentEntryId + ", message=" + this.message + ", targetType=" + this.targetType + ", targetProperty=" + this.targetProperty + ", sourceType=" + this.sourceType + ", sourceProperty=" + this.sourceProperty + ", optionType=" + this.optionType + ")";
    }
}
