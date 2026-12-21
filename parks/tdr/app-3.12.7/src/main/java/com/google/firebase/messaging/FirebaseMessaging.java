package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
import W4.InterfaceC1999g;
import W4.InterfaceC2001i;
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
import com.google.android.gms.cloudmessaging.C2562a;
import com.google.android.gms.common.internal.C2608m;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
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
    private final Z5.a iid;
    private final Executor initExecutor;
    private final Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final M metadata;
    private final X requestDeduplicator;
    private boolean syncScheduledOrRunning;
    private final AbstractC2002j<g0> topicsSubscriberTask;
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    static p007a6.b<p071f4.i> transportFactory = new p007a6.b() { // from class: com.google.firebase.messaging.w
        @Override // p007a6.b
        public final Object get() {
            return FirebaseMessaging.h();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X5.d f31950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f31951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private X5.b<com.google.firebase.b> f31952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f31953d;

        a(X5.d dVar) {
            this.f31950a = dVar;
        }

        public static /* synthetic */ void a(a aVar, X5.a aVar2) {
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
                if (this.f31951b) {
                    return;
                }
                Boolean boolD = d();
                this.f31953d = boolD;
                if (boolD == null) {
                    X5.b<com.google.firebase.b> bVar = new X5.b() { // from class: com.google.firebase.messaging.E
                        @Override // X5.b
                        public final void a(X5.a aVar) {
                            FirebaseMessaging.a.a(this.f31948a, aVar);
                        }
                    };
                    this.f31952c = bVar;
                    this.f31950a.a(com.google.firebase.b.class, bVar);
                }
                this.f31951b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f31953d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.firebaseApp.s();
        }

        synchronized void e(boolean z10) {
            try {
                b();
                X5.b<com.google.firebase.b> bVar = this.f31952c;
                if (bVar != null) {
                    this.f31950a.b(com.google.firebase.b.class, bVar);
                    this.f31952c = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.firebaseApp.j().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z10);
                editorEdit.apply();
                if (z10) {
                    FirebaseMessaging.this.startSyncIfNecessary();
                }
                this.f31953d = Boolean.valueOf(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    FirebaseMessaging(com.google.firebase.e eVar, Z5.a aVar, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar, p007a6.b<p071f4.i> bVar3, X5.d dVar) {
        this(eVar, aVar, bVar, bVar2, fVar, bVar3, dVar, new M(eVar.j()));
    }

    public static /* synthetic */ AbstractC2002j b(FirebaseMessaging firebaseMessaging, String str, b0.a aVar, String str2) {
        getStore(firebaseMessaging.context).g(firebaseMessaging.getSubtype(), str, str2, firebaseMessaging.metadata.a());
        if (aVar == null || !str2.equals(aVar.f32023a)) {
            firebaseMessaging.invokeOnTokenRefresh(str2);
        }
        return C2005m.f(str2);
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
        transportFactory = new p007a6.b() { // from class: com.google.firebase.messaging.v
            @Override // p007a6.b
            public final Object get() {
                return FirebaseMessaging.k();
            }
        };
    }

    public static /* synthetic */ void e(FirebaseMessaging firebaseMessaging, C2003k c2003k) {
        firebaseMessaging.getClass();
        try {
            c2003k.c(firebaseMessaging.blockingGetToken());
        } catch (Exception e10) {
            c2003k.b(e10);
        }
    }

    public static /* synthetic */ void f(FirebaseMessaging firebaseMessaging, C2003k c2003k) {
        firebaseMessaging.getClass();
        try {
            firebaseMessaging.iid.c(M.c(firebaseMessaging.firebaseApp), INSTANCE_ID_SCOPE);
            c2003k.c(null);
        } catch (Exception e10) {
            c2003k.b(e10);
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
        return "[DEFAULT]".equals(this.firebaseApp.l()) ? "" : this.firebaseApp.n();
    }

    public static p071f4.i getTransportFactory() {
        return transportFactory.get();
    }

    public static /* synthetic */ p071f4.i h() {
        return null;
    }

    private void handleProxiedNotificationData() {
        this.gmsRpc.f().i(this.initExecutor, new InterfaceC1999g() { // from class: com.google.firebase.messaging.A
            @Override // W4.InterfaceC1999g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.j(this.f31941a, (C2562a) obj);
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
            new C3249m(this.context).g(intent);
        }
    }

    public static /* synthetic */ void j(FirebaseMessaging firebaseMessaging, C2562a c2562a) {
        firebaseMessaging.getClass();
        if (c2562a != null) {
            L.y(c2562a.h());
            firebaseMessaging.handleProxiedNotificationData();
        }
    }

    public static /* synthetic */ p071f4.i k() {
        return null;
    }

    public static /* synthetic */ void m(FirebaseMessaging firebaseMessaging, g0 g0Var) {
        if (firebaseMessaging.isAutoInitEnabled()) {
            g0Var.p();
        }
    }

    public static /* synthetic */ void o(FirebaseMessaging firebaseMessaging, C2003k c2003k) {
        firebaseMessaging.getClass();
        try {
            C2005m.a(firebaseMessaging.gmsRpc.c());
            getStore(firebaseMessaging.context).d(firebaseMessaging.getSubtype(), M.c(firebaseMessaging.firebaseApp));
            c2003k.c(null);
        } catch (Exception e10) {
            c2003k.b(e10);
        }
    }

    private boolean shouldRetainProxyNotifications() {
        Q.c(this.context);
        if (!Q.d(this.context)) {
            return false;
        }
        if (this.firebaseApp.i(p332z5.a.class) != null) {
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
        Z5.a aVar = this.iid;
        if (aVar != null) {
            aVar.a();
        } else if (tokenNeedsRefresh(getTokenWithoutTriggeringSync())) {
            startSync();
        }
    }

    String blockingGetToken() throws IOException {
        Z5.a aVar = this.iid;
        if (aVar != null) {
            try {
                return (String) C2005m.a(aVar.d());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        final b0.a tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (!tokenNeedsRefresh(tokenWithoutTriggeringSync)) {
            return tokenWithoutTriggeringSync.f32023a;
        }
        final String strC = M.c(this.firebaseApp);
        try {
            return (String) C2005m.a(this.requestDeduplicator.b(strC, new X.a() { // from class: com.google.firebase.messaging.C
                @Override // com.google.firebase.messaging.X.a
                public final AbstractC2002j start() {
                    FirebaseMessaging firebaseMessaging = this.f31943a;
                    return firebaseMessaging.gmsRpc.g().t(firebaseMessaging.fileExecutor, new InterfaceC2001i() { // from class: com.google.firebase.messaging.x
                        @Override // W4.InterfaceC2001i
                        public final AbstractC2002j a(Object obj) {
                            return FirebaseMessaging.b(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    public AbstractC2002j<Void> deleteToken() {
        if (this.iid != null) {
            final C2003k c2003k = new C2003k();
            this.initExecutor.execute(new Runnable() { // from class: com.google.firebase.messaging.D
                @Override // java.lang.Runnable
                public final void run() {
                    FirebaseMessaging.f(this.f31946a, c2003k);
                }
            });
            return c2003k.a();
        }
        if (getTokenWithoutTriggeringSync() == null) {
            return C2005m.f(null);
        }
        final C2003k c2003k2 = new C2003k();
        C3250n.e().execute(new Runnable() { // from class: com.google.firebase.messaging.q
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.o(this.f32104a, c2003k2);
            }
        });
        return c2003k2.a();
    }

    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return L.a();
    }

    @SuppressLint({"ThreadPoolCreation"})
    void enqueueTaskWithDelaySeconds(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new B4.b("TAG"));
                }
                syncExecutor.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context getApplicationContext() {
        return this.context;
    }

    public AbstractC2002j<String> getToken() {
        Z5.a aVar = this.iid;
        if (aVar != null) {
            return aVar.d();
        }
        final C2003k c2003k = new C2003k();
        this.initExecutor.execute(new Runnable() { // from class: com.google.firebase.messaging.z
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.e(this.f32114a, c2003k);
            }
        });
        return c2003k.a();
    }

    b0.a getTokenWithoutTriggeringSync() {
        return getStore(this.context).e(getSubtype(), M.c(this.firebaseApp));
    }

    AbstractC2002j<g0> getTopicsSubscriberTask() {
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
    public void send(U u10) {
        if (TextUtils.isEmpty(u10.X())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent(SEND_INTENT_ACTION);
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(EXTRA_DUMMY_P_INTENT, PendingIntent.getBroadcast(this.context, 0, intent2, 67108864));
        intent.setPackage(GMS_PACKAGE);
        u10.Y(intent);
        this.context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z10) {
        this.autoInit.e(z10);
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z10) {
        L.B(z10);
        T.f(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    public AbstractC2002j<Void> setNotificationDelegationEnabled(boolean z10) {
        return Q.e(this.initExecutor, this.context, z10).i(new androidx.profileinstaller.g(), new InterfaceC1999g() { // from class: com.google.firebase.messaging.y
            @Override // W4.InterfaceC1999g
            public final void onSuccess(Object obj) {
                FirebaseMessaging firebaseMessaging = this.f32113a;
                T.f(firebaseMessaging.context, firebaseMessaging.gmsRpc, firebaseMessaging.shouldRetainProxyNotifications());
            }
        });
    }

    synchronized void setSyncScheduledOrRunning(boolean z10) {
        this.syncScheduledOrRunning = z10;
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC2002j<Void> subscribeToTopic(final String str) {
        return this.topicsSubscriberTask.s(new InterfaceC2001i() { // from class: com.google.firebase.messaging.p
            @Override // W4.InterfaceC2001i
            public final AbstractC2002j a(Object obj) {
                return ((g0) obj).q(str);
            }
        });
    }

    synchronized void syncWithDelaySecondsInternal(long j10) {
        enqueueTaskWithDelaySeconds(new c0(this, Math.min(Math.max(MIN_DELAY_SEC, 2 * j10), MAX_DELAY_SEC)), j10);
        this.syncScheduledOrRunning = true;
    }

    boolean tokenNeedsRefresh(b0.a aVar) {
        return aVar == null || aVar.b(this.metadata.a());
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC2002j<Void> unsubscribeFromTopic(final String str) {
        return this.topicsSubscriberTask.s(new InterfaceC2001i() { // from class: com.google.firebase.messaging.B
            @Override // W4.InterfaceC2001i
            public final AbstractC2002j a(Object obj) {
                return ((g0) obj).t(str);
            }
        });
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(com.google.firebase.e eVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) eVar.i(FirebaseMessaging.class);
        C2608m.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    FirebaseMessaging(com.google.firebase.e eVar, Z5.a aVar, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar, p007a6.b<p071f4.i> bVar3, X5.d dVar, M m10) {
        this(eVar, aVar, bVar3, dVar, m10, new H(eVar, m10, bVar, bVar2, fVar), C3250n.f(), C3250n.c(), C3250n.b());
    }

    FirebaseMessaging(com.google.firebase.e eVar, Z5.a aVar, p007a6.b<p071f4.i> bVar, X5.d dVar, M m10, H h10, Executor executor, Executor executor2, Executor executor3) {
        this.syncScheduledOrRunning = false;
        transportFactory = bVar;
        this.firebaseApp = eVar;
        this.iid = aVar;
        this.autoInit = new a(dVar);
        Context contextJ = eVar.j();
        this.context = contextJ;
        C3251o c3251o = new C3251o();
        this.lifecycleCallbacks = c3251o;
        this.metadata = m10;
        this.gmsRpc = h10;
        this.requestDeduplicator = new X(executor);
        this.initExecutor = executor2;
        this.fileExecutor = executor3;
        Context contextJ2 = eVar.j();
        if (contextJ2 instanceof Application) {
            ((Application) contextJ2).registerActivityLifecycleCallbacks(c3251o);
        } else {
            Log.w(TAG, "Context " + contextJ2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.b(new Z5.a.InterfaceC0164a() { // from class: com.google.firebase.messaging.r
                @Override // Z5.a.InterfaceC0164a
                public final void a(String str) {
                    this.f32106a.invokeOnTokenRefresh(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.s
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.c(this.f32107a);
            }
        });
        AbstractC2002j<g0> abstractC2002jF = g0.f(this, m10, h10, contextJ, C3250n.g());
        this.topicsSubscriberTask = abstractC2002jF;
        abstractC2002jF.i(executor2, new InterfaceC1999g() { // from class: com.google.firebase.messaging.t
            @Override // W4.InterfaceC1999g
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m(this.f32108a, (g0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f32109a.initializeProxyNotifications();
            }
        });
    }
}
