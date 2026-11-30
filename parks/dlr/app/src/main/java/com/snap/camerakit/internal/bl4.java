package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bl4 {
    public static final bl4 b = new bl4(wf.g);
    public static final my5 c = new jq();
    public final wf a;

    public bl4(wf wfVar) {
        this.a = wf.b(wfVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl4.class != obj.getClass()) {
            return false;
        }
        wf wfVar = this.a;
        wf wfVar2 = ((bl4) obj).a;
        wfVar.getClass();
        return iu4.a(wfVar, wfVar2);
    }

    public final int hashCode() {
        return ek5.a(this.a.entrySet());
    }
}
