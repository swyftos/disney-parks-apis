package com.google.firebase.iid;

import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC1995c;
import W4.InterfaceC1997e;
import W4.InterfaceC1999g;
import W4.InterfaceC2001i;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Deprecated
public class FirebaseInstanceId {
    private static u store;

    @VisibleForTesting
    static ScheduledExecutorService syncExecutor;
    private final com.google.firebase.e app;

    @VisibleForTesting
    final Executor fileIoExecutor;
    private final p021b6.f firebaseInstallations;
    private final n metadata;
    private final List<Z5.a.InterfaceC0164a> newTokenListeners;
    private final s requestDeduplicator;
    private final k rpc;
    private boolean syncScheduledOrRunning;
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    private static final Pattern API_KEY_FORMAT = Pattern.compile("\\AA[\\w-]{38}\\z");

    FirebaseInstanceId(com.google.firebase.e eVar, n nVar, Executor executor, Executor executor2, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar) {
        this.syncScheduledOrRunning = false;
        this.newTokenListeners = new ArrayList();
        if (n.c(eVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            try {
                if (store == null) {
                    store = new u(eVar.j());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.app = eVar;
        this.metadata = nVar;
        this.rpc = new k(eVar, nVar, bVar, bVar2, fVar);
        this.fileIoExecutor = executor2;
        this.requestDeduplicator = new s(executor);
        this.firebaseInstallations = fVar;
    }

    private <T> T awaitTask(AbstractC2002j<T> abstractC2002j) throws IOException {
        try {
            return (T) C2005m.b(abstractC2002j, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    resetStorage();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e10);
        }
    }

    private static <T> T awaitTaskAllowOnMainThread(AbstractC2002j<T> abstractC2002j) throws InterruptedException {
        C2608m.m(abstractC2002j, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        abstractC2002j.c(d.f31843a, new InterfaceC1997e(countDownLatch) { // from class: com.google.firebase.iid.e

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CountDownLatch f31844a;

            {
                this.f31844a = countDownLatch;
            }

            @Override // W4.InterfaceC1997e
            public void a(AbstractC2002j abstractC2002j2) {
                this.f31844a.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return (T) getResultOrThrowException(abstractC2002j);
    }

    private static void checkRequiredFirebaseOptions(com.google.firebase.e eVar) {
        C2608m.g(eVar.m().e(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        C2608m.g(eVar.m().c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        C2608m.g(eVar.m().b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        C2608m.b(isValidAppIdFormat(eVar.m().c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C2608m.b(isValidApiKeyFormat(eVar.m().b()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @VisibleForTesting
    public static synchronized void clearInstancesForTest() {
        try {
            ScheduledExecutorService scheduledExecutorService = syncExecutor;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
            syncExecutor = null;
            store = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static FirebaseInstanceId getInstance() {
        return getInstance(com.google.firebase.e.k());
    }

    private static <T> T getResultOrThrowException(AbstractC2002j<T> abstractC2002j) {
        if (abstractC2002j.r()) {
            return abstractC2002j.n();
        }
        if (abstractC2002j.p()) {
            throw new CancellationException("Task is already canceled");
        }
        if (abstractC2002j.q()) {
            throw new IllegalStateException(abstractC2002j.m());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    private String getSubtype() {
        return "[DEFAULT]".equals(this.app.l()) ? "" : this.app.n();
    }

    static boolean isDebugLogEnabled() {
        return Log.isLoggable("FirebaseInstanceId", 3);
    }

    static boolean isValidApiKeyFormat(String str) {
        return API_KEY_FORMAT.matcher(str).matches();
    }

    static boolean isValidAppIdFormat(String str) {
        return str.contains(":");
    }

    private static String rationaliseScope(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    private void startSyncIfNecessary() {
        if (tokenNeedsRefresh(getTokenWithoutTriggeringSync())) {
            startSync();
        }
    }

    void addNewTokenListener(Z5.a.InterfaceC0164a interfaceC0164a) {
        this.newTokenListeners.add(interfaceC0164a);
    }

    String blockingGetMasterToken() throws IOException {
        return getToken(n.c(this.app), "*");
    }

    @Deprecated
    public void deleteInstanceId() throws IOException {
        checkRequiredFirebaseOptions(this.app);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        awaitTask(this.firebaseInstallations.b());
        resetStorage();
    }

    @Deprecated
    public void deleteToken(String str, String str2) throws IOException {
        checkRequiredFirebaseOptions(this.app);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        String strRationaliseScope = rationaliseScope(str2);
        awaitTask(this.rpc.b(getIdWithoutTriggeringSync(), str, strRationaliseScope));
        store.e(getSubtype(), str, strRationaliseScope);
    }

    void enqueueTaskWithDelaySeconds(Runnable runnable, long j10) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new B4.b("FirebaseInstanceId"));
                }
                syncExecutor.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    com.google.firebase.e getApp() {
        return this.app;
    }

    public long getCreationTime() {
        return store.f(this.app.n());
    }

    @Deprecated
    public String getId() {
        checkRequiredFirebaseOptions(this.app);
        startSyncIfNecessary();
        return getIdWithoutTriggeringSync();
    }

    String getIdWithoutTriggeringSync() {
        try {
            store.k(this.app.n());
            return (String) awaitTaskAllowOnMainThread(this.firebaseInstallations.getId());
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Deprecated
    public AbstractC2002j<l> getInstanceId() {
        checkRequiredFirebaseOptions(this.app);
        return getInstanceId(n.c(this.app), "*");
    }

    @Deprecated
    public String getToken() {
        checkRequiredFirebaseOptions(this.app);
        u.a tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (tokenNeedsRefresh(tokenWithoutTriggeringSync)) {
            startSync();
        }
        return u.a.b(tokenWithoutTriggeringSync);
    }

    u.a getTokenWithoutTriggeringSync() {
        return getTokenWithoutTriggeringSync(n.c(this.app), "*");
    }

    @VisibleForTesting
    public boolean isFcmAutoInitEnabled() {
        throw new IllegalStateException("FirebaseMessaging version not supported. Update to latest version.");
    }

    @VisibleForTesting
    public boolean isGmsCorePresent() {
        return this.metadata.g();
    }

    final /* synthetic */ AbstractC2002j lambda$getInstanceId$0$FirebaseInstanceId(String str, String str2, String str3, String str4) throws Exception {
        store.j(getSubtype(), str, str2, str4, this.metadata.a());
        return C2005m.f(new m(str3, str4));
    }

    final /* synthetic */ void lambda$getInstanceId$1$FirebaseInstanceId(u.a aVar, l lVar) {
        String strA = lVar.a();
        if (aVar == null || !strA.equals(aVar.f31885a)) {
            Iterator<Z5.a.InterfaceC0164a> it = this.newTokenListeners.iterator();
            while (it.hasNext()) {
                it.next().a(strA);
            }
        }
    }

    final /* synthetic */ AbstractC2002j lambda$getInstanceId$2$FirebaseInstanceId(final String str, final String str2, final String str3, final u.a aVar) {
        return this.rpc.e(str, str2, str3).t(this.fileIoExecutor, new InterfaceC2001i(this, str2, str3, str) { // from class: com.google.firebase.iid.g

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f31850a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f31851b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f31852c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f31853d;

            {
                this.f31850a = this;
                this.f31851b = str2;
                this.f31852c = str3;
                this.f31853d = str;
            }

            @Override // W4.InterfaceC2001i
            public AbstractC2002j a(Object obj) {
                return this.f31850a.lambda$getInstanceId$0$FirebaseInstanceId(this.f31851b, this.f31852c, this.f31853d, (String) obj);
            }
        }).i(h.f31854a, new InterfaceC1999g(this, aVar) { // from class: com.google.firebase.iid.i

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f31855a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final u.a f31856b;

            {
                this.f31855a = this;
                this.f31856b = aVar;
            }

            @Override // W4.InterfaceC1999g
            public void onSuccess(Object obj) {
                this.f31855a.lambda$getInstanceId$1$FirebaseInstanceId(this.f31856b, (l) obj);
            }
        });
    }

    final /* synthetic */ AbstractC2002j lambda$getInstanceId$3$FirebaseInstanceId(final String str, final String str2, AbstractC2002j abstractC2002j) throws Exception {
        final String idWithoutTriggeringSync = getIdWithoutTriggeringSync();
        final u.a tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync(str, str2);
        return !tokenNeedsRefresh(tokenWithoutTriggeringSync) ? C2005m.f(new m(idWithoutTriggeringSync, tokenWithoutTriggeringSync.f31885a)) : this.requestDeduplicator.a(str, str2, new s.a(this, idWithoutTriggeringSync, str, str2, tokenWithoutTriggeringSync) { // from class: com.google.firebase.iid.f

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f31845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f31846b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f31847c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f31848d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final u.a f31849e;

            {
                this.f31845a = this;
                this.f31846b = idWithoutTriggeringSync;
                this.f31847c = str;
                this.f31848d = str2;
                this.f31849e = tokenWithoutTriggeringSync;
            }

            @Override // com.google.firebase.iid.s.a
            public AbstractC2002j start() {
                return this.f31845a.lambda$getInstanceId$2$FirebaseInstanceId(this.f31846b, this.f31847c, this.f31848d, this.f31849e);
            }
        });
    }

    synchronized void resetStorage() {
        store.d();
    }

    @VisibleForTesting
    public void setFcmAutoInitEnabled(boolean z10) {
        throw new IllegalStateException("FirebaseMessaging version not supported. Update to latest version.");
    }

    synchronized void setSyncScheduledOrRunning(boolean z10) {
        this.syncScheduledOrRunning = z10;
    }

    synchronized void startSync() {
        if (this.syncScheduledOrRunning) {
            return;
        }
        syncWithDelaySecondsInternal(0L);
    }

    synchronized void syncWithDelaySecondsInternal(long j10) {
        enqueueTaskWithDelaySeconds(new v(this, Math.min(Math.max(30L, j10 + j10), MAX_DELAY_SEC)), j10);
        this.syncScheduledOrRunning = true;
    }

    boolean tokenNeedsRefresh(u.a aVar) {
        return aVar == null || aVar.c(this.metadata.a());
    }

    @Keep
    public static FirebaseInstanceId getInstance(com.google.firebase.e eVar) {
        checkRequiredFirebaseOptions(eVar);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) eVar.i(FirebaseInstanceId.class);
        C2608m.m(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    @VisibleForTesting
    u.a getTokenWithoutTriggeringSync(String str, String str2) {
        return store.h(getSubtype(), str, str2);
    }

    private AbstractC2002j<l> getInstanceId(final String str, String str2) {
        final String strRationaliseScope = rationaliseScope(str2);
        return C2005m.f(null).l(this.fileIoExecutor, new InterfaceC1995c(this, str, strRationaliseScope) { // from class: com.google.firebase.iid.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f31840a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f31841b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f31842c;

            {
                this.f31840a = this;
                this.f31841b = str;
                this.f31842c = strRationaliseScope;
            }

            @Override // W4.InterfaceC1995c
            public Object a(AbstractC2002j abstractC2002j) {
                return this.f31840a.lambda$getInstanceId$3$FirebaseInstanceId(this.f31841b, this.f31842c, abstractC2002j);
            }
        });
    }

    @Deprecated
    public String getToken(String str, String str2) throws IOException {
        checkRequiredFirebaseOptions(this.app);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((l) awaitTask(getInstanceId(str, str2))).a();
        }
        throw new IOException("MAIN_THREAD");
    }

    FirebaseInstanceId(com.google.firebase.e eVar, p007a6.b<p125j6.i> bVar, p007a6.b<Y5.j> bVar2, p021b6.f fVar) {
        this(eVar, new n(eVar.j()), b.b(), b.b(), bVar, bVar2, fVar);
    }
}
