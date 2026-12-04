package B1;

import N0.InterfaceC0580g;
import java.util.Objects;

/* JADX INFO: compiled from: SubtitleParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface r {

    /* JADX INFO: compiled from: SubtitleParser.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f187a = new C0000a();

        /* JADX INFO: renamed from: B1.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubtitleParser.java */
        class C0000a implements a {
            C0000a() {
            }

            @Override // B1.r.a
            public boolean b(K0.r rVar) {
                return false;
            }

            @Override // B1.r.a
            public int c(K0.r rVar) {
                return 1;
            }

            @Override // B1.r.a
            public r d(K0.r rVar) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        boolean b(K0.r rVar);

        int c(K0.r rVar);

        r d(K0.r rVar);
    }

    /* JADX INFO: compiled from: SubtitleParser.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f188c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f190b;

        private b(long j5, boolean z4) {
            this.f189a = j5;
            this.f190b = z4;
        }

        public static b b() {
            return f188c;
        }

        public static b c(long j5) {
            return new b(j5, true);
        }
    }

    default void d(byte[] bArr, b bVar, InterfaceC0580g<e> interfaceC0580g) {
        f(bArr, 0, bArr.length, bVar, interfaceC0580g);
    }

    default k e(byte[] bArr, int i5, int i6) {
        final v5.t.a aVarS = v5.t.s();
        b bVar = b.f188c;
        Objects.requireNonNull(aVarS);
        f(bArr, i5, i6, bVar, new InterfaceC0580g() { // from class: B1.q
            @Override // N0.InterfaceC0580g
            public final void accept(Object obj) {
                aVarS.h((e) obj);
            }
        });
        return new g(aVarS.k());
    }

    void f(byte[] bArr, int i5, int i6, b bVar, InterfaceC0580g<e> interfaceC0580g);

    int g();

    default void c() {
    }
}
