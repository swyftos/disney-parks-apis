package com.disney.wdpro.dine.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dine/model/SearchDate;", "Ljava/io/Serializable;", "minDate", "", "maxDate", "maxDateNumber", "Ljava/lang/Integer;", "minDateNumber", "timeZone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getMinDate", "()Ljava/lang/String;", "getMaxDate", "getMaxDateNumber", "()Ljava/lang/Integer;", "getMinDateNumber", "getTimeZone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchDate implements Serializable {

    @Nullable
    private final String maxDate;

    @Nullable
    private final Integer maxDateNumber;

    @Nullable
    private final String minDate;

    @Nullable
    private final Integer minDateNumber;

    @Nullable
    private final String timeZone;

    public SearchDate() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ SearchDate copy$default(SearchDate searchDate, String str, String str2, Integer num, Integer num2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchDate.minDate;
        }
        if ((i & 2) != 0) {
            str2 = searchDate.maxDate;
        }
        if ((i & 4) != 0) {
            num = searchDate.maxDateNumber;
        }
        if ((i & 8) != 0) {
            num2 = searchDate.minDateNumber;
        }
        if ((i & 16) != 0) {
            str3 = searchDate.timeZone;
        }
        String str4 = str3;
        Integer num3 = num;
        return searchDate.copy(str, str2, num3, num2, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMinDate() {
        return this.minDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMaxDate() {
        return this.maxDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxDateNumber() {
        return this.maxDateNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMinDateNumber() {
        return this.minDateNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTimeZone() {
        return this.timeZone;
    }

    @NotNull
    public final SearchDate copy(@Nullable String minDate, @Nullable String maxDate, @Nullable Integer maxDateNumber, @Nullable Integer minDateNumber, @Nullable String timeZone) {
        return new SearchDate(minDate, maxDate, maxDateNumber, minDateNumber, timeZone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchDate)) {
            return false;
        }
        SearchDate searchDate = (SearchDate) other;
        return Intrinsics.areEqual(this.minDate, searchDate.minDate) && Intrinsics.areEqual(this.maxDate, searchDate.maxDate) && Intrinsics.areEqual(this.maxDateNumber, searchDate.maxDateNumber) && Intrinsics.areEqual(this.minDateNumber, searchDate.minDateNumber) && Intrinsics.areEqual(this.timeZone, searchDate.timeZone);
    }

    @Nullable
    public final String getMaxDate() {
        return this.maxDate;
    }

    @Nullable
    public final Integer getMaxDateNumber() {
        return this.maxDateNumber;
    }

    @Nullable
    public final String getMinDate() {
        return this.minDate;
    }

    @Nullable
    public final Integer getMinDateNumber() {
        return this.minDateNumber;
    }

    @Nullable
    public final String getTimeZone() {
        return this.timeZone;
    }

    public int hashCode() {
        String str = this.minDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.maxDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.maxDateNumber;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.minDateNumber;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.timeZone;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchDate(minDate=" + this.minDate + ", maxDate=" + this.maxDate + ", maxDateNumber=" + this.maxDateNumber + ", minDateNumber=" + this.minDateNumber + ", timeZone=" + this.timeZone + ")";
    }

    public SearchDate(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str3) {
        this.minDate = str;
        this.maxDate = str2;
        this.maxDateNumber = num;
        this.minDateNumber = num2;
        this.timeZone = str3;
    }

    public /* synthetic */ SearchDate(String str, String str2, Integer num, Integer num2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : str3);
    }
}
