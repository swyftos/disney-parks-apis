package p029k6;

import Z5.d;
import com.google.firebase.messaging.O;

/* JADX INFO: compiled from: MessagingClientEventExtension.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b {
    private static final b b = new a().a();
    private final p029k6.a a;

    /* JADX INFO: compiled from: MessagingClientEventExtension.java */
    public static final class a {
        private p029k6.a a = null;

        a() {
        }

        public b a() {
            return new b(this.a);
        }

        public a b(p029k6.a aVar) {
            this.a = aVar;
            return this;
        }
    }

    b(p029k6.a aVar) {
        this.a = aVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public p029k6.a a() {
        return this.a;
    }

    public byte[] c() {
        return O.a(this);
    }
}
