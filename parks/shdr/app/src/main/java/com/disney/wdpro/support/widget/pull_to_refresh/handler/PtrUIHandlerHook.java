package com.disney.wdpro.support.widget.pull_to_refresh.handler;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public abstract class PtrUIHandlerHook implements Runnable {
    private static final byte STATUS_IN_HOOK = 1;
    private static final byte STATUS_PREPARE = 0;
    private static final byte STATUS_RESUMED = 2;
    private Runnable resumeAction;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private byte status = 0;

    public void reset() {
        this.status = (byte) 0;
    }

    public void resume() {
        Runnable runnable = this.resumeAction;
        if (runnable != null) {
            runnable.run();
        }
        this.status = (byte) 2;
    }

    public void setResumeAction(Runnable runnable) {
        this.resumeAction = runnable;
    }

    public void takeOver() {
        takeOver(null);
    }

    public void takeOver(Runnable runnable) {
        if (runnable != null) {
            this.resumeAction = runnable;
        }
        byte b = this.status;
        if (b == 0) {
            this.status = (byte) 1;
            run();
        } else {
            if (b != 2) {
                return;
            }
            resume();
        }
    }
}
