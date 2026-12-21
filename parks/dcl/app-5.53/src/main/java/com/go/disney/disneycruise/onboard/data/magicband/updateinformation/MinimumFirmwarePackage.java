package com.go.disney.disneycruise.onboard.data.magicband.updateinformation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinimumFirmwarePackage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/MinimumFirmwarePackage;", "Ljava/io/Serializable;", "synced", "", "version", "", "fileIdentifier", "downloadLink", "Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/DownloadLink;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/DownloadLink;)V", "getSynced", "()Ljava/lang/Boolean;", "setSynced", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getVersion", "()Ljava/lang/String;", "setVersion", "(Ljava/lang/String;)V", "getFileIdentifier", "setFileIdentifier", "getDownloadLink", "()Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/DownloadLink;", "setDownloadLink", "(Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/DownloadLink;)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/DownloadLink;)Lcom/go/disney/disneycruise/onboard/data/magicband/updateinformation/MinimumFirmwarePackage;", "equals", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MinimumFirmwarePackage implements Serializable {
    private DownloadLink downloadLink;
    private String fileIdentifier;
    private Boolean synced;
    private String version;

    public MinimumFirmwarePackage() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MinimumFirmwarePackage copy$default(MinimumFirmwarePackage minimumFirmwarePackage, Boolean bool, String str, String str2, DownloadLink downloadLink, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = minimumFirmwarePackage.synced;
        }
        if ((i & 2) != 0) {
            str = minimumFirmwarePackage.version;
        }
        if ((i & 4) != 0) {
            str2 = minimumFirmwarePackage.fileIdentifier;
        }
        if ((i & 8) != 0) {
            downloadLink = minimumFirmwarePackage.downloadLink;
        }
        return minimumFirmwarePackage.copy(bool, str, str2, downloadLink);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSynced() {
        return this.synced;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileIdentifier() {
        return this.fileIdentifier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DownloadLink getDownloadLink() {
        return this.downloadLink;
    }

    public final MinimumFirmwarePackage copy(Boolean synced, String version, String fileIdentifier, DownloadLink downloadLink) {
        return new MinimumFirmwarePackage(synced, version, fileIdentifier, downloadLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MinimumFirmwarePackage)) {
            return false;
        }
        MinimumFirmwarePackage minimumFirmwarePackage = (MinimumFirmwarePackage) other;
        return Intrinsics.areEqual(this.synced, minimumFirmwarePackage.synced) && Intrinsics.areEqual(this.version, minimumFirmwarePackage.version) && Intrinsics.areEqual(this.fileIdentifier, minimumFirmwarePackage.fileIdentifier) && Intrinsics.areEqual(this.downloadLink, minimumFirmwarePackage.downloadLink);
    }

    public int hashCode() {
        Boolean bool = this.synced;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fileIdentifier;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DownloadLink downloadLink = this.downloadLink;
        return iHashCode3 + (downloadLink != null ? downloadLink.hashCode() : 0);
    }

    public String toString() {
        return "MinimumFirmwarePackage(synced=" + this.synced + ", version=" + this.version + ", fileIdentifier=" + this.fileIdentifier + ", downloadLink=" + this.downloadLink + ")";
    }

    public MinimumFirmwarePackage(Boolean bool, String str, String str2, DownloadLink downloadLink) {
        this.synced = bool;
        this.version = str;
        this.fileIdentifier = str2;
        this.downloadLink = downloadLink;
    }

    public final Boolean getSynced() {
        return this.synced;
    }

    public final void setSynced(Boolean bool) {
        this.synced = bool;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final String getFileIdentifier() {
        return this.fileIdentifier;
    }

    public final void setFileIdentifier(String str) {
        this.fileIdentifier = str;
    }

    public /* synthetic */ MinimumFirmwarePackage(Boolean bool, String str, String str2, DownloadLink downloadLink, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? new DownloadLink(null, null, 3, null) : downloadLink);
    }

    public final DownloadLink getDownloadLink() {
        return this.downloadLink;
    }

    public final void setDownloadLink(DownloadLink downloadLink) {
        this.downloadLink = downloadLink;
    }
}
