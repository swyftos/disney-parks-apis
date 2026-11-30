package com.disney.wdpro.paymentsui.barcodescanner;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import i30.k;
import i30.r;
import j30.g;
import j30.i;
import j30.j;
import j30.l;
import j30.m;
import j30.n;
import j30.o;
import j30.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class CameraPreview extends ViewGroup {
    private static final String TAG = "CameraPreview";
    private g cameraInstance;
    private i cameraSettings;
    private k containerSize;
    private k currentSurfaceSize;
    private m displayConfiguration;
    private final f fireState;
    private Rect framingRect;
    private k framingRectSize;
    private double marginFraction;
    private int openedOrientation;
    private boolean previewActive;
    private Rect previewFramingRect;
    private q previewScalingStrategy;
    private k previewSize;
    private i30.q rotationCallback;
    private r rotationListener;
    private final Handler.Callback stateCallback;
    private Handler stateHandler;
    private List<f> stateListeners;
    private final SurfaceHolder.Callback surfaceCallback;
    private Rect surfaceRect;
    private SurfaceView surfaceView;
    private TextureView textureView;
    private boolean torchOn;
    private boolean useTextureView;
    private WindowManager windowManager;

    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            CameraPreview.this.currentSurfaceSize = new k(i, i2);
            CameraPreview.this.C();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    @Instrumented
    class b implements SurfaceHolder.Callback {
        b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (surfaceHolder == null) {
                LogInstrumentation.e(CameraPreview.TAG, "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            CameraPreview.this.currentSurfaceSize = new k(i2, i3);
            CameraPreview.this.C();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            CameraPreview.this.currentSurfaceSize = null;
        }
    }

    class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == pm.f.zxing_prewiew_size_ready) {
                CameraPreview.this.w((k) message.obj);
                return true;
            }
            if (i != pm.f.zxing_camera_error) {
                if (i != pm.f.zxing_camera_closed) {
                    return false;
                }
                CameraPreview.this.fireState.b();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!CameraPreview.this.r()) {
                return false;
            }
            CameraPreview.this.u();
            CameraPreview.this.fireState.c(exc);
            return false;
        }
    }

    class d implements i30.q {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            CameraPreview.this.z();
        }

        @Override // i30.q
        public void a(int i) {
            CameraPreview.this.stateHandler.postDelayed(new Runnable() { // from class: com.disney.wdpro.paymentsui.barcodescanner.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c();
                }
            }, 250L);
        }
    }

    class e implements f {
        e() {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void a() {
            Iterator it = CameraPreview.this.stateListeners.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a();
            }
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void b() {
            Iterator it = CameraPreview.this.stateListeners.iterator();
            while (it.hasNext()) {
                ((f) it.next()).b();
            }
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void c(Exception exc) {
            Iterator it = CameraPreview.this.stateListeners.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(exc);
            }
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void d() {
            Iterator it = CameraPreview.this.stateListeners.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d();
            }
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void e() {
            Iterator it = CameraPreview.this.stateListeners.iterator();
            while (it.hasNext()) {
                ((f) it.next()).e();
            }
        }
    }

    public interface f {
        void a();

        void b();

        void c(Exception exc);

        void d();

        void e();
    }

    public CameraPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.useTextureView = false;
        this.previewActive = false;
        this.openedOrientation = -1;
        this.stateListeners = new ArrayList();
        this.cameraSettings = new i();
        this.framingRect = null;
        this.previewFramingRect = null;
        this.framingRectSize = null;
        this.marginFraction = 0.1d;
        this.previewScalingStrategy = null;
        this.torchOn = false;
        this.surfaceCallback = new b();
        this.stateCallback = new c();
        this.rotationCallback = new d();
        this.fireState = new e();
        p(context, attributeSet, 0, 0);
    }

    private void A() {
        if (this.useTextureView) {
            TextureView textureView = new TextureView(getContext());
            this.textureView = textureView;
            textureView.setSurfaceTextureListener(D());
            addView(this.textureView);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.surfaceView = surfaceView;
        surfaceView.getHolder().addCallback(this.surfaceCallback);
        addView(this.surfaceView);
    }

    private void B(j jVar) {
        if (this.previewActive || this.cameraInstance == null) {
            return;
        }
        LogInstrumentation.i(TAG, "Starting preview");
        this.cameraInstance.z(jVar);
        this.cameraInstance.B();
        this.previewActive = true;
        x();
        this.fireState.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        Rect rect;
        k kVar = this.currentSurfaceSize;
        if (kVar == null || this.previewSize == null || (rect = this.surfaceRect) == null) {
            return;
        }
        if (this.surfaceView != null && kVar.equals(new k(rect.width(), this.surfaceRect.height()))) {
            B(new j(this.surfaceView.getHolder()));
            return;
        }
        TextureView textureView = this.textureView;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.previewSize != null) {
            this.textureView.setTransform(l(new k(this.textureView.getWidth(), this.textureView.getHeight()), this.previewSize));
        }
        B(new j(this.textureView.getSurfaceTexture()));
    }

    @TargetApi(14)
    private TextureView.SurfaceTextureListener D() {
        return new a();
    }

    private int getDisplayRotation() {
        return this.windowManager.getDefaultDisplay().getRotation();
    }

    private void j() {
        k kVar;
        m mVar;
        k kVar2 = this.containerSize;
        if (kVar2 == null || (kVar = this.previewSize) == null || (mVar = this.displayConfiguration) == null) {
            this.previewFramingRect = null;
            this.framingRect = null;
            this.surfaceRect = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
        int i = kVar.width;
        int i2 = kVar.height;
        int i3 = kVar2.width;
        int i4 = kVar2.height;
        Rect rectD = mVar.d(kVar);
        if (rectD.width() <= 0 || rectD.height() <= 0) {
            return;
        }
        this.surfaceRect = rectD;
        this.framingRect = k(new Rect(0, 0, i3, i4), this.surfaceRect);
        Rect rect = new Rect(this.framingRect);
        Rect rect2 = this.surfaceRect;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i) / this.surfaceRect.width(), (rect.top * i2) / this.surfaceRect.height(), (rect.right * i) / this.surfaceRect.width(), (rect.bottom * i2) / this.surfaceRect.height());
        this.previewFramingRect = rect3;
        if (rect3.width() > 0 && this.previewFramingRect.height() > 0) {
            this.fireState.a();
            return;
        }
        this.previewFramingRect = null;
        this.framingRect = null;
        LogInstrumentation.w(TAG, "Preview frame is too small");
    }

    private void m(k kVar) {
        this.containerSize = kVar;
        g gVar = this.cameraInstance;
        if (gVar == null || gVar.n() != null) {
            return;
        }
        m mVar = new m(getDisplayRotation(), kVar);
        this.displayConfiguration = mVar;
        mVar.e(getPreviewScalingStrategy());
        this.cameraInstance.x(this.displayConfiguration);
        this.cameraInstance.m();
        boolean z = this.torchOn;
        if (z) {
            this.cameraInstance.A(z);
        }
    }

    private void o() {
        if (this.cameraInstance != null) {
            LogInstrumentation.w(TAG, "initCamera called twice");
            return;
        }
        g gVarN = n();
        this.cameraInstance = gVarN;
        gVarN.y(this.stateHandler);
        this.cameraInstance.u();
        this.openedOrientation = getDisplayRotation();
    }

    private void p(Context context, AttributeSet attributeSet, int i, int i2) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        q(attributeSet);
        this.windowManager = (WindowManager) context.getSystemService("window");
        this.stateHandler = new Handler(this.stateCallback);
        this.rotationListener = new r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(k kVar) {
        this.previewSize = kVar;
        if (this.containerSize != null) {
            j();
            requestLayout();
            C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (!r() || getDisplayRotation() == this.openedOrientation) {
            return;
        }
        u();
        y();
    }

    public g getCameraInstance() {
        return this.cameraInstance;
    }

    public i getCameraSettings() {
        return this.cameraSettings;
    }

    public Rect getFramingRect() {
        return this.framingRect;
    }

    public k getFramingRectSize() {
        return this.framingRectSize;
    }

    public double getMarginFraction() {
        return this.marginFraction;
    }

    public Rect getPreviewFramingRect() {
        return this.previewFramingRect;
    }

    public q getPreviewScalingStrategy() {
        q qVar = this.previewScalingStrategy;
        if (qVar != null) {
            return qVar;
        }
        return this.textureView != null ? new l() : new n();
    }

    public k getPreviewSize() {
        return this.previewSize;
    }

    public void i(f fVar) {
        this.stateListeners.add(fVar);
    }

    protected Rect k(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.framingRectSize != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.framingRectSize.width) / 2), Math.max(0, (rect3.height() - this.framingRectSize.height) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.marginFraction, ((double) rect3.height()) * this.marginFraction);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    protected Matrix l(k kVar, k kVar2) {
        float f2;
        float f3 = kVar.width / kVar.height;
        float f4 = kVar2.width / kVar2.height;
        float f5 = 1.0f;
        if (f3 < f4) {
            float f6 = f4 / f3;
            f2 = 1.0f;
            f5 = f6;
        } else {
            f2 = f3 / f4;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f5, f2);
        int i = kVar.width;
        int i2 = kVar.height;
        matrix.postTranslate((i - (i * f5)) / 2.0f, (i2 - (i2 * f2)) / 2.0f);
        return matrix;
    }

    protected g n() {
        g gVar = new g(getContext());
        gVar.w(this.cameraSettings);
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        A();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m(new k(i3 - i, i4 - i2));
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView == null) {
            TextureView textureView = this.textureView;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.surfaceRect;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.torchOn);
        return bundle;
    }

    protected void q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, pm.l.zxing_camera_preview);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(pm.l.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(pm.l.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.framingRectSize = new k(dimension, dimension2);
        }
        this.useTextureView = typedArrayObtainStyledAttributes.getBoolean(pm.l.zxing_camera_preview_zxing_use_texture_view, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(pm.l.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if (integer == 1) {
            this.previewScalingStrategy = new l();
        } else if (integer == 2) {
            this.previewScalingStrategy = new n();
        } else if (integer == 3) {
            this.previewScalingStrategy = new o();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    protected boolean r() {
        return this.cameraInstance != null;
    }

    public boolean s() {
        g gVar = this.cameraInstance;
        return gVar == null || gVar.p();
    }

    public void setCameraSettings(i iVar) {
        this.cameraSettings = iVar;
    }

    public void setFramingRectSize(k kVar) {
        this.framingRectSize = kVar;
    }

    public void setMarginFraction(double d2) {
        if (d2 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.marginFraction = d2;
    }

    public void setPreviewScalingStrategy(q qVar) {
        this.previewScalingStrategy = qVar;
    }

    public void setTorch(boolean z) {
        this.torchOn = z;
        g gVar = this.cameraInstance;
        if (gVar != null) {
            gVar.A(z);
        }
    }

    public void setUseTextureView(boolean z) {
        this.useTextureView = z;
    }

    public boolean t() {
        return this.previewActive;
    }

    public void u() {
        TextureView textureView;
        SurfaceView surfaceView;
        i30.m.a();
        LogInstrumentation.d(TAG, "pause()");
        this.openedOrientation = -1;
        g gVar = this.cameraInstance;
        if (gVar != null) {
            gVar.l();
            this.cameraInstance = null;
            this.previewActive = false;
        } else {
            this.stateHandler.sendEmptyMessage(pm.f.zxing_camera_closed);
        }
        if (this.currentSurfaceSize == null && (surfaceView = this.surfaceView) != null) {
            surfaceView.getHolder().removeCallback(this.surfaceCallback);
        }
        if (this.currentSurfaceSize == null && (textureView = this.textureView) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.containerSize = null;
        this.previewSize = null;
        this.previewFramingRect = null;
        this.rotationListener.f();
        this.fireState.d();
    }

    public void v() {
        g cameraInstance = getCameraInstance();
        u();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.p() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    protected void x() {
    }

    public void y() {
        i30.m.a();
        LogInstrumentation.d(TAG, "resume()");
        o();
        if (this.currentSurfaceSize != null) {
            C();
        } else {
            SurfaceView surfaceView = this.surfaceView;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.surfaceCallback);
            } else {
                TextureView textureView = this.textureView;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        D().onSurfaceTextureAvailable(this.textureView.getSurfaceTexture(), this.textureView.getWidth(), this.textureView.getHeight());
                    } else {
                        this.textureView.setSurfaceTextureListener(D());
                    }
                }
            }
        }
        requestLayout();
        this.rotationListener.e(getContext(), this.rotationCallback);
    }
}
