package com.disney.wdpro.zootopia_ui_lib.model.mailbox;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaBaseResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxListResponse;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaBaseResponse;", "pageIndex", "", "totalPages", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxMessageModel;", "<init>", "(IILjava/util/List;)V", "getPageIndex", "()I", "getTotalPages", "getList", "()Ljava/util/List;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaMailboxListResponse extends ZootopiaBaseResponse<ZootopiaMailboxListResponse> {
    private final List<ZootopiaMailboxMessageModel> list;
    private final int pageIndex;
    private final int totalPages;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZootopiaMailboxListResponse(int i, int i2, List<ZootopiaMailboxMessageModel> list) {
        super(null, null, null, null, 15, null);
        Intrinsics.checkNotNullParameter(list, "list");
        this.pageIndex = i;
        this.totalPages = i2;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZootopiaMailboxListResponse copy$default(ZootopiaMailboxListResponse zootopiaMailboxListResponse, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = zootopiaMailboxListResponse.pageIndex;
        }
        if ((i3 & 2) != 0) {
            i2 = zootopiaMailboxListResponse.totalPages;
        }
        if ((i3 & 4) != 0) {
            list = zootopiaMailboxListResponse.list;
        }
        return zootopiaMailboxListResponse.copy(i, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPageIndex() {
        return this.pageIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalPages() {
        return this.totalPages;
    }

    public final List<ZootopiaMailboxMessageModel> component3() {
        return this.list;
    }

    public final ZootopiaMailboxListResponse copy(int pageIndex, int totalPages, List<ZootopiaMailboxMessageModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new ZootopiaMailboxListResponse(pageIndex, totalPages, list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaMailboxListResponse)) {
            return false;
        }
        ZootopiaMailboxListResponse zootopiaMailboxListResponse = (ZootopiaMailboxListResponse) other;
        return this.pageIndex == zootopiaMailboxListResponse.pageIndex && this.totalPages == zootopiaMailboxListResponse.totalPages && Intrinsics.areEqual(this.list, zootopiaMailboxListResponse.list);
    }

    public final List<ZootopiaMailboxMessageModel> getList() {
        return this.list;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getTotalPages() {
        return this.totalPages;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.pageIndex) * 31) + Integer.hashCode(this.totalPages)) * 31) + this.list.hashCode();
    }

    public String toString() {
        return "ZootopiaMailboxListResponse(pageIndex=" + this.pageIndex + ", totalPages=" + this.totalPages + ", list=" + this.list + ")";
    }
}
