package s70;

import android.content.Context;
import com.disney.wdpro.commons.config.FlagFilter;
import dl0.e;
import dl0.i;
import dl0.j;
import java.util.Optional;
import js.s;
import kotlinx.coroutines.l0;
import q70.t;
import y20.a0;
import y20.n;
import y20.o;
import y20.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class x implements e<s70.x> {
    private final j<t> badgeCounterViewModelProvider;
    private final j<Context> contextProvider;
    private final j<n> featureMenuFragmentProvider;
    private final j<FlagFilter> flagFilterProvider;
    private final j<s> globalNavRepositoryProvider;
    private final j<o> homeFragmentProvider;
    private final j<l0> ioDispatcherProvider;
    private final t module;
    private final j<w> searchConfigProvider;
    private final j<Optional<a0>> tripsFragmentProvider;

    private x(t tVar, j<Context> jVar, j<w> jVar2, j<o> jVar3, j<Optional<a0>> jVar4, j<n> jVar5, j<s> jVar6, j<FlagFilter> jVar7, j<t> jVar8, j<l0> jVar9) {
        this.module = tVar;
        this.contextProvider = jVar;
        this.searchConfigProvider = jVar2;
        this.homeFragmentProvider = jVar3;
        this.tripsFragmentProvider = jVar4;
        this.featureMenuFragmentProvider = jVar5;
        this.globalNavRepositoryProvider = jVar6;
        this.flagFilterProvider = jVar7;
        this.badgeCounterViewModelProvider = jVar8;
        this.ioDispatcherProvider = jVar9;
    }

    public static x a(t tVar, j<Context> jVar, j<w> jVar2, j<o> jVar3, j<Optional<a0>> jVar4, j<n> jVar5, j<s> jVar6, j<FlagFilter> jVar7, j<t> jVar8, j<l0> jVar9) {
        return new x(tVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static s70.x c(t tVar, Context context, w wVar, o oVar, Optional<a0> optional, n nVar, s sVar, FlagFilter flagFilter, t tVar2, l0 l0Var) {
        return (s70.x) i.e(tVar.d(context, wVar, oVar, optional, nVar, sVar, flagFilter, tVar2, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s70.x get() {
        return c(this.module, (Context) this.contextProvider.get(), (w) this.searchConfigProvider.get(), (o) this.homeFragmentProvider.get(), (Optional) this.tripsFragmentProvider.get(), (n) this.featureMenuFragmentProvider.get(), (s) this.globalNavRepositoryProvider.get(), (FlagFilter) this.flagFilterProvider.get(), (t) this.badgeCounterViewModelProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
