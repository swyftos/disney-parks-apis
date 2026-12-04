package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photomap.PhotoMapActivity;

/* JADX INFO: compiled from: PhotoMapScreenModule_ProvidePhotoMapScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G4 implements p015f7.d<PhotoMapScreenStore> {
    private final C4 a;
    private final p042o7.b<PhotoMapActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public G4(C4 c4, p042o7.b<PhotoMapActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c4;
        this.b = bVar;
        this.c = bVar2;
    }

    public static G4 a(C4 c4, p042o7.b<PhotoMapActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new G4(c4, bVar, bVar2);
    }

    public static PhotoMapScreenStore c(C4 c4, PhotoMapActivity photoMapActivity, androidx.lifecycle.K.b bVar) {
        return (PhotoMapScreenStore) p015f7.g.e(c4.b(photoMapActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoMapScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
