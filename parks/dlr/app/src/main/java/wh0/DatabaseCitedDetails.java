package wh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetailsType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wh0.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lwh0/d;", "", "", "parentId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;", "citedDetailsType", "<init>", "(JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedDetailsType;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCitedDetails {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long parentId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final CitedDetailsType citedDetailsType;

    public DatabaseCitedDetails(long j, @NotNull CitedDetailsType citedDetailsType) {
        Intrinsics.checkNotNullParameter(citedDetailsType, "citedDetailsType");
        this.parentId = j;
        this.citedDetailsType = citedDetailsType;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CitedDetailsType getCitedDetailsType() {
        return this.citedDetailsType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getParentId() {
        return this.parentId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCitedDetails)) {
            return false;
        }
        DatabaseCitedDetails databaseCitedDetails = (DatabaseCitedDetails) other;
        return this.parentId == databaseCitedDetails.parentId && this.citedDetailsType == databaseCitedDetails.citedDetailsType;
    }

    public int hashCode() {
        return (Long.hashCode(this.parentId) * 31) + this.citedDetailsType.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseCitedDetails(parentId=" + this.parentId + ", citedDetailsType=" + this.citedDetailsType + ")";
    }
}
