package com.disney.cruise.disneycruise.menu.di;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.activities.MenuActivity;
import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.local.MenuDatabase;
import com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0015H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/menu/di/MenuModule;", "", "<init>", "()V", "provideMenuLearnMoreViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "repository", "Lcom/disney/cruise/disneycruise/repositories/MenuLearnMoreRepository;", "provideDclRouter", "context", "Landroid/content/Context;", "provideMenuLearnMoreRepository", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "menuLearnMoreDao", "Lcom/go/disney/disneycruise/onboard/data/menu/local/MenuLearnMoreDao;", "provideMenuDatabase", "Lcom/go/disney/disneycruise/onboard/data/local/MenuDatabase;", "application", "Landroid/app/Application;", "provideMenuLearnMoreDao", "menuDatabase", "provideMenuLearnMoreAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class MenuModule {
    @Provides
    public final MenuLearnMoreViewModelFactory provideMenuLearnMoreViewModelFactory(ResourceProvider resourceProvider, DclRouter dclRouter, MenuLearnMoreRepository repository) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(dclRouter, "dclRouter");
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new MenuLearnMoreViewModelFactory(resourceProvider, dclRouter, repository);
    }

    @Provides
    public final DclRouter provideDclRouter(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DclRouter dclRouter = new DclRouter((Map) null, (Long) null, (NewRelicDeepLinkHandler) null, 7, (DefaultConstructorMarker) null);
        dclRouter.addRoute("menu/learn_more", new Function1() { // from class: com.disney.cruise.disneycruise.menu.di.MenuModule$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MenuModule.provideDclRouter$lambda$1$lambda$0(context, (Uri) obj);
            }
        });
        return dclRouter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$1$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return MenuActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    @Provides
    public final MenuLearnMoreRepository provideMenuLearnMoreRepository(AssemblyServiceApiClient assemblyServiceApiClient, MenuLearnMoreDao menuLearnMoreDao) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(menuLearnMoreDao, "menuLearnMoreDao");
        return new MenuLearnMoreRepository(assemblyServiceApiClient, menuLearnMoreDao);
    }

    @Provides
    public final MenuDatabase provideMenuDatabase(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return MenuDatabase.Companion.newInstance(application);
    }

    @Provides
    public final MenuLearnMoreDao provideMenuLearnMoreDao(MenuDatabase menuDatabase) {
        Intrinsics.checkNotNullParameter(menuDatabase, "menuDatabase");
        return menuDatabase.menuLearnMoreDao();
    }

    @Provides
    public final MenuLearnMoreAnalytics provideMenuLearnMoreAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        return new MenuLearnMoreAnalytics(dclOnBoardAnalyticsHelper);
    }
}
