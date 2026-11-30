package com.adobe.marketing.mobile.services.ui.common;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppLifecycleProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0003\u0014\u0015\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "", "()V", "listeners", "", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$AppLifecycleListener;", "started", "", "registerListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "registerListener$core_phoneRelease", "start", "app", "Landroid/app/Application;", "start$core_phoneRelease", "stop", "stop$core_phoneRelease", "unregisterListener", "unregisterListener$core_phoneRelease", "AppLifecycleListener", "Companion", "InternalAppLifecycleListener", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AppLifecycleProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<AppLifecycleProvider> INSTANCE$delegate = LazyKt.lazy(new Function0<AppLifecycleProvider>() { // from class: com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider$Companion$INSTANCE$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppLifecycleProvider invoke() {
            return new AppLifecycleProvider(null);
        }
    });
    private final Set<AppLifecycleListener> listeners;
    private boolean started;

    /* JADX INFO: compiled from: AppLifecycleProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$AppLifecycleListener;", "", "onActivityDestroyed", "", "activity", "Landroid/app/Activity;", "onActivityResumed", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface AppLifecycleListener {
        void onActivityDestroyed(Activity activity);

        void onActivityResumed(Activity activity);
    }

    public /* synthetic */ AppLifecycleProvider(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AppLifecycleProvider() {
        this.listeners = new LinkedHashSet();
    }

    /* JADX INFO: compiled from: AppLifecycleProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$Companion;", "", "()V", "INSTANCE", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "getINSTANCE", "()Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "INSTANCE$delegate", "Lkotlin/Lazy;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppLifecycleProvider getINSTANCE() {
            return (AppLifecycleProvider) AppLifecycleProvider.INSTANCE$delegate.getValue();
        }
    }

    public final synchronized void start$core_phoneRelease(Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (this.started) {
            return;
        }
        this.started = true;
        app.registerActivityLifecycleCallbacks(new InternalAppLifecycleListener(this));
    }

    public final synchronized void registerListener$core_phoneRelease(AppLifecycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final synchronized void unregisterListener$core_phoneRelease(AppLifecycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public final void stop$core_phoneRelease(Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (this.started) {
            this.started = false;
            app.unregisterActivityLifecycleCallbacks(new InternalAppLifecycleListener(this));
        }
    }

    /* JADX INFO: compiled from: AppLifecycleProvider.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$InternalAppLifecycleListener;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "appLifecycleProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "(Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;)V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppLifecycleProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppLifecycleProvider.kt\ncom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$InternalAppLifecycleListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n1855#2,2:108\n1855#2,2:110\n*S KotlinDebug\n*F\n+ 1 AppLifecycleProvider.kt\ncom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$InternalAppLifecycleListener\n*L\n88#1:108,2\n92#1:110,2\n*E\n"})
    private static final class InternalAppLifecycleListener implements Application.ActivityLifecycleCallbacks {
        private final AppLifecycleProvider appLifecycleProvider;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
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

        public InternalAppLifecycleListener(AppLifecycleProvider appLifecycleProvider) {
            Intrinsics.checkNotNullParameter(appLifecycleProvider, "appLifecycleProvider");
            this.appLifecycleProvider = appLifecycleProvider;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator it = this.appLifecycleProvider.listeners.iterator();
            while (it.hasNext()) {
                ((AppLifecycleListener) it.next()).onActivityResumed(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator it = this.appLifecycleProvider.listeners.iterator();
            while (it.hasNext()) {
                ((AppLifecycleListener) it.next()).onActivityDestroyed(activity);
            }
        }
    }
}
