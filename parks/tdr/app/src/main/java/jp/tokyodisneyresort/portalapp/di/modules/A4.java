package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoKeyScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photokey.PhotoKeyActivity;

/* JADX INFO: compiled from: PhotoKeyScreenModule_ProvidePhotoKeyScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A4 implements p015f7.d<PhotoKeyScreenStore> {
    private final C1860y4 a;
    private final p042o7.b<PhotoKeyActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public A4(C1860y4 c1860y4, p042o7.b<PhotoKeyActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1860y4;
        this.b = bVar;
        this.c = bVar2;
    }

    public static A4 a(C1860y4 c1860y4, p042o7.b<PhotoKeyActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new A4(c1860y4, bVar, bVar2);
    }

    public static PhotoKeyScreenStore c(C1860y4 c1860y4, PhotoKeyActivity photoKeyActivity, androidx.lifecycle.K.b bVar) {
        return (PhotoKeyScreenStore) p015f7.g.e(c1860y4.b(photoKeyActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoKeyScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
