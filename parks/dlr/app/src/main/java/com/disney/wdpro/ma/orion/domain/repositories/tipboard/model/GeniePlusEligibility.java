package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u001d\u001e\u001f B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "", "guestsWithGeniePlus", "", "", "flexEligibilityWindows", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityWindow;", "isGeniePlusAvailableForPurchase", "", "currentParkGeniePlusPurchase", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$CurrentParkGeniePlusPurchase;", "<init>", "(Ljava/util/List;Ljava/util/List;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$CurrentParkGeniePlusPurchase;)V", "getGuestsWithGeniePlus", "()Ljava/util/List;", "getFlexEligibilityWindows", "()Z", "getCurrentParkGeniePlusPurchase", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$CurrentParkGeniePlusPurchase;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "CurrentParkGeniePlusPurchase", "ProductPurchased", "NotPurchasedForPark", "Unknown", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusEligibility {

    @NotNull
    private final CurrentParkGeniePlusPurchase currentParkGeniePlusPurchase;

    @NotNull
    private final List<GenieFlexEligibilityWindow> flexEligibilityWindows;

    @NotNull
    private final List<String> guestsWithGeniePlus;
    private final boolean isGeniePlusAvailableForPurchase;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$CurrentParkGeniePlusPurchase;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$NotPurchasedForPark;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$ProductPurchased;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$Unknown;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CurrentParkGeniePlusPurchase {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$NotPurchasedForPark;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$CurrentParkGeniePlusPurchase;", "purchasedParksIds", "", "", "<init>", "(Ljava/util/List;)V", "getPurchasedParksIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotPurchasedForPark implements CurrentParkGeniePlusPurchase {

        @NotNull
        private final List<String> purchasedParksIds;

        public NotPurchasedForPark(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "purchasedParksIds");
            this.purchasedParksIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NotPurchasedForPark copy$default(NotPurchasedForPark notPurchasedForPark, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = notPurchasedForPark.purchasedParksIds;
            }
            return notPurchasedForPark.copy(list);
        }

        @NotNull
        public final List<String> component1() {
            return this.purchasedParksIds;
        }

        @NotNull
        public final NotPurchasedForPark copy(@NotNull List<String> purchasedParksIds) {
            Intrinsics.checkNotNullParameter(purchasedParksIds, "purchasedParksIds");
            return new NotPurchasedForPark(purchasedParksIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotPurchasedForPark) && Intrinsics.areEqual(this.purchasedParksIds, ((NotPurchasedForPark) other).purchasedParksIds);
        }

        @NotNull
        public final List<String> getPurchasedParksIds() {
            return this.purchasedParksIds;
        }

        public int hashCode() {
            return this.purchasedParksIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotPurchasedForPark(purchasedParksIds=" + this.purchasedParksIds + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$ProductPurchased;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$CurrentParkGeniePlusPurchase;", "<init>", "()V", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProductPurchased implements CurrentParkGeniePlusPurchase {

        @NotNull
        public static final ProductPurchased INSTANCE = new ProductPurchased();

        private ProductPurchased() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$Unknown;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility$CurrentParkGeniePlusPurchase;", "<init>", "()V", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Unknown implements CurrentParkGeniePlusPurchase {

        @NotNull
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }
    }

    public GeniePlusEligibility(@NotNull List<String> list, @NotNull List<GenieFlexEligibilityWindow> list2, boolean z, @NotNull CurrentParkGeniePlusPurchase currentParkGeniePlusPurchase) {
        Intrinsics.checkNotNullParameter(list, "guestsWithGeniePlus");
        Intrinsics.checkNotNullParameter(list2, "flexEligibilityWindows");
        Intrinsics.checkNotNullParameter(currentParkGeniePlusPurchase, "currentParkGeniePlusPurchase");
        this.guestsWithGeniePlus = list;
        this.flexEligibilityWindows = list2;
        this.isGeniePlusAvailableForPurchase = z;
        this.currentParkGeniePlusPurchase = currentParkGeniePlusPurchase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeniePlusEligibility copy$default(GeniePlusEligibility geniePlusEligibility, List list, List list2, boolean z, CurrentParkGeniePlusPurchase currentParkGeniePlusPurchase, int i, Object obj) {
        if ((i & 1) != 0) {
            list = geniePlusEligibility.guestsWithGeniePlus;
        }
        if ((i & 2) != 0) {
            list2 = geniePlusEligibility.flexEligibilityWindows;
        }
        if ((i & 4) != 0) {
            z = geniePlusEligibility.isGeniePlusAvailableForPurchase;
        }
        if ((i & 8) != 0) {
            currentParkGeniePlusPurchase = geniePlusEligibility.currentParkGeniePlusPurchase;
        }
        return geniePlusEligibility.copy(list, list2, z, currentParkGeniePlusPurchase);
    }

    @NotNull
    public final List<String> component1() {
        return this.guestsWithGeniePlus;
    }

    @NotNull
    public final List<GenieFlexEligibilityWindow> component2() {
        return this.flexEligibilityWindows;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CurrentParkGeniePlusPurchase getCurrentParkGeniePlusPurchase() {
        return this.currentParkGeniePlusPurchase;
    }

    @NotNull
    public final GeniePlusEligibility copy(@NotNull List<String> guestsWithGeniePlus, @NotNull List<GenieFlexEligibilityWindow> flexEligibilityWindows, boolean isGeniePlusAvailableForPurchase, @NotNull CurrentParkGeniePlusPurchase currentParkGeniePlusPurchase) {
        Intrinsics.checkNotNullParameter(guestsWithGeniePlus, "guestsWithGeniePlus");
        Intrinsics.checkNotNullParameter(flexEligibilityWindows, "flexEligibilityWindows");
        Intrinsics.checkNotNullParameter(currentParkGeniePlusPurchase, "currentParkGeniePlusPurchase");
        return new GeniePlusEligibility(guestsWithGeniePlus, flexEligibilityWindows, isGeniePlusAvailableForPurchase, currentParkGeniePlusPurchase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusEligibility)) {
            return false;
        }
        GeniePlusEligibility geniePlusEligibility = (GeniePlusEligibility) other;
        return Intrinsics.areEqual(this.guestsWithGeniePlus, geniePlusEligibility.guestsWithGeniePlus) && Intrinsics.areEqual(this.flexEligibilityWindows, geniePlusEligibility.flexEligibilityWindows) && this.isGeniePlusAvailableForPurchase == geniePlusEligibility.isGeniePlusAvailableForPurchase && Intrinsics.areEqual(this.currentParkGeniePlusPurchase, geniePlusEligibility.currentParkGeniePlusPurchase);
    }

    @NotNull
    public final CurrentParkGeniePlusPurchase getCurrentParkGeniePlusPurchase() {
        return this.currentParkGeniePlusPurchase;
    }

    @NotNull
    public final List<GenieFlexEligibilityWindow> getFlexEligibilityWindows() {
        return this.flexEligibilityWindows;
    }

    @NotNull
    public final List<String> getGuestsWithGeniePlus() {
        return this.guestsWithGeniePlus;
    }

    public int hashCode() {
        return (((((this.guestsWithGeniePlus.hashCode() * 31) + this.flexEligibilityWindows.hashCode()) * 31) + Boolean.hashCode(this.isGeniePlusAvailableForPurchase)) * 31) + this.currentParkGeniePlusPurchase.hashCode();
    }

    public final boolean isGeniePlusAvailableForPurchase() {
        return this.isGeniePlusAvailableForPurchase;
    }

    @NotNull
    public String toString() {
        return "GeniePlusEligibility(guestsWithGeniePlus=" + this.guestsWithGeniePlus + ", flexEligibilityWindows=" + this.flexEligibilityWindows + ", isGeniePlusAvailableForPurchase=" + this.isGeniePlusAvailableForPurchase + ", currentParkGeniePlusPurchase=" + this.currentParkGeniePlusPurchase + ")";
    }
}
