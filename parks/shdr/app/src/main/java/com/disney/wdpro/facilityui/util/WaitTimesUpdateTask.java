package com.disney.wdpro.facilityui.util;

import android.os.Handler;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.Date;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WaitTimesUpdateTask {
    private static final long INTERVAL = Time.minutes(1);
    private static final long RETRY_INTERVAL = Time.seconds(15);
    private final ACPUtils acpUtils;
    private final Bus bus;
    private final FacilityUIManager facilityManager;
    private Handler handler;
    private int retryCount;
    private final Runnable runnable;
    private boolean started;

    WaitTimesUpdateTask(Handler handler, FacilityUIManager facilityUIManager, Bus bus, ACPUtils aCPUtils) {
        this(facilityUIManager, bus, aCPUtils);
        this.handler = handler;
    }

    @Inject
    public WaitTimesUpdateTask(FacilityUIManager facilityUIManager, Bus bus, ACPUtils aCPUtils) {
        this.facilityManager = facilityUIManager;
        this.bus = bus;
        this.handler = new Handler();
        this.acpUtils = aCPUtils;
        this.runnable = updateTask();
    }

    @Subscribe
    public void onWaitTimesAndSchedules(WaitTimesEvent waitTimesEvent) {
        if (waitTimesEvent.isWaitTimesSuccess() || this.retryCount >= 3) {
            this.retryCount = 0;
            this.handler.removeCallbacks(this.runnable);
            this.handler.postDelayed(this.runnable, this.acpUtils.getWaitTimesSyncIntervalInMinutes() > 0 ? Time.minutes(this.acpUtils.getWaitTimesSyncIntervalInMinutes()) : INTERVAL);
        } else {
            this.handler.removeCallbacks(this.runnable);
            this.handler.postDelayed(this.runnable, RETRY_INTERVAL);
            this.retryCount++;
        }
    }

    public synchronized void startUpdates() {
        if (!this.started) {
            this.handler.post(this.runnable);
            this.bus.register(this);
            this.started = true;
        }
    }

    public synchronized void stopUpdates() {
        if (this.started) {
            this.handler.removeCallbacks(this.runnable);
            this.bus.unregister(this);
            this.started = false;
        }
    }

    Runnable updateTask() {
        return new Runnable() { // from class: com.disney.wdpro.facilityui.util.WaitTimesUpdateTask.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                new Date().toString();
                WaitTimesUpdateTask.this.facilityManager.lookupWaitTimes();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }
}
