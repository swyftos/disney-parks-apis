package I5;

import N5.C;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d implements I5.a {
    private static final g c = new b();
    private final p008d6.a<I5.a> a;
    private final AtomicReference<I5.a> b = new AtomicReference<>(null);

    /* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    private static final class b implements g {
        private b() {
        }

        @Override // I5.g
        public File a() {
            return null;
        }

        @Override // I5.g
        public File b() {
            return null;
        }

        @Override // I5.g
        public File c() {
            return null;
        }

        @Override // I5.g
        public File d() {
            return null;
        }

        @Override // I5.g
        public File e() {
            return null;
        }

        @Override // I5.g
        public File f() {
            return null;
        }
    }

    public d(p008d6.a<I5.a> aVar) {
        this.a = aVar;
        aVar.a(new p008d6.a.InterfaceC0079a() { // from class: I5.b
            @Override // p008d6.a.InterfaceC0079a
            public final void a(p008d6.b bVar) {
                d.f(this.a, bVar);
            }
        });
    }

    public static /* synthetic */ void f(d dVar, p008d6.b bVar) {
        dVar.getClass();
        f.f().b("Crashlytics native component now available.");
        dVar.b.set((I5.a) bVar.get());
    }

    @Override // I5.a
    public g a(String str) {
        I5.a aVar = this.b.get();
        return aVar == null ? c : aVar.a(str);
    }

    @Override // I5.a
    public boolean b() {
        I5.a aVar = this.b.get();
        return aVar != null && aVar.b();
    }

    @Override // I5.a
    public void c(final String str, final String str2, final long j, final C c2) {
        f.f().i("Deferring native open session: " + str);
        this.a.a(new p008d6.a.InterfaceC0079a() { // from class: I5.c
            @Override // p008d6.a.InterfaceC0079a
            public final void a(p008d6.b bVar) {
                ((a) bVar.get()).c(str, str2, j, c2);
            }
        });
    }

    @Override // I5.a
    public boolean d(String str) {
        I5.a aVar = this.b.get();
        return aVar != null && aVar.d(str);
    }
}
