package cl;

import android.content.Context;
import com.disney.hkdlcore.data.datasource.LocalPreferenceDataSource;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.NetworkManager;
import il.a0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class g implements dl0.e<e> {
    private final dl0.j<Context> a;
    private final dl0.j<NetworkManager> b;
    private final dl0.j<LocalPreferenceDataSource> c;
    private final dl0.j<a0> d;
    private final dl0.j<HKDLCommonResourceManager> e;
    private final dl0.j<a> f;
    private final dl0.j<qm.n> g;

    private g(dl0.j<Context> jVar, dl0.j<NetworkManager> jVar2, dl0.j<LocalPreferenceDataSource> jVar3, dl0.j<a0> jVar4, dl0.j<HKDLCommonResourceManager> jVar5, dl0.j<a> jVar6, dl0.j<qm.n> jVar7) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
        this.d = jVar4;
        this.e = jVar5;
        this.f = jVar6;
        this.g = jVar7;
    }

    public static g a(dl0.j<Context> jVar, dl0.j<NetworkManager> jVar2, dl0.j<LocalPreferenceDataSource> jVar3, dl0.j<a0> jVar4, dl0.j<HKDLCommonResourceManager> jVar5, dl0.j<a> jVar6, dl0.j<qm.n> jVar7) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static e c(Context context, NetworkManager networkManager, LocalPreferenceDataSource localPreferenceDataSource, a0 a0Var, HKDLCommonResourceManager hKDLCommonResourceManager, a aVar, qm.n nVar) {
        return new e(context, networkManager, localPreferenceDataSource, a0Var, hKDLCommonResourceManager, aVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.a.get(), (NetworkManager) this.b.get(), (LocalPreferenceDataSource) this.c.get(), (a0) this.d.get(), (HKDLCommonResourceManager) this.e.get(), (a) this.f.get(), (qm.n) this.g.get());
    }
}
