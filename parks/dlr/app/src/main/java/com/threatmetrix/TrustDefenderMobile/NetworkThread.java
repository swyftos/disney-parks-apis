package com.threatmetrix.TrustDefenderMobile;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class NetworkThread extends Thread {
    private Runnable m_runnable;

    public NetworkThread(Runnable runnable) {
        this.m_runnable = runnable;
    }

    public final HttpRunner getHttpRunner() {
        Runnable runnable = this.m_runnable;
        if (runnable instanceof HttpRunner) {
            return (HttpRunner) runnable;
        }
        return null;
    }

    @Override // java.lang.Thread
    public final void interrupt() {
        Runnable runnable = this.m_runnable;
        if (runnable instanceof HttpRunner) {
            ((HttpRunner) runnable).abort();
        }
        super.interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.m_runnable.run();
    }
}
