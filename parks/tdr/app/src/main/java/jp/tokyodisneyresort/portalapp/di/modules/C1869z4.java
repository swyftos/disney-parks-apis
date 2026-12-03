package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PhotoKeyScreenModule_ProvidePhotoKeyScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1869z4 implements p015f7.d<x8.f3> {
    private final C1860y4 a;
    private final p042o7.b<OnlinePhotoLogic> b;

    public C1869z4(C1860y4 c1860y4, p042o7.b<OnlinePhotoLogic> bVar) {
        this.a = c1860y4;
        this.b = bVar;
    }

    public static C1869z4 a(C1860y4 c1860y4, p042o7.b<OnlinePhotoLogic> bVar) {
        return new C1869z4(c1860y4, bVar);
    }

    public static x8.f3 c(C1860y4 c1860y4, OnlinePhotoLogic onlinePhotoLogic) {
        return (x8.f3) p015f7.g.e(c1860y4.a(onlinePhotoLogic));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.f3 get() {
        return c(this.a, this.b.get());
    }
}
