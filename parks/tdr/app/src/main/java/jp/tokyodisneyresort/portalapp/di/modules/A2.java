package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.LoginScreenStore;
import jp.tokyodisneyresort.portalapp.ui.login.LoginActivity;

/* JADX INFO: compiled from: LoginModule_ProvideLoginScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A2 implements p015f7.d<LoginScreenStore> {
    private final C1858y2 a;
    private final p042o7.b<LoginActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public A2(C1858y2 c1858y2, p042o7.b<LoginActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1858y2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static A2 a(C1858y2 c1858y2, p042o7.b<LoginActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new A2(c1858y2, bVar, bVar2);
    }

    public static LoginScreenStore c(C1858y2 c1858y2, LoginActivity loginActivity, androidx.lifecycle.K.b bVar) {
        return (LoginScreenStore) p015f7.g.e(c1858y2.b(loginActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
