package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentManagerState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class J implements Parcelable {
    public static final Parcelable.Creator<J> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<String> f18698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f18699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C2303b[] f18700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f18701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f18702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<String> f18703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<C2304c> f18704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<FragmentManager.l> f18705h;

    /* JADX INFO: compiled from: FragmentManagerState.java */
    class a implements Parcelable.Creator<J> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public J createFromParcel(Parcel parcel) {
            return new J(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public J[] newArray(int i10) {
            return new J[i10];
        }
    }

    public J() {
        this.f18702e = null;
        this.f18703f = new ArrayList<>();
        this.f18704g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f18698a);
        parcel.writeStringList(this.f18699b);
        parcel.writeTypedArray(this.f18700c, i10);
        parcel.writeInt(this.f18701d);
        parcel.writeString(this.f18702e);
        parcel.writeStringList(this.f18703f);
        parcel.writeTypedList(this.f18704g);
        parcel.writeTypedList(this.f18705h);
    }

    public J(Parcel parcel) {
        this.f18702e = null;
        this.f18703f = new ArrayList<>();
        this.f18704g = new ArrayList<>();
        this.f18698a = parcel.createStringArrayList();
        this.f18699b = parcel.createStringArrayList();
        this.f18700c = (C2303b[]) parcel.createTypedArray(C2303b.CREATOR);
        this.f18701d = parcel.readInt();
        this.f18702e = parcel.readString();
        this.f18703f = parcel.createStringArrayList();
        this.f18704g = parcel.createTypedArrayList(C2304c.CREATOR);
        this.f18705h = parcel.createTypedArrayList(FragmentManager.l.CREATOR);
    }
}
