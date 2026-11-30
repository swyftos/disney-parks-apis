package com.disney.commerce.hkdlcommercelib.features.productdetail.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\bJ\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/model/POIShowtime;", "Landroid/os/Parcelable;", "from", "Ljava/util/Date;", "to", "available", C4Constants.LogDomain.DEFAULT, "eventId", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/Date;Ljava/util/Date;ZI)V", "getFrom", "()Ljava/util/Date;", "getTo", "getAvailable", "()Z", "getEventId", "()I", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class POIShowtime implements Parcelable {
    private final boolean available;
    private final int eventId;
    private final Date from;
    private final Date to;
    public static final Parcelable.Creator<POIShowtime> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<POIShowtime> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final POIShowtime createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new POIShowtime((Date) parcel.readSerializable(), (Date) parcel.readSerializable(), parcel.readInt() != 0, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final POIShowtime[] newArray(int i) {
            return new POIShowtime[i];
        }
    }

    public POIShowtime() {
        this(null, null, false, 0, 15, null);
    }

    public static /* synthetic */ POIShowtime copy$default(POIShowtime pOIShowtime, Date date, Date date2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = pOIShowtime.from;
        }
        if ((i2 & 2) != 0) {
            date2 = pOIShowtime.to;
        }
        if ((i2 & 4) != 0) {
            z = pOIShowtime.available;
        }
        if ((i2 & 8) != 0) {
            i = pOIShowtime.eventId;
        }
        return pOIShowtime.copy(date, date2, z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEventId() {
        return this.eventId;
    }

    public final POIShowtime copy(Date from, Date to, boolean available, int eventId) {
        return new POIShowtime(from, to, available, eventId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof POIShowtime)) {
            return false;
        }
        POIShowtime pOIShowtime = (POIShowtime) other;
        return Intrinsics.areEqual(this.from, pOIShowtime.from) && Intrinsics.areEqual(this.to, pOIShowtime.to) && this.available == pOIShowtime.available && this.eventId == pOIShowtime.eventId;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final int getEventId() {
        return this.eventId;
    }

    public final Date getFrom() {
        return this.from;
    }

    public final Date getTo() {
        return this.to;
    }

    public int hashCode() {
        Date date = this.from;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        Date date2 = this.to;
        return ((((iHashCode + (date2 != null ? date2.hashCode() : 0)) * 31) + Boolean.hashCode(this.available)) * 31) + Integer.hashCode(this.eventId);
    }

    public String toString() {
        return "POIShowtime(from=" + this.from + ", to=" + this.to + ", available=" + this.available + ", eventId=" + this.eventId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.from);
        dest.writeSerializable(this.to);
        dest.writeInt(this.available ? 1 : 0);
        dest.writeInt(this.eventId);
    }

    public POIShowtime(Date date, Date date2, boolean z, int i) {
        this.from = date;
        this.to = date2;
        this.available = z;
        this.eventId = i;
    }

    public /* synthetic */ POIShowtime(Date date, Date date2, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : date, (i2 & 2) != 0 ? null : date2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? 0 : i);
    }
}
