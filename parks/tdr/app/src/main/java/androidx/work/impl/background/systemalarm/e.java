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
import p019d2.l;
import p024e2.i;
import p064m2.h;
import p064m2.k;
import p064m2.o;

/* JADX INFO: compiled from: SystemAlarmDispatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements p024e2.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f12997k = l.f("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f12998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p068n2.a f12999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f13000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p024e2.d f13001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f13002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f13003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f13004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final List<Intent> f13005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Intent f13006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f13007j;

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar;
            synchronized (e.this.f13005h) {
                e eVar2 = e.this;
                eVar2.f13006i = eVar2.f13005h.get(0);
            }
            Intent intent = e.this.f13006i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.f13006i.getIntExtra("KEY_START_ID", 0);
                l lVarC = l.c();
                String str = e.f12997k;
                lVarC.a(str, String.format("Processing command %s, %s", e.this.f13006i, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockB = k.b(e.this.f12998a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    l.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    wakeLockB.acquire();
                    e eVar3 = e.this;
                    eVar3.f13003f.o(eVar3.f13006i, intExtra, eVar3);
                    l.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    wakeLockB.release();
                    e eVar4 = e.this;
                    eVar4.k(new d(eVar4));
                } catch (Throwable th) {
                    try {
                        l lVarC2 = l.c();
                        String str2 = e.f12997k;
                        lVarC2.b(str2, "Unexpected error in onHandleIntent", th);
                        l.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    } finally {
                        l.c().a(e.f12997k, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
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
        private final e f13009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f13010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13011c;

        b(e eVar, Intent intent, int i5) {
            this.f13009a = eVar;
            this.f13010b = intent;
            this.f13011c = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13009a.a(this.f13010b, this.f13011c);
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    interface c {
        void b();
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f13012a;

        d(e eVar) {
            this.f13012a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13012a.c();
        }
    }

    e(Context context) {
        this(context, null, null);
    }

    private void b() {
        if (this.f13004g.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        b();
        synchronized (this.f13005h) {
            try {
                Iterator<Intent> it = this.f13005h.iterator();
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
        PowerManager.WakeLock wakeLockB = k.b(this.f12998a, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.f13002e.u().b(new a());
        } finally {
            wakeLockB.release();
        }
    }

    public boolean a(Intent intent, int i5) {
        l lVarC = l.c();
        String str = f12997k;
        lVarC.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i5)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            l.c().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i5);
        synchronized (this.f13005h) {
            try {
                boolean zIsEmpty = this.f13005h.isEmpty();
                this.f13005h.add(intent);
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
        String str = f12997k;
        lVarC.a(str, "Checking if commands are complete.", new Throwable[0]);
        b();
        synchronized (this.f13005h) {
            try {
                if (this.f13006i != null) {
                    l.c().a(str, String.format("Removing command %s", this.f13006i), new Throwable[0]);
                    if (!this.f13005h.remove(0).equals(this.f13006i)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f13006i = null;
                }
                h hVarC = this.f12999b.c();
                if (!this.f13003f.n() && this.f13005h.isEmpty() && !hVarC.a()) {
                    l.c().a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f13007j;
                    if (cVar != null) {
                        cVar.b();
                    }
                } else if (!this.f13005h.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    p024e2.d d() {
        return this.f13001d;
    }

    @Override // p024e2.b
    public void e(String str, boolean z4) {
        k(new b(this, androidx.work.impl.background.systemalarm.b.c(this.f12998a, str, z4), 0));
    }

    p068n2.a f() {
        return this.f12999b;
    }

    i g() {
        return this.f13002e;
    }

    o h() {
        return this.f13000c;
    }

    void j() {
        l.c().a(f12997k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f13001d.i(this);
        this.f13000c.a();
        this.f13007j = null;
    }

    void k(Runnable runnable) {
        this.f13004g.post(runnable);
    }

    void m(c cVar) {
        if (this.f13007j != null) {
            l.c().b(f12997k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f13007j = cVar;
        }
    }

    e(Context context, p024e2.d dVar, i iVar) {
        Context applicationContext = context.getApplicationContext();
        this.f12998a = applicationContext;
        this.f13003f = new androidx.work.impl.background.systemalarm.b(applicationContext);
        this.f13000c = new o();
        iVar = iVar == null ? i.p(context) : iVar;
        this.f13002e = iVar;
        dVar = dVar == null ? iVar.r() : dVar;
        this.f13001d = dVar;
        this.f12999b = iVar.u();
        dVar.c(this);
        this.f13005h = new ArrayList();
        this.f13006i = null;
        this.f13004g = new Handler(Looper.getMainLooper());
    }
}
