package pv;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.das.api.DasApi;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s implements dl0.e<r> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<q70.t> badgeCounterViewModelProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l0> coroutineDispatcherProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<DasApi> dasApiProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<qo.a> featureFlagDataHandlerProvider;
    private final dl0.j<mw.t> itineraryCacheApiClientProvider;
    private final dl0.j<js.o> moreFeatureMenuRepositoryProvider;

    private s(dl0.j<Context> jVar, dl0.j<bp.a> jVar2, dl0.j<js.o> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<q70.t> jVar5, dl0.j<DasApi> jVar6, dl0.j<mw.t> jVar7, dl0.j<js.j> jVar8, dl0.j<l0> jVar9, dl0.j<qm.n> jVar10, dl0.j<qo.a> jVar11) {
        this.contextProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.moreFeatureMenuRepositoryProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.badgeCounterViewModelProvider = jVar5;
        this.dasApiProvider = jVar6;
        this.itineraryCacheApiClientProvider = jVar7;
        this.experienceRepositoryProvider = jVar8;
        this.coroutineDispatcherProvider = jVar9;
        this.crashHelperProvider = jVar10;
        this.featureFlagDataHandlerProvider = jVar11;
    }

    public static s a(dl0.j<Context> jVar, dl0.j<bp.a> jVar2, dl0.j<js.o> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<q70.t> jVar5, dl0.j<DasApi> jVar6, dl0.j<mw.t> jVar7, dl0.j<js.j> jVar8, dl0.j<l0> jVar9, dl0.j<qm.n> jVar10, dl0.j<qo.a> jVar11) {
        return new s(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static r c(Context context, bp.a aVar, js.o oVar, AuthenticationManager authenticationManager, q70.t tVar, DasApi dasApi, bl0.a<mw.t> aVar2, js.j jVar, l0 l0Var, qm.n nVar) {
        return new r(context, aVar, oVar, authenticationManager, tVar, dasApi, aVar2, jVar, l0Var, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        r rVarC = c((Context) this.contextProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (js.o) this.moreFeatureMenuRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (q70.t) this.badgeCounterViewModelProvider.get(), (DasApi) this.dasApiProvider.get(), dl0.d.b(this.itineraryCacheApiClientProvider), (js.j) this.experienceRepositoryProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (qm.n) this.crashHelperProvider.get());
        p20.d.a(rVarC, (qo.a) this.featureFlagDataHandlerProvider.get());
        return rVarC;
    }
}
