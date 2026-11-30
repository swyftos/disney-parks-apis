package com.disney.wdpro.zootopia_ui_lib.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaErrorBannerModel;", "", "title", "", "message", "isAutoClose", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getMessage", "()Z", "setAutoClose", "(Z)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaErrorBannerModel {
    private boolean isAutoClose;
    private final String message;
    private final String title;

    public ZootopiaErrorBannerModel(String str, String message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.title = str;
        this.message = message;
        this.isAutoClose = z;
    }

    public /* synthetic */ ZootopiaErrorBannerModel(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, str2, (i & 4) != 0 ? true : z);
    }

    public static /* synthetic */ ZootopiaErrorBannerModel copy$default(ZootopiaErrorBannerModel zootopiaErrorBannerModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaErrorBannerModel.title;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaErrorBannerModel.message;
        }
        if ((i & 4) != 0) {
            z = zootopiaErrorBannerModel.isAutoClose;
        }
        return zootopiaErrorBannerModel.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAutoClose() {
        return this.isAutoClose;
    }

    public final ZootopiaErrorBannerModel copy(String title, String message, boolean isAutoClose) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ZootopiaErrorBannerModel(title, message, isAutoClose);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaErrorBannerModel)) {
            return false;
        }
        ZootopiaErrorBannerModel zootopiaErrorBannerModel = (ZootopiaErrorBannerModel) other;
        return Intrinsics.areEqual(this.title, zootopiaErrorBannerModel.title) && Intrinsics.areEqual(this.message, zootopiaErrorBannerModel.message) && this.isAutoClose == zootopiaErrorBannerModel.isAutoClose;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.isAutoClose);
    }

    public final boolean isAutoClose() {
        return this.isAutoClose;
    }

    public final void setAutoClose(boolean z) {
        this.isAutoClose = z;
    }

    public String toString() {
        return "ZootopiaErrorBannerModel(title=" + this.title + ", message=" + this.message + ", isAutoClose=" + this.isAutoClose + ")";
    }
}
