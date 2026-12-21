package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.LoginScreenStore;
import jp.tokyodisneyresort.portalapp.ui.login.LoginActivity;

/* JADX INFO: compiled from: LoginModule_ProvideLoginScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2 implements p022b7.d<LoginScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A2 f37799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<LoginActivity> f37800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37801c;

    public C2(A2 a10, p139k7.b<LoginActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37799a = a10;
        this.f37800b = bVar;
        this.f37801c = bVar2;
    }

    public static C2 a(A2 a10, p139k7.b<LoginActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C2(a10, bVar, bVar2);
    }

    public static LoginScreenStore c(A2 a10, LoginActivity loginActivity, androidx.lifecycle.K.b bVar) {
        return (LoginScreenStore) p022b7.g.e(a10.b(loginActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginScreenStore get() {
        return c(this.f37799a, this.f37800b.get(), this.f37801c.get());
    }
}
