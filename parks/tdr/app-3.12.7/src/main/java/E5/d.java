package E5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AnalyticsDeferredProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p007a6.a<p332z5.a> f1849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile G5.a f1850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile H5.b f1851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<H5.a> f1852d;

    public d(p007a6.a<p332z5.a> aVar) {
        this(aVar, new H5.c(), new G5.f());
    }

    public static /* synthetic */ void a(d dVar, p007a6.b bVar) {
        dVar.getClass();
        F5.f.f().b("AnalyticsConnector now available.");
        p332z5.a aVar = (p332z5.a) bVar.get();
        G5.e eVar = new G5.e(aVar);
        e eVar2 = new e();
        if (g(aVar, eVar2) == null) {
            F5.f.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        F5.f.f().b("Registered Firebase Analytics listener.");
        G5.d dVar2 = new G5.d();
        G5.c cVar = new G5.c(eVar, 500, TimeUnit.MILLISECONDS);
        synchronized (dVar) {
            try {
                Iterator<H5.a> it = dVar.f1852d.iterator();
                while (it.hasNext()) {
                    dVar2.a(it.next());
                }
                eVar2.d(dVar2);
                eVar2.e(cVar);
                dVar.f1851c = dVar2;
                dVar.f1850b = cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void c(d dVar, H5.a aVar) {
        synchronized (dVar) {
            try {
                if (dVar.f1851c instanceof H5.c) {
                    dVar.f1852d.add(aVar);
                }
                dVar.f1851c.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        this.f1849a.a(new p007a6.a.InterfaceC0174a() { // from class: E5.c
            @Override // p007a6.a.InterfaceC0174a
            public final void a(p007a6.b bVar) {
                d.a(this.f1848a, bVar);
            }
        });
    }

    private static p332z5.a.InterfaceC0595a g(p332z5.a aVar, e eVar) {
        p332z5.a.InterfaceC0595a interfaceC0595aC = aVar.c("clx", eVar);
        if (interfaceC0595aC != null) {
            return interfaceC0595aC;
        }
        F5.f.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        p332z5.a.InterfaceC0595a interfaceC0595aC2 = aVar.c("crash", eVar);
        if (interfaceC0595aC2 != null) {
            F5.f.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return interfaceC0595aC2;
    }

    public G5.a d() {
        return new G5.a() { // from class: E5.b
            @Override // G5.a
            public final void a(String str, Bundle bundle) {
                this.f1847a.f1850b.a(str, bundle);
            }
        };
    }

    public H5.b e() {
        return new H5.b() { // from class: E5.a
            @Override // H5.b
            public final void a(H5.a aVar) {
                d.c(this.f1846a, aVar);
            }
        };
    }

    public d(p007a6.a<p332z5.a> aVar, H5.b bVar, G5.a aVar2) {
        this.f1849a = aVar;
        this.f1851c = bVar;
        this.f1852d = new ArrayList();
        this.f1850b = aVar2;
        f();
    }
}
