package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreen;", "Ljava/io/Serializable;", "conditions", "", "Lcom/disney/wdpro/photopass/services/dto/CBConditions;", "errorMessage", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "header", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "successMessage", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getConditions", "()Ljava/util/List;", "getErrorMessage", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getHeader", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "getSuccessMessage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBExpirationExtensionScreen implements Serializable {

    @NotNull
    private final List<CBConditions> conditions;

    @Nullable
    private final CBText errorMessage;

    @Nullable
    private final CBText header;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @Nullable
    private final CBText successMessage;

    @JsonCreator
    public CBExpirationExtensionScreen(@JsonProperty("conditions") @NotNull List<CBConditions> list, @JsonProperty("errorMessage") @Nullable CBText cBText, @JsonProperty("header") @Nullable CBText cBText2, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText3, @JsonProperty("successMessage") @Nullable CBText cBText4) {
        Intrinsics.checkNotNullParameter(list, "conditions");
        this.conditions = list;
        this.errorMessage = cBText;
        this.header = cBText2;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText3;
        this.successMessage = cBText4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBExpirationExtensionScreen copy$default(CBExpirationExtensionScreen cBExpirationExtensionScreen, List list, CBText cBText, CBText cBText2, CBAnalytics cBAnalytics, CBText cBText3, CBText cBText4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cBExpirationExtensionScreen.conditions;
        }
        if ((i & 2) != 0) {
            cBText = cBExpirationExtensionScreen.errorMessage;
        }
        if ((i & 4) != 0) {
            cBText2 = cBExpirationExtensionScreen.header;
        }
        if ((i & 8) != 0) {
            cBAnalytics = cBExpirationExtensionScreen.screenAnalytics;
        }
        if ((i & 16) != 0) {
            cBText3 = cBExpirationExtensionScreen.screenTitle;
        }
        if ((i & 32) != 0) {
            cBText4 = cBExpirationExtensionScreen.successMessage;
        }
        CBText cBText5 = cBText3;
        CBText cBText6 = cBText4;
        return cBExpirationExtensionScreen.copy(list, cBText, cBText2, cBAnalytics, cBText5, cBText6);
    }

    @NotNull
    public final List<CBConditions> component1() {
        return this.conditions;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBText getSuccessMessage() {
        return this.successMessage;
    }

    @NotNull
    public final CBExpirationExtensionScreen copy(@JsonProperty("conditions") @NotNull List<CBConditions> conditions, @JsonProperty("errorMessage") @Nullable CBText errorMessage, @JsonProperty("header") @Nullable CBText header, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle, @JsonProperty("successMessage") @Nullable CBText successMessage) {
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        return new CBExpirationExtensionScreen(conditions, errorMessage, header, screenAnalytics, screenTitle, successMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBExpirationExtensionScreen)) {
            return false;
        }
        CBExpirationExtensionScreen cBExpirationExtensionScreen = (CBExpirationExtensionScreen) other;
        return Intrinsics.areEqual(this.conditions, cBExpirationExtensionScreen.conditions) && Intrinsics.areEqual(this.errorMessage, cBExpirationExtensionScreen.errorMessage) && Intrinsics.areEqual(this.header, cBExpirationExtensionScreen.header) && Intrinsics.areEqual(this.screenAnalytics, cBExpirationExtensionScreen.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBExpirationExtensionScreen.screenTitle) && Intrinsics.areEqual(this.successMessage, cBExpirationExtensionScreen.successMessage);
    }

    @NotNull
    public final List<CBConditions> getConditions() {
        return this.conditions;
    }

    @Nullable
    public final CBText getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final CBText getHeader() {
        return this.header;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final CBText getSuccessMessage() {
        return this.successMessage;
    }

    public int hashCode() {
        int iHashCode = this.conditions.hashCode() * 31;
        CBText cBText = this.errorMessage;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBText cBText2 = this.header;
        int iHashCode3 = (iHashCode2 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode4 = (iHashCode3 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText3 = this.screenTitle;
        int iHashCode5 = (iHashCode4 + (cBText3 == null ? 0 : cBText3.hashCode())) * 31;
        CBText cBText4 = this.successMessage;
        return iHashCode5 + (cBText4 != null ? cBText4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBExpirationExtensionScreen(conditions=" + this.conditions + ", errorMessage=" + this.errorMessage + ", header=" + this.header + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ", successMessage=" + this.successMessage + ")";
    }
}
