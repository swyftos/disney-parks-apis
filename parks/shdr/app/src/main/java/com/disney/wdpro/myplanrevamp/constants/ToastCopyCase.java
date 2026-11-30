package com.disney.wdpro.myplanrevamp.constants;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0016\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "", "message", "", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "isHideCloseBtn", "", "isShowNotNetworkToast", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;ZZ)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getBannerType", "()Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "setBannerType", "(Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;)V", "()Z", "setHideCloseBtn", "(Z)V", "setShowNotNetworkToast", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToastCopyCase {
    private MulanBanner.BannerType bannerType;
    private boolean isHideCloseBtn;
    private boolean isShowNotNetworkToast;
    private String message;

    public ToastCopyCase(String message, MulanBanner.BannerType bannerType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.message = message;
        this.bannerType = bannerType;
        this.isHideCloseBtn = z;
        this.isShowNotNetworkToast = z2;
    }

    public /* synthetic */ ToastCopyCase(String str, MulanBanner.BannerType bannerType, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bannerType, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    public static /* synthetic */ ToastCopyCase copy$default(ToastCopyCase toastCopyCase, String str, MulanBanner.BannerType bannerType, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = toastCopyCase.message;
        }
        if ((i & 2) != 0) {
            bannerType = toastCopyCase.bannerType;
        }
        if ((i & 4) != 0) {
            z = toastCopyCase.isHideCloseBtn;
        }
        if ((i & 8) != 0) {
            z2 = toastCopyCase.isShowNotNetworkToast;
        }
        return toastCopyCase.copy(str, bannerType, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MulanBanner.BannerType getBannerType() {
        return this.bannerType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsHideCloseBtn() {
        return this.isHideCloseBtn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsShowNotNetworkToast() {
        return this.isShowNotNetworkToast;
    }

    public final ToastCopyCase copy(String message, MulanBanner.BannerType bannerType, boolean isHideCloseBtn, boolean isShowNotNetworkToast) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        return new ToastCopyCase(message, bannerType, isHideCloseBtn, isShowNotNetworkToast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToastCopyCase)) {
            return false;
        }
        ToastCopyCase toastCopyCase = (ToastCopyCase) other;
        return Intrinsics.areEqual(this.message, toastCopyCase.message) && this.bannerType == toastCopyCase.bannerType && this.isHideCloseBtn == toastCopyCase.isHideCloseBtn && this.isShowNotNetworkToast == toastCopyCase.isShowNotNetworkToast;
    }

    public final MulanBanner.BannerType getBannerType() {
        return this.bannerType;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return (((((this.message.hashCode() * 31) + this.bannerType.hashCode()) * 31) + Boolean.hashCode(this.isHideCloseBtn)) * 31) + Boolean.hashCode(this.isShowNotNetworkToast);
    }

    public final boolean isHideCloseBtn() {
        return this.isHideCloseBtn;
    }

    public final boolean isShowNotNetworkToast() {
        return this.isShowNotNetworkToast;
    }

    public final void setBannerType(MulanBanner.BannerType bannerType) {
        Intrinsics.checkNotNullParameter(bannerType, "<set-?>");
        this.bannerType = bannerType;
    }

    public final void setHideCloseBtn(boolean z) {
        this.isHideCloseBtn = z;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setShowNotNetworkToast(boolean z) {
        this.isShowNotNetworkToast = z;
    }

    public String toString() {
        return "ToastCopyCase(message=" + this.message + ", bannerType=" + this.bannerType + ", isHideCloseBtn=" + this.isHideCloseBtn + ", isShowNotNetworkToast=" + this.isShowNotNetworkToast + ")";
    }
}
