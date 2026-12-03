package O0;

import K0.x;
import android.os.Parcel;
import android.os.Parcelable;
import y5.h;

/* JADX INFO: compiled from: Mp4TimestampData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c implements x.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3285c;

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
        public c[] newArray(int i5) {
            return new c[i5];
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
        return this.f3283a == cVar.f3283a && this.f3284b == cVar.f3284b && this.f3285c == cVar.f3285c;
    }

    public int hashCode() {
        return ((((527 + h.b(this.f3283a)) * 31) + h.b(this.f3284b)) * 31) + h.b(this.f3285c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f3283a + ", modification time=" + this.f3284b + ", timescale=" + this.f3285c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f3283a);
        parcel.writeLong(this.f3284b);
        parcel.writeLong(this.f3285c);
    }

    public c(long j5, long j6, long j7) {
        this.f3283a = j5;
        this.f3284b = j6;
        this.f3285c = j7;
    }

    private c(Parcel parcel) {
        this.f3283a = parcel.readLong();
        this.f3284b = parcel.readLong();
        this.f3285c = parcel.readLong();
    }
}
