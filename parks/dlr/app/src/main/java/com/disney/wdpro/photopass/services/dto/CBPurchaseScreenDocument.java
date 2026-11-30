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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPurchaseScreenDocument;", "Ljava/io/Serializable;", "lalPurchaseFlow", "Lcom/disney/wdpro/photopass/services/dto/CBPurchaseFlow;", "exitPurchaseCTA", "Lcom/disney/wdpro/photopass/services/dto/CBExitPurchaseAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBPurchaseFlow;Lcom/disney/wdpro/photopass/services/dto/CBExitPurchaseAnalytics;)V", "getLalPurchaseFlow", "()Lcom/disney/wdpro/photopass/services/dto/CBPurchaseFlow;", "getExitPurchaseCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBExitPurchaseAnalytics;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPurchaseScreenDocument implements Serializable {

    @Nullable
    private final CBExitPurchaseAnalytics exitPurchaseCTA;

    @Nullable
    private final CBPurchaseFlow lalPurchaseFlow;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBPurchaseScreenDocument() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBPurchaseScreenDocument copy$default(CBPurchaseScreenDocument cBPurchaseScreenDocument, CBPurchaseFlow cBPurchaseFlow, CBExitPurchaseAnalytics cBExitPurchaseAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBPurchaseFlow = cBPurchaseScreenDocument.lalPurchaseFlow;
        }
        if ((i & 2) != 0) {
            cBExitPurchaseAnalytics = cBPurchaseScreenDocument.exitPurchaseCTA;
        }
        return cBPurchaseScreenDocument.copy(cBPurchaseFlow, cBExitPurchaseAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBPurchaseFlow getLalPurchaseFlow() {
        return this.lalPurchaseFlow;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBExitPurchaseAnalytics getExitPurchaseCTA() {
        return this.exitPurchaseCTA;
    }

    @NotNull
    public final CBPurchaseScreenDocument copy(@JsonProperty("lalPurchaseFlow") @Nullable CBPurchaseFlow lalPurchaseFlow, @JsonProperty("exitPurchaseCTA") @Nullable CBExitPurchaseAnalytics exitPurchaseCTA) {
        return new CBPurchaseScreenDocument(lalPurchaseFlow, exitPurchaseCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPurchaseScreenDocument)) {
            return false;
        }
        CBPurchaseScreenDocument cBPurchaseScreenDocument = (CBPurchaseScreenDocument) other;
        return Intrinsics.areEqual(this.lalPurchaseFlow, cBPurchaseScreenDocument.lalPurchaseFlow) && Intrinsics.areEqual(this.exitPurchaseCTA, cBPurchaseScreenDocument.exitPurchaseCTA);
    }

    @Nullable
    public final CBExitPurchaseAnalytics getExitPurchaseCTA() {
        return this.exitPurchaseCTA;
    }

    @Nullable
    public final CBPurchaseFlow getLalPurchaseFlow() {
        return this.lalPurchaseFlow;
    }

    public int hashCode() {
        CBPurchaseFlow cBPurchaseFlow = this.lalPurchaseFlow;
        int iHashCode = (cBPurchaseFlow == null ? 0 : cBPurchaseFlow.hashCode()) * 31;
        CBExitPurchaseAnalytics cBExitPurchaseAnalytics = this.exitPurchaseCTA;
        return iHashCode + (cBExitPurchaseAnalytics != null ? cBExitPurchaseAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPurchaseScreenDocument(lalPurchaseFlow=" + this.lalPurchaseFlow + ", exitPurchaseCTA=" + this.exitPurchaseCTA + ")";
    }

    @JsonCreator
    public CBPurchaseScreenDocument(@JsonProperty("lalPurchaseFlow") @Nullable CBPurchaseFlow cBPurchaseFlow, @JsonProperty("exitPurchaseCTA") @Nullable CBExitPurchaseAnalytics cBExitPurchaseAnalytics) {
        this.lalPurchaseFlow = cBPurchaseFlow;
        this.exitPurchaseCTA = cBExitPurchaseAnalytics;
    }

    public /* synthetic */ CBPurchaseScreenDocument(CBPurchaseFlow cBPurchaseFlow, CBExitPurchaseAnalytics cBExitPurchaseAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBPurchaseFlow, (i & 2) != 0 ? null : cBExitPurchaseAnalytics);
    }
}
