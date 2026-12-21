package bo.app;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class p3 implements p2 {
    private final String a;
    private final a2 b;

    public p3(String str, a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "originalRequest");
        this.a = str;
        this.b = a2Var;
    }

    @Override // bo.app.p2
    public String a() {
        return this.a;
    }

    public a2 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return Intrinsics.areEqual(a(), p3Var.a()) && Intrinsics.areEqual(b(), p3Var.b());
    }

    public int hashCode() {
        return ((a() == null ? 0 : a().hashCode()) * 31) + b().hashCode();
    }

    public String toString() {
        return "NetworkCommunicationFailureResponseError(errorMessage=" + a() + ", originalRequest=" + b() + ')';
    }
}
