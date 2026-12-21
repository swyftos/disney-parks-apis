package com.microblink.blinkcard.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.AndroidException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.microblink.blinkcard.hardware.SuccessCallback;
import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.hardware.orientation.OrientationChangeListener;
import com.microblink.blinkcard.secured.IIlIlIIlll;
import com.microblink.blinkcard.secured.IIllIIllll;
import com.microblink.blinkcard.secured.IIllllIIlI;
import com.microblink.blinkcard.secured.IlIIllIlII;
import com.microblink.blinkcard.secured.IllIllIllI;
import com.microblink.blinkcard.secured.IlllllIIIl;
import com.microblink.blinkcard.secured.IlllllIIll;
import com.microblink.blinkcard.secured.lIIIIIllIl;
import com.microblink.blinkcard.secured.lIlIllIIll;
import com.microblink.blinkcard.secured.llIIllllIl;
import com.microblink.blinkcard.secured.llIlIIIIIl;
import com.microblink.blinkcard.secured.llIllIlIll;
import com.microblink.blinkcard.secured.llIllllIIl;
import com.microblink.blinkcard.secured.lllIIlIlII;
import com.microblink.blinkcard.secured.lllIlIlIIl;
import com.microblink.blinkcard.secured.lllIllIIll;
import com.microblink.blinkcard.secured.llllIllllI;
import com.microblink.blinkcard.secured.lllllIIIlI;
import com.microblink.blinkcard.secured.lllllIlIll;
import com.microblink.blinkcard.secured.llllllIllI;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.exception.CalledFromWrongThreadException;
import com.microblink.blinkcard.view.exception.NonLandscapeOrientationNotSupportedException;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.microblink.blinkcard.view.surface.CameraSurface;
import com.microblink.blinkcard.view.surface.ICameraView;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class BaseCameraView extends ViewGroup {
    private VisiblePartUpdateListener IIIIIIIIII;
    private boolean IIIllIlIIl;
    protected int IIlIIIllIl;
    private boolean IIlIlIIlll;
    private float IIlIlllIIl;
    private RectF IlIIIIIlll;
    private int IlIIlIIIII;
    private llIlIIIIIl IlIIlllIIl;
    private OrientationAllowedListener IlIlIIllll;
    private final Handler IlIlIlIIlI;
    protected boolean IlIllIlIIl;
    protected boolean IlIllIlllI;
    protected Orientation IlIlllllII;
    protected View IllIIIIllI;
    protected llIIllllIl IllIIIllII;
    protected OrientationChangeListener IllIIlIIII;
    private boolean IlllIIIllI;
    protected boolean lIIIIIlIlI;
    protected CameraAspectMode lIIIIIllll;
    private boolean lIIIlIIllI;
    protected int lIlIIIIlIl;
    private Orientation lIlIIlIIll;
    private final lIIIIIllIl lIllIIlIIl;
    private llIllIlIll lIlllIlIlI;
    protected CameraViewState llIIIlllll;
    protected final ConcurrentLinkedQueue llIIlIIIll;
    protected OnActivityFlipListener llIIlIIlll;
    protected CameraEventsListener llIIlIlIIl;
    private RectF[] llIlIlIlIl;
    private OnSizeChangedListener llIllIIlll;
    protected float lllIIIlIlI;
    private int lllIIlIIlI;
    protected boolean lllIlIlIIl;
    private ShakeCallback lllllIlIll;

    /* JADX INFO: compiled from: line */
    public abstract class BaseCameraListener implements IlllllIIIl {
        final /* synthetic */ RecognizerRunnerView llIIlIlIIl;

        protected BaseCameraListener(RecognizerRunnerView recognizerRunnerView) {
            this.llIIlIlIIl = recognizerRunnerView;
        }

        @Override // com.microblink.blinkcard.secured.IlllllIIIl
        public abstract /* synthetic */ boolean canReceiveFrame();

        @Override // com.microblink.blinkcard.hardware.camera.AutofocusListener
        public final void onAutofocusFailed() {
            CameraEventsListener cameraEventsListener = this.llIIlIlIIl.llIIlIlIIl;
            if (cameraEventsListener != null) {
                cameraEventsListener.onAutofocusFailed();
            }
        }

        @Override // com.microblink.blinkcard.hardware.camera.AutofocusListener
        public final void onAutofocusStarted(Rect[] rectArr) {
            RecognizerRunnerView recognizerRunnerView = this.llIIlIlIIl;
            if (recognizerRunnerView.llIIlIlIIl != null) {
                recognizerRunnerView.llIIlIlIIl(new lIlIIIIlIl(this, rectArr));
            }
        }

        @Override // com.microblink.blinkcard.hardware.camera.AutofocusListener
        public final void onAutofocusStopped(Rect[] rectArr) {
            RecognizerRunnerView recognizerRunnerView = this.llIIlIlIIl;
            if (recognizerRunnerView.llIIlIlIIl != null) {
                recognizerRunnerView.llIIlIlIIl(new llIIlIIlll(this, rectArr));
            }
        }

        @Override // com.microblink.blinkcard.secured.IlllllIIIl
        public abstract /* synthetic */ void onCameraFrame(llllllIllI llllllilli);

        @Override // com.microblink.blinkcard.secured.IlllllIIIl
        public abstract /* synthetic */ void onHighResFrame(llllllIllI llllllilli);
    }

    /* JADX INFO: compiled from: line */
    public class BaseCameraViewEventsListener implements ICameraView.CameraViewEventListener {
        protected BaseCameraViewEventsListener() {
        }

        @Override // com.microblink.blinkcard.view.surface.ICameraView.CameraViewEventListener
        public void onCameraPinchEvent(float f) {
            if (!BaseCameraView.this.lIIIlIIllI || BaseCameraView.this.IlIIlllIIl == null) {
                return;
            }
            BaseCameraView baseCameraView = BaseCameraView.this;
            baseCameraView.setZoomLevel(baseCameraView.IIlIlllIIl + (f - 1.0f));
        }

        @Override // com.microblink.blinkcard.view.surface.ICameraView.CameraViewEventListener
        public void onCameraTapEvent(float f, float f2) {
            if (!BaseCameraView.this.IIIllIlIIl || BaseCameraView.this.IlIIlllIIl == null || BaseCameraView.this.getCurrentOrientation() == null) {
                return;
            }
            if (BaseCameraView.this.llIlIlIlIl == null) {
                float f3 = f - 0.165f;
                float f4 = f2 - 0.165f;
                if (f3 > 1.0f || f4 > 1.0f) {
                    return;
                }
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                BaseCameraView.this.setMeteringAreas(new RectF[]{new RectF(f3, f4, (f3 + 0.33f > 1.0f ? 1.0f - f3 : 0.33f) + f3, (f4 + 0.33f > 1.0f ? 1.0f - f4 : 0.33f) + f4)}, false);
            }
            BaseCameraView.this.focusCamera();
        }
    }

    /* JADX INFO: compiled from: line */
    public class BaseOrientationChangeListener implements OrientationChangeListener {
        protected BaseOrientationChangeListener() {
        }

        private static boolean llIIlIlIIl(int i, Orientation orientation) {
            if (i == 0) {
                return orientation == Orientation.ORIENTATION_LANDSCAPE_LEFT;
            }
            if (i == 1) {
                return orientation == Orientation.ORIENTATION_PORTRAIT_UPSIDE;
            }
            if (i != 8) {
                return i == 9 && orientation == Orientation.ORIENTATION_PORTRAIT;
            }
            return orientation == Orientation.ORIENTATION_LANDSCAPE_RIGHT;
        }

        @Override // com.microblink.blinkcard.hardware.orientation.OrientationChangeListener
        public void onOrientationChange(Orientation orientation) {
            String str;
            BaseCameraView baseCameraView = BaseCameraView.this;
            int i = baseCameraView.IIlIIIllIl;
            int i2 = 9;
            if (i == 0) {
                str = "landscape";
            } else if (i == 1) {
                str = "portrait";
            } else if (i != 8) {
                str = i != 9 ? "unknown" : "reverse_portrait";
            } else {
                str = "reverse_landscape";
            }
            Log.i(baseCameraView, "Orientation changed to {}, host screen orientation is {}", orientation, str);
            BaseCameraView baseCameraView2 = BaseCameraView.this;
            Log.i(baseCameraView2, "is host activity on sensor: {}", Boolean.valueOf(baseCameraView2.lIlIIIIlIl()));
            BaseCameraView baseCameraView3 = BaseCameraView.this;
            Log.i(baseCameraView3, "is flipped: {}", Boolean.valueOf(llIIlIlIIl(baseCameraView3.IIlIIIllIl, orientation)));
            if (BaseCameraView.this.lIlIIIIlIl() && llIIlIlIIl(BaseCameraView.this.IIlIIIllIl, orientation)) {
                Log.i(BaseCameraView.this, "Activity is flipped", new Object[0]);
                BaseCameraView baseCameraView4 = BaseCameraView.this;
                if (baseCameraView4.llIIIlllll != CameraViewState.DESTROYED) {
                    int i3 = lllIlIlIIl.llIIlIlIIl[orientation.ordinal()];
                    if (i3 == 1) {
                        i2 = 0;
                    } else if (i3 == 2) {
                        i2 = 8;
                    } else if (i3 == 3) {
                        i2 = 1;
                    } else if (i3 != 4) {
                        i2 = -1;
                    }
                    baseCameraView4.IIlIIIllIl = i2;
                    BaseCameraView baseCameraView5 = BaseCameraView.this;
                    baseCameraView5.llIIlIlIIl(baseCameraView5.getContext().getResources().getConfiguration());
                    BaseCameraView.this.getClass();
                    OnActivityFlipListener onActivityFlipListener = BaseCameraView.this.llIIlIIlll;
                    if (onActivityFlipListener != null) {
                        onActivityFlipListener.onActivityFlip();
                    }
                }
            }
            if (BaseCameraView.this.llIIlIlIIl(orientation)) {
                Log.v(BaseCameraView.this, "{} orientation is allowed. Dispatching...", orientation);
                BaseCameraView.this.lIlIIlIIll = orientation;
                BaseCameraView baseCameraView6 = BaseCameraView.this;
                if (baseCameraView6.lIIIIIlIlI) {
                    baseCameraView6.lllIIIlIlI();
                }
            }
        }
    }

    /* JADX INFO: compiled from: line */
    public enum CameraViewState {
        DESTROYED,
        CREATED,
        STARTED,
        RESUMED
    }

    /* JADX INFO: compiled from: line */
    public interface VisiblePartUpdateListener {
        void onVisiblePartUpdated(RectF rectF);
    }

    public BaseCameraView(Context context) {
        super(context);
        this.IlIllIlIIl = false;
        this.IllIIIllII = null;
        this.llIIIlllll = CameraViewState.DESTROYED;
        this.IIlIIIllIl = 1;
        this.lIIIIIllll = CameraAspectMode.ASPECT_FILL;
        this.lllIIIlIlI = 1.0f;
        this.IlIllIlllI = false;
        this.lllIlIlIIl = false;
        this.lIIIIIlIlI = false;
        this.llIIlIIIll = new ConcurrentLinkedQueue();
        this.lIlllIlIlI = null;
        this.lIllIIlIIl = new lIIIIIllIl();
        this.lllIIlIIlI = 0;
        this.IlIIlIIIII = 0;
        this.IlllIIIllI = false;
        this.IlIlIlIIlI = new Handler();
        this.IlIIIIIlll = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        this.IIIIIIIIII = null;
        this.IIlIlllIIl = 0.0f;
        this.IIIllIlIIl = true;
        this.lIIIlIIllI = false;
        this.lIlIIlIIll = Orientation.ORIENTATION_UNKNOWN;
        this.IIlIlIIlll = false;
        llIIlIlIIl(context);
    }

    private int getCameraRotation() {
        int i = this.IIlIIIllIl;
        if (i == 1) {
            return 90;
        }
        if (i != 8) {
            return i != 9 ? 0 : 270;
        }
        return 180;
    }

    protected void IIlIIIllIl() {
    }

    protected boolean IlIllIlllI() {
        return true;
    }

    public void addOrientationChangeListener(OrientationChangeListener orientationChangeListener) {
        CameraViewState cameraViewState = this.llIIIlllll;
        if (cameraViewState != CameraViewState.DESTROYED && cameraViewState != CameraViewState.CREATED) {
            throw new IllegalStateException("Method addOrientationChangeListener must be called before calling start()");
        }
        this.llIIlIIIll.add(orientationChangeListener);
    }

    public void changeConfiguration(Configuration configuration) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("ChangeConfiguration must be called from UI thread!");
        }
        Log.i(this, "changeConfiguration: Context: {}", getContext());
        this.lIlIIIIlIl = configuration.orientation;
        this.IIlIIIllIl = IlIllIlIIl();
        llIIlIlIIl(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r1v19, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    public void create() {
        llIlIIIIIl lllllilill;
        ?? illIIIllII;
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("It is not allowed to call create() on already created view (state is " + this.llIIIlllll.name() + ")");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("Create must be called from UI thread!");
        }
        if (getCameraFactorySettings().lIIIIIllll == null) {
            throw new NullPointerException("You have to set camera factory settings before calling create()");
        }
        this.IlIllIlIIl = false;
        Log.i(this, "Camera view create. Context = {}", getContext());
        if (this.llIIlIlIIl == null) {
            throw new NullPointerException("Please set CameraEventsListener with method setCameraEventsListener before calling create method!");
        }
        this.lIlIIlIIll = this.IlIlllllII;
        this.IllIIlIIII = IllIIIIllI();
        this.lIlllIlIlI = new llIllIlIll(this.IllIIIllII, this.IllIIlIIII);
        llIIlIlIIl(this.lIllIIlIIl);
        Context context = getContext();
        IIllIIllll iIllIIllll = new IIllIIllll(context);
        com.microblink.blinkcard.view.recognition.llIIlIIlll lliiliilllLlIIIlllll = llIIIlllll();
        lIIIIIllIl liiiiillil = this.lIllIIlIIl;
        com.microblink.blinkcard.secured.IlIllIlIIl ilIllIlIIl = new com.microblink.blinkcard.secured.IlIllIlIIl(context, new IlIIllIlII());
        lllIIlIlII llliililii = new lllIIlIlII();
        if (liiiiillil.llIIlIIlll) {
            Log.i(iIllIIllll, "Using camera1 manager because either settings or device blacklist expect using legacy camera API", new Object[0]);
            lllllilill = new lllllIlIll(ilIllIlIIl, llliililii, lliiliilllLlIIIlllll, liiiiillil);
        } else {
            llIIllllIl lliillllilIllIIIllII = llIIllllIl.IllIIIllII();
            lllllIIIlI llllliiiliIlIllIlIIl = lliillllilIllIIIllII.IlIllIlIIl();
            if (llllliiiliIlIllIlIIl == null ? false : lliillllilIllIIIllII.llIIlIlIIl(llllliiiliIlIllIlIIl.IllIIlIIII)) {
                Log.i(iIllIIllll, "Using camera1 manager because either settings or device blacklist expect using legacy camera API", new Object[0]);
                lllllilill = new lllllIlIll(ilIllIlIIl, llliililii, lliiliilllLlIIIlllll, liiiiillil);
            } else {
                lllIllIIll.llIIlIlIIl();
                try {
                    if (llllIllllI.IlIllIlIIl(liiiiillil.IllIIIIllI, context)) {
                        Log.i(iIllIIllll, "Using camera2 manager", new Object[0]);
                        lllllilill = new IIlIlIIlll(context, ilIllIlIIl, lliiliilllLlIIIlllll, liiiiillil);
                    } else {
                        Log.i(iIllIIllll, "Camera2 API not supported natively. Will use camera1 manager!", new Object[0]);
                        lllllilill = new lllllIlIll(ilIllIlIIl, llliililii, lliiliilllLlIIIlllll, liiiiillil);
                    }
                } catch (AndroidException unused) {
                    Log.e(iIllIIllll, "Failed to query camera capabilities when deciding which camera manager to use! Will use camera1 API", new Object[0]);
                    lllllilill = new lllllIlIll(ilIllIlIIl, llliililii, lliiliilllLlIIIlllll, liiiiillil);
                }
            }
        }
        this.IlIIlllIIl = lllllilill;
        lllllilill.llIIlIlIIl(this.lllllIlIll);
        llIIllllIl lliillllil = this.IllIIIllII;
        lIIIIIllIl liiiiillil2 = this.lIllIIlIIl;
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        lllllIIIlI llllliiiliIlIllIlIIl2 = lliillllil.IlIllIlIIl();
        if (llllliiiliIlIllIlIIl2 == null ? false : lliillllil.llIIlIlIIl(llllliiiliIlIllIlIIl2.lIIIIIlIlI)) {
            Log.i(llIllllIIl.class, "Creating CameraTextureView because of device list rule", new Object[0]);
            illIIIllII = new com.microblink.blinkcard.view.surface.lIlIIIIlIl(lliillllil.IlIllIlIIl);
        } else {
            int i = lIlIllIIll.llIIlIlIIl[liiiiillil2.IIlIIIllIl.ordinal()];
            if (i == 1) {
                Log.i(llIllllIIl.class, "Creating CameraSurfaceView because explicitly asked to", new Object[0]);
                illIIIllII = new com.microblink.blinkcard.view.surface.IllIIIllII(lliillllil.IlIllIlIIl);
            } else if (i == 2) {
                Log.i(llIllllIIl.class, "Creating CameraTextureView because explicitly asked to", new Object[0]);
                illIIIllII = new com.microblink.blinkcard.view.surface.lIlIIIIlIl(lliillllil.IlIllIlIIl);
            } else if (lliliiiiil instanceof lllllIlIll) {
                Log.i(llIllllIIl.class, "Defaulting to CameraTextureView", new Object[0]);
                illIIIllII = new com.microblink.blinkcard.view.surface.lIlIIIIlIl(lliillllil.IlIllIlIIl);
            } else {
                Log.i(llIllllIIl.class, "Defaulting to CameraSurfaceView", new Object[0]);
                illIIIllII = new com.microblink.blinkcard.view.surface.IllIIIllII(lliillllil.IlIllIlIIl);
            }
        }
        this.IllIIIIllI = illIIIllII;
        illIIIllII.setAspectMode(this.lIIIIIllll);
        this.IllIIIIllI.setPreviewZoomScale(this.lllIIIlIlI);
        this.IllIIIIllI.setCameraViewEventListener(new BaseCameraViewEventsListener());
        this.IllIIIIllI.setHostActivityOrientation(this.IIlIIIllIl);
        this.IllIIIIllI.setDeviceNaturalOrientationLandscape(this.IIlIlIIlll);
        addView(this.IllIIIIllI.getView(), 0);
        this.llIIIlllll = CameraViewState.CREATED;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    public void destroy() {
        if (this.llIIIlllll != CameraViewState.CREATED) {
            throw new IllegalStateException("It is not allowed to call destroy() method on view that is not stopped. State is " + this.llIIIlllll.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("Destroy must be called from UI thread!");
        }
        Log.i(this, "Camera view destroy. Context = {}", getContext());
        this.IlIIlllIIl.dispose();
        this.IllIIIIllI.dispose();
        this.IllIIIIllI = null;
        this.IlIIlllIIl = null;
        this.lIllIIlIIl.getClass();
        removeAllViews();
        this.llIIIlllll = CameraViewState.DESTROYED;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ?? r0 = this.IllIIIIllI;
        return (r0 == 0 || r0.getView() == null || !this.IllIIIIllI.getView().dispatchTouchEvent(motionEvent)) ? false : true;
    }

    public final void focusCamera() {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            lliliiiiil.lIIIIIllll();
        }
    }

    public CameraAspectMode getAspectMode() {
        return this.lIIIIIllll;
    }

    public CameraEventsListener getCameraEventsListener() {
        return this.llIIlIlIIl;
    }

    protected lIIIIIllIl getCameraFactorySettings() {
        return this.lIllIIlIIl;
    }

    public final int getCameraPreviewHeight() {
        return this.IlIIlIIIII;
    }

    public final int getCameraPreviewWidth() {
        return this.lllIIlIIlI;
    }

    protected int getCameraSensorOrientation() {
        return this.IlIIlllIIl.IllIIIllII();
    }

    public final CameraViewState getCameraViewState() {
        return this.llIIIlllll;
    }

    protected final int getConfigurationOrientation() {
        return this.lIlIIIIlIl;
    }

    public Orientation getCurrentOrientation() {
        return this.lIlIIlIIll;
    }

    public final int getHighResFrameLimit() {
        return this.lIllIIlIIl.IlIllIlllI;
    }

    protected Activity getHostActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public int getHostScreenOrientation() {
        return this.IIlIIIllIl;
    }

    public final Orientation getInitialOrientation() {
        return this.IlIlllllII;
    }

    public final CameraType getOpenedCameraType() {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            return lliliiiiil.lIlIIIIlIl();
        }
        return null;
    }

    public float getPreviewZoomScale() {
        return this.lllIIIlIlI;
    }

    public RectF getVisiblePart() {
        return this.IlIIIIIlll;
    }

    public final float getZoomLevel() {
        return this.IIlIlllIIl;
    }

    public final Boolean isAutofocusSupported() {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            return lliliiiiil.llIIlIIlll();
        }
        return null;
    }

    public final boolean isCameraActive() {
        return this.IlllIIIllI;
    }

    public final boolean isCameraFocused() {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            return lliliiiiil.llIIlIlIIl();
        }
        return false;
    }

    public final boolean isCameraTorchSupported() {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            return lliliiiiil.IlIllIlllI();
        }
        return false;
    }

    public final boolean isDeviceShaking() {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            return lliliiiiil.IlIllIlIIl();
        }
        Log.e(this, "Camera manager is null! Defining that device is shaking!", new Object[0]);
        return true;
    }

    public boolean isHighResFrameCaptureEnabled() {
        return this.lIllIIlIIl.lllIlIlIIl;
    }

    public final boolean isPinchToZoomAllowed() {
        return this.lIIIlIIllI;
    }

    public final boolean isTapToFocusAllowed() {
        return this.IIIllIlIIl;
    }

    protected abstract boolean lIIIIIllll();

    protected abstract com.microblink.blinkcard.view.recognition.llIIlIIlll llIIIlllll();

    protected void llIIlIIlll() {
    }

    protected final void lllIIIlIlI() {
        boolean zLlIIIlllll;
        RectF rectF;
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil == null) {
            Log.w(this, "CameraView is already disposed. Cannot set metering areas!", new Object[0]);
            return;
        }
        RectF[] rectFArr = this.llIlIlIlIl;
        if (rectFArr == null) {
            lliliiiiil.llIIlIlIIl((Rect[]) null);
            return;
        }
        Rect[] rectArr = new Rect[rectFArr.length];
        int i = 0;
        while (true) {
            RectF[] rectFArr2 = this.llIlIlIlIl;
            if (i >= rectFArr2.length) {
                this.IlIIlllIIl.llIIlIlIIl(rectArr);
                return;
            }
            RectF rectF2 = rectFArr2[i];
            if (rectF2 == null) {
                throw new NullPointerException("Metering area elements cannot be null!");
            }
            Log.d(this, "Metering rect is for orientation {}!", this.lIlIIlIIll);
            int i2 = lllIlIlIIl.llIIlIlIIl[this.lIlIIlIIll.ordinal()];
            if (i2 != 2) {
                if (i2 == 3) {
                    float fHeight = rectF2.height();
                    float fWidth = rectF2.width();
                    float f = rectF2.top;
                    float fWidth2 = 1.0f - (rectF2.width() + rectF2.left);
                    rectF = new RectF(f, fWidth2, fHeight + f, fWidth + fWidth2);
                } else if (i2 == 4) {
                    float fHeight2 = rectF2.height();
                    float fWidth3 = rectF2.width();
                    float fHeight3 = 1.0f - (rectF2.height() + rectF2.top);
                    float f2 = rectF2.left;
                    rectF = new RectF(fHeight3, f2, fHeight2 + fHeight3, fWidth3 + f2);
                }
                rectF2 = rectF;
            } else {
                float f3 = 1.0f - rectF2.right;
                float f4 = 1.0f - rectF2.bottom;
                rectF2 = new RectF(f3, f4, rectF2.width() + f3, rectF2.height() + f4);
            }
            llIlIIIIIl lliliiiiil2 = this.IlIIlllIIl;
            if (lliliiiiil2 != null) {
                CameraType cameraTypeLIlIIIIlIl = lliliiiiil2.lIlIIIIlIl();
                zLlIIIlllll = this.IlIIlllIIl.llIIIlllll();
                if (cameraTypeLIlIIIIlIl != CameraType.CAMERA_BACKFACE) {
                    zLlIIIlllll = !zLlIIIlllll;
                }
            } else {
                zLlIIIlllll = false;
            }
            if (zLlIIIlllll) {
                Log.d(this, "Metering rect is sensor upside down!", new Object[0]);
                float f5 = 1.0f - rectF2.right;
                float f6 = 1.0f - rectF2.bottom;
                rectF2 = new RectF(f5, f6, rectF2.width() + f5, rectF2.height() + f6);
            } else {
                Log.d(this, "Metering rect is sensor normal!", new Object[0]);
            }
            RectF rectF3 = this.IlIIIIIlll;
            float fWidth4 = (rectF3.width() * rectF2.left) + rectF3.left;
            RectF rectF4 = this.IlIIIIIlll;
            float fHeight4 = (rectF4.height() * rectF2.top) + rectF4.top;
            RectF rectF5 = new RectF(fWidth4, fHeight4, (this.IlIIIIIlll.width() * rectF2.width()) + fWidth4, (this.IlIIIIIlll.height() * rectF2.height()) + fHeight4);
            int iRound = Math.round(rectF5.left * 2000.0f) - 1000;
            int iRound2 = Math.round(rectF5.top * 2000.0f) - 1000;
            Rect rect = new Rect(iRound, iRound2, Math.round(rectF5.width() * 2000.0f) + iRound, Math.round(rectF5.height() * 2000.0f) + iRound2);
            if (rect.left < -1000) {
                rect.left = HarvestErrorCodes.NSURLErrorBadURL;
            }
            if (rect.right > 1000) {
                rect.right = 1000;
            }
            if (rect.top < -1000) {
                rect.top = HarvestErrorCodes.NSURLErrorBadURL;
            }
            if (rect.bottom > 1000) {
                rect.bottom = 1000;
            }
            if (rect.isEmpty() || !rect.intersects(HarvestErrorCodes.NSURLErrorBadURL, HarvestErrorCodes.NSURLErrorBadURL, 1000, 1000)) {
                throw new IllegalArgumentException("Invalid metering area: " + rectF5.toString());
            }
            Log.i(this, "Metering rect is {} (original rect was {})", rect, rectF5);
            rectArr[i] = rect;
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r3v20, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int i5;
        int i6;
        int i7;
        int i8;
        Log.d(this, "Camera preview ({} childs) layouting to: top: {} bottom: {}, left: {}, right: {} (changed: {}) ", Integer.valueOf(getChildCount()), Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i3), Boolean.valueOf(z));
        if (getChildCount() == 0) {
            Log.wtf(this, "Camera view has no children?!?", new Object[0]);
            return;
        }
        int i9 = i3 - i;
        int i10 = i4 - i2;
        if (i9 == 0 || i10 == 0) {
            Log.wtf(this, "Layout size is 0x0?!?", new Object[0]);
            return;
        }
        ?? r2 = this.IllIIIIllI;
        if (r2 == 0) {
            Log.e(this, "Create not called. Cannot layout view!", new Object[0]);
            return;
        }
        int size = View.MeasureSpec.getSize(r2.getView().getMeasuredWidth());
        int size2 = View.MeasureSpec.getSize(this.IllIIIIllI.getView().getMeasuredHeight());
        Log.d(this, "Camera surface view size is {}x{}", Integer.valueOf(size), Integer.valueOf(size2));
        Log.d(this, "Base camera view size: {}x{}", Integer.valueOf(i9), Integer.valueOf(i10));
        int i11 = (i9 - size) / 2;
        int i12 = (i9 + size) / 2;
        int i13 = (i10 - size2) / 2;
        int i14 = (i10 + size2) / 2;
        if (this.lIIIIIllll == CameraAspectMode.ASPECT_FIT) {
            Log.d(this, "Layouting in ASPECT_FIT mode", new Object[0]);
            RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            if (this.IIIIIIIIII != null && !rectF.equals(this.IlIIIIIlll)) {
                this.IIIIIIIIII.onVisiblePartUpdated(rectF);
            }
            this.IlIIIIIlll = rectF;
            i5 = i11;
            i7 = i12;
            i6 = i13;
            i8 = i14;
        } else {
            Log.d(this, "Layouting in ASPECT_FILL mode", new Object[0]);
            if (size <= 0 || size2 <= 0) {
                f = 1.0f;
                f2 = 1.0f;
                f3 = 0.0f;
                f4 = 0.0f;
            } else {
                float f5 = size;
                f = i9 / f5;
                float f6 = size2;
                f2 = i10 / f6;
                f4 = (-i11) / f5;
                f3 = (-i13) / f6;
            }
            if (IlllllIIll.llIIlIlIIl(getContext())) {
                float f7 = f2;
                f2 = f;
                f = f7;
            } else {
                float f8 = f4;
                f4 = f3;
                f3 = f8;
            }
            if (f3 > 1.0f) {
                f3 = 1.0f;
            } else if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f4 > 1.0f) {
                f4 = 1.0f;
            } else if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f > 1.0f) {
                f = 1.0f;
            } else if (f < 0.0f) {
                f = 0.0f;
            }
            RectF rectF2 = new RectF(f3, f4, f + f3, (f2 <= 1.0f ? f2 < 0.0f ? 0.0f : f2 : 1.0f) + f4);
            if (this.IIIIIIIIII != null && !rectF2.equals(this.IlIIIIIlll)) {
                this.IIIIIIIIII.onVisiblePartUpdated(rectF2);
            }
            this.IlIIIIIlll = rectF2;
            Log.d(this, "Visible ROI: " + this.IlIIIIIlll.toString(), new Object[0]);
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        this.lllIIlIIlI = i7 - i5;
        this.IlIIlIIIII = i8 - i6;
        Log.i(this, "Layouting camera surface view: Left: {}, Top: {}, Right: {}, Bottom: {}", Integer.valueOf(i11), Integer.valueOf(i13), Integer.valueOf(i12), Integer.valueOf(i14));
        this.IllIIIIllI.getView().layout(i11, i13, i12, i14);
        if (this.llIllIIlll != null) {
            if (this.lIlIIlIIll.isHorizontal()) {
                this.llIllIIlll.onSizeChanged(this.IlIIlIIIII, this.lllIIlIIlI);
            } else {
                this.llIllIIlll.onSizeChanged(this.lllIIlIIlI, this.IlIIlIIIII);
            }
        }
        for (int i15 = 1; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            Log.i(this, "Layouting child {}: Left: {}, Top: {}, Right: {}, Bottom: {}", Integer.valueOf(i15), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
            childAt.layout(i5, i6, i7, i8);
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        int iResolveSize = View.resolveSize(getSuggestedMinimumWidth(), i);
        int iResolveSize2 = View.resolveSize(getSuggestedMinimumHeight(), i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(iResolveSize, 1073741824), View.MeasureSpec.makeMeasureSpec(iResolveSize2, 1073741824));
            }
        }
        Log.d(this, "Measured dimension: {}x{}", Integer.valueOf(iResolveSize), Integer.valueOf(iResolveSize2));
        setMeasuredDimension(iResolveSize, iResolveSize2);
    }

    public void pause() {
        if (this.llIIIlllll != CameraViewState.RESUMED) {
            throw new IllegalStateException("Cannot pause view that has not been resumed. Please make sure that your view has been resumed with resume() method. State is " + this.llIIIlllll.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("Pause must be called from UI thread!");
        }
        Log.i(this, "Camera view pause. Context = {}", getContext());
        llIllIlIll llillilill = this.lIlllIlIlI;
        if (llillilill != null) {
            llillilill.disable();
        }
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            lliliiiiil.lllIIIlIlI();
            this.IlllIIIllI = false;
        }
        this.llIIIlllll = CameraViewState.STARTED;
    }

    public void removeOrientationChangeListener(OrientationChangeListener orientationChangeListener) {
        this.llIIlIIIll.remove(orientationChangeListener);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    public void resume() {
        if (this.llIIIlllll != CameraViewState.STARTED) {
            throw new IllegalStateException("Cannot resume view that has not been started. Please call start() first. State is " + this.llIIIlllll.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("Resume must be called from UI thread!");
        }
        Log.i(this, "Camera view resume. Context = {}", getContext());
        this.llIIIlllll = CameraViewState.RESUMED;
        if (getContext().checkSelfPermission("android.permission.CAMERA") != 0) {
            this.llIIlIlIIl.onCameraPermissionDenied();
            return;
        }
        if (this.IlIllIlIIl) {
            return;
        }
        llIllIlIll llillilill = this.lIlllIlIlI;
        if (llillilill != null) {
            llillilill.enable();
        }
        Context context = getContext();
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            Log.e(this, "Will not open camera because activity is already finishing.", new Object[0]);
            return;
        }
        if (IlIllIlllI()) {
            this.IllIIIIllI.setRotation(getCameraRotation());
            this.lIllIIlIIl.lIlIIIIlIl = this.IIlIlllIIl;
            this.IlIIlllIIl.llIIlIlIIl(getContext(), this.lIllIIlIIl, new IllIIIIllI(this));
            return;
        }
        this.IlllIIIllI = false;
        this.IlIllIlIIl = true;
        CameraEventsListener cameraEventsListener = this.llIIlIlIIl;
        if (cameraEventsListener != null) {
            cameraEventsListener.onError(new Exception("Initialization failed!"));
        }
    }

    public void setAspectMode(CameraAspectMode cameraAspectMode) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("Method setAspectMode must be called before calling create()");
        }
        this.lIIIIIllll = cameraAspectMode;
        if (cameraAspectMode == null) {
            this.lIIIIIllll = CameraAspectMode.ASPECT_FILL;
        }
    }

    public void setCameraEventsListener(CameraEventsListener cameraEventsListener) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("Method setCameraEventsListener must be called before calling create()");
        }
        this.llIIlIlIIl = cameraEventsListener;
    }

    public final void setCameraFrameFactory(IIllllIIlI iIllllIIlI) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.lIllIIlIIl.lIIIIIllll = iIllllIIlI;
    }

    public void setCameraType(CameraType cameraType) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("Method setCameraType must be called before calling create()");
        }
        if (cameraType != null) {
            this.lIllIIlIIl.IllIIIIllI = cameraType;
        }
    }

    public final void setForceUseLegacyCamera(boolean z) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.lIllIIlIIl.llIIlIIlll = z;
    }

    public void setHighResFrameCaptureEnabled(boolean z) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.lIllIIlIIl.lllIlIlIIl = z;
    }

    public final void setHighResFrameLimit(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("High res frame limit has to be at least 1");
        }
        this.lIllIIlIIl.IlIllIlllI = i;
    }

    public void setInitialOrientation(Orientation orientation) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("Method setInitialOrientation must be called before calling create()");
        }
        if (orientation != null) {
            this.IlIlllllII = orientation;
        }
    }

    public final void setMeteringAreas(RectF[] rectFArr, boolean z) {
        this.llIlIlIlIl = rectFArr;
        this.lIIIIIlIlI = z;
        lllIIIlIlI();
    }

    public final void setOnActivityFlipListener(OnActivityFlipListener onActivityFlipListener) {
        this.llIIlIIlll = onActivityFlipListener;
    }

    public final void setOnSizeChangedListener(OnSizeChangedListener onSizeChangedListener) {
        this.llIllIIlll = onSizeChangedListener;
    }

    public final void setOptimizeCameraForNearScan(boolean z) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.lIllIIlIIl.IlIllIlIIl = z;
    }

    public void setOrientationAllowedListener(OrientationAllowedListener orientationAllowedListener) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("Method setOrientationAllowedListener must be called before calling create()");
        }
        this.IlIlIIllll = orientationAllowedListener;
    }

    public final void setPinchToZoomAllowed(boolean z) {
        this.lIIIlIIllI = z;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    public void setPreviewZoomScale(float f) {
        this.lllIIIlIlI = f;
        ?? r0 = this.IllIIIIllI;
        if (r0 != 0) {
            r0.setPreviewZoomScale(f);
        }
    }

    public final void setRequestAutofocusOnShakingStopInContinousAutofocusMode(boolean z) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.lIllIIlIIl.lllIIIlIlI = z;
    }

    public final void setRequestedSurfaceViewForCameraDisplay(CameraSurface cameraSurface) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.lIllIIlIIl.IIlIIIllIl = cameraSurface;
    }

    public void setShakeListener(ShakeCallback shakeCallback) {
        this.lllllIlIll = shakeCallback;
    }

    public final void setTapToFocusAllowed(boolean z) {
        this.IIIllIlIIl = z;
    }

    public final void setTorchState(boolean z, SuccessCallback successCallback) {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            lliliiiiil.llIIlIlIIl(z, successCallback);
        } else {
            successCallback.onOperationDone(false);
        }
    }

    public final void setVideoResolutionPreset(VideoResolutionPreset videoResolutionPreset) {
        if (this.llIIIlllll != CameraViewState.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        lIIIIIllIl liiiiillil = this.lIllIIlIIl;
        if (videoResolutionPreset != null) {
            liiiiillil.llIIlIlIIl = videoResolutionPreset;
        } else {
            liiiiillil.getClass();
            liiiiillil.llIIlIlIIl = VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT;
        }
    }

    protected void setVisiblePartUpdateListener(VisiblePartUpdateListener visiblePartUpdateListener) {
        this.IIIIIIIIII = visiblePartUpdateListener;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void setZoomLevel(float f) {
        float f2 = 1.0f;
        if (f > 1.0f) {
            f = f2;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
                f = f2;
            }
        }
        this.IIlIlllIIl = f;
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            lliliiiiil.llIIlIlIIl(f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    public void start() {
        if (this.llIIIlllll != CameraViewState.CREATED) {
            throw new IllegalStateException("Cannot start view that has not been created. Please call create() first. State is " + this.llIIIlllll.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("Start must be called from UI thread!");
        }
        Log.i(this, "Camera view start. Context = {}", getContext());
        this.IlIllIlIIl = false;
        this.IllIIIIllI.installCallback(this.IlIIlllIIl);
        this.llIIIlllll = CameraViewState.STARTED;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    public void stop() {
        if (this.llIIIlllll != CameraViewState.STARTED) {
            throw new IllegalStateException("Cannot stop view that has not been paused. Please call pause() method first. State is " + this.llIIIlllll.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("Stop must be called from UI thread!");
        }
        Log.i(this, "Camera view stop. Context = {}", getContext());
        this.IllIIIIllI.removeCallback();
        this.llIIIlllll = CameraViewState.CREATED;
    }

    protected final int IlIllIlIIl() {
        int rotation = (isInEditMode() ? (WindowManager) getContext().getSystemService("window") : (WindowManager) getHostActivity().getApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (IlllllIIll.llIIlIlIIl(getContext())) {
            Log.d(this, "Activity is in portrait", new Object[0]);
            if (rotation == 0) {
                Log.d(this, "Screen orientation is 0", new Object[0]);
                return 1;
            }
            if (rotation == 2) {
                Log.d(this, "Screen orientation is 180", new Object[0]);
                return 9;
            }
            if (rotation == 3) {
                Log.d(this, "Screen orientation is 270", new Object[0]);
                this.IIlIlIIlll = true;
                return 1;
            }
            Log.d(this, "Screen orientation is 90", new Object[0]);
            this.IIlIlIIlll = true;
            return 9;
        }
        Log.d(this, "Activity is in landscape", new Object[0]);
        if (rotation == 1) {
            Log.d(this, "Screen orientation is 90", new Object[0]);
            return 0;
        }
        if (rotation == 3) {
            Log.d(this, "Screen orientation is 270", new Object[0]);
            return 8;
        }
        if (rotation == 0) {
            Log.d(this, "Screen orientation is 0", new Object[0]);
            this.IIlIlIIlll = true;
            return 0;
        }
        Log.d(this, "Screen orientation is 180", new Object[0]);
        this.IIlIlIIlll = true;
        return 8;
    }

    protected OrientationChangeListener IllIIIIllI() {
        return new BaseOrientationChangeListener();
    }

    protected final void IllIIIllII() {
        if (!this.lIllIIlIIl.lllIlIlIIl) {
            throw new IllegalStateException("High res frame capture is not enabled!");
        }
        this.IlIIlllIIl.IIlIIIllIl();
    }

    protected final boolean lIlIIIIlIl() {
        if (this.IlIllIlllI) {
            return true;
        }
        if (this.lllIlIlIIl || getHostActivity().isInMultiWindowMode()) {
            try {
                return Settings.System.getInt(getContext().getContentResolver(), "accelerometer_rotation") == 1;
            } catch (Settings.SettingNotFoundException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private void llIIlIlIIl(Context context) {
        this.lIlIIIIlIl = context.getResources().getConfiguration().orientation;
        int iIlIllIlIIl = IlIllIlIIl();
        this.IIlIIIllIl = iIlIllIlIIl;
        this.IlIlllllII = Orientation.fromActivityInfoCode(iIlIllIlIIl);
        if (!isInEditMode()) {
            llIIllllIl lliillllilIllIIIllII = llIIllllIl.IllIIIllII();
            this.IllIIIllII = lliillllilIllIIIllII;
            int i = this.IIlIIIllIl;
            Log.d(IllIllIllI.class, "Initializing default orientation to: {}", Integer.valueOf(i));
            lllllIIIlI llllliiiliIlIllIlIIl = lliillllilIllIIIllII.IlIllIlIIl();
            if (!(llllliiiliIlIllIlIIl == null ? false : lliillllilIllIIIllII.llIIlIlIIl(llllliiiliIlIllIlIIl.IIlIIIllIl))) {
                IllIllIllI.llIIlIlIIl = i;
                IllIllIllI.IlIllIlIIl = true;
            } else {
                Log.d(IllIllIllI.class, "Display orientation is blacklisted!", new Object[0]);
                IllIllIllI.llIIlIlIIl = 0;
                IllIllIllI.IlIllIlIIl = false;
            }
            Log.d(IllIllIllI.class, "Default orientation initialized to: {}", Integer.valueOf(IllIllIllI.llIIlIlIIl));
            if (!IllIllIllI.IlIllIlIIl && this.IIlIIIllIl != 0) {
                throw new NonLandscapeOrientationNotSupportedException("This device does not support having camera on non-landscape oriented activity. Please set activity orientation to landscape!");
            }
            Activity hostActivity = getHostActivity();
            int requestedOrientation = hostActivity.getRequestedOrientation();
            this.IlIllIlllI = requestedOrientation == 10 || requestedOrientation == 4 || requestedOrientation == 6 || requestedOrientation == 7;
            int requestedOrientation2 = hostActivity.getRequestedOrientation();
            this.lllIlIlIIl = requestedOrientation2 == 2 || requestedOrientation2 == 12 || requestedOrientation2 == 11 || requestedOrientation2 == 13 || requestedOrientation2 == -1;
            return;
        }
        com.microblink.blinkcard.view.surface.llIIlIIlll lliiliilll = new com.microblink.blinkcard.view.surface.llIIlIIlll(getContext(), this.lIIIIIllll);
        this.IllIIIIllI = lliiliilll;
        addView(lliiliilll.getView(), 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void llIIlIlIIl(Runnable runnable) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            runnable.run();
        } else {
            this.IlIlIlIIlI.post(runnable);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    protected void llIIlIlIIl(Configuration configuration) {
        this.IllIIIIllI.setRotation(getCameraRotation());
        this.IllIIIIllI.setHostActivityOrientation(this.IIlIIIllIl);
        this.IllIIIIllI.getView().dispatchConfigurationChanged(configuration);
    }

    protected void llIIlIlIIl(lIIIIIllIl liiiiillil) {
        liiiiillil.IllIIIllII = lIIIIIllll();
    }

    protected final boolean llIIlIlIIl() {
        llIlIIIIIl lliliiiiil = this.IlIIlllIIl;
        if (lliliiiiil != null) {
            return lliliiiiil.llIIIlllll();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [android.view.View, com.microblink.blinkcard.view.surface.ICameraView] */
    static Rect[] llIIlIlIIl(RecognizerRunnerView recognizerRunnerView, Rect[] rectArr) {
        boolean zLlIIIlllll;
        if (rectArr != null) {
            if (recognizerRunnerView.IllIIIIllI == null) {
                return null;
            }
            Rect[] rectArr2 = new Rect[rectArr.length];
            for (int i = 0; i < rectArr.length; i++) {
                Rect rect = rectArr[i];
                RectF rectF = new RectF((rect.left + 1000) / 2000.0f, (rect.top + 1000) / 2000.0f, (rect.right + 1000) / 2000.0f, (rect.bottom + 1000) / 2000.0f);
                llIlIIIIIl lliliiiiil = ((BaseCameraView) recognizerRunnerView).IlIIlllIIl;
                if (lliliiiiil != null) {
                    CameraType cameraTypeLIlIIIIlIl = lliliiiiil.lIlIIIIlIl();
                    zLlIIIlllll = ((BaseCameraView) recognizerRunnerView).IlIIlllIIl.llIIIlllll();
                    if (cameraTypeLIlIIIIlIl != CameraType.CAMERA_BACKFACE) {
                        zLlIIIlllll = !zLlIIIlllll;
                    }
                } else {
                    zLlIIIlllll = false;
                }
                if (zLlIIIlllll) {
                    float f = 1.0f - rectF.right;
                    float f2 = 1.0f - rectF.bottom;
                    rectF = new RectF(f, f2, rectF.width() + f, rectF.height() + f2);
                }
                rectArr2[i] = recognizerRunnerView.IllIIIIllI.convertRectangleToActualRect(rectF);
            }
            return rectArr2;
        }
        recognizerRunnerView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean llIIlIlIIl(Orientation orientation) {
        OrientationAllowedListener orientationAllowedListener = this.IlIlIIllll;
        if (orientationAllowedListener != null) {
            return orientationAllowedListener.isOrientationAllowed(orientation);
        }
        return orientation == Orientation.fromActivityInfoCode(this.IIlIIIllIl);
    }

    public BaseCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IlIllIlIIl = false;
        this.IllIIIllII = null;
        this.llIIIlllll = CameraViewState.DESTROYED;
        this.IIlIIIllIl = 1;
        this.lIIIIIllll = CameraAspectMode.ASPECT_FILL;
        this.lllIIIlIlI = 1.0f;
        this.IlIllIlllI = false;
        this.lllIlIlIIl = false;
        this.lIIIIIlIlI = false;
        this.llIIlIIIll = new ConcurrentLinkedQueue();
        this.lIlllIlIlI = null;
        this.lIllIIlIIl = new lIIIIIllIl();
        this.lllIIlIIlI = 0;
        this.IlIIlIIIII = 0;
        this.IlllIIIllI = false;
        this.IlIlIlIIlI = new Handler();
        this.IlIIIIIlll = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        this.IIIIIIIIII = null;
        this.IIlIlllIIl = 0.0f;
        this.IIIllIlIIl = true;
        this.lIIIlIIllI = false;
        this.lIlIIlIIll = Orientation.ORIENTATION_UNKNOWN;
        this.IIlIlIIlll = false;
        llIIlIlIIl(context);
    }
}
