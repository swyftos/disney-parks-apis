package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.ExperienceAvailabilityResponseToOrionExperienceMapper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001(BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0017\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J`\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "", "isBannerPurchased", "", "geniePlusBannerState", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;", "bannerDisplayTime", "", "bannerDisplayPrice", "bannerRawPrice", "", "tipBoardDynamicValue", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper$DynamicValueDomain;", "<init>", "(ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/util/Map;)V", "()Z", "getGeniePlusBannerState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;", "getBannerDisplayTime", "()Ljava/lang/String;", "getBannerDisplayPrice", "getBannerRawPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTipBoardDynamicValue", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2;", "equals", "other", "hashCode", "", "toString", "GeniePlusBannerState", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusBannerDisplayDomainV2 {

    @Nullable
    private final String bannerDisplayPrice;

    @Nullable
    private final String bannerDisplayTime;

    @Nullable
    private final Float bannerRawPrice;

    @Nullable
    private final GeniePlusBannerState geniePlusBannerState;
    private final boolean isBannerPurchased;

    @Nullable
    private final Map<String, ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain> tipBoardDynamicValue;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;", "", "GeniePlusPurchasedBannerDisplay", "GeniePlusNotPurchasedBannerDisplay", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState$GeniePlusNotPurchasedBannerDisplay;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState$GeniePlusPurchasedBannerDisplay;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface GeniePlusBannerState {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState$GeniePlusNotPurchasedBannerDisplay;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;", "bannerNotPurchasedDisplayState", "", "<init>", "(Ljava/lang/String;)V", "getBannerNotPurchasedDisplayState", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlusNotPurchasedBannerDisplay implements GeniePlusBannerState {

            @NotNull
            private final String bannerNotPurchasedDisplayState;

            public GeniePlusNotPurchasedBannerDisplay(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "bannerNotPurchasedDisplayState");
                this.bannerNotPurchasedDisplayState = str;
            }

            public static /* synthetic */ GeniePlusNotPurchasedBannerDisplay copy$default(GeniePlusNotPurchasedBannerDisplay geniePlusNotPurchasedBannerDisplay, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = geniePlusNotPurchasedBannerDisplay.bannerNotPurchasedDisplayState;
                }
                return geniePlusNotPurchasedBannerDisplay.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBannerNotPurchasedDisplayState() {
                return this.bannerNotPurchasedDisplayState;
            }

            @NotNull
            public final GeniePlusNotPurchasedBannerDisplay copy(@NotNull String bannerNotPurchasedDisplayState) {
                Intrinsics.checkNotNullParameter(bannerNotPurchasedDisplayState, "bannerNotPurchasedDisplayState");
                return new GeniePlusNotPurchasedBannerDisplay(bannerNotPurchasedDisplayState);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GeniePlusNotPurchasedBannerDisplay) && Intrinsics.areEqual(this.bannerNotPurchasedDisplayState, ((GeniePlusNotPurchasedBannerDisplay) other).bannerNotPurchasedDisplayState);
            }

            @NotNull
            public final String getBannerNotPurchasedDisplayState() {
                return this.bannerNotPurchasedDisplayState;
            }

            public int hashCode() {
                return this.bannerNotPurchasedDisplayState.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeniePlusNotPurchasedBannerDisplay(bannerNotPurchasedDisplayState=" + this.bannerNotPurchasedDisplayState + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState$GeniePlusPurchasedBannerDisplay;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusBannerDisplayDomainV2$GeniePlusBannerState;", "bannerBookingSelectionDisplayState", "", "bannerCTADisplayState", "purchasedFooterDisplayState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBannerBookingSelectionDisplayState", "()Ljava/lang/String;", "getBannerCTADisplayState", "getPurchasedFooterDisplayState", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlusPurchasedBannerDisplay implements GeniePlusBannerState {

            @NotNull
            private final String bannerBookingSelectionDisplayState;

            @NotNull
            private final String bannerCTADisplayState;

            @NotNull
            private final String purchasedFooterDisplayState;

            public GeniePlusPurchasedBannerDisplay(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(str, "bannerBookingSelectionDisplayState");
                Intrinsics.checkNotNullParameter(str2, "bannerCTADisplayState");
                Intrinsics.checkNotNullParameter(str3, "purchasedFooterDisplayState");
                this.bannerBookingSelectionDisplayState = str;
                this.bannerCTADisplayState = str2;
                this.purchasedFooterDisplayState = str3;
            }

            public static /* synthetic */ GeniePlusPurchasedBannerDisplay copy$default(GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = geniePlusPurchasedBannerDisplay.bannerBookingSelectionDisplayState;
                }
                if ((i & 2) != 0) {
                    str2 = geniePlusPurchasedBannerDisplay.bannerCTADisplayState;
                }
                if ((i & 4) != 0) {
                    str3 = geniePlusPurchasedBannerDisplay.purchasedFooterDisplayState;
                }
                return geniePlusPurchasedBannerDisplay.copy(str, str2, str3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBannerBookingSelectionDisplayState() {
                return this.bannerBookingSelectionDisplayState;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBannerCTADisplayState() {
                return this.bannerCTADisplayState;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPurchasedFooterDisplayState() {
                return this.purchasedFooterDisplayState;
            }

            @NotNull
            public final GeniePlusPurchasedBannerDisplay copy(@NotNull String bannerBookingSelectionDisplayState, @NotNull String bannerCTADisplayState, @NotNull String purchasedFooterDisplayState) {
                Intrinsics.checkNotNullParameter(bannerBookingSelectionDisplayState, "bannerBookingSelectionDisplayState");
                Intrinsics.checkNotNullParameter(bannerCTADisplayState, "bannerCTADisplayState");
                Intrinsics.checkNotNullParameter(purchasedFooterDisplayState, "purchasedFooterDisplayState");
                return new GeniePlusPurchasedBannerDisplay(bannerBookingSelectionDisplayState, bannerCTADisplayState, purchasedFooterDisplayState);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeniePlusPurchasedBannerDisplay)) {
                    return false;
                }
                GeniePlusPurchasedBannerDisplay geniePlusPurchasedBannerDisplay = (GeniePlusPurchasedBannerDisplay) other;
                return Intrinsics.areEqual(this.bannerBookingSelectionDisplayState, geniePlusPurchasedBannerDisplay.bannerBookingSelectionDisplayState) && Intrinsics.areEqual(this.bannerCTADisplayState, geniePlusPurchasedBannerDisplay.bannerCTADisplayState) && Intrinsics.areEqual(this.purchasedFooterDisplayState, geniePlusPurchasedBannerDisplay.purchasedFooterDisplayState);
            }

            @NotNull
            public final String getBannerBookingSelectionDisplayState() {
                return this.bannerBookingSelectionDisplayState;
            }

            @NotNull
            public final String getBannerCTADisplayState() {
                return this.bannerCTADisplayState;
            }

            @NotNull
            public final String getPurchasedFooterDisplayState() {
                return this.purchasedFooterDisplayState;
            }

            public int hashCode() {
                return (((this.bannerBookingSelectionDisplayState.hashCode() * 31) + this.bannerCTADisplayState.hashCode()) * 31) + this.purchasedFooterDisplayState.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeniePlusPurchasedBannerDisplay(bannerBookingSelectionDisplayState=" + this.bannerBookingSelectionDisplayState + ", bannerCTADisplayState=" + this.bannerCTADisplayState + ", purchasedFooterDisplayState=" + this.purchasedFooterDisplayState + ")";
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeniePlusBannerDisplayDomainV2(boolean z, @Nullable GeniePlusBannerState geniePlusBannerState, @Nullable String str, @Nullable String str2, @Nullable Float f, @Nullable Map<String, ? extends ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain> map) {
        this.isBannerPurchased = z;
        this.geniePlusBannerState = geniePlusBannerState;
        this.bannerDisplayTime = str;
        this.bannerDisplayPrice = str2;
        this.bannerRawPrice = f;
        this.tipBoardDynamicValue = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeniePlusBannerDisplayDomainV2 copy$default(GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2, boolean z, GeniePlusBannerState geniePlusBannerState, String str, String str2, Float f, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            z = geniePlusBannerDisplayDomainV2.isBannerPurchased;
        }
        if ((i & 2) != 0) {
            geniePlusBannerState = geniePlusBannerDisplayDomainV2.geniePlusBannerState;
        }
        if ((i & 4) != 0) {
            str = geniePlusBannerDisplayDomainV2.bannerDisplayTime;
        }
        if ((i & 8) != 0) {
            str2 = geniePlusBannerDisplayDomainV2.bannerDisplayPrice;
        }
        if ((i & 16) != 0) {
            f = geniePlusBannerDisplayDomainV2.bannerRawPrice;
        }
        if ((i & 32) != 0) {
            map = geniePlusBannerDisplayDomainV2.tipBoardDynamicValue;
        }
        Float f2 = f;
        Map map2 = map;
        return geniePlusBannerDisplayDomainV2.copy(z, geniePlusBannerState, str, str2, f2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsBannerPurchased() {
        return this.isBannerPurchased;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeniePlusBannerState getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBannerDisplayTime() {
        return this.bannerDisplayTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBannerDisplayPrice() {
        return this.bannerDisplayPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getBannerRawPrice() {
        return this.bannerRawPrice;
    }

    @Nullable
    public final Map<String, ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain> component6() {
        return this.tipBoardDynamicValue;
    }

    @NotNull
    public final GeniePlusBannerDisplayDomainV2 copy(boolean isBannerPurchased, @Nullable GeniePlusBannerState geniePlusBannerState, @Nullable String bannerDisplayTime, @Nullable String bannerDisplayPrice, @Nullable Float bannerRawPrice, @Nullable Map<String, ? extends ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain> tipBoardDynamicValue) {
        return new GeniePlusBannerDisplayDomainV2(isBannerPurchased, geniePlusBannerState, bannerDisplayTime, bannerDisplayPrice, bannerRawPrice, tipBoardDynamicValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusBannerDisplayDomainV2)) {
            return false;
        }
        GeniePlusBannerDisplayDomainV2 geniePlusBannerDisplayDomainV2 = (GeniePlusBannerDisplayDomainV2) other;
        return this.isBannerPurchased == geniePlusBannerDisplayDomainV2.isBannerPurchased && Intrinsics.areEqual(this.geniePlusBannerState, geniePlusBannerDisplayDomainV2.geniePlusBannerState) && Intrinsics.areEqual(this.bannerDisplayTime, geniePlusBannerDisplayDomainV2.bannerDisplayTime) && Intrinsics.areEqual(this.bannerDisplayPrice, geniePlusBannerDisplayDomainV2.bannerDisplayPrice) && Intrinsics.areEqual(this.bannerRawPrice, geniePlusBannerDisplayDomainV2.bannerRawPrice) && Intrinsics.areEqual(this.tipBoardDynamicValue, geniePlusBannerDisplayDomainV2.tipBoardDynamicValue);
    }

    @Nullable
    public final String getBannerDisplayPrice() {
        return this.bannerDisplayPrice;
    }

    @Nullable
    public final String getBannerDisplayTime() {
        return this.bannerDisplayTime;
    }

    @Nullable
    public final Float getBannerRawPrice() {
        return this.bannerRawPrice;
    }

    @Nullable
    public final GeniePlusBannerState getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    public final Map<String, ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain> getTipBoardDynamicValue() {
        return this.tipBoardDynamicValue;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isBannerPurchased) * 31;
        GeniePlusBannerState geniePlusBannerState = this.geniePlusBannerState;
        int iHashCode2 = (iHashCode + (geniePlusBannerState == null ? 0 : geniePlusBannerState.hashCode())) * 31;
        String str = this.bannerDisplayTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bannerDisplayPrice;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.bannerRawPrice;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Map<String, ExperienceAvailabilityResponseToOrionExperienceMapper.DynamicValueDomain> map = this.tipBoardDynamicValue;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final boolean isBannerPurchased() {
        return this.isBannerPurchased;
    }

    @NotNull
    public String toString() {
        return "GeniePlusBannerDisplayDomainV2(isBannerPurchased=" + this.isBannerPurchased + ", geniePlusBannerState=" + this.geniePlusBannerState + ", bannerDisplayTime=" + this.bannerDisplayTime + ", bannerDisplayPrice=" + this.bannerDisplayPrice + ", bannerRawPrice=" + this.bannerRawPrice + ", tipBoardDynamicValue=" + this.tipBoardDynamicValue + ")";
    }
}
