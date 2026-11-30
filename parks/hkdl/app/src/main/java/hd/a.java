package hd;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0005\u0019\t\u000f\u0012\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lhd/a;", "Led/b;", "<init>", "()V", "Landroid/app/Application;", "application", "", "f", "(Landroid/app/Application;)V", "b", "()Landroid/app/Application;", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Landroid/app/Activity;", "c", "()Landroid/app/Activity;", "Led/c;", "d", "()Led/c;", "Landroid/net/ConnectivityManager;", "e", "()Landroid/net/ConnectivityManager;", "Lhd/a$a;", "callback", "a", "(Lhd/a$a;)V", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "applicationContext", "Landroid/net/ConnectivityManager;", "connectivityManager", "Lhd/a$b;", "Lhd/a$b;", "activityTracker", "Lhd/a$c;", "Lhd/a$c;", "appStateTracker", "Lhd/a$d;", "g", "Lhd/a$d;", "systemActivityLifecycleCallbacks", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a implements ed.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static volatile WeakReference<Application> application;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static volatile WeakReference<Context> applicationContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static volatile ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static d systemActivityLifecycleCallbacks;
    public static final a a = new a();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static b activityTracker = new b();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static c appStateTracker = new c();

    /* JADX INFO: renamed from: hd.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lhd/a$a;", "", "Landroid/app/Activity;", "activity", "", "onActivityResumed", "(Landroid/app/Activity;)V", "onActivityPaused", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface InterfaceC0051a {

        /* JADX INFO: renamed from: hd.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class C0052a {
            public static void a(InterfaceC0051a interfaceC0051a, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        }

        void onActivityPaused(Activity activity);

        void onActivityResumed(Activity activity);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lhd/a$b;", "Lhd/a$e;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "onActivityResumed", "(Landroid/app/Activity;)V", "onActivityPaused", "Ljava/lang/ref/WeakReference;", "a", "Ljava/lang/ref/WeakReference;", "b", "()Ljava/lang/ref/WeakReference;", "setCurrentActivity", "(Ljava/lang/ref/WeakReference;)V", "currentActivity", "", "Lhd/a$a;", "Ljava/util/List;", "()Ljava/util/List;", "setActivityCallbacks", "(Ljava/util/List;)V", "activityCallbacks", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1855#2,2:208\n1855#2,2:210\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$ActivityTracker\n*L\n172#1:208,2\n178#1:210,2\n*E\n"})
    public static final class b implements e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private volatile WeakReference<Activity> currentActivity;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private volatile List<InterfaceC0051a> activityCallbacks = new ArrayList();

        public final List<InterfaceC0051a> a() {
            return this.activityCallbacks;
        }

        public final WeakReference<Activity> b() {
            return this.currentActivity;
        }

        @Override // hd.a.InterfaceC0051a
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator<T> it = this.activityCallbacks.iterator();
            while (it.hasNext()) {
                ((InterfaceC0051a) it.next()).onActivityPaused(activity);
            }
        }

        @Override // hd.a.InterfaceC0051a
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.currentActivity = new WeakReference<>(activity);
            Iterator<T> it = this.activityCallbacks.iterator();
            while (it.hasNext()) {
                ((InterfaceC0051a) it.next()).onActivityResumed(activity);
            }
        }

        @Override // hd.a.e
        public void onTrimMemory(int i) {
            e.C0053a.b(this, i);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lhd/a$c;", "Lhd/a$e;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "onActivityResumed", "(Landroid/app/Activity;)V", "", "level", "onTrimMemory", "(I)V", "Led/c;", "a", "Led/c;", "()Led/c;", "setAppState", "(Led/c;)V", "appState", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class c implements e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private volatile ed.c appState = ed.c.UNKNOWN;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ed.c getAppState() {
            return this.appState;
        }

        @Override // hd.a.InterfaceC0051a
        public void onActivityPaused(Activity activity) {
            e.C0053a.a(this, activity);
        }

        @Override // hd.a.InterfaceC0051a
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.appState = ed.c.FOREGROUND;
        }

        @Override // hd.a.e
        public void onTrimMemory(int level) {
            if (level >= 20) {
                this.appState = ed.c.BACKGROUND;
            }
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u0017\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lhd/a$d;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/content/ComponentCallbacks2;", "", "Lhd/a$e;", "listeners", "<init>", "(Ljava/util/List;)V", "Landroid/app/Activity;", "activity", "", "onActivityResumed", "(Landroid/app/Activity;)V", "onActivityPaused", "", "level", "onTrimMemory", "(I)V", "onActivityStopped", "Landroid/os/Bundle;", "outState", "onActivitySaveInstanceState", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityDestroyed", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onLowMemory", "()V", "savedInstanceState", "onActivityCreated", "onActivityStarted", "a", "Ljava/util/List;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1855#2,2:208\n1855#2,2:210\n1855#2,2:212\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/adobe/marketing/mobile/services/internal/context/App$InternalActivityLifecycleCallbacks\n*L\n186#1:208,2\n190#1:210,2\n194#1:212,2\n*E\n"})
    private static final class d implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List<e> listeners;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends e> list) {
            Intrinsics.checkNotNullParameter(list, "listeners");
            this.listeners = list;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onActivityPaused(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onActivityResumed(activity);
            }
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

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onTrimMemory(level);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lhd/a$e;", "Lhd/a$a;", "", "level", "", "onTrimMemory", "(I)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private interface e extends InterfaceC0051a {

        /* JADX INFO: renamed from: hd.a$e$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class C0053a {
            public static void a(e eVar, Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                InterfaceC0051a.C0052a.a(eVar, activity);
            }

            public static void b(e eVar, int i) {
            }
        }

        void onTrimMemory(int level);
    }

    private a() {
    }

    public final void a(InterfaceC0051a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        activityTracker.a().add(callback);
    }

    @Override // ed.b
    public Application b() {
        WeakReference<Application> weakReference = application;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // ed.b
    public Activity c() {
        WeakReference<Activity> weakReferenceB = activityTracker.b();
        if (weakReferenceB != null) {
            return weakReferenceB.get();
        }
        return null;
    }

    @Override // ed.b
    public ed.c d() {
        return appStateTracker.getAppState();
    }

    @Override // ed.b
    public ConnectivityManager e() {
        return connectivityManager;
    }

    @Override // ed.b
    public void f(Application application2) {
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
        Object systemService = application2.getSystemService("connectivity");
        connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        d dVar = new d(CollectionsKt.listOf(new e[]{activityTracker, appStateTracker}));
        systemActivityLifecycleCallbacks = dVar;
        application2.registerActivityLifecycleCallbacks(dVar);
        application2.registerComponentCallbacks(systemActivityLifecycleCallbacks);
    }

    @Override // ed.b
    public Context getApplicationContext() {
        WeakReference<Context> weakReference = applicationContext;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
