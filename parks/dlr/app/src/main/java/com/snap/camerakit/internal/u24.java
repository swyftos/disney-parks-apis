package com.snap.camerakit.internal;

import android.view.View;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensAnalyticsConfig;
import com.snap.camerakit.lenses.LensUriDataHandler;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class u24 {
    public static final Consumer a(final gy gyVar) {
        vc0.j(gyVar, "downloadPrioritySubject");
        return new Consumer() { // from class: com.snap.camerakit.internal.t24
            public final void accept(Object obj) {
                u24.j(gyVar, (lv2) obj);
            }
        };
    }

    public static final fk1 b(final gl1 gl1Var, final wf0 wf0Var, final qk qkVar, final v72 v72Var, final zb3 zb3Var, final gy gyVar, final u00 u00Var, final bd4 bd4Var, final bd4 bd4Var2, yq5 yq5Var, final lk lkVar) {
        vc0.j(gl1Var, "coreComponent");
        vc0.j(wf0Var, "storageConfigMapping");
        vc0.j(qkVar, "shaderCache");
        vc0.j(v72Var, "texturedQuadFactory");
        vc0.j(zb3Var, "gles20Wrapper");
        vc0.j(gyVar, "cameraLifecycle");
        vc0.j(u00Var, "remappingErrorHandler");
        vc0.j(bd4Var, "processingDisplayRotationObservable");
        vc0.j(bd4Var2, "defaultDisplayRotationObservable");
        vc0.j(yq5Var, "schedulersProvider");
        vc0.j(lkVar, "configurationRepository");
        final a5 a5Var = new a5(new l2("DefaultLensesComponent.Module#lensCoreWithImageProcessor"), yq5Var.a);
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.n24
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                u24.l(u00Var, a5Var, wf0Var, gl1Var, lkVar, qkVar, v72Var, gyVar, zb3Var, bd4Var, bd4Var2, oj5Var);
            }
        }).r0().B0();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    public static final gl1 c(u26 u26Var, wf0 wf0Var, z04 z04Var, u00 u00Var, q32 q32Var, bd4 bd4Var, bd4 bd4Var2, ap1 ap1Var, Set set, hx hxVar, hx hxVar2, c54 c54Var, nj1 nj1Var, cs1 cs1Var, Extension.Registry registry, Map map) throws IOException {
        Extension.Point pointExtend;
        Extension.Point pointExtend2;
        Consumer consumer;
        vc0.j(u26Var, "lensesComponent");
        vc0.j(wf0Var, "lensCoreStorageConfigMapping");
        vc0.j(z04Var, "resourceResolver");
        vc0.j(u00Var, "remappingErrorHandler");
        vc0.j(q32Var, "fallbackGestureHandler");
        vc0.j(bd4Var, "processingDisplayRotationObservable");
        vc0.j(bd4Var2, "defaultDisplayRotationObservable");
        vc0.j(ap1Var, "trackingConfiguration");
        vc0.j(set, "uriDataHandlerFactories");
        vc0.j(hxVar, "httpUriDataHandlerFactory");
        vc0.j(hxVar2, "webSocketUriDataHandlerFactory");
        vc0.j(c54Var, "possibleNativeCrashCrumbPicker");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(cs1Var, "businessMetricEventReporter");
        vc0.j(map, "additionalConfiguration");
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        setSynchronizedSet.addAll(set);
        if (registry != null) {
            try {
                pointExtend = registry.extend(new zx0(u26Var.b(), setSynchronizedSet), rn.h(rn.h(ez1.c(LensUriDataHandler.Container.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = qi5.a;
            }
            if (pointExtend != null) {
                xp3.a(ki1.b(pointExtend), nj1Var);
            }
        }
        setSynchronizedSet.add(hxVar);
        String str = (String) map.get("com.snap.camerakit.lens.websocket.enabled");
        if (str != null ? Boolean.parseBoolean(str) : false) {
            setSynchronizedSet.add(hxVar2);
        }
        if (registry != null) {
            try {
                pointExtend2 = registry.extend(new xs(false, null, 3, null), rn.h(rn.h(ez1.c(LensAnalyticsConfig.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused2) {
                pointExtend2 = p85.a;
            }
            if (pointExtend2 != null) {
                pointExtend2.close();
                Extension.Point point = pointExtend2 instanceof Extension.Point ? pointExtend2 : null;
                if (point != null) {
                    Object value = point.getValue();
                    LensAnalyticsConfig lensAnalyticsConfig = value instanceof LensAnalyticsConfig ? (LensAnalyticsConfig) value : null;
                    if (lensAnalyticsConfig == null) {
                        consumer = null;
                    } else {
                        if (!lensAnalyticsConfig.getShouldReportAnalytics()) {
                            lensAnalyticsConfig = null;
                        }
                        if (lensAnalyticsConfig != null) {
                            Consumer lensAnalyticsEventConsumer = lensAnalyticsConfig.getLensAnalyticsEventConsumer();
                            if (lensAnalyticsEventConsumer == null) {
                                lensAnalyticsEventConsumer = new c00(cs1Var, null, 2, null);
                            }
                            consumer = lensAnalyticsEventConsumer;
                        } else {
                            consumer = null;
                        }
                    }
                } else {
                    consumer = null;
                }
            } else {
                consumer = null;
            }
        } else {
            consumer = null;
        }
        wg0 wg0Var = (wg0) u26Var;
        return sq4.a(wg0Var.w(), wg0Var.n(), wg0Var.q(), wg0Var.u(), wf0Var.a()).h(z04Var).b(u00Var).e(q32Var).g(sg3.ENABLED_WITHOUT_REPORTS).n(bd4Var).j(bd4Var2).d(ap1Var).c(new yl1(wg0Var.n())).k(setSynchronizedSet).f(bd4.j0(Boolean.TRUE)).m().i(c54Var).a(consumer).l();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0073  */
    public static final wm2 d(u26 u26Var, b56 b56Var, final AtomicReference atomicReference, u00 u00Var, cs1 cs1Var, yq5 yq5Var, nj1 nj1Var, Extension.Registry registry) throws IOException {
        Closeable closeableExtend;
        Object value;
        vc0.j(u26Var, "lensesComponent");
        vc0.j(b56Var, "adjustmentsWithMainLensRepository");
        vc0.j(atomicReference, "externalOptions");
        vc0.j(u00Var, "remappingErrorHandler");
        vc0.j(cs1Var, "operationMetricEventReporter");
        vc0.j(yq5Var, "schedulersProvider");
        vc0.j(nj1Var, "disposeOnClose");
        gn4 gn4Var = new gn4(TimeUnit.SECONDS, yq5Var.j("RemoteApiServiceUriDataHandler"), new cx2(cs1Var));
        nj1Var.a(ki1.b(gn4Var));
        e34 e34VarR = bd4.r(new u0() { // from class: com.snap.camerakit.internal.p24
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                u24.n(atomicReference, oj5Var);
            }
        });
        at3 at3Var = null;
        if (registry != null) {
            try {
                closeableExtend = registry.extend(i24.a, rn.h(rn.h(ez1.c(LensUriDataHandler.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                closeableExtend = b32.a;
            }
            if (closeableExtend != null) {
                closeableExtend.close();
            } else {
                closeableExtend = null;
            }
        } else {
            closeableExtend = null;
        }
        Extension.Point point = closeableExtend instanceof Extension.Point ? (Extension.Point) closeableExtend : null;
        if (point != null && (value = point.getValue()) != null) {
            if (vc0.f(value, i24.a)) {
                value = null;
            }
            if (value != null) {
                LensUriDataHandler lensUriDataHandler = value instanceof LensUriDataHandler ? (LensUriDataHandler) value : null;
                if (lensUriDataHandler != null) {
                    at3Var = new at3(u26Var.b(), lensUriDataHandler);
                }
            }
        }
        return new wm2(b56Var, e34VarR, u00Var, at3Var, cs1Var, gn4Var);
    }

    public static final qo2 e(yd1 yd1Var) {
        vc0.j(yd1Var, "$imageProcessor");
        return (qo2) yd1Var.get();
    }

    public static final qo2 f(WeakReference weakReference) {
        vc0.j(weakReference, "$lensCoreProviderReference");
        yd1 yd1Var = (yd1) weakReference.get();
        bd4 bd4Var = yd1Var != null ? (bd4) yd1Var.get() : null;
        return bd4Var == null ? lt5.a : bd4Var;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.snap.camerakit.internal.qr4, java.io.Closeable] */
    public static final qr4 g(u26 u26Var, yd1 yd1Var, final yd1 yd1Var2, nj1 nj1Var) {
        vc0.j(u26Var, "lensesComponent");
        vc0.j(yd1Var, "lensesContentComponent");
        vc0.j(yd1Var2, "imageProcessor");
        vc0.j(nj1Var, "disposeOnClose");
        j12 j12Var = qr4.l;
        ?? qr4Var = new qr4(u26Var, new ee0(yd1Var), bd4.K(new f72() { // from class: com.snap.camerakit.internal.o24
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return u24.e(yd1Var2);
            }
        }));
        nj1Var.a(ki1.b(qr4Var));
        return qr4Var;
    }

    public static final wr4 h(u26 u26Var, bd4 bd4Var, final AtomicReference atomicReference) {
        vc0.j(u26Var, "component");
        vc0.j(bd4Var, "viewGroupProvider");
        vc0.j(atomicReference, "externalOptions");
        p70 p70Var = new p70();
        p70Var.c = lt5.a;
        p70Var.d = bd4.j0(Boolean.FALSE);
        p70Var.a = u26Var;
        p70Var.b = u26Var;
        bd4 bd4VarV0 = bd4Var.p(View.class).v0(new es(dk0.m.k));
        e34 e34VarR = bd4.r(new u0() { // from class: com.snap.camerakit.internal.s24
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                u24.q(atomicReference, oj5Var);
            }
        });
        a5 a5Var = new a5(new l2("TouchComponent.Builder#attachToViewStub"), ((wg0) ((vs2) p70Var.b())).w().a);
        p70Var.c = k93.b(bd4VarV0.D(new rh(dk0.n.l, fk0.class, true, (hx) vi0.a((hx) ((h11) ((wg0) ((vs2) p70Var.b())).e).t.get()), null, true, true, false)).r0().B0().R(a5Var.k).W(a5Var.k), e34VarR.q0(ne1.a).Z(bd4.j0(qi1.a))).q0(n41.a);
        kc4 kc4Var = (kc4) atomicReference.get();
        p70Var.d = bd4.j0(Boolean.valueOf((kc4Var != null ? kc4Var.a : null) == null));
        return new wr4(new et4(new z15(p70Var)));
    }

    public static final zq5 i(nj1 nj1Var) {
        vc0.j(nj1Var, "disposeOnClose");
        final zq5 zq5Var = new zq5();
        nj1Var.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.q24
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                u24.m(zq5Var);
            }
        }));
        return zq5Var;
    }

    public static final void j(gy gyVar, lv2 lv2Var) {
        vc0.j(gyVar, "$downloadPrioritySubject");
        gyVar.a(lv2Var);
    }

    public static final void k(gy gyVar, di3 di3Var) {
        vc0.j(gyVar, "$screenZonesSubject");
        gyVar.a(di3Var);
    }

    public static final void l(u00 u00Var, sc3 sc3Var, wf0 wf0Var, gl1 gl1Var, lk lkVar, qk qkVar, v72 v72Var, gy gyVar, zb3 zb3Var, bd4 bd4Var, bd4 bd4Var2, oj5 oj5Var) {
        vc0.j(u00Var, "$remappingErrorHandler");
        vc0.j(sc3Var, "$schedulers");
        vc0.j(wf0Var, "$storageConfigMapping");
        vc0.j(gl1Var, "$coreComponent");
        vc0.j(lkVar, "$configurationRepository");
        vc0.j(qkVar, "$shaderCache");
        vc0.j(v72Var, "$texturedQuadFactory");
        vc0.j(gyVar, "$cameraLifecycle");
        vc0.j(zb3Var, "$gles20Wrapper");
        vc0.j(bd4Var, "$processingDisplayRotationObservable");
        vc0.j(bd4Var2, "$defaultDisplayRotationObservable");
        vc0.j(oj5Var, "emitter");
        v13 v13Var = new v13(u00Var, new ry0(wf0Var, u00Var, gl1Var, lkVar, qkVar, v72Var, gyVar, zb3Var, bd4Var, bd4Var2, oj5Var));
        d04.b((bs3) oj5Var, new nj1(v13Var, e81.b(((a5) sc3Var).f, v13Var, null)));
    }

    public static final void m(zq5 zq5Var) {
        vc0.j(zq5Var, "$this_apply");
        zq5Var.c.clear();
        zq5Var.b.set(null);
    }

    public static final void n(AtomicReference atomicReference, oj5 oj5Var) {
        Object obj;
        vc0.j(atomicReference, "$externalOptions");
        vc0.j(oj5Var, "emitter");
        kc4 kc4Var = (kc4) atomicReference.get();
        if (kc4Var == null || (obj = kc4Var.j) == null) {
            obj = d30.a;
        }
        ((bs3) oj5Var).a(obj);
    }

    public static final Consumer o(final gy gyVar) {
        vc0.j(gyVar, "screenZonesSubject");
        return new Consumer() { // from class: com.snap.camerakit.internal.r24
            public final void accept(Object obj) {
                u24.k(gyVar, (di3) obj);
            }
        };
    }

    public static final lr1 p(yd1 yd1Var) {
        vc0.j(yd1Var, "lensCore");
        final WeakReference weakReference = new WeakReference(yd1Var);
        return new lr1(bd4.K(new f72() { // from class: com.snap.camerakit.internal.m24
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return u24.f(weakReference);
            }
        }));
    }

    public static final void q(AtomicReference atomicReference, oj5 oj5Var) {
        u92 u92Var;
        View view;
        vc0.j(atomicReference, "$externalOptions");
        vc0.j(oj5Var, "emitter");
        kc4 kc4Var = (kc4) atomicReference.get();
        if (kc4Var == null || (view = kc4Var.a) == null) {
            u92Var = null;
        } else {
            ((bs3) oj5Var).a(view);
            u92Var = u92.a;
        }
        if (u92Var == null) {
            ((bs3) oj5Var).a();
        }
    }
}
