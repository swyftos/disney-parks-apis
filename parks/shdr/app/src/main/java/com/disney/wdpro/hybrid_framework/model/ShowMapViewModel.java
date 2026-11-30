package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/ShowMapViewModel;", "Ljava/io/Serializable;", "from", "", "data", "Lcom/disney/wdpro/hybrid_framework/model/ShowMapViewModel$ShowMapViewData;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hybrid_framework/model/ShowMapViewModel$ShowMapViewData;)V", "getFrom", "()Ljava/lang/String;", "getData", "()Lcom/disney/wdpro/hybrid_framework/model/ShowMapViewModel$ShowMapViewData;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "ShowMapViewData", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShowMapViewModel implements Serializable {
    private final ShowMapViewData data;
    private final String from;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/ShowMapViewModel$ShowMapViewData;", "Ljava/io/Serializable;", FinderDetailMapActivity.EXTRA_KEY_PRODUCT_TYPE_ID, "", FinderDetailMapActivity.EXTRA_KEY_PACKAGE_ID, "type", UIProperty.action_value, RtspHeaders.DATE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductTypeID", "()Ljava/lang/String;", "getPackageID", "getType", "getValue", "getDate", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowMapViewData implements Serializable {
        private final String date;
        private final String packageID;
        private final String productTypeID;
        private final String type;
        private final String value;

        public ShowMapViewData(String productTypeID, String packageID, String type, String value, String date) {
            Intrinsics.checkNotNullParameter(productTypeID, "productTypeID");
            Intrinsics.checkNotNullParameter(packageID, "packageID");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(date, "date");
            this.productTypeID = productTypeID;
            this.packageID = packageID;
            this.type = type;
            this.value = value;
            this.date = date;
        }

        public static /* synthetic */ ShowMapViewData copy$default(ShowMapViewData showMapViewData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showMapViewData.productTypeID;
            }
            if ((i & 2) != 0) {
                str2 = showMapViewData.packageID;
            }
            if ((i & 4) != 0) {
                str3 = showMapViewData.type;
            }
            if ((i & 8) != 0) {
                str4 = showMapViewData.value;
            }
            if ((i & 16) != 0) {
                str5 = showMapViewData.date;
            }
            String str6 = str5;
            String str7 = str3;
            return showMapViewData.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductTypeID() {
            return this.productTypeID;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPackageID() {
            return this.packageID;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        public final ShowMapViewData copy(String productTypeID, String packageID, String type, String value, String date) {
            Intrinsics.checkNotNullParameter(productTypeID, "productTypeID");
            Intrinsics.checkNotNullParameter(packageID, "packageID");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(date, "date");
            return new ShowMapViewData(productTypeID, packageID, type, value, date);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowMapViewData)) {
                return false;
            }
            ShowMapViewData showMapViewData = (ShowMapViewData) other;
            return Intrinsics.areEqual(this.productTypeID, showMapViewData.productTypeID) && Intrinsics.areEqual(this.packageID, showMapViewData.packageID) && Intrinsics.areEqual(this.type, showMapViewData.type) && Intrinsics.areEqual(this.value, showMapViewData.value) && Intrinsics.areEqual(this.date, showMapViewData.date);
        }

        public final String getDate() {
            return this.date;
        }

        public final String getPackageID() {
            return this.packageID;
        }

        public final String getProductTypeID() {
            return this.productTypeID;
        }

        public final String getType() {
            return this.type;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (((((((this.productTypeID.hashCode() * 31) + this.packageID.hashCode()) * 31) + this.type.hashCode()) * 31) + this.value.hashCode()) * 31) + this.date.hashCode();
        }

        public String toString() {
            return "ShowMapViewData(productTypeID=" + this.productTypeID + ", packageID=" + this.packageID + ", type=" + this.type + ", value=" + this.value + ", date=" + this.date + ")";
        }
    }

    public ShowMapViewModel(String from, ShowMapViewData data) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(data, "data");
        this.from = from;
        this.data = data;
    }

    public static /* synthetic */ ShowMapViewModel copy$default(ShowMapViewModel showMapViewModel, String str, ShowMapViewData showMapViewData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showMapViewModel.from;
        }
        if ((i & 2) != 0) {
            showMapViewData = showMapViewModel.data;
        }
        return showMapViewModel.copy(str, showMapViewData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ShowMapViewData getData() {
        return this.data;
    }

    public final ShowMapViewModel copy(String from, ShowMapViewData data) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(data, "data");
        return new ShowMapViewModel(from, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowMapViewModel)) {
            return false;
        }
        ShowMapViewModel showMapViewModel = (ShowMapViewModel) other;
        return Intrinsics.areEqual(this.from, showMapViewModel.from) && Intrinsics.areEqual(this.data, showMapViewModel.data);
    }

    public final ShowMapViewData getData() {
        return this.data;
    }

    public final String getFrom() {
        return this.from;
    }

    public int hashCode() {
        return (this.from.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        return "ShowMapViewModel(from=" + this.from + ", data=" + this.data + ")";
    }
}
