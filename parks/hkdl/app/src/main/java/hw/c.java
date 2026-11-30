package hw;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001BL\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0011\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u001f\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001d¨\u0006\u001e"}, d2 = {"Lhw/c;", "Lr60/a;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lt60/a;", "mobileNotificationApiClient", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lo60/a;", "analyticsCacheUiPreference", "Lqm/n;", "crashHelper", "", "Lq60/b;", "Lkotlin/jvm/JvmSuppressWildcards;", "subscriptionListsListeners", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lt60/a;Lkotlinx/coroutines/l0;Lo60/a;Lqm/n;Ljava/util/Set;)V", "", "c", "()V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lt60/a;", "Lkotlinx/coroutines/l0;", "Lo60/a;", "Lqm/n;", "Ljava/util/Set;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends r60.a {
    private final o60.a analyticsCacheUiPreference;
    private final AuthenticationManager authenticationManager;
    private final l0 coroutineDispatcher;
    private final n crashHelper;
    private final LiveConfigurations liveConfigurations;
    private final t60.a mobileNotificationApiClient;
    private final Set<q60.b> subscriptionListsListeners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public c(LiveConfigurations liveConfigurations, AuthenticationManager authenticationManager, t60.a aVar, l0 l0Var, o60.a aVar2, n nVar, Set<q60.b> set) {
        super(liveConfigurations, authenticationManager, aVar, l0Var, aVar2, nVar, set);
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar, "mobileNotificationApiClient");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsCacheUiPreference");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(set, "subscriptionListsListeners");
        this.liveConfigurations = liveConfigurations;
        this.authenticationManager = authenticationManager;
        this.mobileNotificationApiClient = aVar;
        this.coroutineDispatcher = l0Var;
        this.analyticsCacheUiPreference = aVar2;
        this.crashHelper = nVar;
        this.subscriptionListsListeners = set;
    }

    public void c() {
        String publicList;
        ExperienceInfo.PushNotificationsServiceConfig mobileNotificationServiceConfig = this.liveConfigurations.getMobileNotificationServiceConfig();
        if (mobileNotificationServiceConfig == null || (publicList = mobileNotificationServiceConfig.getPublicList()) == null) {
            return;
        }
        List listListOf = CollectionsKt.listOf(new u60.a(publicList, publicList, "", "", "", true, true));
        this.analyticsCacheUiPreference.b(listListOf);
        d(listListOf);
    }
}
