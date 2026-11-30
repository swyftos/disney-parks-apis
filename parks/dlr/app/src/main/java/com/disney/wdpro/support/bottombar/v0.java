package com.disney.wdpro.support.bottombar;

import android.content.Context;
import com.disney.wdpro.commons.config.FlagFilter;
import com.disney.wdpro.park.settings.b0;
import com.disney.wdpro.park.settings.n;
import com.disney.wdpro.park.settings.o;
import com.disney.wdpro.park.settings.x;
import com.disney.wdpro.support.badging.u;
import java.util.Optional;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.i;
import tk0.j;
import yn.r;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class v0 implements e<x> {
    private final j<u> badgeCounterViewModelProvider;
    private final j<Context> contextProvider;
    private final j<n> featureMenuFragmentProvider;
    private final j<FlagFilter> flagFilterProvider;
    private final j<r> globalNavRepositoryProvider;
    private final j<o> homeFragmentProvider;
    private final j<l0> ioDispatcherProvider;
    private final r0 module;
    private final j<x> searchConfigProvider;
    private final j<Optional<b0>> tripsFragmentProvider;

    private v0(r0 r0Var, j<Context> jVar, j<x> jVar2, j<o> jVar3, j<Optional<b0>> jVar4, j<n> jVar5, j<r> jVar6, j<FlagFilter> jVar7, j<u> jVar8, j<l0> jVar9) {
        this.module = r0Var;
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

    public static v0 a(r0 r0Var, j<Context> jVar, j<x> jVar2, j<o> jVar3, j<Optional<b0>> jVar4, j<n> jVar5, j<r> jVar6, j<FlagFilter> jVar7, j<u> jVar8, j<l0> jVar9) {
        return new v0(r0Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static x c(r0 r0Var, Context context, x xVar, o oVar, Optional<b0> optional, n nVar, r rVar, FlagFilter flagFilter, u uVar, l0 l0Var) {
        return (x) i.e(r0Var.d(context, xVar, oVar, optional, nVar, rVar, flagFilter, uVar, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c(this.module, (Context) this.contextProvider.get(), (x) this.searchConfigProvider.get(), (o) this.homeFragmentProvider.get(), (Optional) this.tripsFragmentProvider.get(), (n) this.featureMenuFragmentProvider.get(), (r) this.globalNavRepositoryProvider.get(), (FlagFilter) this.flagFilterProvider.get(), (u) this.badgeCounterViewModelProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
