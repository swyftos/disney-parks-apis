package com.disney.wdpro.support.di;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class d implements tk0.e<k70.g> {
    private final tk0.j<com.disney.wdpro.support.permissions.b> bluetoothSettingsHelperProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.m> locationSettingsHelperProvider;
    private final c module;
    private final tk0.j<com.disney.wdpro.support.permissions.n> notificationsSettingsHelperProvider;

    public static k70.g b(c cVar, com.disney.wdpro.support.permissions.m mVar, com.disney.wdpro.support.permissions.b bVar, com.disney.wdpro.support.permissions.n nVar) {
        return (k70.g) tk0.i.e(cVar.a(mVar, bVar, nVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public k70.g get() {
        return b(this.module, (com.disney.wdpro.support.permissions.m) this.locationSettingsHelperProvider.get(), (com.disney.wdpro.support.permissions.b) this.bluetoothSettingsHelperProvider.get(), (com.disney.wdpro.support.permissions.n) this.notificationsSettingsHelperProvider.get());
    }
}
