package jp.tokyodisneyresort.portalapp.di.modules;

import java.util.Map;

/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideViewModelFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B0 implements p015f7.d<androidx.lifecycle.K.b> {
    private final p042o7.b<Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>>> a;

    public B0(p042o7.b<Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>>> bVar) {
        this.a = bVar;
    }

    public static B0 a(p042o7.b<Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>>> bVar) {
        return new B0(bVar);
    }

    public static androidx.lifecycle.K.b c(Map<Class<? extends androidx.lifecycle.I>, p042o7.b<androidx.lifecycle.I>> map) {
        return (androidx.lifecycle.K.b) p015f7.g.e(C1677e0.INSTANCE.w(map));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.K.b get() {
        return c(this.a.get());
    }
}
