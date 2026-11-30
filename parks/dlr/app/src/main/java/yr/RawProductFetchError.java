package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.g0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001b"}, d2 = {"Lyr/g0;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "backgroundScreenMessage", "Ljava/lang/String;", "b", "backgroundScreenMessageAccessibility", "c", "backgroundScreenAssetId", "a", "bannerMessage", "d", "bannerMessageAccessibility", "e", "bannerTitle", "f", "bannerTitleAccessibility", "g", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RawProductFetchError {

    @Nullable
    private final String backgroundScreenAssetId;

    @Nullable
    private final String backgroundScreenMessage;

    @Nullable
    private final String backgroundScreenMessageAccessibility;

    @Nullable
    private final String bannerMessage;

    @Nullable
    private final String bannerMessageAccessibility;

    @Nullable
    private final String bannerTitle;

    @Nullable
    private final String bannerTitleAccessibility;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundScreenAssetId() {
        return this.backgroundScreenAssetId;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackgroundScreenMessage() {
        return this.backgroundScreenMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBackgroundScreenMessageAccessibility() {
        return this.backgroundScreenMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBannerMessage() {
        return this.bannerMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBannerMessageAccessibility() {
        return this.bannerMessageAccessibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawProductFetchError)) {
            return false;
        }
        RawProductFetchError rawProductFetchError = (RawProductFetchError) other;
        return Intrinsics.areEqual(this.backgroundScreenMessage, rawProductFetchError.backgroundScreenMessage) && Intrinsics.areEqual(this.backgroundScreenMessageAccessibility, rawProductFetchError.backgroundScreenMessageAccessibility) && Intrinsics.areEqual(this.backgroundScreenAssetId, rawProductFetchError.backgroundScreenAssetId) && Intrinsics.areEqual(this.bannerMessage, rawProductFetchError.bannerMessage) && Intrinsics.areEqual(this.bannerMessageAccessibility, rawProductFetchError.bannerMessageAccessibility) && Intrinsics.areEqual(this.bannerTitle, rawProductFetchError.bannerTitle) && Intrinsics.areEqual(this.bannerTitleAccessibility, rawProductFetchError.bannerTitleAccessibility);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getBannerTitle() {
        return this.bannerTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getBannerTitleAccessibility() {
        return this.bannerTitleAccessibility;
    }

    public int hashCode() {
        String str = this.backgroundScreenMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundScreenMessageAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundScreenAssetId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bannerMessage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bannerMessageAccessibility;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bannerTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bannerTitleAccessibility;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RawProductFetchError(backgroundScreenMessage=" + this.backgroundScreenMessage + ", backgroundScreenMessageAccessibility=" + this.backgroundScreenMessageAccessibility + ", backgroundScreenAssetId=" + this.backgroundScreenAssetId + ", bannerMessage=" + this.bannerMessage + ", bannerMessageAccessibility=" + this.bannerMessageAccessibility + ", bannerTitle=" + this.bannerTitle + ", bannerTitleAccessibility=" + this.bannerTitleAccessibility + ")";
    }
}
