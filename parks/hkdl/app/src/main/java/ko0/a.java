package ko0;

import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.impl.t0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class a extends t0 {
    private static final String c = "a";
    private final AtomicInteger a;
    private final g b;

    /* JADX INFO: renamed from: ko0.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0040a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[t0.d.values().length];
            d = iArr;
            try {
                iArr[t0.d.CRONET_SOURCE_STATICALLY_LINKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[t0.d.CRONET_SOURCE_PLAY_SERVICES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[t0.d.CRONET_SOURCE_FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[t0.d.CRONET_SOURCE_PLATFORM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[t0.d.CRONET_SOURCE_UNSPECIFIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[t0.e.b.values().length];
            c = iArr2;
            try {
                iArr2[t0.e.b.SUCCEEDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[t0.e.b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[t0.e.b.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[t0.b.a.values().length];
            b = iArr3;
            try {
                iArr3[t0.b.a.API.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[t0.b.a.IMPL.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr4 = new int[t0.e.a.values().length];
            a = iArr4;
            try {
                iArr4[t0.e.a.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[t0.e.a.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public a(int i) {
        this(new g(i));
    }

    private static int f(int i) {
        if (i != 1) {
            return i != 2 ? 0 : 1;
        }
        return 2;
    }

    private static int g(t0.b.a aVar) {
        int i = C0040a.b[aVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    private static int h(t0.d dVar) {
        int i = C0040a.d[dVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    private static int i(t0.d dVar) {
        int i = C0040a.d[dVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    private static int j(t0.e.b bVar) {
        int i = C0040a.c[bVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    private static int k(t0.e.a aVar) {
        int i = C0040a.a[aVar.ordinal()];
        if (i != 1) {
            return i != 2 ? 0 : 100;
        }
        return 1;
    }

    private static int l(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        throw new IllegalArgumentException("Expected httpCacheMode to range from 0 to 3");
    }

    @Override // org.chromium.net.impl.t0
    public long a() {
        long jNextLong = ThreadLocalRandom.current().nextLong(-9223372036854775807L, 9223372036854775805L);
        return jNextLong >= -1 ? jNextLong + 2 : jNextLong;
    }

    @Override // org.chromium.net.impl.t0
    public void b(t0.b bVar) {
        go0.c cVarA = go0.c.a("CronetLoggerImpl#logCronetEngineBuilderInitializedInfo");
        try {
            long j = bVar.a;
            int iG = g(bVar.b);
            int i = bVar.c;
            int iH = h(bVar.d);
            int value = f.fromBoolean(bVar.e).getValue();
            int iB = bVar.f.b();
            int iC = bVar.f.c();
            int iA = bVar.f.a();
            int iD = bVar.f.d();
            t0.f fVar = bVar.g;
            int iB2 = fVar == null ? -1 : fVar.b();
            t0.f fVar2 = bVar.g;
            int iC2 = fVar2 == null ? -1 : fVar2.c();
            t0.f fVar3 = bVar.g;
            int iA2 = fVar3 == null ? -1 : fVar3.a();
            t0.f fVar4 = bVar.g;
            b.a(762, j, iG, i, iH, value, iB, iC, iA, iD, iB2, iC2, iA2, fVar4 == null ? -1 : fVar4.d(), bVar.h);
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA == null) {
                throw th;
            }
            try {
                cVarA.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // org.chromium.net.impl.t0
    public void c(long j, t0.a aVar, t0.f fVar, t0.d dVar) {
        if (aVar == null || fVar == null || dVar == null) {
            return;
        }
        m(j, aVar, fVar, dVar);
    }

    @Override // org.chromium.net.impl.t0
    public void d(t0.c cVar) {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        go0.c cVarA = go0.c.a("CronetLoggerImpl#logCronetInitializedInfo");
        try {
            b.d(764, cVar.a, cVar.b, cVar.c, -1, f.UNSET.getValue(), new long[0], new long[0], cVar.e, h(cVar.f), Process.myUid());
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA == null) {
                throw th;
            }
            try {
                cVarA.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // org.chromium.net.impl.t0
    public void e(long j, t0.e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.b.a()) {
            n(j, eVar, this.a.getAndSet(0));
        } else {
            this.a.incrementAndGet();
        }
    }

    public void m(long j, t0.a aVar, t0.f fVar, t0.d dVar) {
        try {
            go0.c cVarA = go0.c.a("CronetLoggerImpl#writeCronetEngineCreation");
            try {
                d dVar2 = new d(aVar.b());
                b.c(703, j, fVar.b(), fVar.c(), fVar.a(), fVar.d(), i(dVar), aVar.e(), aVar.f(), l(aVar.c()), aVar.h(), aVar.i(), aVar.g(), aVar.d(), dVar2.d(), dVar2.A().getValue(), dVar2.l(), dVar2.j(), dVar2.h().getValue(), dVar2.c().getValue(), dVar2.o().getValue(), dVar2.n().getValue(), dVar2.e().getValue(), dVar2.m(), dVar2.k(), dVar2.g().getValue(), dVar2.b().getValue(), dVar2.u().getValue(), dVar2.t(), dVar2.v(), dVar2.w(), dVar2.s().getValue(), dVar2.y().getValue(), dVar2.x(), dVar2.z().getValue(), dVar2.f().getValue(), aVar.a(), Process.myUid());
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA == null) {
                    throw th;
                }
                try {
                    cVarA.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            String str = c;
            if (Log.isLoggable(str, 3)) {
                LogInstrumentation.d(str, String.format("Failed to log CronetEngine:%s creation: %s", Long.valueOf(j), e.getMessage()));
            }
        }
    }

    public void n(long j, t0.e eVar, int i) {
        try {
            go0.c cVarA = go0.c.a("CronetLoggerImpl#writeCronetTrafficReported");
            try {
                b.b(704, j, h.b(eVar.q()), h.a(eVar.p()), h.d(eVar.s()), h.c(eVar.r()), eVar.t(), e.b(eVar.j()), (int) eVar.g().toMillis(), (int) eVar.z().toMillis(), eVar.B(), eVar.a(), i, j(eVar.u()), eVar.l(), -1L, -1L, eVar.o(), eVar.m(), f.fromBoolean(Boolean.valueOf(eVar.h())).getValue(), f.fromBoolean(Boolean.valueOf(eVar.f())).getValue(), eVar.A(), eVar.k(), eVar.n(), f(eVar.b()), k(eVar.e()), f.fromBoolean(Boolean.valueOf(eVar.i())).getValue(), eVar.d(), h(eVar.c()), eVar.w(), eVar.x(), eVar.v(), eVar.y());
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA == null) {
                    throw th;
                }
                try {
                    cVarA.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e) {
            this.a.addAndGet(i);
            String str = c;
            if (Log.isLoggable(str, 3)) {
                LogInstrumentation.d(str, String.format("Failed to log cronet traffic sample for CronetEngine %s: %s", Long.valueOf(j), e.getMessage()));
            }
        }
    }

    public a(g gVar) {
        this.a = new AtomicInteger();
        this.b = gVar;
    }
}
