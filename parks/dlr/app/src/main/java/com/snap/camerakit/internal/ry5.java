package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ry5 extends k86 {
    public final hz a;

    public ry5(hz hzVar) {
        this.a = hzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ry5) && this.a.equals(((ry5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Interactive(touchHandler=" + this.a + ')';
    }
}
