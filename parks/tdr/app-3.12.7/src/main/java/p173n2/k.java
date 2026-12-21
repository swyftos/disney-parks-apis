package p173n2;

import java.util.Arrays;

/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f48813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f48814b;

    public k(V v10) {
        this.f48813a = v10;
        this.f48814b = null;
    }

    public Throwable a() {
        return this.f48814b;
    }

    public V b() {
        return this.f48813a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (b() != null && b().equals(kVar.b())) {
            return true;
        }
        if (a() == null || kVar.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public k(Throwable th) {
        this.f48814b = th;
        this.f48813a = null;
    }
}
