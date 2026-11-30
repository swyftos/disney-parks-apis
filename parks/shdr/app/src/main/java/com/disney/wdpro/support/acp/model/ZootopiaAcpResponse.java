package com.disney.wdpro.support.acp.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0005J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J0\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ZootopiaAcpResponse;", "Ljava/io/Serializable;", "code", "", "success", "", "data", "Lcom/disney/wdpro/support/acp/model/ACPData;", "<init>", "(ILjava/lang/Boolean;Lcom/disney/wdpro/support/acp/model/ACPData;)V", "getCode", "()I", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getData", "()Lcom/disney/wdpro/support/acp/model/ACPData;", "isSuccess", "component1", "component2", "component3", UIProperty.action_type_copy, "(ILjava/lang/Boolean;Lcom/disney/wdpro/support/acp/model/ACPData;)Lcom/disney/wdpro/support/acp/model/ZootopiaAcpResponse;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaAcpResponse implements Serializable {
    private final int code;
    private final ACPData data;
    private final Boolean success;

    public ZootopiaAcpResponse(int i, Boolean bool, ACPData aCPData) {
        this.code = i;
        this.success = bool;
        this.data = aCPData;
    }

    public static /* synthetic */ ZootopiaAcpResponse copy$default(ZootopiaAcpResponse zootopiaAcpResponse, int i, Boolean bool, ACPData aCPData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = zootopiaAcpResponse.code;
        }
        if ((i2 & 2) != 0) {
            bool = zootopiaAcpResponse.success;
        }
        if ((i2 & 4) != 0) {
            aCPData = zootopiaAcpResponse.data;
        }
        return zootopiaAcpResponse.copy(i, bool, aCPData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ACPData getData() {
        return this.data;
    }

    public final ZootopiaAcpResponse copy(int code, Boolean success, ACPData data) {
        return new ZootopiaAcpResponse(code, success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaAcpResponse)) {
            return false;
        }
        ZootopiaAcpResponse zootopiaAcpResponse = (ZootopiaAcpResponse) other;
        return this.code == zootopiaAcpResponse.code && Intrinsics.areEqual(this.success, zootopiaAcpResponse.success) && Intrinsics.areEqual(this.data, zootopiaAcpResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final ACPData getData() {
        return this.data;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        Boolean bool = this.success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ACPData aCPData = this.data;
        return iHashCode2 + (aCPData != null ? aCPData.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.code == 0;
    }

    public String toString() {
        return "ZootopiaAcpResponse(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ")";
    }
}
