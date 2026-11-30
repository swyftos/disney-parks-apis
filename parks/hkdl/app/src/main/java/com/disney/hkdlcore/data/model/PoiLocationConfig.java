package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jª\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u00069"}, d2 = {"Lcom/disney/hkdlcore/data/model/PoiLocationConfig;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "poiType", "name", "description", MethodChannelParams.FACILITY_ID, "salesConfig", "Lcom/disney/hkdlcore/data/model/SalesConfig;", "markDeleted", C4Constants.LogDomain.DEFAULT, "createdBy", "createdDatetime", "modifiedBy", "modifiedDatetime", "paymentProfileId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/SalesConfig;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPoiCode", "getPoiType", "getName", "getDescription", "getFacilityId", "getSalesConfig", "()Lcom/disney/hkdlcore/data/model/SalesConfig;", "getMarkDeleted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCreatedBy", "getCreatedDatetime", "getModifiedBy", "getModifiedDatetime", "getPaymentProfileId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlcore/data/model/SalesConfig;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/hkdlcore/data/model/PoiLocationConfig;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PoiLocationConfig {
    public static final int $stable = 8;
    private final String createdBy;
    private final String createdDatetime;
    private final String description;
    private final String facilityId;
    private final String id;
    private final Boolean markDeleted;
    private final String modifiedBy;
    private final String modifiedDatetime;
    private final String name;
    private final String paymentProfileId;
    private final String poiCode;
    private final String poiType;
    private final SalesConfig salesConfig;

    public PoiLocationConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ PoiLocationConfig copy$default(PoiLocationConfig poiLocationConfig, String str, String str2, String str3, String str4, String str5, String str6, SalesConfig salesConfig, Boolean bool, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = poiLocationConfig.id;
        }
        return poiLocationConfig.copy(str, (i & 2) != 0 ? poiLocationConfig.poiCode : str2, (i & 4) != 0 ? poiLocationConfig.poiType : str3, (i & 8) != 0 ? poiLocationConfig.name : str4, (i & 16) != 0 ? poiLocationConfig.description : str5, (i & 32) != 0 ? poiLocationConfig.facilityId : str6, (i & 64) != 0 ? poiLocationConfig.salesConfig : salesConfig, (i & 128) != 0 ? poiLocationConfig.markDeleted : bool, (i & 256) != 0 ? poiLocationConfig.createdBy : str7, (i & 512) != 0 ? poiLocationConfig.createdDatetime : str8, (i & 1024) != 0 ? poiLocationConfig.modifiedBy : str9, (i & 2048) != 0 ? poiLocationConfig.modifiedDatetime : str10, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? poiLocationConfig.paymentProfileId : str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCreatedDatetime() {
        return this.createdDatetime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getModifiedBy() {
        return this.modifiedBy;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getModifiedDatetime() {
        return this.modifiedDatetime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPaymentProfileId() {
        return this.paymentProfileId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPoiType() {
        return this.poiType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SalesConfig getSalesConfig() {
        return this.salesConfig;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getMarkDeleted() {
        return this.markDeleted;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCreatedBy() {
        return this.createdBy;
    }

    public final PoiLocationConfig copy(String id, String poiCode, String poiType, String name, String description, String facilityId, SalesConfig salesConfig, Boolean markDeleted, String createdBy, String createdDatetime, String modifiedBy, String modifiedDatetime, String paymentProfileId) {
        return new PoiLocationConfig(id, poiCode, poiType, name, description, facilityId, salesConfig, markDeleted, createdBy, createdDatetime, modifiedBy, modifiedDatetime, paymentProfileId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiLocationConfig)) {
            return false;
        }
        PoiLocationConfig poiLocationConfig = (PoiLocationConfig) other;
        return Intrinsics.areEqual(this.id, poiLocationConfig.id) && Intrinsics.areEqual(this.poiCode, poiLocationConfig.poiCode) && Intrinsics.areEqual(this.poiType, poiLocationConfig.poiType) && Intrinsics.areEqual(this.name, poiLocationConfig.name) && Intrinsics.areEqual(this.description, poiLocationConfig.description) && Intrinsics.areEqual(this.facilityId, poiLocationConfig.facilityId) && Intrinsics.areEqual(this.salesConfig, poiLocationConfig.salesConfig) && Intrinsics.areEqual(this.markDeleted, poiLocationConfig.markDeleted) && Intrinsics.areEqual(this.createdBy, poiLocationConfig.createdBy) && Intrinsics.areEqual(this.createdDatetime, poiLocationConfig.createdDatetime) && Intrinsics.areEqual(this.modifiedBy, poiLocationConfig.modifiedBy) && Intrinsics.areEqual(this.modifiedDatetime, poiLocationConfig.modifiedDatetime) && Intrinsics.areEqual(this.paymentProfileId, poiLocationConfig.paymentProfileId);
    }

    public final String getCreatedBy() {
        return this.createdBy;
    }

    public final String getCreatedDatetime() {
        return this.createdDatetime;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getId() {
        return this.id;
    }

    public final Boolean getMarkDeleted() {
        return this.markDeleted;
    }

    public final String getModifiedBy() {
        return this.modifiedBy;
    }

    public final String getModifiedDatetime() {
        return this.modifiedDatetime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaymentProfileId() {
        return this.paymentProfileId;
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final String getPoiType() {
        return this.poiType;
    }

    public final SalesConfig getSalesConfig() {
        return this.salesConfig;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.facilityId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SalesConfig salesConfig = this.salesConfig;
        int iHashCode7 = (iHashCode6 + (salesConfig == null ? 0 : salesConfig.hashCode())) * 31;
        Boolean bool = this.markDeleted;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.createdBy;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.createdDatetime;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.modifiedBy;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.modifiedDatetime;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.paymentProfileId;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "PoiLocationConfig(id=" + this.id + ", poiCode=" + this.poiCode + ", poiType=" + this.poiType + ", name=" + this.name + ", description=" + this.description + ", facilityId=" + this.facilityId + ", salesConfig=" + this.salesConfig + ", markDeleted=" + this.markDeleted + ", createdBy=" + this.createdBy + ", createdDatetime=" + this.createdDatetime + ", modifiedBy=" + this.modifiedBy + ", modifiedDatetime=" + this.modifiedDatetime + ", paymentProfileId=" + this.paymentProfileId + ")";
    }

    public PoiLocationConfig(String str, String str2, String str3, String str4, String str5, String str6, SalesConfig salesConfig, Boolean bool, String str7, String str8, String str9, String str10, String str11) {
        this.id = str;
        this.poiCode = str2;
        this.poiType = str3;
        this.name = str4;
        this.description = str5;
        this.facilityId = str6;
        this.salesConfig = salesConfig;
        this.markDeleted = bool;
        this.createdBy = str7;
        this.createdDatetime = str8;
        this.modifiedBy = str9;
        this.modifiedDatetime = str10;
        this.paymentProfileId = str11;
    }

    public /* synthetic */ PoiLocationConfig(String str, String str2, String str3, String str4, String str5, String str6, SalesConfig salesConfig, Boolean bool, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : salesConfig, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? null : str11);
    }
}
