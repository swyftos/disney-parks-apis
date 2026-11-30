package h6;

import android.media.AudioDeviceInfo;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface f {

    public static final class b extends Exception {
        public b(String str) {
            super((String) t4.j.j(str));
        }
    }

    public static final class c {
        public final androidx.media3.common.a a;
        public final x5.c b;
        public final AudioDeviceInfo c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final int h;
        public final boolean i;
        public final int j;

        public static final class a {
            private final androidx.media3.common.a a;
            private AudioDeviceInfo c;
            private boolean d;
            private boolean e;
            private boolean f;
            private boolean i;
            private x5.c b = x5.c.i;
            private int g = 0;
            private int h = -1;
            private int j = -1;

            public a(androidx.media3.common.a aVar) {
                this.a = aVar;
            }

            public c k() {
                return new c(this);
            }

            public a l(x5.c cVar) {
                this.b = cVar;
                return this;
            }

            public a m(int i) {
                this.g = i;
                return this;
            }

            public a n(boolean z) {
                this.d = z;
                return this;
            }

            public a o(boolean z) {
                this.f = z;
                return this;
            }

            public a p(boolean z) {
                this.e = z;
                return this;
            }

            public a q(boolean z) {
                this.i = z;
                return this;
            }

            public a r(int i) {
                this.j = i;
                return this;
            }

            public a s(AudioDeviceInfo audioDeviceInfo) {
                this.c = audioDeviceInfo;
                return this;
            }

            public a t(int i) {
                this.h = i;
                return this;
            }
        }

        private c(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
        }
    }

    public static final class d {
        public static final d e = new a().e();
        public final boolean a;
        public final boolean b;
        public final boolean c;
        public final int d;

        public static final class a {
            private boolean a;
            private boolean b;
            private boolean c;
            private int d = 0;

            public d e() {
                if (this.a || !(this.b || this.c)) {
                    return new d(this);
                }
                throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            }

            public a f(int i) {
                this.d = i;
                return this;
            }

            public a g(boolean z) {
                this.a = z;
                return this;
            }

            public a h(boolean z) {
                this.b = z;
                return this;
            }

            public a i(boolean z) {
                this.c = z;
                return this;
            }
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
        }
    }

    public static final class e extends Exception {
        public e() {
        }

        public e(Throwable th2) {
            super(th2);
        }
    }

    /* JADX INFO: renamed from: h6.f$f, reason: collision with other inner class name */
    public interface InterfaceC0183f {
        void a();
    }

    public static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final boolean d;
        public final boolean e;
        public final int f;
        public final x5.c g;
        public final int h;
        public final int i;
        public final boolean j;
        public final boolean k;

        public static final class a {
            private int a;
            private int b;
            private int c;
            private boolean d;
            private boolean e;
            private int f;
            private x5.c g;
            private int h;
            private int i;
            private boolean j;
            private boolean k;

            public g l() {
                return new g(this);
            }

            public a m(x5.c cVar) {
                this.g = cVar;
                return this;
            }

            public a n(int i) {
                this.h = i;
                return this;
            }

            public a o(int i) {
                this.f = i;
                return this;
            }

            public a p(int i) {
                this.c = i;
                return this;
            }

            public a q(int i) {
                this.a = i;
                return this;
            }

            public a r(boolean z) {
                this.e = z;
                return this;
            }

            public a s(boolean z) {
                this.d = z;
                return this;
            }

            public a t(int i) {
                this.b = i;
                return this;
            }

            public a u(boolean z) {
                this.k = z;
                return this;
            }

            public a v(boolean z) {
                this.j = z;
                return this;
            }

            public a w(int i) {
                this.i = i;
                return this;
            }

            public a() {
                this.g = x5.c.i;
                this.h = 0;
                this.i = -1;
            }

            private a(g gVar) {
                this.a = gVar.a;
                this.b = gVar.b;
                this.c = gVar.c;
                this.d = gVar.d;
                this.e = gVar.e;
                this.f = gVar.f;
                this.g = gVar.g;
                this.h = gVar.h;
                this.i = gVar.i;
                this.j = gVar.j;
                this.k = gVar.k;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && g.class == obj.getClass()) {
                g gVar = (g) obj;
                if (this.a == gVar.a && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.e == gVar.e && this.f == gVar.f && this.h == gVar.h && this.i == gVar.i && this.j == gVar.j && this.k == gVar.k && this.g.equals(gVar.g)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
        }

        private g(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
        }
    }

    default void e(z5.i iVar) {
    }

    h6.e f(g gVar) throws e;

    g g(c cVar) throws b;

    d h(c cVar);

    void i(InterfaceC0183f interfaceC0183f);

    void release();
}
