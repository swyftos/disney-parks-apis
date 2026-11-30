package com.disney.wdpro.queueit;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class m {
    protected abstract void onError(a aVar, String str);

    protected abstract void onQueueActivityClosed();

    protected abstract void onQueueDisabled(e eVar);

    protected abstract void onQueueItUnavailable();

    protected abstract void onQueuePassed(n nVar);

    protected void onQueueUrlChanged(String str) {
    }

    protected abstract void onQueueViewWillOpen();

    protected void onSessionRestart(h hVar) {
    }

    protected void onUserExited() {
    }

    protected void onWebViewClosed() {
    }
}
