package s70;

import android.content.Context;
import bp.a;
import com.disney.wdpro.commons.config.FeatureFlagEvaluator;
import com.disney.wdpro.commons.config.FlagFilter;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import ep.i;
import ep.w;
import hp.d0;
import java.util.Optional;
import javax.inject.Named;
import javax.inject.Singleton;
import js.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import y20.a0;
import y20.n;
import y20.o;
import y20.q;
import y20.u;
import y20.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\b\u0001\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ_\u00101\u001a\u0002002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,2\b\b\u0001\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Lw10/t;", "", "<init>", "()V", "Ly20/q;", "impl", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Ly20/u;", "parkLibSecretConfig", "Lbp/a;", "appVersionUtils", "Ly20/z;", "f", "(Ly20/q;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Ly20/u;Lbp/a;)Ly20/z;", "tripExploreOmnibusConfig", "Ls70/i0;", "e", "(Ly20/z;)Ls70/i0;", "Lcom/disney/wdpro/commons/config/FeatureFlagEvaluator;", "a", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lbp/a;)Lcom/disney/wdpro/commons/config/FeatureFlagEvaluator;", "featureFlagEvaluator", "Lcom/disney/wdpro/commons/config/FlagFilter;", "b", "(Lcom/disney/wdpro/commons/config/FeatureFlagEvaluator;)Lcom/disney/wdpro/commons/config/FlagFilter;", "Lep/w;", "finderDB", "Ljs/s;", "c", "(Lep/w;)Ljs/s;", "Landroid/content/Context;", "context", "Ly20/w;", "searchConfig", "Ly20/o;", "homeFragmentProvider", "Ljava/util/Optional;", "Ly20/a0;", "tripsFragmentProvider", "Ly20/n;", "featureMenuFragmentProvider", "globalNavRepository", "flagFilter", "Lq70/t;", "badgeCounterViewModel", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Ls70/x;", "d", "(Landroid/content/Context;Ly20/w;Ly20/o;Ljava/util/Optional;Ly20/n;Ljs/s;Lcom/disney/wdpro/commons/config/FlagFilter;Lq70/t;Lkotlinx/coroutines/l0;)Ls70/x;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class t {
    @Singleton
    public final FeatureFlagEvaluator a(RemoteConfiguration remoteConfiguration, a appVersionUtils) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return new FeatureFlagEvaluator(remoteConfiguration, appVersionUtils);
    }

    @Singleton
    public final FlagFilter b(FeatureFlagEvaluator featureFlagEvaluator) {
        Intrinsics.checkNotNullParameter(featureFlagEvaluator, "featureFlagEvaluator");
        return new FlagFilter(featureFlagEvaluator);
    }

    public final s c(@Named("finderDB") w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        i iVarF = finderDB.F(i.a.GLOBAL_NAV);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new d0(finderDB, iVarF);
    }

    @Singleton
    public final x d(Context context, y20.w searchConfig, o homeFragmentProvider, Optional<a0> tripsFragmentProvider, n featureMenuFragmentProvider, s globalNavRepository, FlagFilter flagFilter, q70.t badgeCounterViewModel, @Named("ioDispatcher") l0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchConfig, "searchConfig");
        Intrinsics.checkNotNullParameter(homeFragmentProvider, "homeFragmentProvider");
        Intrinsics.checkNotNullParameter(tripsFragmentProvider, "tripsFragmentProvider");
        Intrinsics.checkNotNullParameter(featureMenuFragmentProvider, "featureMenuFragmentProvider");
        Intrinsics.checkNotNullParameter(globalNavRepository, "globalNavRepository");
        Intrinsics.checkNotNullParameter(flagFilter, "flagFilter");
        Intrinsics.checkNotNullParameter(badgeCounterViewModel, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        return new s(context, searchConfig, homeFragmentProvider, tripsFragmentProvider, featureMenuFragmentProvider, globalNavRepository, flagFilter, badgeCounterViewModel, ioDispatcher);
    }

    @Singleton
    public final i0 e(z tripExploreOmnibusConfig) {
        Intrinsics.checkNotNullParameter(tripExploreOmnibusConfig, "tripExploreOmnibusConfig");
        return tripExploreOmnibusConfig.b();
    }

    @Singleton
    public final z f(q impl, RemoteConfiguration remoteConfiguration, u parkLibSecretConfig, a appVersionUtils) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(parkLibSecretConfig, "parkLibSecretConfig");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return impl;
    }
}
