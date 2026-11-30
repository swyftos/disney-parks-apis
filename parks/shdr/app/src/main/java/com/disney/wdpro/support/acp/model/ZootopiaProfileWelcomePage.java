package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ZootopiaProfileWelcomePage;", "Ljava/io/Serializable;", "videoUrl", "", "zootopiaPageVersion", "zootopiaVirtualSpaceVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVideoUrl", "()Ljava/lang/String;", "getZootopiaPageVersion", "getZootopiaVirtualSpaceVersion", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaProfileWelcomePage implements Serializable {

    @SerializedName("zootopiaWelcomePageVideoUrl")
    private final String videoUrl;
    private final String zootopiaPageVersion;
    private final String zootopiaVirtualSpaceVersion;

    public ZootopiaProfileWelcomePage(String str, String str2, String str3) {
        this.videoUrl = str;
        this.zootopiaPageVersion = str2;
        this.zootopiaVirtualSpaceVersion = str3;
    }

    public static /* synthetic */ ZootopiaProfileWelcomePage copy$default(ZootopiaProfileWelcomePage zootopiaProfileWelcomePage, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaProfileWelcomePage.videoUrl;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaProfileWelcomePage.zootopiaPageVersion;
        }
        if ((i & 4) != 0) {
            str3 = zootopiaProfileWelcomePage.zootopiaVirtualSpaceVersion;
        }
        return zootopiaProfileWelcomePage.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getZootopiaPageVersion() {
        return this.zootopiaPageVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getZootopiaVirtualSpaceVersion() {
        return this.zootopiaVirtualSpaceVersion;
    }

    public final ZootopiaProfileWelcomePage copy(String videoUrl, String zootopiaPageVersion, String zootopiaVirtualSpaceVersion) {
        return new ZootopiaProfileWelcomePage(videoUrl, zootopiaPageVersion, zootopiaVirtualSpaceVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaProfileWelcomePage)) {
            return false;
        }
        ZootopiaProfileWelcomePage zootopiaProfileWelcomePage = (ZootopiaProfileWelcomePage) other;
        return Intrinsics.areEqual(this.videoUrl, zootopiaProfileWelcomePage.videoUrl) && Intrinsics.areEqual(this.zootopiaPageVersion, zootopiaProfileWelcomePage.zootopiaPageVersion) && Intrinsics.areEqual(this.zootopiaVirtualSpaceVersion, zootopiaProfileWelcomePage.zootopiaVirtualSpaceVersion);
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final String getZootopiaPageVersion() {
        return this.zootopiaPageVersion;
    }

    public final String getZootopiaVirtualSpaceVersion() {
        return this.zootopiaVirtualSpaceVersion;
    }

    public int hashCode() {
        String str = this.videoUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.zootopiaPageVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zootopiaVirtualSpaceVersion;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ZootopiaProfileWelcomePage(videoUrl=" + this.videoUrl + ", zootopiaPageVersion=" + this.zootopiaPageVersion + ", zootopiaVirtualSpaceVersion=" + this.zootopiaVirtualSpaceVersion + ")";
    }
}
