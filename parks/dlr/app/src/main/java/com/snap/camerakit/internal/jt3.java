package com.snap.camerakit.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jt3 implements Parcelable {
    public final et3[] a;

    public jt3(et3... et3VarArr) {
        this.a = et3VarArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jt3.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((jt3) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return "entries=" + Arrays.toString(this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.length);
        for (et3 et3Var : this.a) {
            parcel.writeParcelable(et3Var, 0);
        }
    }

    public jt3(ArrayList arrayList) {
        this.a = (et3[]) arrayList.toArray(new et3[0]);
    }
}
