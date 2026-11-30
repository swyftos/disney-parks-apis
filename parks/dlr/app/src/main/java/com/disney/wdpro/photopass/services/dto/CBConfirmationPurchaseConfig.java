package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;", "Ljava/io/Serializable;", "withResetEntryPoint", "", "confirmationSections", "", "", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;)V", "getWithResetEntryPoint", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConfirmationSections", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;", "equals", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBConfirmationPurchaseConfig implements Serializable {

    @Nullable
    private final List<String> confirmationSections;

    @Nullable
    private final Boolean withResetEntryPoint;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBConfirmationPurchaseConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBConfirmationPurchaseConfig copy$default(CBConfirmationPurchaseConfig cBConfirmationPurchaseConfig, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = cBConfirmationPurchaseConfig.withResetEntryPoint;
        }
        if ((i & 2) != 0) {
            list = cBConfirmationPurchaseConfig.confirmationSections;
        }
        return cBConfirmationPurchaseConfig.copy(bool, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getWithResetEntryPoint() {
        return this.withResetEntryPoint;
    }

    @Nullable
    public final List<String> component2() {
        return this.confirmationSections;
    }

    @NotNull
    public final CBConfirmationPurchaseConfig copy(@JsonProperty("withResetEntryPoint") @Nullable Boolean withResetEntryPoint, @JsonProperty("confirmationSections") @Nullable List<String> confirmationSections) {
        return new CBConfirmationPurchaseConfig(withResetEntryPoint, confirmationSections);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBConfirmationPurchaseConfig)) {
            return false;
        }
        CBConfirmationPurchaseConfig cBConfirmationPurchaseConfig = (CBConfirmationPurchaseConfig) other;
        return Intrinsics.areEqual(this.withResetEntryPoint, cBConfirmationPurchaseConfig.withResetEntryPoint) && Intrinsics.areEqual(this.confirmationSections, cBConfirmationPurchaseConfig.confirmationSections);
    }

    @Nullable
    public final List<String> getConfirmationSections() {
        return this.confirmationSections;
    }

    @Nullable
    public final Boolean getWithResetEntryPoint() {
        return this.withResetEntryPoint;
    }

    public int hashCode() {
        Boolean bool = this.withResetEntryPoint;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.confirmationSections;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBConfirmationPurchaseConfig(withResetEntryPoint=" + this.withResetEntryPoint + ", confirmationSections=" + this.confirmationSections + ")";
    }

    @JsonCreator
    public CBConfirmationPurchaseConfig(@JsonProperty("withResetEntryPoint") @Nullable Boolean bool, @JsonProperty("confirmationSections") @Nullable List<String> list) {
        this.withResetEntryPoint = bool;
        this.confirmationSections = list;
    }

    public /* synthetic */ CBConfirmationPurchaseConfig(Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : list);
    }
}
