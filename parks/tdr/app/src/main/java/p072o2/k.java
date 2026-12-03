package p072o2;

import java.util.Arrays;

/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f19219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f19220b;

    public k(V v4) {
        this.f19219a = v4;
        this.f19220b = null;
    }

    public Throwable a() {
        return this.f19220b;
    }

    public V b() {
        return this.f19219a;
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
        this.f19220b = th;
        this.f19219a = null;
    }
}
