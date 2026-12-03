package p112x;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p062m0.h;
import p098u.InterfaceC1388i;
import p098u.O;

/* JADX INFO: compiled from: CameraStateRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class E implements p103v.a.InterfaceC0215a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f21126a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f21127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p103v.a f21129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<InterfaceC1388i, a> f21130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21131f;

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC1464z.a f21132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f21133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f21134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f21135d;

        a(InterfaceC1464z.a aVar, Executor executor, b bVar, c cVar) {
            this.f21132a = aVar;
            this.f21133b = executor;
            this.f21134c = bVar;
            this.f21135d = cVar;
        }

        InterfaceC1464z.a a() {
            return this.f21132a;
        }

        void b() {
            try {
                Executor executor = this.f21133b;
                final b bVar = this.f21134c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: x.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.a();
                    }
                });
            } catch (RejectedExecutionException e5) {
                O.d("CameraStateRegistry", "Unable to notify camera to configure.", e5);
            }
        }

        void c() {
            try {
                Executor executor = this.f21133b;
                final c cVar = this.f21135d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: x.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.a();
                    }
                });
            } catch (RejectedExecutionException e5) {
                O.d("CameraStateRegistry", "Unable to notify camera to open.", e5);
            }
        }

        InterfaceC1464z.a d(InterfaceC1464z.a aVar) {
            InterfaceC1464z.a aVar2 = this.f21132a;
            this.f21132a = aVar;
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

    public E(p103v.a aVar, int i5) {
        Object obj = new Object();
        this.f21127b = obj;
        this.f21130e = new HashMap();
        this.f21128c = i5;
        synchronized (obj) {
            this.f21129d = aVar;
            this.f21131f = this.f21128c;
        }
    }

    private a b(String str) {
        for (InterfaceC1388i interfaceC1388i : this.f21130e.keySet()) {
            if (str.equals(((InterfaceC1463y) interfaceC1388i.b()).b())) {
                return this.f21130e.get(interfaceC1388i);
            }
        }
        return null;
    }

    private static boolean d(InterfaceC1464z.a aVar) {
        return aVar != null && aVar.b();
    }

    private void f() {
        if (O.f("CameraStateRegistry")) {
            this.f21126a.setLength(0);
            this.f21126a.append("Recalculating open cameras:\n");
            this.f21126a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f21126a.append("-------------------------------------------------------------------\n");
        }
        int i5 = 0;
        for (Map.Entry<InterfaceC1388i, a> entry : this.f21130e.entrySet()) {
            if (O.f("CameraStateRegistry")) {
                this.f21126a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().a() != null ? entry.getValue().a().toString() : "UNKNOWN"));
            }
            if (d(entry.getValue().a())) {
                i5++;
            }
        }
        if (O.f("CameraStateRegistry")) {
            this.f21126a.append("-------------------------------------------------------------------\n");
            this.f21126a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i5), Integer.valueOf(this.f21128c)));
            O.a("CameraStateRegistry", this.f21126a.toString());
        }
        this.f21131f = Math.max(this.f21128c - i5, 0);
    }

    private static void h(InterfaceC1388i interfaceC1388i, InterfaceC1464z.a aVar) {
        if (W1.a.c()) {
            W1.a.d("CX:State[" + interfaceC1388i + "]", aVar.ordinal());
        }
    }

    private InterfaceC1464z.a k(InterfaceC1388i interfaceC1388i) {
        a aVarRemove = this.f21130e.remove(interfaceC1388i);
        if (aVarRemove == null) {
            return null;
        }
        f();
        return aVarRemove.a();
    }

    private InterfaceC1464z.a l(InterfaceC1388i interfaceC1388i, InterfaceC1464z.a aVar) {
        InterfaceC1464z.a aVarD = ((a) h.h(this.f21130e.get(interfaceC1388i), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(aVar);
        InterfaceC1464z.a aVar2 = InterfaceC1464z.a.OPENING;
        if (aVar == aVar2) {
            h.j(d(aVar) || aVarD == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarD != aVar) {
            h(interfaceC1388i, aVar);
            f();
        }
        return aVarD;
    }

    @Override // p103v.a.InterfaceC0215a
    public void a(int i5, int i6) {
        synchronized (this.f21127b) {
            boolean z4 = true;
            this.f21128c = i6 == 2 ? 2 : 1;
            boolean z5 = i5 != 2 && i6 == 2;
            if (i5 != 2 || i6 == 2) {
                z4 = false;
            }
            if (z5 || z4) {
                f();
            }
        }
    }

    public boolean c() {
        synchronized (this.f21127b) {
            try {
                Iterator<Map.Entry<InterfaceC1388i, a>> it = this.f21130e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().a() == InterfaceC1464z.a.CLOSING) {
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
    public void e(InterfaceC1388i interfaceC1388i, InterfaceC1464z.a aVar, boolean z4) {
        a aVarB;
        synchronized (this.f21127b) {
            try {
                int i5 = this.f21131f;
                if ((aVar == InterfaceC1464z.a.RELEASED ? k(interfaceC1388i) : l(interfaceC1388i, aVar)) == aVar) {
                    return;
                }
                HashMap map = null;
                if (this.f21129d.b() == 2 && aVar == InterfaceC1464z.a.CONFIGURED) {
                    String strA = this.f21129d.a(((InterfaceC1463y) interfaceC1388i.b()).b());
                    if (strA != null) {
                        aVarB = b(strA);
                    } else {
                        aVarB = null;
                    }
                } else {
                    aVarB = null;
                }
                if (i5 < 1 && this.f21131f > 0) {
                    map = new HashMap();
                    for (Map.Entry<InterfaceC1388i, a> entry : this.f21130e.entrySet()) {
                        if (entry.getValue().a() == InterfaceC1464z.a.PENDING_OPEN) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else if (aVar == InterfaceC1464z.a.PENDING_OPEN && this.f21131f > 0) {
                    map = new HashMap();
                    map.put(interfaceC1388i, this.f21130e.get(interfaceC1388i));
                }
                if (map != null && !z4) {
                    map.remove(interfaceC1388i);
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

    public void g(InterfaceC1388i interfaceC1388i, Executor executor, b bVar, c cVar) {
        synchronized (this.f21127b) {
            h.j(!this.f21130e.containsKey(interfaceC1388i), "Camera is already registered: " + interfaceC1388i);
            this.f21130e.put(interfaceC1388i, new a(null, executor, bVar, cVar));
        }
    }

    public boolean i(InterfaceC1388i interfaceC1388i) {
        boolean z4;
        synchronized (this.f21127b) {
            try {
                a aVar = (a) h.h(this.f21130e.get(interfaceC1388i), "Camera must first be registered with registerCamera()");
                z4 = false;
                if (O.f("CameraStateRegistry")) {
                    this.f21126a.setLength(0);
                    this.f21126a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC1388i, Integer.valueOf(this.f21131f), Boolean.valueOf(d(aVar.a())), aVar.a()));
                }
                if (this.f21131f > 0 || d(aVar.a())) {
                    InterfaceC1464z.a aVar2 = InterfaceC1464z.a.OPENING;
                    aVar.d(aVar2);
                    h(interfaceC1388i, aVar2);
                    z4 = true;
                }
                if (O.f("CameraStateRegistry")) {
                    this.f21126a.append(String.format(Locale.US, " --> %s", z4 ? "SUCCESS" : "FAIL"));
                    O.a("CameraStateRegistry", this.f21126a.toString());
                }
                if (z4) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    public boolean j(String str, String str2) {
        synchronized (this.f21127b) {
            try {
                boolean z4 = true;
                if (this.f21129d.b() != 2) {
                    return true;
                }
                a aVarB = b(str);
                InterfaceC1464z.a aVarA = aVarB != null ? aVarB.a() : null;
                a aVarB2 = str2 != null ? b(str2) : null;
                InterfaceC1464z.a aVarA2 = aVarB2 != null ? aVarB2.a() : null;
                InterfaceC1464z.a aVar = InterfaceC1464z.a.OPEN;
                boolean z5 = aVar.equals(aVarA) || InterfaceC1464z.a.CONFIGURED.equals(aVarA);
                boolean z6 = aVar.equals(aVarA2) || InterfaceC1464z.a.CONFIGURED.equals(aVarA2);
                if (!z5 || !z6) {
                    z4 = false;
                }
                return z4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
