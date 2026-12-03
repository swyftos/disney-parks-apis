package H5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AnalyticsDeferredProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d {
    private final p008d6.a<C5.a> a;
    private volatile J5.a b;
    private volatile K5.b c;
    private final List<K5.a> d;

    public d(p008d6.a<C5.a> aVar) {
        this(aVar, new K5.c(), new J5.f());
    }

    public static /* synthetic */ void a(d dVar, p008d6.b bVar) {
        dVar.getClass();
        I5.f.f().b("AnalyticsConnector now available.");
        C5.a aVar = (C5.a) bVar.get();
        J5.e eVar = new J5.e(aVar);
        e eVar2 = new e();
        if (g(aVar, eVar2) == null) {
            I5.f.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        I5.f.f().b("Registered Firebase Analytics listener.");
        J5.d dVar2 = new J5.d();
        J5.c cVar = new J5.c(eVar, 500, TimeUnit.MILLISECONDS);
        synchronized (dVar) {
            try {
                Iterator<K5.a> it = dVar.d.iterator();
                while (it.hasNext()) {
                    dVar2.a(it.next());
                }
                eVar2.d(dVar2);
                eVar2.e(cVar);
                dVar.c = dVar2;
                dVar.b = cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void c(d dVar, K5.a aVar) {
        synchronized (dVar) {
            try {
                if (dVar.c instanceof K5.c) {
                    dVar.d.add(aVar);
                }
                dVar.c.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        this.a.a(new p008d6.a.InterfaceC0079a() { // from class: H5.c
            @Override // p008d6.a.InterfaceC0079a
            public final void a(p008d6.b bVar) {
                d.a(this.a, bVar);
            }
        });
    }

    private static C5.a.InterfaceC0002a g(C5.a aVar, e eVar) {
        C5.a.InterfaceC0002a interfaceC0002aC = aVar.c("clx", eVar);
        if (interfaceC0002aC != null) {
            return interfaceC0002aC;
        }
        I5.f.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        C5.a.InterfaceC0002a interfaceC0002aC2 = aVar.c("crash", eVar);
        if (interfaceC0002aC2 != null) {
            I5.f.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return interfaceC0002aC2;
    }

    public J5.a d() {
        return new J5.a() { // from class: H5.b
            @Override // J5.a
            public final void a(String str, Bundle bundle) {
                this.a.b.a(str, bundle);
            }
        };
    }

    public K5.b e() {
        return new K5.b() { // from class: H5.a
            @Override // K5.b
            public final void a(K5.a aVar) {
                d.c(this.a, aVar);
            }
        };
    }

    public d(p008d6.a<C5.a> aVar, K5.b bVar, J5.a aVar2) {
        this.a = aVar;
        this.c = bVar;
        this.d = new ArrayList();
        this.b = aVar2;
        f();
    }
}
