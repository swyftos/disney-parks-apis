package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.dlr.DLRApplication;
import com.disney.wdpro.dlr.settings.DLRConfig;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractorImpl;
import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.PersistenceInteractorImpl;
import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import java.util.Calendar;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u000eH\u0007¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020$H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020@2\u0006\u0010?\u001a\u00020.H\u0007¢\u0006\u0004\bA\u0010BJ\u001f\u0010H\u001a\u00020G2\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0007¢\u0006\u0004\bH\u0010IJ\u0017\u0010M\u001a\u00020L2\u0006\u0010K\u001a\u00020JH\u0007¢\u0006\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lcom/disney/wdpro/dlr/di/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;", "ticketsAndPassesConfiguration", "Lcom/disney/wdpro/dlr/l;", "dlrNavigationEntriesProvider", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "dlrSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/dlr/di/la;", "f", "(Landroid/content/Context;Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;Lcom/disney/wdpro/dlr/l;Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)Lcom/disney/wdpro/dlr/di/la;", "Lcom/disney/wdpro/dlr/settings/DLRConfig;", "config", "Lcom/disney/wdpro/commons/i;", "h", "(Lcom/disney/wdpro/dlr/settings/DLRConfig;)Lcom/disney/wdpro/commons/i;", "Lcom/disney/wdpro/dlr/a;", "apCommerceConfigurationImpl", "Lcom/disney/wdpro/apcommerce/APCommerceConfiguration;", "k", "(Lcom/disney/wdpro/dlr/a;)Lcom/disney/wdpro/apcommerce/APCommerceConfiguration;", "specialEventsCommerceConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "l", "(Lcom/disney/wdpro/dlr/di/la;)Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "Lcom/disney/wdpro/secommerce/SpecialEventCommerceConfiguration;", "n", "(Lcom/disney/wdpro/dlr/di/la;)Lcom/disney/wdpro/secommerce/SpecialEventCommerceConfiguration;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "m", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "p", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "i", "(Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "dlrEnvironment", "Lcom/disney/wdpro/ticketsandpasses/service/model/TicketsAndPassesEnvironment;", "o", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/ticketsandpasses/service/model/TicketsAndPassesEnvironment;", "Lcom/disney/wdpro/secommerce/service/model/SpecialEventsEnvironment;", "g", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/secommerce/service/model/SpecialEventsEnvironment;", "Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;", "a", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;", "j", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "b", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "environment", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "d", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/secommerce/mvp/interactors/OfflineContentInteractorImpl;", "offlineContentInteractor", "Lcom/disney/wdpro/secommerce/mvp/interactors/OfflineContentInteractor;", "c", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/secommerce/mvp/interactors/OfflineContentInteractorImpl;)Lcom/disney/wdpro/secommerce/mvp/interactors/OfflineContentInteractor;", "Lcom/disney/wdpro/secommerce/mvp/interactors/PersistenceInteractorImpl;", "persistenceInteractor", "Lcom/disney/wdpro/secommerce/mvp/interactors/PersistenceInteractor;", "e", "(Lcom/disney/wdpro/secommerce/mvp/interactors/PersistenceInteractorImpl;)Lcom/disney/wdpro/secommerce/mvp/interactors/PersistenceInteractor;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    @Inject
    public a() {
    }

    @Singleton
    @NotNull
    public final CommerceCheckoutEnvironment a(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final CommerceHybridEnvironment b(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final OfflineContentInteractor c(@NotNull ProxyFactory proxyFactory, @NotNull OfflineContentInteractorImpl offlineContentInteractor) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(offlineContentInteractor, "offlineContentInteractor");
        Object objCreateProxy = proxyFactory.createProxy(offlineContentInteractor);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (OfflineContentInteractor) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final PaymentsEnvironment d(@NotNull DLREnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    @NotNull
    public final PersistenceInteractor e(@NotNull PersistenceInteractorImpl persistenceInteractor) {
        Intrinsics.checkNotNullParameter(persistenceInteractor, "persistenceInteractor");
        return persistenceInteractor;
    }

    @Singleton
    @NotNull
    public final la f(@NotNull Context context, @NotNull TicketsAndPassesConfiguration ticketsAndPassesConfiguration, @NotNull com.disney.wdpro.dlr.l dlrNavigationEntriesProvider, @NotNull DLRSecretConfig dlrSecretConfig, @NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ticketsAndPassesConfiguration, "ticketsAndPassesConfiguration");
        Intrinsics.checkNotNullParameter(dlrNavigationEntriesProvider, "dlrNavigationEntriesProvider");
        Intrinsics.checkNotNullParameter(dlrSecretConfig, "dlrSecretConfig");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        return new la(context, ticketsAndPassesConfiguration, dlrNavigationEntriesProvider, dlrSecretConfig, globalResourceManager);
    }

    @Singleton
    @NotNull
    public final SpecialEventsEnvironment g(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.commons.i h(@NotNull DLRConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config;
    }

    @Singleton
    @NotNull
    public final UnifiedCheckoutSecretConfig i(@NotNull DLRSecretConfig dlrSecretConfig) {
        Intrinsics.checkNotNullParameter(dlrSecretConfig, "dlrSecretConfig");
        return dlrSecretConfig;
    }

    @Singleton
    @NotNull
    public final UniversalCheckoutEnvironment j(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final APCommerceConfiguration k(@NotNull com.disney.wdpro.dlr.a apCommerceConfigurationImpl) {
        Intrinsics.checkNotNullParameter(apCommerceConfigurationImpl, "apCommerceConfigurationImpl");
        return apCommerceConfigurationImpl;
    }

    @Singleton
    @NotNull
    public final AdmissionOverviewConfiguration l(@NotNull la specialEventsCommerceConfiguration) {
        Intrinsics.checkNotNullParameter(specialEventsCommerceConfiguration, "specialEventsCommerceConfiguration");
        return specialEventsCommerceConfiguration;
    }

    @Singleton
    @NotNull
    public final CommerceHybridConfiguration m(@NotNull Context context, @NotNull com.disney.wdpro.commons.n parkAppConfiguration, @NotNull DLRSecretConfig dlrSecretConfig, @NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(dlrSecretConfig, "dlrSecretConfig");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        String strH = parkAppConfiguration.h();
        Intrinsics.checkNotNullExpressionValue(strH, "getDestinationCode(...)");
        String helpDeskNumber = globalResourceManager.getHelpDeskNumber("annualPasses");
        String helpDeskNumber2 = globalResourceManager.getHelpDeskNumber("eec");
        String helpDeskNumber3 = globalResourceManager.getHelpDeskNumber("tickets");
        String helpDeskNumber4 = globalResourceManager.getHelpDeskNumber("tickets");
        String helpDeskNumber5 = globalResourceManager.getHelpDeskNumber("dine");
        Calendar ticketSalesSellableOnDate = dlrSecretConfig.getTicketSalesSellableOnDate();
        boolean isUnifiedCheckoutBypassPaymentEnabled = dlrSecretConfig.getIsUnifiedCheckoutBypassPaymentEnabled();
        boolean isUnifiedCheckoutUseMockEnabled = dlrSecretConfig.getIsUnifiedCheckoutUseMockEnabled();
        boolean ticketSalesScreenshotEnabled = dlrSecretConfig.getTicketSalesScreenshotEnabled();
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.dlr.DLRApplication");
        return new CommerceHybridConfiguration(strH, helpDeskNumber, helpDeskNumber2, helpDeskNumber3, ticketSalesSellableOnDate, ((DLRApplication) applicationContext).C(), helpDeskNumber4, Boolean.valueOf(isUnifiedCheckoutBypassPaymentEnabled), Boolean.valueOf(isUnifiedCheckoutUseMockEnabled), Boolean.valueOf(ticketSalesScreenshotEnabled), helpDeskNumber5, context.getResources().getConfiguration().getLocales().get(0));
    }

    @Singleton
    @NotNull
    public final SpecialEventCommerceConfiguration n(@NotNull la specialEventsCommerceConfiguration) {
        Intrinsics.checkNotNullParameter(specialEventsCommerceConfiguration, "specialEventsCommerceConfiguration");
        return specialEventsCommerceConfiguration;
    }

    @Singleton
    @NotNull
    public final TicketsAndPassesEnvironment o(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @Singleton
    @NotNull
    public final UniversalCheckoutConfiguration p(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "commerceHybridConfiguration");
        return commerceHybridConfiguration;
    }
}
