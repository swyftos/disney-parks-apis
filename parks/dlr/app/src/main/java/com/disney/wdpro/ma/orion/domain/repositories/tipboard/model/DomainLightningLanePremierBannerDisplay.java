package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePremierBannerDisplay;", "", "purchasedBanner", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;)V", "getPurchasedBanner", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DomainLightningLanePremierBannerDisplay {

    @Nullable
    private final PremierPassBanner purchasedBanner;

    public DomainLightningLanePremierBannerDisplay(@Nullable PremierPassBanner premierPassBanner) {
        this.purchasedBanner = premierPassBanner;
    }

    public static /* synthetic */ DomainLightningLanePremierBannerDisplay copy$default(DomainLightningLanePremierBannerDisplay domainLightningLanePremierBannerDisplay, PremierPassBanner premierPassBanner, int i, Object obj) {
        if ((i & 1) != 0) {
            premierPassBanner = domainLightningLanePremierBannerDisplay.purchasedBanner;
        }
        return domainLightningLanePremierBannerDisplay.copy(premierPassBanner);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PremierPassBanner getPurchasedBanner() {
        return this.purchasedBanner;
    }

    @NotNull
    public final DomainLightningLanePremierBannerDisplay copy(@Nullable PremierPassBanner purchasedBanner) {
        return new DomainLightningLanePremierBannerDisplay(purchasedBanner);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DomainLightningLanePremierBannerDisplay) && Intrinsics.areEqual(this.purchasedBanner, ((DomainLightningLanePremierBannerDisplay) other).purchasedBanner);
    }

    @Nullable
    public final PremierPassBanner getPurchasedBanner() {
        return this.purchasedBanner;
    }

    public int hashCode() {
        PremierPassBanner premierPassBanner = this.purchasedBanner;
        if (premierPassBanner == null) {
            return 0;
        }
        return premierPassBanner.hashCode();
    }

    @NotNull
    public String toString() {
        return "DomainLightningLanePremierBannerDisplay(purchasedBanner=" + this.purchasedBanner + ")";
    }
}
