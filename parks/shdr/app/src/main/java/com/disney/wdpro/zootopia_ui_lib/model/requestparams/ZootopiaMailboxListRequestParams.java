package com.disney.wdpro.zootopia_ui_lib.model.requestparams;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/requestparams/ZootopiaMailboxListRequestParams;", "Ljava/io/Serializable;", "messageType", "", "swid", "pageIndex", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getMessageType", "()Ljava/lang/String;", "getSwid", "getPageIndex", "()I", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaMailboxListRequestParams implements Serializable {
    private final String messageType;
    private final int pageIndex;
    private final String swid;

    public ZootopiaMailboxListRequestParams(String messageType, String swid, int i) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(swid, "swid");
        this.messageType = messageType;
        this.swid = swid;
        this.pageIndex = i;
    }

    public static /* synthetic */ ZootopiaMailboxListRequestParams copy$default(ZootopiaMailboxListRequestParams zootopiaMailboxListRequestParams, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = zootopiaMailboxListRequestParams.messageType;
        }
        if ((i2 & 2) != 0) {
            str2 = zootopiaMailboxListRequestParams.swid;
        }
        if ((i2 & 4) != 0) {
            i = zootopiaMailboxListRequestParams.pageIndex;
        }
        return zootopiaMailboxListRequestParams.copy(str, str2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final ZootopiaMailboxListRequestParams copy(String messageType, String swid, int pageIndex) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(swid, "swid");
        return new ZootopiaMailboxListRequestParams(messageType, swid, pageIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaMailboxListRequestParams)) {
            return false;
        }
        ZootopiaMailboxListRequestParams zootopiaMailboxListRequestParams = (ZootopiaMailboxListRequestParams) other;
        return Intrinsics.areEqual(this.messageType, zootopiaMailboxListRequestParams.messageType) && Intrinsics.areEqual(this.swid, zootopiaMailboxListRequestParams.swid) && this.pageIndex == zootopiaMailboxListRequestParams.pageIndex;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        return (((this.messageType.hashCode() * 31) + this.swid.hashCode()) * 31) + Integer.hashCode(this.pageIndex);
    }

    public String toString() {
        return "ZootopiaMailboxListRequestParams(messageType=" + this.messageType + ", swid=" + this.swid + ", pageIndex=" + this.pageIndex + ")";
    }
}
