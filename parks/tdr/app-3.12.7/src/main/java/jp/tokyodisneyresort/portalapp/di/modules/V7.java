package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.UserSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.user.UserSettingsActivity;

/* JADX INFO: compiled from: UserSettingsScreenModule_ProvideUserSettingsScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V7 implements p022b7.d<UserSettingsScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T7 f38037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<UserSettingsActivity> f38038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38039c;

    public V7(T7 t10, p139k7.b<UserSettingsActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38037a = t10;
        this.f38038b = bVar;
        this.f38039c = bVar2;
    }

    public static V7 a(T7 t10, p139k7.b<UserSettingsActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new V7(t10, bVar, bVar2);
    }

    public static UserSettingsScreenStore c(T7 t10, UserSettingsActivity userSettingsActivity, androidx.lifecycle.K.b bVar) {
        return (UserSettingsScreenStore) p022b7.g.e(t10.b(userSettingsActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserSettingsScreenStore get() {
        return c(this.f38037a, this.f38038b.get(), this.f38039c.get());
    }
}
