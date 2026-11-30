package il;

import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.StoreTypeUseCase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class v implements dl0.e<u> {
    private final dl0.j<e> a;
    private final dl0.j<a> b;
    private final dl0.j<StoreTypeUseCase> c;
    private final dl0.j<DataResourceUseCase> d;
    private final dl0.j<a0> e;

    private v(dl0.j<e> jVar, dl0.j<a> jVar2, dl0.j<StoreTypeUseCase> jVar3, dl0.j<DataResourceUseCase> jVar4, dl0.j<a0> jVar5) {
        this.a = jVar;
        this.b = jVar2;
        this.c = jVar3;
        this.d = jVar4;
        this.e = jVar5;
    }

    public static v a(dl0.j<e> jVar, dl0.j<a> jVar2, dl0.j<StoreTypeUseCase> jVar3, dl0.j<DataResourceUseCase> jVar4, dl0.j<a0> jVar5) {
        return new v(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static u c(e eVar, a aVar, StoreTypeUseCase storeTypeUseCase, DataResourceUseCase dataResourceUseCase, a0 a0Var) {
        return new u(eVar, aVar, storeTypeUseCase, dataResourceUseCase, a0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((e) this.a.get(), (a) this.b.get(), (StoreTypeUseCase) this.c.get(), (DataResourceUseCase) this.d.get(), (a0) this.e.get());
    }
}
