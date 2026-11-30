package com.threatmetrix.TrustDefenderMobile;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.http.AndroidHttpClient;
import android.util.TimingLogger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public class TrustDefenderMobile implements TrustDefenderMobileStandard {
    private static final boolean PROFILE_MODE = false;
    private static final String TAG = "TrustDefenderMobile";
    public static final int THM_OPTION_ALL_ASYNC = 3327;

    @Deprecated
    public static final int THM_OPTION_ALL_SYNC = 3326;

    @Deprecated
    public static final int THM_OPTION_LEAN_ASYNC = 3135;

    @Deprecated
    public static final int THM_OPTION_LEAN_SYNC = 3134;

    @Deprecated
    public static final int THM_OPTION_MOST_ASYNC = 3199;

    @Deprecated
    public static final int THM_OPTION_MOST_SYNC = 3198;
    public static final int THM_OPTION_WEBVIEW = 38;
    private static final Executor m_pool = Executors.newFixedThreadPool(6);
    public static final String version = "2.5-16";
    private final TDLocationManager m_TDLocationManager;
    private volatile boolean m_active;
    private final BrowserInfoGatherer m_browser_info;
    private final ReentrantLock m_callback_lock;
    private volatile AtomicBoolean m_cancel;
    private Context m_context;
    private boolean m_generate_session_id;
    AndroidHttpClient m_httpClient;
    private CountDownLatch m_init_latch;
    private AtomicBoolean m_inited;
    private boolean m_manual_session_id;
    private int m_options;
    private ProfileNotifyBase m_profileNotify;
    private Thread m_profile_thread;
    private final ReadWriteLock m_request_lock;
    private final Lock m_request_lock_read;
    private final Lock m_request_lock_write;
    private int m_savedOptions;
    private int m_timeout_ms;
    private TimingLogger m_timings;
    final TrustDefenderMobileCore m_td = new TrustDefenderMobileCore();
    private final ArrayList<NetworkThread> m_requests = new ArrayList<>();

    public enum THMStatusCode {
        THM_NotYet,
        THM_OK,
        THM_Connection_Error,
        THM_HostNotFound_Error,
        THM_NetworkTimeout_Error,
        THM_Internal_Error,
        THM_HostVerification_Error,
        THM_Interrupted_Error,
        THM_InvalidOrgID,
        THM_ConfigurationError,
        THM_PartialProfile;

        private final String desc;
        private final String label;

        THMStatusCode() {
            InternalStatusCode internalStatusCodeValueOf = InternalStatusCode.valueOf(name());
            this.label = internalStatusCodeValueOf.toString();
            this.desc = internalStatusCodeValueOf.getDesc();
        }

        static THMStatusCode exportedType(InternalStatusCode internalStatusCode) {
            return valueOf(internalStatusCode.name());
        }

        final InternalStatusCode coreType() {
            return InternalStatusCode.valueOf(name());
        }

        public final String getDesc() {
            return this.desc;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.label;
        }
    }

    public TrustDefenderMobile() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.m_request_lock = reentrantReadWriteLock;
        this.m_request_lock_read = reentrantReadWriteLock.readLock();
        this.m_request_lock_write = reentrantReadWriteLock.writeLock();
        this.m_callback_lock = new ReentrantLock();
        this.m_profileNotify = null;
        this.m_profile_thread = null;
        this.m_active = false;
        this.m_cancel = new AtomicBoolean(false);
        this.m_savedOptions = 0;
        this.m_timeout_ms = 10000;
        this.m_options = 0;
        this.m_generate_session_id = false;
        this.m_manual_session_id = false;
        this.m_inited = new AtomicBoolean(false);
        this.m_init_latch = new CountDownLatch(1);
        this.m_TDLocationManager = new TDLocationManager();
        this.m_browser_info = new BrowserInfoGatherer();
        this.m_httpClient = null;
        this.m_context = null;
        this.m_timings = null;
    }

    private NetworkThread addNetworkRequest(Runnable runnable) {
        if (runnable == null || this.m_cancel.get()) {
            return null;
        }
        try {
            NetworkThread networkThread = new NetworkThread(runnable);
            if (runnable instanceof HttpRunner) {
                this.m_request_lock_write.lock();
                try {
                    this.m_requests.add(networkThread);
                    this.m_request_lock_write.unlock();
                } catch (Throwable th) {
                    this.m_request_lock_write.unlock();
                    throw th;
                }
            }
            networkThread.start();
            return networkThread;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    private void clearRequests() throws InterruptedException {
        try {
            this.m_request_lock_write.lockInterruptibly();
            this.m_requests.clear();
        } finally {
            this.m_request_lock_write.unlock();
        }
    }

    private HttpConfigRunner getConfigFromServer() {
        HttpConfigRunner httpConfigRunner = new HttpConfigRunner(this.m_httpClient, this.m_td.getConfigurationPath(), this.m_td.getConfigurationParams(), this.m_td.getConfigurationHeaders(), this);
        if (addNetworkRequest(httpConfigRunner) != null) {
            return httpConfigRunner;
        }
        return null;
    }

    private void interruptThread(Thread thread) {
        m_pool.execute(new Runnable(thread) { // from class: com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile.1InterruptRunnable
            final Thread t;

            {
                this.t = thread;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String unused = TrustDefenderMobile.TAG;
                this.t.getId();
                this.t.interrupt();
            }
        });
    }

    private void interruptThreads(boolean z) {
        if (!z) {
            try {
                this.m_request_lock_read.lock();
            } finally {
                if (!z) {
                    this.m_request_lock_read.unlock();
                }
            }
        }
        Iterator<NetworkThread> it = this.m_requests.iterator();
        while (it.hasNext()) {
            interruptThread(it.next());
        }
    }

    private void reset() {
        this.m_td.reset();
        this.m_TDLocationManager.unregister();
    }

    private boolean waitForInit() {
        if (!this.m_inited.get()) {
            return true;
        }
        boolean zAwait = false;
        try {
            zAwait = this.m_init_latch.await(this.m_timeout_ms, TimeUnit.MILLISECONDS);
            if (zAwait) {
                return zAwait;
            }
            LogInstrumentation.e(TAG, "Timed out waiting for init to complete");
            return zAwait;
        } catch (InterruptedException e) {
            LogInstrumentation.e(TAG, "Waiting for init to complete interrupted", e);
            return zAwait;
        }
    }

    private THMStatusCode waitForNetworkRequests(boolean z) throws InterruptedException {
        THMStatusCode tHMStatusCode = THMStatusCode.THM_NotYet;
        try {
            this.m_request_lock_read.lockInterruptibly();
            for (NetworkThread networkThread : this.m_requests) {
                if (this.m_cancel.get() || Thread.currentThread().isInterrupted()) {
                    tHMStatusCode = THMStatusCode.THM_Interrupted_Error;
                    break;
                }
                try {
                    networkThread.join(this.m_timeout_ms);
                    if (networkThread.getState() != Thread.State.TERMINATED) {
                        tHMStatusCode = THMStatusCode.THM_Connection_Error;
                        if (!z) {
                            interruptThreads(true);
                            break;
                        }
                        interruptThread(networkThread);
                    } else {
                        HttpRunner httpRunner = networkThread.getHttpRunner();
                        if (httpRunner == null) {
                            continue;
                        } else {
                            THMStatusCode statusCode = networkThread.getHttpRunner().getStatusCode();
                            THMStatusCode tHMStatusCode2 = THMStatusCode.THM_OK;
                            if (statusCode == tHMStatusCode2 && httpRunner.getHttpStatusCode() != 200) {
                                httpRunner.getHttpStatusCode();
                                tHMStatusCode = THMStatusCode.THM_Connection_Error;
                                if (!z) {
                                    interruptThreads(true);
                                    break;
                                }
                            } else if (statusCode != tHMStatusCode2) {
                                httpRunner.getStatusCode().getDesc();
                                if (z) {
                                    tHMStatusCode = statusCode;
                                } else {
                                    try {
                                        interruptThreads(true);
                                        tHMStatusCode = statusCode;
                                        break;
                                    } catch (InterruptedException unused) {
                                        tHMStatusCode = statusCode;
                                        if (tHMStatusCode == THMStatusCode.THM_NotYet) {
                                            tHMStatusCode = THMStatusCode.THM_Connection_Error;
                                        }
                                        interruptThreads(true);
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } catch (InterruptedException unused2) {
                }
            }
            TimingLogger timingLogger = this.m_timings;
            if (timingLogger != null) {
                timingLogger.addSplit("wait for network threads");
            }
            this.m_request_lock_read.unlock();
            return tHMStatusCode == THMStatusCode.THM_NotYet ? THMStatusCode.THM_OK : tHMStatusCode;
        } catch (Throwable th) {
            TimingLogger timingLogger2 = this.m_timings;
            if (timingLogger2 != null) {
                timingLogger2.addSplit("wait for network threads");
            }
            this.m_request_lock_read.unlock();
            throw th;
        }
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public synchronized void cancel() {
        try {
            if (!this.m_cancel.compareAndSet(false, true)) {
                LogInstrumentation.w(TAG, "Cancel already happened");
                return;
            }
            if (this.m_active) {
                interruptThreads(false);
                if (this.m_profile_thread != null) {
                    this.m_profile_thread.getId();
                    this.m_profile_thread.interrupt();
                }
                try {
                    this.m_request_lock_read.lock();
                    Iterator<NetworkThread> it = this.m_requests.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().join();
                        } catch (InterruptedException unused) {
                        }
                    }
                    this.m_request_lock_read.unlock();
                    Thread thread = this.m_profile_thread;
                    if (thread != null && thread.isAlive()) {
                        try {
                            this.m_profile_thread.join();
                        } catch (InterruptedException unused2) {
                        }
                    }
                } catch (Throwable th) {
                    this.m_request_lock_read.unlock();
                    throw th;
                }
            }
            try {
                this.m_request_lock_write.lock();
                this.m_requests.clear();
                this.m_request_lock_write.unlock();
            } catch (Throwable th2) {
                this.m_request_lock_write.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:241:0x0500  */
    /* JADX WARN: Code duplicated, block: B:270:0x0578  */
    /* JADX WARN: Code duplicated, block: B:298:0x05e5  */
    final void completeProfileRequest() throws Throwable {
        TrustDefenderMobile trustDefenderMobile = this;
        try {
            try {
                trustDefenderMobile.m_inited.get();
                TimingLogger timingLogger = trustDefenderMobile.m_timings;
                if (timingLogger != null) {
                    timingLogger.addSplit("after startup and thread split");
                }
                if (trustDefenderMobile.m_cancel.get() || Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                if (!trustDefenderMobile.m_inited.get()) {
                    trustDefenderMobile.init(trustDefenderMobile.m_context, (trustDefenderMobile.m_options & 38) != 0);
                }
                if (!trustDefenderMobile.waitForInit()) {
                    LogInstrumentation.e(TAG, "Timed out waiting for init thread, aborting");
                    trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Internal_Error.coreType());
                    if (trustDefenderMobile.m_cancel.get()) {
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Interrupted_Error.coreType());
                        Thread.interrupted();
                    }
                    try {
                        try {
                            trustDefenderMobile.m_callback_lock.lockInterruptibly();
                            ProfileNotifyBase profileNotifyBase = trustDefenderMobile.m_profileNotify;
                            if (profileNotifyBase != null) {
                                if (profileNotifyBase instanceof ProfileNotify) {
                                    ((ProfileNotify) profileNotifyBase).complete();
                                } else if (profileNotifyBase instanceof ProfileNotifyV2) {
                                    ((ProfileNotifyV2) profileNotifyBase).complete(THMStatusCode.exportedType(trustDefenderMobile.m_td.getStatus()));
                                }
                            }
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        } catch (InterruptedException e) {
                            LogInstrumentation.e(TAG, "profileNotify callback interrupted", e);
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                            }
                        }
                        trustDefenderMobile.m_active = false;
                        return;
                    } catch (Throwable th) {
                        if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                            trustDefenderMobile.m_callback_lock.unlock();
                        }
                        throw th;
                    }
                }
                BrowserInfoGatherer browserInfoGatherer = trustDefenderMobile.m_browser_info;
                Context context = trustDefenderMobile.m_context;
                int i = trustDefenderMobile.m_options;
                browserInfoGatherer.initJSExecutor(context, (i & 38) != 0, i);
                TimingLogger timingLogger2 = trustDefenderMobile.m_timings;
                if (timingLogger2 != null) {
                    timingLogger2.addSplit("initJSExecutor");
                }
                if (trustDefenderMobile.m_cancel.get() || Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                HttpConfigRunner httpConfigRunner = new HttpConfigRunner(trustDefenderMobile.m_httpClient, trustDefenderMobile.m_td.getConfigurationPath(), trustDefenderMobile.m_td.getConfigurationParams(), trustDefenderMobile.m_td.getConfigurationHeaders(), trustDefenderMobile);
                if (trustDefenderMobile.addNetworkRequest(httpConfigRunner) == null) {
                    httpConfigRunner = null;
                }
                TimingLogger timingLogger3 = trustDefenderMobile.m_timings;
                if (timingLogger3 != null) {
                    timingLogger3.addSplit("get Config");
                }
                if (httpConfigRunner == null) {
                    LogInstrumentation.e(TAG, "Failed to connect to server, aborting");
                    trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Internal_Error.coreType());
                    if (trustDefenderMobile.m_cancel.get()) {
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Interrupted_Error.coreType());
                        Thread.interrupted();
                    }
                    try {
                        try {
                            trustDefenderMobile.m_callback_lock.lockInterruptibly();
                            ProfileNotifyBase profileNotifyBase2 = trustDefenderMobile.m_profileNotify;
                            if (profileNotifyBase2 != null) {
                                if (profileNotifyBase2 instanceof ProfileNotify) {
                                    ((ProfileNotify) profileNotifyBase2).complete();
                                } else if (profileNotifyBase2 instanceof ProfileNotifyV2) {
                                    ((ProfileNotifyV2) profileNotifyBase2).complete(THMStatusCode.exportedType(trustDefenderMobile.m_td.getStatus()));
                                }
                            }
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        } catch (Throwable th2) {
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                            throw th2;
                        }
                    } catch (InterruptedException e2) {
                        LogInstrumentation.e(TAG, "profileNotify callback interrupted", e2);
                        if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                        }
                    }
                    trustDefenderMobile.m_active = false;
                    return;
                }
                if (trustDefenderMobile.m_cancel.get() || Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                boolean zShouldCallBrowserInfoHelper = trustDefenderMobile.m_browser_info.shouldCallBrowserInfoHelper();
                if (zShouldCallBrowserInfoHelper) {
                    trustDefenderMobile.m_browser_info.getBrowserInfoHelper();
                    TimingLogger timingLogger4 = trustDefenderMobile.m_timings;
                    if (timingLogger4 != null) {
                        timingLogger4.addSplit("get browser info");
                    }
                }
                trustDefenderMobile.m_td.gatherInfo();
                if (trustDefenderMobile.m_cancel.get() || Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                if (zShouldCallBrowserInfoHelper) {
                    trustDefenderMobile.m_browser_info.waitForBrowserInfoHelper();
                    trustDefenderMobile.m_td.setBrowserInfo(trustDefenderMobile.m_browser_info);
                }
                TimingLogger timingLogger5 = trustDefenderMobile.m_timings;
                if (timingLogger5 != null) {
                    timingLogger5.addSplit("wait for browser info");
                }
                if ((trustDefenderMobile.m_options & 1024) != 0) {
                    String str = trustDefenderMobile.m_td.getOrgID() + "-" + StringUtils.SHA1(trustDefenderMobile.m_td.getSessionID()) + "-mob";
                    if (str.length() >= 64) {
                        LogInstrumentation.w(TAG, "combined session id and org id too long for host name fragment");
                    } else {
                        trustDefenderMobile.addNetworkRequest(new DNSLookup(str + "." + (trustDefenderMobile.m_td.getFPServer().equals("qa2-h.online-metrix.net") ? "q" : "d") + ".aa.online-metrix.net"));
                    }
                    TimingLogger timingLogger6 = trustDefenderMobile.m_timings;
                    if (timingLogger6 != null) {
                        timingLogger6.addSplit("Started DNS request");
                    }
                }
                THMStatusCode tHMStatusCodeWaitForNetworkRequests = trustDefenderMobile.waitForNetworkRequests(false);
                TimingLogger timingLogger7 = trustDefenderMobile.m_timings;
                if (timingLogger7 != null) {
                    timingLogger7.addSplit("wait for config network request");
                }
                trustDefenderMobile.clearRequests();
                THMStatusCode tHMStatusCode = THMStatusCode.THM_OK;
                if (tHMStatusCodeWaitForNetworkRequests != tHMStatusCode) {
                    LogInstrumentation.e(TAG, "Failed to retrieve config, aborting: " + tHMStatusCodeWaitForNetworkRequests.toString());
                    trustDefenderMobile.m_td.setStatus(tHMStatusCodeWaitForNetworkRequests.coreType());
                    if (trustDefenderMobile.m_cancel.get()) {
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Interrupted_Error.coreType());
                        Thread.interrupted();
                    }
                    try {
                        try {
                            trustDefenderMobile.m_callback_lock.lockInterruptibly();
                            ProfileNotifyBase profileNotifyBase3 = trustDefenderMobile.m_profileNotify;
                            if (profileNotifyBase3 != null) {
                                if (profileNotifyBase3 instanceof ProfileNotify) {
                                    ((ProfileNotify) profileNotifyBase3).complete();
                                } else if (profileNotifyBase3 instanceof ProfileNotifyV2) {
                                    ((ProfileNotifyV2) profileNotifyBase3).complete(THMStatusCode.exportedType(trustDefenderMobile.m_td.getStatus()));
                                }
                            }
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        } catch (InterruptedException e3) {
                            LogInstrumentation.e(TAG, "profileNotify callback interrupted", e3);
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                            }
                        }
                        trustDefenderMobile.m_active = false;
                        return;
                    } catch (Throwable th3) {
                        if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                            trustDefenderMobile.m_callback_lock.unlock();
                        }
                        throw th3;
                    }
                }
                trustDefenderMobile.m_td.setConfig(httpConfigRunner.m_config);
                if (trustDefenderMobile.m_td.getConfig().options != trustDefenderMobile.m_savedOptions) {
                    int i2 = trustDefenderMobile.m_td.getConfig().options;
                    SharedPreferences.Editor editorEdit = trustDefenderMobile.m_context.getSharedPreferences(trustDefenderMobile.m_context.getPackageName() + "TDM", 0).edit();
                    editorEdit.putInt("options", trustDefenderMobile.m_td.getConfig().options);
                    editorEdit.apply();
                    TimingLogger timingLogger8 = trustDefenderMobile.m_timings;
                    if (timingLogger8 != null) {
                        timingLogger8.addSplit("Processed stored options");
                    }
                }
                trustDefenderMobile.m_td.setLocation(trustDefenderMobile.m_TDLocationManager.getLocation());
                HttpParameterMap riskBodyParameterMap = trustDefenderMobile.m_td.getRiskBodyParameterMap();
                Map<String, String> riskDataHeaders = trustDefenderMobile.m_td.getRiskDataHeaders();
                try {
                    trustDefenderMobile.addNetworkRequest(new HttpRunner(trustDefenderMobile.m_httpClient, HttpRunner.HttpRunnerType.POST_CONSUME, "https://" + trustDefenderMobile.m_td.getFPServer() + "/fp/clear.png", riskBodyParameterMap, riskDataHeaders, trustDefenderMobile));
                    if ((trustDefenderMobile.m_options & 64) != 0) {
                        trustDefenderMobile.addNetworkRequest(new PutXML(trustDefenderMobile.m_td.getFPServer(), trustDefenderMobile.m_td.getOrgID(), trustDefenderMobile.m_td.getSessionID(), trustDefenderMobile.m_td.getConfig().w, trustDefenderMobile.m_timeout_ms));
                    }
                    TimingLogger timingLogger9 = trustDefenderMobile.m_timings;
                    if (timingLogger9 != null) {
                        timingLogger9.addSplit("build network threads");
                    }
                    THMStatusCode tHMStatusCodeWaitForNetworkRequests2 = trustDefenderMobile.waitForNetworkRequests(true);
                    trustDefenderMobile.m_td.setStatus(tHMStatusCodeWaitForNetworkRequests2.coreType());
                    if (tHMStatusCodeWaitForNetworkRequests2 != tHMStatusCode) {
                        LogInstrumentation.w(TAG, "Received " + tHMStatusCodeWaitForNetworkRequests2.getDesc() + " error, profiling will be incomplete");
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_PartialProfile.coreType());
                    }
                    trustDefenderMobile.clearRequests();
                    TimingLogger timingLogger10 = trustDefenderMobile.m_timings;
                    if (timingLogger10 != null) {
                        timingLogger10.dumpToLog();
                    }
                    if (trustDefenderMobile.m_cancel.get()) {
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Interrupted_Error.coreType());
                        Thread.interrupted();
                    }
                    try {
                        try {
                            trustDefenderMobile.m_callback_lock.lockInterruptibly();
                            ProfileNotifyBase profileNotifyBase4 = trustDefenderMobile.m_profileNotify;
                            if (profileNotifyBase4 != null) {
                                if (profileNotifyBase4 instanceof ProfileNotify) {
                                    ((ProfileNotify) profileNotifyBase4).complete();
                                } else if (profileNotifyBase4 instanceof ProfileNotifyV2) {
                                    ((ProfileNotifyV2) profileNotifyBase4).complete(THMStatusCode.exportedType(trustDefenderMobile.m_td.getStatus()));
                                }
                            }
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        } catch (Throwable th4) {
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                            throw th4;
                        }
                    } catch (InterruptedException e4) {
                        LogInstrumentation.e(TAG, "profileNotify callback interrupted", e4);
                        if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                        }
                    }
                    trustDefenderMobile.m_active = false;
                } catch (InterruptedException unused) {
                    trustDefenderMobile = trustDefenderMobile;
                    trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Internal_Error.coreType());
                    if (trustDefenderMobile.m_cancel.get()) {
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Interrupted_Error.coreType());
                        Thread.interrupted();
                    }
                    try {
                        try {
                            trustDefenderMobile.m_callback_lock.lockInterruptibly();
                            ProfileNotifyBase profileNotifyBase5 = trustDefenderMobile.m_profileNotify;
                            if (profileNotifyBase5 != null) {
                                if (profileNotifyBase5 instanceof ProfileNotify) {
                                    ((ProfileNotify) profileNotifyBase5).complete();
                                } else if (profileNotifyBase5 instanceof ProfileNotifyV2) {
                                    ((ProfileNotifyV2) profileNotifyBase5).complete(THMStatusCode.exportedType(trustDefenderMobile.m_td.getStatus()));
                                }
                            }
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        } catch (InterruptedException e5) {
                            LogInstrumentation.e(TAG, "profileNotify callback interrupted", e5);
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        }
                        trustDefenderMobile.m_active = false;
                    } catch (Throwable th5) {
                        if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                            trustDefenderMobile.m_callback_lock.unlock();
                        }
                        throw th5;
                    }
                } catch (Exception unused2) {
                    trustDefenderMobile = trustDefenderMobile;
                    trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Internal_Error.coreType());
                    if (trustDefenderMobile.m_cancel.get()) {
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Interrupted_Error.coreType());
                        Thread.interrupted();
                    }
                    try {
                        try {
                            trustDefenderMobile.m_callback_lock.lockInterruptibly();
                            ProfileNotifyBase profileNotifyBase6 = trustDefenderMobile.m_profileNotify;
                            if (profileNotifyBase6 != null) {
                                if (profileNotifyBase6 instanceof ProfileNotify) {
                                    ((ProfileNotify) profileNotifyBase6).complete();
                                } else if (profileNotifyBase6 instanceof ProfileNotifyV2) {
                                    ((ProfileNotifyV2) profileNotifyBase6).complete(THMStatusCode.exportedType(trustDefenderMobile.m_td.getStatus()));
                                }
                            }
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        } catch (Throwable th6) {
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                            throw th6;
                        }
                    } catch (InterruptedException e6) {
                        LogInstrumentation.e(TAG, "profileNotify callback interrupted", e6);
                        if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                            trustDefenderMobile.m_callback_lock.unlock();
                        }
                    }
                    trustDefenderMobile.m_active = false;
                } catch (Throwable th7) {
                    th = th7;
                    trustDefenderMobile = trustDefenderMobile;
                    Throwable th8 = th;
                    if (trustDefenderMobile.m_cancel.get()) {
                        trustDefenderMobile.m_td.setStatus(THMStatusCode.THM_Interrupted_Error.coreType());
                        Thread.interrupted();
                    }
                    try {
                        try {
                            trustDefenderMobile.m_callback_lock.lockInterruptibly();
                            ProfileNotifyBase profileNotifyBase7 = trustDefenderMobile.m_profileNotify;
                            if (profileNotifyBase7 != null) {
                                if (profileNotifyBase7 instanceof ProfileNotify) {
                                    ((ProfileNotify) profileNotifyBase7).complete();
                                } else if (profileNotifyBase7 instanceof ProfileNotifyV2) {
                                    ((ProfileNotifyV2) profileNotifyBase7).complete(THMStatusCode.exportedType(trustDefenderMobile.m_td.getStatus()));
                                }
                            }
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                        } catch (Throwable th9) {
                            if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                                trustDefenderMobile.m_callback_lock.unlock();
                            }
                            throw th9;
                        }
                    } catch (InterruptedException e7) {
                        LogInstrumentation.e(TAG, "profileNotify callback interrupted", e7);
                        if (trustDefenderMobile.m_callback_lock.isHeldByCurrentThread()) {
                            trustDefenderMobile.m_callback_lock.unlock();
                        }
                    }
                    trustDefenderMobile.m_active = false;
                    throw th8;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (InterruptedException unused3) {
        } catch (Exception unused4) {
        }
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public THMStatusCode doProfileRequest(Context context, String str) {
        return doProfileRequest(context, str, (String) null, (String) null, THM_OPTION_ALL_ASYNC);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public String getApiKey() {
        return this.m_td.getApiKey();
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public String getSessionID() {
        return this.m_td.getSessionID();
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public THMStatusCode getStatus() {
        return THMStatusCode.exportedType(this.m_td.getStatus());
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public int getTimeout() {
        return this.m_timeout_ms / 1000;
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void init(Context context) {
        init(context, true);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void initWithoutWebView(Context context) {
        init(context, false);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void pauseLocationServices(boolean z) {
        if (z) {
            this.m_TDLocationManager.pause();
        } else {
            this.m_TDLocationManager.resume();
        }
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public boolean registerLocationServices(Context context) {
        return this.m_TDLocationManager.registerLocationServices(context, 900000L, 3600000L, 1);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void setApiKey(String str) {
        this.m_td.setApiKey(str);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void setCompletionNotifier(ProfileNotifyBase profileNotifyBase) throws InterruptedException {
        try {
            this.m_callback_lock.lockInterruptibly();
            this.m_profileNotify = profileNotifyBase;
        } finally {
            if (this.m_callback_lock.isHeldByCurrentThread()) {
                this.m_callback_lock.unlock();
            }
        }
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void setCustomAttributes(List<String> list) {
        this.m_td.setCustomAttributes(list);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void setLocation(Location location) {
        this.m_td.setLocation(location);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void setSessionID(String str) {
        if (this.m_td.getSessionID() != str) {
            this.m_td.setSessionID(str);
        }
        if (this.m_td.getSessionID() == null || this.m_td.getSessionID().isEmpty()) {
            this.m_manual_session_id = false;
        } else {
            this.m_generate_session_id = false;
            this.m_manual_session_id = true;
        }
    }

    final void setStatus(THMStatusCode tHMStatusCode) {
        this.m_td.setStatus(tHMStatusCode.coreType());
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void setTimeout(int i) {
        this.m_timeout_ms = i * 1000;
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public void tidyUp() {
        cancel();
        this.m_TDLocationManager.unregister();
        waitForInit();
        AndroidHttpClient androidHttpClient = this.m_httpClient;
        if (androidHttpClient != null) {
            if (androidHttpClient.getConnectionManager() != null) {
                m_pool.execute(new Runnable(this.m_httpClient) { // from class: com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile.1ShutdownRunnable
                    final AndroidHttpClient t;

                    {
                        this.t = androidHttpClient;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidHttpClient androidHttpClient2 = this.t;
                        if (androidHttpClient2 == null) {
                            return;
                        }
                        try {
                            androidHttpClient2.close();
                            this.t.getConnectionManager().shutdown();
                        } catch (RuntimeException e) {
                            LogInstrumentation.e(TrustDefenderMobile.TAG, "Swallowing", e);
                        }
                    }
                });
            }
            this.m_httpClient = null;
        }
        this.m_browser_info.waitForBrowserInfoHelper();
        SingletonWebView.clearWebView();
        this.m_inited.set(false);
        this.m_init_latch = new CountDownLatch(1);
    }

    private void init(Context context, boolean z) {
        if (this.m_inited.compareAndSet(false, true)) {
            new Thread(new CompleteProfile(this, null, context, z) { // from class: com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile.1
                final /* synthetic */ Context val$context;
                final /* synthetic */ boolean val$initWebView;

                {
                    this.val$context = context;
                    this.val$initWebView = z;
                }

                @Override // com.threatmetrix.TrustDefenderMobile.CompleteProfile, java.lang.Runnable
                public final void run() {
                    try {
                        String unused = TrustDefenderMobile.TAG;
                        TrustDefenderMobile.this.m_browser_info.initJSExecutor(this.val$context, this.val$initWebView, 0);
                        if (TrustDefenderMobile.this.m_timings != null) {
                            TrustDefenderMobile.this.m_timings.addSplit("init - initJSExecutor");
                        }
                        String browserStringFromJS = TrustDefenderMobile.this.m_browser_info.getBrowserStringFromJS();
                        if (TrustDefenderMobile.this.m_timings != null) {
                            TrustDefenderMobile.this.m_timings.addSplit("getUserAgent");
                        }
                        TrustDefenderMobile trustDefenderMobile = TrustDefenderMobile.this;
                        if (trustDefenderMobile.m_httpClient == null) {
                            trustDefenderMobile.m_httpClient = AndroidHttpClient.newInstance(browserStringFromJS, trustDefenderMobile.m_context);
                            HttpParams params = TrustDefenderMobile.this.m_httpClient.getParams();
                            HttpConnectionParams.setConnectionTimeout(params, TrustDefenderMobile.this.m_timeout_ms);
                            HttpConnectionParams.setSoTimeout(params, TrustDefenderMobile.this.m_timeout_ms);
                            Context context2 = this.val$context;
                            TrustDefenderMobile trustDefenderMobile2 = TrustDefenderMobile.this;
                            URLConnection.setSSLSocketFactory(context2, trustDefenderMobile2.m_httpClient, trustDefenderMobile2.m_timeout_ms);
                            HttpConnectionParams.setTcpNoDelay(params, true);
                            HttpConnectionParams.setStaleCheckingEnabled(params, false);
                        }
                        if (TrustDefenderMobile.this.m_timings != null) {
                            TrustDefenderMobile.this.m_timings.addSplit("create AndroidHttpClient");
                        }
                        NativeGatherer.INSTANCE.isAvailable();
                        StringUtils.MD5(null);
                    } finally {
                        if (TrustDefenderMobile.this.m_init_latch != null) {
                            TrustDefenderMobile.this.m_init_latch.countDown();
                        }
                    }
                }
            }).start();
        }
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public THMStatusCode doProfileRequest(Context context, String str, String str2) {
        return doProfileRequest(context, str, str2, (String) null, THM_OPTION_ALL_ASYNC);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public boolean registerLocationServices(Context context, long j, long j2, int i) {
        return this.m_TDLocationManager.registerLocationServices(context, j, j2, i);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public THMStatusCode doProfileRequest(Context context, String str, String str2, String str3, boolean z) {
        if (z) {
            return doProfileRequest(context, str, str2, str3, 3289);
        }
        return doProfileRequest(context, str, str2, str3, THM_OPTION_ALL_ASYNC);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public THMStatusCode doProfileRequest(Context context, String str, String str2, String str3) {
        return doProfileRequest(context, str, str2, str3, THM_OPTION_ALL_ASYNC);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public THMStatusCode doProfileRequest(Context context, String str, String str2, int i) {
        return doProfileRequest(context, str, str2, (String) null, i);
    }

    @Override // com.threatmetrix.TrustDefenderMobile.TrustDefenderMobileStandard
    public THMStatusCode doProfileRequest(Context context, String str, String str2, String str3, int i) {
        THMStatusCode tHMStatusCodeExportedType;
        if (context == null) {
            return THMStatusCode.THM_Internal_Error;
        }
        try {
            try {
                this.m_request_lock_write.lockInterruptibly();
                if (this.m_active) {
                    tHMStatusCodeExportedType = THMStatusCode.THM_NotYet;
                } else if (!this.m_td.setProfileOptions(i)) {
                    tHMStatusCodeExportedType = THMStatusCode.THM_Internal_Error;
                } else {
                    this.m_options = i;
                    this.m_td.reset();
                    this.m_TDLocationManager.unregister();
                    this.m_td.setCancelObject(this.m_cancel);
                    this.m_cancel.set(false);
                    this.m_td.setStatus(THMStatusCode.THM_NotYet.coreType());
                    if (this.m_requests.size() > 0) {
                        interruptThreads(true);
                    }
                    this.m_requests.clear();
                    if (!this.m_td.setFPServer(str2)) {
                        tHMStatusCodeExportedType = THMStatusCode.THM_ConfigurationError;
                    } else if (!this.m_td.setOrgID(str)) {
                        TimingLogger timingLogger = this.m_timings;
                        if (timingLogger != null) {
                            timingLogger.dumpToLog();
                        }
                        tHMStatusCodeExportedType = THMStatusCode.THM_InvalidOrgID;
                    } else {
                        this.m_active = true;
                        if (this.m_generate_session_id || this.m_td.getSessionID() == null) {
                            this.m_td.setSessionID(StringUtils.new_session_id());
                        }
                        if (this.m_manual_session_id && this.m_generate_session_id) {
                            LogInstrumentation.w(TAG, "Previous profile used manually specified session ID, but generated session ID used this time. This is likely a bug, make sure setSessionID() is called before every profile");
                        }
                        this.m_generate_session_id = true;
                        Context applicationContext = context.getApplicationContext();
                        this.m_context = applicationContext;
                        this.m_td.setContext(applicationContext);
                        String packageName = this.m_context.getPackageName();
                        this.m_td.setURLS(str3, packageName);
                        String str4 = packageName + "TDM";
                        this.m_savedOptions = 0;
                        try {
                            this.m_savedOptions = this.m_context.getSharedPreferences(str4, 0).getInt("options", 0);
                        } catch (ClassCastException unused) {
                        }
                        if (!this.m_cancel.get()) {
                            int i2 = this.m_savedOptions;
                            int i3 = (i2 & 768) | (this.m_options ^ (i2 & 38));
                            this.m_options = i3;
                            if ((i3 & 1) == 0) {
                                completeProfileRequest();
                                tHMStatusCodeExportedType = THMStatusCode.exportedType(this.m_td.getStatus());
                            } else {
                                Thread thread = new Thread(new CompleteProfile(this, null));
                                this.m_profile_thread = thread;
                                thread.start();
                                tHMStatusCodeExportedType = THMStatusCode.THM_OK;
                            }
                        } else {
                            throw new InterruptedException();
                        }
                    }
                }
            } catch (InterruptedException unused2) {
                Thread thread2 = this.m_profile_thread;
                if (thread2 != null) {
                    thread2.interrupt();
                }
                this.m_active = false;
                tHMStatusCodeExportedType = THMStatusCode.THM_Interrupted_Error;
            }
            this.m_request_lock_write.unlock();
            return tHMStatusCodeExportedType;
        } catch (Throwable th) {
            this.m_request_lock_write.unlock();
            throw th;
        }
    }
}
