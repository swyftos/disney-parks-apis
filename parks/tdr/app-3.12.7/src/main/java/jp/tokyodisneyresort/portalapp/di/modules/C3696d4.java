package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NotificationSettingsStore;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsScreenModule_ProvideNotificationSettingsScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3696d4 implements p022b7.d<NotificationSettingsStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3678b4 f38136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<NotificationSettingsActivity> f38137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38138c;

    public C3696d4(C3678b4 c3678b4, p139k7.b<NotificationSettingsActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38136a = c3678b4;
        this.f38137b = bVar;
        this.f38138c = bVar2;
    }

    public static C3696d4 a(C3678b4 c3678b4, p139k7.b<NotificationSettingsActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3696d4(c3678b4, bVar, bVar2);
    }

    public static NotificationSettingsStore c(C3678b4 c3678b4, NotificationSettingsActivity notificationSettingsActivity, androidx.lifecycle.K.b bVar) {
        return (NotificationSettingsStore) p022b7.g.e(c3678b4.b(notificationSettingsActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NotificationSettingsStore get() {
        return c(this.f38136a, this.f38137b.get(), this.f38138c.get());
    }
}
