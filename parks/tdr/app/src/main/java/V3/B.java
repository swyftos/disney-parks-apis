package V3;

import com.disney.id.android.V;

/* JADX INFO: compiled from: OneIDModule_ProvideRecoveryContextFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class B implements f7.d<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4617a;

    public B(C0718e c0718e) {
        this.f4617a = c0718e;
    }

    public static B a(C0718e c0718e) {
        return new B(c0718e);
    }

    public static V c(C0718e c0718e) {
        return (V) f7.g.e(c0718e.w());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public V get() {
        return c(this.f4617a);
    }
}
