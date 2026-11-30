package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/OrderProductItemPoiDatas;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "timeslot", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/util/Date;)V", "getPoiCode", "()Ljava/lang/String;", "getTimeslot", "()Ljava/util/Date;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderProductItemPoiDatas {
    public static final int $stable = 8;
    private final String poiCode;
    private final Date timeslot;

    public OrderProductItemPoiDatas(String str, Date date) {
        Intrinsics.checkNotNullParameter(str, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        this.poiCode = str;
        this.timeslot = date;
    }

    public static /* synthetic */ OrderProductItemPoiDatas copy$default(OrderProductItemPoiDatas orderProductItemPoiDatas, String str, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderProductItemPoiDatas.poiCode;
        }
        if ((i & 2) != 0) {
            date = orderProductItemPoiDatas.timeslot;
        }
        return orderProductItemPoiDatas.copy(str, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getTimeslot() {
        return this.timeslot;
    }

    public final OrderProductItemPoiDatas copy(String poiCode, Date timeslot) {
        Intrinsics.checkNotNullParameter(poiCode, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        return new OrderProductItemPoiDatas(poiCode, timeslot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProductItemPoiDatas)) {
            return false;
        }
        OrderProductItemPoiDatas orderProductItemPoiDatas = (OrderProductItemPoiDatas) other;
        return Intrinsics.areEqual(this.poiCode, orderProductItemPoiDatas.poiCode) && Intrinsics.areEqual(this.timeslot, orderProductItemPoiDatas.timeslot);
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final Date getTimeslot() {
        return this.timeslot;
    }

    public int hashCode() {
        int iHashCode = this.poiCode.hashCode() * 31;
        Date date = this.timeslot;
        return iHashCode + (date == null ? 0 : date.hashCode());
    }

    public String toString() {
        return "OrderProductItemPoiDatas(poiCode=" + this.poiCode + ", timeslot=" + this.timeslot + ")";
    }
}
