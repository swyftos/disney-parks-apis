package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentManagerState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class J implements Parcelable {
    public static final Parcelable.Creator<J> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<String> f9346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f9347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C0830b[] f9348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f9349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f9350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<String> f9351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<C0831c> f9352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<FragmentManager.l> f9353h;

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
        public J[] newArray(int i5) {
            return new J[i5];
        }
    }

    public J() {
        this.f9350e = null;
        this.f9351f = new ArrayList<>();
        this.f9352g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeStringList(this.f9346a);
        parcel.writeStringList(this.f9347b);
        parcel.writeTypedArray(this.f9348c, i5);
        parcel.writeInt(this.f9349d);
        parcel.writeString(this.f9350e);
        parcel.writeStringList(this.f9351f);
        parcel.writeTypedList(this.f9352g);
        parcel.writeTypedList(this.f9353h);
    }

    public J(Parcel parcel) {
        this.f9350e = null;
        this.f9351f = new ArrayList<>();
        this.f9352g = new ArrayList<>();
        this.f9346a = parcel.createStringArrayList();
        this.f9347b = parcel.createStringArrayList();
        this.f9348c = (C0830b[]) parcel.createTypedArray(C0830b.CREATOR);
        this.f9349d = parcel.readInt();
        this.f9350e = parcel.readString();
        this.f9351f = parcel.createStringArrayList();
        this.f9352g = parcel.createTypedArrayList(C0831c.CREATOR);
        this.f9353h = parcel.createTypedArrayList(FragmentManager.l.CREATOR);
    }
}
