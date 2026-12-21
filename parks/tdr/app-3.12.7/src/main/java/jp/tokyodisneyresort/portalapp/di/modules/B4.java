package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;

/* JADX INFO: compiled from: PhotoKeyScreenModule_ProvidePhotoKeyScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B4 implements p022b7.d<p296w8.F3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A4 f37790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<OnlinePhotoLogic> f37791b;

    public B4(A4 a10, p139k7.b<OnlinePhotoLogic> bVar) {
        this.f37790a = a10;
        this.f37791b = bVar;
    }

    public static B4 a(A4 a10, p139k7.b<OnlinePhotoLogic> bVar) {
        return new B4(a10, bVar);
    }

    public static p296w8.F3 c(A4 a10, OnlinePhotoLogic onlinePhotoLogic) {
        return (p296w8.F3) p022b7.g.e(a10.a(onlinePhotoLogic));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.F3 get() {
        return c(this.f37790a, this.f37791b.get());
    }
}
