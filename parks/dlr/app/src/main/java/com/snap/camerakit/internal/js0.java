package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/snap/camerakit/internal/js0;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "count", Utils.Str.EMPTY_STRING, "firstWithinMonth", Utils.Str.EMPTY_STRING, "day", "month", "year", "<init>", "(JZIII)V", "a", "J", "()J", "b", "Z", "c", "()Z", "I", "()I", "d", "e", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final /* data */ class js0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @ip0("count")
    private final long count;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @ip0("first_within_month")
    private final boolean firstWithinMonth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @ip0("day")
    private final int day;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @ip0("month")
    private final int month;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @ip0("year")
    private final int year;

    public js0(long j, boolean z, int i, int i2, int i3) {
        this.count = j;
        this.firstWithinMonth = z;
        this.day = i;
        this.month = i2;
        this.year = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getFirstWithinMonth() {
        return this.firstWithinMonth;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js0)) {
            return false;
        }
        js0 js0Var = (js0) obj;
        return this.count == js0Var.count && this.firstWithinMonth == js0Var.firstWithinMonth && this.day == js0Var.day && this.month == js0Var.month && this.year == js0Var.year;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        int iHashCode = Long.hashCode(this.count) * 31;
        boolean z = this.firstWithinMonth;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Integer.hashCode(this.year) + xn2.a(this.month, xn2.a(this.day, (iHashCode + r2) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersistentSessionDetails(count=");
        sb.append(this.count);
        sb.append(", firstWithinMonth=");
        sb.append(this.firstWithinMonth);
        sb.append(", day=");
        sb.append(this.day);
        sb.append(", month=");
        sb.append(this.month);
        sb.append(", year=");
        return uh0.a(sb, this.year, ')');
    }
}
