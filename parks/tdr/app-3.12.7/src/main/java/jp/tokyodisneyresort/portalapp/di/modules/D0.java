package jp.tokyodisneyresort.portalapp.di.modules;

import java.util.Map;

/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideViewModelFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D0 implements p022b7.d<androidx.lifecycle.K.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Map<Class<? extends androidx.p013lifecycle.I>, p139k7.b<androidx.p013lifecycle.I>>> f37813a;

    public D0(p139k7.b<Map<Class<? extends androidx.p013lifecycle.I>, p139k7.b<androidx.p013lifecycle.I>>> bVar) {
        this.f37813a = bVar;
    }

    public static D0 a(p139k7.b<Map<Class<? extends androidx.p013lifecycle.I>, p139k7.b<androidx.p013lifecycle.I>>> bVar) {
        return new D0(bVar);
    }

    public static androidx.lifecycle.K.b c(Map<Class<? extends androidx.p013lifecycle.I>, p139k7.b<androidx.p013lifecycle.I>> map) {
        return (androidx.lifecycle.K.b) p022b7.g.e(C3701e0.INSTANCE.y(map));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.K.b get() {
        return c(this.f37813a.get());
    }
}
