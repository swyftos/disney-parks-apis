package b8;

import com.google.common.collect.j0;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface s {

    public interface a {
        public static final a a = new C0060a();

        /* JADX INFO: renamed from: b8.s$a$a, reason: collision with other inner class name */
        class C0060a implements a {
            C0060a() {
            }

            @Override // b8.s.a
            public boolean a(androidx.media3.common.a aVar) {
                return false;
            }

            @Override // b8.s.a
            public int b(androidx.media3.common.a aVar) {
                return 1;
            }

            @Override // b8.s.a
            public s c(androidx.media3.common.a aVar) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        boolean a(androidx.media3.common.a aVar);

        int b(androidx.media3.common.a aVar);

        s c(androidx.media3.common.a aVar);
    }

    public static class b {
        private static final b c = new b(-9223372036854775807L, false);
        public final long a;
        public final boolean b;

        private b(long j, boolean z) {
            this.a = j;
            this.b = z;
        }

        public static b b() {
            return c;
        }

        public static b c(long j) {
            return new b(j, true);
        }
    }

    void a(byte[] bArr, int i, int i2, b bVar, z5.m<e> mVar);

    int b();

    default k c(byte[] bArr, int i, int i2) {
        final j0.a aVarM = j0.m();
        b bVar = b.c;
        Objects.requireNonNull(aVarM);
        a(bArr, i, i2, bVar, new z5.m() { // from class: b8.r
            public final void accept(Object obj) {
                aVarM.i((e) obj);
            }
        });
        return new g(aVarM.m());
    }

    default void reset() {
    }
}
