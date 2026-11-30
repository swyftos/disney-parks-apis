package p000p20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;
import q70.t;
import s70.i0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements e<a> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<t> badgeCounterViewModelProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<e> photoPassManagerProvider;

    private b(j<e> jVar, j<t> jVar2, j<AuthenticationManager> jVar3, j<i0> jVar4, j<l0> jVar5) {
        this.photoPassManagerProvider = jVar;
        this.badgeCounterViewModelProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.navigationBarStrategyProvider = jVar4;
        this.ioDispatcherProvider = jVar5;
    }

    public static b a(j<e> jVar, j<t> jVar2, j<AuthenticationManager> jVar3, j<i0> jVar4, j<l0> jVar5) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(e eVar, t tVar, AuthenticationManager authenticationManager, i0 i0Var, l0 l0Var) {
        return new a(eVar, tVar, authenticationManager, i0Var, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((e) this.photoPassManagerProvider.get(), (t) this.badgeCounterViewModelProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (i0) this.navigationBarStrategyProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
