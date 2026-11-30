package com.disney.wdpro.tangram_ui.tabGroup;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/CalendarCustomerData;", "", "_relatedItemId", "", "", "<init>", "(Ljava/util/List;)V", "relatedItemId", "getRelatedItemId", "()Ljava/util/List;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class CalendarCustomerData {

    @SerializedName("relatedItemId")
    private final List<String> _relatedItemId;

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarCustomerData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CalendarCustomerData(List<String> list) {
        this._relatedItemId = list;
    }

    public /* synthetic */ CalendarCustomerData(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    private final List<String> component1() {
        return this._relatedItemId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarCustomerData copy$default(CalendarCustomerData calendarCustomerData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = calendarCustomerData._relatedItemId;
        }
        return calendarCustomerData.copy(list);
    }

    public final CalendarCustomerData copy(List<String> _relatedItemId) {
        return new CalendarCustomerData(_relatedItemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CalendarCustomerData) && Intrinsics.areEqual(this._relatedItemId, ((CalendarCustomerData) other)._relatedItemId);
    }

    public final List<String> getRelatedItemId() {
        List<String> list = this._relatedItemId;
        return list == null ? new ArrayList() : list;
    }

    public int hashCode() {
        List<String> list = this._relatedItemId;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "CalendarCustomerData(_relatedItemId=" + this._relatedItemId + ")";
    }
}
