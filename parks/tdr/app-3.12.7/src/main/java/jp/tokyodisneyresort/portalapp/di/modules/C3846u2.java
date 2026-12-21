package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdModule_ProvideJoinGroupIdStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3846u2 implements p022b7.d<JoinGroupIdStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3828s2 f38314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<JoinGroupIdActivity> f38315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38316c;

    public C3846u2(C3828s2 c3828s2, p139k7.b<JoinGroupIdActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38314a = c3828s2;
        this.f38315b = bVar;
        this.f38316c = bVar2;
    }

    public static C3846u2 a(C3828s2 c3828s2, p139k7.b<JoinGroupIdActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3846u2(c3828s2, bVar, bVar2);
    }

    public static JoinGroupIdStore c(C3828s2 c3828s2, JoinGroupIdActivity joinGroupIdActivity, androidx.lifecycle.K.b bVar) {
        return (JoinGroupIdStore) p022b7.g.e(c3828s2.b(joinGroupIdActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JoinGroupIdStore get() {
        return c(this.f38314a, this.f38315b.get(), this.f38316c.get());
    }
}
