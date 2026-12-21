package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;

/* JADX INFO: compiled from: PhotoMapScreenModule_ProvidePhotoMapScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I4 implements p022b7.d<PhotoMapScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E4 f37870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PhotoMapActivity> f37871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37872c;

    public I4(E4 e10, p139k7.b<PhotoMapActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37870a = e10;
        this.f37871b = bVar;
        this.f37872c = bVar2;
    }

    public static I4 a(E4 e10, p139k7.b<PhotoMapActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new I4(e10, bVar, bVar2);
    }

    public static PhotoMapScreenStore c(E4 e10, PhotoMapActivity photoMapActivity, androidx.lifecycle.K.b bVar) {
        return (PhotoMapScreenStore) p022b7.g.e(e10.b(photoMapActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoMapScreenStore get() {
        return c(this.f37870a, this.f37871b.get(), this.f37872c.get());
    }
}
