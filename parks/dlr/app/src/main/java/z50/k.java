package z50;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Set;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0011\u0010\u0013\u001a\r\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u00120\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lz50/k;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Ld60/a;", "mobileNotificationApiClient", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "La60/a;", "analyticsCacheUiPreference", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "Lc60/b;", "Lkotlin/jvm/JvmSuppressWildcards;", "subscriptionListsListeners", "Lcom/disney/wdpro/ref_unify_messaging/manager/a;", "a", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/httpclient/authentication/f;Ld60/a;Lkotlinx/coroutines/l0;La60/a;Lcom/disney/wdpro/analytics/o;Ljava/util/Set;)Lcom/disney/wdpro/ref_unify_messaging/manager/a;", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class k {
    @Singleton
    @NotNull
    public final com.disney.wdpro.ref_unify_messaging.manager.a a(@NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.httpclient.authentication.f authenticationManager, @NotNull d60.a mobileNotificationApiClient, @Named("ioDispatcher") @NotNull l0 coroutineDispatcher, @NotNull a60.a analyticsCacheUiPreference, @NotNull o crashHelper, @NotNull Set<c60.b> subscriptionListsListeners) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileNotificationApiClient, "mobileNotificationApiClient");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(analyticsCacheUiPreference, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(subscriptionListsListeners, "subscriptionListsListeners");
        return new com.disney.wdpro.ref_unify_messaging.manager.a(liveConfigurations, authenticationManager, mobileNotificationApiClient, coroutineDispatcher, analyticsCacheUiPreference, crashHelper, subscriptionListsListeners);
    }
}
