package com.google.firebase.messaging;

import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import X4.InterfaceC0761e;
import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.google.firebase.messaging.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnhancedIntentService.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class AbstractServiceC1455h extends Service {
    private Binder binder;
    private int lastStartId;
    final ExecutorService executor = C1461n.d();
    private final Object lock = new Object();
    private int runningTasks = 0;

    /* JADX INFO: renamed from: com.google.firebase.messaging.h$a */
    /* JADX INFO: compiled from: EnhancedIntentService.java */
    class a implements l0.a {
        a() {
        }

        @Override // com.google.firebase.messaging.l0.a
        public AbstractC0766j<Void> a(Intent intent) {
            return AbstractServiceC1455h.this.processIntent(intent);
        }
    }

    public static /* synthetic */ void a(AbstractServiceC1455h abstractServiceC1455h, Intent intent, C0767k c0767k) {
        abstractServiceC1455h.getClass();
        try {
            abstractServiceC1455h.handleIntent(intent);
        } finally {
            c0767k.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishTask(Intent intent) {
        if (intent != null) {
            j0.c(intent);
        }
        synchronized (this.lock) {
            try {
                int i = this.runningTasks - 1;
                this.runningTasks = i;
                if (i == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC0766j<Void> processIntent(final Intent intent) {
        if (handleIntentOnMainThread(intent)) {
            return C0769m.f(null);
        }
        final C0767k c0767k = new C0767k();
        this.executor.execute(new Runnable() { // from class: com.google.firebase.messaging.g
            @Override // java.lang.Runnable
            public final void run() {
                AbstractServiceC1455h.a(this.a, intent, c0767k);
            }
        });
        return c0767k.a();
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
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.lock) {
            this.lastStartId = i2;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            finishTask(intent);
            return 2;
        }
        AbstractC0766j<Void> abstractC0766jProcessIntent = processIntent(startCommandIntent);
        if (abstractC0766jProcessIntent.q()) {
            finishTask(intent);
            return 2;
        }
        abstractC0766jProcessIntent.c(new androidx.profileinstaller.g(), new InterfaceC0761e() { // from class: com.google.firebase.messaging.f
            @Override // X4.InterfaceC0761e
            public final void a(AbstractC0766j abstractC0766j) {
                this.a.finishTask(intent);
            }
        });
        return 3;
    }

    boolean stopSelfResultHook(int i) {
        return stopSelfResult(i);
    }

    protected Intent getStartCommandIntent(Intent intent) {
        return intent;
    }
}
