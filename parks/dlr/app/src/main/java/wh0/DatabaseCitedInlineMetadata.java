package wh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationClaim;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wh0.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Lwh0/g;", "", "", "parentId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationClaim;", "claim", "", "citedLocationOffset", "id", "<init>", "(JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationClaim;IJ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "d", "()J", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationClaim;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationClaim;", "c", "I", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCitedInlineMetadata {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long parentId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final CitationClaim claim;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int citedLocationOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long id;

    public DatabaseCitedInlineMetadata(long j, @Nullable CitationClaim citationClaim, int i, long j2) {
        this.parentId = j;
        this.claim = citationClaim;
        this.citedLocationOffset = i;
        this.id = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCitedLocationOffset() {
        return this.citedLocationOffset;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CitationClaim getClaim() {
        return this.claim;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getParentId() {
        return this.parentId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCitedInlineMetadata)) {
            return false;
        }
        DatabaseCitedInlineMetadata databaseCitedInlineMetadata = (DatabaseCitedInlineMetadata) other;
        return this.parentId == databaseCitedInlineMetadata.parentId && Intrinsics.areEqual(this.claim, databaseCitedInlineMetadata.claim) && this.citedLocationOffset == databaseCitedInlineMetadata.citedLocationOffset && this.id == databaseCitedInlineMetadata.id;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.parentId) * 31;
        CitationClaim citationClaim = this.claim;
        return ((((iHashCode + (citationClaim == null ? 0 : citationClaim.hashCode())) * 31) + Integer.hashCode(this.citedLocationOffset)) * 31) + Long.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        return "DatabaseCitedInlineMetadata(parentId=" + this.parentId + ", claim=" + this.claim + ", citedLocationOffset=" + this.citedLocationOffset + ", id=" + this.id + ")";
    }

    public /* synthetic */ DatabaseCitedInlineMetadata(long j, CitationClaim citationClaim, int i, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, citationClaim, i, (i2 & 8) != 0 ? 0L : j2);
    }
}
