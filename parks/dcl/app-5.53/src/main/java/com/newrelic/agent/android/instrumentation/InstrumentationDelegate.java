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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class InstrumentationDelegate {
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    protected static final Set<FeatureFlag> enabledFeatures = FeatureFlag.enabledFeatures;
    protected static ExecutorService executor = Executors.newSingleThreadExecutor(new NamedThreadFactory("instrumentationDelegateWorker"));
    protected static AnalyticsControllerImpl analyticsController = AnalyticsControllerImpl.getInstance();

    public static /* synthetic */ void $r8$lambda$F1z23hPm4iFA09kIlBfbwVdoPig() {
    }

    public static Future<?> submit(Set<FeatureFlag> set, Runnable runnable) {
        Set<FeatureFlag> set2 = enabledFeatures;
        if (set2 == null || set2.isEmpty() || set2.containsAll(set)) {
            return executor.submit(runnable);
        }
        return executor.submit(new Runnable() { // from class: com.newrelic.agent.android.instrumentation.InstrumentationDelegate$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InstrumentationDelegate.$r8$lambda$F1z23hPm4iFA09kIlBfbwVdoPig();
            }
        });
    }
}
