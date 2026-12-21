package N0;

import J0.x;
import android.os.Parcel;
import android.os.Parcelable;
import p306x5.h;

/* JADX INFO: compiled from: Mp4TimestampData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c implements x.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8923c;

    /* JADX INFO: compiled from: Mp4TimestampData.java */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    /* synthetic */ c(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f8921a == cVar.f8921a && this.f8922b == cVar.f8922b && this.f8923c == cVar.f8923c;
    }

    public int hashCode() {
        return ((((527 + h.b(this.f8921a)) * 31) + h.b(this.f8922b)) * 31) + h.b(this.f8923c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f8921a + ", modification time=" + this.f8922b + ", timescale=" + this.f8923c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f8921a);
        parcel.writeLong(this.f8922b);
        parcel.writeLong(this.f8923c);
    }

    public c(long j10, long j11, long j12) {
        this.f8921a = j10;
        this.f8922b = j11;
        this.f8923c = j12;
    }

    private c(Parcel parcel) {
        this.f8921a = parcel.readLong();
        this.f8922b = parcel.readLong();
        this.f8923c = parcel.readLong();
    }
}
