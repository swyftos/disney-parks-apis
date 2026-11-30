package com.disney.commerce.hkdlcommercelib.features.linktable;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableDisplayModel;", C4Constants.LogDomain.DEFAULT, "isShowLinkTableSection", C4Constants.LogDomain.DEFAULT, "poiLocationConfigUrl", C4Constants.LogDomain.DEFAULT, "scannerRegex", "manualInputRegex", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getPoiLocationConfigUrl", "()Ljava/lang/String;", "getScannerRegex", "getManualInputRegex", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LinkTableDisplayModel {
    public static final int $stable = 0;
    private final boolean isShowLinkTableSection;
    private final String manualInputRegex;
    private final String poiLocationConfigUrl;
    private final String scannerRegex;

    public LinkTableDisplayModel() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ LinkTableDisplayModel copy$default(LinkTableDisplayModel linkTableDisplayModel, boolean z, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = linkTableDisplayModel.isShowLinkTableSection;
        }
        if ((i & 2) != 0) {
            str = linkTableDisplayModel.poiLocationConfigUrl;
        }
        if ((i & 4) != 0) {
            str2 = linkTableDisplayModel.scannerRegex;
        }
        if ((i & 8) != 0) {
            str3 = linkTableDisplayModel.manualInputRegex;
        }
        return linkTableDisplayModel.copy(z, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsShowLinkTableSection() {
        return this.isShowLinkTableSection;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPoiLocationConfigUrl() {
        return this.poiLocationConfigUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScannerRegex() {
        return this.scannerRegex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getManualInputRegex() {
        return this.manualInputRegex;
    }

    public final LinkTableDisplayModel copy(boolean isShowLinkTableSection, String poiLocationConfigUrl, String scannerRegex, String manualInputRegex) {
        Intrinsics.checkNotNullParameter(poiLocationConfigUrl, "poiLocationConfigUrl");
        Intrinsics.checkNotNullParameter(scannerRegex, "scannerRegex");
        Intrinsics.checkNotNullParameter(manualInputRegex, "manualInputRegex");
        return new LinkTableDisplayModel(isShowLinkTableSection, poiLocationConfigUrl, scannerRegex, manualInputRegex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkTableDisplayModel)) {
            return false;
        }
        LinkTableDisplayModel linkTableDisplayModel = (LinkTableDisplayModel) other;
        return this.isShowLinkTableSection == linkTableDisplayModel.isShowLinkTableSection && Intrinsics.areEqual(this.poiLocationConfigUrl, linkTableDisplayModel.poiLocationConfigUrl) && Intrinsics.areEqual(this.scannerRegex, linkTableDisplayModel.scannerRegex) && Intrinsics.areEqual(this.manualInputRegex, linkTableDisplayModel.manualInputRegex);
    }

    public final String getManualInputRegex() {
        return this.manualInputRegex;
    }

    public final String getPoiLocationConfigUrl() {
        return this.poiLocationConfigUrl;
    }

    public final String getScannerRegex() {
        return this.scannerRegex;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isShowLinkTableSection) * 31) + this.poiLocationConfigUrl.hashCode()) * 31) + this.scannerRegex.hashCode()) * 31) + this.manualInputRegex.hashCode();
    }

    public final boolean isShowLinkTableSection() {
        return this.isShowLinkTableSection;
    }

    public String toString() {
        return "LinkTableDisplayModel(isShowLinkTableSection=" + this.isShowLinkTableSection + ", poiLocationConfigUrl=" + this.poiLocationConfigUrl + ", scannerRegex=" + this.scannerRegex + ", manualInputRegex=" + this.manualInputRegex + ")";
    }

    public LinkTableDisplayModel(boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "poiLocationConfigUrl");
        Intrinsics.checkNotNullParameter(str2, "scannerRegex");
        Intrinsics.checkNotNullParameter(str3, "manualInputRegex");
        this.isShowLinkTableSection = z;
        this.poiLocationConfigUrl = str;
        this.scannerRegex = str2;
        this.manualInputRegex = str3;
    }

    public /* synthetic */ LinkTableDisplayModel(boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i & 4) != 0 ? C4Constants.LogDomain.DEFAULT : str2, (i & 8) != 0 ? C4Constants.LogDomain.DEFAULT : str3);
    }
}
