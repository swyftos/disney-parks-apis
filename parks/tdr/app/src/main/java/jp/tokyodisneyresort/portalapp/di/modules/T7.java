package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.UserSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.user.UserSettingsActivity;

/* JADX INFO: compiled from: UserSettingsScreenModule_ProvideUserSettingsScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T7 implements p015f7.d<UserSettingsScreenStore> {
    private final R7 a;
    private final p042o7.b<UserSettingsActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public T7(R7 r9, p042o7.b<UserSettingsActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = r9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static T7 a(R7 r9, p042o7.b<UserSettingsActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new T7(r9, bVar, bVar2);
    }

    public static UserSettingsScreenStore c(R7 r9, UserSettingsActivity userSettingsActivity, androidx.lifecycle.K.b bVar) {
        return (UserSettingsScreenStore) p015f7.g.e(r9.b(userSettingsActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserSettingsScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
