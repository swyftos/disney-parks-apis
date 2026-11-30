package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketCreateProductDetailData;", C4Constants.LogDomain.DEFAULT, "eventId", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "selectedItems", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketCreateSelectedItemData;", "selectedItemOptions", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketCreateSelectedItemOptionData;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getEventId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPoiCode", "()Ljava/lang/String;", "getSelectedItems", "()Ljava/util/List;", "getSelectedItemOptions", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketCreateProductDetailData;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketCreateProductDetailData {
    public static final int $stable = 8;
    private final Integer eventId;
    private final String poiCode;
    private final List<BasketCreateSelectedItemOptionData> selectedItemOptions;
    private final List<BasketCreateSelectedItemData> selectedItems;

    public BasketCreateProductDetailData() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasketCreateProductDetailData copy$default(BasketCreateProductDetailData basketCreateProductDetailData, Integer num, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = basketCreateProductDetailData.eventId;
        }
        if ((i & 2) != 0) {
            str = basketCreateProductDetailData.poiCode;
        }
        if ((i & 4) != 0) {
            list = basketCreateProductDetailData.selectedItems;
        }
        if ((i & 8) != 0) {
            list2 = basketCreateProductDetailData.selectedItemOptions;
        }
        return basketCreateProductDetailData.copy(num, str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<BasketCreateSelectedItemData> component3() {
        return this.selectedItems;
    }

    public final List<BasketCreateSelectedItemOptionData> component4() {
        return this.selectedItemOptions;
    }

    public final BasketCreateProductDetailData copy(Integer eventId, String poiCode, List<BasketCreateSelectedItemData> selectedItems, List<BasketCreateSelectedItemOptionData> selectedItemOptions) {
        return new BasketCreateProductDetailData(eventId, poiCode, selectedItems, selectedItemOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketCreateProductDetailData)) {
            return false;
        }
        BasketCreateProductDetailData basketCreateProductDetailData = (BasketCreateProductDetailData) other;
        return Intrinsics.areEqual(this.eventId, basketCreateProductDetailData.eventId) && Intrinsics.areEqual(this.poiCode, basketCreateProductDetailData.poiCode) && Intrinsics.areEqual(this.selectedItems, basketCreateProductDetailData.selectedItems) && Intrinsics.areEqual(this.selectedItemOptions, basketCreateProductDetailData.selectedItemOptions);
    }

    public final Integer getEventId() {
        return this.eventId;
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final List<BasketCreateSelectedItemOptionData> getSelectedItemOptions() {
        return this.selectedItemOptions;
    }

    public final List<BasketCreateSelectedItemData> getSelectedItems() {
        return this.selectedItems;
    }

    public int hashCode() {
        Integer num = this.eventId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.poiCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<BasketCreateSelectedItemData> list = this.selectedItems;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<BasketCreateSelectedItemOptionData> list2 = this.selectedItemOptions;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "BasketCreateProductDetailData(eventId=" + this.eventId + ", poiCode=" + this.poiCode + ", selectedItems=" + this.selectedItems + ", selectedItemOptions=" + this.selectedItemOptions + ")";
    }

    public BasketCreateProductDetailData(Integer num, String str, List<BasketCreateSelectedItemData> list, List<BasketCreateSelectedItemOptionData> list2) {
        this.eventId = num;
        this.poiCode = str;
        this.selectedItems = list;
        this.selectedItemOptions = list2;
    }

    public /* synthetic */ BasketCreateProductDetailData(Integer num, String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2);
    }
}
