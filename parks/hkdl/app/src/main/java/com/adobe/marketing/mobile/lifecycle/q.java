package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.AdobeCallback;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class q {
    private a c;
    private AdobeCallback<Boolean> d;
    private final Object b = new Object();
    private final g a = new g("ADBLifecycleStateManager");

    enum a {
        START("start"),
        PAUSE("pause");

        private final String value;

        a(String str) {
            this.value = str;
        }
    }

    q() {
    }

    public static /* synthetic */ void a(q qVar, a aVar, AdobeCallback adobeCallback, Boolean bool) {
        synchronized (qVar.b) {
            qVar.c = aVar;
            qVar.a.c();
            adobeCallback.b(Boolean.TRUE);
            qVar.d = null;
        }
    }

    private void b() {
        AdobeCallback<Boolean> adobeCallback = this.d;
        if (adobeCallback != null) {
            adobeCallback.b(Boolean.FALSE);
            this.d = null;
        }
        this.a.c();
    }

    private void c(a aVar, AdobeCallback<Boolean> adobeCallback) {
        b();
        d(aVar, adobeCallback);
    }

    private void d(final a aVar, final AdobeCallback<Boolean> adobeCallback) {
        this.d = adobeCallback;
        this.a.e(500L, new AdobeCallback() { // from class: com.adobe.marketing.mobile.lifecycle.p
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                q.a(this.a, aVar, adobeCallback, (Boolean) obj);
            }
        });
    }

    void e(a aVar, AdobeCallback<Boolean> adobeCallback) {
        if (adobeCallback == null || aVar == null) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.a.d()) {
                    if (a.START.equals(aVar)) {
                        ed.t.e("Lifecycle", "LifecycleV2StateManager", "Consecutive pause-start state update detected, ignoring.", new Object[0]);
                        b();
                        adobeCallback.b(Boolean.FALSE);
                    } else if (a.PAUSE.equals(aVar)) {
                        ed.t.e("Lifecycle", "LifecycleV2StateManager", "New pause state update received while waiting, restarting the count.", new Object[0]);
                        c(aVar, adobeCallback);
                    }
                    return;
                }
                a aVar2 = this.c;
                if (aVar2 == aVar) {
                    ed.t.e("Lifecycle", "LifecycleV2StateManager", "Consecutive %s state update received, ignoring.", aVar2);
                    adobeCallback.b(Boolean.FALSE);
                    return;
                }
                if (a.PAUSE.equals(aVar)) {
                    ed.t.e("Lifecycle", "LifecycleV2StateManager", "New pause state update received, waiting for %s (ms) before updating.", 500);
                    d(aVar, adobeCallback);
                } else {
                    ed.t.e("Lifecycle", "LifecycleV2StateManager", "New start state update received.", new Object[0]);
                    this.c = aVar;
                    adobeCallback.b(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
