package com.newrelic.agent.android.instrumentation;

import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.util.NamedThreadFactory;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class InstrumentationDelegate {
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    protected static final Set<FeatureFlag> enabledFeatures = FeatureFlag.enabledFeatures;
    protected static ExecutorService executor = Executors.newSingleThreadExecutor(new NamedThreadFactory("instrumentationDelegateWorker"));
    protected static AnalyticsControllerImpl analyticsController = AnalyticsControllerImpl.getInstance();

    public static /* synthetic */ void a() {
    }

    public static Future<?> submit(Set<FeatureFlag> set, Runnable runnable) {
        Set<FeatureFlag> set2 = enabledFeatures;
        return (set2 == null || set2.isEmpty() || set2.containsAll(set)) ? executor.submit(runnable) : executor.submit(new Runnable() { // from class: com.newrelic.agent.android.instrumentation.a
            @Override // java.lang.Runnable
            public final void run() {
                InstrumentationDelegate.a();
            }
        });
    }
}
