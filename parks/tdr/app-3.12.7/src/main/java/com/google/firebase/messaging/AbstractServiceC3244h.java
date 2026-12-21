package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
import W4.InterfaceC1997e;
import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.google.firebase.messaging.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnhancedIntentService.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class AbstractServiceC3244h extends Service {
    private Binder binder;
    private int lastStartId;
    final ExecutorService executor = C3250n.d();
    private final Object lock = new Object();
    private int runningTasks = 0;

    /* JADX INFO: renamed from: com.google.firebase.messaging.h$a */
    /* JADX INFO: compiled from: EnhancedIntentService.java */
    class a implements l0.a {
        a() {
        }

        @Override // com.google.firebase.messaging.l0.a
        public AbstractC2002j<Void> a(Intent intent) {
            return AbstractServiceC3244h.this.processIntent(intent);
        }
    }

    public static /* synthetic */ void a(AbstractServiceC3244h abstractServiceC3244h, Intent intent, C2003k c2003k) {
        abstractServiceC3244h.getClass();
        try {
            abstractServiceC3244h.handleIntent(intent);
        } finally {
            c2003k.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishTask(Intent intent) {
        if (intent != null) {
            j0.c(intent);
        }
        synchronized (this.lock) {
            try {
                int i10 = this.runningTasks - 1;
                this.runningTasks = i10;
                if (i10 == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2002j<Void> processIntent(final Intent intent) {
        if (handleIntentOnMainThread(intent)) {
            return C2005m.f(null);
        }
        final C2003k c2003k = new C2003k();
        this.executor.execute(new Runnable() { // from class: com.google.firebase.messaging.g
            @Override // java.lang.Runnable
            public final void run() {
                AbstractServiceC3244h.a(this.f32054a, intent, c2003k);
            }
        });
        return c2003k.a();
    }

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.binder == null) {
                this.binder = new l0(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.binder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i10, int i11) {
        synchronized (this.lock) {
            this.lastStartId = i11;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            finishTask(intent);
            return 2;
        }
        AbstractC2002j<Void> abstractC2002jProcessIntent = processIntent(startCommandIntent);
        if (abstractC2002jProcessIntent.q()) {
            finishTask(intent);
            return 2;
        }
        abstractC2002jProcessIntent.c(new androidx.profileinstaller.g(), new InterfaceC1997e() { // from class: com.google.firebase.messaging.f
            @Override // W4.InterfaceC1997e
            public final void a(AbstractC2002j abstractC2002j) {
                this.f32047a.finishTask(intent);
            }
        });
        return 3;
    }

    boolean stopSelfResultHook(int i10) {
        return stopSelfResult(i10);
    }

    protected Intent getStartCommandIntent(Intent intent) {
        return intent;
    }
}
