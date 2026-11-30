package com.snap.camerakit.internal;

import android.os.Parcel;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lb5 implements et3 {
    public final float a;
    public final int b;

    public lb5(int i, float f) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lb5.class == obj.getClass()) {
            lb5 lb5Var = (lb5) obj;
            if (this.a == lb5Var.a && this.b == lb5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        parcel.writeInt(this.b);
    }
}
