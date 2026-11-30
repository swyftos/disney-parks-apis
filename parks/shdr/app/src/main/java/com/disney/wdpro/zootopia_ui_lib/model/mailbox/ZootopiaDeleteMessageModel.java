package com.disney.wdpro.zootopia_ui_lib.model.mailbox;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaDeleteMessageModel;", "", "id", "", "isSuccess", "", "<init>", "(Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "()Z", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaDeleteMessageModel {
    private final String id;
    private final boolean isSuccess;

    public ZootopiaDeleteMessageModel(String str, boolean z) {
        this.id = str;
        this.isSuccess = z;
    }

    public static /* synthetic */ ZootopiaDeleteMessageModel copy$default(ZootopiaDeleteMessageModel zootopiaDeleteMessageModel, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaDeleteMessageModel.id;
        }
        if ((i & 2) != 0) {
            z = zootopiaDeleteMessageModel.isSuccess;
        }
        return zootopiaDeleteMessageModel.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    public final ZootopiaDeleteMessageModel copy(String id, boolean isSuccess) {
        return new ZootopiaDeleteMessageModel(id, isSuccess);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaDeleteMessageModel)) {
            return false;
        }
        ZootopiaDeleteMessageModel zootopiaDeleteMessageModel = (ZootopiaDeleteMessageModel) other;
        return Intrinsics.areEqual(this.id, zootopiaDeleteMessageModel.id) && this.isSuccess == zootopiaDeleteMessageModel.isSuccess;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.id;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isSuccess);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "ZootopiaDeleteMessageModel(id=" + this.id + ", isSuccess=" + this.isSuccess + ")";
    }
}
