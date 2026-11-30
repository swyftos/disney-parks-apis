package gd0;

import com.google.firebase.messaging.o0;
import vc0.d;

/* JADX INFO: loaded from: classes35.dex */
public final class b {
    private static final b b = new a().a();
    private final gd0.a a;

    public static final class a {
        private gd0.a a = null;

        a() {
        }

        public b a() {
            return new b(this.a);
        }

        public a b(gd0.a aVar) {
            this.a = aVar;
            return this;
        }
    }

    b(gd0.a aVar) {
        this.a = aVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public gd0.a a() {
        return this.a;
    }

    public byte[] c() {
        return o0.a(this);
    }
}
