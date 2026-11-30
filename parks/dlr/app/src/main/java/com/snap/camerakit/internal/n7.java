package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n7 extends qc0 {
    public final qa1 a;
    public final kw0 b;

    public n7(qa1 qa1Var, kw0 kw0Var) {
        vc0.j(qa1Var, "manifestItem");
        vc0.j(kw0Var, "requestingLensId");
        this.a = qa1Var;
        this.b = kw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n7.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.ResourceRequest.Payload.RemoteAsset.Static");
        return vc0.f(this.a, ((n7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Static(manifestItem=" + this.a + ", requestingLensId=" + this.b + ')';
    }
}
