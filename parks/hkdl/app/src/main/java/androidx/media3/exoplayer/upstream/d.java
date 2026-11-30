package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import c6.d0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface d {

    public interface a {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.d$a$a, reason: collision with other inner class name */
        public static final class C0023a {
            private final CopyOnWriteArrayList<C0024a> a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.d$a$a$a, reason: collision with other inner class name */
            static final class C0024a {
                private final Handler a;
                private final a b;
                private boolean c;

                public C0024a(Handler handler, a aVar) {
                    this.a = handler;
                    this.b = aVar;
                }

                public void d() {
                    this.c = true;
                }
            }

            public void b(Handler handler, a aVar) {
                com.google.common.base.p.s(handler);
                com.google.common.base.p.s(aVar);
                d(aVar);
                this.a.add(new C0024a(handler, aVar));
            }

            public void c(int i, long j, long j2) {
                final int i2;
                final long j3;
                final long j4;
                for (final C0024a c0024a : this.a) {
                    if (c0024a.c) {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                    } else {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                        c0024a.a.post(new Runnable() { // from class: androidx.media3.exoplayer.upstream.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0024a.b.m(i2, j3, j4);
                            }
                        });
                    }
                    i = i2;
                    j = j3;
                    j2 = j4;
                }
            }

            public void d(a aVar) {
                for (C0024a c0024a : this.a) {
                    if (c0024a.b == aVar) {
                        c0024a.d();
                        this.a.remove(c0024a);
                    }
                }
            }
        }

        void m(int i, long j, long j2);
    }

    void a(a aVar);

    long b();

    default long f() {
        return -9223372036854775807L;
    }

    void g(Handler handler, a aVar);

    d0 h();
}
