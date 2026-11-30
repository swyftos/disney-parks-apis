package com.disney.wdpro.hybrid_framework.model.zootopia;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\n\"\u0004\b\r\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/zootopia/GetTrackLocationInfoResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "Ljava/io/Serializable;", "is_in_property", "", "is_in_park", "is_in_disneytown", "is_in_hotel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/String;", "set_in_property", "(Ljava/lang/String;)V", "set_in_park", "set_in_disneytown", "set_in_hotel", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GetTrackLocationInfoResponse extends HybridResponse implements Serializable {
    private String is_in_disneytown;
    private String is_in_hotel;
    private String is_in_park;
    private String is_in_property;

    public GetTrackLocationInfoResponse() {
        this(null, null, null, null, 15, null);
    }

    public GetTrackLocationInfoResponse(String str, String str2, String str3, String str4) {
        this.is_in_property = str;
        this.is_in_park = str2;
        this.is_in_disneytown = str3;
        this.is_in_hotel = str4;
    }

    public /* synthetic */ GetTrackLocationInfoResponse(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ GetTrackLocationInfoResponse copy$default(GetTrackLocationInfoResponse getTrackLocationInfoResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getTrackLocationInfoResponse.is_in_property;
        }
        if ((i & 2) != 0) {
            str2 = getTrackLocationInfoResponse.is_in_park;
        }
        if ((i & 4) != 0) {
            str3 = getTrackLocationInfoResponse.is_in_disneytown;
        }
        if ((i & 8) != 0) {
            str4 = getTrackLocationInfoResponse.is_in_hotel;
        }
        return getTrackLocationInfoResponse.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIs_in_property() {
        return this.is_in_property;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIs_in_park() {
        return this.is_in_park;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIs_in_disneytown() {
        return this.is_in_disneytown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIs_in_hotel() {
        return this.is_in_hotel;
    }

    public final GetTrackLocationInfoResponse copy(String is_in_property, String is_in_park, String is_in_disneytown, String is_in_hotel) {
        return new GetTrackLocationInfoResponse(is_in_property, is_in_park, is_in_disneytown, is_in_hotel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTrackLocationInfoResponse)) {
            return false;
        }
        GetTrackLocationInfoResponse getTrackLocationInfoResponse = (GetTrackLocationInfoResponse) other;
        return Intrinsics.areEqual(this.is_in_property, getTrackLocationInfoResponse.is_in_property) && Intrinsics.areEqual(this.is_in_park, getTrackLocationInfoResponse.is_in_park) && Intrinsics.areEqual(this.is_in_disneytown, getTrackLocationInfoResponse.is_in_disneytown) && Intrinsics.areEqual(this.is_in_hotel, getTrackLocationInfoResponse.is_in_hotel);
    }

    public int hashCode() {
        String str = this.is_in_property;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.is_in_park;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.is_in_disneytown;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.is_in_hotel;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String is_in_disneytown() {
        return this.is_in_disneytown;
    }

    public final String is_in_hotel() {
        return this.is_in_hotel;
    }

    public final String is_in_park() {
        return this.is_in_park;
    }

    public final String is_in_property() {
        return this.is_in_property;
    }

    public final void set_in_disneytown(String str) {
        this.is_in_disneytown = str;
    }

    public final void set_in_hotel(String str) {
        this.is_in_hotel = str;
    }

    public final void set_in_park(String str) {
        this.is_in_park = str;
    }

    public final void set_in_property(String str) {
        this.is_in_property = str;
    }

    public String toString() {
        return "GetTrackLocationInfoResponse(is_in_property=" + this.is_in_property + ", is_in_park=" + this.is_in_park + ", is_in_disneytown=" + this.is_in_disneytown + ", is_in_hotel=" + this.is_in_hotel + ")";
    }
}
