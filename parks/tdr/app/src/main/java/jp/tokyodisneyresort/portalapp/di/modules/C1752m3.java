package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule_ProvideTicketSelectScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1752m3 implements p015f7.d<y8.b> {
    private final C1716i3 a;
    private final p042o7.b<x8.Q1> b;

    public C1752m3(C1716i3 c1716i3, p042o7.b<x8.Q1> bVar) {
        this.a = c1716i3;
        this.b = bVar;
    }

    public static C1752m3 a(C1716i3 c1716i3, p042o7.b<x8.Q1> bVar) {
        return new C1752m3(c1716i3, bVar);
    }

    public static y8.b c(C1716i3 c1716i3, x8.Q1 q1) {
        return (y8.b) p015f7.g.e(c1716i3.c(q1));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y8.b get() {
        return c(this.a, this.b.get());
    }
}
