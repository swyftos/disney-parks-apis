package x60;

import android.content.Context;
import dl0.e;
import dl0.j;
import java.util.Set;
import kotlinx.coroutines.l0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements e<a> {
    private final j<o60.a> analyticsCacheUiPreferenceProvider;
    private final j<Context> contextProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<n> crashHelperProvider;
    private final j<t60.a> mobileNotificationApiClientProvider;
    private final j<Set<q60.b>> subscriptionListsListenersProvider;

    private b(j<Context> jVar, j<t60.a> jVar2, j<l0> jVar3, j<o60.a> jVar4, j<n> jVar5, j<Set<q60.b>> jVar6) {
        this.contextProvider = jVar;
        this.mobileNotificationApiClientProvider = jVar2;
        this.coroutineDispatcherProvider = jVar3;
        this.analyticsCacheUiPreferenceProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.subscriptionListsListenersProvider = jVar6;
    }

    public static b a(j<Context> jVar, j<t60.a> jVar2, j<l0> jVar3, j<o60.a> jVar4, j<n> jVar5, j<Set<q60.b>> jVar6) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static a c(Context context, t60.a aVar, l0 l0Var, o60.a aVar2, n nVar, Set<q60.b> set) {
        return new a(context, aVar, l0Var, aVar2, nVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (t60.a) this.mobileNotificationApiClientProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (o60.a) this.analyticsCacheUiPreferenceProvider.get(), (n) this.crashHelperProvider.get(), (Set) this.subscriptionListsListenersProvider.get());
    }
}
