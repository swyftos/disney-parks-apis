package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoKeyScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;

/* JADX INFO: compiled from: PhotoKeyScreenModule_ProvidePhotoKeyScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C4 implements p022b7.d<PhotoKeyScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A4 f37805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PhotoKeyActivity> f37806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37807c;

    public C4(A4 a10, p139k7.b<PhotoKeyActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37805a = a10;
        this.f37806b = bVar;
        this.f37807c = bVar2;
    }

    public static C4 a(A4 a10, p139k7.b<PhotoKeyActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C4(a10, bVar, bVar2);
    }

    public static PhotoKeyScreenStore c(A4 a10, PhotoKeyActivity photoKeyActivity, androidx.lifecycle.K.b bVar) {
        return (PhotoKeyScreenStore) p022b7.g.e(a10.b(photoKeyActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoKeyScreenStore get() {
        return c(this.f37805a, this.f37806b.get(), this.f37807c.get());
    }
}
