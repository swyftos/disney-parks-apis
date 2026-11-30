package kn0;

import dl0.e;
import dl0.j;
import js.l;
import js.m;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u implements e<t> {
    private final j<l0> dispatcherProvider;
    private final j<l> facilityCategoryRepositoryProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<qt.j> facilityTypeContainerProvider;

    private u(j<m> jVar, j<qt.j> jVar2, j<l> jVar3, j<l0> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.facilityCategoryRepositoryProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static u a(j<m> jVar, j<qt.j> jVar2, j<l> jVar3, j<l0> jVar4) {
        return new u(jVar, jVar2, jVar3, jVar4);
    }

    public static t c(m mVar, qt.j jVar, l lVar, l0 l0Var) {
        return new t(mVar, jVar, lVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((m) this.facilityRepositoryProvider.get(), (qt.j) this.facilityTypeContainerProvider.get(), (l) this.facilityCategoryRepositoryProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
