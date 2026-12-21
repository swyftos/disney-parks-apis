package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NicknameChangeScreenStore;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;

/* JADX INFO: compiled from: NicknameChangeScreenModule_ProvideNicknameChangeScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z3 implements p022b7.d<NicknameChangeScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X3 f38084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<NicknameChangeActivity> f38085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38086c;

    public Z3(X3 x10, p139k7.b<NicknameChangeActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38084a = x10;
        this.f38085b = bVar;
        this.f38086c = bVar2;
    }

    public static Z3 a(X3 x10, p139k7.b<NicknameChangeActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new Z3(x10, bVar, bVar2);
    }

    public static NicknameChangeScreenStore c(X3 x10, NicknameChangeActivity nicknameChangeActivity, androidx.lifecycle.K.b bVar) {
        return (NicknameChangeScreenStore) p022b7.g.e(x10.b(nicknameChangeActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NicknameChangeScreenStore get() {
        return c(this.f38084a, this.f38085b.get(), this.f38086c.get());
    }
}
