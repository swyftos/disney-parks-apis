package com.disney.wdpro.secommerce.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import com.disney.wdpro.secommerce.api.cms.DscribeApiClient;
import com.disney.wdpro.secommerce.api.cms.DscribeApiClientImpl;
import com.disney.wdpro.secommerce.api.cms.MockDscribeApiClientImpl;
import com.disney.wdpro.secommerce.api.lexvas.MockSpecialEventsApiClientImpl;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClient;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClientImpl;
import com.disney.wdpro.secommerce.couchbase.CBCommerceGlobalDAO;
import com.disney.wdpro.secommerce.couchbase.CBCommerceSpecialEventsDAO;
import com.disney.wdpro.secommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.secommerce.couchbase.CommerceSpecialEventsRepository;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractorImpl;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractorImpl;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractorImpl;
import com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManagerImpl;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManagerImpl;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManagerImpl;
import com.disney.wdpro.secommerce.util.provider.DLRSpecialEventCommerceResourceProvider;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.secommerce.util.provider.WDWSpecialEventCommerceResourceProvider;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.gson.Gson;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialEventCommerceUIModule {

    /* JADX INFO: renamed from: com.disney.wdpro.secommerce.di.SpecialEventCommerceUIModule$1, reason: invalid class name */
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

    public static /* synthetic */ IntentNavigationEntry a(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter(SpecialEventCommerceConstants.KEY_PRODUCT_TYPE);
        Intent intent = new Intent(context, (Class<?>) SpecialEventTicketsActivity.class);
        if (queryParameter != null) {
            intent.putExtra(SpecialEventCommerceConstants.KEY_PRODUCT_TYPE, queryParameter);
        }
        return new IntentNavigationEntry.b(intent).w(d.STACK).m();
    }

    @Singleton
    protected CommerceGlobalRepository provideCommerceGlobalRepository(@Named("finderDB") w wVar) {
        return new CBCommerceGlobalDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected CommerceSpecialEventsRepository provideCommerceSpecialEventsRepository(@Named("finderDB") w wVar) {
        return new CBCommerceSpecialEventsDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected SpecialEventsConfigurationInteractor provideConfigurationInteractor(ProxyFactory proxyFactory, SpecialEventsConfigurationInteractorImpl specialEventsConfigurationInteractorImpl) {
        return (SpecialEventsConfigurationInteractor) proxyFactory.createProxy(specialEventsConfigurationInteractorImpl);
    }

    @Singleton
    a0 provideDeepLinkNavigationProvider(final Context context) {
        b bVar = new b();
        bVar.register(SpecialEventCommerceConstants.DEEP_LINK_PATH, new Function1() { // from class: com.disney.wdpro.secommerce.di.a
            public final Object invoke(Object obj) {
                return SpecialEventCommerceUIModule.a(context, (Uri) obj);
            }
        });
        return bVar;
    }

    @Singleton
    protected DscribeInteractor provideDscribeInteractor(ProxyFactory proxyFactory, DscribeInteractorImpl dscribeInteractorImpl) {
        return (DscribeInteractor) proxyFactory.createProxy(dscribeInteractorImpl);
    }

    @Singleton
    protected GlobalResourceManager provideGlobalResourceManager(CommerceGlobalRepository commerceGlobalRepository) {
        return new GlobalResourceManagerImpl(commerceGlobalRepository);
    }

    @Singleton
    protected SpecialEventCommerceDataManager provideSpecialEventCommerceDataManager(ProxyFactory proxyFactory, SpecialEventCommerceDataManagerImpl specialEventCommerceDataManagerImpl) {
        return (SpecialEventCommerceDataManager) proxyFactory.createProxy(specialEventCommerceDataManagerImpl);
    }

    @Singleton
    protected SpecialEventCommerceLocalContext provideSpecialEventCommerceLocalContext(Context context, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, Gson gson) {
        return new SpecialEventCommerceLocalContext(context, gson);
    }

    @Singleton
    protected SpecialEventCommerceResourceProvider provideSpecialEventCommerceResourceProvider(Context context, SpecialEventCommerceConfiguration specialEventCommerceConfiguration) {
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[specialEventCommerceConfiguration.getThemePark().ordinal()] != 1 ? new WDWSpecialEventCommerceResourceProvider(context) : new DLRSpecialEventCommerceResourceProvider(context);
    }

    SpecialEventsApiClient provideSpecialEventsApiClient(ProxyFactory proxyFactory, SpecialEventsApiClientImpl specialEventsApiClientImpl, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceLocalContext specialEventCommerceLocalContext) {
        return specialEventCommerceConfiguration.useMockServices() ? new MockSpecialEventsApiClientImpl(specialEventCommerceLocalContext) : (SpecialEventsApiClient) proxyFactory.createProxy(specialEventsApiClientImpl);
    }

    @Singleton
    protected SpecialEventsInteractor provideSpecialEventsInteractor(ProxyFactory proxyFactory, SpecialEventsInteractorImpl specialEventsInteractorImpl) {
        return (SpecialEventsInteractor) proxyFactory.createProxy(specialEventsInteractorImpl);
    }

    DscribeApiClient provideSpecialEventsLearnMoreApiClient(ProxyFactory proxyFactory, DscribeApiClientImpl dscribeApiClientImpl, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventCommerceLocalContext specialEventCommerceLocalContext) {
        return specialEventCommerceConfiguration.useMockServices() ? new MockDscribeApiClientImpl(specialEventCommerceLocalContext) : (DscribeApiClient) proxyFactory.createProxy(dscribeApiClientImpl);
    }

    @Singleton
    protected CBCommerceSpecialEventsManager provideSpecialEventsManager(CommerceSpecialEventsRepository commerceSpecialEventsRepository) {
        return new CBCommerceSpecialEventsManagerImpl(commerceSpecialEventsRepository);
    }
}
