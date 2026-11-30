package com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent;", "", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "basketLimit", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;I)V", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "getBasketLimit", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "OrionSelectGuestsV2ErrorBannerContent", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusV2PartySelectionScreenContent {

    @NotNull
    private static final String COUNT_PLACEHOLDER = "{count}";
    public static final int MAX_ITEMS_IN_BASKET = 20;

    @NotNull
    private static final String SELECTED_COUNT_PLACEHOLDER = "{selectedCount}";
    private final int basketLimit;

    @NotNull
    private final OrionSelectGuestsV2ErrorBannerContent errorBanners;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "", "purchaseTransactionLimit", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "purchaseTransactionLimitWithItemsInBasket", "serviceError", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;)V", "getPurchaseTransactionLimit", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "getPurchaseTransactionLimitWithItemsInBasket", "getServiceError", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectGuestsV2ErrorBannerContent {

        @NotNull
        private final OrionErrorBannerScreenContent purchaseTransactionLimit;

        @NotNull
        private final OrionErrorBannerScreenContent purchaseTransactionLimitWithItemsInBasket;

        @NotNull
        private final OrionErrorBannerScreenContent serviceError;

        public OrionSelectGuestsV2ErrorBannerContent(@NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent, @NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent2, @NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent3) {
            Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent, "purchaseTransactionLimit");
            Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent2, "purchaseTransactionLimitWithItemsInBasket");
            Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent3, "serviceError");
            this.purchaseTransactionLimit = orionErrorBannerScreenContent;
            this.purchaseTransactionLimitWithItemsInBasket = orionErrorBannerScreenContent2;
            this.serviceError = orionErrorBannerScreenContent3;
        }

        public static /* synthetic */ OrionSelectGuestsV2ErrorBannerContent copy$default(OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent, OrionErrorBannerScreenContent orionErrorBannerScreenContent, OrionErrorBannerScreenContent orionErrorBannerScreenContent2, OrionErrorBannerScreenContent orionErrorBannerScreenContent3, int i, Object obj) {
            if ((i & 1) != 0) {
                orionErrorBannerScreenContent = orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimit;
            }
            if ((i & 2) != 0) {
                orionErrorBannerScreenContent2 = orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimitWithItemsInBasket;
            }
            if ((i & 4) != 0) {
                orionErrorBannerScreenContent3 = orionSelectGuestsV2ErrorBannerContent.serviceError;
            }
            return orionSelectGuestsV2ErrorBannerContent.copy(orionErrorBannerScreenContent, orionErrorBannerScreenContent2, orionErrorBannerScreenContent3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimit() {
            return this.purchaseTransactionLimit;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimitWithItemsInBasket() {
            return this.purchaseTransactionLimitWithItemsInBasket;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionErrorBannerScreenContent getServiceError() {
            return this.serviceError;
        }

        @NotNull
        public final OrionSelectGuestsV2ErrorBannerContent copy(@NotNull OrionErrorBannerScreenContent purchaseTransactionLimit, @NotNull OrionErrorBannerScreenContent purchaseTransactionLimitWithItemsInBasket, @NotNull OrionErrorBannerScreenContent serviceError) {
            Intrinsics.checkNotNullParameter(purchaseTransactionLimit, "purchaseTransactionLimit");
            Intrinsics.checkNotNullParameter(purchaseTransactionLimitWithItemsInBasket, "purchaseTransactionLimitWithItemsInBasket");
            Intrinsics.checkNotNullParameter(serviceError, "serviceError");
            return new OrionSelectGuestsV2ErrorBannerContent(purchaseTransactionLimit, purchaseTransactionLimitWithItemsInBasket, serviceError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSelectGuestsV2ErrorBannerContent)) {
                return false;
            }
            OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent = (OrionSelectGuestsV2ErrorBannerContent) other;
            return Intrinsics.areEqual(this.purchaseTransactionLimit, orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimit) && Intrinsics.areEqual(this.purchaseTransactionLimitWithItemsInBasket, orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimitWithItemsInBasket) && Intrinsics.areEqual(this.serviceError, orionSelectGuestsV2ErrorBannerContent.serviceError);
        }

        @NotNull
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimit() {
            return this.purchaseTransactionLimit;
        }

        @NotNull
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimitWithItemsInBasket() {
            return this.purchaseTransactionLimitWithItemsInBasket;
        }

        @NotNull
        public final OrionErrorBannerScreenContent getServiceError() {
            return this.serviceError;
        }

        public int hashCode() {
            return (((this.purchaseTransactionLimit.hashCode() * 31) + this.purchaseTransactionLimitWithItemsInBasket.hashCode()) * 31) + this.serviceError.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionSelectGuestsV2ErrorBannerContent(purchaseTransactionLimit=" + this.purchaseTransactionLimit + ", purchaseTransactionLimitWithItemsInBasket=" + this.purchaseTransactionLimitWithItemsInBasket + ", serviceError=" + this.serviceError + ")";
        }
    }

    public OrionGeniePlusV2PartySelectionScreenContent(@NotNull OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent, int i) {
        Intrinsics.checkNotNullParameter(orionSelectGuestsV2ErrorBannerContent, "errorBanners");
        this.errorBanners = orionSelectGuestsV2ErrorBannerContent;
        this.basketLimit = i;
    }

    public static /* synthetic */ OrionGeniePlusV2PartySelectionScreenContent copy$default(OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            orionSelectGuestsV2ErrorBannerContent = orionGeniePlusV2PartySelectionScreenContent.errorBanners;
        }
        if ((i2 & 2) != 0) {
            i = orionGeniePlusV2PartySelectionScreenContent.basketLimit;
        }
        return orionGeniePlusV2PartySelectionScreenContent.copy(orionSelectGuestsV2ErrorBannerContent, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionSelectGuestsV2ErrorBannerContent getErrorBanners() {
        return this.errorBanners;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBasketLimit() {
        return this.basketLimit;
    }

    @NotNull
    public final OrionGeniePlusV2PartySelectionScreenContent copy(@NotNull OrionSelectGuestsV2ErrorBannerContent errorBanners, int basketLimit) {
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        return new OrionGeniePlusV2PartySelectionScreenContent(errorBanners, basketLimit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusV2PartySelectionScreenContent)) {
            return false;
        }
        OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = (OrionGeniePlusV2PartySelectionScreenContent) other;
        return Intrinsics.areEqual(this.errorBanners, orionGeniePlusV2PartySelectionScreenContent.errorBanners) && this.basketLimit == orionGeniePlusV2PartySelectionScreenContent.basketLimit;
    }

    public final int getBasketLimit() {
        return this.basketLimit;
    }

    @NotNull
    public final OrionSelectGuestsV2ErrorBannerContent getErrorBanners() {
        return this.errorBanners;
    }

    public int hashCode() {
        return (this.errorBanners.hashCode() * 31) + Integer.hashCode(this.basketLimit);
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusV2PartySelectionScreenContent(errorBanners=" + this.errorBanners + ", basketLimit=" + this.basketLimit + ")";
    }
}
