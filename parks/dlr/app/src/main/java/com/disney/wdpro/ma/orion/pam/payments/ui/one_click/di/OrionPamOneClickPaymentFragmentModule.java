package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPamPaymentsLoginNavigatorImpl;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsLoginNavigator;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsUniversalCheckoutNavigator;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsUniversalCheckoutNavigatorImpl;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentCheckoutAnalyticsHelper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamCardOnFileMapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010'\u001a\u00020$2\b\b\u0001\u0010\u001f\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/di/OrionPamOneClickPaymentFragmentModule;", "", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;", "provideCardOnFileMapper$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;", "provideCardOnFileMapper", "orionPamCardOnFileMapper", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider;", "provideScreenStateFactoryProvider$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider;", "provideScreenStateFactoryProvider", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsLoginNavigator;", "provideLoginNavigator$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsLoginNavigator;", "provideLoginNavigator", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfig", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsUniversalCheckoutNavigator;", "provideUniversalCheckoutNavigator$orion_pam_payments_release", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsUniversalCheckoutNavigator;", "provideUniversalCheckoutNavigator", "", "analyticsCallingClass$orion_pam_payments_release", "()Ljava/lang/String;", "analyticsCallingClass", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentCheckoutAnalyticsHelper;", "injectCheckoutAnalyticsHelper$orion_pam_payments_release", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentCheckoutAnalyticsHelper;", "injectCheckoutAnalyticsHelper", "Lcom/disney/wdpro/aligator/c;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOneClickPaymentFragmentModule {
    public static final int $stable = 8;

    @NotNull
    private final c navigator;

    public OrionPamOneClickPaymentFragmentModule(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.navigator = cVar;
    }

    @MACallingClass
    @NotNull
    public final String analyticsCallingClass$orion_pam_payments_release() {
        String simpleName = OrionPamOneClickPaymentFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final OrionPamPaymentCheckoutAnalyticsHelper injectCheckoutAnalyticsHelper$orion_pam_payments_release(@MACallingClass @NotNull String callingClass, @NotNull k analyticsHelper, @NotNull x time) {
        Intrinsics.checkNotNullParameter(callingClass, "callingClass");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(time, "time");
        return new OrionPamPaymentCheckoutAnalyticsHelper(callingClass, analyticsHelper, time);
    }

    @NotNull
    public final OrionPamCardOnFileMapper provideCardOnFileMapper$orion_pam_payments_release() {
        return new OrionPamCardOnFileMapper();
    }

    @NotNull
    public final OrionPamPaymentsLoginNavigator provideLoginNavigator$orion_pam_payments_release() {
        return new OrionPamPamPaymentsLoginNavigatorImpl(this.navigator);
    }

    @NotNull
    public final OrionPamOneClickScreenStateFactoryProvider provideScreenStateFactoryProvider$orion_pam_payments_release(@NotNull OrionPamCardOnFileMapper orionPamCardOnFileMapper) {
        Intrinsics.checkNotNullParameter(orionPamCardOnFileMapper, "orionPamCardOnFileMapper");
        return new OrionPamOneClickScreenStateFactoryProvider(orionPamCardOnFileMapper);
    }

    @NotNull
    public final OrionPamPaymentsUniversalCheckoutNavigator provideUniversalCheckoutNavigator$orion_pam_payments_release(@NotNull RemoteConfiguration remoteConfig, @NotNull a appVersionUtils) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return new OrionPamPaymentsUniversalCheckoutNavigatorImpl(this.navigator, remoteConfig, appVersionUtils);
    }
}
