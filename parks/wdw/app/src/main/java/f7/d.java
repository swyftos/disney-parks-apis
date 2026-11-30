package f7;

import android.os.Handler;
import com.google.common.base.s;
import j6.x;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes13.dex */
public interface d {

    public interface a {

        /* JADX INFO: renamed from: f7.d$a$a, reason: collision with other inner class name */
        public static final class C0199a {
            private final CopyOnWriteArrayList<C0200a> a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: f7.d$a$a$a, reason: collision with other inner class name */
            static final class C0200a {
                private final Handler a;
                private final a b;
                private boolean c;

                public C0200a(Handler handler, a aVar) {
                    this.a = handler;
                    this.b = aVar;
                }

                public void d() {
                    this.c = true;
                }
            }

            public void b(Handler handler, a aVar) {
                s.s(handler);
                s.s(aVar);
                d(aVar);
                this.a.add(new C0200a(handler, aVar));
            }

            public void c(int i, long j, long j2) {
                final int i2;
                final long j3;
                final long j4;
                for (final C0200a c0200a : this.a) {
                    if (c0200a.c) {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                    } else {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                        c0200a.a.post(new Runnable() { // from class: f7.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0200a.b.onBandwidthSample(i2, j3, j4);
                            }
                        });
                    }
                    i = i2;
                    j = j3;
                    j2 = j4;
                }
            }

            public void d(a aVar) {
                for (C0200a c0200a : this.a) {
                    if (c0200a.b == aVar) {
                        c0200a.d();
                        this.a.remove(c0200a);
                    }
                }
            }
        }

        void onBandwidthSample(int i, long j, long j2);
    }

    void b(Handler handler, a aVar);

    void e(a aVar);

    long getBitrateEstimate();

    default long getTimeToFirstByteEstimateUs() {
        return -9223372036854775807L;
    }

    x getTransferListener();
}
