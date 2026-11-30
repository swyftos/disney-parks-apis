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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\b\u0007\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\\\u0010\u001c\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;", "Ljava/io/Serializable;", "reviewPurchaseSections", "", "", "withAssignTickets", "", "withErrorBannerRetryButton", "withResetEntryPoint", "withResetFlowEnabled", "withResidencyValidation", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getReviewPurchaseSections", "()Ljava/util/List;", "getWithAssignTickets", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWithErrorBannerRetryButton", "getWithResetEntryPoint", "getWithResetFlowEnabled", "getWithResidencyValidation", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;", "equals", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBReviewPurchaseSections implements Serializable {

    @Nullable
    private final List<String> reviewPurchaseSections;

    @Nullable
    private final Boolean withAssignTickets;

    @Nullable
    private final Boolean withErrorBannerRetryButton;

    @Nullable
    private final Boolean withResetEntryPoint;

    @Nullable
    private final Boolean withResetFlowEnabled;

    @Nullable
    private final Boolean withResidencyValidation;

    @JsonCreator
    public CBReviewPurchaseSections() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBReviewPurchaseSections copy$default(CBReviewPurchaseSections cBReviewPurchaseSections, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cBReviewPurchaseSections.reviewPurchaseSections;
        }
        if ((i & 2) != 0) {
            bool = cBReviewPurchaseSections.withAssignTickets;
        }
        if ((i & 4) != 0) {
            bool2 = cBReviewPurchaseSections.withErrorBannerRetryButton;
        }
        if ((i & 8) != 0) {
            bool3 = cBReviewPurchaseSections.withResetEntryPoint;
        }
        if ((i & 16) != 0) {
            bool4 = cBReviewPurchaseSections.withResetFlowEnabled;
        }
        if ((i & 32) != 0) {
            bool5 = cBReviewPurchaseSections.withResidencyValidation;
        }
        Boolean bool6 = bool4;
        Boolean bool7 = bool5;
        return cBReviewPurchaseSections.copy(list, bool, bool2, bool3, bool6, bool7);
    }

    @Nullable
    public final List<String> component1() {
        return this.reviewPurchaseSections;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getWithAssignTickets() {
        return this.withAssignTickets;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getWithErrorBannerRetryButton() {
        return this.withErrorBannerRetryButton;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getWithResetEntryPoint() {
        return this.withResetEntryPoint;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getWithResetFlowEnabled() {
        return this.withResetFlowEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getWithResidencyValidation() {
        return this.withResidencyValidation;
    }

    @NotNull
    public final CBReviewPurchaseSections copy(@JsonProperty("reviewPurchaseSections") @Nullable List<String> reviewPurchaseSections, @JsonProperty("withAssignTickets") @Nullable Boolean withAssignTickets, @JsonProperty("withErrorBannerRetryButton") @Nullable Boolean withErrorBannerRetryButton, @JsonProperty("withResetEntryPoint") @Nullable Boolean withResetEntryPoint, @JsonProperty("withResetFlowEnabled") @Nullable Boolean withResetFlowEnabled, @JsonProperty("withResidencyValidation") @Nullable Boolean withResidencyValidation) {
        return new CBReviewPurchaseSections(reviewPurchaseSections, withAssignTickets, withErrorBannerRetryButton, withResetEntryPoint, withResetFlowEnabled, withResidencyValidation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBReviewPurchaseSections)) {
            return false;
        }
        CBReviewPurchaseSections cBReviewPurchaseSections = (CBReviewPurchaseSections) other;
        return Intrinsics.areEqual(this.reviewPurchaseSections, cBReviewPurchaseSections.reviewPurchaseSections) && Intrinsics.areEqual(this.withAssignTickets, cBReviewPurchaseSections.withAssignTickets) && Intrinsics.areEqual(this.withErrorBannerRetryButton, cBReviewPurchaseSections.withErrorBannerRetryButton) && Intrinsics.areEqual(this.withResetEntryPoint, cBReviewPurchaseSections.withResetEntryPoint) && Intrinsics.areEqual(this.withResetFlowEnabled, cBReviewPurchaseSections.withResetFlowEnabled) && Intrinsics.areEqual(this.withResidencyValidation, cBReviewPurchaseSections.withResidencyValidation);
    }

    @Nullable
    public final List<String> getReviewPurchaseSections() {
        return this.reviewPurchaseSections;
    }

    @Nullable
    public final Boolean getWithAssignTickets() {
        return this.withAssignTickets;
    }

    @Nullable
    public final Boolean getWithErrorBannerRetryButton() {
        return this.withErrorBannerRetryButton;
    }

    @Nullable
    public final Boolean getWithResetEntryPoint() {
        return this.withResetEntryPoint;
    }

    @Nullable
    public final Boolean getWithResetFlowEnabled() {
        return this.withResetFlowEnabled;
    }

    @Nullable
    public final Boolean getWithResidencyValidation() {
        return this.withResidencyValidation;
    }

    public int hashCode() {
        List<String> list = this.reviewPurchaseSections;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.withAssignTickets;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.withErrorBannerRetryButton;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.withResetEntryPoint;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.withResetFlowEnabled;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.withResidencyValidation;
        return iHashCode5 + (bool5 != null ? bool5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBReviewPurchaseSections(reviewPurchaseSections=" + this.reviewPurchaseSections + ", withAssignTickets=" + this.withAssignTickets + ", withErrorBannerRetryButton=" + this.withErrorBannerRetryButton + ", withResetEntryPoint=" + this.withResetEntryPoint + ", withResetFlowEnabled=" + this.withResetFlowEnabled + ", withResidencyValidation=" + this.withResidencyValidation + ")";
    }

    @JsonCreator
    public CBReviewPurchaseSections(@JsonProperty("reviewPurchaseSections") @Nullable List<String> list, @JsonProperty("withAssignTickets") @Nullable Boolean bool, @JsonProperty("withErrorBannerRetryButton") @Nullable Boolean bool2, @JsonProperty("withResetEntryPoint") @Nullable Boolean bool3, @JsonProperty("withResetFlowEnabled") @Nullable Boolean bool4, @JsonProperty("withResidencyValidation") @Nullable Boolean bool5) {
        this.reviewPurchaseSections = list;
        this.withAssignTickets = bool;
        this.withErrorBannerRetryButton = bool2;
        this.withResetEntryPoint = bool3;
        this.withResetFlowEnabled = bool4;
        this.withResidencyValidation = bool5;
    }

    public /* synthetic */ CBReviewPurchaseSections(List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : bool3, (i & 16) != 0 ? null : bool4, (i & 32) != 0 ? null : bool5);
    }
}
