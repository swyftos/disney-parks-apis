package hk0;

import android.text.TextUtils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dj {
    public final String a;
    public final fi b;

    public dj(fi fiVar, String str) {
        this.b = fiVar;
        this.a = str;
    }

    public final boolean a() {
        if (this.b == fi.AUDIO && TextUtils.equals(this.a, "OMX.google.aac.encoder")) {
            return true;
        }
        return this.b == fi.VIDEO && TextUtils.equals(this.a, "OMX.google.h264.encoder");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dj)) {
            return false;
        }
        dj djVar = (dj) obj;
        return this.b == djVar.b && TextUtils.equals(this.a, djVar.a);
    }

    public final String toString() {
        return String.format("CodecInfo{codecName=%s,type=%s}", this.a, this.b);
    }
}
