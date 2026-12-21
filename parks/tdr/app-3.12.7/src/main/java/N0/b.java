package N0;

import J0.x;
import M0.C1466a;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Mp4LocationData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8920b;

    /* JADX INFO: compiled from: Mp4LocationData.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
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
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f8919a == bVar.f8919a && this.f8920b == bVar.f8920b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + p306x5.c.a(this.f8919a)) * 31) + p306x5.c.a(this.f8920b);
    }

    public String toString() {
        return "xyz: latitude=" + this.f8919a + ", longitude=" + this.f8920b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f8919a);
        parcel.writeFloat(this.f8920b);
    }

    public b(float f10, float f11) {
        C1466a.b(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f8919a = f10;
        this.f8920b = f11;
    }

    private b(Parcel parcel) {
        this.f8919a = parcel.readFloat();
        this.f8920b = parcel.readFloat();
    }
}
