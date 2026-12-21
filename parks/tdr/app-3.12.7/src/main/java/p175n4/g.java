package p175n4;

import p123j4.b;
import p123j4.d;
import p188o4.f;
import p227r4.a;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g implements b<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<a> f48842a;

    public g(p139k7.b<a> bVar) {
        this.f48842a = bVar;
    }

    public static f a(a aVar) {
        return (f) d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(p139k7.b<a> bVar) {
        return new g(bVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f get() {
        return a(this.f48842a.get());
    }
}
