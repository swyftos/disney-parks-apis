package fu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lfu/i;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "synced", "Ljava/lang/Boolean;", "getSynced", "()Ljava/lang/Boolean;", "version", "Ljava/lang/String;", "b", "downloadPath", "getDownloadPath", "fileIdentifier", "getFileIdentifier", "Lfu/g;", "downloadLink", "Lfu/g;", "a", "()Lfu/g;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FirmwarePackage {

    @Nullable
    private final DownloadLink downloadLink;

    @Nullable
    private final String downloadPath;

    @Nullable
    private final String fileIdentifier;

    @Nullable
    private final Boolean synced;

    @Nullable
    private final String version;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DownloadLink getDownloadLink() {
        return this.downloadLink;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirmwarePackage)) {
            return false;
        }
        FirmwarePackage firmwarePackage = (FirmwarePackage) other;
        return Intrinsics.areEqual(this.synced, firmwarePackage.synced) && Intrinsics.areEqual(this.version, firmwarePackage.version) && Intrinsics.areEqual(this.downloadPath, firmwarePackage.downloadPath) && Intrinsics.areEqual(this.fileIdentifier, firmwarePackage.fileIdentifier) && Intrinsics.areEqual(this.downloadLink, firmwarePackage.downloadLink);
    }

    public int hashCode() {
        Boolean bool = this.synced;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.downloadPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fileIdentifier;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DownloadLink downloadLink = this.downloadLink;
        return iHashCode4 + (downloadLink != null ? downloadLink.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FirmwarePackage(synced=" + this.synced + ", version=" + this.version + ", downloadPath=" + this.downloadPath + ", fileIdentifier=" + this.fileIdentifier + ", downloadLink=" + this.downloadLink + ")";
    }
}
