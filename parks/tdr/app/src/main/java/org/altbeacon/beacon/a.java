package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: AltBeacon.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new C0173a();

    /* JADX INFO: renamed from: org.altbeacon.beacon.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AltBeacon.java */
    class C0173a implements Parcelable.Creator<a> {
        C0173a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    protected a() {
    }

    @Override // org.altbeacon.beacon.c, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // org.altbeacon.beacon.c, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    protected a(Parcel parcel) {
        super(parcel);
    }
}
