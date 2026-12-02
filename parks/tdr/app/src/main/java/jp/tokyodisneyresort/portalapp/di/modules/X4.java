package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;

/* JADX INFO: compiled from: PhotoScreenModule_ProvidePhotoScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X4 implements p015f7.d<PhotoScreenStore> {
    private final I4 a;
    private final p042o7.b<PhotoActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public X4(I4 i4, p042o7.b<PhotoActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = i4;
        this.b = bVar;
        this.c = bVar2;
    }

    public static X4 a(I4 i4, p042o7.b<PhotoActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new X4(i4, bVar, bVar2);
    }

    public static PhotoScreenStore c(I4 i4, PhotoActivity photoActivity, androidx.lifecycle.K.b bVar) {
        return (PhotoScreenStore) p015f7.g.e(i4.b(photoActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
