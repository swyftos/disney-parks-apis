package yb0;

import com.google.firebase.messaging.o0;
import nb0.d;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class b {
    private static final b b = new a().a();
    private final yb0.a a;

    public static final class a {
        private yb0.a a = null;

        a() {
        }

        public b a() {
            return new b(this.a);
        }

        public a b(yb0.a aVar) {
            this.a = aVar;
            return this;
        }
    }

    b(yb0.a aVar) {
        this.a = aVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public yb0.a a() {
        return this.a;
    }

    public byte[] c() {
        return o0.a(this);
    }
}
