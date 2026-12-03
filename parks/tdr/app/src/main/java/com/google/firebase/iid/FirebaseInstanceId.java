package com.google.firebase.iid;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import X4.InterfaceC0761e;
import X4.InterfaceC0763g;
import X4.InterfaceC0765i;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.C0819m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Deprecated
public class FirebaseInstanceId {
    private static u store;

    @VisibleForTesting
    static ScheduledExecutorService syncExecutor;
    private final com.google.firebase.e app;

    @VisibleForTesting
    final Executor fileIoExecutor;
    private final p011e6.f firebaseInstallations;
    private final n metadata;
    private final List<p006c6.a.InterfaceC0050a> newTokenListeners;
    private final s requestDeduplicator;
    private final k rpc;
    private boolean syncScheduledOrRunning;
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    private static final Pattern API_KEY_FORMAT = Pattern.compile("\\AA[\\w-]{38}\\z");

    FirebaseInstanceId(com.google.firebase.e eVar, n nVar, Executor executor, Executor executor2, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar) {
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

    private <T> T awaitTask(AbstractC0766j<T> abstractC0766j) throws IOException {
        try {
            return (T) C0769m.b(abstractC0766j, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    resetStorage();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e);
        }
    }

    private static <T> T awaitTaskAllowOnMainThread(AbstractC0766j<T> abstractC0766j) throws InterruptedException {
        C0819m.m(abstractC0766j, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        abstractC0766j.c(d.a, new InterfaceC0761e(countDownLatch) { // from class: com.google.firebase.iid.e
            private final CountDownLatch a;

            {
                this.a = countDownLatch;
            }

            @Override // X4.InterfaceC0761e
            public void a(AbstractC0766j abstractC0766j2) {
                this.a.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return (T) getResultOrThrowException(abstractC0766j);
    }

    private static void checkRequiredFirebaseOptions(com.google.firebase.e eVar) {
        C0819m.g(eVar.m().e(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        C0819m.g(eVar.m().c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        C0819m.g(eVar.m().b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        C0819m.b(isValidAppIdFormat(eVar.m().c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0819m.b(isValidApiKeyFormat(eVar.m().b()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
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

    private static <T> T getResultOrThrowException(AbstractC0766j<T> abstractC0766j) {
        if (abstractC0766j.r()) {
            return abstractC0766j.n();
        }
        if (abstractC0766j.p()) {
            throw new CancellationException("Task is already canceled");
        }
        if (abstractC0766j.q()) {
            throw new IllegalStateException(abstractC0766j.m());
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

    void addNewTokenListener(p006c6.a.InterfaceC0050a interfaceC0050a) {
        this.newTokenListeners.add(interfaceC0050a);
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

    void enqueueTaskWithDelaySeconds(Runnable runnable, long j) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new C4.b("FirebaseInstanceId"));
                }
                syncExecutor.schedule(runnable, j, TimeUnit.SECONDS);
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
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }

    @Deprecated
    public AbstractC0766j<l> getInstanceId() {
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

    final /* synthetic */ AbstractC0766j lambda$getInstanceId$0$FirebaseInstanceId(String str, String str2, String str3, String str4) throws Exception {
        store.j(getSubtype(), str, str2, str4, this.metadata.a());
        return C0769m.f(new m(str3, str4));
    }

    final /* synthetic */ void lambda$getInstanceId$1$FirebaseInstanceId(u.a aVar, l lVar) {
        String strA = lVar.a();
        if (aVar == null || !strA.equals(aVar.a)) {
            Iterator<p006c6.a.InterfaceC0050a> it = this.newTokenListeners.iterator();
            while (it.hasNext()) {
                it.next().a(strA);
            }
        }
    }

    final /* synthetic */ AbstractC0766j lambda$getInstanceId$2$FirebaseInstanceId(final String str, final String str2, final String str3, final u.a aVar) {
        return this.rpc.e(str, str2, str3).t(this.fileIoExecutor, new InterfaceC0765i(this, str2, str3, str) { // from class: com.google.firebase.iid.g
            private final FirebaseInstanceId a;
            private final String b;
            private final String c;
            private final String d;

            {
                this.a = this;
                this.b = str2;
                this.c = str3;
                this.d = str;
            }

            @Override // X4.InterfaceC0765i
            public AbstractC0766j a(Object obj) {
                return this.a.lambda$getInstanceId$0$FirebaseInstanceId(this.b, this.c, this.d, (String) obj);
            }
        }).i(h.a, new InterfaceC0763g(this, aVar) { // from class: com.google.firebase.iid.i
            private final FirebaseInstanceId a;
            private final u.a b;

            {
                this.a = this;
                this.b = aVar;
            }

            @Override // X4.InterfaceC0763g
            public void onSuccess(Object obj) {
                this.a.lambda$getInstanceId$1$FirebaseInstanceId(this.b, (l) obj);
            }
        });
    }

    final /* synthetic */ AbstractC0766j lambda$getInstanceId$3$FirebaseInstanceId(final String str, final String str2, AbstractC0766j abstractC0766j) throws Exception {
        final String idWithoutTriggeringSync = getIdWithoutTriggeringSync();
        final u.a tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync(str, str2);
        return !tokenNeedsRefresh(tokenWithoutTriggeringSync) ? C0769m.f(new m(idWithoutTriggeringSync, tokenWithoutTriggeringSync.a)) : this.requestDeduplicator.a(str, str2, new s.a(this, idWithoutTriggeringSync, str, str2, tokenWithoutTriggeringSync) { // from class: com.google.firebase.iid.f
            private final FirebaseInstanceId a;
            private final String b;
            private final String c;
            private final String d;
            private final u.a e;

            {
                this.a = this;
                this.b = idWithoutTriggeringSync;
                this.c = str;
                this.d = str2;
                this.e = tokenWithoutTriggeringSync;
            }

            @Override // com.google.firebase.iid.s.a
            public AbstractC0766j start() {
                return this.a.lambda$getInstanceId$2$FirebaseInstanceId(this.b, this.c, this.d, this.e);
            }
        });
    }

    synchronized void resetStorage() {
        store.d();
    }

    @VisibleForTesting
    public void setFcmAutoInitEnabled(boolean z) {
        throw new IllegalStateException("FirebaseMessaging version not supported. Update to latest version.");
    }

    synchronized void setSyncScheduledOrRunning(boolean z) {
        this.syncScheduledOrRunning = z;
    }

    synchronized void startSync() {
        if (this.syncScheduledOrRunning) {
            return;
        }
        syncWithDelaySecondsInternal(0L);
    }

    synchronized void syncWithDelaySecondsInternal(long j) {
        enqueueTaskWithDelaySeconds(new v(this, Math.min(Math.max(30L, j + j), MAX_DELAY_SEC)), j);
        this.syncScheduledOrRunning = true;
    }

    boolean tokenNeedsRefresh(u.a aVar) {
        return aVar == null || aVar.c(this.metadata.a());
    }

    @Keep
    public static FirebaseInstanceId getInstance(com.google.firebase.e eVar) {
        checkRequiredFirebaseOptions(eVar);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) eVar.i(FirebaseInstanceId.class);
        C0819m.m(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    @VisibleForTesting
    u.a getTokenWithoutTriggeringSync(String str, String str2) {
        return store.h(getSubtype(), str, str2);
    }

    private AbstractC0766j<l> getInstanceId(final String str, String str2) {
        final String strRationaliseScope = rationaliseScope(str2);
        return C0769m.f(null).l(this.fileIoExecutor, new InterfaceC0759c(this, str, strRationaliseScope) { // from class: com.google.firebase.iid.c
            private final FirebaseInstanceId a;
            private final String b;
            private final String c;

            {
                this.a = this;
                this.b = str;
                this.c = strRationaliseScope;
            }

            @Override // X4.InterfaceC0759c
            public Object a(AbstractC0766j abstractC0766j) {
                return this.a.lambda$getInstanceId$3$FirebaseInstanceId(this.b, this.c, abstractC0766j);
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

    FirebaseInstanceId(com.google.firebase.e eVar, p008d6.b<p035m6.i> bVar, p008d6.b<p003b6.j> bVar2, p011e6.f fVar) {
        this(eVar, new n(eVar.j()), b.b(), b.b(), bVar, bVar2, fVar);
    }
}
