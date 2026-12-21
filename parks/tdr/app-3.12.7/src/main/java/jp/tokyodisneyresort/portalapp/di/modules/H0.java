package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.AvatarSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;

/* JADX INFO: compiled from: AvatarSelectModule_ProvideAvatarSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H0 implements p022b7.d<AvatarSelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F0 f37852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<AvatarSelectActivity> f37853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37854c;

    public H0(F0 f10, p139k7.b<AvatarSelectActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37852a = f10;
        this.f37853b = bVar;
        this.f37854c = bVar2;
    }

    public static H0 a(F0 f10, p139k7.b<AvatarSelectActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new H0(f10, bVar, bVar2);
    }

    public static AvatarSelectScreenStore c(F0 f10, AvatarSelectActivity avatarSelectActivity, androidx.lifecycle.K.b bVar) {
        return (AvatarSelectScreenStore) p022b7.g.e(f10.b(avatarSelectActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AvatarSelectScreenStore get() {
        return c(this.f37852a, this.f37853b.get(), this.f37854c.get());
    }
}
