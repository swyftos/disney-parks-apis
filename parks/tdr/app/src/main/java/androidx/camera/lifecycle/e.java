package androidx.camera.lifecycle;

import A.n;
import Ka.l;
import android.content.Context;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.p005lifecycle.InterfaceC0867m;
import com.google.common.util.concurrent.f;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.q;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import p062m0.h;
import p098u.AbstractC1389j;
import p098u.C1395p;
import p098u.C1399u;
import p098u.C1400v;
import p098u.InterfaceC1388i;
import p098u.InterfaceC1392m;
import p098u.InterfaceC1393n;
import p098u.InterfaceC1394o;
import p098u.N;
import p098u.o0;
import p098u.p0;
import p112x.C1460v;
import p112x.InterfaceC1459u;
import p112x.InterfaceC1461w;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p112x.O;
import p112x.n0;
import p117y.p;
import za.G;

/* JADX INFO: compiled from: ProcessCameraProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 T2\u00020\u0001:\u00010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a0\u0019\"\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJk\u0010)\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010$2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&2\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a0\u0019\"\u0004\u0018\u00010\u001aH\u0001¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u00122\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a0\u0019\"\u0004\u0018\u00010\u001aH\u0017¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0012H\u0017¢\u0006\u0004\b-\u0010\u0003J\u0017\u0010.\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u0010=\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010:0:0\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0H8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010O\u001a\u00020N2\u0006\u0010O\u001a\u00020N8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"Landroidx/camera/lifecycle/e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/f;", "Lu/u;", "s", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/f;", "Lu/p;", "cameraSelector", "Lu/n;", "cameraInfo", "Landroidx/camera/core/impl/f;", "p", "(Lu/p;Lu/n;)Landroidx/camera/core/impl/f;", "cameraX", "Lza/G;", "w", "(Lu/u;)V", "x", "(Landroid/content/Context;)V", "Landroidx/lifecycle/m;", "lifecycleOwner", "", "Lu/o0;", "useCases", "Lu/i;", "n", "(Landroidx/lifecycle/m;Lu/p;[Lu/o0;)Lu/i;", "primaryCameraSelector", "secondaryCameraSelector", "Lu/N;", "primaryLayoutSettings", "secondaryLayoutSettings", "Lu/p0;", "viewPort", "", "Lu/j;", "effects", "o", "(Landroidx/lifecycle/m;Lu/p;Lu/p;Lu/N;Lu/N;Lu/p0;Ljava/util/List;[Lu/o0;)Lu/i;", "y", "([Lu/o0;)V", "z", "q", "(Lu/p;)Lu/n;", "a", "Ljava/lang/Object;", "mLock", "Lu/v$b;", "b", "Lu/v$b;", "mCameraXConfigProvider", "c", "Lcom/google/common/util/concurrent/f;", "mCameraXInitializeFuture", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "d", "mCameraXShutdownFuture", "Landroidx/camera/lifecycle/LifecycleCameraRepository;", "e", "Landroidx/camera/lifecycle/LifecycleCameraRepository;", "mLifecycleCameraRepository", "f", "Lu/u;", "mCameraX", "g", "Landroid/content/Context;", "mContext", "", "Landroidx/camera/core/internal/CameraUseCaseAdapter$a;", "Lx/n0;", "h", "Ljava/util/Map;", "mCameraInfoMap", "", "cameraOperatingMode", "r", "()I", "v", "(I)V", "i", "camera-lifecycle_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class e implements InterfaceC1394o {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final e f7686j = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object mLock = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private C1400v.b mCameraXConfigProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private f<C1399u> mCameraXInitializeFuture;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private f<Void> mCameraXShutdownFuture;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LifecycleCameraRepository mLifecycleCameraRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private C1399u mCameraX;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Context mContext;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Map<CameraUseCaseAdapter.a, n0> mCameraInfoMap;

    /* JADX INFO: renamed from: androidx.camera.lifecycle.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/lifecycle/e$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/common/util/concurrent/f;", "Landroidx/camera/lifecycle/e;", "b", "(Landroid/content/Context;)Lcom/google/common/util/concurrent/f;", "sAppInstance", "Landroidx/camera/lifecycle/e;", "camera-lifecycle_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: androidx.camera.lifecycle.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProcessCameraProvider.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lu/u;", "kotlin.jvm.PlatformType", "cameraX", "Landroidx/camera/lifecycle/e;", "a", "(Lu/u;)Landroidx/camera/lifecycle/e;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
        static final class C0079a extends v implements l<C1399u, e> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f7695a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0079a(Context context) {
                super(1);
                this.f7695a = context;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final e invoke(C1399u c1399u) {
                e eVar = e.f7686j;
                t.e(c1399u, "cameraX");
                eVar.w(c1399u);
                e eVar2 = e.f7686j;
                Context contextA = p117y.e.a(this.f7695a);
                t.e(contextA, "getApplicationContext(context)");
                eVar2.x(contextA);
                return e.f7686j;
            }
        }

        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e c(l lVar, Object obj) {
            t.f(lVar, "$tmp0");
            return (e) lVar.invoke(obj);
        }

        public final f<e> b(Context context) {
            t.f(context, "context");
            h.g(context);
            f fVarS = e.f7686j.s(context);
            final C0079a c0079a = new C0079a(context);
            f<e> fVarX = n.x(fVarS, new p051k.a() { // from class: androidx.camera.lifecycle.d
                @Override // p051k.a
                public final Object apply(Object obj) {
                    return e.Companion.c(c0079a, obj);
                }
            }, p122z.a.a());
            t.e(fVarX, "context: Context): Liste…tExecutor()\n            )");
            return fVarX;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/camera/lifecycle/e$b", "LA/c;", "Ljava/lang/Void;", "result", "Lza/G;", "b", "(Ljava/lang/Void;)V", "", "t", "a", "(Ljava/lang/Throwable;)V", "camera-lifecycle_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class b implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a<C1399u> f7696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1399u f7697b;

        b(androidx.concurrent.futures.c.a<C1399u> aVar, C1399u c1399u) {
            this.f7696a = aVar;
            this.f7697b = c1399u;
        }

        @Override // A.c
        public void a(Throwable t5) {
            t.f(t5, "t");
            this.f7696a.f(t5);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void result) {
            this.f7696a.c(this.f7697b);
        }
    }

    /* JADX INFO: compiled from: ProcessCameraProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00000\u00000\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/lang/Void;", "it", "Lcom/google/common/util/concurrent/f;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Void;)Lcom/google/common/util/concurrent/f;"}, k = 3, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0})
    static final class c extends v implements l<Void, f<Void>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1399u f7698a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C1399u c1399u) {
            super(1);
            this.f7698a = c1399u;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f<Void> invoke(Void r5) {
            return this.f7698a.i();
        }
    }

    private e() {
        f<Void> fVarP = n.p(null);
        t.e(fVarP, "immediateFuture<Void>(null)");
        this.mCameraXShutdownFuture = fVarP;
        this.mLifecycleCameraRepository = new LifecycleCameraRepository();
        this.mCameraInfoMap = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.camera.core.impl.f p(C1395p cameraSelector, InterfaceC1393n cameraInfo) {
        androidx.camera.core.impl.f fVar = null;
        for (InterfaceC1392m interfaceC1392m : cameraSelector.c()) {
            t.e(interfaceC1392m, "cameraSelector.cameraFilterSet");
            InterfaceC1392m interfaceC1392m2 = interfaceC1392m;
            if (!t.a(interfaceC1392m2.a(), InterfaceC1392m.f20033a)) {
                InterfaceC1459u interfaceC1459uA = O.a(interfaceC1392m2.a());
                Context context = this.mContext;
                t.c(context);
                androidx.camera.core.impl.f fVarB = interfaceC1459uA.b(cameraInfo, context);
                if (fVarB == null) {
                    continue;
                } else {
                    if (fVar != null) {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                    fVar = fVarB;
                }
            }
        }
        return fVar == null ? C1460v.a() : fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int r() {
        C1399u c1399u = this.mCameraX;
        if (c1399u == null) {
            return 0;
        }
        t.c(c1399u);
        return c1399u.e().d().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f<C1399u> s(Context context) {
        synchronized (this.mLock) {
            f<C1399u> fVar = this.mCameraXInitializeFuture;
            if (fVar != null) {
                t.d(fVar, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
                return fVar;
            }
            final C1399u c1399u = new C1399u(context, this.mCameraXConfigProvider);
            f<C1399u> fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: androidx.camera.lifecycle.b
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return e.t(this.f7681a, c1399u, aVar);
                }
            });
            this.mCameraXInitializeFuture = fVarA;
            t.d(fVarA, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
            return fVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object t(e eVar, C1399u c1399u, androidx.concurrent.futures.c.a aVar) {
        t.f(eVar, "this$0");
        t.f(c1399u, "$cameraX");
        t.f(aVar, "completer");
        synchronized (eVar.mLock) {
            A.d dVarA = A.d.a(eVar.mCameraXShutdownFuture);
            final c cVar = new c(c1399u);
            A.d dVarF = dVarA.f(new A.a() { // from class: androidx.camera.lifecycle.c
                @Override // A.a
                public final f apply(Object obj) {
                    return e.u(cVar, obj);
                }
            }, p122z.a.a());
            t.e(dVarF, "cameraX = CameraX(contex…                        )");
            n.j(dVarF, new b(aVar, c1399u), p122z.a.a());
            G g5 = G.a;
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f u(l lVar, Object obj) {
        t.f(lVar, "$tmp0");
        return (f) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(int i5) {
        C1399u c1399u = this.mCameraX;
        if (c1399u == null) {
            return;
        }
        t.c(c1399u);
        c1399u.e().d().d(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(C1399u cameraX) {
        this.mCameraX = cameraX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(Context context) {
        this.mContext = context;
    }

    public final InterfaceC1388i n(InterfaceC0867m lifecycleOwner, C1395p cameraSelector, o0... useCases) {
        t.f(lifecycleOwner, "lifecycleOwner");
        t.f(cameraSelector, "cameraSelector");
        t.f(useCases, "useCases");
        W1.a.a("CX:bindToLifecycle");
        try {
            if (r() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            v(1);
            N n5 = N.f19932f;
            t.e(n5, "DEFAULT");
            t.e(n5, "DEFAULT");
            InterfaceC1388i interfaceC1388iO = o(lifecycleOwner, cameraSelector, null, n5, n5, null, q.k(), (o0[]) Arrays.copyOf(useCases, useCases.length));
            W1.a.b();
            return interfaceC1388iO;
        } catch (Throwable th) {
            W1.a.b();
            throw th;
        }
    }

    public final InterfaceC1388i o(InterfaceC0867m lifecycleOwner, C1395p primaryCameraSelector, C1395p secondaryCameraSelector, N primaryLayoutSettings, N secondaryLayoutSettings, p0 viewPort, List<? extends AbstractC1389j> effects, o0... useCases) {
        InterfaceC1464z interfaceC1464z;
        n0 n0Var;
        t.f(lifecycleOwner, "lifecycleOwner");
        t.f(primaryCameraSelector, "primaryCameraSelector");
        t.f(primaryLayoutSettings, "primaryLayoutSettings");
        t.f(secondaryLayoutSettings, "secondaryLayoutSettings");
        t.f(effects, "effects");
        t.f(useCases, "useCases");
        W1.a.a("CX:bindToLifecycle-internal");
        try {
            p.a();
            C1399u c1399u = this.mCameraX;
            t.c(c1399u);
            InterfaceC1464z interfaceC1464zE = primaryCameraSelector.e(c1399u.f().a());
            t.e(interfaceC1464zE, "primaryCameraSelector.se…cameraRepository.cameras)");
            interfaceC1464zE.q(true);
            InterfaceC1393n interfaceC1393nQ = q(primaryCameraSelector);
            t.d(interfaceC1393nQ, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
            n0 n0Var2 = (n0) interfaceC1393nQ;
            if (secondaryCameraSelector != null) {
                C1399u c1399u2 = this.mCameraX;
                t.c(c1399u2);
                InterfaceC1464z interfaceC1464zE2 = secondaryCameraSelector.e(c1399u2.f().a());
                interfaceC1464zE2.q(false);
                InterfaceC1393n interfaceC1393nQ2 = q(secondaryCameraSelector);
                t.d(interfaceC1393nQ2, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
                interfaceC1464z = interfaceC1464zE2;
                n0Var = (n0) interfaceC1393nQ2;
            } else {
                interfaceC1464z = null;
                n0Var = null;
            }
            LifecycleCamera lifecycleCameraC = this.mLifecycleCameraRepository.c(lifecycleOwner, CameraUseCaseAdapter.B(n0Var2, n0Var));
            Collection<LifecycleCamera> collectionE = this.mLifecycleCameraRepository.e();
            for (o0 o0Var : j.B(useCases)) {
                for (LifecycleCamera lifecycleCamera : collectionE) {
                    t.e(lifecycleCamera, "lifecycleCameras");
                    LifecycleCamera lifecycleCamera2 = lifecycleCamera;
                    if (lifecycleCamera2.u(o0Var) && !t.a(lifecycleCamera2, lifecycleCameraC)) {
                        U u4 = U.a;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{o0Var}, 1));
                        t.e(str, "format(format, *args)");
                        throw new IllegalStateException(str);
                    }
                }
            }
            if (lifecycleCameraC == null) {
                LifecycleCameraRepository lifecycleCameraRepository = this.mLifecycleCameraRepository;
                C1399u c1399u3 = this.mCameraX;
                t.c(c1399u3);
                p103v.a aVarD = c1399u3.e().d();
                C1399u c1399u4 = this.mCameraX;
                t.c(c1399u4);
                InterfaceC1461w interfaceC1461wD = c1399u4.d();
                C1399u c1399u5 = this.mCameraX;
                t.c(c1399u5);
                lifecycleCameraC = lifecycleCameraRepository.b(lifecycleOwner, new CameraUseCaseAdapter(interfaceC1464zE, interfaceC1464z, n0Var2, n0Var, primaryLayoutSettings, secondaryLayoutSettings, aVarD, interfaceC1461wD, c1399u5.h()));
            }
            if (useCases.length == 0) {
                t.c(lifecycleCameraC);
            } else {
                LifecycleCameraRepository lifecycleCameraRepository2 = this.mLifecycleCameraRepository;
                t.c(lifecycleCameraC);
                List listN = q.n(Arrays.copyOf(useCases, useCases.length));
                C1399u c1399u6 = this.mCameraX;
                t.c(c1399u6);
                LifecycleCamera lifecycleCamera3 = lifecycleCameraC;
                lifecycleCameraRepository2.a(lifecycleCamera3, viewPort, effects, listN, c1399u6.e().d());
                lifecycleCameraC = lifecycleCamera3;
            }
            W1.a.b();
            return lifecycleCameraC;
        } catch (Throwable th) {
            W1.a.b();
            throw th;
        }
    }

    public InterfaceC1393n q(C1395p cameraSelector) {
        Object n0Var;
        t.f(cameraSelector, "cameraSelector");
        W1.a.a("CX:getCameraInfo");
        try {
            C1399u c1399u = this.mCameraX;
            t.c(c1399u);
            InterfaceC1463y interfaceC1463yK = cameraSelector.e(c1399u.f().a()).k();
            t.e(interfaceC1463yK, "cameraSelector.select(mC…meras).cameraInfoInternal");
            androidx.camera.core.impl.f fVarP = p(cameraSelector, interfaceC1463yK);
            CameraUseCaseAdapter.a aVarA = CameraUseCaseAdapter.a.a(interfaceC1463yK.b(), fVarP.S());
            t.e(aVarA, "create(\n                …ilityId\n                )");
            synchronized (this.mLock) {
                try {
                    n0Var = this.mCameraInfoMap.get(aVarA);
                    if (n0Var == null) {
                        n0Var = new n0(interfaceC1463yK, fVarP);
                        this.mCameraInfoMap.put(aVarA, n0Var);
                    }
                    G g5 = G.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            n0 n0Var2 = (n0) n0Var;
            W1.a.b();
            return n0Var2;
        } catch (Throwable th2) {
            W1.a.b();
            throw th2;
        }
    }

    public void y(o0... useCases) {
        t.f(useCases, "useCases");
        W1.a.a("CX:unbind");
        try {
            p.a();
            if (r() == 2) {
                throw new UnsupportedOperationException("Unbind usecase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.mLifecycleCameraRepository.k(q.n(Arrays.copyOf(useCases, useCases.length)));
            G g5 = G.a;
            W1.a.b();
        } catch (Throwable th) {
            W1.a.b();
            throw th;
        }
    }

    public void z() {
        W1.a.a("CX:unbindAll");
        try {
            p.a();
            v(0);
            this.mLifecycleCameraRepository.l();
            G g5 = G.a;
        } finally {
            W1.a.b();
        }
    }
}
