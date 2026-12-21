package F5;

import K5.C;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class d implements F5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f2004c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p007a6.a<F5.a> f2005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<F5.a> f2006b = new AtomicReference<>(null);

    /* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    private static final class b implements g {
        private b() {
        }

        @Override // F5.g
        public File a() {
            return null;
        }

        @Override // F5.g
        public File b() {
            return null;
        }

        @Override // F5.g
        public File c() {
            return null;
        }

        @Override // F5.g
        public File d() {
            return null;
        }

        @Override // F5.g
        public File e() {
            return null;
        }

        @Override // F5.g
        public File f() {
            return null;
        }
    }

    public d(p007a6.a<F5.a> aVar) {
        this.f2005a = aVar;
        aVar.a(new p007a6.a.InterfaceC0174a() { // from class: F5.b
            @Override // p007a6.a.InterfaceC0174a
            public final void a(p007a6.b bVar) {
                d.f(this.f1999a, bVar);
            }
        });
    }

    public static /* synthetic */ void f(d dVar, p007a6.b bVar) {
        dVar.getClass();
        f.f().b("Crashlytics native component now available.");
        dVar.f2006b.set((F5.a) bVar.get());
    }

    @Override // F5.a
    public g a(String str) {
        F5.a aVar = this.f2006b.get();
        return aVar == null ? f2004c : aVar.a(str);
    }

    @Override // F5.a
    public boolean b() {
        F5.a aVar = this.f2006b.get();
        return aVar != null && aVar.b();
    }

    @Override // F5.a
    public void c(final String str, final String str2, final long j10, final C c10) {
        f.f().i("Deferring native open session: " + str);
        this.f2005a.a(new p007a6.a.InterfaceC0174a() { // from class: F5.c
            @Override // p007a6.a.InterfaceC0174a
            public final void a(p007a6.b bVar) {
                ((a) bVar.get()).c(str, str2, j10, c10);
            }
        });
    }

    @Override // F5.a
    public boolean d(String str) {
        F5.a aVar = this.f2006b.get();
        return aVar != null && aVar.d(str);
    }
}
