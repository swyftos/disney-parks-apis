package com.disney.wdpro.queueit;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class h {
    private m _queueITEngineListener;
    private j _queueITWaitingRoomProvider;
    private l _queueITWaitingRoomView;
    private o _queueTryPassResult;

    class a extends m {
        a() {
        }

        @Override // com.disney.wdpro.queueit.m
        protected void onError(com.disney.wdpro.queueit.a aVar, String str) {
            h.this._queueITEngineListener.onError(aVar, str);
        }

        @Override // com.disney.wdpro.queueit.m
        protected void onQueueActivityClosed() {
            h.this._queueITEngineListener.onQueueActivityClosed();
        }

        @Override // com.disney.wdpro.queueit.m
        protected void onQueueDisabled(e eVar) {
            h.this._queueITEngineListener.onQueueDisabled(eVar);
        }

        @Override // com.disney.wdpro.queueit.m
        protected void onQueueItUnavailable() {
            h.this._queueITEngineListener.onQueueItUnavailable();
        }

        @Override // com.disney.wdpro.queueit.m
        protected void onQueuePassed(n nVar) {
            h.this._queueITEngineListener.onQueuePassed(nVar);
        }

        @Override // com.disney.wdpro.queueit.m
        protected void onQueueUrlChanged(String str) {
            h.this._queueITEngineListener.onQueueUrlChanged(str);
        }

        @Override // com.disney.wdpro.queueit.m
        protected void onQueueViewWillOpen() {
            h.this._queueITEngineListener.onQueueViewWillOpen();
        }

        @Override // com.disney.wdpro.queueit.m
        public void onSessionRestart(h hVar) {
            h.this._queueITEngineListener.onSessionRestart(h.this);
        }

        @Override // com.disney.wdpro.queueit.m
        public void onUserExited() {
            h.this._queueITEngineListener.onUserExited();
        }

        @Override // com.disney.wdpro.queueit.m
        public void onWebViewClosed() {
            h.this._queueITEngineListener.onWebViewClosed();
        }
    }

    class b implements k {
        final /* synthetic */ m val$queueITQueueListener;
        final /* synthetic */ String val$webViewUserAgent;

        b(m mVar, String str) {
            this.val$queueITQueueListener = mVar;
            this.val$webViewUserAgent = str;
        }

        @Override // com.disney.wdpro.queueit.k
        public void a(String str, com.disney.wdpro.queueit.a aVar) {
            if (aVar == com.disney.wdpro.queueit.a.Queueit_NotAvailable) {
                h.this._queueITEngineListener.onQueueItUnavailable();
            } else {
                h.this._queueITEngineListener.onError(aVar, str);
            }
        }

        @Override // com.disney.wdpro.queueit.k
        public void b(o oVar) {
            if (oVar.c() == s.safetynet) {
                this.val$queueITQueueListener.onQueuePassed(new n(oVar.a()));
                return;
            }
            if (oVar.c() == s.disabled || oVar.c() == s.afterevent || oVar.c() == s.idle) {
                this.val$queueITQueueListener.onQueueDisabled(new e(oVar.a()));
            } else {
                h.this._queueTryPassResult = oVar;
                h.this._queueITWaitingRoomView.y(h.this._queueTryPassResult, this.val$webViewUserAgent);
            }
        }
    }

    public h(Activity activity, String str, String str2, String str3, String str4, m mVar, QueueItEngineOptions queueItEngineOptions) {
        queueItEngineOptions = queueItEngineOptions == null ? QueueItEngineOptions.a() : queueItEngineOptions;
        v.b(activity);
        this._queueITEngineListener = mVar;
        a aVar = new a();
        this._queueITWaitingRoomProvider = new j(activity, str, str2, str3, str4, new b(aVar, queueItEngineOptions.b()));
        this._queueITWaitingRoomView = new l(activity, aVar, queueItEngineOptions);
    }

    public void e(Context context) throws i {
        this._queueITWaitingRoomProvider.s();
    }
}
