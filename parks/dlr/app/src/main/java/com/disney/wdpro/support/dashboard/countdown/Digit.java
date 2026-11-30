package com.disney.wdpro.support.dashboard.countdown;

import com.disney.wdpro.facility.model.DigitZeroImage;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/countdown/Digit;", "", "color", "", "hasSubstituteForZero", "", "hideNonSignificantZeros", "zeroImages", "Lcom/disney/wdpro/facility/model/DigitZeroImage;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/model/DigitZeroImage;)V", "getColor", "()Ljava/lang/String;", "getHasSubstituteForZero", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHideNonSignificantZeros", "getZeroImages", "()Lcom/disney/wdpro/facility/model/DigitZeroImage;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/model/DigitZeroImage;)Lcom/disney/wdpro/support/dashboard/countdown/Digit;", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Digit {
    public static final int $stable = 8;

    @Nullable
    private final String color;

    @Nullable
    private final Boolean hasSubstituteForZero;

    @Nullable
    private final Boolean hideNonSignificantZeros;

    @Nullable
    private final DigitZeroImage zeroImages;

    public Digit(@JsonProperty("color") @Nullable String str, @JsonProperty("hasSubstituteForZero") @Nullable Boolean bool, @JsonProperty("hideNonSignificantZeros") @Nullable Boolean bool2, @JsonProperty("zeroImages") @Nullable DigitZeroImage digitZeroImage) {
        this.color = str;
        this.hasSubstituteForZero = bool;
        this.hideNonSignificantZeros = bool2;
        this.zeroImages = digitZeroImage;
    }

    public static /* synthetic */ Digit copy$default(Digit digit, String str, Boolean bool, Boolean bool2, DigitZeroImage digitZeroImage, int i, Object obj) {
        if ((i & 1) != 0) {
            str = digit.color;
        }
        if ((i & 2) != 0) {
            bool = digit.hasSubstituteForZero;
        }
        if ((i & 4) != 0) {
            bool2 = digit.hideNonSignificantZeros;
        }
        if ((i & 8) != 0) {
            digitZeroImage = digit.zeroImages;
        }
        return digit.copy(str, bool, bool2, digitZeroImage);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasSubstituteForZero() {
        return this.hasSubstituteForZero;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHideNonSignificantZeros() {
        return this.hideNonSignificantZeros;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DigitZeroImage getZeroImages() {
        return this.zeroImages;
    }

    @NotNull
    public final Digit copy(@JsonProperty("color") @Nullable String color, @JsonProperty("hasSubstituteForZero") @Nullable Boolean hasSubstituteForZero, @JsonProperty("hideNonSignificantZeros") @Nullable Boolean hideNonSignificantZeros, @JsonProperty("zeroImages") @Nullable DigitZeroImage zeroImages) {
        return new Digit(color, hasSubstituteForZero, hideNonSignificantZeros, zeroImages);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Digit)) {
            return false;
        }
        Digit digit = (Digit) other;
        return Intrinsics.areEqual(this.color, digit.color) && Intrinsics.areEqual(this.hasSubstituteForZero, digit.hasSubstituteForZero) && Intrinsics.areEqual(this.hideNonSignificantZeros, digit.hideNonSignificantZeros) && Intrinsics.areEqual(this.zeroImages, digit.zeroImages);
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    @Nullable
    public final Boolean getHasSubstituteForZero() {
        return this.hasSubstituteForZero;
    }

    @Nullable
    public final Boolean getHideNonSignificantZeros() {
        return this.hideNonSignificantZeros;
    }

    @Nullable
    public final DigitZeroImage getZeroImages() {
        return this.zeroImages;
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.hasSubstituteForZero;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hideNonSignificantZeros;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        DigitZeroImage digitZeroImage = this.zeroImages;
        return iHashCode3 + (digitZeroImage != null ? digitZeroImage.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Digit(color=" + this.color + ", hasSubstituteForZero=" + this.hasSubstituteForZero + ", hideNonSignificantZeros=" + this.hideNonSignificantZeros + ", zeroImages=" + this.zeroImages + ")";
    }

    public /* synthetic */ Digit(String str, Boolean bool, Boolean bool2, DigitZeroImage digitZeroImage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bool, (i & 4) != 0 ? Boolean.FALSE : bool2, (i & 8) != 0 ? new DigitZeroImage() : digitZeroImage);
    }
}
