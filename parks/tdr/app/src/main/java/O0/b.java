package O0;

import K0.x;
import N0.C0574a;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Mp4LocationData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements x.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3282b;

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
        public b[] newArray(int i5) {
            return new b[i5];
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
            if (this.f3281a == bVar.f3281a && this.f3282b == bVar.f3282b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + y5.c.a(this.f3281a)) * 31) + y5.c.a(this.f3282b);
    }

    public String toString() {
        return "xyz: latitude=" + this.f3281a + ", longitude=" + this.f3282b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeFloat(this.f3281a);
        parcel.writeFloat(this.f3282b);
    }

    public b(float f5, float f6) {
        C0574a.b(f5 >= -90.0f && f5 <= 90.0f && f6 >= -180.0f && f6 <= 180.0f, "Invalid latitude or longitude");
        this.f3281a = f5;
        this.f3282b = f6;
    }

    private b(Parcel parcel) {
        this.f3281a = parcel.readFloat();
        this.f3282b = parcel.readFloat();
    }
}
