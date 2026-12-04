package J6;

import com.google.android.gms.common.internal.C0818l;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b {
    private final int a;
    private final boolean b;
    private final Executor c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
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
        return this.a == bVar.a && this.b == bVar.b && C0818l.a(this.c, bVar.c) && C0818l.a(null, null);
    }

    public int hashCode() {
        return C0818l.b(Integer.valueOf(this.a), Boolean.valueOf(this.b), this.c, null);
    }
}
