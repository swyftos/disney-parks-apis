package e7;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface u0 {

    public static final class a {
        public final int a;
        public final byte[] b;
        public final int c;
        public final int d;

        public a(int i, byte[] bArr, int i2, int i3) {
            this.a = i;
            this.b = bArr;
            this.c = i2;
            this.d = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.c == aVar.c && this.d == aVar.d && Arrays.equals(this.b, aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
        }
    }

    default void a(z5.e0 e0Var, int i) {
        c(e0Var, i, 0);
    }

    void b(long j, int i, int i2, int i3, a aVar);

    void c(z5.e0 e0Var, int i, int i2);

    default int d(x5.h hVar, int i, boolean z) throws IOException {
        return f(hVar, i, z, 0);
    }

    default void e(long j) {
    }

    int f(x5.h hVar, int i, boolean z, int i2) throws IOException;

    void g(androidx.media3.common.a aVar);
}
