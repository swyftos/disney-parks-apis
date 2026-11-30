package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.f0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/f0;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "c", "titleAccessibility", "d", "assetID", "a", "ctaDeeplinkId", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LinkCtaTypeRawContent {

    @Nullable
    private final String assetID;

    @Nullable
    private final String ctaDeeplinkId;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAssetID() {
        return this.assetID;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaDeeplinkId() {
        return this.ctaDeeplinkId;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkCtaTypeRawContent)) {
            return false;
        }
        LinkCtaTypeRawContent linkCtaTypeRawContent = (LinkCtaTypeRawContent) other;
        return Intrinsics.areEqual(this.title, linkCtaTypeRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, linkCtaTypeRawContent.titleAccessibility) && Intrinsics.areEqual(this.assetID, linkCtaTypeRawContent.assetID) && Intrinsics.areEqual(this.ctaDeeplinkId, linkCtaTypeRawContent.ctaDeeplinkId);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.assetID;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaDeeplinkId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LinkCtaTypeRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", assetID=" + this.assetID + ", ctaDeeplinkId=" + this.ctaDeeplinkId + ")";
    }
}
