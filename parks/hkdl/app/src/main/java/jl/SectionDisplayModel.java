package jl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.r, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, d2 = {"Ljl/r;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "title", "content", "imageUrl", "titleContentDescription", "contentLabelContentDescription", "imageUrlContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "c", "d", "f", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SectionDisplayModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String content;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String titleContentDescription;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String contentLabelContentDescription;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String imageUrlContentDescription;

    public SectionDisplayModel(String str, String str2, String str3, String str4, String str5, String str6) {
        this.title = str;
        this.content = str2;
        this.imageUrl = str3;
        this.titleContentDescription = str4;
        this.contentLabelContentDescription = str5;
        this.imageUrlContentDescription = str6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContentLabelContentDescription() {
        return this.contentLabelContentDescription;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getImageUrlContentDescription() {
        return this.imageUrlContentDescription;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionDisplayModel)) {
            return false;
        }
        SectionDisplayModel sectionDisplayModel = (SectionDisplayModel) other;
        return Intrinsics.areEqual(this.title, sectionDisplayModel.title) && Intrinsics.areEqual(this.content, sectionDisplayModel.content) && Intrinsics.areEqual(this.imageUrl, sectionDisplayModel.imageUrl) && Intrinsics.areEqual(this.titleContentDescription, sectionDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.contentLabelContentDescription, sectionDisplayModel.contentLabelContentDescription) && Intrinsics.areEqual(this.imageUrlContentDescription, sectionDisplayModel.imageUrlContentDescription);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.titleContentDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.contentLabelContentDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageUrlContentDescription;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "SectionDisplayModel(title=" + this.title + ", content=" + this.content + ", imageUrl=" + this.imageUrl + ", titleContentDescription=" + this.titleContentDescription + ", contentLabelContentDescription=" + this.contentLabelContentDescription + ", imageUrlContentDescription=" + this.imageUrlContentDescription + ")";
    }

    public /* synthetic */ SectionDisplayModel(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
