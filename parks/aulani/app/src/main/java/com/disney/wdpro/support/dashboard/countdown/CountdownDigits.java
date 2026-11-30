package com.disney.wdpro.support.dashboard.countdown;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CountdownDigits.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/dashboard/countdown/CountdownDigits;", "", "days", "Lcom/disney/wdpro/support/dashboard/countdown/Digit;", "hours", "minutes", "seconds", "zeroImage", "", "(Lcom/disney/wdpro/support/dashboard/countdown/Digit;Lcom/disney/wdpro/support/dashboard/countdown/Digit;Lcom/disney/wdpro/support/dashboard/countdown/Digit;Lcom/disney/wdpro/support/dashboard/countdown/Digit;Ljava/lang/String;)V", "getDays", "()Lcom/disney/wdpro/support/dashboard/countdown/Digit;", "getHours", "getMinutes", "getSeconds", "getZeroImage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CountdownDigits {
    private final Digit days;
    private final Digit hours;
    private final Digit minutes;
    private final Digit seconds;
    private final String zeroImage;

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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Digit getDays() {
        return this.days;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Digit getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Digit getMinutes() {
        return this.minutes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Digit getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getZeroImage() {
        return this.zeroImage;
    }

    public final CountdownDigits copy(Digit days, Digit hours, Digit minutes, Digit seconds, String zeroImage) {
        return new CountdownDigits(days, hours, minutes, seconds, zeroImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountdownDigits)) {
            return false;
        }
        CountdownDigits countdownDigits = (CountdownDigits) other;
        return Intrinsics.areEqual(this.days, countdownDigits.days) && Intrinsics.areEqual(this.hours, countdownDigits.hours) && Intrinsics.areEqual(this.minutes, countdownDigits.minutes) && Intrinsics.areEqual(this.seconds, countdownDigits.seconds) && Intrinsics.areEqual(this.zeroImage, countdownDigits.zeroImage);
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

    public String toString() {
        return "CountdownDigits(days=" + this.days + ", hours=" + this.hours + ", minutes=" + this.minutes + ", seconds=" + this.seconds + ", zeroImage=" + this.zeroImage + ')';
    }

    public CountdownDigits(Digit digit, Digit digit2, Digit digit3, Digit digit4, String str) {
        this.days = digit;
        this.hours = digit2;
        this.minutes = digit3;
        this.seconds = digit4;
        this.zeroImage = str;
    }

    public final Digit getDays() {
        return this.days;
    }

    public final Digit getHours() {
        return this.hours;
    }

    public final Digit getMinutes() {
        return this.minutes;
    }

    public final Digit getSeconds() {
        return this.seconds;
    }

    public final String getZeroImage() {
        return this.zeroImage;
    }
}
