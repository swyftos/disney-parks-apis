package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NotificationSettingsStore;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsScreenModule_ProvideNotificationSettingsScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1654b4 implements p015f7.d<NotificationSettingsStore> {
    private final Z3 a;
    private final p042o7.b<NotificationSettingsActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1654b4(Z3 z3, p042o7.b<NotificationSettingsActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = z3;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1654b4 a(Z3 z3, p042o7.b<NotificationSettingsActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1654b4(z3, bVar, bVar2);
    }

    public static NotificationSettingsStore c(Z3 z3, NotificationSettingsActivity notificationSettingsActivity, androidx.lifecycle.K.b bVar) {
        return (NotificationSettingsStore) p015f7.g.e(z3.b(notificationSettingsActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NotificationSettingsStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
