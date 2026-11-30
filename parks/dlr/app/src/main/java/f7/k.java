package f7;

import b7.b0;
import b7.y;
import com.google.common.base.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public interface k {

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public boolean a(int i) {
            if (i == 1) {
                return this.a - this.b > 1;
            }
            return this.c - this.d > 1;
        }
    }

    public static final class b {
        public final int a;
        public final long b;

        public b(int i, long j) {
            s.d(j >= 0);
            this.a = i;
            this.b = j;
        }
    }

    public static final class c {
        public final y a;
        public final b0 b;
        public final IOException c;
        public final int d;

        public c(y yVar, b0 b0Var, IOException iOException, int i) {
            this.a = yVar;
            this.b = b0Var;
            this.c = iOException;
            this.d = i;
        }
    }

    b a(a aVar, c cVar);

    long b(c cVar);

    int getMinimumLoadableRetryCount(int i);

    default void onLoadTaskConcluded(long j) {
    }
}
