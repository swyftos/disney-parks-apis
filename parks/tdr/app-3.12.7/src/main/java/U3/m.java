package U3;

import android.content.Context;
import com.disney.id.android.InterfaceC2537f;

/* JADX INFO: compiled from: OneIDModule_ProvideEventQueueFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m implements p022b7.d<p005a4.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Context> f11693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<InterfaceC2537f> f11694c;

    public m(C1870e c1870e, p139k7.b<Context> bVar, p139k7.b<InterfaceC2537f> bVar2) {
        this.f11692a = c1870e;
        this.f11693b = bVar;
        this.f11694c = bVar2;
    }

    public static m a(C1870e c1870e, p139k7.b<Context> bVar, p139k7.b<InterfaceC2537f> bVar2) {
        return new m(c1870e, bVar, bVar2);
    }

    public static p005a4.d c(C1870e c1870e, Context context, InterfaceC2537f interfaceC2537f) {
        return (p005a4.d) p022b7.g.e(c1870e.h(context, interfaceC2537f));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p005a4.d get() {
        return c(this.f11692a, this.f11693b.get(), this.f11694c.get());
    }
}
