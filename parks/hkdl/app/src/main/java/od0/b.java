package od0;

import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class b {
    private final int a;
    private final boolean b;
    private final boolean c;

    public static class a {
        private int a = 0;
        private boolean b;
        private boolean c;

        public b a() {
            return new b(this.a, this.b, this.c, null);
        }

        public a b(int i, int... iArr) {
            this.a = i;
            for (int i2 : iArr) {
                this.a = i2 | this.a;
            }
            return this;
        }
    }

    /* synthetic */ b(int i, boolean z, boolean z2, d dVar) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final int a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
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
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }
}
