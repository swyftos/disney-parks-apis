package com.disney.wdpro.ma.orion.payments.ui.navigation;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.common.OrionPaymentsNavigationConstants;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsUniversalCheckoutNavigatorImpl;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsUniversalCheckoutNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfig", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)V", MAAnalyticsSList.EMPTY, "basketJson", MAAnalyticsSList.EMPTY, "navigate", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPaymentsUniversalCheckoutNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentsUniversalCheckoutNavigator.kt\ncom/disney/wdpro/ma/orion/payments/ui/navigation/OrionPaymentsUniversalCheckoutNavigatorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class OrionPaymentsUniversalCheckoutNavigatorImpl implements OrionPaymentsUniversalCheckoutNavigator {

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final c navigator;

    @NotNull
    private final RemoteConfiguration remoteConfig;

    public OrionPaymentsUniversalCheckoutNavigatorImpl(@NotNull c cVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfig");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.navigator = cVar;
        this.remoteConfig = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentsUniversalCheckoutNavigator
    public void navigate(@NotNull String basketJson) {
        Intrinsics.checkNotNullParameter(basketJson, "basketJson");
        String asString = RemoteConfigurationKt.getAsString(this.remoteConfig, OrionPaymentsNavigationConstants.MIN_APP_VERSION_FOR_UNIFIED_CHECKOUT_FP_PRODUCT_ANDROID);
        this.navigator.o(new IntentNavigationEntry.b(UniversalCheckoutActivity.Companion.createIntent(this.navigator.h(), basketJson, (Calendar) null, new UniversalCheckoutAnalyticsConfiguration("OrionSelection", "magicaccess/orionselection/"), asString != null ? this.appVersionUtils.b(asString, false) : false, "ORION_HELP_PHONE", R.anim.do_nothing, R.anim.fade_out)).w(d.STACK).withAnimations(new com.disney.wdpro.support.anim.c()).m());
    }
}
