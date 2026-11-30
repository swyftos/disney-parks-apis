package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/AccessTokenCallbackModel;", "Lcom/disney/wdpro/glimmer/action/model/BaseModel;", "data", "Lcom/disney/wdpro/glimmer/action/model/AccessTokenCallbackData;", "<init>", "(Lcom/disney/wdpro/glimmer/action/model/AccessTokenCallbackData;)V", "getData", "()Lcom/disney/wdpro/glimmer/action/model/AccessTokenCallbackData;", "setData", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccessTokenCallbackModel extends BaseModel {
    private AccessTokenCallbackData data;

    /* JADX WARN: Multi-variable type inference failed */
    public AccessTokenCallbackModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AccessTokenCallbackModel(AccessTokenCallbackData accessTokenCallbackData) {
        super(0, null, 3, null);
        this.data = accessTokenCallbackData;
    }

    public /* synthetic */ AccessTokenCallbackModel(AccessTokenCallbackData accessTokenCallbackData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : accessTokenCallbackData);
    }

    public static /* synthetic */ AccessTokenCallbackModel copy$default(AccessTokenCallbackModel accessTokenCallbackModel, AccessTokenCallbackData accessTokenCallbackData, int i, Object obj) {
        if ((i & 1) != 0) {
            accessTokenCallbackData = accessTokenCallbackModel.data;
        }
        return accessTokenCallbackModel.copy(accessTokenCallbackData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccessTokenCallbackData getData() {
        return this.data;
    }

    public final AccessTokenCallbackModel copy(AccessTokenCallbackData data) {
        return new AccessTokenCallbackModel(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccessTokenCallbackModel) && Intrinsics.areEqual(this.data, ((AccessTokenCallbackModel) other).data);
    }

    public final AccessTokenCallbackData getData() {
        return this.data;
    }

    public int hashCode() {
        AccessTokenCallbackData accessTokenCallbackData = this.data;
        if (accessTokenCallbackData == null) {
            return 0;
        }
        return accessTokenCallbackData.hashCode();
    }

    public final void setData(AccessTokenCallbackData accessTokenCallbackData) {
        this.data = accessTokenCallbackData;
    }

    public String toString() {
        return "AccessTokenCallbackModel(data=" + this.data + ")";
    }
}
