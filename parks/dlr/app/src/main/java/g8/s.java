package g8;

import com.google.common.collect.v0;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface s {

    public interface a {
        public static final a a = new C0209a();

        /* JADX INFO: renamed from: g8.s$a$a, reason: collision with other inner class name */
        class C0209a implements a {
            C0209a() {
            }

            @Override // g8.s.a
            public boolean a(androidx.media3.common.a aVar) {
                return false;
            }

            @Override // g8.s.a
            public int b(androidx.media3.common.a aVar) {
                return 1;
            }

            @Override // g8.s.a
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

    int a();

    void b(byte[] bArr, int i, int i2, b bVar, h6.k<e> kVar);

    default k c(byte[] bArr, int i, int i2) {
        final v0.a aVarM = v0.m();
        b bVar = b.c;
        Objects.requireNonNull(aVarM);
        b(bArr, i, i2, bVar, new h6.k() { // from class: g8.r
            @Override // h6.k
            public final void accept(Object obj) {
                aVarM.i((e) obj);
            }
        });
        return new g(aVarM.m());
    }

    default void reset() {
    }
}
