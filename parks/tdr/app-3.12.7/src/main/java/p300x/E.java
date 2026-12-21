package p300x;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p146l0.h;
import p261u.InterfaceC5137i;
import p261u.O;

/* JADX INFO: compiled from: CameraStateRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class E implements p274v.a.InterfaceC0529a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f59921a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f59922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p274v.a f59924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<InterfaceC5137i, a> f59925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f59926f;

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC5677z.a f59927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f59928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f59929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f59930d;

        a(InterfaceC5677z.a aVar, Executor executor, b bVar, c cVar) {
            this.f59927a = aVar;
            this.f59928b = executor;
            this.f59929c = bVar;
            this.f59930d = cVar;
        }

        InterfaceC5677z.a a() {
            return this.f59927a;
        }

        void b() {
            try {
                Executor executor = this.f59928b;
                final b bVar = this.f59929c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: x.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                O.d("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        void c() {
            try {
                Executor executor = this.f59928b;
                final c cVar = this.f59930d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: x.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                O.d("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        InterfaceC5677z.a d(InterfaceC5677z.a aVar) {
            InterfaceC5677z.a aVar2 = this.f59927a;
            this.f59927a = aVar;
            return aVar2;
        }
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface c {
        void a();
    }

    public E(p274v.a aVar, int i10) {
        Object obj = new Object();
        this.f59922b = obj;
        this.f59925e = new HashMap();
        this.f59923c = i10;
        synchronized (obj) {
            this.f59924d = aVar;
            this.f59926f = this.f59923c;
        }
    }

    private a b(String str) {
        for (InterfaceC5137i interfaceC5137i : this.f59925e.keySet()) {
            if (str.equals(((InterfaceC5676y) interfaceC5137i.b()).b())) {
                return this.f59925e.get(interfaceC5137i);
            }
        }
        return null;
    }

    private static boolean d(InterfaceC5677z.a aVar) {
        return aVar != null && aVar.b();
    }

    private void f() {
        if (O.f("CameraStateRegistry")) {
            this.f59921a.setLength(0);
            this.f59921a.append("Recalculating open cameras:\n");
            this.f59921a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f59921a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry<InterfaceC5137i, a> entry : this.f59925e.entrySet()) {
            if (O.f("CameraStateRegistry")) {
                this.f59921a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().a() != null ? entry.getValue().a().toString() : "UNKNOWN"));
            }
            if (d(entry.getValue().a())) {
                i10++;
            }
        }
        if (O.f("CameraStateRegistry")) {
            this.f59921a.append("-------------------------------------------------------------------\n");
            this.f59921a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f59923c)));
            O.a("CameraStateRegistry", this.f59921a.toString());
        }
        this.f59926f = Math.max(this.f59923c - i10, 0);
    }

    private static void h(InterfaceC5137i interfaceC5137i, InterfaceC5677z.a aVar) {
        if (V1.a.c()) {
            V1.a.d("CX:State[" + interfaceC5137i + "]", aVar.ordinal());
        }
    }

    private InterfaceC5677z.a k(InterfaceC5137i interfaceC5137i) {
        a aVarRemove = this.f59925e.remove(interfaceC5137i);
        if (aVarRemove == null) {
            return null;
        }
        f();
        return aVarRemove.a();
    }

    private InterfaceC5677z.a l(InterfaceC5137i interfaceC5137i, InterfaceC5677z.a aVar) {
        InterfaceC5677z.a aVarD = ((a) h.h(this.f59925e.get(interfaceC5137i), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(aVar);
        InterfaceC5677z.a aVar2 = InterfaceC5677z.a.OPENING;
        if (aVar == aVar2) {
            h.j(d(aVar) || aVarD == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarD != aVar) {
            h(interfaceC5137i, aVar);
            f();
        }
        return aVarD;
    }

    @Override // p274v.a.InterfaceC0529a
    public void a(int i10, int i11) {
        synchronized (this.f59922b) {
            boolean z10 = true;
            this.f59923c = i11 == 2 ? 2 : 1;
            boolean z11 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z10 = false;
            }
            if (z11 || z10) {
                f();
            }
        }
    }

    public boolean c() {
        synchronized (this.f59922b) {
            try {
                Iterator<Map.Entry<InterfaceC5137i, a>> it = this.f59925e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().a() == InterfaceC5677z.a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public void e(InterfaceC5137i interfaceC5137i, InterfaceC5677z.a aVar, boolean z10) {
        a aVarB;
        synchronized (this.f59922b) {
            try {
                int i10 = this.f59926f;
                if ((aVar == InterfaceC5677z.a.RELEASED ? k(interfaceC5137i) : l(interfaceC5137i, aVar)) == aVar) {
                    return;
                }
                HashMap map = null;
                if (this.f59924d.b() == 2 && aVar == InterfaceC5677z.a.CONFIGURED) {
                    String strA = this.f59924d.a(((InterfaceC5676y) interfaceC5137i.b()).b());
                    if (strA != null) {
                        aVarB = b(strA);
                    } else {
                        aVarB = null;
                    }
                } else {
                    aVarB = null;
                }
                if (i10 < 1 && this.f59926f > 0) {
                    map = new HashMap();
                    for (Map.Entry<InterfaceC5137i, a> entry : this.f59925e.entrySet()) {
                        if (entry.getValue().a() == InterfaceC5677z.a.PENDING_OPEN) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else if (aVar == InterfaceC5677z.a.PENDING_OPEN && this.f59926f > 0) {
                    map = new HashMap();
                    map.put(interfaceC5137i, this.f59925e.get(interfaceC5137i));
                }
                if (map != null && !z10) {
                    map.remove(interfaceC5137i);
                }
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).c();
                    }
                }
                if (aVarB != null) {
                    aVarB.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(InterfaceC5137i interfaceC5137i, Executor executor, b bVar, c cVar) {
        synchronized (this.f59922b) {
            h.j(!this.f59925e.containsKey(interfaceC5137i), "Camera is already registered: " + interfaceC5137i);
            this.f59925e.put(interfaceC5137i, new a(null, executor, bVar, cVar));
        }
    }

    public boolean i(InterfaceC5137i interfaceC5137i) {
        boolean z10;
        synchronized (this.f59922b) {
            try {
                a aVar = (a) h.h(this.f59925e.get(interfaceC5137i), "Camera must first be registered with registerCamera()");
                z10 = false;
                if (O.f("CameraStateRegistry")) {
                    this.f59921a.setLength(0);
                    this.f59921a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC5137i, Integer.valueOf(this.f59926f), Boolean.valueOf(d(aVar.a())), aVar.a()));
                }
                if (this.f59926f > 0 || d(aVar.a())) {
                    InterfaceC5677z.a aVar2 = InterfaceC5677z.a.OPENING;
                    aVar.d(aVar2);
                    h(interfaceC5137i, aVar2);
                    z10 = true;
                }
                if (O.f("CameraStateRegistry")) {
                    this.f59921a.append(String.format(Locale.US, " --> %s", z10 ? "SUCCESS" : "FAIL"));
                    O.a("CameraStateRegistry", this.f59921a.toString());
                }
                if (z10) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public boolean j(String str, String str2) {
        synchronized (this.f59922b) {
            try {
                boolean z10 = true;
                if (this.f59924d.b() != 2) {
                    return true;
                }
                a aVarB = b(str);
                InterfaceC5677z.a aVarA = aVarB != null ? aVarB.a() : null;
                a aVarB2 = str2 != null ? b(str2) : null;
                InterfaceC5677z.a aVarA2 = aVarB2 != null ? aVarB2.a() : null;
                InterfaceC5677z.a aVar = InterfaceC5677z.a.OPEN;
                boolean z11 = aVar.equals(aVarA) || InterfaceC5677z.a.CONFIGURED.equals(aVarA);
                boolean z12 = aVar.equals(aVarA2) || InterfaceC5677z.a.CONFIGURED.equals(aVarA2);
                if (!z11 || !z12) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
