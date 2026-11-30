package l20;

import android.content.Context;
import java.util.Map;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c0 implements dl0.e<b0> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l0> coroutineDispatcherProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<e0> searchEntitlementHandlerProvider;
    private final dl0.j<Map<n80.b, n80.d>> validatorsProvider;

    private c0(dl0.j<js.j> jVar, dl0.j<Map<n80.b, n80.d>> jVar2, dl0.j<Context> jVar3, dl0.j<e0> jVar4, dl0.j<l0> jVar5) {
        this.experienceRepositoryProvider = jVar;
        this.validatorsProvider = jVar2;
        this.contextProvider = jVar3;
        this.searchEntitlementHandlerProvider = jVar4;
        this.coroutineDispatcherProvider = jVar5;
    }

    public static c0 a(dl0.j<js.j> jVar, dl0.j<Map<n80.b, n80.d>> jVar2, dl0.j<Context> jVar3, dl0.j<e0> jVar4, dl0.j<l0> jVar5) {
        return new c0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static b0 c(js.j jVar, Map<n80.b, n80.d> map, Context context, e0 e0Var, l0 l0Var) {
        return new b0(jVar, map, context, e0Var, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((js.j) this.experienceRepositoryProvider.get(), (Map) this.validatorsProvider.get(), (Context) this.contextProvider.get(), (e0) this.searchEntitlementHandlerProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}
