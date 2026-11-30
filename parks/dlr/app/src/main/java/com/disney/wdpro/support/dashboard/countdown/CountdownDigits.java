package com.disney.wdpro.support.dashboard.countdown;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;", "", "days", "Lcom/disney/wdpro/support/dashboard/countdown/Digit;", "hours", "minutes", "seconds", "zeroImage", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/countdown/Digit;Lcom/disney/wdpro/support/dashboard/countdown/Digit;Lcom/disney/wdpro/support/dashboard/countdown/Digit;Lcom/disney/wdpro/support/dashboard/countdown/Digit;Ljava/lang/String;)V", "getDays", "()Lcom/disney/wdpro/support/dashboard/countdown/Digit;", "getHours", "getMinutes", "getSeconds", "getZeroImage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CountdownDigits {
    public static final int $stable = 8;

    @Nullable
    private final Digit days;

    @Nullable
    private final Digit hours;

    @Nullable
    private final Digit minutes;

    @Nullable
    private final Digit seconds;

    @Nullable
    private final String zeroImage;

    @JsonCreator
    public CountdownDigits(@JsonProperty("days") @Nullable Digit digit, @JsonProperty("hours") @Nullable Digit digit2, @JsonProperty("minutes") @Nullable Digit digit3, @JsonProperty("seconds") @Nullable Digit digit4, @JsonProperty("zeroImage") @Nullable String str) {
        this.days = digit;
        this.hours = digit2;
        this.minutes = digit3;
        this.seconds = digit4;
        this.zeroImage = str;
    }

    public static /* synthetic */ CountdownDigits copy$default(CountdownDigits countdownDigits, Digit digit, Digit digit2, Digit digit3, Digit digit4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            digit = countdownDigits.days;
        }
        if ((i & 2) != 0) {
            digit2 = countdownDigits.hours;
        }
        if ((i & 4) != 0) {
            digit3 = countdownDigits.minutes;
        }
        if ((i & 8) != 0) {
            digit4 = countdownDigits.seconds;
        }
        if ((i & 16) != 0) {
            str = countdownDigits.zeroImage;
        }
        String str2 = str;
        Digit digit5 = digit3;
        return countdownDigits.copy(digit, digit2, digit5, digit4, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Digit getDays() {
        return this.days;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Digit getHours() {
        return this.hours;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Digit getMinutes() {
        return this.minutes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Digit getSeconds() {
        return this.seconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getZeroImage() {
        return this.zeroImage;
    }

    @NotNull
    public final CountdownDigits copy(@JsonProperty("days") @Nullable Digit days, @JsonProperty("hours") @Nullable Digit hours, @JsonProperty("minutes") @Nullable Digit minutes, @JsonProperty("seconds") @Nullable Digit seconds, @JsonProperty("zeroImage") @Nullable String zeroImage) {
        return new CountdownDigits(days, hours, minutes, seconds, zeroImage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountdownDigits)) {
            return false;
        }
        CountdownDigits countdownDigits = (CountdownDigits) other;
        return Intrinsics.areEqual(this.days, countdownDigits.days) && Intrinsics.areEqual(this.hours, countdownDigits.hours) && Intrinsics.areEqual(this.minutes, countdownDigits.minutes) && Intrinsics.areEqual(this.seconds, countdownDigits.seconds) && Intrinsics.areEqual(this.zeroImage, countdownDigits.zeroImage);
    }

    @Nullable
    public final Digit getDays() {
        return this.days;
    }

    @Nullable
    public final Digit getHours() {
        return this.hours;
    }

    @Nullable
    public final Digit getMinutes() {
        return this.minutes;
    }

    @Nullable
    public final Digit getSeconds() {
        return this.seconds;
    }

    @Nullable
    public final String getZeroImage() {
        return this.zeroImage;
    }

    public int hashCode() {
        Digit digit = this.days;
        int iHashCode = (digit == null ? 0 : digit.hashCode()) * 31;
        Digit digit2 = this.hours;
        int iHashCode2 = (iHashCode + (digit2 == null ? 0 : digit2.hashCode())) * 31;
        Digit digit3 = this.minutes;
        int iHashCode3 = (iHashCode2 + (digit3 == null ? 0 : digit3.hashCode())) * 31;
        Digit digit4 = this.seconds;
        int iHashCode4 = (iHashCode3 + (digit4 == null ? 0 : digit4.hashCode())) * 31;
        String str = this.zeroImage;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CountdownDigits(days=" + this.days + ", hours=" + this.hours + ", minutes=" + this.minutes + ", seconds=" + this.seconds + ", zeroImage=" + this.zeroImage + ")";
    }
}
