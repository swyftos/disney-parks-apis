package xv;

import android.app.Application;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d2 implements dl0.e<kw.a> {
    private final dl0.j<Application> applicationProvider;
    private final dl0.j<jw.f> environmentProvider;
    private final c2 module;

    private d2(c2 c2Var, dl0.j<Application> jVar, dl0.j<jw.f> jVar2) {
        this.module = c2Var;
        this.applicationProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static d2 a(c2 c2Var, dl0.j<Application> jVar, dl0.j<jw.f> jVar2) {
        return new d2(c2Var, jVar, jVar2);
    }

    public static kw.a c(c2 c2Var, Application application, jw.f fVar) {
        return (kw.a) dl0.i.e(c2Var.a(application, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kw.a get() {
        return c(this.module, (Application) this.applicationProvider.get(), (jw.f) this.environmentProvider.get());
    }
}
