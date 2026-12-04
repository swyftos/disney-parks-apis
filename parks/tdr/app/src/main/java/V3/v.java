package V3;

import com.disney.id.android.services.LogGoService;

/* JADX INFO: compiled from: OneIDModule_ProvideLogGoServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v implements f7.d<LogGoService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0718e f4690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<qb.z> f4691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<qb.v> f4692c;

    public v(C0718e c0718e, o7.b<qb.z> bVar, o7.b<qb.v> bVar2) {
        this.f4690a = c0718e;
        this.f4691b = bVar;
        this.f4692c = bVar2;
    }

    public static v a(C0718e c0718e, o7.b<qb.z> bVar, o7.b<qb.v> bVar2) {
        return new v(c0718e, bVar, bVar2);
    }

    public static LogGoService c(C0718e c0718e, qb.z zVar, qb.v vVar) {
        return (LogGoService) f7.g.e(c0718e.q(zVar, vVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LogGoService get() {
        return c(this.f4690a, (qb.z) this.f4691b.get(), (qb.v) this.f4692c.get());
    }
}
