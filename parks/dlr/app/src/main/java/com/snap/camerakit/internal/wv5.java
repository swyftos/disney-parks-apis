package com.snap.camerakit.internal;

import android.os.Parcel;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wv5 implements et3 {
    public final String a;
    public final String b;

    public wv5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wv5.class == obj.getClass()) {
            wv5 wv5Var = (wv5) obj;
            if (this.a.equals(wv5Var.a) && this.b.equals(wv5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + c21.a(this.a, n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER, 31);
    }

    @Override // com.snap.camerakit.internal.et3
    public final void k0(hf5 hf5Var) {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "ALBUM":
                hf5Var.c = this.b;
                break;
            case "TITLE":
                hf5Var.a = this.b;
                break;
            case "DESCRIPTION":
                hf5Var.g = this.b;
                break;
            case "ALBUMARTIST":
                hf5Var.d = this.b;
                break;
            case "ARTIST":
                hf5Var.b = this.b;
                break;
        }
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }
}
