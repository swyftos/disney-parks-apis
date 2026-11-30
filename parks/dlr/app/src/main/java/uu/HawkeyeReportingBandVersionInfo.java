package uu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: uu.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Luu/b;", "", "", "bandBattery", "bandAssetVersion", "bandDisneyVersion", "bandAmazonVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "d", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeReportingBandVersionInfo {
    public static final int $stable = 0;

    @Nullable
    private final String bandAmazonVersion;

    @Nullable
    private final String bandAssetVersion;

    @Nullable
    private final String bandBattery;

    @Nullable
    private final String bandDisneyVersion;

    public HawkeyeReportingBandVersionInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.bandBattery = str;
        this.bandAssetVersion = str2;
        this.bandDisneyVersion = str3;
        this.bandAmazonVersion = str4;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBandAmazonVersion() {
        return this.bandAmazonVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBandAssetVersion() {
        return this.bandAssetVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBandBattery() {
        return this.bandBattery;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBandDisneyVersion() {
        return this.bandDisneyVersion;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeReportingBandVersionInfo)) {
            return false;
        }
        HawkeyeReportingBandVersionInfo hawkeyeReportingBandVersionInfo = (HawkeyeReportingBandVersionInfo) other;
        return Intrinsics.areEqual(this.bandBattery, hawkeyeReportingBandVersionInfo.bandBattery) && Intrinsics.areEqual(this.bandAssetVersion, hawkeyeReportingBandVersionInfo.bandAssetVersion) && Intrinsics.areEqual(this.bandDisneyVersion, hawkeyeReportingBandVersionInfo.bandDisneyVersion) && Intrinsics.areEqual(this.bandAmazonVersion, hawkeyeReportingBandVersionInfo.bandAmazonVersion);
    }

    public int hashCode() {
        String str = this.bandBattery;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bandAssetVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bandDisneyVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bandAmazonVersion;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeReportingBandVersionInfo(bandBattery=" + this.bandBattery + ", bandAssetVersion=" + this.bandAssetVersion + ", bandDisneyVersion=" + this.bandDisneyVersion + ", bandAmazonVersion=" + this.bandAmazonVersion + ")";
    }
}
