package com.disney.wdpro.ref_unify_messaging.ui.viewmodels;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import java.util.Set;
import jm0.e;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes26.dex */
public final class b implements e<a> {
    private final j<m60.a> analyticsCacheUiPreferenceProvider;
    private final j<Context> contextProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<o> crashHelperProvider;
    private final j<p60.a> mobileNotificationApiClientProvider;
    private final j<Set<o60.b>> subscriptionListsListenersProvider;

    private b(j<Context> jVar, j<p60.a> jVar2, j<l0> jVar3, j<m60.a> jVar4, j<o> jVar5, j<Set<o60.b>> jVar6) {
        this.contextProvider = jVar;
        this.mobileNotificationApiClientProvider = jVar2;
        this.coroutineDispatcherProvider = jVar3;
        this.analyticsCacheUiPreferenceProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.subscriptionListsListenersProvider = jVar6;
    }

    public static b a(j<Context> jVar, j<p60.a> jVar2, j<l0> jVar3, j<m60.a> jVar4, j<o> jVar5, j<Set<o60.b>> jVar6) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static a c(Context context, p60.a aVar, l0 l0Var, m60.a aVar2, o oVar, Set<o60.b> set) {
        return new a(context, aVar, l0Var, aVar2, oVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (p60.a) this.mobileNotificationApiClientProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (m60.a) this.analyticsCacheUiPreferenceProvider.get(), (o) this.crashHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
