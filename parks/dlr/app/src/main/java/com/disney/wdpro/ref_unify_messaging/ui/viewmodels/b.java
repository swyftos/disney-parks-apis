package com.disney.wdpro.ref_unify_messaging.ui.viewmodels;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import java.util.Set;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class b implements e<a> {
    private final j<a60.a> analyticsCacheUiPreferenceProvider;
    private final j<Context> contextProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<o> crashHelperProvider;
    private final j<d60.a> mobileNotificationApiClientProvider;
    private final j<Set<c60.b>> subscriptionListsListenersProvider;

    private b(j<Context> jVar, j<d60.a> jVar2, j<l0> jVar3, j<a60.a> jVar4, j<o> jVar5, j<Set<c60.b>> jVar6) {
        this.contextProvider = jVar;
        this.mobileNotificationApiClientProvider = jVar2;
        this.coroutineDispatcherProvider = jVar3;
        this.analyticsCacheUiPreferenceProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.subscriptionListsListenersProvider = jVar6;
    }

    public static b a(j<Context> jVar, j<d60.a> jVar2, j<l0> jVar3, j<a60.a> jVar4, j<o> jVar5, j<Set<c60.b>> jVar6) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static a c(Context context, d60.a aVar, l0 l0Var, a60.a aVar2, o oVar, Set<c60.b> set) {
        return new a(context, aVar, l0Var, aVar2, oVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (d60.a) this.mobileNotificationApiClientProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (a60.a) this.analyticsCacheUiPreferenceProvider.get(), (o) this.crashHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
