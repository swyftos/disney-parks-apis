package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wf0 {
    public final jq0 a;
    public final jq0 b;
    public final pb6 c;

    public wf0(jq0 jq0Var, jq0 jq0Var2, pb6 pb6Var) {
        this.a = jq0Var;
        this.b = jq0Var2;
        this.c = pb6Var;
    }

    public final jq0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf0)) {
            return false;
        }
        wf0 wf0Var = (wf0) obj;
        return this.a.equals(wf0Var.a) && this.b.equals(wf0Var.b) && this.c.equals(wf0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LensCoreStorageConfigMapping(current=" + this.a + ", old=" + this.b + ", retryPolicy=" + this.c + ')';
    }
}
