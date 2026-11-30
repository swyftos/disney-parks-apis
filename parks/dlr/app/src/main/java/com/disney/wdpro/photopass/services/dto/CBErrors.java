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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBErrors;", "Ljava/io/Serializable;", "declinedPaymentError", "Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;", "generalPaymentError", "genericErrorBanner", "Lcom/disney/wdpro/photopass/services/dto/CBGenericError;", "underAgeErrorBanner", "ontarioPaymentError", "usPaymentError", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;Lcom/disney/wdpro/photopass/services/dto/CBGenericError;Lcom/disney/wdpro/photopass/services/dto/CBGenericError;Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;)V", "getDeclinedPaymentError", "()Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;", "getGeneralPaymentError", "getGenericErrorBanner", "()Lcom/disney/wdpro/photopass/services/dto/CBGenericError;", "getUnderAgeErrorBanner", "getOntarioPaymentError", "getUsPaymentError", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBErrors implements Serializable {

    @Nullable
    private final CBPaymentError declinedPaymentError;

    @Nullable
    private final CBPaymentError generalPaymentError;

    @Nullable
    private final CBGenericError genericErrorBanner;

    @Nullable
    private final CBPaymentError ontarioPaymentError;

    @Nullable
    private final CBGenericError underAgeErrorBanner;

    @Nullable
    private final CBPaymentError usPaymentError;

    @JsonCreator
    public CBErrors() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CBErrors copy$default(CBErrors cBErrors, CBPaymentError cBPaymentError, CBPaymentError cBPaymentError2, CBGenericError cBGenericError, CBGenericError cBGenericError2, CBPaymentError cBPaymentError3, CBPaymentError cBPaymentError4, int i, Object obj) {
        if ((i & 1) != 0) {
            cBPaymentError = cBErrors.declinedPaymentError;
        }
        if ((i & 2) != 0) {
            cBPaymentError2 = cBErrors.generalPaymentError;
        }
        if ((i & 4) != 0) {
            cBGenericError = cBErrors.genericErrorBanner;
        }
        if ((i & 8) != 0) {
            cBGenericError2 = cBErrors.underAgeErrorBanner;
        }
        if ((i & 16) != 0) {
            cBPaymentError3 = cBErrors.ontarioPaymentError;
        }
        if ((i & 32) != 0) {
            cBPaymentError4 = cBErrors.usPaymentError;
        }
        CBPaymentError cBPaymentError5 = cBPaymentError3;
        CBPaymentError cBPaymentError6 = cBPaymentError4;
        return cBErrors.copy(cBPaymentError, cBPaymentError2, cBGenericError, cBGenericError2, cBPaymentError5, cBPaymentError6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBPaymentError getDeclinedPaymentError() {
        return this.declinedPaymentError;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBPaymentError getGeneralPaymentError() {
        return this.generalPaymentError;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBGenericError getGenericErrorBanner() {
        return this.genericErrorBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBGenericError getUnderAgeErrorBanner() {
        return this.underAgeErrorBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBPaymentError getOntarioPaymentError() {
        return this.ontarioPaymentError;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBPaymentError getUsPaymentError() {
        return this.usPaymentError;
    }

    @NotNull
    public final CBErrors copy(@JsonProperty("declinedPaymentError") @Nullable CBPaymentError declinedPaymentError, @JsonProperty("generalPaymentError") @Nullable CBPaymentError generalPaymentError, @JsonProperty("genericErrorBanner") @Nullable CBGenericError genericErrorBanner, @JsonProperty("underAgeErrorBanner") @Nullable CBGenericError underAgeErrorBanner, @JsonProperty("ontarioPaymentError") @Nullable CBPaymentError ontarioPaymentError, @JsonProperty("usPaymentError") @Nullable CBPaymentError usPaymentError) {
        return new CBErrors(declinedPaymentError, generalPaymentError, genericErrorBanner, underAgeErrorBanner, ontarioPaymentError, usPaymentError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBErrors)) {
            return false;
        }
        CBErrors cBErrors = (CBErrors) other;
        return Intrinsics.areEqual(this.declinedPaymentError, cBErrors.declinedPaymentError) && Intrinsics.areEqual(this.generalPaymentError, cBErrors.generalPaymentError) && Intrinsics.areEqual(this.genericErrorBanner, cBErrors.genericErrorBanner) && Intrinsics.areEqual(this.underAgeErrorBanner, cBErrors.underAgeErrorBanner) && Intrinsics.areEqual(this.ontarioPaymentError, cBErrors.ontarioPaymentError) && Intrinsics.areEqual(this.usPaymentError, cBErrors.usPaymentError);
    }

    @Nullable
    public final CBPaymentError getDeclinedPaymentError() {
        return this.declinedPaymentError;
    }

    @Nullable
    public final CBPaymentError getGeneralPaymentError() {
        return this.generalPaymentError;
    }

    @Nullable
    public final CBGenericError getGenericErrorBanner() {
        return this.genericErrorBanner;
    }

    @Nullable
    public final CBPaymentError getOntarioPaymentError() {
        return this.ontarioPaymentError;
    }

    @Nullable
    public final CBGenericError getUnderAgeErrorBanner() {
        return this.underAgeErrorBanner;
    }

    @Nullable
    public final CBPaymentError getUsPaymentError() {
        return this.usPaymentError;
    }

    public int hashCode() {
        CBPaymentError cBPaymentError = this.declinedPaymentError;
        int iHashCode = (cBPaymentError == null ? 0 : cBPaymentError.hashCode()) * 31;
        CBPaymentError cBPaymentError2 = this.generalPaymentError;
        int iHashCode2 = (iHashCode + (cBPaymentError2 == null ? 0 : cBPaymentError2.hashCode())) * 31;
        CBGenericError cBGenericError = this.genericErrorBanner;
        int iHashCode3 = (iHashCode2 + (cBGenericError == null ? 0 : cBGenericError.hashCode())) * 31;
        CBGenericError cBGenericError2 = this.underAgeErrorBanner;
        int iHashCode4 = (iHashCode3 + (cBGenericError2 == null ? 0 : cBGenericError2.hashCode())) * 31;
        CBPaymentError cBPaymentError3 = this.ontarioPaymentError;
        int iHashCode5 = (iHashCode4 + (cBPaymentError3 == null ? 0 : cBPaymentError3.hashCode())) * 31;
        CBPaymentError cBPaymentError4 = this.usPaymentError;
        return iHashCode5 + (cBPaymentError4 != null ? cBPaymentError4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBErrors(declinedPaymentError=" + this.declinedPaymentError + ", generalPaymentError=" + this.generalPaymentError + ", genericErrorBanner=" + this.genericErrorBanner + ", underAgeErrorBanner=" + this.underAgeErrorBanner + ", ontarioPaymentError=" + this.ontarioPaymentError + ", usPaymentError=" + this.usPaymentError + ")";
    }

    @JsonCreator
    public CBErrors(@JsonProperty("declinedPaymentError") @Nullable CBPaymentError cBPaymentError, @JsonProperty("generalPaymentError") @Nullable CBPaymentError cBPaymentError2, @JsonProperty("genericErrorBanner") @Nullable CBGenericError cBGenericError, @JsonProperty("underAgeErrorBanner") @Nullable CBGenericError cBGenericError2, @JsonProperty("ontarioPaymentError") @Nullable CBPaymentError cBPaymentError3, @JsonProperty("usPaymentError") @Nullable CBPaymentError cBPaymentError4) {
        this.declinedPaymentError = cBPaymentError;
        this.generalPaymentError = cBPaymentError2;
        this.genericErrorBanner = cBGenericError;
        this.underAgeErrorBanner = cBGenericError2;
        this.ontarioPaymentError = cBPaymentError3;
        this.usPaymentError = cBPaymentError4;
    }

    public /* synthetic */ CBErrors(CBPaymentError cBPaymentError, CBPaymentError cBPaymentError2, CBGenericError cBGenericError, CBGenericError cBGenericError2, CBPaymentError cBPaymentError3, CBPaymentError cBPaymentError4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBPaymentError, (i & 2) != 0 ? null : cBPaymentError2, (i & 4) != 0 ? null : cBGenericError, (i & 8) != 0 ? null : cBGenericError2, (i & 16) != 0 ? null : cBPaymentError3, (i & 32) != 0 ? null : cBPaymentError4);
    }
}
