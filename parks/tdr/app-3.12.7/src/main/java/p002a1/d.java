package p002a1;

import M0.C1466a;
import O0.o;
import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: BandwidthMeter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface d {

    /* JADX INFO: compiled from: BandwidthMeter.java */
    public interface a {

        /* JADX INFO: renamed from: a1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BandwidthMeter.java */
        public static final class C0170a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList<C0171a> f14372a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a1.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BandwidthMeter.java */
            static final class C0171a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f14373a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f14374b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f14375c;

                public C0171a(Handler handler, a aVar) {
                    this.f14373a = handler;
                    this.f14374b = aVar;
                }

                public void d() {
                    this.f14375c = true;
                }
            }

            public void b(Handler handler, a aVar) {
                C1466a.e(handler);
                C1466a.e(aVar);
                d(aVar);
                this.f14372a.add(new C0171a(handler, aVar));
            }

            public void c(int i10, long j10, long j11) {
                final int i11;
                final long j12;
                final long j13;
                for (final C0171a c0171a : this.f14372a) {
                    if (c0171a.f14375c) {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                        c0171a.f14373a.post(new Runnable() { // from class: a1.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0171a.f14374b.D(i11, j12, j13);
                            }
                        });
                    }
                    i10 = i11;
                    j10 = j12;
                    j11 = j13;
                }
            }

            public void d(a aVar) {
                for (C0171a c0171a : this.f14372a) {
                    if (c0171a.f14374b == aVar) {
                        c0171a.d();
                        this.f14372a.remove(c0171a);
                    }
                }
            }
        }

        void D(int i10, long j10, long j11);
    }

    void a(Handler handler, a aVar);

    o c();

    void d(a aVar);
}
