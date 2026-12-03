package p091s1;

import K0.x;

/* JADX INFO: compiled from: Id3Frame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class i implements x.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19783a;

    public i(String str) {
        this.f19783a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f19783a;
    }
}
