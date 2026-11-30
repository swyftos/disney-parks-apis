package com.disney.wdpro.tangram_ui.tabGroup;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/NotificationCustomerData;", "", "_timeInterval", "", "<init>", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "timeInterval", "getTimeInterval", "()I", "component1", "()Ljava/lang/Integer;", UIProperty.action_type_copy, "(Ljava/lang/Integer;)Lcom/disney/wdpro/tangram_ui/tabGroup/NotificationCustomerData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class NotificationCustomerData {

    @SerializedName("timeInterval")
    private final Integer _timeInterval;

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationCustomerData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public NotificationCustomerData(Integer num) {
        this._timeInterval = num;
    }

    public /* synthetic */ NotificationCustomerData(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Integer get_timeInterval() {
        return this._timeInterval;
    }

    public static /* synthetic */ NotificationCustomerData copy$default(NotificationCustomerData notificationCustomerData, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = notificationCustomerData._timeInterval;
        }
        return notificationCustomerData.copy(num);
    }

    public final NotificationCustomerData copy(Integer _timeInterval) {
        return new NotificationCustomerData(_timeInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NotificationCustomerData) && Intrinsics.areEqual(this._timeInterval, ((NotificationCustomerData) other)._timeInterval);
    }

    public final int getTimeInterval() {
        Integer num = this._timeInterval;
        if (num != null) {
            return num.intValue() * 1000;
        }
        return 3000;
    }

    public int hashCode() {
        Integer num = this._timeInterval;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        return "NotificationCustomerData(_timeInterval=" + this._timeInterval + ")";
    }
}
