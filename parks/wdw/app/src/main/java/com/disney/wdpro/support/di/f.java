package com.disney.wdpro.support.di;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public final class f implements jm0.e<com.disney.wdpro.support.ftue.e> {
    private final jm0.j<com.disney.wdpro.support.permissions.b> bluetoothSettingsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> locationSettingsHelperProvider;
    private final c module;
    private final jm0.j<com.disney.wdpro.support.permissions.n> notificationsSettingsHelperProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.o> overrideSettingsHelperProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;

    private f(c cVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.permissions.a0> jVar2, jm0.j<com.disney.wdpro.support.permissions.m> jVar3, jm0.j<com.disney.wdpro.support.permissions.b> jVar4, jm0.j<com.disney.wdpro.support.permissions.n> jVar5, jm0.j<com.disney.wdpro.support.permissions.o> jVar6) {
        this.module = cVar;
        this.contextProvider = jVar;
        this.permissionsUtilProvider = jVar2;
        this.locationSettingsHelperProvider = jVar3;
        this.bluetoothSettingsHelperProvider = jVar4;
        this.notificationsSettingsHelperProvider = jVar5;
        this.overrideSettingsHelperProvider = jVar6;
    }

    public static f a(c cVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.support.permissions.a0> jVar2, jm0.j<com.disney.wdpro.support.permissions.m> jVar3, jm0.j<com.disney.wdpro.support.permissions.b> jVar4, jm0.j<com.disney.wdpro.support.permissions.n> jVar5, jm0.j<com.disney.wdpro.support.permissions.o> jVar6) {
        return new f(cVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static com.disney.wdpro.support.ftue.e c(c cVar, Context context, com.disney.wdpro.support.permissions.a0 a0Var, com.disney.wdpro.support.permissions.m mVar, com.disney.wdpro.support.permissions.b bVar, com.disney.wdpro.support.permissions.n nVar, com.disney.wdpro.support.permissions.o oVar) {
        return (com.disney.wdpro.support.ftue.e) jm0.i.e(cVar.c(context, a0Var, mVar, bVar, nVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.ftue.e get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.support.permissions.a0) this.permissionsUtilProvider.get(), (com.disney.wdpro.support.permissions.m) this.locationSettingsHelperProvider.get(), (com.disney.wdpro.support.permissions.b) this.bluetoothSettingsHelperProvider.get(), (com.disney.wdpro.support.permissions.n) this.notificationsSettingsHelperProvider.get(), (com.disney.wdpro.support.permissions.o) this.overrideSettingsHelperProvider.get());
    }
}
