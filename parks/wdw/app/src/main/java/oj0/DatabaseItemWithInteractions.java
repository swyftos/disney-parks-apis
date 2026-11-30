package oj0;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: oj0.g, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Loj0/g;", "", "", "parentEntryId", OTUXParamsKeys.OT_UX_TITLE, "subTitle", "imageId", "", "itemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "e", "d", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseItemWithInteractions {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String subTitle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final String imageId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final long itemId;

    public DatabaseItemWithInteractions(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, long j) {
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        Intrinsics.checkNotNullParameter(str2, OTUXParamsKeys.OT_UX_TITLE);
        Intrinsics.checkNotNullParameter(str4, "imageId");
        this.parentEntryId = str;
        this.title = str2;
        this.subTitle = str3;
        this.imageId = str4;
        this.itemId = j;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getItemId() {
        return this.itemId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseItemWithInteractions)) {
            return false;
        }
        DatabaseItemWithInteractions databaseItemWithInteractions = (DatabaseItemWithInteractions) other;
        return Intrinsics.areEqual(this.parentEntryId, databaseItemWithInteractions.parentEntryId) && Intrinsics.areEqual(this.title, databaseItemWithInteractions.title) && Intrinsics.areEqual(this.subTitle, databaseItemWithInteractions.subTitle) && Intrinsics.areEqual(this.imageId, databaseItemWithInteractions.imageId) && this.itemId == databaseItemWithInteractions.itemId;
    }

    public int hashCode() {
        int iHashCode = ((this.parentEntryId.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.subTitle;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.imageId.hashCode()) * 31) + Long.hashCode(this.itemId);
    }

    @NotNull
    public String toString() {
        return "DatabaseItemWithInteractions(parentEntryId=" + this.parentEntryId + ", title=" + this.title + ", subTitle=" + this.subTitle + ", imageId=" + this.imageId + ", itemId=" + this.itemId + ")";
    }

    public /* synthetic */ DatabaseItemWithInteractions(String str, String str2, String str3, String str4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? 0L : j);
    }
}
