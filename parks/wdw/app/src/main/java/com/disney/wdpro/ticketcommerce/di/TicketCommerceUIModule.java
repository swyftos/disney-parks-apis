package com.disney.wdpro.ticketcommerce.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.couchbase.CBCommerceGlobalDAO;
import com.disney.wdpro.ticketcommerce.couchbase.CBCommercePricingModalDAO;
import com.disney.wdpro.ticketcommerce.couchbase.CBCommerceTicketModsDAO;
import com.disney.wdpro.ticketcommerce.couchbase.CBCommerceTicketSalesDAO;
import com.disney.wdpro.ticketcommerce.couchbase.CBCommerceTicketUpgradesDAO;
import com.disney.wdpro.ticketcommerce.couchbase.CBParkHoursScheduleDAO;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommercePricingModalRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketModsRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketSalesRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketUpgradesRepository;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ConfigureTicketsInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CreateTicketOrderInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CreateTicketOrderInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.KConfigureTicketsInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.KCalendarDelegateImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.ParkHoursScheduleRepository;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.util.provider.DLRModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.DLRTicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.WDWModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.WDWTicketCommerceResourceProvider;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClientImpl;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCommerceUIModule {

    /* JADX INFO: renamed from: com.disney.wdpro.ticketcommerce.di.TicketCommerceUIModule$1, reason: invalid class name */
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
    protected CalendarDelegate provideCalendarDelegate(CalendarInteractor calendarInteractor, TicketCommerceResourceProvider ticketCommerceResourceProvider, x xVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, a aVar) {
        return new KCalendarDelegateImpl(calendarInteractor, ticketCommerceResourceProvider, xVar, couchbaseResourceManager, remoteConfiguration, aVar);
    }

    @Singleton
    protected CalendarInteractor provideCalendarInteractor(ProxyFactory proxyFactory, CalendarInteractorImpl calendarInteractorImpl) {
        return (CalendarInteractor) proxyFactory.createProxy(calendarInteractorImpl);
    }

    @Singleton
    protected ChangeDatesInteractor provideChangeDatesInteractor(ProxyFactory proxyFactory, ChangeDatesInteractorImpl changeDatesInteractorImpl) {
        return (ChangeDatesInteractor) proxyFactory.createProxy(changeDatesInteractorImpl);
    }

    @Singleton
    protected ChangeNumberOfDaysInteractor provideChangeNumberOfDaysInteractor(ProxyFactory proxyFactory, ChangeNumberOfDaysInteractorImpl changeNumberOfDaysInteractorImpl) {
        return (ChangeNumberOfDaysInteractor) proxyFactory.createProxy(changeNumberOfDaysInteractorImpl);
    }

    @Singleton
    protected ChangeParkInteractor provideChangeParkInteractor(ProxyFactory proxyFactory, ChangeParkInteractorImpl changeParkInteractorImpl) {
        return (ChangeParkInteractor) proxyFactory.createProxy(changeParkInteractorImpl);
    }

    @Singleton
    protected CommerceGlobalRepository provideCommerceGlobalRepository(@Named("finderDB") w wVar) {
        return new CBCommerceGlobalDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected CommercePricingModalRepository provideCommercePricingModalRepository(@Named("finderDB") w wVar) {
        return new CBCommercePricingModalDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected CommerceTicketModsRepository provideCommerceTicketModsRepository(@Named("finderDB") w wVar) {
        return new CBCommerceTicketModsDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected CommerceTicketSalesRepository provideCommerceTicketSalesRepository(@Named("finderDB") w wVar) {
        return new CBCommerceTicketSalesDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected CommerceTicketUpgradesRepository provideCommerceTicketUpgradesRepository(@Named("finderDB") w wVar) {
        return new CBCommerceTicketUpgradesDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    @Singleton
    protected ConfigureTicketsInteractor provideConfigureTicketsInteractor(ProxyFactory proxyFactory, ConfigureTicketsInteractorImpl configureTicketsInteractorImpl) {
        return (ConfigureTicketsInteractor) proxyFactory.createProxy(configureTicketsInteractorImpl);
    }

    @Singleton
    protected CouchbaseResourceManager provideCouchbaseResourceManager(CommerceTicketSalesRepository commerceTicketSalesRepository, CommerceTicketModsRepository commerceTicketModsRepository, CommerceTicketUpgradesRepository commerceTicketUpgradesRepository, CommercePricingModalRepository commercePricingModalRepository) {
        return new CouchbaseResourceManagerImpl(commerceTicketSalesRepository, commerceTicketModsRepository, commerceTicketUpgradesRepository, commercePricingModalRepository);
    }

    @Singleton
    protected CreateTicketOrderInteractor provideCreateTicketOrderInteractor(ProxyFactory proxyFactory, CreateTicketOrderInteractorImpl createTicketOrderInteractorImpl) {
        return (CreateTicketOrderInteractor) proxyFactory.createProxy(createTicketOrderInteractorImpl);
    }

    @Singleton
    protected DescriptionInteractor provideDescriptionInteractor(ProxyFactory proxyFactory, DescriptionInteractorImpl descriptionInteractorImpl) {
        return (DescriptionInteractor) proxyFactory.createProxy(descriptionInteractorImpl);
    }

    @Singleton
    protected ChangeTicketTypeInteractor provideEditTicketTypeInteractor(ProxyFactory proxyFactory, ChangeTicketTypeInteractorImpl changeTicketTypeInteractorImpl) {
        return (ChangeTicketTypeInteractor) proxyFactory.createProxy(changeTicketTypeInteractorImpl);
    }

    @Singleton
    protected GlobalResourceManager provideGlobalResourceManager(CommerceGlobalRepository commerceGlobalRepository, a aVar) {
        return new GlobalResourceManagerImpl(commerceGlobalRepository, aVar);
    }

    @Singleton
    protected HubInteractor provideHubInteractor(ProxyFactory proxyFactory, HubInteractorImpl hubInteractorImpl) {
        return (HubInteractor) proxyFactory.createProxy(hubInteractorImpl);
    }

    @Singleton
    protected ImportantDetailsInteractor provideImportantDetailsInteractor(ProxyFactory proxyFactory, ImportantDetailsInteractorImpl importantDetailsInteractorImpl) {
        return (ImportantDetailsInteractor) proxyFactory.createProxy(importantDetailsInteractorImpl);
    }

    @Singleton
    protected KConfigureTicketsInteractor provideKConfigureTicketsInteractor(ProxyFactory proxyFactory, KConfigureTicketsInteractorImpl kConfigureTicketsInteractorImpl) {
        return (KConfigureTicketsInteractor) proxyFactory.createProxy(kConfigureTicketsInteractorImpl);
    }

    @Singleton
    LexvasApiClient provideLexvasApiClient(ProxyFactory proxyFactory, com.disney.wdpro.httpclient.x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, x xVar2, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return (LexvasApiClient) proxyFactory.createProxy(new LexvasApiClientImpl(xVar, ticketsAndPassesEnvironment, xVar2, tnPClientServicesNewRelicCrashHelper));
    }

    @Singleton
    protected ModificationsResourceProvider provideModificationsResourceProvider(Context context, TicketCommerceConfiguration ticketCommerceConfiguration) {
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[ticketCommerceConfiguration.getThemePark().ordinal()] != 1 ? new WDWModificationsResourceProvider(context) : new DLRModificationsResourceProvider(context);
    }

    @Singleton
    ParkHoursScheduleRepository provideParkHoursScheduleRepository(@Named("finderDB") w wVar, x xVar) {
        return new CBParkHoursScheduleDAO(wVar, wVar.F(i.a.CALENDAR));
    }

    @Singleton
    protected PartySelectInteractor providePartySelectInteractor(ProxyFactory proxyFactory, PartySelectInteractorImpl partySelectInteractorImpl) {
        return (PartySelectInteractor) proxyFactory.createProxy(partySelectInteractorImpl);
    }

    @Singleton
    protected TicketSalesInteractor provideTicketCommerceDataManager(ProxyFactory proxyFactory, TicketSalesInteractorImpl ticketSalesInteractorImpl) {
        return (TicketSalesInteractor) proxyFactory.createProxy(ticketSalesInteractorImpl);
    }

    @Singleton
    protected TicketCommerceResourceProvider provideTicketCommerceResourceProvider(Context context, TicketCommerceConfiguration ticketCommerceConfiguration) {
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[ticketCommerceConfiguration.getThemePark().ordinal()] != 1 ? new WDWTicketCommerceResourceProvider(context) : new DLRTicketCommerceResourceProvider(context);
    }

    @Singleton
    TicketModsScriptletApiClient provideTicketModsScriptletApiClient(com.disney.wdpro.httpclient.x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketModsScriptletApiClientImpl(xVar, ticketsAndPassesEnvironment, tnPClientServicesNewRelicCrashHelper);
    }

    @Singleton
    protected TicketModsUpgradesDataManager provideTicketModsUpgradesDataManager(TicketModsUpgradesDataManagerImpl ticketModsUpgradesDataManagerImpl) {
        return ticketModsUpgradesDataManagerImpl;
    }

    @Singleton
    TicketSalesScriptletApiClient provideTicketSalesScriptletApiClient(com.disney.wdpro.httpclient.x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, x xVar2, n nVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketSalesScriptletApiClientImpl(xVar, ticketsAndPassesEnvironment, xVar2, nVar, tnPClientServicesNewRelicCrashHelper);
    }
}
