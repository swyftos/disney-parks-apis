package b80;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class f implements dl0.e<g80.e> {
    private final dl0.j<wo.b> bluetoothSettingsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<wo.m> locationSettingsHelperProvider;
    private final c module;
    private final dl0.j<wo.n> notificationsSettingsHelperProvider;
    private final dl0.j<wo.o> overrideSettingsHelperProvider;
    private final dl0.j<wo.a0> permissionsUtilProvider;

    private f(c cVar, dl0.j<Context> jVar, dl0.j<wo.a0> jVar2, dl0.j<wo.m> jVar3, dl0.j<wo.b> jVar4, dl0.j<wo.n> jVar5, dl0.j<wo.o> jVar6) {
        this.module = cVar;
        this.contextProvider = jVar;
        this.permissionsUtilProvider = jVar2;
        this.locationSettingsHelperProvider = jVar3;
        this.bluetoothSettingsHelperProvider = jVar4;
        this.notificationsSettingsHelperProvider = jVar5;
        this.overrideSettingsHelperProvider = jVar6;
    }

    public static f a(c cVar, dl0.j<Context> jVar, dl0.j<wo.a0> jVar2, dl0.j<wo.m> jVar3, dl0.j<wo.b> jVar4, dl0.j<wo.n> jVar5, dl0.j<wo.o> jVar6) {
        return new f(cVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static g80.e c(c cVar, Context context, wo.a0 a0Var, wo.m mVar, wo.b bVar, wo.n nVar, wo.o oVar) {
        return (g80.e) dl0.i.e(cVar.c(context, a0Var, mVar, bVar, nVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g80.e get() {
        return c(this.module, (Context) this.contextProvider.get(), (wo.a0) this.permissionsUtilProvider.get(), (wo.m) this.locationSettingsHelperProvider.get(), (wo.b) this.bluetoothSettingsHelperProvider.get(), (wo.n) this.notificationsSettingsHelperProvider.get(), (wo.o) this.overrideSettingsHelperProvider.get());
    }
}
