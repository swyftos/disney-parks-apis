package com.snap.camerakit.internal;

import com.looksery.sdk.listener.MetricsListener;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ub6 implements MetricsListener {
    public final /* synthetic */ oj5 a;

    public ub6(oj5 oj5Var) {
        this.a = oj5Var;
    }

    public final void onNewLensMetrics(String str, MetricsListener.Stats stats) {
        vc0.j(str, "id");
        vc0.j(stats, "stats");
        fu0.a.a("EventListenerProfiler", "onNewLensMetrics = " + str + ", " + stats, new Object[0]);
        String string = str.toString();
        kw0 tb0Var = rn.l(string) ? sl0.a : new tb0(string);
        if (!(tb0Var instanceof tb0) || d04.a((gc0) ((bs3) this.a).get())) {
            return;
        }
        ((bs3) this.a).a(new q74((tb0) tb0Var, stats.getLensFrame(), stats.getLensFrameWarm(), stats.getLensFrameStartup(), stats.getLensGPUFrame(), stats.getLensGPUFrameWarm(), stats.getLensTrackingTime(), stats.getLensEngineTime(), stats.getLensScriptTime(), stats.getRatioSlowFrames(), stats.getLensLoadTime(), stats.getLensLoadTimeAndFiveFrames(), stats.getLensLoadTimeAndTwentyFrames(), stats.getLensUnloadTime(), stats.getLensFps(), stats.getLensFpsWarm(), stats.getLensFrameStdDev(), stats.getLensFrameStdDevWarm(), stats.getLensFirstFrame(), stats.getRecording(), stats.getFastDnnLibDNNInferenceTime(), stats.getFastDnnGPUInferenceTime(), stats.getFastDnnOtherAcceleratorInferenceTime()));
    }
}
