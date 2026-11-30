package z60;

import ae0.f;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import vd0.q;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
public final class a extends Fragment implements TextureView.SurfaceTextureListener, c70.a, TraceFieldInterface {
    private static final String TAG = "a";
    public Trace _nr_trace;
    private d70.a ambientLightManager;
    private ImageView barcodeScanAreaView;
    private d70.b beepManager;
    private a70.c cameraManager;
    Map<vd0.e, ?> decodeHints;
    private final c70.b errorHandler = new C0081a();
    private boolean flashOff;
    private z60.b handler;
    private boolean hasSurface;
    private e inactivityTimer;
    private boolean isTorchControlManual;
    private int previewHeight;
    private int previewWidth;
    private c70.c scanAreaManager;
    private c70.d scanCallback;
    private ImageButton scannerTorchIcon;
    private TextureView textureView;
    private String torchIconOffDescription;
    private String torchIconOnDescription;

    /* JADX INFO: renamed from: z60.a$a, reason: collision with other inner class name */
    class C0081a implements c70.b {
        C0081a() {
        }

        @Override // c70.b
        public void a(Throwable th) {
            a.this.A2(th);
        }

        @Override // c70.b
        public void b(Throwable th) {
            a.this.C2(th);
        }

        @Override // c70.b
        public void c() {
            a.this.B2();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            aVar.flashOff = !aVar.flashOff;
            a.this.I2();
        }
    }

    @Deprecated
    public a() {
    }

    private void G2() {
        LogInstrumentation.i(TAG, "*** INFO *** stopAndReleaseResources()");
        if (this.isTorchControlManual) {
            this.flashOff = false;
        }
        z60.b bVar = this.handler;
        if (bVar != null) {
            bVar.b();
            this.handler = null;
        }
        this.inactivityTimer.f();
        this.ambientLightManager.b();
        this.beepManager.close();
        this.cameraManager.b();
    }

    private void H2() {
        if (!this.hasSurface) {
            this.textureView.setSurfaceTextureListener(null);
        }
        G2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I2() {
        if (this.isTorchControlManual) {
            this.scannerTorchIcon.setContentDescription(this.flashOff ? this.torchIconOffDescription : this.torchIconOnDescription);
            this.scannerTorchIcon.setSelected(this.flashOff);
            this.cameraManager.m(this.flashOff);
        }
    }

    private void s2(Rect rect) {
        int iWidth = rect.width();
        ViewGroup.LayoutParams layoutParams = this.barcodeScanAreaView.getLayoutParams();
        if (layoutParams.width != iWidth) {
            layoutParams.width = iWidth;
            this.barcodeScanAreaView.requestLayout();
        }
    }

    private static void t2(Canvas canvas, Paint paint, s sVar, s sVar2, float f) {
        if (sVar == null || sVar2 == null) {
            return;
        }
        canvas.drawLine(f * sVar.c(), f * sVar.d(), f * sVar2.c(), f * sVar2.d(), paint);
    }

    private void u2(Bitmap bitmap, float f, q qVar) {
        s[] sVarArrE = qVar.e();
        if (sVarArrE == null || sVarArrE.length <= 0) {
            return;
        }
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(ae0.a.a));
        if (sVarArrE.length == 2) {
            paint.setStrokeWidth(4.0f);
            t2(canvas, paint, sVarArrE[0], sVarArrE[1], f);
            return;
        }
        if (sVarArrE.length == 4 && (qVar.b() == vd0.a.UPC_A || qVar.b() == vd0.a.EAN_13)) {
            t2(canvas, paint, sVarArrE[0], sVarArrE[1], f);
            t2(canvas, paint, sVarArrE[2], sVarArrE[3], f);
            return;
        }
        paint.setStrokeWidth(10.0f);
        for (s sVar : sVarArrE) {
            if (sVar != null) {
                canvas.drawPoint(sVar.c() * f, sVar.d() * f, paint);
            }
        }
    }

    private void v2() {
        G2();
        c70.d dVar = this.scanCallback;
        if (dVar != null) {
            dVar.onScanError(new Throwable("Unknown Error!"));
        }
    }

    private void w2(TextureView textureView, int i, int i2) {
        if (textureView == null) {
            throw new IllegalStateException("No SurfaceHolder provided");
        }
        if (this.cameraManager.h()) {
            LogInstrumentation.w(TAG, "initCamera() while already open -- late SurfaceView callback?");
            return;
        }
        try {
            this.cameraManager.i(getActivity(), textureView, i, i2);
            if (this.handler == null) {
                this.handler = new z60.b(this, this.errorHandler, this.decodeHints, this.cameraManager);
            }
        } catch (IOException e) {
            A2(e);
        } catch (RuntimeException e2) {
            LogInstrumentation.w(TAG, "Unexpected error initializing camera", e2);
            C2(e2);
        }
    }

    private void x2() throws IllegalArgumentException {
        s2(this.scanAreaManager.a(new Point(this.previewWidth, this.previewHeight)));
        w2(this.textureView, this.previewWidth, this.previewHeight);
        if (this.cameraManager.g()) {
            I2();
        } else {
            this.scannerTorchIcon.setVisibility(8);
            this.isTorchControlManual = false;
        }
        Matrix matrixE = this.cameraManager.e(this.previewWidth, this.previewHeight);
        if (matrixE != null) {
            this.textureView.setTransform(matrixE);
        }
        D2();
    }

