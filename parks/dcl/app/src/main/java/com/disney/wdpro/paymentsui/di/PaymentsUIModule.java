package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.ViewModel;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.security.AESDecryptionHandler;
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
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import dagger.Module;
import dagger.Provides;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentsUIModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b*\u0010)J\u0017\u0010-\u001a\u00020'2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/paymentsui/di/PaymentsUIModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/payments/business/NodePaymentApiClient;", "paymentApiClient", "Lcom/disney/wdpro/payments/business/PaymentApiClient;", "providePaymentApiClient$dpay_ui_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/payments/business/NodePaymentApiClient;)Lcom/disney/wdpro/payments/business/PaymentApiClient;", "providePaymentApiClient", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl;", "paymentsManagerImpl", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "providePaymentManager$dpay_ui_release", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "providePaymentManager", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "provider", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "providePaymentsViewModelFactory", "(Ljavax/inject/Provider;)Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", MMEConstants.ML_MODEL, "Landroidx/lifecycle/ViewModel;", "provideCreditCardEntryViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;)Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "provideGiftCardsEntryViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;)Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "provideRewardsCardEntryViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;)Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT, "Lcom/disney/wdpro/commons/security/AESDecryptionHandler;", "decryptionHandler", "", "providePaymentsURL", "(Lcom/disney/wdpro/payments/models/PaymentsEnvironment;Lcom/disney/wdpro/commons/security/AESDecryptionHandler;)Ljava/lang/String;", "provideWalletURL", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "configuration", "provideClientApplicationVersion", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;)Ljava/lang/String;", "payVmFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayVmFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayVmFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
@Module
public final class PaymentsUIModule {
    private PaymentViewModelFactory payVmFactory;

    @Provides
    @Named("view_models")
    public final ViewModel provideCreditCardEntryViewModel(CreditCardEntryViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Provides
    @Named("view_models")
    public final ViewModel provideGiftCardsEntryViewModel(GiftCardsEntryViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Provides
    @Named("view_models")
    public final ViewModel provideRewardsCardEntryViewModel(RewardsCardEntryViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Provides
    @Singleton
    public final PaymentApiClient providePaymentApiClient$dpay_ui_release(ProxyFactory proxyFactory, NodePaymentApiClient paymentApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        Object objCreateProxy = proxyFactory.createProxy(paymentApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy(paymentApiClient)");
        return (PaymentApiClient) objCreateProxy;
    }

    @Provides
    @Singleton
    public final PaymentsManager providePaymentManager$dpay_ui_release(ProxyFactory proxyFactory, PaymentsManagerImpl paymentsManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(paymentsManagerImpl, "paymentsManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(paymentsManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "proxyFactory.createProxy(paymentsManagerImpl)");
        return (PaymentsManager) objCreateProxy;
    }

    @Provides
    @Singleton
    public final PaymentViewModelFactory providePaymentsViewModelFactory(Provider<PaymentViewModel> provider) {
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

    @Provides
    @Named("paymentsBase")
    public final String providePaymentsURL(PaymentsEnvironment env, AESDecryptionHandler decryptionHandler) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Map mapEmptyMap = (Map) ((HashMap) GsonInstrumentation.fromJson(new Gson(), decryptionHandler.decryptAssetFile("payments.bin"), (Class) new HashMap().getClass())).get(env.getPaymentServiceEnvironment().getName());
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

    @Provides
    @Named("walletBase")
    public final String provideWalletURL(PaymentsEnvironment env, AESDecryptionHandler decryptionHandler) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Map mapEmptyMap = (Map) ((HashMap) GsonInstrumentation.fromJson(new Gson(), decryptionHandler.decryptAssetFile("payments.bin"), (Class) new HashMap().getClass())).get(env.getPaymentServiceEnvironment().getName());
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

    @Provides
    @Named("clientVersion")
    public final String provideClientApplicationVersion(ParkAppConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        String appVersionName = configuration.getAppVersionName();
        Intrinsics.checkNotNullExpressionValue(appVersionName, "configuration.appVersionName");
        return appVersionName;
    }
}
