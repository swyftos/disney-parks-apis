package kd0;

import com.google.android.gms.common.internal.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class b {
    private final int a;
    private final boolean b;
    private final Executor c;

    public static class a {
        private int a = 0;
        private boolean b;
        private Executor c;

        public b a() {
            return new b(this.a, this.b, this.c, null, null);
        }

        public a b(int i, int... iArr) {
            this.a = i;
            if (iArr != null) {
                for (int i2 : iArr) {
                    this.a = i2 | this.a;
                }
            }
            return this;
        }
    }

    /* synthetic */ b(int i, boolean z, Executor executor, d dVar, e eVar) {
        this.a = i;
        this.b = z;
        this.c = executor;
    }

    public final int a() {
        return this.a;
    }

    public final d b() {
        return null;
    }

    public final Executor c() {
        return this.c;
    }

    public final boolean d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && Objects.equal(this.c, bVar.c) && Objects.equal((Object) null, (Object) null);
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), this.c, null});
    }
}
