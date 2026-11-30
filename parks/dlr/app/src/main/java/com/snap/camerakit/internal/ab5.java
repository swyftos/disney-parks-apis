package com.snap.camerakit.internal;

import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ab5 implements et3 {
    public final ArrayList a;

    public ab5(ArrayList arrayList) {
        this.a = arrayList;
        if (arrayList.isEmpty()) {
            return;
        }
        long j = ((za5) arrayList.get(0)).b;
        for (int i = 1; i < arrayList.size(); i++) {
            if (((za5) arrayList.get(i)).a < j) {
                throw new IllegalArgumentException();
            }
            j = ((za5) arrayList.get(i)).b;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ab5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ab5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.a);
    }
}
