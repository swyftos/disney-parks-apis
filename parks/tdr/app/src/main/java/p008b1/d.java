package p008b1;

import N0.C0574a;
import P0.o;
import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: BandwidthMeter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface d {

    /* JADX INFO: compiled from: BandwidthMeter.java */
    public interface a {

        /* JADX INFO: renamed from: b1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BandwidthMeter.java */
        public static final class C0141a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList<C0142a> f13151a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b1.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BandwidthMeter.java */
            static final class C0142a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f13152a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f13153b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f13154c;

                public C0142a(Handler handler, a aVar) {
                    this.f13152a = handler;
                    this.f13153b = aVar;
                }

                public void d() {
                    this.f13154c = true;
                }
            }

            public void b(Handler handler, a aVar) {
                C0574a.e(handler);
                C0574a.e(aVar);
                d(aVar);
                this.f13151a.add(new C0142a(handler, aVar));
            }

            public void c(int i5, long j5, long j6) {
                final int i6;
                final long j7;
                final long j8;
                for (final C0142a c0142a : this.f13151a) {
                    if (c0142a.f13154c) {
                        i6 = i5;
                        j7 = j5;
                        j8 = j6;
                    } else {
                        i6 = i5;
                        j7 = j5;
                        j8 = j6;
                        c0142a.f13152a.post(new Runnable() { // from class: b1.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0142a.f13153b.E(i6, j7, j8);
                            }
                        });
                    }
                    i5 = i6;
                    j5 = j7;
                    j6 = j8;
                }
            }

            public void d(a aVar) {
                for (C0142a c0142a : this.f13151a) {
                    if (c0142a.f13153b == aVar) {
                        c0142a.d();
                        this.f13151a.remove(c0142a);
                    }
                }
            }
        }

        void E(int i5, long j5, long j6);
    }

    void a(Handler handler, a aVar);

    void b(a aVar);

    o c();
}
