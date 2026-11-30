package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManagerImpl;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.commons.deeplink.m;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.google.common.base.y;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/di/UniversalCheckoutModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManagerImpl;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "provideUniversalCheckoutDataManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManagerImpl;)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "commerceHybridEnvironment", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideDeepLinks", "(Landroid/content/Context;Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)Lcom/disney/wdpro/commons/deeplink/a0;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutModule {
    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDeepLinks$lambda$0(CommerceHybridEnvironment commerceHybridEnvironment, Context context, Uri uri) {
        String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(commerceHybridEnvironment.getWebBaseUrl(), CommerceHybridConstants.TRAILING_SLASH);
        Intrinsics.checkNotNull(uri);
        String encodedQuery = uri.getEncodedQuery();
        StringBuilder sb = new StringBuilder(stringWithoutLastCharacter + "/visa-card/?");
        if (!y.b(encodedQuery)) {
            sb.append(encodedQuery);
        }
        return new IntentNavigationEntry.b(DVICActivity.INSTANCE.createIntent(context, sb.toString())).withAnimations(new SlidingUpAnimation()).w(d.STACK).o().m();
    }

    @Singleton
    @NotNull
    public final a0 provideDeepLinks(@NotNull final Context context, @NotNull final CommerceHybridEnvironment commerceHybridEnvironment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commerceHybridEnvironment, "commerceHybridEnvironment");
        b bVar = new b();
        bVar.register(m.DVIC.getLink(), new Function1() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di.a
            public final Object invoke(Object obj) {
                return UniversalCheckoutModule.provideDeepLinks$lambda$0(commerceHybridEnvironment, context, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    @NotNull
    public final UniversalCheckoutDataManager provideUniversalCheckoutDataManager(@NotNull ProxyFactory proxyFactory, @NotNull UniversalCheckoutDataManagerImpl universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "universalCheckoutDataManager");
        Object objCreateProxy = proxyFactory.createProxy(universalCheckoutDataManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (UniversalCheckoutDataManager) objCreateProxy;
    }
}
