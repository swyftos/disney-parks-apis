package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v94 extends cm4 {
    public final d83 a;

    public v94(d83 d83Var) {
        this.a = d83Var;
    }

    @Override // com.snap.camerakit.internal.sp5
    public final bd4 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v94) && this.a.equals(((v94) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (Integer.hashCode(15) * 31);
    }

    public final String toString() {
        return "Single(mediasPerPage=15, loadNextPageSignal=" + this.a + ')';
    }
}
