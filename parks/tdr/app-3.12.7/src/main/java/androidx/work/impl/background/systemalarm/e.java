package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p030c2.l;
import p043d2.i;
import p148l2.h;
import p148l2.k;
import p148l2.o;

/* JADX INFO: compiled from: SystemAlarmDispatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements p043d2.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f22349k = l.f("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f22350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p161m2.a f22351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f22352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p043d2.d f22353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f22354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f22355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f22356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final List<Intent> f22357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Intent f22358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f22359j;

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar;
            synchronized (e.this.f22357h) {
                e eVar2 = e.this;
                eVar2.f22358i = eVar2.f22357h.get(0);
            }
            Intent intent = e.this.f22358i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.f22358i.getIntExtra("KEY_START_ID", 0);
                l lVarC = l.c();
                String str = e.f22349k;
                lVarC.a(str, String.format("Processing command %s, %s", e.this.f22358i, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockB = k.b(e.this.f22350a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    l.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    wakeLockB.acquire();
                    e eVar3 = e.this;
                    eVar3.f22355f.o(eVar3.f22358i, intExtra, eVar3);
                    l.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    wakeLockB.release();
                    e eVar4 = e.this;
                    eVar4.k(new d(eVar4));
                } catch (Throwable th) {
                    try {
                        l lVarC2 = l.c();
                        String str2 = e.f22349k;
                        lVarC2.b(str2, "Unexpected error in onHandleIntent", th);
                        l.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    } finally {
                        l.c().a(e.f22349k, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                        wakeLockB.release();
                        eVar = e.this;
                        eVar.k(new d(eVar));
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f22361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f22362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22363c;

        b(e eVar, Intent intent, int i10) {
            this.f22361a = eVar;
            this.f22362b = intent;
            this.f22363c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f22361a.a(this.f22362b, this.f22363c);
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    interface c {
        void b();
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f22364a;

        d(e eVar) {
            this.f22364a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f22364a.c();
        }
    }

    e(Context context) {
        this(context, null, null);
    }

    private void b() {
        if (this.f22356g.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        b();
        synchronized (this.f22357h) {
            try {
                Iterator<Intent> it = this.f22357h.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        b();
        PowerManager.WakeLock wakeLockB = k.b(this.f22350a, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.f22354e.u().b(new a());
        } finally {
            wakeLockB.release();
        }
    }

    public boolean a(Intent intent, int i10) {
        l lVarC = l.c();
        String str = f22349k;
        lVarC.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i10)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            l.c().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f22357h) {
            try {
                boolean zIsEmpty = this.f22357h.isEmpty();
                this.f22357h.add(intent);
                if (zIsEmpty) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    void c() {
        l lVarC = l.c();
        String str = f22349k;
        lVarC.a(str, "Checking if commands are complete.", new Throwable[0]);
        b();
        synchronized (this.f22357h) {
            try {
                if (this.f22358i != null) {
                    l.c().a(str, String.format("Removing command %s", this.f22358i), new Throwable[0]);
                    if (!this.f22357h.remove(0).equals(this.f22358i)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f22358i = null;
                }
                h hVarC = this.f22351b.c();
                if (!this.f22355f.n() && this.f22357h.isEmpty() && !hVarC.a()) {
                    l.c().a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f22359j;
                    if (cVar != null) {
                        cVar.b();
                    }
                } else if (!this.f22357h.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    p043d2.d d() {
        return this.f22353d;
    }

    @Override // p043d2.b
    public void e(String str, boolean z10) {
        k(new b(this, androidx.work.impl.background.systemalarm.b.c(this.f22350a, str, z10), 0));
    }

    p161m2.a f() {
        return this.f22351b;
    }

    i g() {
        return this.f22354e;
    }

    o h() {
        return this.f22352c;
    }

    void j() {
        l.c().a(f22349k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f22353d.i(this);
        this.f22352c.a();
        this.f22359j = null;
    }

    void k(Runnable runnable) {
        this.f22356g.post(runnable);
    }

    void m(c cVar) {
        if (this.f22359j != null) {
            l.c().b(f22349k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f22359j = cVar;
        }
    }

    e(Context context, p043d2.d dVar, i iVar) {
        Context applicationContext = context.getApplicationContext();
        this.f22350a = applicationContext;
        this.f22355f = new androidx.work.impl.background.systemalarm.b(applicationContext);
        this.f22352c = new o();
        iVar = iVar == null ? i.p(context) : iVar;
        this.f22354e = iVar;
        dVar = dVar == null ? iVar.r() : dVar;
        this.f22353d = dVar;
        this.f22351b = iVar.u();
        dVar.c(this);
        this.f22357h = new ArrayList();
        this.f22358i = null;
        this.f22356g = new Handler(Looper.getMainLooper());
    }
}
