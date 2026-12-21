package com.go.disney.disneycruise.athome.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.ReservationListFragment;
import com.go.disney.disneycruise.deeplink.DeepLinkReservation;
import com.go.disney.disneycruise.deeplink.config.BaseDeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeDCLDeepLinksModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Deprecated(message = "Moving forward please use [com.disney.cruise.disneycruise.di.DCLDeepLinksModule]")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/di/AtHomeDCLDeepLinksModule;", "", "<init>", "()V", "provideDeepLinkConfig", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;", "defaultProvider", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;", "provideDefaultNavigationProvider", "context", "Landroid/content/Context;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "provideDeepLinkManager", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "factory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "managerImpl", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManagerImpl;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class AtHomeDCLDeepLinksModule {
    public static final int $stable = 0;
    public static final AtHomeDCLDeepLinksModule INSTANCE = new AtHomeDCLDeepLinksModule();

    private AtHomeDCLDeepLinksModule() {
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final DeepLinkConfig provideDeepLinkConfig(DeepLinkNavigationProvider defaultProvider) {
        Intrinsics.checkNotNullParameter(defaultProvider, "defaultProvider");
        return new DeepLinkConfig(defaultProvider, null, 2, null);
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final DeepLinkNavigationProvider provideDefaultNavigationProvider(final Context context, final AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        BaseDeepLinkNavigationProvider baseDeepLinkNavigationProvider = new BaseDeepLinkNavigationProvider();
        baseDeepLinkNavigationProvider.register(DeepLinkReservation.RESERVATION_LIST.getLink(), new Function1() { // from class: com.go.disney.disneycruise.athome.di.AtHomeDCLDeepLinksModule$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return AtHomeDCLDeepLinksModule.provideDefaultNavigationProvider$lambda$0(context, authenticationManager, (Uri) obj);
            }
        });
        return baseDeepLinkNavigationProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$0(Context context, AuthenticationManager authenticationManager, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(DclFoundationAtHomeActivity.createFragmentNavigationIntent(context, ReservationListFragment.getNavigationEntry(authenticationManager.getUserSwid()))).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final DeepLinkManager provideDeepLinkManager(ProxyFactory factory, DeepLinkManagerImpl managerImpl) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(managerImpl, "managerImpl");
        Object objCreateProxy = factory.createProxy(managerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (DeepLinkManager) objCreateProxy;
    }
}
