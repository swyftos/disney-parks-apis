package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationEntity;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "poiType", "imageUrl", "land", "facilityName", "duration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPoiType", "getImageUrl", "getLand", "getFacilityName", "getDuration", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PoiInformationEntity {
    public static final int $stable = 0;
    private final String duration;
    private final String facilityName;
    private final String id;
    private final String imageUrl;
    private final String land;
    private final String poiType;

    public PoiInformationEntity(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "poiType");
        Intrinsics.checkNotNullParameter(str3, "imageUrl");
        Intrinsics.checkNotNullParameter(str4, "land");
        Intrinsics.checkNotNullParameter(str5, "facilityName");
        this.id = str;
        this.poiType = str2;
        this.imageUrl = str3;
        this.land = str4;
        this.facilityName = str5;
        this.duration = str6;
    }

    public static /* synthetic */ PoiInformationEntity copy$default(PoiInformationEntity poiInformationEntity, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = poiInformationEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = poiInformationEntity.poiType;
        }
        if ((i & 4) != 0) {
            str3 = poiInformationEntity.imageUrl;
        }
        if ((i & 8) != 0) {
            str4 = poiInformationEntity.land;
        }
        if ((i & 16) != 0) {
            str5 = poiInformationEntity.facilityName;
        }
        if ((i & 32) != 0) {
            str6 = poiInformationEntity.duration;
        }
        String str7 = str5;
        String str8 = str6;
        return poiInformationEntity.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPoiType() {
        return this.poiType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLand() {
        return this.land;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    public final PoiInformationEntity copy(String id, String poiType, String imageUrl, String land, String facilityName, String duration) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(poiType, "poiType");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(land, "land");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        return new PoiInformationEntity(id, poiType, imageUrl, land, facilityName, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiInformationEntity)) {
            return false;
        }
        PoiInformationEntity poiInformationEntity = (PoiInformationEntity) other;
        return Intrinsics.areEqual(this.id, poiInformationEntity.id) && Intrinsics.areEqual(this.poiType, poiInformationEntity.poiType) && Intrinsics.areEqual(this.imageUrl, poiInformationEntity.imageUrl) && Intrinsics.areEqual(this.land, poiInformationEntity.land) && Intrinsics.areEqual(this.facilityName, poiInformationEntity.facilityName) && Intrinsics.areEqual(this.duration, poiInformationEntity.duration);
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getFacilityName() {
        return this.facilityName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLand() {
        return this.land;
    }

    public final String getPoiType() {
        return this.poiType;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.poiType.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.land.hashCode()) * 31) + this.facilityName.hashCode()) * 31;
        String str = this.duration;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PoiInformationEntity(id=" + this.id + ", poiType=" + this.poiType + ", imageUrl=" + this.imageUrl + ", land=" + this.land + ", facilityName=" + this.facilityName + ", duration=" + this.duration + ")";
    }
}