    public static a y2() {
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putBoolean("preferences_play_beep", true);
        bundle.putBoolean("preferences_auto_focus", true);
        bundle.putBoolean("preferences_disable_continuous_focus", true);
        bundle.putInt("SCANNER_TIME_OUT_IN_SECONDS", 90);
        aVar.setArguments(bundle);
        return aVar;
    }

    void A2(Throwable th) {
        if (this.scanCallback != null) {
            LogInstrumentation.e(TAG, "*** ERROR ***  The camera hardware failed to open!");
            z2();
            this.scanCallback.onScanError(th);
        }
    }

    void B2() {
        if (this.scanCallback != null) {
            LogInstrumentation.i(TAG, "*** INFO ***  Scanner timed out without detecting a valid barcode!");
            z2();
            this.scanCallback.onScanTimeOut();
        }
    }

    void C2(Throwable th) {
        if (this.scanCallback != null) {
            LogInstrumentation.e(TAG, "*** ERROR ***  The camera failed to complete an operation!");
            z2();
            this.scanCallback.onScanError(th);
        }
    }

    public void D2() {
        this.inactivityTimer.g();
        this.ambientLightManager.a(this.cameraManager);
        z60.b bVar = this.handler;
        if (bVar != null) {
            bVar.sendEmptyMessage(ae0.c.i);
        }
    }

    public void E2(c70.c cVar) {
        this.scanAreaManager = cVar;
    }

    public void F2(c70.d dVar) {
        this.scanCallback = dVar;
    }

    @Override // c70.a
    public a70.c getCameraManager() {
        return this.cameraManager;
    }

    @Override // c70.a
    public Handler getHandler() {
        return this.handler;
    }

    @Override // c70.a
    public void n0(q qVar, Bitmap bitmap, float f) {
        c70.d dVar;
        this.inactivityTimer.f();
        this.ambientLightManager.b();
        boolean z = bitmap != null;
        if (z) {
            this.beepManager.b();
            u2(bitmap, f, qVar);
        }
        if (!z || (dVar = this.scanCallback) == null) {
            return;
        }
        dVar.onScanSuccess(qVar, bitmap);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "CaptureFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CaptureFragment#onCreateView", (ArrayList) null);
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Bundle arguments = getArguments();
        r activity = getActivity();
        activity.getWindow().addFlags(128);
        View viewInflate = layoutInflater.inflate(ae0.d.a, viewGroup, false);
        this.textureView = (TextureView) viewInflate.findViewById(ae0.c.f);
        this.barcodeScanAreaView = (ImageView) viewInflate.findViewById(ae0.c.j);
        this.scannerTorchIcon = (ImageButton) viewInflate.findViewById(ae0.c.k);
        this.hasSurface = false;
        this.inactivityTimer = new e(this.errorHandler, arguments.getInt("SCANNER_TIME_OUT_IN_SECONDS", 90));
        this.beepManager = new d70.b(activity, arguments);
        this.ambientLightManager = new d70.a(activity, arguments);
        this.isTorchControlManual = a70.d.MANUAL == a70.d.readPref(arguments);
        this.torchIconOnDescription = arguments.getString("FLASH_ON_DESCRIPTION", getString(f.b));
        this.torchIconOffDescription = arguments.getString("FLASH_OFF_DESCRIPTION", getString(f.a));
        if (this.isTorchControlManual) {
            this.scannerTorchIcon.setOnClickListener(new b());
        } else {
            this.scannerTorchIcon.setVisibility(8);
        }
        if (this.scanAreaManager == null) {
            this.scanAreaManager = new d70.d();
        }
        this.cameraManager = new a70.c(this.scanAreaManager, arguments);
        if (this.scanAreaManager.c()) {
            this.barcodeScanAreaView.setVisibility(0);
            this.barcodeScanAreaView.setImageResource(this.scanAreaManager.d());
        } else {
            this.barcodeScanAreaView.setVisibility(8);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroyView() {
        this.inactivityTimer.h();
        this.barcodeScanAreaView.setImageDrawable(null);
        super.onDestroyView();
    }

    public void onPause() {
        LogInstrumentation.i(TAG, "*** INFO *** onPause()");
        H2();
        super.onPause();
    }

    public void onResume() {
        LogInstrumentation.i(TAG, "*** INFO *** onResume()");
        super.onResume();
        if (this.hasSurface) {
            try {
                x2();
            } catch (IllegalArgumentException unused) {
                v2();
                return;
            }
        } else {
            this.textureView.setSurfaceTextureListener(this);
        }
        this.beepManager.i();
        this.ambientLightManager.a(this.cameraManager);
        this.inactivityTimer.g();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture == null) {
            LogInstrumentation.e(TAG, "*** WARNING *** onSurfaceTextureAvailable() gave us a null surface!");
        }
        LogInstrumentation.i(TAG, "*** INFO *** onSurfaceTextureAvailable(" + i + VirtualQueueConstants.COMMA + i2 + ")");
        if (this.hasSurface) {
            return;
        }
        this.hasSurface = true;
        this.previewHeight = i2;
        this.previewWidth = i;
        try {
            x2();
        } catch (IllegalArgumentException unused) {
            v2();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        LogInstrumentation.i(TAG, "*** INFO *** onSurfaceTextureDestroyed()");
        H2();
        this.hasSurface = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        LogInstrumentation.i(TAG, "*** INFO *** onSurfaceTextureSizeChanged(" + i + VirtualQueueConstants.COMMA + i2 + ")");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void z2() {
        this.inactivityTimer.f();
        this.ambientLightManager.b();
        z60.b bVar = this.handler;
        if (bVar != null) {
            bVar.sendEmptyMessage(ae0.c.e);
        }
    }
}
