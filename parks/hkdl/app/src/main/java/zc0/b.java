package zc0;

import com.google.firebase.messaging.o0;
import oc0.d;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b {
    private static final b b = new a().a();
    private final zc0.a a;

    public static final class a {
        private zc0.a a = null;

        a() {
        }

        public b a() {
            return new b(this.a);
        }

        public a b(zc0.a aVar) {
            this.a = aVar;
            return this;
        }
    }

    b(zc0.a aVar) {
        this.a = aVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public zc0.a a() {
        return this.a;
    }

    public byte[] c() {
        return o0.a(this);
    }
}
