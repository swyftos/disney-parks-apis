package com.disney.cruise.disneycruise.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.deeplink.DeepLinkActivityLifecycleCallbacks;
import com.disney.cruise.disneycruise.deeplink.DeepLinkDispatcherActivity;
import com.disney.cruise.disneycruise.di.photopass.DclPhotoPassDownloadsModule;
import com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import com.disney.ix.asset.di.AssetModule;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.mblecore.di.MbleCoreComponent;
import com.disney.wdpro.mblecore.di.MbleCoreModule;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.disney.wdpro.photopassdownloads.di.PhotoPassComponent;
import com.disney.wdpro.photopassdownloads.di.PhotoPassModule;
import com.go.disney.disneycruise.athome.profile.di.NavigationConfigModule;
import com.go.disney.disneycruise.deeplink.config.BaseDeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.di.ApplicationModule;
import com.go.disney.disneycruise.di.DclCommonsModule;
import com.squareup.otto.StickyEventBus;
import dagger.Component;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclAppComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Component(modules = {DCLDeepLinksModule.class, NavigationConfigModule.class, CommonsModule.class, DclRoutingModule.class, AssetModule.class, DclCommonsModule.class, MbleCoreModule.class, MagicBleCoreModule.class, DispatchersModule.class, PhotoPassModule.class, DclPhotoPassDownloadsModule.class})
@Singleton
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001+J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006,À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/di/DclAppComponent;", "", "Lcom/disney/cruise/disneycruise/deeplink/DeepLinkActivityLifecycleCallbacks;", "getDeepLinkActivityLifecycleCallbacks", "()Lcom/disney/cruise/disneycruise/deeplink/DeepLinkActivityLifecycleCallbacks;", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "getNavigationListener", "()Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "Lcom/disney/cruise/disneycruise/deeplink/DeepLinkDispatcherActivity;", "activity", "", "inject", "(Lcom/disney/cruise/disneycruise/deeplink/DeepLinkDispatcherActivity;)V", "Lcom/disney/cruise/disneycruise/feature/futurecruise/VacationPlanningDeskRepository;", "getVacationPlanningDeskRepository", "()Lcom/disney/cruise/disneycruise/feature/futurecruise/VacationPlanningDeskRepository;", "Lcom/disney/cruise/disneycruise/repositories/FinderRepository;", "getFinderRepository", "()Lcom/disney/cruise/disneycruise/repositories/FinderRepository;", "Lcom/go/disney/disneycruise/deeplink/config/BaseDeepLinkNavigationProvider;", "getDeepLinkNavigationProvider", "()Lcom/go/disney/disneycruise/deeplink/config/BaseDeepLinkNavigationProvider;", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;", "getDeepLinkConfig", "()Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "getDeepLinkManager", "()Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "Lcom/disney/wdpro/mblecore/di/MbleCoreComponent;", "provideMbleCoreComponent", "()Lcom/disney/wdpro/mblecore/di/MbleCoreComponent;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "provideMbleCoreManager", "()Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "Lcom/squareup/otto/StickyEventBus;", "provideStickyEventBus", "()Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;", "provideMagicBLEEventLogger", "()Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;", "Lcom/disney/wdpro/photopassdownloads/di/PhotoPassComponent$Builder;", "getPhotoPassComponent", "()Lcom/disney/wdpro/photopassdownloads/di/PhotoPassComponent$Builder;", "Builder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DclAppComponent {

    /* JADX INFO: compiled from: DclAppComponent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/di/DclAppComponent$Builder;", "", "deepLinksModule", "Lcom/disney/cruise/disneycruise/di/DCLDeepLinksModule;", "dclRoutingModule", "Lcom/disney/cruise/disneycruise/di/DclRoutingModule;", "applicationModule", "module", "Lcom/go/disney/disneycruise/di/ApplicationModule;", "photopassDclModule", "Lcom/disney/cruise/disneycruise/di/photopass/DclPhotoPassDownloadsModule;", "build", "Lcom/disney/cruise/disneycruise/di/DclAppComponent;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Component.Builder
    public interface Builder {
        Builder applicationModule(ApplicationModule module);

        DclAppComponent build();

        Builder dclRoutingModule(DclRoutingModule dclRoutingModule);

        Builder deepLinksModule(DCLDeepLinksModule deepLinksModule);

        Builder photopassDclModule(DclPhotoPassDownloadsModule module);
    }

    DeepLinkActivityLifecycleCallbacks getDeepLinkActivityLifecycleCallbacks();

    DeepLinkConfig getDeepLinkConfig();

    DeepLinkManager getDeepLinkManager();

    BaseDeepLinkNavigationProvider getDeepLinkNavigationProvider();

    FinderRepository getFinderRepository();

    @Named("OnBoardNavListener")
    Navigator.NavigationListener getNavigationListener();

    PhotoPassComponent.Builder getPhotoPassComponent();

    VacationPlanningDeskRepository getVacationPlanningDeskRepository();

    void inject(DeepLinkDispatcherActivity activity);

    MagicBLEEventLogger provideMagicBLEEventLogger();

    MbleCoreComponent provideMbleCoreComponent();

    MbleCoreManager provideMbleCoreManager();

    StickyEventBus provideStickyEventBus();
}
