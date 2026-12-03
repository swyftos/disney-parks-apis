package K8;

import Ka.l;
import Ka.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.camera.core.f;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.m;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import u.X;
import u.i;
import u.o0;
import u.p;
import u.q0;

/* JADX INFO: compiled from: OlcCameraXCaptureManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001/\u0018\u0000 \u00192\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0017\u001a\u00020\u00112\u001e\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u000f2\u0016\u0010\u0016\u001a\u0012\u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\u00110\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"LK8/e;", "", "Landroid/content/Context;", "context", "Landroidx/lifecycle/m;", "lifecycleOwner", "Landroidx/camera/view/PreviewView;", "previewView", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/m;Landroidx/camera/view/PreviewView;)V", "", "width", "height", "e", "(II)I", "Lkotlin/Function3;", "", "Lza/G;", "onCaptured", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onCameraAccessFailed", "f", "(LKa/q;LKa/l;)V", "i", "()V", "a", "Landroid/content/Context;", "b", "Landroidx/lifecycle/m;", "c", "Landroidx/camera/view/PreviewView;", "Lu/i;", "d", "Lu/i;", "camera", "Landroidx/camera/lifecycle/e;", "Landroidx/camera/lifecycle/e;", "cameraProvider", "Lu/X;", "Lu/X;", "previewUseCase", "Landroidx/camera/core/f;", "g", "Landroidx/camera/core/f;", "analysisUseCase", "K8/e$b", "h", "LK8/e$b;", "listener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final m lifecycleOwner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PreviewView previewView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private i camera;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private androidx.camera.lifecycle.e cameraProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private X previewUseCase;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private f analysisUseCase;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final b listener;

    /* JADX INFO: compiled from: OlcCameraXCaptureManager.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"K8/e$b", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Landroid/view/ScaleGestureDetector;", "detector", "", "onScale", "(Landroid/view/ScaleGestureDetector;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        b() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            C1346t.f(detector, "detector");
            i iVar = e.this.camera;
            if (iVar == null) {
                return true;
            }
            q0 q0Var = (q0) iVar.b().l().e();
            iVar.a().c(detector.getScaleFactor() * (q0Var != null ? q0Var.d() : 1.0f));
            return true;
        }
    }

    public e(Context context, m lifecycleOwner, PreviewView previewView) {
        C1346t.f(context, "context");
        C1346t.f(lifecycleOwner, "lifecycleOwner");
        C1346t.f(previewView, "previewView");
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.previewView = previewView;
        this.listener = new b();
    }

    private final int e(int width, int height) {
        double dMax = ((double) Math.max(width, height)) / ((double) Math.min(width, height));
        return Math.abs(dMax - 1.3333333333333333d) <= Math.abs(dMax - 1.7777777777777777d) ? 0 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(ScaleGestureDetector scaleGestureDetector, View view, MotionEvent motionEvent) {
        scaleGestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(e eVar, com.google.common.util.concurrent.f fVar, int i, l lVar, q qVar, Executor executor) {
        eVar.cameraProvider = (androidx.camera.lifecycle.e) fVar.get();
        X xC = new X.a().j(i).c();
        C1346t.e(xC, "build(...)");
        xC.j0(eVar.previewView.getSurfaceProvider());
        eVar.previewUseCase = xC;
        a aVar = new a();
        aVar.c(qVar);
        f fVarC = new f.c().j(1).m(i).c();
        C1346t.e(fVarC, "build(...)");
        fVarC.k0(executor, aVar);
        eVar.analysisUseCase = fVarC;
        androidx.camera.lifecycle.e eVar2 = eVar.cameraProvider;
        o0 o0Var = null;
        if (eVar2 == null) {
            C1346t.w("cameraProvider");
            eVar2 = null;
        }
        eVar2.z();
        try {
            androidx.camera.lifecycle.e eVar3 = eVar.cameraProvider;
            if (eVar3 == null) {
                C1346t.w("cameraProvider");
                eVar3 = null;
            }
            m mVar = eVar.lifecycleOwner;
            p DEFAULT_BACK_CAMERA = p.d;
            C1346t.e(DEFAULT_BACK_CAMERA, "DEFAULT_BACK_CAMERA");
            X x = eVar.previewUseCase;
            if (x == null) {
                C1346t.w("previewUseCase");
                x = null;
            }
            o0 o0Var2 = eVar.analysisUseCase;
            if (o0Var2 == null) {
                C1346t.w("analysisUseCase");
            } else {
                o0Var = o0Var2;
            }
            eVar.camera = eVar3.n(mVar, DEFAULT_BACK_CAMERA, new o0[]{x, o0Var});
        } catch (IllegalArgumentException e) {
            lVar.invoke(e);
        } catch (IllegalStateException e2) {
            lVar.invoke(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(e eVar) {
        androidx.camera.lifecycle.e eVar2 = eVar.cameraProvider;
        o0 o0Var = null;
        if (eVar2 == null) {
            C1346t.w("cameraProvider");
            eVar2 = null;
        }
        o0 o0Var2 = eVar.analysisUseCase;
        if (o0Var2 == null) {
            C1346t.w("analysisUseCase");
        } else {
            o0Var = o0Var2;
        }
        eVar2.y(new o0[]{o0Var});
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void f(final q<? super byte[], ? super Integer, ? super Integer, G> onCaptured, final l<? super Exception, G> onCameraAccessFailed) {
        C1346t.f(onCaptured, "onCaptured");
        C1346t.f(onCameraAccessFailed, "onCameraAccessFailed");
        final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(this.context, this.listener);
        this.previewView.setOnTouchListener(new View.OnTouchListener() { // from class: K8.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return e.g(scaleGestureDetector, view, motionEvent);
            }
        });
        final int iE = e(this.previewView.getMeasuredWidth(), this.previewView.getMeasuredHeight());
        final Executor executorF = androidx.core.content.a.f(this.context);
        C1346t.e(executorF, "getMainExecutor(...)");
        final com.google.common.util.concurrent.f fVarB = androidx.camera.lifecycle.e.i.b(this.context);
        fVarB.b(new Runnable() { // from class: K8.c
            @Override // java.lang.Runnable
            public final void run() {
                e.h(this.a, fVarB, iE, onCameraAccessFailed, onCaptured, executorF);
            }
        }, executorF);
    }

    public final void i() {
        this.previewView.post(new Runnable() { // from class: K8.d
            @Override // java.lang.Runnable
            public final void run() {
                e.j(this.a);
            }
        });
    }
}
