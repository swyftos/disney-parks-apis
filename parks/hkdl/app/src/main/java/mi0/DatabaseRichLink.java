package mi0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mi0.k, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Lmi0/k;", "", "", "imageId", "title", "url", "assetUrl", "mimeType", "description", "name", "parentEntryId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "g", "h", "d", "e", "f", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseRichLink {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String imageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String assetUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String mimeType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String description;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String parentEntryId;

    public DatabaseRichLink(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "imageId");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "url");
        Intrinsics.checkNotNullParameter(str4, "assetUrl");
        Intrinsics.checkNotNullParameter(str5, "mimeType");
        Intrinsics.checkNotNullParameter(str7, "name");
        Intrinsics.checkNotNullParameter(str8, "parentEntryId");
        this.imageId = str;
        this.title = str2;
        this.url = str3;
        this.assetUrl = str4;
        this.mimeType = str5;
        this.description = str6;
        this.name = str7;
        this.parentEntryId = str8;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAssetUrl() {
        return this.assetUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseRichLink)) {
            return false;
        }
        DatabaseRichLink databaseRichLink = (DatabaseRichLink) other;
        return Intrinsics.areEqual(this.imageId, databaseRichLink.imageId) && Intrinsics.areEqual(this.title, databaseRichLink.title) && Intrinsics.areEqual(this.url, databaseRichLink.url) && Intrinsics.areEqual(this.assetUrl, databaseRichLink.assetUrl) && Intrinsics.areEqual(this.mimeType, databaseRichLink.mimeType) && Intrinsics.areEqual(this.description, databaseRichLink.description) && Intrinsics.areEqual(this.name, databaseRichLink.name) && Intrinsics.areEqual(this.parentEntryId, databaseRichLink.parentEntryId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.imageId.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + this.assetUrl.hashCode()) * 31) + this.mimeType.hashCode()) * 31;
        String str = this.description;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + this.parentEntryId.hashCode();
    }

    public String toString() {
        return "DatabaseRichLink(imageId=" + this.imageId + ", title=" + this.title + ", url=" + this.url + ", assetUrl=" + this.assetUrl + ", mimeType=" + this.mimeType + ", description=" + this.description + ", name=" + this.name + ", parentEntryId=" + this.parentEntryId + ")";
    }
}
