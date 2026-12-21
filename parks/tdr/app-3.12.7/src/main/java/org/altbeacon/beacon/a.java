package org.altbeacon.beacon;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: AltBeacon.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new C0461a();

    /* JADX INFO: renamed from: org.altbeacon.beacon.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AltBeacon.java */
    class C0461a implements Parcelable.Creator<a> {
        C0461a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    protected a() {
    }

    @Override // org.altbeacon.beacon.c, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // org.altbeacon.beacon.c, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    protected a(Parcel parcel) {
        super(parcel);
    }
}
