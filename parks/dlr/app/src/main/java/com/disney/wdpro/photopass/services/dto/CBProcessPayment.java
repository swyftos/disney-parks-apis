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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBProcessPayment;", "Ljava/io/Serializable;", "inlineLoaderMessage", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "loaderAnimation", "", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getInlineLoaderMessage", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getLoaderAnimation", "()Ljava/lang/String;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBProcessPayment implements Serializable {

    @Nullable
    private final CBText inlineLoaderMessage;

    @Nullable
    private final String loaderAnimation;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @JsonCreator
    public CBProcessPayment() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBProcessPayment copy$default(CBProcessPayment cBProcessPayment, CBText cBText, String str, CBAnalytics cBAnalytics, CBText cBText2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBProcessPayment.inlineLoaderMessage;
        }
        if ((i & 2) != 0) {
            str = cBProcessPayment.loaderAnimation;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBProcessPayment.screenAnalytics;
        }
        if ((i & 8) != 0) {
            cBText2 = cBProcessPayment.screenTitle;
        }
        return cBProcessPayment.copy(cBText, str, cBAnalytics, cBText2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getInlineLoaderMessage() {
        return this.inlineLoaderMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoaderAnimation() {
        return this.loaderAnimation;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final CBProcessPayment copy(@JsonProperty("inlineLoaderMessage") @Nullable CBText inlineLoaderMessage, @JsonProperty("loaderAnimation") @Nullable String loaderAnimation, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle) {
        return new CBProcessPayment(inlineLoaderMessage, loaderAnimation, screenAnalytics, screenTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBProcessPayment)) {
            return false;
        }
        CBProcessPayment cBProcessPayment = (CBProcessPayment) other;
        return Intrinsics.areEqual(this.inlineLoaderMessage, cBProcessPayment.inlineLoaderMessage) && Intrinsics.areEqual(this.loaderAnimation, cBProcessPayment.loaderAnimation) && Intrinsics.areEqual(this.screenAnalytics, cBProcessPayment.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBProcessPayment.screenTitle);
    }

    @Nullable
    public final CBText getInlineLoaderMessage() {
        return this.inlineLoaderMessage;
    }

    @Nullable
    public final String getLoaderAnimation() {
        return this.loaderAnimation;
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
        CBText cBText = this.inlineLoaderMessage;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        String str = this.loaderAnimation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode3 = (iHashCode2 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText2 = this.screenTitle;
        return iHashCode3 + (cBText2 != null ? cBText2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBProcessPayment(inlineLoaderMessage=" + this.inlineLoaderMessage + ", loaderAnimation=" + this.loaderAnimation + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ")";
    }

    @JsonCreator
    public CBProcessPayment(@JsonProperty("inlineLoaderMessage") @Nullable CBText cBText, @JsonProperty("loaderAnimation") @Nullable String str, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText2) {
        this.inlineLoaderMessage = cBText;
        this.loaderAnimation = str;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText2;
    }

    public /* synthetic */ CBProcessPayment(CBText cBText, String str, CBAnalytics cBAnalytics, CBText cBText2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : cBAnalytics, (i & 8) != 0 ? null : cBText2);
    }
}
