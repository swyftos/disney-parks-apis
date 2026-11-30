package com.disney.hkdlfulfillment.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.squareup.moshi.d;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ>\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductItemPoiDatas;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, MethodChannelParams.FACILITY_ID, "Ljava/util/Date;", "timeslotFrom", "timeslotUntil", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)Lcom/disney/hkdlfulfillment/data/model/FulfillmentOrderProductItemPoiDatas;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPoiCode", "b", "c", "Ljava/util/Date;", "()Ljava/util/Date;", "d", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FulfillmentOrderProductItemPoiDatas {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String poiCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String facilityId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Date timeslotFrom;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Date timeslotUntil;

    public FulfillmentOrderProductItemPoiDatas(@d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) String str, @d(name = MethodChannelParams.FACILITY_ID) String str2, @d(name = "timeslotFrom") Date date, @d(name = "timeslotUntil") Date date2) {
        Intrinsics.checkNotNullParameter(str, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        this.poiCode = str;
        this.facilityId = str2;
        this.timeslotFrom = date;
        this.timeslotUntil = date2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getTimeslotFrom() {
        return this.timeslotFrom;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Date getTimeslotUntil() {
        return this.timeslotUntil;
    }

    public final FulfillmentOrderProductItemPoiDatas copy(@d(name = RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE) String poiCode, @d(name = MethodChannelParams.FACILITY_ID) String facilityId, @d(name = "timeslotFrom") Date timeslotFrom, @d(name = "timeslotUntil") Date timeslotUntil) {
        Intrinsics.checkNotNullParameter(poiCode, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        return new FulfillmentOrderProductItemPoiDatas(poiCode, facilityId, timeslotFrom, timeslotUntil);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FulfillmentOrderProductItemPoiDatas)) {
            return false;
        }
        FulfillmentOrderProductItemPoiDatas fulfillmentOrderProductItemPoiDatas = (FulfillmentOrderProductItemPoiDatas) other;
        return Intrinsics.areEqual(this.poiCode, fulfillmentOrderProductItemPoiDatas.poiCode) && Intrinsics.areEqual(this.facilityId, fulfillmentOrderProductItemPoiDatas.facilityId) && Intrinsics.areEqual(this.timeslotFrom, fulfillmentOrderProductItemPoiDatas.timeslotFrom) && Intrinsics.areEqual(this.timeslotUntil, fulfillmentOrderProductItemPoiDatas.timeslotUntil);
    }

    public int hashCode() {
        int iHashCode = this.poiCode.hashCode() * 31;
        String str = this.facilityId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.timeslotFrom;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.timeslotUntil;
        return iHashCode3 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "FulfillmentOrderProductItemPoiDatas(poiCode=" + this.poiCode + ", facilityId=" + this.facilityId + ", timeslotFrom=" + this.timeslotFrom + ", timeslotUntil=" + this.timeslotUntil + ")";
    }
}
