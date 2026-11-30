package ul;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.android.mdx.application.n;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FeatureMenuItem;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.support.badging.u;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import oo.j;
import oo.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B{\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J!\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00106¨\u00067"}, d2 = {"Lul/f;", "Lcom/disney/wdpro/park/morescreen/c;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/android/mdx/application/n;", "wdwNavigationEntriesProvider", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Loo/o;", "moreFeatureMenuRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lim0/a;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/ma/das/api/DasApi;", "dasApi", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Loo/j;", "experienceRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Ldm/a;", "dynamicChatActivity", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/android/mdx/application/n;Lcom/disney/wdpro/commons/config/LiveConfigurations;Loo/o;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lim0/a;Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/ma/das/api/DasApi;Lkotlinx/coroutines/l0;Loo/j;Lcom/disney/wdpro/analytics/o;Ldm/a;)V", "Lcom/disney/wdpro/facility/model/FeatureMenuItem;", "featureMenuItem", "", "R", "(Lcom/disney/wdpro/facility/model/FeatureMenuItem;)Z", "Lam/b;", "featureToggles", "U", "(Lam/b;)Z", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "C", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "id", "url", "Landroid/content/Intent;", "H", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/content/Context;", "Lcom/disney/wdpro/android/mdx/application/n;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Ldm/a;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends com.disney.wdpro.park.morescreen.c {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final dm.a dynamicChatActivity;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final n wdwNavigationEntriesProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public f(@NotNull Context context, @NotNull n nVar, @NotNull LiveConfigurations liveConfigurations, @NotNull o oVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull AuthenticationManager authenticationManager, @NotNull im0.a<ItineraryCacheApiClient> aVar2, @NotNull u uVar, @NotNull DasApi dasApi, @Named("ioDispatcher") @NotNull l0 l0Var, @NotNull j jVar, @NotNull com.disney.wdpro.analytics.o oVar2, @NotNull dm.a aVar3) {
        super(context, aVar, oVar, oVar2, dasApi, aVar2, jVar, l0Var);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "wdwNavigationEntriesProvider");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(oVar, "moreFeatureMenuRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar2, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(dasApi, "dasApi");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(oVar2, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar3, "dynamicChatActivity");
        this.context = context;
        this.wdwNavigationEntriesProvider = nVar;
        this.liveConfigurations = liveConfigurations;
        this.appVersionUtils = aVar;
        this.authenticationManager = authenticationManager;
        this.dynamicChatActivity = aVar3;
        P(authenticationManager);
        Q(uVar);
    }

    @NotNull
    public IntentNavigationEntry C() {
        return G(new Intent(this.context, this.dynamicChatActivity.a()), this.context, true, true);
    }

    @NotNull
    public Intent H(@NotNull String id, @Nullable String url) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Intent("android.intent.action.VIEW", Uri.parse(url));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    public boolean R(@NotNull FeatureMenuItem featureMenuItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(featureMenuItem, "featureMenuItem");
        boolean zU = U(am.b.ASYNC_MESSAGING_ENABLE);
        if (this.liveConfigurations.isAsyncMessagingEnabled(this.appVersionUtils)) {
            String minAppVersion = featureMenuItem.getMinAppVersion();
            Intrinsics.checkNotNullExpressionValue(minAppVersion, "getMinAppVersion(...)");
            if (M(minAppVersion, featureMenuItem.getMaxAppVersion()) && this.authenticationManager.isUserAuthenticated()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return zU || z;
    }

    public final boolean U(@NotNull am.b featureToggles) {
        Intrinsics.checkNotNullParameter(featureToggles, "featureToggles");
        return featureToggles.isActive(this.context);
    }
}
