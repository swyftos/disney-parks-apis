package p043d2;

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
import p030c2.l;
import p148l2.k;

/* JADX INFO: compiled from: Processor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements b, p121j2.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f32694l = l.f("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f32696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.a f32697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p161m2.a f32698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WorkDatabase f32699e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<e> f32702h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, j> f32701g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, j> f32700f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set<String> f32703i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<b> f32704j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f32695a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f32705k = new Object();

    /* JADX INFO: compiled from: Processor.java */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f32706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f32707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f<Boolean> f32708c;

        a(b bVar, String str, f<Boolean> fVar) {
            this.f32706a = bVar;
            this.f32707b = str;
            this.f32708c = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.f32708c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f32706a.e(this.f32707b, zBooleanValue);
        }
    }

    public d(Context context, androidx.work.a aVar, p161m2.a aVar2, WorkDatabase workDatabase, List<e> list) {
        this.f32696b = context;
        this.f32697c = aVar;
        this.f32698d = aVar2;
        this.f32699e = workDatabase;
        this.f32702h = list;
    }

    private static boolean d(String str, j jVar) {
        if (jVar == null) {
            l.c().a(f32694l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        jVar.d();
        l.c().a(f32694l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    private void m() {
        synchronized (this.f32705k) {
            try {
                if (this.f32700f.isEmpty()) {
                    try {
                        this.f32696b.startService(androidx.work.impl.foreground.a.d(this.f32696b));
                    } catch (Throwable th) {
                        l.c().b(f32694l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f32695a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f32695a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p121j2.a
    public void a(String str) {
        synchronized (this.f32705k) {
            this.f32700f.remove(str);
            m();
        }
    }

    @Override // p121j2.a
    public void b(String str, p030c2.f fVar) {
        synchronized (this.f32705k) {
            try {
                l.c().d(f32694l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                j jVarRemove = this.f32701g.remove(str);
                if (jVarRemove != null) {
                    if (this.f32695a == null) {
                        PowerManager.WakeLock wakeLockB = k.b(this.f32696b, "ProcessorForegroundLck");
                        this.f32695a = wakeLockB;
                        wakeLockB.acquire();
                    }
                    this.f32700f.put(str, jVarRemove);
                    androidx.core.content.a.j(this.f32696b, androidx.work.impl.foreground.a.c(this.f32696b, str, fVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(b bVar) {
        synchronized (this.f32705k) {
            this.f32704j.add(bVar);
        }
    }

    @Override // p043d2.b
    public void e(String str, boolean z10) {
        synchronized (this.f32705k) {
            try {
                this.f32701g.remove(str);
                l.c().a(f32694l, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z10)), new Throwable[0]);
                Iterator<b> it = this.f32704j.iterator();
                while (it.hasNext()) {
                    it.next().e(str, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(String str) {
        boolean zContains;
        synchronized (this.f32705k) {
            zContains = this.f32703i.contains(str);
        }
        return zContains;
    }

    public boolean g(String str) {
        boolean z10;
        synchronized (this.f32705k) {
            try {
                z10 = this.f32701g.containsKey(str) || this.f32700f.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public boolean h(String str) {
        boolean zContainsKey;
        synchronized (this.f32705k) {
            zContainsKey = this.f32700f.containsKey(str);
        }
        return zContainsKey;
    }

    public void i(b bVar) {
        synchronized (this.f32705k) {
            this.f32704j.remove(bVar);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.f32705k) {
            try {
                if (g(str)) {
                    l.c().a(f32694l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                    return false;
                }
                j jVarA = new j.c(this.f32696b, this.f32697c, this.f32698d, this, this.f32699e, str).c(this.f32702h).b(aVar).a();
                f<Boolean> fVarB = jVarA.b();
                fVarB.i(new a(this, str, fVarB), this.f32698d.a());
                this.f32701g.put(str, jVarA);
                this.f32698d.c().execute(jVarA);
                l.c().a(f32694l, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(String str) {
        boolean zD;
        synchronized (this.f32705k) {
            try {
                l.c().a(f32694l, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f32703i.add(str);
                j jVarRemove = this.f32700f.remove(str);
                boolean z10 = jVarRemove != null;
                if (jVarRemove == null) {
                    jVarRemove = this.f32701g.remove(str);
                }
                zD = d(str, jVarRemove);
                if (z10) {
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
        synchronized (this.f32705k) {
            l.c().a(f32694l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zD = d(str, this.f32700f.remove(str));
        }
        return zD;
    }

    public boolean o(String str) {
        boolean zD;
        synchronized (this.f32705k) {
            l.c().a(f32694l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zD = d(str, this.f32701g.remove(str));
        }
        return zD;
    }
}
