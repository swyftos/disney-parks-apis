package p043oa;

import Ka.l;
import L8.Y;
import U7.C1936n;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.camera.core.f;
import androidx.camera.lifecycle.e;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.u;
import androidx.lifecycle.m;
import c.c;
import com.google.firebase.crashlytics.a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.S;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p079za.G;
import u.X;
import u.i;
import u.o0;
import u.p;
import u.q0;

/* JADX INFO: compiled from: ScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 I2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\u0003J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0003R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010>\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010:0:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0017\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\b0E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006K"}, d2 = {"Loa/j;", "Le7/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Lu/i;", "camera", "Lza/G;", "P", "(Landroid/content/Context;Lu/i;)V", "Landroidx/fragment/app/u;", "R", "(Landroidx/fragment/app/u;)V", "O", "(Landroid/content/Context;)V", "Lu/X;", "H", "()Lu/X;", "Lu/p;", "F", "()Lu/p;", "Landroidx/camera/core/f$a;", "analyzer", "Landroidx/camera/core/f;", "G", "(Landroidx/camera/core/f$a;)Landroidx/camera/core/f;", "X", "", "K", "()I", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "D", "d0", "b0", "Ljava/util/concurrent/ExecutorService;", "b", "Ljava/util/concurrent/ExecutorService;", "cameraExecutor", "Landroidx/camera/lifecycle/e;", "c", "Landroidx/camera/lifecycle/e;", "cameraProvider", "d", "I", "aspectRatio", "", "e", "Z", "isScanStarted", "Lc/c;", "", "kotlin.jvm.PlatformType", "f", "Lc/c;", "requestPermissionLauncher", "J", "()Landroidx/camera/core/f$a;", "Landroidx/camera/view/PreviewView;", "M", "()Landroidx/camera/view/PreviewView;", "previewView", "Lkotlin/Function0;", "L", "()LKa/a;", "onPermissionCancelListener", "g", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class j extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ExecutorService cameraExecutor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private e cameraProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int aspectRatio;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isScanStarted;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final c<String> requestPermissionLauncher;

    /* JADX INFO: compiled from: ScanFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"oa/j$b", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Landroid/view/ScaleGestureDetector;", "detector", "", "onScale", "(Landroid/view/ScaleGestureDetector;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        final /* synthetic */ i a;

        b(i iVar) {
            this.a = iVar;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            C1346t.f(detector, "detector");
            q0 q0Var = (q0) this.a.b().l().e();
            this.a.a().c(detector.getScaleFactor() * (q0Var != null ? q0Var.d() : 1.0f));
            return true;
        }
    }

    public j() {
        c<String> cVarRegisterForActivityResult = registerForActivityResult(new d.c(), new c.b() { // from class: oa.c
            public final void a(Object obj) {
                j.N(this.a, (Boolean) obj);
            }
        });
        C1346t.e(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = cVarRegisterForActivityResult;
    }

    private final p F() {
        p pVarA = new p.a().b(1).a();
        C1346t.e(pVarA, "build(...)");
        return pVarA;
    }

    private final f G(f.a analyzer) {
        f fVarC = new f.c().f(0).j(1).m(this.aspectRatio).c();
        ExecutorService executorService = this.cameraExecutor;
        if (executorService == null) {
            C1346t.w("cameraExecutor");
            executorService = null;
        }
        fVarC.k0(executorService, analyzer);
        C1346t.e(fVarC, "also(...)");
        return fVarC;
    }

    private final X H() {
        X xC = new X.a().j(this.aspectRatio).c();
        xC.j0(M().getSurfaceProvider());
        C1346t.e(xC, "also(...)");
        return xC;
    }

    private final int K() {
        int measuredWidth = M().getMeasuredWidth();
        int measuredHeight = M().getMeasuredHeight();
        double dMax = ((double) Math.max(measuredWidth, measuredHeight)) / ((double) Math.min(measuredWidth, measuredHeight));
        return Math.abs(dMax - 1.3333333333333333d) <= Math.abs(dMax - 1.7777777777777777d) ? 0 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(j jVar, Boolean isGranted) {
        C1346t.f(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            jVar.b0();
        } else {
            jVar.X();
        }
    }

    private final void O(Context context) {
        try {
            e eVar = this.cameraProvider;
            e eVar2 = null;
            if (eVar == null) {
                C1346t.w("cameraProvider");
                eVar = null;
            }
            eVar.z();
            e eVar3 = this.cameraProvider;
            if (eVar3 == null) {
                C1346t.w("cameraProvider");
            } else {
                eVar2 = eVar3;
            }
            m viewLifecycleOwner = getViewLifecycleOwner();
            C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            P(context, eVar2.n(viewLifecycleOwner, F(), new o0[]{H(), G(J())}));
        } catch (Exception unused) {
            u activity = getActivity();
            if (activity != null) {
                R(activity);
            }
            a.a().d(new Exception(O.b(j.class).getSimpleName() + " - CameraProvider bindToLifecycle failed."));
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void P(Context context, i camera) {
        final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new b(camera));
        M().setOnTouchListener(new View.OnTouchListener() { // from class: oa.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return j.Q(scaleGestureDetector, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(ScaleGestureDetector scaleGestureDetector, View view, MotionEvent motionEvent) {
        scaleGestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    private final void R(final u uVar) {
        Y yB = Y.INSTANCE.b(new l() { // from class: oa.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return j.S(uVar, (Y.a) obj);
            }
        });
        yB.f0(new Ka.a() { // from class: oa.h
            @Override // Ka.a
            public final Object invoke() {
                return j.V(uVar);
            }
        });
        FragmentManager supportFragmentManager = uVar.getSupportFragmentManager();
        C1346t.e(supportFragmentManager, "getSupportFragmentManager(...)");
        yB.h0(supportFragmentManager, "CAMERA_ACCESS_FAILED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(u uVar, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(uVar.getString(R.string.label_error_camera_is_unavailable));
        build.c(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(u uVar) {
        uVar.finish();
        return G.a;
    }

    private final void X() {
        final u activity = getActivity();
        if (activity != null) {
            Y yB = Y.INSTANCE.b(new l() { // from class: oa.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return j.Y(this.a, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: oa.e
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return j.Z(activity, (String) obj);
                }
            });
            yB.f0(new Ka.a() { // from class: oa.f
                @Override // Ka.a
                public final Object invoke() {
                    return j.a0(this.a);
                }
            });
            yB.N(activity.getSupportFragmentManager(), "CAMERA_ACCESS_FAILED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(j jVar, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(jVar.getString(R.string.label_error_camera_permission_denied));
        build.c(true);
        String string = jVar.getString(R.string.label_to_setting);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(u uVar, String str) {
        C1346t.f(str, "<unused var>");
        S.a(uVar);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(j jVar) {
        jVar.L().invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(j jVar, Context context) {
        jVar.O(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(j jVar) {
        e eVar = jVar.cameraProvider;
        if (eVar == null) {
            C1346t.w("cameraProvider");
            eVar = null;
        }
        eVar.z();
    }

    public final void D() {
        Context context = getContext();
        if (context == null || !C1936n.l(context, "android.permission.CAMERA")) {
            this.requestPermissionLauncher.a("android.permission.CAMERA");
        } else {
            b0();
        }
    }

    public abstract f.a J();

    public abstract Ka.a<G> L();

    public abstract PreviewView M();

    public void b0() {
        final Context context;
        if (this.isScanStarted || (context = getContext()) == null) {
            return;
        }
        com.google.common.util.concurrent.f fVarB = e.i.b(context);
        this.cameraProvider = (e) fVarB.get();
        fVarB.b(new Runnable() { // from class: oa.b
            @Override // java.lang.Runnable
            public final void run() {
                j.c0(this.a, context);
            }
        }, androidx.core.content.a.f(context));
        this.isScanStarted = true;
    }

    public final void d0() {
        if (this.isScanStarted) {
            M().post(new Runnable() { // from class: oa.a
                @Override // java.lang.Runnable
                public final void run() {
                    j.e0(this.a);
                }
            });
            this.isScanStarted = false;
        }
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        D();
    }

    public void onStop() {
        super/*androidx.fragment.app.Fragment*/.onStop();
        d0();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.cameraExecutor = Executors.newSingleThreadExecutor();
        this.aspectRatio = K();
    }
}
