package wh0;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReferenceType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wh0.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0019\u0010\r¨\u0006\u001f"}, d2 = {"Lwh0/i;", "", "", "parentId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;", "citedReferenceType", "", ItineraryHybridActivity.URL_PARAM, "recordId", "label", "<init>", "(JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedReferenceType;", "Ljava/lang/String;", "e", "d", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCitedReference {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long parentId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final CitedReferenceType citedReferenceType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final String recordId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final String label;

    public DatabaseCitedReference(long j, @NotNull CitedReferenceType citedReferenceType, @NotNull String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(citedReferenceType, "citedReferenceType");
        Intrinsics.checkNotNullParameter(str, ItineraryHybridActivity.URL_PARAM);
        this.parentId = j;
        this.citedReferenceType = citedReferenceType;
        this.url = str;
        this.recordId = str2;
        this.label = str3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CitedReferenceType getCitedReferenceType() {
        return this.citedReferenceType;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getParentId() {
        return this.parentId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCitedReference)) {
            return false;
        }
        DatabaseCitedReference databaseCitedReference = (DatabaseCitedReference) other;
        return this.parentId == databaseCitedReference.parentId && this.citedReferenceType == databaseCitedReference.citedReferenceType && Intrinsics.areEqual(this.url, databaseCitedReference.url) && Intrinsics.areEqual(this.recordId, databaseCitedReference.recordId) && Intrinsics.areEqual(this.label, databaseCitedReference.label);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.parentId) * 31) + this.citedReferenceType.hashCode()) * 31) + this.url.hashCode()) * 31;
        String str = this.recordId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.label;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DatabaseCitedReference(parentId=" + this.parentId + ", citedReferenceType=" + this.citedReferenceType + ", url=" + this.url + ", recordId=" + this.recordId + ", label=" + this.label + ")";
    }
}
