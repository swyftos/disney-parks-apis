package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facilityui.activities.DCSMapType;
import com.disney.wdpro.facilityui.activities.DetailMapType;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003Jy\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/DetailMapViewModelParam;", "Ljava/io/Serializable;", "facilityId", "", "poiFacilityId", "mapLink", "productTypeId", "productPackageId", "mapType", "Lcom/disney/wdpro/facilityui/activities/DetailMapType;", "dcsMapType", "Lcom/disney/wdpro/facilityui/activities/DCSMapType;", "finderDetailModel", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;", "facilityList", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facilityui/activities/DetailMapType;Lcom/disney/wdpro/facilityui/activities/DCSMapType;Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;Ljava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "getPoiFacilityId", "getMapLink", "getProductTypeId", "getProductPackageId", "getMapType", "()Lcom/disney/wdpro/facilityui/activities/DetailMapType;", "getDcsMapType", "()Lcom/disney/wdpro/facilityui/activities/DCSMapType;", "getFinderDetailModel", "()Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailModel;", "getFacilityList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DetailMapViewModelParam implements Serializable {
    private final DCSMapType dcsMapType;
    private final String facilityId;
    private final List<FinderItem> facilityList;
    private final FinderDetailModel finderDetailModel;
    private final String mapLink;
    private final DetailMapType mapType;
    private final String poiFacilityId;
    private final String productPackageId;
    private final String productTypeId;

    /* JADX WARN: Multi-variable type inference failed */
    public DetailMapViewModelParam(String str, String str2, String str3, String str4, String str5, DetailMapType mapType, DCSMapType dCSMapType, FinderDetailModel finderDetailModel, List<? extends FinderItem> list) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.facilityId = str;
        this.poiFacilityId = str2;
        this.mapLink = str3;
        this.productTypeId = str4;
        this.productPackageId = str5;
        this.mapType = mapType;
        this.dcsMapType = dCSMapType;
        this.finderDetailModel = finderDetailModel;
        this.facilityList = list;
    }

    public /* synthetic */ DetailMapViewModelParam(String str, String str2, String str3, String str4, String str5, DetailMapType detailMapType, DCSMapType dCSMapType, FinderDetailModel finderDetailModel, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, detailMapType, (i & 64) != 0 ? null : dCSMapType, (i & 128) != 0 ? null : finderDetailModel, (i & 256) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailMapViewModelParam copy$default(DetailMapViewModelParam detailMapViewModelParam, String str, String str2, String str3, String str4, String str5, DetailMapType detailMapType, DCSMapType dCSMapType, FinderDetailModel finderDetailModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = detailMapViewModelParam.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = detailMapViewModelParam.poiFacilityId;
        }
        if ((i & 4) != 0) {
            str3 = detailMapViewModelParam.mapLink;
        }
        if ((i & 8) != 0) {
            str4 = detailMapViewModelParam.productTypeId;
        }
        if ((i & 16) != 0) {
            str5 = detailMapViewModelParam.productPackageId;
        }
        if ((i & 32) != 0) {
            detailMapType = detailMapViewModelParam.mapType;
        }
        if ((i & 64) != 0) {
            dCSMapType = detailMapViewModelParam.dcsMapType;
        }
        if ((i & 128) != 0) {
            finderDetailModel = detailMapViewModelParam.finderDetailModel;
        }
        if ((i & 256) != 0) {
            list = detailMapViewModelParam.facilityList;
        }
        FinderDetailModel finderDetailModel2 = finderDetailModel;
        List list2 = list;
        DetailMapType detailMapType2 = detailMapType;
        DCSMapType dCSMapType2 = dCSMapType;
        String str6 = str5;
        String str7 = str3;
        return detailMapViewModelParam.copy(str, str2, str7, str4, str6, detailMapType2, dCSMapType2, finderDetailModel2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPoiFacilityId() {
        return this.poiFacilityId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMapLink() {
        return this.mapLink;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductTypeId() {
        return this.productTypeId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductPackageId() {
        return this.productPackageId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DetailMapType getMapType() {
        return this.mapType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DCSMapType getDcsMapType() {
        return this.dcsMapType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FinderDetailModel getFinderDetailModel() {
        return this.finderDetailModel;
    }

    public final List<FinderItem> component9() {
        return this.facilityList;
    }

    public final DetailMapViewModelParam copy(String facilityId, String poiFacilityId, String mapLink, String productTypeId, String productPackageId, DetailMapType mapType, DCSMapType dcsMapType, FinderDetailModel finderDetailModel, List<? extends FinderItem> facilityList) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        return new DetailMapViewModelParam(facilityId, poiFacilityId, mapLink, productTypeId, productPackageId, mapType, dcsMapType, finderDetailModel, facilityList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailMapViewModelParam)) {
            return false;
        }
        DetailMapViewModelParam detailMapViewModelParam = (DetailMapViewModelParam) other;
        return Intrinsics.areEqual(this.facilityId, detailMapViewModelParam.facilityId) && Intrinsics.areEqual(this.poiFacilityId, detailMapViewModelParam.poiFacilityId) && Intrinsics.areEqual(this.mapLink, detailMapViewModelParam.mapLink) && Intrinsics.areEqual(this.productTypeId, detailMapViewModelParam.productTypeId) && Intrinsics.areEqual(this.productPackageId, detailMapViewModelParam.productPackageId) && this.mapType == detailMapViewModelParam.mapType && this.dcsMapType == detailMapViewModelParam.dcsMapType && Intrinsics.areEqual(this.finderDetailModel, detailMapViewModelParam.finderDetailModel) && Intrinsics.areEqual(this.facilityList, detailMapViewModelParam.facilityList);
    }

    public final DCSMapType getDcsMapType() {
        return this.dcsMapType;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final List<FinderItem> getFacilityList() {
        return this.facilityList;
    }

    public final FinderDetailModel getFinderDetailModel() {
        return this.finderDetailModel;
    }

    public final String getMapLink() {
        return this.mapLink;
    }

    public final DetailMapType getMapType() {
        return this.mapType;
    }

    public final String getPoiFacilityId() {
        return this.poiFacilityId;
    }

    public final String getProductPackageId() {
        return this.productPackageId;
    }

    public final String getProductTypeId() {
        return this.productTypeId;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiFacilityId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mapLink;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productTypeId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.productPackageId;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.mapType.hashCode()) * 31;
        DCSMapType dCSMapType = this.dcsMapType;
        int iHashCode6 = (iHashCode5 + (dCSMapType == null ? 0 : dCSMapType.hashCode())) * 31;
        FinderDetailModel finderDetailModel = this.finderDetailModel;
        int iHashCode7 = (iHashCode6 + (finderDetailModel == null ? 0 : finderDetailModel.hashCode())) * 31;
        List<FinderItem> list = this.facilityList;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DetailMapViewModelParam(facilityId=" + this.facilityId + ", poiFacilityId=" + this.poiFacilityId + ", mapLink=" + this.mapLink + ", productTypeId=" + this.productTypeId + ", productPackageId=" + this.productPackageId + ", mapType=" + this.mapType + ", dcsMapType=" + this.dcsMapType + ", finderDetailModel=" + this.finderDetailModel + ", facilityList=" + this.facilityList + ")";
    }
}
