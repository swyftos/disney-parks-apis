package com.disney.wdpro.dlr;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.facility.model.FeatureMenuItem;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.das.api.DasApi;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B{\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J!\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/dlr/j;", "Lcom/disney/wdpro/park/morescreen/c;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dlr/l;", "dlrNavigationEntriesProvider", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lyn/n;", "moreFeatureMenuRepository", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/api/DasApi;", "dasApi", "Lsk0/a;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lyn/i;", "experienceRepository", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lkl/a;", "dynamicChatActivity", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dlr/l;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/a;Lyn/n;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/api/DasApi;Lsk0/a;Lyn/i;Lkotlinx/coroutines/l0;Lkl/a;)V", "Lcom/disney/wdpro/facility/model/FeatureMenuItem;", "featureMenuItem", "", "R", "(Lcom/disney/wdpro/facility/model/FeatureMenuItem;)Z", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "C", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "url", "Landroid/content/Intent;", "H", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/content/Context;", "Lcom/disney/wdpro/dlr/l;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lkl/a;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends com.disney.wdpro.park.morescreen.c {

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final l dlrNavigationEntriesProvider;

    @NotNull
    private final kl.a dynamicChatActivity;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public j(@NotNull Context context, @NotNull l lVar, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull yn.n nVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull com.disney.wdpro.support.badging.u uVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull DasApi dasApi, @NotNull sk0.a<ItineraryCacheApiClient> aVar2, @NotNull yn.i iVar, @Named("ioDispatcher") @NotNull l0 l0Var, @NotNull kl.a aVar3) {
        super(context, aVar, nVar, oVar, dasApi, aVar2, iVar, l0Var);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "dlrNavigationEntriesProvider");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(nVar, "moreFeatureMenuRepository");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(uVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasApi, "dasApi");
        Intrinsics.checkNotNullParameter(aVar2, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(iVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(aVar3, "dynamicChatActivity");
        this.context = context;
        this.dlrNavigationEntriesProvider = lVar;
        this.liveConfigurations = liveConfigurations;
        this.appVersionUtils = aVar;
        this.authenticationManager = fVar;
        this.dynamicChatActivity = aVar3;
        P(fVar);
        Q(uVar);
    }

    @NotNull
    public IntentNavigationEntry C() {
        return G(new Intent(this.context, (Class<?>) this.dynamicChatActivity.a()), this.context, true, true);
    }

    @NotNull
    public Intent H(@NotNull String id, @Nullable String url) {
        Intrinsics.checkNotNullParameter(id, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
        return new Intent("android.intent.action.VIEW", Uri.parse(url));
    }

    public boolean R(@NotNull FeatureMenuItem featureMenuItem) {
        Intrinsics.checkNotNullParameter(featureMenuItem, "featureMenuItem");
        if (!this.liveConfigurations.isAsyncMessagingEnabled(this.appVersionUtils) || !this.authenticationManager.isUserAuthenticated()) {
            return false;
        }
        String minAppVersion = featureMenuItem.getMinAppVersion();
        Intrinsics.checkNotNullExpressionValue(minAppVersion, "getMinAppVersion(...)");
        return M(minAppVersion, featureMenuItem.getMaxAppVersion());
    }
}
