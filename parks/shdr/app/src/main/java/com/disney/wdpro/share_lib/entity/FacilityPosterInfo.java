package com.disney.wdpro.share_lib.entity;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003JK\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u0015¨\u0006,"}, d2 = {"Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "Ljava/io/Serializable;", "facilityId", "", "posterUrl", "facilityName", "deepLinkQRCode", "tags", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "getPosterUrl", "getFacilityName", "getDeepLinkQRCode", "getTags", "()Ljava/util/List;", "linkQRCode", "getLinkQRCode", "setLinkQRCode", "(Ljava/lang/String;)V", "remoteStructureBean", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureBean;", "getRemoteStructureBean", "()Lcom/disney/wdpro/tangram/config/model/RemoteStructureBean;", "setRemoteStructureBean", "(Lcom/disney/wdpro/tangram/config/model/RemoteStructureBean;)V", "pageCategory", "getPageCategory", "setPageCategory", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacilityPosterInfo implements Serializable {
    private final String deepLinkQRCode;
    private final String facilityId;
    private final String facilityName;
    private String linkQRCode;
    private String pageCategory;
    private final String posterUrl;
    private RemoteStructureBean remoteStructureBean;
    private final List<String> tags;

    public FacilityPosterInfo(String str, String str2, String str3, String str4, List<String> list) {
        this.facilityId = str;
        this.posterUrl = str2;
        this.facilityName = str3;
        this.deepLinkQRCode = str4;
        this.tags = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityPosterInfo copy$default(FacilityPosterInfo facilityPosterInfo, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facilityPosterInfo.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = facilityPosterInfo.posterUrl;
        }
        if ((i & 4) != 0) {
            str3 = facilityPosterInfo.facilityName;
        }
        if ((i & 8) != 0) {
            str4 = facilityPosterInfo.deepLinkQRCode;
        }
        if ((i & 16) != 0) {
            list = facilityPosterInfo.tags;
        }
        List list2 = list;
        String str5 = str3;
        return facilityPosterInfo.copy(str, str2, str5, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPosterUrl() {
        return this.posterUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeepLinkQRCode() {
        return this.deepLinkQRCode;
    }

    public final List<String> component5() {
        return this.tags;
    }

    public final FacilityPosterInfo copy(String facilityId, String posterUrl, String facilityName, String deepLinkQRCode, List<String> tags) {
        return new FacilityPosterInfo(facilityId, posterUrl, facilityName, deepLinkQRCode, tags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityPosterInfo)) {
            return false;
        }
        FacilityPosterInfo facilityPosterInfo = (FacilityPosterInfo) other;
        return Intrinsics.areEqual(this.facilityId, facilityPosterInfo.facilityId) && Intrinsics.areEqual(this.posterUrl, facilityPosterInfo.posterUrl) && Intrinsics.areEqual(this.facilityName, facilityPosterInfo.facilityName) && Intrinsics.areEqual(this.deepLinkQRCode, facilityPosterInfo.deepLinkQRCode) && Intrinsics.areEqual(this.tags, facilityPosterInfo.tags);
    }

    public final String getDeepLinkQRCode() {
        return this.deepLinkQRCode;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getFacilityName() {
        return this.facilityName;
    }

    public final String getLinkQRCode() {
        return this.linkQRCode;
    }

    public final String getPageCategory() {
        return this.pageCategory;
    }

    public final String getPosterUrl() {
        return this.posterUrl;
    }

    public final RemoteStructureBean getRemoteStructureBean() {
        return this.remoteStructureBean;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.posterUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facilityName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deepLinkQRCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.tags;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final void setLinkQRCode(String str) {
        this.linkQRCode = str;
    }

    public final void setPageCategory(String str) {
        this.pageCategory = str;
    }

    public final void setRemoteStructureBean(RemoteStructureBean remoteStructureBean) {
        this.remoteStructureBean = remoteStructureBean;
    }

    public String toString() {
        return "FacilityPosterInfo(facilityId=" + this.facilityId + ", posterUrl=" + this.posterUrl + ", facilityName=" + this.facilityName + ", deepLinkQRCode=" + this.deepLinkQRCode + ", tags=" + this.tags + ")";
    }
}
