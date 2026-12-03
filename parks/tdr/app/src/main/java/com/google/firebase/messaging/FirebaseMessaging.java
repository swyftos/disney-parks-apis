package com.google.firebase.messaging;

import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import X4.InterfaceC0763g;
import X4.InterfaceC0765i;
import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.cloudmessaging.C0773a;
import com.google.android.gms.common.internal.C0819m;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class FirebaseMessaging {
    private static final String EXTRA_DUMMY_P_INTENT = "app";
    static final String GMS_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final long MIN_DELAY_SEC = 30;
    private static final String SEND_INTENT_ACTION = "com.google.android.gcm.intent.SEND";
    private static final String SUBTYPE_DEFAULT = "";
    static final String TAG = "FirebaseMessaging";
    private static b0 store;
    static ScheduledExecutorService syncExecutor;
    private final a autoInit;
    private final Context context;
    private final Executor fileExecutor;
    private final com.google.firebase.e firebaseApp;
    private final H gmsRpc;
    private final p006c6.a iid;
    private final Executor initExecutor;
    private final Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final M metadata;
    private final X requestDeduplicator;
    private boolean syncScheduledOrRunning;
    private final AbstractC0766j<g0> topicsSubscriberTask;
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    static p008d6.b<g4.i> transportFactory = new p008d6.b() { // from class: com.google.firebase.messaging.w
        @Override // p008d6.b
        public final Object get() {
            return FirebaseMessaging.h();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    class a {
        private final p001a6.d a;
        private boolean b;
        private p001a6.b<com.google.firebase.b> c;
        private Boolean d;

        a(p001a6.d dVar) {
            this.a = dVar;
        }

        public static /* synthetic */ void a(a aVar, p001a6.a aVar2) {
            if (aVar.c()) {
                FirebaseMessaging.this.startSyncIfNecessary();
            }
        }

        private Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextJ = FirebaseMessaging.this.firebaseApp.j();
            SharedPreferences sharedPreferences = contextJ.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextJ.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextJ.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.b) {
                    return;
                }
                Boolean boolD = d();
                this.d = boolD;
                if (boolD == null) {
                    p001a6.b<com.google.firebase.b> bVar = new p001a6.b() { // from class: com.google.firebase.messaging.E
                        @Override // p001a6.b
                        public final void a(p001a6.a aVar) {
                            FirebaseMessaging.a.a(this.a, aVar);
                        }
                    };
                    this.c = bVar;
                    this.a.a(com.google.firebase.b.class, bVar);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.firebaseApp.s();
        }

        synchronized void e(boolean z) {
            try {
                b();
                p001a6.b<com.google.firebase.b> bVar = this.c;
                if (bVar != null) {
                    this.a.b(com.google.firebase.b.class, bVar);
                    this.c = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.firebaseApp.j().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z);
                editorEdit.apply();
                if (z) {
                    FirebaseMessaging.this.startSyncIfNecessary();
                }
                this.d = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    FirebaseMessaging(com.google.firebase.e eVar, p006c6.a aVar, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar, p008d6.b<g4.i> bVar3, p001a6.d dVar) {
        this(eVar, aVar, bVar, bVar2, fVar, bVar3, dVar, new M(eVar.j()));
    }

    public static /* synthetic */ AbstractC0766j b(FirebaseMessaging firebaseMessaging, String str, b0.a aVar, String str2) {
        getStore(firebaseMessaging.context).g(firebaseMessaging.getSubtype(), str, str2, firebaseMessaging.metadata.a());
        if (aVar == null || !str2.equals(aVar.a)) {
            firebaseMessaging.invokeOnTokenRefresh(str2);
        }
        return C0769m.f(str2);
    }

    public static /* synthetic */ void c(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.isAutoInitEnabled()) {
            firebaseMessaging.startSyncIfNecessary();
        }
    }

    static synchronized void clearStoreForTest() {
        store = null;
    }

    static void clearTransportFactoryForTest() {
        transportFactory = new p008d6.b() { // from class: com.google.firebase.messaging.v
            @Override // p008d6.b
            public final Object get() {
                return FirebaseMessaging.k();
            }
        };
    }

    public static /* synthetic */ void e(FirebaseMessaging firebaseMessaging, C0767k c0767k) {
        firebaseMessaging.getClass();
        try {
            c0767k.c(firebaseMessaging.blockingGetToken());
        } catch (Exception e) {
            c0767k.b(e);
        }
    }

    public static /* synthetic */ void f(FirebaseMessaging firebaseMessaging, C0767k c0767k) {
        firebaseMessaging.getClass();
        try {
            firebaseMessaging.iid.b(M.c(firebaseMessaging.firebaseApp), INSTANCE_ID_SCOPE);
            c0767k.c(null);
        } catch (Exception e) {
            c0767k.b(e);
        }
    }

    public static synchronized FirebaseMessaging getInstance() {
        return getInstance(com.google.firebase.e.k());
    }

    private static synchronized b0 getStore(Context context) {
        try {
            if (store == null) {
                store = new b0(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return store;
    }

    private String getSubtype() {
        return "[DEFAULT]".equals(this.firebaseApp.l()) ? SUBTYPE_DEFAULT : this.firebaseApp.n();
    }

    public static g4.i getTransportFactory() {
        return transportFactory.get();
    }

    public static /* synthetic */ g4.i h() {
        return null;
    }

    private void handleProxiedNotificationData() {
        this.gmsRpc.f().i(this.initExecutor, new InterfaceC0763g() { // from class: com.google.firebase.messaging.A
            @Override // X4.InterfaceC0763g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.j(this.a, (C0773a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeProxyNotifications() {
        Q.c(this.context);
        T.f(this.context, this.gmsRpc, shouldRetainProxyNotifications());
        if (shouldRetainProxyNotifications()) {
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeOnTokenRefresh(String str) {
        if ("[DEFAULT]".equals(this.firebaseApp.l())) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Invoking onNewToken for app: " + this.firebaseApp.l());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C1460m(this.context).g(intent);
        }
    }

    public static /* synthetic */ void j(FirebaseMessaging firebaseMessaging, C0773a c0773a) {
        firebaseMessaging.getClass();
        if (c0773a != null) {
            L.y(c0773a.h());
            firebaseMessaging.handleProxiedNotificationData();
        }
    }

    public static /* synthetic */ g4.i k() {
        return null;
    }

    public static /* synthetic */ void m(FirebaseMessaging firebaseMessaging, g0 g0Var) {
        if (firebaseMessaging.isAutoInitEnabled()) {
            g0Var.p();
        }
    }

    public static /* synthetic */ void o(FirebaseMessaging firebaseMessaging, C0767k c0767k) {
        firebaseMessaging.getClass();
        try {
            C0769m.a(firebaseMessaging.gmsRpc.c());
            getStore(firebaseMessaging.context).d(firebaseMessaging.getSubtype(), M.c(firebaseMessaging.firebaseApp));
            c0767k.c(null);
        } catch (Exception e) {
            c0767k.b(e);
        }
    }

    private boolean shouldRetainProxyNotifications() {
        Q.c(this.context);
        if (!Q.d(this.context)) {
            return false;
        }
        if (this.firebaseApp.i(C5.a.class) != null) {
            return true;
        }
        return L.a() && transportFactory != null;
    }

    private synchronized void startSync() {
        if (!this.syncScheduledOrRunning) {
            syncWithDelaySecondsInternal(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSyncIfNecessary() {
        p006c6.a aVar = this.iid;
        if (aVar != null) {
            aVar.a();
        } else if (tokenNeedsRefresh(getTokenWithoutTriggeringSync())) {
            startSync();
        }
    }

    String blockingGetToken() throws IOException {
        p006c6.a aVar = this.iid;
        if (aVar != null) {
            try {
                return (String) C0769m.a(aVar.d());
            } catch (InterruptedException | ExecutionException e) {
                throw new IOException(e);
            }
        }
        final b0.a tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (!tokenNeedsRefresh(tokenWithoutTriggeringSync)) {
            return tokenWithoutTriggeringSync.a;
        }
        final String strC = M.c(this.firebaseApp);
        try {
            return (String) C0769m.a(this.requestDeduplicator.b(strC, new X.a() { // from class: com.google.firebase.messaging.C
                @Override // com.google.firebase.messaging.X.a
                public final AbstractC0766j start() {
                    FirebaseMessaging firebaseMessaging = this.a;
                    return firebaseMessaging.gmsRpc.g().t(firebaseMessaging.fileExecutor, new InterfaceC0765i() { // from class: com.google.firebase.messaging.x
                        @Override // X4.InterfaceC0765i
                        public final AbstractC0766j a(Object obj) {
                            return FirebaseMessaging.b(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e2) {
            throw new IOException(e2);
        }
    }

    public AbstractC0766j<Void> deleteToken() {
        if (this.iid != null) {
            final C0767k c0767k = new C0767k();
            this.initExecutor.execute(new Runnable() { // from class: com.google.firebase.messaging.D
                @Override // java.lang.Runnable
                public final void run() {
                    FirebaseMessaging.f(this.a, c0767k);
                }
            });
            return c0767k.a();
        }
        if (getTokenWithoutTriggeringSync() == null) {
            return C0769m.f(null);
        }
        final C0767k c0767k2 = new C0767k();
        C1461n.e().execute(new Runnable() { // from class: com.google.firebase.messaging.q
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.o(this.a, c0767k2);
            }
        });
        return c0767k2.a();
    }

    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return L.a();
    }

    @SuppressLint({"ThreadPoolCreation"})
    void enqueueTaskWithDelaySeconds(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new C4.b("TAG"));
                }
                syncExecutor.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context getApplicationContext() {
        return this.context;
    }

    public AbstractC0766j<String> getToken() {
        p006c6.a aVar = this.iid;
        if (aVar != null) {
            return aVar.d();
        }
        final C0767k c0767k = new C0767k();
        this.initExecutor.execute(new Runnable() { // from class: com.google.firebase.messaging.z
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.e(this.a, c0767k);
            }
        });
        return c0767k.a();
    }

    b0.a getTokenWithoutTriggeringSync() {
        return getStore(this.context).e(getSubtype(), M.c(this.firebaseApp));
    }

    AbstractC0766j<g0> getTopicsSubscriberTask() {
        return this.topicsSubscriberTask;
    }

    public boolean isAutoInitEnabled() {
        return this.autoInit.c();
    }

    boolean isGmsCorePresent() {
        return this.metadata.g();
    }

    public boolean isNotificationDelegationEnabled() {
        return Q.d(this.context);
    }

    @Deprecated
    public void send(U u) {
        if (TextUtils.isEmpty(u.X())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent(SEND_INTENT_ACTION);
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(EXTRA_DUMMY_P_INTENT, PendingIntent.getBroadcast(this.context, 0, intent2, 67108864));
        intent.setPackage(GMS_PACKAGE);
        u.Y(intent);
        this.context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z) {
        this.autoInit.e(z);
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z) {
        L.B(z);
        T.f(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    public AbstractC0766j<Void> setNotificationDelegationEnabled(boolean z) {
        return Q.e(this.initExecutor, this.context, z).i(new androidx.profileinstaller.g(), new InterfaceC0763g() { // from class: com.google.firebase.messaging.y
            @Override // X4.InterfaceC0763g
            public final void onSuccess(Object obj) {
                FirebaseMessaging firebaseMessaging = this.a;
                T.f(firebaseMessaging.context, firebaseMessaging.gmsRpc, firebaseMessaging.shouldRetainProxyNotifications());
            }
        });
    }

    synchronized void setSyncScheduledOrRunning(boolean z) {
        this.syncScheduledOrRunning = z;
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC0766j<Void> subscribeToTopic(final String str) {
        return this.topicsSubscriberTask.s(new InterfaceC0765i() { // from class: com.google.firebase.messaging.p
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                return ((g0) obj).q(str);
            }
        });
    }

    synchronized void syncWithDelaySecondsInternal(long j) {
        enqueueTaskWithDelaySeconds(new c0(this, Math.min(Math.max(MIN_DELAY_SEC, 2 * j), MAX_DELAY_SEC)), j);
        this.syncScheduledOrRunning = true;
    }

    boolean tokenNeedsRefresh(b0.a aVar) {
        return aVar == null || aVar.b(this.metadata.a());
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC0766j<Void> unsubscribeFromTopic(final String str) {
        return this.topicsSubscriberTask.s(new InterfaceC0765i() { // from class: com.google.firebase.messaging.B
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                return ((g0) obj).t(str);
            }
        });
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(com.google.firebase.e eVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) eVar.i(FirebaseMessaging.class);
        C0819m.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    FirebaseMessaging(com.google.firebase.e eVar, p006c6.a aVar, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar, p008d6.b<g4.i> bVar3, p001a6.d dVar, M m) {
        this(eVar, aVar, bVar3, dVar, m, new H(eVar, m, bVar, bVar2, fVar), C1461n.f(), C1461n.c(), C1461n.b());
    }

    FirebaseMessaging(com.google.firebase.e eVar, p006c6.a aVar, p008d6.b<g4.i> bVar, p001a6.d dVar, M m, H h, Executor executor, Executor executor2, Executor executor3) {
        this.syncScheduledOrRunning = false;
        transportFactory = bVar;
        this.firebaseApp = eVar;
        this.iid = aVar;
        this.autoInit = new a(dVar);
        Context contextJ = eVar.j();
        this.context = contextJ;
        C1462o c1462o = new C1462o();
        this.lifecycleCallbacks = c1462o;
        this.metadata = m;
        this.gmsRpc = h;
        this.requestDeduplicator = new X(executor);
        this.initExecutor = executor2;
        this.fileExecutor = executor3;
        Context contextJ2 = eVar.j();
        if (contextJ2 instanceof Application) {
            ((Application) contextJ2).registerActivityLifecycleCallbacks(c1462o);
        } else {
            Log.w(TAG, "Context " + contextJ2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.c(new p006c6.a.InterfaceC0050a() { // from class: com.google.firebase.messaging.r
                @Override // p006c6.a.InterfaceC0050a
                public final void a(String str) {
                    this.a.invokeOnTokenRefresh(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.s
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.c(this.a);
            }
        });
        AbstractC0766j<g0> abstractC0766jF = g0.f(this, m, h, contextJ, C1461n.g());
        this.topicsSubscriberTask = abstractC0766jF;
        abstractC0766jF.i(executor2, new InterfaceC0763g() { // from class: com.google.firebase.messaging.t
            @Override // X4.InterfaceC0763g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m(this.a, (g0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.u
            @Override // java.lang.Runnable
            public final void run() {
                this.a.initializeProxyNotifications();
            }
        });
    }
}
