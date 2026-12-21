package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5479a;

/* JADX INFO: compiled from: AvatarSelectModule_ProvideAvatarSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G0 implements p022b7.d<C5479a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F0 f37841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<I7.b> f37842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p257t8.f> f37843c;

    public G0(F0 f10, p139k7.b<I7.b> bVar, p139k7.b<p257t8.f> bVar2) {
        this.f37841a = f10;
        this.f37842b = bVar;
        this.f37843c = bVar2;
    }

    public static G0 a(F0 f10, p139k7.b<I7.b> bVar, p139k7.b<p257t8.f> bVar2) {
        return new G0(f10, bVar, bVar2);
    }

    public static C5479a c(F0 f10, I7.b bVar, p257t8.f fVar) {
        return (C5479a) p022b7.g.e(f10.a(bVar, fVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5479a get() {
        return c(this.f37841a, this.f37842b.get(), this.f37843c.get());
    }
}
