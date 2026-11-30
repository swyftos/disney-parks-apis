package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facilityui/model/FavoriteResult;", "", "request_id", "", "server_time", "", "result_code", "data", "Lcom/disney/wdpro/facilityui/model/FavoriteList;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Lcom/disney/wdpro/facilityui/model/FavoriteList;)V", "getRequest_id", "()Ljava/lang/String;", "getServer_time", "()J", "getResult_code", "getData", "()Lcom/disney/wdpro/facilityui/model/FavoriteList;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FavoriteResult {
    private final FavoriteList data;
    private final String request_id;
    private final String result_code;
    private final long server_time;

    public FavoriteResult(String request_id, long j, String result_code, FavoriteList data) {
        Intrinsics.checkNotNullParameter(request_id, "request_id");
        Intrinsics.checkNotNullParameter(result_code, "result_code");
        Intrinsics.checkNotNullParameter(data, "data");
        this.request_id = request_id;
        this.server_time = j;
        this.result_code = result_code;
        this.data = data;
    }

    public static /* synthetic */ FavoriteResult copy$default(FavoriteResult favoriteResult, String str, long j, String str2, FavoriteList favoriteList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = favoriteResult.request_id;
        }
        if ((i & 2) != 0) {
            j = favoriteResult.server_time;
        }
        if ((i & 4) != 0) {
            str2 = favoriteResult.result_code;
        }
        if ((i & 8) != 0) {
            favoriteList = favoriteResult.data;
        }
        return favoriteResult.copy(str, j, str2, favoriteList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequest_id() {
        return this.request_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getServer_time() {
        return this.server_time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResult_code() {
        return this.result_code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FavoriteList getData() {
        return this.data;
    }

    public final FavoriteResult copy(String request_id, long server_time, String result_code, FavoriteList data) {
        Intrinsics.checkNotNullParameter(request_id, "request_id");
        Intrinsics.checkNotNullParameter(result_code, "result_code");
        Intrinsics.checkNotNullParameter(data, "data");
        return new FavoriteResult(request_id, server_time, result_code, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteResult)) {
            return false;
        }
        FavoriteResult favoriteResult = (FavoriteResult) other;
        return Intrinsics.areEqual(this.request_id, favoriteResult.request_id) && this.server_time == favoriteResult.server_time && Intrinsics.areEqual(this.result_code, favoriteResult.result_code) && Intrinsics.areEqual(this.data, favoriteResult.data);
    }

    public final FavoriteList getData() {
        return this.data;
    }

    public final String getRequest_id() {
        return this.request_id;
    }

    public final String getResult_code() {
        return this.result_code;
    }

    public final long getServer_time() {
        return this.server_time;
    }

    public int hashCode() {
        return (((((this.request_id.hashCode() * 31) + Long.hashCode(this.server_time)) * 31) + this.result_code.hashCode()) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "FavoriteResult(request_id=" + this.request_id + ", server_time=" + this.server_time + ", result_code=" + this.result_code + ", data=" + this.data + ")";
    }
}
