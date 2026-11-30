package com.snap.camerakit.internal;

import android.content.Context;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.snap.camerakit.RemoteServiceMetadata;
import com.snap.camerakit.SessionExecutors;
import com.snap.camerakit.SessionMetadata;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.extension.auth.AuthTokenProvider;
import com.snap.camerakit.extension.profiling.Profiler;
import com.snap.camerakit.metrics.BinaryEventSource;
import com.snap.camerakit.metrics.BusinessMetricBinaryEventSource;
import com.snap.camerakit.metrics.ExtensionBusinessMetricBinaryEventSource;
import com.snap.camerakit.metrics.ExtensionOperationalMetricBinaryEventSource;
import com.snap.camerakit.metrics.OperationalMetricBinaryEventSource;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class tc {
    public static final ViewStub a(AtomicReference atomicReference) {
        ViewStub viewStub;
        vc0.j(atomicReference, "$externalOptions");
        pb1 pb1Var = (pb1) atomicReference.get();
        if (pb1Var != null && (viewStub = pb1Var.b) != null) {
            if (viewStub.getParent() != null) {
                return viewStub;
            }
            fu0.a.f("DefaultSession", "Expected ViewStub [" + viewStub + "] to have a non-null parent view!", new Object[0]);
        }
        return null;
    }

    public static final Consumer b(AtomicReference atomicReference, final wh0 wh0Var, cs1 cs1Var, cs1 cs1Var2) {
        Consumer consumer;
        vc0.j(atomicReference, "externalOptions");
        vc0.j(wh0Var, "session");
        vc0.j(cs1Var, "operationalMetricEventReporter");
        vc0.j(cs1Var2, "businessMetricEventReporter");
        yz3 yz3Var = new yz3(cs1Var, cs1Var2);
        Consumer consumer2 = new Consumer() { // from class: com.snap.camerakit.internal.oc
            public final void accept(Object obj) {
                tc.m(wh0Var, (Throwable) obj);
            }
        };
        pb1 pb1Var = (pb1) atomicReference.get();
        if (pb1Var == null || (consumer = pb1Var.k) == null) {
            consumer = new Consumer() { // from class: com.snap.camerakit.internal.pc
                public final void accept(Object obj) {
                    tc.q((Throwable) obj);
                }
            };
        }
        return rj3.a(yz3Var, consumer2, consumer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.snap.camerakit.internal.cs1] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.snap.camerakit.internal.cs1, com.snap.camerakit.internal.xx4] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static final cs1 c(jv1 jv1Var, nj1 nj1Var, Extension.Registry registry) {
        ?? r1;
        Extension.Point pointExtend;
        vc0.j(jv1Var, "eventAggregator");
        vc0.j(nj1Var, "disposeOnClose");
        ?? A = jv1Var.a(no5.class);
        if (registry == null) {
            return A;
        }
        try {
            BinaryEventSource businessMetricBinaryEventSource = new BusinessMetricBinaryEventSource();
            hy hyVar = new hy(businessMetricBinaryEventSource, pe5.a, A);
            try {
                pointExtend = registry.extend(businessMetricBinaryEventSource, rn.h(rn.h(ez1.c(BusinessMetricBinaryEventSource.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
                r1 = hyVar;
            } catch (ClassNotFoundException | LinkageError unused) {
                A = hyVar;
                r1 = A;
                pointExtend = da3.a;
            }
        } catch (ClassNotFoundException | LinkageError unused2) {
        }
        if (pointExtend != null) {
            xp3.a(ki1.b(pointExtend), nj1Var);
        }
        return r1;
    }

    public static final jv1 d(wh0 wh0Var, Context context, ct ctVar, ct ctVar2, ct ctVar3, ct ctVar4, rd0 rd0Var, bd4 bd4Var, bd4 bd4Var2, nj1 nj1Var, Extension.Registry registry) {
        Extension.Point pointExtend;
        Extension.Point pointExtend2;
        vc0.j(wh0Var, "session");
        vc0.j(context, "context");
        vc0.j(ctVar, "operationalMetricEventPublisher");
        vc0.j(ctVar2, "businessMetricEventPublisher");
        vc0.j(ctVar3, "extensionBusinessMetricEventPublisher");
        vc0.j(ctVar4, "extensionOperationalMetricEventPublisher");
        vc0.j(bd4Var, "diagnosticsRecordDumpSignal");
        vc0.j(bd4Var2, "appInBackground");
        vc0.j(nj1Var, "disposeOnClose");
        gb1 gb1VarA = l14.a(wh0Var).a(new q70(context));
        tl5 tl5Var = tl5.a;
        ArrayList arrayList = new ArrayList();
        TimeUnit timeUnit = TimeUnit.HOURS;
        arrayList.add(new hs(1L, timeUnit));
        arrayList.add(ctVar);
        gb1 gb1VarC = gb1VarA.c(cc.class, "operational", tl5Var, z71.a(arrayList), 50, 2097152L);
        pe5 pe5Var = pe5.a;
        ArrayList arrayList2 = new ArrayList();
        TimeUnit timeUnit2 = TimeUnit.DAYS;
        arrayList2.add(new hs(10L, timeUnit2));
        arrayList2.add(ctVar2);
        gb1 gb1VarC2 = gb1VarC.c(no5.class, "business", pe5Var, z71.a(arrayList2), 1, 2097152L);
        v24 v24Var = v24.a;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new hs(10L, timeUnit2));
        arrayList3.add(ctVar3);
        gb1 gb1VarC3 = gb1VarC2.c(zc4.class, "extension-business", v24Var, z71.a(arrayList3), 10, 2097152L);
        yi5 yi5Var = yi5.a;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(new hs(1L, timeUnit2));
        arrayList4.add(ctVar4);
        gb1 gb1VarC4 = gb1VarC3.c(v26.class, "extension-operational", yi5Var, z71.a(arrayList4), 5, 2097152L);
        if (rd0Var != null) {
            v96 v96Var = v96.a;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(new hs(12L, timeUnit));
            arrayList5.add(rd0Var);
            gb1VarC4.c(sb0.class, "diagnostics", v96Var, z71.a(arrayList5), 1, LongCompanionObject.MAX_VALUE);
        }
        jv1 jv1VarD = gb1VarC4.b(bd4Var2.w(bd4Var), mh0.b).d();
        if (registry != null) {
            try {
                pointExtend = registry.extend(new ExtensionBusinessMetricBinaryEventSource(new yr0(jv1VarD.a(zc4.class))), rn.h(rn.h(ez1.c(ExtensionBusinessMetricBinaryEventSource.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = w11.a;
            }
            if (pointExtend != null) {
                xp3.a(ki1.b(pointExtend), nj1Var);
            }
        }
        if (registry != null) {
            try {
                pointExtend2 = registry.extend(new q(jv1VarD.a(v26.class)), rn.h(rn.h(ez1.c(ExtensionOperationalMetricBinaryEventSource.Factory.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused2) {
                pointExtend2 = wb1.a;
            }
            if (pointExtend2 != null) {
                xp3.a(ki1.b(pointExtend2), nj1Var);
            }
        }
        return jv1VarD;
    }

    public static final m53 e(Context context, hc hcVar, m53 m53Var, i42 i42Var, a7 a7Var, String str, Consumer consumer, nj1 nj1Var, Set set, cs1 cs1Var, cs1 cs1Var2, SSLSocketFactory sSLSocketFactory, yd1 yd1Var, x45 x45Var, Extension.Registry registry, ff3 ff3Var, yq5 yq5Var) throws IOException {
        Extension.Point pointExtend;
        vc0.j(context, "context");
        vc0.j(hcVar, "networkTransportProvider");
        vc0.j(i42Var, "applicationInfo");
        vc0.j(a7Var, Constants.userAgentKey);
        vc0.j(str, "acceptLanguageHeaderValue");
        vc0.j(consumer, "errorHandler");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(set, "invalidatedRequestKeys");
        vc0.j(cs1Var, "operationalMetricEventReporter");
        vc0.j(cs1Var2, "diagnosticsRecordEventReporter");
        vc0.j(sSLSocketFactory, "sslSocketFactory");
        vc0.j(yd1Var, "abuseMonitoringEvidenceDataProvider");
        vc0.j(x45Var, "rankingDataAppendingInterceptor");
        vc0.j(ff3Var, "disposableExecutors");
        vc0.j(yq5Var, "schedulersProvider");
        m53 m53VarI = m53Var == null ? i(mz3.g(a7Var, ff3Var.k(), ff3Var.a(), sSLSocketFactory), nj1Var, yq5Var.j("remoteCameraKitServiceManagedChannel")) : m53Var;
        wm0 wm0Var = new wm0(cs1Var);
        a61 a61Var = i42Var.b() ? new a61(cs1Var2) : null;
        w51 w51VarC = mz3.c(new ev3(consumer, a7Var));
        ju2 ju2VarE = mz3.e(TimeUnit.SECONDS);
        a61 a61Var2 = a61Var;
        nk1 nk1VarD = mz3.d(TimeUnit.HOURS, bu5.c(cy4.k()), bu5.d(cy4.k(), xk3.b(), xk3.a(), c75.a(), s55.a()), set, hcVar, new f64(context));
        n10 n10VarB = mz3.b(str, a7Var.a(), new gi4(yd1Var));
        if (registry != null) {
            try {
                pointExtend = registry.extend(new i11(a7Var, str), rn.h(rn.h(ez1.c(RemoteServiceMetadata.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = fs4.a;
            }
            if (pointExtend != null) {
                pointExtend.close();
            }
        }
        return iy4.a(m53VarI, ss5.d(wm0Var, a61Var2, x45Var, w51VarC, ju2VarE, nk1VarD, n10VarB, mz3.f(bu5.d(cy4.k(), xk3.b(), xk3.a(), c75.b(), c75.d()))));
    }

    public static final ff3 f(Extension.Registry registry) throws IOException {
        Extension.Point pointExtend;
        ff3 ff3Var = new ff3(TimeUnit.SECONDS);
        RejectedExecutionHandler rejectedExecutionHandler = new RejectedExecutionHandler() { // from class: com.snap.camerakit.internal.nc
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                tc.p(runnable, threadPoolExecutor);
            }
        };
        ff3Var.k().setRejectedExecutionHandler(rejectedExecutionHandler);
        ff3Var.a().setRejectedExecutionHandler(rejectedExecutionHandler);
        if (registry != null) {
            try {
                pointExtend = registry.extend(new gs0(ff3Var), rn.h(rn.h(ez1.c(SessionExecutors.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = b25.a;
            }
            if (pointExtend != null) {
                pointExtend.close();
            }
        }
        return ff3Var;
    }

    public static final bd4 g(AtomicReference atomicReference, hx hxVar, bd4 bd4Var) {
        vc0.j(atomicReference, "externalOptions");
        vc0.j(hxVar, "asyncLayoutInflaterFactory");
        vc0.j(bd4Var, "compositeView");
        pb1 pb1Var = (pb1) atomicReference.get();
        return (pb1Var == null || !pb1Var.c) ? lt5.a : bd4Var.q0(oq2.a).D(new rh(dk0.n.m, TextureView.class, true, hxVar, null, true, false, false)).r0().B0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final d05 h(final AtomicReference atomicReference, hx hxVar, yq5 yq5Var) {
        vc0.j(atomicReference, "externalOptions");
        vc0.j(hxVar, "asyncLayoutInflaterFactory");
        vc0.j(yq5Var, "schedulersProvider");
        a5 a5Var = new a5(new l2("DefaultSession.Module#compositeView"), yq5Var.a);
        ko5 ko5VarA = rp.a(new Callable() { // from class: com.snap.camerakit.internal.rc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return tc.a(atomicReference);
            }
        });
        return (ko5VarA instanceof q25 ? ((q25) ko5VarA).a() : new w45(ko5VarA)).D(new rh(dk0.n.c, ViewGroup.class, true, hxVar, null, true, false, false)).R(a5Var.k).W(a5Var.k).r0().B0().I(a5Var.k);
    }

    public static final m35 i(final m35 m35Var, nj1 nj1Var, final a5 a5Var) {
        nj1Var.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.qc
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                tc.n(a5Var, m35Var);
            }
        }));
        return m35Var;
    }

    public static final jl5 j(yq5 yq5Var, nj1 nj1Var, Extension.Registry registry) {
        jl5 jl5Var;
        Extension.Point pointExtend;
        Extension.Point pointExtend2;
        uc4 uc4Var;
        vc0.j(yq5Var, "schedulersProvider");
        vc0.j(nj1Var, "disposeOnClose");
        jl5 jl5Var2 = null;
        if (registry == null) {
            return null;
        }
        try {
            cm2 cm2Var = new cm2();
            try {
                pointExtend2 = registry.extend(cm2Var, rn.h(rn.h(ez1.c(Profiler.Configuration.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend2 = ja3.a;
            }
            pointExtend2.close();
            if (cm2Var.a()) {
                jl5Var = new jl5(cm2Var, nj1Var, yq5Var.j("DefaultProfiler"));
                try {
                    uc4Var = jl5Var;
                } catch (ClassNotFoundException | LinkageError unused2) {
                    pointExtend = m03.a;
                }
            } else {
                uc4Var = uc4.a;
                jl5Var = null;
            }
            try {
                pointExtend = registry.extend(uc4Var, rn.h(rn.h(ez1.c(Profiler.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused3) {
                jl5Var2 = jl5Var;
                jl5Var = jl5Var2;
                pointExtend = m03.a;
            }
        } catch (ClassNotFoundException | LinkageError unused4) {
        }
        if (pointExtend != null) {
            xp3.a(ki1.b(pointExtend), nj1Var);
        }
        return jl5Var;
    }

    public static final iy5 k(po3 po3Var, gs5 gs5Var, yq5 yq5Var, Extension.Registry registry, i42 i42Var, nj1 nj1Var) throws IOException {
        Extension.Point pointExtend;
        vc0.j(po3Var, "channel");
        vc0.j(gs5Var, "noNetworkTransformerProvider");
        vc0.j(yq5Var, "schedulersProvider");
        vc0.j(i42Var, "applicationInfo");
        vc0.j(nj1Var, "disposeOnClose");
        AuthTokenProvider authTokenProvider = null;
        if (registry != null) {
            try {
                kx4 kx4Var = new kx4();
                int i = iw2.c;
                pointExtend = registry.extend(kx4Var, rn.h(rn.h(ez1.a(yb2.a(ez1.c(AuthTokenProvider.class))).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = yb5.a;
            }
            if (pointExtend != null) {
                pointExtend.close();
                Extension.Point point = pointExtend instanceof Extension.Point ? pointExtend : null;
                if (point != null) {
                    Object value = point.getValue();
                    kx4 kx4Var2 = value instanceof kx4 ? (kx4) value : null;
                    Object objA = kx4Var2 != null ? kx4Var2.a() : null;
                    if (objA != null && (objA instanceof AuthTokenProvider)) {
                        authTokenProvider = (AuthTokenProvider) objA;
                    }
                }
            }
        }
        return new iy5(s4.b, new xl5(po3Var), yq5Var.j("DefaultSession.Module#extensionBusinessMetricEventPublisher"), gs5Var, authTokenProvider != null ? new i66(authTokenProvider, i42Var.a(), nj1Var) : new ut5(i42Var.a()), 32);
    }

    public static final String l(i42 i42Var, Extension.Registry registry) throws IOException {
        Extension.Point pointExtend;
        vc0.j(i42Var, "applicationInfo");
        String string = c10.a().toString();
        vc0.i(string, "UUIDGenerator.nonCryptoRandomUUID().toString()");
        if (registry != null) {
            try {
                pointExtend = registry.extend(new d21(string, i42Var.a()), rn.h(rn.h(ez1.c(SessionMetadata.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = fc5.a;
            }
            if (pointExtend != null) {
                pointExtend.close();
            }
        }
        return string;
    }

    public static final void m(wh0 wh0Var, Throwable th) {
        vc0.j(wh0Var, "$session");
        if (th instanceof dk0.u) {
            wh0Var.close();
        }
    }

    public static final void n(sc3 sc3Var, final m35 m35Var) {
        vc0.j(sc3Var, "$qualifiedSchedulers");
        vc0.j(m35Var, "$this_apply");
        y22 y22Var = ((a5) sc3Var).g;
        Runnable runnable = new Runnable() { // from class: com.snap.camerakit.internal.sc
            @Override // java.lang.Runnable
            public final void run() {
                tc.o(m35Var);
            }
        };
        TimeUnit timeUnit = TimeUnit.SECONDS;
        vc0.j(y22Var, "<this>");
        vc0.j(runnable, "runnable");
        vc0.j(timeUnit, "unit");
        z40 z40Var = new z40();
        d04.a(z40Var.a, y22Var.b(e81.d(runnable, null, z40Var), 7L, timeUnit));
        e81.a(null, z40Var);
    }

    public static final void o(m35 m35Var) {
        vc0.j(m35Var, "$this_apply");
        m35Var.g();
    }

    public static final void p(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        fu0.a.f("DefaultSession", "Ignored RejectedExecutionException for " + threadPoolExecutor, new Object[0]);
    }

    public static final void q(Throwable th) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.snap.camerakit.internal.cs1] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.snap.camerakit.internal.cs1, com.snap.camerakit.internal.xx4] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static final cs1 r(jv1 jv1Var, nj1 nj1Var, Extension.Registry registry) {
        ?? r1;
        Extension.Point pointExtend;
        vc0.j(jv1Var, "eventAggregator");
        vc0.j(nj1Var, "disposeOnClose");
        ?? A = jv1Var.a(cc.class);
        if (registry == null) {
            return A;
        }
        try {
            BinaryEventSource operationalMetricBinaryEventSource = new OperationalMetricBinaryEventSource();
            hy hyVar = new hy(operationalMetricBinaryEventSource, tl5.a, A);
            try {
                pointExtend = registry.extend(operationalMetricBinaryEventSource, rn.h(rn.h(ez1.c(OperationalMetricBinaryEventSource.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
                r1 = hyVar;
            } catch (ClassNotFoundException | LinkageError unused) {
                A = hyVar;
                r1 = A;
                pointExtend = aw1.a;
            }
        } catch (ClassNotFoundException | LinkageError unused2) {
        }
        if (pointExtend != null) {
            xp3.a(ki1.b(pointExtend), nj1Var);
        }
        return r1;
    }
}
