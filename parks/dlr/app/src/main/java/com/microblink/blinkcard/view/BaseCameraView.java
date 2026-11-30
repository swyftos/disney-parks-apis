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
import com.google.protobuf.p;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.hardware.camera.VideoResolutionPreset;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.microblink.blinkcard.view.surface.CameraSurface;
import com.microblink.blinkcard.view.surface.IllIIIllII;
import com.microblink.blinkcard.view.surface.lIlIIIIlIl;
import com.microblink.blinkcard.view.surface.llIIlIIlll;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import dg0.c2;
import dg0.d5;
import dg0.e1;
import dg0.g5;
import dg0.h6;
import dg0.j0;
import dg0.k5;
import dg0.l2;
import dg0.m2;
import dg0.o0;
import dg0.o2;
import dg0.o5;
import dg0.p3;
import dg0.p5;
import dg0.q1;
import dg0.q4;
import dg0.r4;
import dg0.t0;
import dg0.u5;
import dg0.v5;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class BaseCameraView extends ViewGroup {
    private boolean A;
    private boolean B;
    private RectF[] C;
    private mf0.a D;
    private i E;
    private boolean F;
    protected com.microblink.blinkcard.view.b a;
    protected boolean b;
    protected q4 c;
    protected d d;
    protected View e;
    protected int f;
    protected int g;
    protected CameraAspectMode h;
    protected float i;
    protected boolean j;
    protected boolean k;
    protected mf0.b l;
    protected boolean m;
    protected mf0.a n;
    protected final ConcurrentLinkedQueue o;
    private r4 p;
    private kf0.a q;
    private d5 r;
    private final o2 s;
    private int t;
    private int u;
    private boolean v;
    private final Handler w;
    private RectF x;
    private e y;
    private float z;

    public abstract class a implements l2 {
        final /* synthetic */ RecognizerRunnerView a;

        protected a(RecognizerRunnerView recognizerRunnerView) {
            this.a = recognizerRunnerView;
        }

        @Override // lf0.b
        public final void a() {
            com.microblink.blinkcard.view.b bVar = this.a.a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // lf0.b
        public final void b(Rect[] rectArr) {
            RecognizerRunnerView recognizerRunnerView = this.a;
            if (recognizerRunnerView.a != null) {
                recognizerRunnerView.B(new j(this, rectArr));
            }
        }

        @Override // lf0.b
        public final void f(Rect[] rectArr) {
            RecognizerRunnerView recognizerRunnerView = this.a;
            if (recognizerRunnerView.a != null) {
                recognizerRunnerView.B(new l(this, rectArr));
            }
        }
    }

    public class b implements com.microblink.blinkcard.view.surface.a.InterfaceC0077a {
        protected b() {
        }

        @Override // com.microblink.blinkcard.view.surface.a.InterfaceC0077a
        public void a(float f, float f2) {
            if (!BaseCameraView.this.A || BaseCameraView.this.p == null || BaseCameraView.this.getCurrentOrientation() == null) {
                return;
            }
            if (BaseCameraView.this.C == null) {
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
                BaseCameraView.this.H(new RectF[]{new RectF(f3, f4, (f3 + 0.33f > 1.0f ? 1.0f - f3 : 0.33f) + f3, (f4 + 0.33f > 1.0f ? 1.0f - f4 : 0.33f) + f4)}, false);
            }
            BaseCameraView.this.k();
        }

        @Override // com.microblink.blinkcard.view.surface.a.InterfaceC0077a
        public void b(float f) {
            if (!BaseCameraView.this.B || BaseCameraView.this.p == null) {
                return;
            }
            BaseCameraView baseCameraView = BaseCameraView.this;
            baseCameraView.setZoomLevel(baseCameraView.z + (f - 1.0f));
        }
    }

    public class c implements mf0.b {
        protected c() {
        }

        private static boolean b(int i, mf0.a aVar) {
            if (i == 0) {
                return aVar == mf0.a.ORIENTATION_LANDSCAPE_LEFT;
            }
            if (i == 1) {
                return aVar == mf0.a.ORIENTATION_PORTRAIT_UPSIDE;
            }
            if (i != 8) {
                return i == 9 && aVar == mf0.a.ORIENTATION_PORTRAIT;
            }
            return aVar == mf0.a.ORIENTATION_LANDSCAPE_RIGHT;
        }

        @Override // mf0.b
        public void a(mf0.a aVar) {
            String str;
            BaseCameraView baseCameraView = BaseCameraView.this;
            int i = baseCameraView.g;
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
            com.microblink.blinkcard.util.b.g(baseCameraView, "Orientation changed to {}, host screen orientation is {}", aVar, str);
            BaseCameraView baseCameraView2 = BaseCameraView.this;
            com.microblink.blinkcard.util.b.g(baseCameraView2, "is host activity on sensor: {}", Boolean.valueOf(baseCameraView2.q()));
            BaseCameraView baseCameraView3 = BaseCameraView.this;
            com.microblink.blinkcard.util.b.g(baseCameraView3, "is flipped: {}", Boolean.valueOf(b(baseCameraView3.g, aVar)));
            if (BaseCameraView.this.q() && b(BaseCameraView.this.g, aVar)) {
                com.microblink.blinkcard.util.b.g(BaseCameraView.this, "Activity is flipped", new Object[0]);
                BaseCameraView baseCameraView4 = BaseCameraView.this;
                if (baseCameraView4.d != d.DESTROYED) {
                    int i3 = o5.a[aVar.ordinal()];
                    if (i3 == 1) {
                        i2 = 0;
                    } else if (i3 == 2) {
                        i2 = 8;
                    } else if (i3 == 3) {
                        i2 = 1;
                    } else if (i3 != 4) {
                        i2 = -1;
                    }
                    baseCameraView4.g = i2;
                    BaseCameraView baseCameraView5 = BaseCameraView.this;
                    baseCameraView5.x(baseCameraView5.getContext().getResources().getConfiguration());
                    BaseCameraView.this.getClass();
                    BaseCameraView.this.getClass();
                }
            }
            if (BaseCameraView.this.E(aVar)) {
                com.microblink.blinkcard.util.b.k(BaseCameraView.this, "{} orientation is allowed. Dispatching...", aVar);
                BaseCameraView.this.D = aVar;
                BaseCameraView baseCameraView6 = BaseCameraView.this;
                if (baseCameraView6.m) {
                    baseCameraView6.G();
                }
            }
        }
    }

    public enum d {
        DESTROYED,
        CREATED,
        STARTED,
        RESUMED
    }

    public interface e {
        void a(RectF rectF);
    }

    public BaseCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = false;
        this.c = null;
        this.d = d.DESTROYED;
        this.g = 1;
        this.h = CameraAspectMode.ASPECT_FILL;
        this.i = 1.0f;
        this.j = false;
        this.k = false;
        this.m = false;
        this.o = new ConcurrentLinkedQueue();
        this.r = null;
        this.s = new o2();
        this.t = 0;
        this.u = 0;
        this.v = false;
        this.w = new Handler();
        this.x = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        this.y = null;
        this.z = 0.0f;
        this.A = true;
        this.B = false;
        this.D = mf0.a.ORIENTATION_UNKNOWN;
        this.F = false;
        w(context);
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    static Rect[] F(RecognizerRunnerView recognizerRunnerView, Rect[] rectArr) {
        boolean zE;
        if (rectArr == null) {
            recognizerRunnerView.getClass();
            return null;
        }
        if (recognizerRunnerView.e == null) {
            return null;
        }
        Rect[] rectArr2 = new Rect[rectArr.length];
        for (int i = 0; i < rectArr.length; i++) {
            Rect rect = rectArr[i];
            RectF rectF = new RectF((rect.left + p.c.EDITION_2023_VALUE) / 2000.0f, (rect.top + p.c.EDITION_2023_VALUE) / 2000.0f, (rect.right + p.c.EDITION_2023_VALUE) / 2000.0f, (rect.bottom + p.c.EDITION_2023_VALUE) / 2000.0f);
            r4 r4Var = ((BaseCameraView) recognizerRunnerView).p;
            if (r4Var != null) {
                CameraType cameraTypeI = r4Var.i();
                zE = ((BaseCameraView) recognizerRunnerView).p.e();
                if (cameraTypeI != CameraType.CAMERA_BACKFACE) {
                    zE = !zE;
                }
            } else {
                zE = false;
            }
            if (zE) {
                float f = 1.0f - rectF.right;
                float f2 = 1.0f - rectF.bottom;
                rectF = new RectF(f, f2, rectF.width() + f, rectF.height() + f2);
            }
            rectArr2[i] = recognizerRunnerView.e.d(rectF);
        }
        return rectArr2;
    }

    private int getCameraRotation() {
        int i = this.g;
        if (i == 1) {
            return 90;
        }
        if (i != 8) {
            return i != 9 ? 0 : 270;
        }
        return 180;
    }

    private void w(Context context) {
        this.f = context.getResources().getConfiguration().orientation;
        int iB = b();
        this.g = iB;
        this.n = mf0.a.fromActivityInfoCode(iB);
        if (isInEditMode()) {
            llIIlIIlll lliiliilll = new llIIlIIlll(getContext(), this.h);
            this.e = lliiliilll;
            addView(lliiliilll.getView(), 0);
            return;
        }
        q4 q4VarC = q4.c();
        this.c = q4VarC;
        int i = this.g;
        com.microblink.blinkcard.util.b.a(c2.class, "Initializing default orientation to: {}", Integer.valueOf(i));
        v5 v5VarA = q4VarC.a();
        if (v5VarA == null ? false : q4VarC.h(v5VarA.h)) {
            com.microblink.blinkcard.util.b.a(c2.class, "Display orientation is blacklisted!", new Object[0]);
            c2.a = 0;
            c2.b = false;
        } else {
            c2.a = i;
            c2.b = true;
        }
        com.microblink.blinkcard.util.b.a(c2.class, "Default orientation initialized to: {}", Integer.valueOf(c2.a));
        if (!c2.b && this.g != 0) {
            throw new hg0.b("This device does not support having camera on non-landscape oriented activity. Please set activity orientation to landscape!");
        }
        Activity hostActivity = getHostActivity();
        int requestedOrientation = hostActivity.getRequestedOrientation();
        this.j = requestedOrientation == 10 || requestedOrientation == 4 || requestedOrientation == 6 || requestedOrientation == 7;
        int requestedOrientation2 = hostActivity.getRequestedOrientation();
        this.k = requestedOrientation2 == 2 || requestedOrientation2 == 12 || requestedOrientation2 == 11 || requestedOrientation2 == 13 || requestedOrientation2 == -1;
    }

    protected void A(o2 o2Var) {
        o2Var.c = p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void B(Runnable runnable) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            runnable.run();
        } else {
            this.w.post(runnable);
        }
    }

    protected final boolean C() {
        r4 r4Var = this.p;
        if (r4Var != null) {
            return r4Var.e();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean E(mf0.a aVar) {
        i iVar = this.E;
        if (iVar != null) {
            return iVar.a(aVar);
        }
        return aVar == mf0.a.fromActivityInfoCode(this.g);
    }

    protected final void G() {
        boolean zE;
        RectF rectF;
        r4 r4Var = this.p;
        if (r4Var == null) {
            com.microblink.blinkcard.util.b.l(this, "CameraView is already disposed. Cannot set metering areas!", new Object[0]);
            return;
        }
        RectF[] rectFArr = this.C;
        if (rectFArr == null) {
            r4Var.h(null);
            return;
        }
        Rect[] rectArr = new Rect[rectFArr.length];
        int i = 0;
        while (true) {
            RectF[] rectFArr2 = this.C;
            if (i >= rectFArr2.length) {
                this.p.h(rectArr);
                return;
            }
            RectF rectF2 = rectFArr2[i];
            if (rectF2 == null) {
                throw new NullPointerException("Metering area elements cannot be null!");
            }
            com.microblink.blinkcard.util.b.a(this, "Metering rect is for orientation {}!", this.D);
            int i2 = o5.a[this.D.ordinal()];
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
            r4 r4Var2 = this.p;
            if (r4Var2 != null) {
                CameraType cameraTypeI = r4Var2.i();
                zE = this.p.e();
                if (cameraTypeI != CameraType.CAMERA_BACKFACE) {
                    zE = !zE;
                }
            } else {
                zE = false;
            }
            if (zE) {
                com.microblink.blinkcard.util.b.a(this, "Metering rect is sensor upside down!", new Object[0]);
                float f5 = 1.0f - rectF2.right;
                float f6 = 1.0f - rectF2.bottom;
                rectF2 = new RectF(f5, f6, rectF2.width() + f5, rectF2.height() + f6);
            } else {
                com.microblink.blinkcard.util.b.a(this, "Metering rect is sensor normal!", new Object[0]);
            }
            RectF rectF3 = this.x;
            float fWidth4 = (rectF3.width() * rectF2.left) + rectF3.left;
            RectF rectF4 = this.x;
            float fHeight4 = (rectF4.height() * rectF2.top) + rectF4.top;
            RectF rectF5 = new RectF(fWidth4, fHeight4, (this.x.width() * rectF2.width()) + fWidth4, (this.x.height() * rectF2.height()) + fHeight4);
            int iRound = Math.round(rectF5.left * 2000.0f) - p.c.EDITION_2023_VALUE;
            int iRound2 = Math.round(rectF5.top * 2000.0f) - p.c.EDITION_2023_VALUE;
            Rect rect = new Rect(iRound, iRound2, Math.round(rectF5.width() * 2000.0f) + iRound, Math.round(rectF5.height() * 2000.0f) + iRound2);
            if (rect.left < -1000) {
                rect.left = HarvestErrorCodes.NSURLErrorBadURL;
            }
            if (rect.right > 1000) {
                rect.right = p.c.EDITION_2023_VALUE;
            }
            if (rect.top < -1000) {
                rect.top = HarvestErrorCodes.NSURLErrorBadURL;
            }
            if (rect.bottom > 1000) {
                rect.bottom = p.c.EDITION_2023_VALUE;
            }
            if (rect.isEmpty() || !rect.intersects(HarvestErrorCodes.NSURLErrorBadURL, HarvestErrorCodes.NSURLErrorBadURL, p.c.EDITION_2023_VALUE, p.c.EDITION_2023_VALUE)) {
                throw new IllegalArgumentException("Invalid metering area: " + rectF5.toString());
            }
            com.microblink.blinkcard.util.b.g(this, "Metering rect is {} (original rect was {})", rect, rectF5);
            rectArr[i] = rect;
            i++;
        }
    }

    public final void H(RectF[] rectFArr, boolean z) {
        this.C = rectFArr;
        this.m = z;
        G();
    }

    public final void I(boolean z, jf0.a aVar) {
        r4 r4Var = this.p;
        if (r4Var != null) {
            r4Var.k(z, aVar);
        } else {
            aVar.a(false);
        }
    }

    protected void a() {
    }

    protected final int b() {
        int rotation = (isInEditMode() ? (WindowManager) getContext().getSystemService("window") : (WindowManager) getHostActivity().getApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (m2.d(getContext())) {
            com.microblink.blinkcard.util.b.a(this, "Activity is in portrait", new Object[0]);
            if (rotation == 0) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 0", new Object[0]);
                return 1;
            }
            if (rotation == 2) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 180", new Object[0]);
                return 9;
            }
            if (rotation == 3) {
                com.microblink.blinkcard.util.b.a(this, "Screen orientation is 270", new Object[0]);
                this.F = true;
                return 1;
            }
            com.microblink.blinkcard.util.b.a(this, "Screen orientation is 90", new Object[0]);
            this.F = true;
            return 9;
        }
        com.microblink.blinkcard.util.b.a(this, "Activity is in landscape", new Object[0]);
        if (rotation == 1) {
            com.microblink.blinkcard.util.b.a(this, "Screen orientation is 90", new Object[0]);
            return 0;
        }
        if (rotation == 3) {
            com.microblink.blinkcard.util.b.a(this, "Screen orientation is 270", new Object[0]);
            return 8;
        }
        if (rotation == 0) {
            com.microblink.blinkcard.util.b.a(this, "Screen orientation is 0", new Object[0]);
            this.F = true;
            return 0;
        }
        com.microblink.blinkcard.util.b.a(this, "Screen orientation is 180", new Object[0]);
        this.F = true;
        return 8;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r1v19, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    public void create() {
        r4 h6Var;
        ?? illIIIllII;
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("It is not allowed to call create() on already created view (state is " + this.d.name() + ")");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new hg0.a("Create must be called from UI thread!");
        }
        if (getCameraFactorySettings().i == null) {
            throw new NullPointerException("You have to set camera factory settings before calling create()");
        }
        this.b = false;
        com.microblink.blinkcard.util.b.g(this, "Camera view create. Context = {}", getContext());
        if (this.a == null) {
            throw new NullPointerException("Please set CameraEventsListener with method setCameraEventsListener before calling create method!");
        }
        this.D = this.n;
        this.l = e();
        this.r = new d5(this.c, this.l);
        A(this.s);
        Context context = getContext();
        o0 o0Var = new o0(context);
        com.microblink.blinkcard.view.recognition.i iVarS = s();
        o2 o2Var = this.s;
        q1 q1Var = new q1(context, new e1());
        k5 k5Var = new k5();
        if (o2Var.g) {
            com.microblink.blinkcard.util.b.g(o0Var, "Using camera1 manager because either settings or device blacklist expect using legacy camera API", new Object[0]);
            h6Var = new h6(q1Var, k5Var, iVarS, o2Var);
        } else {
            q4 q4VarC = q4.c();
            v5 v5VarA = q4VarC.a();
            if (v5VarA == null ? false : q4VarC.h(v5VarA.m)) {
                com.microblink.blinkcard.util.b.g(o0Var, "Using camera1 manager because either settings or device blacklist expect using legacy camera API", new Object[0]);
                h6Var = new h6(q1Var, k5Var, iVarS, o2Var);
            } else {
                p5.a();
                try {
                    if (u5.a(o2Var.e, context)) {
                        com.microblink.blinkcard.util.b.g(o0Var, "Using camera2 manager", new Object[0]);
                        h6Var = new j0(context, q1Var, iVarS, o2Var);
                    } else {
                        com.microblink.blinkcard.util.b.g(o0Var, "Camera2 API not supported natively. Will use camera1 manager!", new Object[0]);
                        h6Var = new h6(q1Var, k5Var, iVarS, o2Var);
                    }
                } catch (AndroidException unused) {
                    com.microblink.blinkcard.util.b.b(o0Var, "Failed to query camera capabilities when deciding which camera manager to use! Will use camera1 API", new Object[0]);
                    h6Var = new h6(q1Var, k5Var, iVarS, o2Var);
                }
            }
        }
        this.p = h6Var;
        h6Var.o(this.q);
        q4 q4Var = this.c;
        o2 o2Var2 = this.s;
        r4 r4Var = this.p;
        v5 v5VarA2 = q4Var.a();
        if (v5VarA2 == null ? false : q4Var.h(v5VarA2.n)) {
            com.microblink.blinkcard.util.b.g(g5.class, "Creating CameraTextureView because of device list rule", new Object[0]);
            illIIIllII = new lIlIIIIlIl(q4Var.b);
        } else {
            int i = p3.a[o2Var2.h.ordinal()];
            if (i == 1) {
                com.microblink.blinkcard.util.b.g(g5.class, "Creating CameraSurfaceView because explicitly asked to", new Object[0]);
                illIIIllII = new IllIIIllII(q4Var.b);
            } else if (i == 2) {
                com.microblink.blinkcard.util.b.g(g5.class, "Creating CameraTextureView because explicitly asked to", new Object[0]);
                illIIIllII = new lIlIIIIlIl(q4Var.b);
            } else if (r4Var instanceof h6) {
                com.microblink.blinkcard.util.b.g(g5.class, "Defaulting to CameraTextureView", new Object[0]);
                illIIIllII = new lIlIIIIlIl(q4Var.b);
            } else {
                com.microblink.blinkcard.util.b.g(g5.class, "Defaulting to CameraSurfaceView", new Object[0]);
                illIIIllII = new IllIIIllII(q4Var.b);
            }
        }
        this.e = illIIIllII;
        illIIIllII.setAspectMode(this.h);
        this.e.setPreviewZoomScale(this.i);
        this.e.setCameraViewEventListener(new b());
        this.e.setHostActivityOrientation(this.g);
        this.e.setDeviceNaturalOrientationLandscape(this.F);
        addView(this.e.getView(), 0);
        this.d = d.CREATED;
    }

    protected boolean d() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    public void destroy() {
        if (this.d != d.CREATED) {
            throw new IllegalStateException("It is not allowed to call destroy() method on view that is not stopped. State is " + this.d.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new hg0.a("Destroy must be called from UI thread!");
        }
        com.microblink.blinkcard.util.b.g(this, "Camera view destroy. Context = {}", getContext());
        this.p.dispose();
        this.e.dispose();
        this.e = null;
        this.p = null;
        this.s.getClass();
        removeAllViews();
        this.d = d.DESTROYED;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ?? r0 = this.e;
        return (r0 == 0 || r0.getView() == null || !this.e.getView().dispatchTouchEvent(motionEvent)) ? false : true;
    }

    protected mf0.b e() {
        return new c();
    }

    protected final void g() {
        if (!this.s.l) {
            throw new IllegalStateException("High res frame capture is not enabled!");
        }
        this.p.f();
    }

    public CameraAspectMode getAspectMode() {
        return this.h;
    }

    public com.microblink.blinkcard.view.b getCameraEventsListener() {
        return this.a;
    }

    protected o2 getCameraFactorySettings() {
        return this.s;
    }

    public final int getCameraPreviewHeight() {
        return this.u;
    }

    public final int getCameraPreviewWidth() {
        return this.t;
    }

    protected int getCameraSensorOrientation() {
        return this.p.c();
    }

    public final d getCameraViewState() {
        return this.d;
    }

    protected final int getConfigurationOrientation() {
        return this.f;
    }

    public mf0.a getCurrentOrientation() {
        return this.D;
    }

    public final int getHighResFrameLimit() {
        return this.s.k;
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
        return this.g;
    }

    public final mf0.a getInitialOrientation() {
        return this.n;
    }

    public final CameraType getOpenedCameraType() {
        r4 r4Var = this.p;
        if (r4Var != null) {
            return r4Var.i();
        }
        return null;
    }

    public float getPreviewZoomScale() {
        return this.i;
    }

    public RectF getVisiblePart() {
        return this.x;
    }

    public final float getZoomLevel() {
        return this.z;
    }

    public void i(mf0.b bVar) {
        d dVar = this.d;
        if (dVar != d.DESTROYED && dVar != d.CREATED) {
            throw new IllegalStateException("Method addOrientationChangeListener must be called before calling start()");
        }
        this.o.add(bVar);
    }

    public void j(Configuration configuration) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new hg0.a("ChangeConfiguration must be called from UI thread!");
        }
        com.microblink.blinkcard.util.b.g(this, "changeConfiguration: Context: {}", getContext());
        this.f = configuration.orientation;
        this.g = b();
        x(configuration);
    }

    public final void k() {
        r4 r4Var = this.p;
        if (r4Var != null) {
            r4Var.j();
        }
    }

    public final Boolean l() {
        r4 r4Var = this.p;
        if (r4Var != null) {
            return r4Var.g();
        }
        return null;
    }

    public final boolean m() {
        return this.v;
    }

    public final boolean o() {
        r4 r4Var = this.p;
        if (r4Var != null) {
            return r4Var.n();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r3v20, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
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
        com.microblink.blinkcard.util.b.a(this, "Camera preview ({} childs) layouting to: top: {} bottom: {}, left: {}, right: {} (changed: {}) ", Integer.valueOf(getChildCount()), Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(i3), Boolean.valueOf(z));
        if (getChildCount() == 0) {
            com.microblink.blinkcard.util.b.n(this, "Camera view has no children?!?", new Object[0]);
            return;
        }
        int i9 = i3 - i;
        int i10 = i4 - i2;
        if (i9 == 0 || i10 == 0) {
            com.microblink.blinkcard.util.b.n(this, "Layout size is 0x0?!?", new Object[0]);
            return;
        }
        ?? r2 = this.e;
        if (r2 == 0) {
            com.microblink.blinkcard.util.b.b(this, "Create not called. Cannot layout view!", new Object[0]);
            return;
        }
        int size = View.MeasureSpec.getSize(r2.getView().getMeasuredWidth());
        int size2 = View.MeasureSpec.getSize(this.e.getView().getMeasuredHeight());
        com.microblink.blinkcard.util.b.a(this, "Camera surface view size is {}x{}", Integer.valueOf(size), Integer.valueOf(size2));
        com.microblink.blinkcard.util.b.a(this, "Base camera view size: {}x{}", Integer.valueOf(i9), Integer.valueOf(i10));
        int i11 = (i9 - size) / 2;
        int i12 = (i9 + size) / 2;
        int i13 = (i10 - size2) / 2;
        int i14 = (i10 + size2) / 2;
        if (this.h == CameraAspectMode.ASPECT_FIT) {
            com.microblink.blinkcard.util.b.a(this, "Layouting in ASPECT_FIT mode", new Object[0]);
            RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            if (this.y != null && !rectF.equals(this.x)) {
                this.y.a(rectF);
            }
            this.x = rectF;
            i5 = i11;
            i7 = i12;
            i6 = i13;
            i8 = i14;
        } else {
            com.microblink.blinkcard.util.b.a(this, "Layouting in ASPECT_FILL mode", new Object[0]);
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
            if (m2.d(getContext())) {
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
            if (this.y != null && !rectF2.equals(this.x)) {
                this.y.a(rectF2);
            }
            this.x = rectF2;
            com.microblink.blinkcard.util.b.a(this, "Visible ROI: " + this.x.toString(), new Object[0]);
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        this.t = i7 - i5;
        this.u = i8 - i6;
        com.microblink.blinkcard.util.b.g(this, "Layouting camera surface view: Left: {}, Top: {}, Right: {}, Bottom: {}", Integer.valueOf(i11), Integer.valueOf(i13), Integer.valueOf(i12), Integer.valueOf(i14));
        this.e.getView().layout(i11, i13, i12, i14);
        for (int i15 = 1; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            com.microblink.blinkcard.util.b.g(this, "Layouting child {}: Left: {}, Top: {}, Right: {}, Bottom: {}", Integer.valueOf(i15), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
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
        com.microblink.blinkcard.util.b.a(this, "Measured dimension: {}x{}", Integer.valueOf(iResolveSize), Integer.valueOf(iResolveSize2));
        setMeasuredDimension(iResolveSize, iResolveSize2);
    }

    protected abstract boolean p();

    public void pause() {
        if (this.d != d.RESUMED) {
            throw new IllegalStateException("Cannot pause view that has not been resumed. Please make sure that your view has been resumed with resume() method. State is " + this.d.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new hg0.a("Pause must be called from UI thread!");
        }
        com.microblink.blinkcard.util.b.g(this, "Camera view pause. Context = {}", getContext());
        d5 d5Var = this.r;
        if (d5Var != null) {
            d5Var.disable();
        }
        r4 r4Var = this.p;
        if (r4Var != null) {
            r4Var.m();
            this.v = false;
        }
        this.d = d.STARTED;
    }

    protected final boolean q() {
        if (this.j) {
            return true;
        }
        if (this.k || getHostActivity().isInMultiWindowMode()) {
            try {
                return Settings.System.getInt(getContext().getContentResolver(), "accelerometer_rotation") == 1;
            } catch (Settings.SettingNotFoundException e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    public void resume() {
        if (this.d != d.STARTED) {
            throw new IllegalStateException("Cannot resume view that has not been started. Please call start() first. State is " + this.d.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new hg0.a("Resume must be called from UI thread!");
        }
        com.microblink.blinkcard.util.b.g(this, "Camera view resume. Context = {}", getContext());
        this.d = d.RESUMED;
        if (getContext().checkSelfPermission("android.permission.CAMERA") != 0) {
            this.a.g();
            return;
        }
        if (this.b) {
            return;
        }
        d5 d5Var = this.r;
        if (d5Var != null) {
            d5Var.enable();
        }
        Context context = getContext();
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            com.microblink.blinkcard.util.b.b(this, "Will not open camera because activity is already finishing.", new Object[0]);
            return;
        }
        if (d()) {
            this.e.setRotation(getCameraRotation());
            this.s.f = this.z;
            this.p.l(getContext(), this.s, new com.microblink.blinkcard.view.d(this));
            return;
        }
        this.v = false;
        this.b = true;
        com.microblink.blinkcard.view.b bVar = this.a;
        if (bVar != null) {
            bVar.onError(new Exception("Initialization failed!"));
        }
    }

    protected abstract com.microblink.blinkcard.view.recognition.i s();

    public void setAspectMode(CameraAspectMode cameraAspectMode) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("Method setAspectMode must be called before calling create()");
        }
        this.h = cameraAspectMode;
        if (cameraAspectMode == null) {
            this.h = CameraAspectMode.ASPECT_FILL;
        }
    }

    public void setCameraEventsListener(com.microblink.blinkcard.view.b bVar) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("Method setCameraEventsListener must be called before calling create()");
        }
        this.a = bVar;
    }

    public final void setCameraFrameFactory(t0 t0Var) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.s.i = t0Var;
    }

    public void setCameraType(CameraType cameraType) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("Method setCameraType must be called before calling create()");
        }
        if (cameraType != null) {
            this.s.e = cameraType;
        }
    }

    public final void setForceUseLegacyCamera(boolean z) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.s.g = z;
    }

    public void setHighResFrameCaptureEnabled(boolean z) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.s.l = z;
    }

    public final void setHighResFrameLimit(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("High res frame limit has to be at least 1");
        }
        this.s.k = i;
    }

    public void setInitialOrientation(mf0.a aVar) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("Method setInitialOrientation must be called before calling create()");
        }
        if (aVar != null) {
            this.n = aVar;
        }
    }

    public final void setOnActivityFlipListener(g gVar) {
    }

    public final void setOnSizeChangedListener(h hVar) {
    }

    public final void setOptimizeCameraForNearScan(boolean z) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.s.b = z;
    }

    public void setOrientationAllowedListener(i iVar) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("Method setOrientationAllowedListener must be called before calling create()");
        }
        this.E = iVar;
    }

    public final void setPinchToZoomAllowed(boolean z) {
        this.B = z;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    public void setPreviewZoomScale(float f) {
        this.i = f;
        ?? r0 = this.e;
        if (r0 != 0) {
            r0.setPreviewZoomScale(f);
        }
    }

    public final void setRequestAutofocusOnShakingStopInContinousAutofocusMode(boolean z) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.s.j = z;
    }

    public final void setRequestedSurfaceViewForCameraDisplay(CameraSurface cameraSurface) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        this.s.h = cameraSurface;
    }

    public void setShakeListener(kf0.a aVar) {
        this.q = aVar;
    }

    public final void setTapToFocusAllowed(boolean z) {
        this.A = z;
    }

    public final void setVideoResolutionPreset(VideoResolutionPreset videoResolutionPreset) {
        if (this.d != d.DESTROYED) {
            throw new IllegalStateException("This method can only be called before calling create().");
        }
        o2 o2Var = this.s;
        if (videoResolutionPreset != null) {
            o2Var.a = videoResolutionPreset;
        } else {
            o2Var.getClass();
            o2Var.a = VideoResolutionPreset.VIDEO_RESOLUTION_DEFAULT;
        }
    }

    protected void setVisiblePartUpdateListener(e eVar) {
        this.y = eVar;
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
        this.z = f;
        r4 r4Var = this.p;
        if (r4Var != null) {
            r4Var.p(f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    public void start() {
        if (this.d != d.CREATED) {
            throw new IllegalStateException("Cannot start view that has not been created. Please call create() first. State is " + this.d.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new hg0.a("Start must be called from UI thread!");
        }
        com.microblink.blinkcard.util.b.g(this, "Camera view start. Context = {}", getContext());
        this.b = false;
        this.e.b(this.p);
        this.d = d.STARTED;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    public void stop() {
        if (this.d != d.STARTED) {
            throw new IllegalStateException("Cannot stop view that has not been paused. Please call pause() method first. State is " + this.d.name());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new hg0.a("Stop must be called from UI thread!");
        }
        com.microblink.blinkcard.util.b.g(this, "Camera view stop. Context = {}", getContext());
        this.e.a();
        this.d = d.CREATED;
    }

    protected void v() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    protected void x(Configuration configuration) {
        this.e.setRotation(getCameraRotation());
        this.e.setHostActivityOrientation(this.g);
        this.e.getView().dispatchConfigurationChanged(configuration);
    }
}
