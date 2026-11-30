package j7;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    void a(h6.c0 c0Var, int i, int i2);

    default void b(long j) {
    }

    void c(long j, int i, int i2, int i3, a aVar);

    void d(androidx.media3.common.a aVar);

    default void e(h6.c0 c0Var, int i) {
        a(c0Var, i, 0);
    }

    int f(e6.h hVar, int i, boolean z, int i2) throws IOException;

    default int g(e6.h hVar, int i, boolean z) throws IOException {
        return f(hVar, i, z, 0);
    }
}
