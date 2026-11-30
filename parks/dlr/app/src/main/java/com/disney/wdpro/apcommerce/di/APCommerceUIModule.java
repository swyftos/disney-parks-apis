package com.disney.wdpro.apcommerce.di;

import android.content.Context;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.couchbase.CBCommerceGlobalDAO;
import com.disney.wdpro.apcommerce.couchbase.CBCommercePassesDAO;
import com.disney.wdpro.apcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.apcommerce.couchbase.CommercePassesRepository;
import com.disney.wdpro.apcommerce.ui.managers.APRenewalDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APRenewalDataManagerImpl;
import com.disney.wdpro.apcommerce.ui.managers.APSalesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APSalesDataManagerImpl;
import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManager;
import com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManagerImpl;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManagerImpl;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManagerImpl;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.apcommerce.util.string.provider.DLRAPCommerceResourceProvider;
import com.disney.wdpro.apcommerce.util.string.provider.WDWAPCommerceResourceProvider;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APCommerceUIModule {

    /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.di.APCommerceUIModule$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Singleton
    protected APCommerceResourceProvider provideAPCommerceResourceProvider(Context context, APCommerceConfiguration aPCommerceConfiguration) {
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[aPCommerceConfiguration.getThemePark().ordinal()] != 1 ? new WDWAPCommerceResourceProvider(context) : new DLRAPCommerceResourceProvider(context);
    }

    @Singleton
    protected APRenewalDataManager provideAPRenewalDataManager(ProxyFactory proxyFactory, APRenewalDataManagerImpl aPRenewalDataManagerImpl) {
        return (APRenewalDataManager) proxyFactory.createProxy(aPRenewalDataManagerImpl);
    }

    @Singleton
    protected APSalesDataManager provideAPSalesDataManager(ProxyFactory proxyFactory, APSalesDataManagerImpl aPSalesDataManagerImpl) {
        return (APSalesDataManager) proxyFactory.createProxy(aPSalesDataManagerImpl);
    }

    @Singleton
    protected APUpgradesDataManager provideAPUpgradesDataManager(ProxyFactory proxyFactory, APUpgradesDataManagerImpl aPUpgradesDataManagerImpl) {
        return (APUpgradesDataManager) proxyFactory.createProxy(aPUpgradesDataManagerImpl);
    }

    @Singleton
    protected CommerceGlobalRepository provideCommerceGlobalRepository(@Named("finderDB") w wVar) {
        return new CBCommerceGlobalDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected CommercePassesRepository provideCommercePassesRepository(@Named("finderDB") w wVar) {
        return new CBCommercePassesDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected GlobalResourceManager provideGlobalResourceManager(CommerceGlobalRepository commerceGlobalRepository, a aVar) {
        return new GlobalResourceManagerImpl(commerceGlobalRepository, aVar);
    }

    @Singleton
    protected PassesResourceManager providePassesResourceManager(CommercePassesRepository commercePassesRepository) {
        return new PassesResourceManagerImpl(commercePassesRepository);
    }
}
