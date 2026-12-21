package U3;

import com.disney.id.android.services.LogGoService;

/* JADX INFO: compiled from: OneIDModule_ProvideLogGoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v implements p022b7.d<LogGoService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p221qb.z> f11712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p221qb.v> f11713c;

    public v(C1870e c1870e, p139k7.b<p221qb.z> bVar, p139k7.b<p221qb.v> bVar2) {
        this.f11711a = c1870e;
        this.f11712b = bVar;
        this.f11713c = bVar2;
    }

    public static v a(C1870e c1870e, p139k7.b<p221qb.z> bVar, p139k7.b<p221qb.v> bVar2) {
        return new v(c1870e, bVar, bVar2);
    }

    public static LogGoService c(C1870e c1870e, p221qb.z zVar, p221qb.v vVar) {
        return (LogGoService) p022b7.g.e(c1870e.q(zVar, vVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LogGoService get() {
        return c(this.f11711a, this.f11712b.get(), this.f11713c.get());
    }
}
