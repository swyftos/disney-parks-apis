package com.disney.wdpro.zootopia_ui_lib.model.mailbox;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaBaseResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMessageMarkReadResponse;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaBaseResponse;", "", "status", "<init>", "(Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaMessageMarkReadResponse extends ZootopiaBaseResponse<String> {
    private final String status;

    public ZootopiaMessageMarkReadResponse(String str) {
        super(null, null, null, null, 15, null);
        this.status = str;
    }

    public static /* synthetic */ ZootopiaMessageMarkReadResponse copy$default(ZootopiaMessageMarkReadResponse zootopiaMessageMarkReadResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaMessageMarkReadResponse.status;
        }
        return zootopiaMessageMarkReadResponse.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final ZootopiaMessageMarkReadResponse copy(String status) {
        return new ZootopiaMessageMarkReadResponse(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ZootopiaMessageMarkReadResponse) && Intrinsics.areEqual(this.status, ((ZootopiaMessageMarkReadResponse) other).status);
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "ZootopiaMessageMarkReadResponse(status=" + this.status + ")";
    }
}
