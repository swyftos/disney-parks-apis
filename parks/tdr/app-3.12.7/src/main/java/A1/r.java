package A1;

import M0.InterfaceC1472g;
import java.util.Objects;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: SubtitleParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface r {

    /* JADX INFO: compiled from: SubtitleParser.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f81a = new C0000a();

        /* JADX INFO: renamed from: A1.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SubtitleParser.java */
        class C0000a implements a {
            C0000a() {
            }

            @Override // A1.r.a
            public boolean c(J0.r rVar) {
                return false;
            }

            @Override // A1.r.a
            public r d(J0.r rVar) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }

            @Override // A1.r.a
            public int e(J0.r rVar) {
                return 1;
            }
        }

        boolean c(J0.r rVar);

        r d(J0.r rVar);

        int e(J0.r rVar);
    }

    /* JADX INFO: compiled from: SubtitleParser.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f82c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f83a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f84b;

        private b(long j10, boolean z10) {
            this.f83a = j10;
            this.f84b = z10;
        }

        public static b b() {
            return f82c;
        }

        public static b c(long j10) {
            return new b(j10, true);
        }
    }

    default void c(byte[] bArr, b bVar, InterfaceC1472g<e> interfaceC1472g) {
        d(bArr, 0, bArr.length, bVar, interfaceC1472g);
    }

    void d(byte[] bArr, int i10, int i11, b bVar, InterfaceC1472g<e> interfaceC1472g);

    default k e(byte[] bArr, int i10, int i11) {
        final AbstractC5173t.a aVarS = AbstractC5173t.s();
        b bVar = b.f82c;
        Objects.requireNonNull(aVarS);
        d(bArr, i10, i11, bVar, new InterfaceC1472g() { // from class: A1.q
            @Override // M0.InterfaceC1472g
            public final void accept(Object obj) {
                aVarS.a((e) obj);
            }
        });
        return new g(aVarS.k());
    }

    int f();

    default void b() {
    }
}
