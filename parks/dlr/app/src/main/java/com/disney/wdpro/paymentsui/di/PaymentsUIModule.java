package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.payments.business.NodePaymentApiClient;
import com.disney.wdpro.payments.business.PaymentApiClient;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.manager.PaymentsManagerImpl;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import lm.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b*\u0010)J\u001f\u0010+\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b+\u0010)J\u0017\u0010.\u001a\u00020'2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/disney/wdpro/paymentsui/di/PaymentsUIModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/payments/business/NodePaymentApiClient;", "paymentApiClient", "Lcom/disney/wdpro/payments/business/PaymentApiClient;", "providePaymentApiClient$dpay_ui_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/payments/business/NodePaymentApiClient;)Lcom/disney/wdpro/payments/business/PaymentApiClient;", "providePaymentApiClient", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl;", "paymentsManagerImpl", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "providePaymentManager$dpay_ui_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "providePaymentManager", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "provider", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "providePaymentsViewModelFactory", "(Ljavax/inject/Provider;)Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "model", "Landroidx/lifecycle/r1;", "provideCreditCardEntryViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "provideGiftCardsEntryViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "provideRewardsCardEntryViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "env", "Llm/a;", "decryptionHandler", "", "providePaymentsURL", "(Lcom/disney/wdpro/payments/models/PaymentsEnvironment;Llm/a;)Ljava/lang/String;", "provideWalletURL", "provideCyfMonitorId", "Lcom/disney/wdpro/commons/n;", "configuration", "provideClientApplicationVersion", "(Lcom/disney/wdpro/commons/n;)Ljava/lang/String;", "payVmFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayVmFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayVmFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class PaymentsUIModule {

    @Nullable
    private PaymentViewModelFactory payVmFactory;

    @Nullable
    public final PaymentViewModelFactory getPayVmFactory() {
        return this.payVmFactory;
    }

    @Named("clientVersion")
    @NotNull
    public final String provideClientApplicationVersion(@NotNull n configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        String strF = configuration.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        return strF;
    }

    @Named("view_models")
    @NotNull
    public final r1 provideCreditCardEntryViewModel(@NotNull CreditCardEntryViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Named("cyfMonitorId")
    @NotNull
    public final String provideCyfMonitorId(@NotNull PaymentsEnvironment env, @NotNull a decryptionHandler) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Map mapEmptyMap = (Map) ((HashMap) GsonInstrumentation.fromJson(new Gson(), decryptionHandler.decryptAssetFile("payments.bin"), new HashMap().getClass())).get(env.getPaymentServiceEnvironment().getName());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map mapEmptyMap2 = (Map) mapEmptyMap.get(env.getPaymentSheetChannelType().name());
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        String str = (String) mapEmptyMap2.get("monitorId");
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("No monitorId url provided");
    }

    @Named("view_models")
    @NotNull
    public final r1 provideGiftCardsEntryViewModel(@NotNull GiftCardsEntryViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    @NotNull
    public final PaymentApiClient providePaymentApiClient$dpay_ui_release(@NotNull ProxyFactory proxyFactory, @NotNull NodePaymentApiClient paymentApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        Object objCreateProxy = proxyFactory.createProxy(paymentApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PaymentApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final PaymentsManager providePaymentManager$dpay_ui_release(@NotNull ProxyFactory proxyFactory, @NotNull PaymentsManagerImpl paymentsManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(paymentsManagerImpl, "paymentsManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(paymentsManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PaymentsManager) objCreateProxy;
    }

    @Named("paymentsBase")
    @NotNull
    public final String providePaymentsURL(@NotNull PaymentsEnvironment env, @NotNull a decryptionHandler) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Map mapEmptyMap = (Map) ((HashMap) GsonInstrumentation.fromJson(new Gson(), decryptionHandler.decryptAssetFile("payments.bin"), new HashMap().getClass())).get(env.getPaymentServiceEnvironment().getName());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map mapEmptyMap2 = (Map) mapEmptyMap.get(env.getPaymentSheetChannelType().name());
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        String str = (String) mapEmptyMap2.get("baseUrl");
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("No payment url provided");
    }

    @Singleton
    @NotNull
    public final PaymentViewModelFactory providePaymentsViewModelFactory(@NotNull Provider<PaymentViewModel> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        PaymentViewModelFactory paymentViewModelFactory = this.payVmFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        PaymentViewModelFactory paymentViewModelFactory2 = new PaymentViewModelFactory(provider);
        this.payVmFactory = paymentViewModelFactory2;
        Intrinsics.checkNotNull(paymentViewModelFactory2, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory");
        return paymentViewModelFactory2;
    }

    @Named("view_models")
    @NotNull
    public final r1 provideRewardsCardEntryViewModel(@NotNull RewardsCardEntryViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Named("walletBase")
    @NotNull
    public final String provideWalletURL(@NotNull PaymentsEnvironment env, @NotNull a decryptionHandler) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Map mapEmptyMap = (Map) ((HashMap) GsonInstrumentation.fromJson(new Gson(), decryptionHandler.decryptAssetFile("payments.bin"), new HashMap().getClass())).get(env.getPaymentServiceEnvironment().getName());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map mapEmptyMap2 = (Map) mapEmptyMap.get(env.getPaymentSheetChannelType().name());
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt.emptyMap();
        }
        String str = (String) mapEmptyMap2.get("walletUrl");
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("No wallet url provided");
    }

    public final void setPayVmFactory(@Nullable PaymentViewModelFactory paymentViewModelFactory) {
        this.payVmFactory = paymentViewModelFactory;
    }
}
