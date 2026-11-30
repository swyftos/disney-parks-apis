package com.disney.commerce.hkdlcommercelib.features.linktable;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/linktable/RouteToScannerRegexData;", C4Constants.LogDomain.DEFAULT, "scannerRegex", C4Constants.LogDomain.DEFAULT, "manualInputRegex", "poiLocationConfigUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScannerRegex", "()Ljava/lang/String;", "getManualInputRegex", "getPoiLocationConfigUrl", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RouteToScannerRegexData {
    public static final int $stable = 0;
    private final String manualInputRegex;
    private final String poiLocationConfigUrl;
    private final String scannerRegex;

    public RouteToScannerRegexData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RouteToScannerRegexData copy$default(RouteToScannerRegexData routeToScannerRegexData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = routeToScannerRegexData.scannerRegex;
        }
        if ((i & 2) != 0) {
            str2 = routeToScannerRegexData.manualInputRegex;
        }
        if ((i & 4) != 0) {
            str3 = routeToScannerRegexData.poiLocationConfigUrl;
        }
        return routeToScannerRegexData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannerRegex() {
        return this.scannerRegex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getManualInputRegex() {
        return this.manualInputRegex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPoiLocationConfigUrl() {
        return this.poiLocationConfigUrl;
    }

    public final RouteToScannerRegexData copy(String scannerRegex, String manualInputRegex, String poiLocationConfigUrl) {
        Intrinsics.checkNotNullParameter(scannerRegex, "scannerRegex");
        Intrinsics.checkNotNullParameter(manualInputRegex, "manualInputRegex");
        Intrinsics.checkNotNullParameter(poiLocationConfigUrl, "poiLocationConfigUrl");
        return new RouteToScannerRegexData(scannerRegex, manualInputRegex, poiLocationConfigUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteToScannerRegexData)) {
            return false;
        }
        RouteToScannerRegexData routeToScannerRegexData = (RouteToScannerRegexData) other;
        return Intrinsics.areEqual(this.scannerRegex, routeToScannerRegexData.scannerRegex) && Intrinsics.areEqual(this.manualInputRegex, routeToScannerRegexData.manualInputRegex) && Intrinsics.areEqual(this.poiLocationConfigUrl, routeToScannerRegexData.poiLocationConfigUrl);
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
        return (((this.scannerRegex.hashCode() * 31) + this.manualInputRegex.hashCode()) * 31) + this.poiLocationConfigUrl.hashCode();
    }

    public String toString() {
        return "RouteToScannerRegexData(scannerRegex=" + this.scannerRegex + ", manualInputRegex=" + this.manualInputRegex + ", poiLocationConfigUrl=" + this.poiLocationConfigUrl + ")";
    }

    public RouteToScannerRegexData(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "scannerRegex");
        Intrinsics.checkNotNullParameter(str2, "manualInputRegex");
        Intrinsics.checkNotNullParameter(str3, "poiLocationConfigUrl");
        this.scannerRegex = str;
        this.manualInputRegex = str2;
        this.poiLocationConfigUrl = str3;
    }

    public /* synthetic */ RouteToScannerRegexData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str2, (i & 4) != 0 ? C4Constants.LogDomain.DEFAULT : str3);
    }
}
