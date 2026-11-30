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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBSupportedPaymentsMethods;", "Ljava/io/Serializable;", "accessibility", "", "cardAssetIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAccessibility", "()Ljava/lang/String;", "getCardAssetIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBSupportedPaymentsMethods implements Serializable {

    @Nullable
    private final String accessibility;

    @Nullable
    private final List<String> cardAssetIds;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBSupportedPaymentsMethods() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBSupportedPaymentsMethods copy$default(CBSupportedPaymentsMethods cBSupportedPaymentsMethods, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBSupportedPaymentsMethods.accessibility;
        }
        if ((i & 2) != 0) {
            list = cBSupportedPaymentsMethods.cardAssetIds;
        }
        return cBSupportedPaymentsMethods.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final List<String> component2() {
        return this.cardAssetIds;
    }

    @NotNull
    public final CBSupportedPaymentsMethods copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("cardAssetIds") @Nullable List<String> cardAssetIds) {
        return new CBSupportedPaymentsMethods(accessibility, cardAssetIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBSupportedPaymentsMethods)) {
            return false;
        }
        CBSupportedPaymentsMethods cBSupportedPaymentsMethods = (CBSupportedPaymentsMethods) other;
        return Intrinsics.areEqual(this.accessibility, cBSupportedPaymentsMethods.accessibility) && Intrinsics.areEqual(this.cardAssetIds, cBSupportedPaymentsMethods.cardAssetIds);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final List<String> getCardAssetIds() {
        return this.cardAssetIds;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.cardAssetIds;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBSupportedPaymentsMethods(accessibility=" + this.accessibility + ", cardAssetIds=" + this.cardAssetIds + ")";
    }

    @JsonCreator
    public CBSupportedPaymentsMethods(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("cardAssetIds") @Nullable List<String> list) {
        this.accessibility = str;
        this.cardAssetIds = list;
    }

    public /* synthetic */ CBSupportedPaymentsMethods(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
    }
}
