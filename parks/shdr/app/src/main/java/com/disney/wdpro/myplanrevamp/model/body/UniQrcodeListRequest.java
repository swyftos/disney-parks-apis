package com.disney.wdpro.myplanrevamp.model.body;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/body/UniQrcodeListRequest;", "Ljava/io/Serializable;", "domainCode", "", "domainBusiness", "businessIds", "", "iconCode", "iconContentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getDomainCode", "()Ljava/lang/String;", "setDomainCode", "(Ljava/lang/String;)V", "getDomainBusiness", "setDomainBusiness", "getBusinessIds", "()Ljava/util/List;", "setBusinessIds", "(Ljava/util/List;)V", "getIconCode", "setIconCode", "getIconContentType", "setIconContentType", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UniQrcodeListRequest implements Serializable {
    private List<String> businessIds;
    private String domainBusiness;
    private String domainCode;
    private String iconCode;
    private String iconContentType;

    public UniQrcodeListRequest(String domainCode, String domainBusiness, List<String> businessIds, String str, String iconContentType) {
        Intrinsics.checkNotNullParameter(domainCode, "domainCode");
        Intrinsics.checkNotNullParameter(domainBusiness, "domainBusiness");
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        Intrinsics.checkNotNullParameter(iconContentType, "iconContentType");
        this.domainCode = domainCode;
        this.domainBusiness = domainBusiness;
        this.businessIds = businessIds;
        this.iconCode = str;
        this.iconContentType = iconContentType;
    }

    public /* synthetic */ UniQrcodeListRequest(String str, String str2, List list, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "URL" : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UniQrcodeListRequest copy$default(UniQrcodeListRequest uniQrcodeListRequest, String str, String str2, List list, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uniQrcodeListRequest.domainCode;
        }
        if ((i & 2) != 0) {
            str2 = uniQrcodeListRequest.domainBusiness;
        }
        if ((i & 4) != 0) {
            list = uniQrcodeListRequest.businessIds;
        }
        if ((i & 8) != 0) {
            str3 = uniQrcodeListRequest.iconCode;
        }
        if ((i & 16) != 0) {
            str4 = uniQrcodeListRequest.iconContentType;
        }
        String str5 = str4;
        List list2 = list;
        return uniQrcodeListRequest.copy(str, str2, list2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDomainCode() {
        return this.domainCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDomainBusiness() {
        return this.domainBusiness;
    }

    public final List<String> component3() {
        return this.businessIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconCode() {
        return this.iconCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconContentType() {
        return this.iconContentType;
    }

    public final UniQrcodeListRequest copy(String domainCode, String domainBusiness, List<String> businessIds, String iconCode, String iconContentType) {
        Intrinsics.checkNotNullParameter(domainCode, "domainCode");
        Intrinsics.checkNotNullParameter(domainBusiness, "domainBusiness");
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        Intrinsics.checkNotNullParameter(iconContentType, "iconContentType");
        return new UniQrcodeListRequest(domainCode, domainBusiness, businessIds, iconCode, iconContentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniQrcodeListRequest)) {
            return false;
        }
        UniQrcodeListRequest uniQrcodeListRequest = (UniQrcodeListRequest) other;
        return Intrinsics.areEqual(this.domainCode, uniQrcodeListRequest.domainCode) && Intrinsics.areEqual(this.domainBusiness, uniQrcodeListRequest.domainBusiness) && Intrinsics.areEqual(this.businessIds, uniQrcodeListRequest.businessIds) && Intrinsics.areEqual(this.iconCode, uniQrcodeListRequest.iconCode) && Intrinsics.areEqual(this.iconContentType, uniQrcodeListRequest.iconContentType);
    }

    public final List<String> getBusinessIds() {
        return this.businessIds;
    }

    public final String getDomainBusiness() {
        return this.domainBusiness;
    }

    public final String getDomainCode() {
        return this.domainCode;
    }

    public final String getIconCode() {
        return this.iconCode;
    }

    public final String getIconContentType() {
        return this.iconContentType;
    }

    public int hashCode() {
        int iHashCode = ((((this.domainCode.hashCode() * 31) + this.domainBusiness.hashCode()) * 31) + this.businessIds.hashCode()) * 31;
        String str = this.iconCode;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.iconContentType.hashCode();
    }

    public final void setBusinessIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.businessIds = list;
    }

    public final void setDomainBusiness(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.domainBusiness = str;
    }

    public final void setDomainCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.domainCode = str;
    }

    public final void setIconCode(String str) {
        this.iconCode = str;
    }

    public final void setIconContentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconContentType = str;
    }

    public String toString() {
        return "UniQrcodeListRequest(domainCode=" + this.domainCode + ", domainBusiness=" + this.domainBusiness + ", businessIds=" + this.businessIds + ", iconCode=" + this.iconCode + ", iconContentType=" + this.iconContentType + ")";
    }
}
