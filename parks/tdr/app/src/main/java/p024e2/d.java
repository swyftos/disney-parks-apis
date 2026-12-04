package p024e2;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import p019d2.l;
import p064m2.k;

/* JADX INFO: compiled from: Processor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements b, p054k2.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f17187l = l.f("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f17189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.a f17190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p068n2.a f17191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WorkDatabase f17192e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<e> f17195h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, j> f17194g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, j> f17193f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set<String> f17196i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<b> f17197j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f17188a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f17198k = new Object();

    /* JADX INFO: compiled from: Processor.java */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f17199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f<Boolean> f17201c;

        a(b bVar, String str, f<Boolean> fVar) {
            this.f17199a = bVar;
            this.f17200b = str;
            this.f17201c = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) this.f17201c.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f17199a.e(this.f17200b, zBooleanValue);
        }
    }

    public d(Context context, androidx.work.a aVar, p068n2.a aVar2, WorkDatabase workDatabase, List<e> list) {
        this.f17189b = context;
        this.f17190c = aVar;
        this.f17191d = aVar2;
        this.f17192e = workDatabase;
        this.f17195h = list;
    }

    private static boolean d(String str, j jVar) {
        if (jVar == null) {
            l.c().a(f17187l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        jVar.d();
        l.c().a(f17187l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    private void m() {
        synchronized (this.f17198k) {
            try {
                if (this.f17193f.isEmpty()) {
                    try {
                        this.f17189b.startService(androidx.work.impl.foreground.a.d(this.f17189b));
                    } catch (Throwable th) {
                        l.c().b(f17187l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f17188a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f17188a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p054k2.a
    public void a(String str, p019d2.f fVar) {
        synchronized (this.f17198k) {
            try {
                l.c().d(f17187l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                j jVarRemove = this.f17194g.remove(str);
                if (jVarRemove != null) {
                    if (this.f17188a == null) {
                        PowerManager.WakeLock wakeLockB = k.b(this.f17189b, "ProcessorForegroundLck");
                        this.f17188a = wakeLockB;
                        wakeLockB.acquire();
                    }
                    this.f17193f.put(str, jVarRemove);
                    androidx.core.content.a.j(this.f17189b, androidx.work.impl.foreground.a.c(this.f17189b, str, fVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p054k2.a
    public void b(String str) {
        synchronized (this.f17198k) {
            this.f17193f.remove(str);
            m();
        }
    }

    public void c(b bVar) {
        synchronized (this.f17198k) {
            this.f17197j.add(bVar);
        }
    }

    @Override // p024e2.b
    public void e(String str, boolean z4) {
        synchronized (this.f17198k) {
            try {
                this.f17194g.remove(str);
                l.c().a(f17187l, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z4)), new Throwable[0]);
                Iterator<b> it = this.f17197j.iterator();
                while (it.hasNext()) {
                    it.next().e(str, z4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(String str) {
        boolean zContains;
        synchronized (this.f17198k) {
            zContains = this.f17196i.contains(str);
        }
        return zContains;
    }

    public boolean g(String str) {
        boolean z4;
        synchronized (this.f17198k) {
            try {
                z4 = this.f17194g.containsKey(str) || this.f17193f.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    public boolean h(String str) {
        boolean zContainsKey;
        synchronized (this.f17198k) {
            zContainsKey = this.f17193f.containsKey(str);
        }
        return zContainsKey;
    }

    public void i(b bVar) {
        synchronized (this.f17198k) {
            this.f17197j.remove(bVar);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.f17198k) {
            try {
                if (g(str)) {
                    l.c().a(f17187l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                    return false;
                }
                j jVarA = new j.c(this.f17189b, this.f17190c, this.f17191d, this, this.f17192e, str).c(this.f17195h).b(aVar).a();
                f<Boolean> fVarB = jVarA.b();
                fVarB.b(new a(this, str, fVarB), this.f17191d.a());
                this.f17194g.put(str, jVarA);
                this.f17191d.c().execute(jVarA);
                l.c().a(f17187l, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(String str) {
        boolean zD;
        synchronized (this.f17198k) {
            try {
                l.c().a(f17187l, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f17196i.add(str);
                j jVarRemove = this.f17193f.remove(str);
                boolean z4 = jVarRemove != null;
                if (jVarRemove == null) {
                    jVarRemove = this.f17194g.remove(str);
                }
                zD = d(str, jVarRemove);
                if (z4) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zD;
    }

    public boolean n(String str) {
        boolean zD;
        synchronized (this.f17198k) {
            l.c().a(f17187l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zD = d(str, this.f17193f.remove(str));
        }
        return zD;
    }

    public boolean o(String str) {
        boolean zD;
        synchronized (this.f17198k) {
            l.c().a(f17187l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zD = d(str, this.f17194g.remove(str));
        }
        return zD;
    }
}
