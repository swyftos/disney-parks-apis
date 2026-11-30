package com.adobe.marketing.mobile.services.internal.context;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.adobe.marketing.mobile.services.AppContextService;
import com.adobe.marketing.mobile.services.AppState;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.model.TransactionalPin;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0005\u001d\u001e\u001f !B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0018H\u0007J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App;", "Lcom/adobe/marketing/mobile/services/AppContextService;", "()V", "activityTracker", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker;", "appStateTracker", "Lcom/adobe/marketing/mobile/services/internal/context/App$AppStateTracker;", "application", "Ljava/lang/ref/WeakReference;", "Landroid/app/Application;", "applicationContext", "Landroid/content/Context;", "connectivityManager", "Landroid/net/ConnectivityManager;", "systemActivityLifecycleCallbacks", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks;", "getAppState", "Lcom/adobe/marketing/mobile/services/AppState;", "getApplication", "getApplicationContext", "getConnectivityManager", "getCurrentActivity", "Landroid/app/Activity;", "registerActivityLifecycleCallbacks", "", "callback", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", TransactionalPin.RESET, "setApplication", "ActivityLifecycleCallbacks", "ActivityTracker", "AppStateTracker", "InternalActivityLifecycleCallbacks", "InternalActivityLifecycleListener", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class App implements AppContextService {
    public static final App INSTANCE = new App();
    private static ActivityTracker activityTracker = new ActivityTracker();
    private static AppStateTracker appStateTracker = new AppStateTracker();
    private static volatile WeakReference<Application> application;
    private static volatile WeakReference<Context> applicationContext;
    private static volatile ConnectivityManager connectivityManager;
    private static InternalActivityLifecycleCallbacks systemActivityLifecycleCallbacks;

    /* JADX INFO: compiled from: App.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "", "onActivityPaused", "", "activity", "Landroid/app/Activity;", "onActivityResumed", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface ActivityLifecycleCallbacks {

        /* JADX INFO: compiled from: App.kt */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class DefaultImpls {
            public static void onActivityPaused(ActivityLifecycleCallbacks activityLifecycleCallbacks, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            public static void onActivityResumed(ActivityLifecycleCallbacks activityLifecycleCallbacks, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        }

        void onActivityPaused(Activity activity);

        void onActivityResumed(Activity activity);
    }

    private App() {
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public void setApplication(Application application2) {
        Intrinsics.checkNotNullParameter(application2, "application");
        WeakReference<Application> weakReference = application;
        if ((weakReference != null ? weakReference.get() : null) != null) {
            return;
        }
        application = new WeakReference<>(application2);
        Context applicationContext2 = application2.getApplicationContext();
        if (applicationContext2 != null) {
            applicationContext = new WeakReference<>(applicationContext2);
        }
        Object systemService = application2.getSystemService(AnalyticsConstants.CONNECTIVITY);
        connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        InternalActivityLifecycleCallbacks internalActivityLifecycleCallbacks = new InternalActivityLifecycleCallbacks(CollectionsKt.listOf((Object[]) new InternalActivityLifecycleListener[]{activityTracker, appStateTracker}));
        systemActivityLifecycleCallbacks = internalActivityLifecycleCallbacks;
        application2.registerActivityLifecycleCallbacks(internalActivityLifecycleCallbacks);
        application2.registerComponentCallbacks(systemActivityLifecycleCallbacks);
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public Application getApplication() {
        WeakReference<Application> weakReference = application;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public Context getApplicationContext() {
        WeakReference<Context> weakReference = applicationContext;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public Activity getCurrentActivity() {
        WeakReference<Activity> currentActivity = activityTracker.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.get();
        }
        return null;
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public AppState getAppState() {
        return appStateTracker.getAppState();
    }

    @Override // com.adobe.marketing.mobile.services.AppContextService
    public ConnectivityManager getConnectivityManager() {
        return connectivityManager;
    }

    public final void registerActivityLifecycleCallbacks(ActivityLifecycleCallbacks callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        activityTracker.getActivityCallbacks().add(callback);
    }

    public final void reset() {
        Application application2;
        WeakReference<Application> weakReference = application;
        if (weakReference != null && (application2 = weakReference.get()) != null) {
            application2.unregisterActivityLifecycleCallbacks(systemActivityLifecycleCallbacks);
            application2.unregisterComponentCallbacks(systemActivityLifecycleCallbacks);
        }
        application = null;
        applicationContext = null;
        systemActivityLifecycleCallbacks = null;
        connectivityManager = null;
        activityTracker = new ActivityTracker();
        appStateTracker = new AppStateTracker();
    }

    /* JADX INFO: compiled from: App.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bb\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "onTrimMemory", "", "level", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private interface InternalActivityLifecycleListener extends ActivityLifecycleCallbacks {
        void onTrimMemory(int level);

        /* JADX INFO: compiled from: App.kt */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class DefaultImpls {
            public static void onTrimMemory(InternalActivityLifecycleListener internalActivityLifecycleListener, int i) {
            }

            public static void onActivityPaused(InternalActivityLifecycleListener internalActivityLifecycleListener, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                ActivityLifecycleCallbacks.DefaultImpls.onActivityPaused(internalActivityLifecycleListener, activity);
            }

            public static void onActivityResumed(InternalActivityLifecycleListener internalActivityLifecycleListener, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                ActivityLifecycleCallbacks.DefaultImpls.onActivityResumed(internalActivityLifecycleListener, activity);
            }
        }
    }

    /* JADX INFO: compiled from: App.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$AppStateTracker;", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "()V", AnalyticsAttribute.APP_EXIT_APP_STATE_ATTRIBUTE, "Lcom/adobe/marketing/mobile/services/AppState;", "getAppState", "()Lcom/adobe/marketing/mobile/services/AppState;", "setAppState", "(Lcom/adobe/marketing/mobile/services/AppState;)V", "onActivityResumed", "", "activity", "Landroid/app/Activity;", "onTrimMemory", "level", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AppStateTracker implements InternalActivityLifecycleListener {
        public static final int $stable = 8;
        private volatile AppState appState = AppState.UNKNOWN;

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            InternalActivityLifecycleListener.DefaultImpls.onActivityPaused(this, activity);
        }

        public final AppState getAppState() {
            return this.appState;
        }

        public final void setAppState(AppState appState) {
            Intrinsics.checkNotNullParameter(appState, "<set-?>");
            this.appState = appState;
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.appState = AppState.FOREGROUND;
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.InternalActivityLifecycleListener
        public void onTrimMemory(int level) {
            if (level >= 20) {
                this.appState = AppState.BACKGROUND;
            }
        }
    }

    /* JADX INFO: compiled from: App.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker;", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "()V", "activityCallbacks", "", "Lcom/adobe/marketing/mobile/services/internal/context/App$ActivityLifecycleCallbacks;", "getActivityCallbacks", "()Ljava/util/List;", "setActivityCallbacks", "(Ljava/util/List;)V", "currentActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "getCurrentActivity", "()Ljava/lang/ref/WeakReference;", "setCurrentActivity", "(Ljava/lang/ref/WeakReference;)V", "onActivityPaused", "", "activity", "onActivityResumed", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1855#2,2:208\n1855#2,2:210\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker\n*L\n172#1:208,2\n178#1:210,2\n*E\n"})
    public static final class ActivityTracker implements InternalActivityLifecycleListener {
        public static final int $stable = 8;
        private volatile List<ActivityLifecycleCallbacks> activityCallbacks = new ArrayList();
        private volatile WeakReference<Activity> currentActivity;

        @Override // com.adobe.marketing.mobile.services.internal.context.App.InternalActivityLifecycleListener
        public void onTrimMemory(int i) {
            InternalActivityLifecycleListener.DefaultImpls.onTrimMemory(this, i);
        }

        public final WeakReference<Activity> getCurrentActivity() {
            return this.currentActivity;
        }

        public final void setCurrentActivity(WeakReference<Activity> weakReference) {
            this.currentActivity = weakReference;
        }

        public final List<ActivityLifecycleCallbacks> getActivityCallbacks() {
            return this.activityCallbacks;
        }

        public final void setActivityCallbacks(List<ActivityLifecycleCallbacks> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.activityCallbacks = list;
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.currentActivity = new WeakReference<>(activity);
            Iterator<T> it = this.activityCallbacks.iterator();
            while (it.hasNext()) {
                ((ActivityLifecycleCallbacks) it.next()).onActivityResumed(activity);
            }
        }

        @Override // com.adobe.marketing.mobile.services.internal.context.App.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator<T> it = this.activityCallbacks.iterator();
            while (it.hasNext()) {
                ((ActivityLifecycleCallbacks) it.next()).onActivityPaused(activity);
            }
        }
    }

    /* JADX INFO: compiled from: App.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/content/ComponentCallbacks2;", "listeners", "", "Lcom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleListener;", "(Ljava/util/List;)V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onLowMemory", "onTrimMemory", "level", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1855#2,2:208\n1855#2,2:210\n1855#2,2:212\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks\n*L\n186#1:208,2\n190#1:210,2\n194#1:212,2\n*E\n"})
    private static final class InternalActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
        private final List<InternalActivityLifecycleListener> listeners;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InternalActivityLifecycleCallbacks(List<? extends InternalActivityLifecycleListener> listeners) {
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            this.listeners = listeners;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((InternalActivityLifecycleListener) it.next()).onActivityResumed(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((InternalActivityLifecycleListener) it.next()).onActivityPaused(activity);
            }
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((InternalActivityLifecycleListener) it.next()).onTrimMemory(level);
            }
        }
    }
}
