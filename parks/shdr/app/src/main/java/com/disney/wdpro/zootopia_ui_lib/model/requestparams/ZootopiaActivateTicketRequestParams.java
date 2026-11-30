package com.disney.wdpro.zootopia_ui_lib.model.requestparams;

import androidx.annotation.Keep;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/requestparams/ZootopiaActivateTicketRequestParams;", "Ljava/io/Serializable;", "swid", "", "zid", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "storeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", HybridActionConstants.ACTION_SAVE_SWID, "(Ljava/lang/String;)V", "getZid", "setZid", "getVid", "setVid", "getStoreId", "setStoreId", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaActivateTicketRequestParams implements Serializable {
    private String storeId;
    private String swid;
    private String vid;
    private String zid;

    public ZootopiaActivateTicketRequestParams() {
        this(null, null, null, null, 15, null);
    }

    public ZootopiaActivateTicketRequestParams(String str, String str2, String str3, String storeId) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        this.swid = str;
        this.zid = str2;
        this.vid = str3;
        this.storeId = storeId;
    }

    public /* synthetic */ ZootopiaActivateTicketRequestParams(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "shdr_mobile" : str4);
    }

    public static /* synthetic */ ZootopiaActivateTicketRequestParams copy$default(ZootopiaActivateTicketRequestParams zootopiaActivateTicketRequestParams, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaActivateTicketRequestParams.swid;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaActivateTicketRequestParams.zid;
        }
        if ((i & 4) != 0) {
            str3 = zootopiaActivateTicketRequestParams.vid;
        }
        if ((i & 8) != 0) {
            str4 = zootopiaActivateTicketRequestParams.storeId;
        }
        return zootopiaActivateTicketRequestParams.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getZid() {
        return this.zid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    public final ZootopiaActivateTicketRequestParams copy(String swid, String zid, String vid, String storeId) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        return new ZootopiaActivateTicketRequestParams(swid, zid, vid, storeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaActivateTicketRequestParams)) {
            return false;
        }
        ZootopiaActivateTicketRequestParams zootopiaActivateTicketRequestParams = (ZootopiaActivateTicketRequestParams) other;
        return Intrinsics.areEqual(this.swid, zootopiaActivateTicketRequestParams.swid) && Intrinsics.areEqual(this.zid, zootopiaActivateTicketRequestParams.zid) && Intrinsics.areEqual(this.vid, zootopiaActivateTicketRequestParams.vid) && Intrinsics.areEqual(this.storeId, zootopiaActivateTicketRequestParams.storeId);
    }

    public final String getStoreId() {
        return this.storeId;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getZid() {
        return this.zid;
    }

    public int hashCode() {
        String str = this.swid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.zid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vid;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.storeId.hashCode();
    }

    public final void setStoreId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.storeId = str;
    }

    public final void setSwid(String str) {
        this.swid = str;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    public final void setZid(String str) {
        this.zid = str;
    }

    public String toString() {
        return "ZootopiaActivateTicketRequestParams(swid=" + this.swid + ", zid=" + this.zid + ", vid=" + this.vid + ", storeId=" + this.storeId + ")";
    }
}
