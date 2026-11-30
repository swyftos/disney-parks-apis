package yh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.experienceType.ExperienceTypeChoicesResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yh0.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR)\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lyh0/e;", "", "", "id", "parentEntryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "responseType", "", "", "selectedValues", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/experienceType/ExperienceTypeChoicesResponse$ExperienceTypeResponseType;", "d", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseExperienceTypeResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final ExperienceTypeChoicesResponse.ExperienceTypeResponseType responseType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<Map<String, Object>> selectedValues;

    /* JADX WARN: Multi-variable type inference failed */
    public DatabaseExperienceTypeResponse(@NotNull String str, @NotNull String str2, @NotNull ExperienceTypeChoicesResponse.ExperienceTypeResponseType experienceTypeResponseType, @NotNull List<? extends Map<String, ? extends Object>> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "parentEntryId");
        Intrinsics.checkNotNullParameter(experienceTypeResponseType, "responseType");
        Intrinsics.checkNotNullParameter(list, "selectedValues");
        this.id = str;
        this.parentEntryId = str2;
        this.responseType = experienceTypeResponseType;
        this.selectedValues = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ExperienceTypeChoicesResponse.ExperienceTypeResponseType getResponseType() {
        return this.responseType;
    }

    @NotNull
    public final List<Map<String, Object>> d() {
        return this.selectedValues;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseExperienceTypeResponse)) {
            return false;
        }
        DatabaseExperienceTypeResponse databaseExperienceTypeResponse = (DatabaseExperienceTypeResponse) other;
        return Intrinsics.areEqual(this.id, databaseExperienceTypeResponse.id) && Intrinsics.areEqual(this.parentEntryId, databaseExperienceTypeResponse.parentEntryId) && this.responseType == databaseExperienceTypeResponse.responseType && Intrinsics.areEqual(this.selectedValues, databaseExperienceTypeResponse.selectedValues);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.parentEntryId.hashCode()) * 31) + this.responseType.hashCode()) * 31) + this.selectedValues.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseExperienceTypeResponse(id=" + this.id + ", parentEntryId=" + this.parentEntryId + ", responseType=" + this.responseType + ", selectedValues=" + this.selectedValues + ")";
    }
}
