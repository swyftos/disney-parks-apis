package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.data.local.OnboardDatabase;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueLifecycleObserver;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.activities.DclVirtualQueueActivity;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclOnBoardVirtualQueueModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/di/DclOnBoardVirtualQueueModule;", "", "<init>", "()V", "provideOnboardDatabase", "Lcom/go/disney/disneycruise/onboard/data/local/OnboardDatabase;", "application", "Landroid/app/Application;", "provideVirtualQueueDao", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueDao;", "onboardDatabase", "provideDclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "context", "Landroid/content/Context;", "provideVirtualQueueLifecycleObserver", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueLifecycleObserver;", "virtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "provideVirtualQueueCardIntroAnimationCacheSP", "Landroid/content/SharedPreferences;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class DclOnBoardVirtualQueueModule {
    @Provides
    @DclOnBoardVirtualQueueScope
    public final OnboardDatabase provideOnboardDatabase(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return OnboardDatabase.INSTANCE.newInstance(application);
    }

    @Provides
    @DclOnBoardVirtualQueueScope
    public final VirtualQueueDao provideVirtualQueueDao(OnboardDatabase onboardDatabase) {
        Intrinsics.checkNotNullParameter(onboardDatabase, "onboardDatabase");
        return onboardDatabase.virtualQueueDao();
    }

    @Provides
    @DclOnBoardVirtualQueueScope
    public final DclRouter provideDclRouter(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DclRouter dclRouter = new DclRouter(null, null, null, 7, null);
        dclRouter.addRoute("virtual_queue/learn_more", new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueModule$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return DclOnBoardVirtualQueueModule.provideDclRouter$lambda$2$lambda$0(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("virtual_queue/view_ticket", new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueModule$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return DclOnBoardVirtualQueueModule.provideDclRouter$lambda$2$lambda$1(context, (Uri) obj);
            }
        });
        return dclRouter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$2$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DclVirtualQueueActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$2$lambda$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DclVirtualQueueActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    @Provides
    @DclOnBoardVirtualQueueScope
    public final VirtualQueueLifecycleObserver provideVirtualQueueLifecycleObserver(VirtualQueueRepository virtualQueueRepository) {
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        return new VirtualQueueLifecycleObserver(virtualQueueRepository);
    }

    @Provides
    @DclOnBoardVirtualQueueScope
    @Named(VirtualQueueCardIntroAnimationCache.VIRTUAL_QUEUE_CARD_INTRO_ANIMATION_CACHE_SP_NAME)
    public final SharedPreferences provideVirtualQueueCardIntroAnimationCacheSP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(VirtualQueueCardIntroAnimationCache.PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
