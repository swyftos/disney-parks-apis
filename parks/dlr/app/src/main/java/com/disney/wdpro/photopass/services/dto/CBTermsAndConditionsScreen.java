package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBTermsAndConditionsScreen;", "", "screenTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "ontarioTermsCTA", "Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;)V", "getScreenTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getOntarioTermsCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBTermsAndConditionsScreen {

    @Nullable
    private final CBEnableCTA ontarioTermsCTA;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @JsonCreator
    public CBTermsAndConditionsScreen() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBTermsAndConditionsScreen copy$default(CBTermsAndConditionsScreen cBTermsAndConditionsScreen, CBText cBText, CBAnalytics cBAnalytics, CBEnableCTA cBEnableCTA, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBTermsAndConditionsScreen.screenTitle;
        }
        if ((i & 2) != 0) {
            cBAnalytics = cBTermsAndConditionsScreen.screenAnalytics;
        }
        if ((i & 4) != 0) {
            cBEnableCTA = cBTermsAndConditionsScreen.ontarioTermsCTA;
        }
        return cBTermsAndConditionsScreen.copy(cBText, cBAnalytics, cBEnableCTA);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBEnableCTA getOntarioTermsCTA() {
        return this.ontarioTermsCTA;
    }

    @NotNull
    public final CBTermsAndConditionsScreen copy(@JsonProperty("screenTitle") @Nullable CBText screenTitle, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("ontarioTermsCTA") @Nullable CBEnableCTA ontarioTermsCTA) {
        return new CBTermsAndConditionsScreen(screenTitle, screenAnalytics, ontarioTermsCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBTermsAndConditionsScreen)) {
            return false;
        }
        CBTermsAndConditionsScreen cBTermsAndConditionsScreen = (CBTermsAndConditionsScreen) other;
        return Intrinsics.areEqual(this.screenTitle, cBTermsAndConditionsScreen.screenTitle) && Intrinsics.areEqual(this.screenAnalytics, cBTermsAndConditionsScreen.screenAnalytics) && Intrinsics.areEqual(this.ontarioTermsCTA, cBTermsAndConditionsScreen.ontarioTermsCTA);
    }

    @Nullable
    public final CBEnableCTA getOntarioTermsCTA() {
        return this.ontarioTermsCTA;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        CBText cBText = this.screenTitle;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode2 = (iHashCode + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBEnableCTA cBEnableCTA = this.ontarioTermsCTA;
        return iHashCode2 + (cBEnableCTA != null ? cBEnableCTA.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBTermsAndConditionsScreen(screenTitle=" + this.screenTitle + ", screenAnalytics=" + this.screenAnalytics + ", ontarioTermsCTA=" + this.ontarioTermsCTA + ")";
    }

    @JsonCreator
    public CBTermsAndConditionsScreen(@JsonProperty("screenTitle") @Nullable CBText cBText, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("ontarioTermsCTA") @Nullable CBEnableCTA cBEnableCTA) {
        this.screenTitle = cBText;
        this.screenAnalytics = cBAnalytics;
        this.ontarioTermsCTA = cBEnableCTA;
    }

    public /* synthetic */ CBTermsAndConditionsScreen(CBText cBText, CBAnalytics cBAnalytics, CBEnableCTA cBEnableCTA, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBAnalytics, (i & 4) != 0 ? null : cBEnableCTA);
    }
}
