package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPurchaseFlow;", "Ljava/io/Serializable;", "loadingScreen", "Lcom/disney/wdpro/photopass/services/dto/CBLoadingScreen;", "commerceCheckoutConfig", "Lcom/disney/wdpro/photopass/services/dto/CBCommerceCheckoutConfig;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBLoadingScreen;Lcom/disney/wdpro/photopass/services/dto/CBCommerceCheckoutConfig;)V", "getLoadingScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBLoadingScreen;", "getCommerceCheckoutConfig", "()Lcom/disney/wdpro/photopass/services/dto/CBCommerceCheckoutConfig;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPurchaseFlow implements Serializable {

    @Nullable
    private final CBCommerceCheckoutConfig commerceCheckoutConfig;

    @Nullable
    private final CBLoadingScreen loadingScreen;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBPurchaseFlow() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBPurchaseFlow copy$default(CBPurchaseFlow cBPurchaseFlow, CBLoadingScreen cBLoadingScreen, CBCommerceCheckoutConfig cBCommerceCheckoutConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            cBLoadingScreen = cBPurchaseFlow.loadingScreen;
        }
        if ((i & 2) != 0) {
            cBCommerceCheckoutConfig = cBPurchaseFlow.commerceCheckoutConfig;
        }
        return cBPurchaseFlow.copy(cBLoadingScreen, cBCommerceCheckoutConfig);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBLoadingScreen getLoadingScreen() {
        return this.loadingScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBCommerceCheckoutConfig getCommerceCheckoutConfig() {
        return this.commerceCheckoutConfig;
    }

    @NotNull
    public final CBPurchaseFlow copy(@JsonProperty("loadingScreen") @Nullable CBLoadingScreen loadingScreen, @JsonProperty("commerceCheckoutConfig") @Nullable CBCommerceCheckoutConfig commerceCheckoutConfig) {
        return new CBPurchaseFlow(loadingScreen, commerceCheckoutConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPurchaseFlow)) {
            return false;
        }
        CBPurchaseFlow cBPurchaseFlow = (CBPurchaseFlow) other;
        return Intrinsics.areEqual(this.loadingScreen, cBPurchaseFlow.loadingScreen) && Intrinsics.areEqual(this.commerceCheckoutConfig, cBPurchaseFlow.commerceCheckoutConfig);
    }

    @Nullable
    public final CBCommerceCheckoutConfig getCommerceCheckoutConfig() {
        return this.commerceCheckoutConfig;
    }

    @Nullable
    public final CBLoadingScreen getLoadingScreen() {
        return this.loadingScreen;
    }

    public int hashCode() {
        CBLoadingScreen cBLoadingScreen = this.loadingScreen;
        int iHashCode = (cBLoadingScreen == null ? 0 : cBLoadingScreen.hashCode()) * 31;
        CBCommerceCheckoutConfig cBCommerceCheckoutConfig = this.commerceCheckoutConfig;
        return iHashCode + (cBCommerceCheckoutConfig != null ? cBCommerceCheckoutConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPurchaseFlow(loadingScreen=" + this.loadingScreen + ", commerceCheckoutConfig=" + this.commerceCheckoutConfig + ")";
    }

    @JsonCreator
    public CBPurchaseFlow(@JsonProperty("loadingScreen") @Nullable CBLoadingScreen cBLoadingScreen, @JsonProperty("commerceCheckoutConfig") @Nullable CBCommerceCheckoutConfig cBCommerceCheckoutConfig) {
        this.loadingScreen = cBLoadingScreen;
        this.commerceCheckoutConfig = cBCommerceCheckoutConfig;
    }

    public /* synthetic */ CBPurchaseFlow(CBLoadingScreen cBLoadingScreen, CBCommerceCheckoutConfig cBCommerceCheckoutConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBLoadingScreen, (i & 2) != 0 ? null : cBCommerceCheckoutConfig);
    }
}
