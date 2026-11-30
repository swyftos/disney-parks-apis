package com.disney.wdpro.support.widget.pull_to_refresh.handler;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class PtrUIHandlerHook implements Runnable {
    private static final byte STATUS_IN_HOOK = 1;
    private static final byte STATUS_PREPARE = 0;
    private static final byte STATUS_RESUMED = 2;
    private Runnable resumeAction;
    private byte status = STATUS_PREPARE;

    public void takeOver() {
        takeOver(null);
    }

    public void takeOver(Runnable resumeAction) {
        if (resumeAction != null) {
            this.resumeAction = resumeAction;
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

    public void reset() {
        this.status = STATUS_PREPARE;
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
}
