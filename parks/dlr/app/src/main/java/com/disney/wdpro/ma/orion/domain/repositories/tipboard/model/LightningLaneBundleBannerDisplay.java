package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay;", "", "bannerDisplayState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;)V", "getBannerDisplayState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LightningLaneBundleBannerState", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LightningLaneBundleBannerDisplay {

    @Nullable
    private final LightningLaneBundleBannerState bannerDisplayState;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;", "", "PurchasedBundleBannerDisplay", "NotPurchasedBundleBannerDisplay", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState$NotPurchasedBundleBannerDisplay;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState$PurchasedBundleBannerDisplay;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface LightningLaneBundleBannerState {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState$NotPurchasedBundleBannerDisplay;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;", "bannerNotPurchasedDisplayState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainBannerNotPurchasedDisplayState;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainBannerNotPurchasedDisplayState;)V", "getBannerNotPurchasedDisplayState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainBannerNotPurchasedDisplayState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NotPurchasedBundleBannerDisplay implements LightningLaneBundleBannerState {

            @Nullable
            private final DomainBannerNotPurchasedDisplayState bannerNotPurchasedDisplayState;

            public NotPurchasedBundleBannerDisplay(@Nullable DomainBannerNotPurchasedDisplayState domainBannerNotPurchasedDisplayState) {
                this.bannerNotPurchasedDisplayState = domainBannerNotPurchasedDisplayState;
            }

            public static /* synthetic */ NotPurchasedBundleBannerDisplay copy$default(NotPurchasedBundleBannerDisplay notPurchasedBundleBannerDisplay, DomainBannerNotPurchasedDisplayState domainBannerNotPurchasedDisplayState, int i, Object obj) {
                if ((i & 1) != 0) {
                    domainBannerNotPurchasedDisplayState = notPurchasedBundleBannerDisplay.bannerNotPurchasedDisplayState;
                }
                return notPurchasedBundleBannerDisplay.copy(domainBannerNotPurchasedDisplayState);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DomainBannerNotPurchasedDisplayState getBannerNotPurchasedDisplayState() {
                return this.bannerNotPurchasedDisplayState;
            }

            @NotNull
            public final NotPurchasedBundleBannerDisplay copy(@Nullable DomainBannerNotPurchasedDisplayState bannerNotPurchasedDisplayState) {
                return new NotPurchasedBundleBannerDisplay(bannerNotPurchasedDisplayState);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NotPurchasedBundleBannerDisplay) && this.bannerNotPurchasedDisplayState == ((NotPurchasedBundleBannerDisplay) other).bannerNotPurchasedDisplayState;
            }

            @Nullable
            public final DomainBannerNotPurchasedDisplayState getBannerNotPurchasedDisplayState() {
                return this.bannerNotPurchasedDisplayState;
            }

            public int hashCode() {
                DomainBannerNotPurchasedDisplayState domainBannerNotPurchasedDisplayState = this.bannerNotPurchasedDisplayState;
                if (domainBannerNotPurchasedDisplayState == null) {
                    return 0;
                }
                return domainBannerNotPurchasedDisplayState.hashCode();
            }

            @NotNull
            public String toString() {
                return "NotPurchasedBundleBannerDisplay(bannerNotPurchasedDisplayState=" + this.bannerNotPurchasedDisplayState + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState$PurchasedBundleBannerDisplay;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLaneBundleBannerDisplay$LightningLaneBundleBannerState;", "bannerPurchasedDisplayState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay;)V", "getBannerPurchasedDisplayState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/LightningLanePurchasedBannerDisplay;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PurchasedBundleBannerDisplay implements LightningLaneBundleBannerState {

            @Nullable
            private final LightningLanePurchasedBannerDisplay bannerPurchasedDisplayState;

            public PurchasedBundleBannerDisplay(@Nullable LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay) {
                this.bannerPurchasedDisplayState = lightningLanePurchasedBannerDisplay;
            }

            public static /* synthetic */ PurchasedBundleBannerDisplay copy$default(PurchasedBundleBannerDisplay purchasedBundleBannerDisplay, LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay, int i, Object obj) {
                if ((i & 1) != 0) {
                    lightningLanePurchasedBannerDisplay = purchasedBundleBannerDisplay.bannerPurchasedDisplayState;
                }
                return purchasedBundleBannerDisplay.copy(lightningLanePurchasedBannerDisplay);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LightningLanePurchasedBannerDisplay getBannerPurchasedDisplayState() {
                return this.bannerPurchasedDisplayState;
            }

            @NotNull
            public final PurchasedBundleBannerDisplay copy(@Nullable LightningLanePurchasedBannerDisplay bannerPurchasedDisplayState) {
                return new PurchasedBundleBannerDisplay(bannerPurchasedDisplayState);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PurchasedBundleBannerDisplay) && Intrinsics.areEqual(this.bannerPurchasedDisplayState, ((PurchasedBundleBannerDisplay) other).bannerPurchasedDisplayState);
            }

            @Nullable
            public final LightningLanePurchasedBannerDisplay getBannerPurchasedDisplayState() {
                return this.bannerPurchasedDisplayState;
            }

            public int hashCode() {
                LightningLanePurchasedBannerDisplay lightningLanePurchasedBannerDisplay = this.bannerPurchasedDisplayState;
                if (lightningLanePurchasedBannerDisplay == null) {
                    return 0;
                }
                return lightningLanePurchasedBannerDisplay.hashCode();
            }

            @NotNull
            public String toString() {
                return "PurchasedBundleBannerDisplay(bannerPurchasedDisplayState=" + this.bannerPurchasedDisplayState + ")";
            }
        }
    }

    public LightningLaneBundleBannerDisplay(@Nullable LightningLaneBundleBannerState lightningLaneBundleBannerState) {
        this.bannerDisplayState = lightningLaneBundleBannerState;
    }

    public static /* synthetic */ LightningLaneBundleBannerDisplay copy$default(LightningLaneBundleBannerDisplay lightningLaneBundleBannerDisplay, LightningLaneBundleBannerState lightningLaneBundleBannerState, int i, Object obj) {
        if ((i & 1) != 0) {
            lightningLaneBundleBannerState = lightningLaneBundleBannerDisplay.bannerDisplayState;
        }
        return lightningLaneBundleBannerDisplay.copy(lightningLaneBundleBannerState);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LightningLaneBundleBannerState getBannerDisplayState() {
        return this.bannerDisplayState;
    }

    @NotNull
    public final LightningLaneBundleBannerDisplay copy(@Nullable LightningLaneBundleBannerState bannerDisplayState) {
        return new LightningLaneBundleBannerDisplay(bannerDisplayState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LightningLaneBundleBannerDisplay) && Intrinsics.areEqual(this.bannerDisplayState, ((LightningLaneBundleBannerDisplay) other).bannerDisplayState);
    }

    @Nullable
    public final LightningLaneBundleBannerState getBannerDisplayState() {
        return this.bannerDisplayState;
    }

    public int hashCode() {
        LightningLaneBundleBannerState lightningLaneBundleBannerState = this.bannerDisplayState;
        if (lightningLaneBundleBannerState == null) {
            return 0;
        }
        return lightningLaneBundleBannerState.hashCode();
    }

    @NotNull
    public String toString() {
        return "LightningLaneBundleBannerDisplay(bannerDisplayState=" + this.bannerDisplayState + ")";
    }
}
