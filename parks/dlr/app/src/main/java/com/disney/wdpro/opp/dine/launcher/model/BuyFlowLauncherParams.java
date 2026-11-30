package com.disney.wdpro.opp.dine.launcher.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/launcher/model/BuyFlowLauncherParams;", "", "isQrCode", "", "isDeepLink", "recommendedArrivalWindowSelected", "autoSelectArrivalWindow", "completionDeeplink", "", "<init>", "(ZZZZLjava/lang/String;)V", "()Z", "getRecommendedArrivalWindowSelected", "getAutoSelectArrivalWindow", "getCompletionDeeplink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BuyFlowLauncherParams {
    public static final int $stable = 0;
    private final boolean autoSelectArrivalWindow;

    @NotNull
    private final String completionDeeplink;
    private final boolean isDeepLink;
    private final boolean isQrCode;
    private final boolean recommendedArrivalWindowSelected;

    public BuyFlowLauncherParams(boolean z, boolean z2, boolean z3, boolean z4, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "completionDeeplink");
        this.isQrCode = z;
        this.isDeepLink = z2;
        this.recommendedArrivalWindowSelected = z3;
        this.autoSelectArrivalWindow = z4;
        this.completionDeeplink = str;
    }

    public static /* synthetic */ BuyFlowLauncherParams copy$default(BuyFlowLauncherParams buyFlowLauncherParams, boolean z, boolean z2, boolean z3, boolean z4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = buyFlowLauncherParams.isQrCode;
        }
        if ((i & 2) != 0) {
            z2 = buyFlowLauncherParams.isDeepLink;
        }
        if ((i & 4) != 0) {
            z3 = buyFlowLauncherParams.recommendedArrivalWindowSelected;
        }
        if ((i & 8) != 0) {
            z4 = buyFlowLauncherParams.autoSelectArrivalWindow;
        }
        if ((i & 16) != 0) {
            str = buyFlowLauncherParams.completionDeeplink;
        }
        String str2 = str;
        boolean z5 = z3;
        return buyFlowLauncherParams.copy(z, z2, z5, z4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsQrCode() {
        return this.isQrCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDeepLink() {
        return this.isDeepLink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRecommendedArrivalWindowSelected() {
        return this.recommendedArrivalWindowSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAutoSelectArrivalWindow() {
        return this.autoSelectArrivalWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final BuyFlowLauncherParams copy(boolean isQrCode, boolean isDeepLink, boolean recommendedArrivalWindowSelected, boolean autoSelectArrivalWindow, @NotNull String completionDeeplink) {
        Intrinsics.checkNotNullParameter(completionDeeplink, "completionDeeplink");
        return new BuyFlowLauncherParams(isQrCode, isDeepLink, recommendedArrivalWindowSelected, autoSelectArrivalWindow, completionDeeplink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuyFlowLauncherParams)) {
            return false;
        }
        BuyFlowLauncherParams buyFlowLauncherParams = (BuyFlowLauncherParams) other;
        return this.isQrCode == buyFlowLauncherParams.isQrCode && this.isDeepLink == buyFlowLauncherParams.isDeepLink && this.recommendedArrivalWindowSelected == buyFlowLauncherParams.recommendedArrivalWindowSelected && this.autoSelectArrivalWindow == buyFlowLauncherParams.autoSelectArrivalWindow && Intrinsics.areEqual(this.completionDeeplink, buyFlowLauncherParams.completionDeeplink);
    }

    public final boolean getAutoSelectArrivalWindow() {
        return this.autoSelectArrivalWindow;
    }

    @NotNull
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    public final boolean getRecommendedArrivalWindowSelected() {
        return this.recommendedArrivalWindowSelected;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isQrCode) * 31) + Boolean.hashCode(this.isDeepLink)) * 31) + Boolean.hashCode(this.recommendedArrivalWindowSelected)) * 31) + Boolean.hashCode(this.autoSelectArrivalWindow)) * 31) + this.completionDeeplink.hashCode();
    }

    public final boolean isDeepLink() {
        return this.isDeepLink;
    }

    public final boolean isQrCode() {
        return this.isQrCode;
    }

    @NotNull
    public String toString() {
        return "BuyFlowLauncherParams(isQrCode=" + this.isQrCode + ", isDeepLink=" + this.isDeepLink + ", recommendedArrivalWindowSelected=" + this.recommendedArrivalWindowSelected + ", autoSelectArrivalWindow=" + this.autoSelectArrivalWindow + ", completionDeeplink=" + this.completionDeeplink + ")";
    }
}
