package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;

/* JADX INFO: compiled from: PhotoScreenModule_ProvidePhotoScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W4 implements p015f7.d<x8.h3> {
    private final I4 a;
    private final p042o7.b<OnlinePhotoLogic> b;
    private final p042o7.b<N7.a> c;
    private final p042o7.b<t8.f> d;
    private final p042o7.b<f8.l> e;
    private final p042o7.b<f8.j> f;
    private final p042o7.b<M7.b> g;

    public W4(I4 i4, p042o7.b<OnlinePhotoLogic> bVar, p042o7.b<N7.a> bVar2, p042o7.b<t8.f> bVar3, p042o7.b<f8.l> bVar4, p042o7.b<f8.j> bVar5, p042o7.b<M7.b> bVar6) {
        this.a = i4;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
        this.f = bVar5;
        this.g = bVar6;
    }

    public static W4 a(I4 i4, p042o7.b<OnlinePhotoLogic> bVar, p042o7.b<N7.a> bVar2, p042o7.b<t8.f> bVar3, p042o7.b<f8.l> bVar4, p042o7.b<f8.j> bVar5, p042o7.b<M7.b> bVar6) {
        return new W4(i4, bVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }

    public static x8.h3 c(I4 i4, OnlinePhotoLogic onlinePhotoLogic, N7.a aVar, t8.f fVar, f8.l lVar, f8.j jVar, M7.b bVar) {
        return (x8.h3) p015f7.g.e(i4.a(onlinePhotoLogic, aVar, fVar, lVar, jVar, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.h3 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get());
    }
}
