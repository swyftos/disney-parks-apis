package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BE\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003JP\u0010(\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\u0007HÖ\u0001J\t\u0010/\u001a\u00020\u000bHÖ\u0001R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 ¨\u00060"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/UniQrcodeListResponse;", "Lcom/disney/wdpro/myplanrevamp/model/BaseResponse;", "Ljava/io/Serializable;", "generatedItems", "", "Lcom/disney/wdpro/myplanrevamp/model/UniQrcodeGeneratedItemBean;", "refreshTTL", "", "currentTime", "", "iconContent", "", "defaultIconContent", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getGeneratedItems", "()Ljava/util/List;", "setGeneratedItems", "(Ljava/util/List;)V", "getRefreshTTL", "()Ljava/lang/Integer;", "setRefreshTTL", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCurrentTime", "()Ljava/lang/Long;", "setCurrentTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getIconContent", "()Ljava/lang/String;", "setIconContent", "(Ljava/lang/String;)V", "getDefaultIconContent", "setDefaultIconContent", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/myplanrevamp/model/UniQrcodeListResponse;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UniQrcodeListResponse extends BaseResponse implements Serializable {
    private Long currentTime;
    private String defaultIconContent;
    private List<UniQrcodeGeneratedItemBean> generatedItems;
    private String iconContent;
    private Integer refreshTTL;

    public UniQrcodeListResponse(List<UniQrcodeGeneratedItemBean> list, Integer num, Long l, String str, String str2) {
        super(null, null, 3, null);
        this.generatedItems = list;
        this.refreshTTL = num;
        this.currentTime = l;
        this.iconContent = str;
        this.defaultIconContent = str2;
    }

    public /* synthetic */ UniQrcodeListResponse(List list, Integer num, Long l, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, num, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UniQrcodeListResponse copy$default(UniQrcodeListResponse uniQrcodeListResponse, List list, Integer num, Long l, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = uniQrcodeListResponse.generatedItems;
        }
        if ((i & 2) != 0) {
            num = uniQrcodeListResponse.refreshTTL;
        }
        if ((i & 4) != 0) {
            l = uniQrcodeListResponse.currentTime;
        }
        if ((i & 8) != 0) {
            str = uniQrcodeListResponse.iconContent;
        }
        if ((i & 16) != 0) {
            str2 = uniQrcodeListResponse.defaultIconContent;
        }
        String str3 = str2;
        Long l2 = l;
        return uniQrcodeListResponse.copy(list, num, l2, str, str3);
    }

    public final List<UniQrcodeGeneratedItemBean> component1() {
        return this.generatedItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRefreshTTL() {
        return this.refreshTTL;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCurrentTime() {
        return this.currentTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconContent() {
        return this.iconContent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDefaultIconContent() {
        return this.defaultIconContent;
    }

    public final UniQrcodeListResponse copy(List<UniQrcodeGeneratedItemBean> generatedItems, Integer refreshTTL, Long currentTime, String iconContent, String defaultIconContent) {
        return new UniQrcodeListResponse(generatedItems, refreshTTL, currentTime, iconContent, defaultIconContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniQrcodeListResponse)) {
            return false;
        }
        UniQrcodeListResponse uniQrcodeListResponse = (UniQrcodeListResponse) other;
        return Intrinsics.areEqual(this.generatedItems, uniQrcodeListResponse.generatedItems) && Intrinsics.areEqual(this.refreshTTL, uniQrcodeListResponse.refreshTTL) && Intrinsics.areEqual(this.currentTime, uniQrcodeListResponse.currentTime) && Intrinsics.areEqual(this.iconContent, uniQrcodeListResponse.iconContent) && Intrinsics.areEqual(this.defaultIconContent, uniQrcodeListResponse.defaultIconContent);
    }

    public final Long getCurrentTime() {
        return this.currentTime;
    }

    public final String getDefaultIconContent() {
        return this.defaultIconContent;
    }

    public final List<UniQrcodeGeneratedItemBean> getGeneratedItems() {
        return this.generatedItems;
    }

    public final String getIconContent() {
        return this.iconContent;
    }

    public final Integer getRefreshTTL() {
        return this.refreshTTL;
    }

    public int hashCode() {
        List<UniQrcodeGeneratedItemBean> list = this.generatedItems;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.refreshTTL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.currentTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.iconContent;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.defaultIconContent;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCurrentTime(Long l) {
        this.currentTime = l;
    }

    public final void setDefaultIconContent(String str) {
        this.defaultIconContent = str;
    }

    public final void setGeneratedItems(List<UniQrcodeGeneratedItemBean> list) {
        this.generatedItems = list;
    }

    public final void setIconContent(String str) {
        this.iconContent = str;
    }

    public final void setRefreshTTL(Integer num) {
        this.refreshTTL = num;
    }

    public String toString() {
        return "UniQrcodeListResponse(generatedItems=" + this.generatedItems + ", refreshTTL=" + this.refreshTTL + ", currentTime=" + this.currentTime + ", iconContent=" + this.iconContent + ", defaultIconContent=" + this.defaultIconContent + ")";
    }
}
