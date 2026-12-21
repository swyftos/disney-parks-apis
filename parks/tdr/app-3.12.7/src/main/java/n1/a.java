package n1;

import J0.x;
import M0.C1466a;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: AppInfoTable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements x.b {
    public static final Parcelable.Creator<a> CREATOR = new C0452a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48731b;

    /* JADX INFO: renamed from: n1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppInfoTable.java */
    class C0452a implements Parcelable.Creator<a> {
        C0452a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel.readInt(), (String) C1466a.e(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str) {
        this.f48730a = i10;
        this.f48731b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "Ait(controlCode=" + this.f48730a + ",url=" + this.f48731b + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f48731b);
        parcel.writeInt(this.f48730a);
    }
}
