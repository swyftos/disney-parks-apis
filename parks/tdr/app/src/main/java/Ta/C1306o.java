package Ta;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: n0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DifferentialMotionFlingController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1306o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1307p f19019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f19020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f19021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f19022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f19023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f19027j;

    /* JADX INFO: renamed from: n0.o$a */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i5);
    }

    /* JADX INFO: renamed from: n0.o$b */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i5);
    }

    public C1306o(Context context, InterfaceC1307p interfaceC1307p) {
        this(context, interfaceC1307p, new b() { // from class: n0.m
            @Override // Ta.C1306o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i5) {
                C1306o.c(context2, iArr, motionEvent, i5);
            }
        }, new a() { // from class: n0.n
            @Override // Ta.C1306o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i5) {
                return C1306o.f(velocityTracker, motionEvent, i5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i5) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = U.g(context, viewConfiguration, motionEvent.getDeviceId(), i5, motionEvent.getSource());
        iArr[1] = U.f(context, viewConfiguration, motionEvent.getDeviceId(), i5, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i5) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f19025h == source && this.f19026i == deviceId && this.f19024g == i5) {
            return false;
        }
        this.f19020c.a(this.f19018a, this.f19027j, motionEvent, i5);
        this.f19025h = source;
        this.f19026i = deviceId;
        this.f19024g = i5;
        return true;
    }

    private float e(MotionEvent motionEvent, int i5) {
        if (this.f19022e == null) {
            this.f19022e = VelocityTracker.obtain();
        }
        return this.f19021d.a(this.f19022e, motionEvent, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i5) {
        N.a(velocityTracker, motionEvent);
        N.b(velocityTracker, 1000);
        return N.d(velocityTracker, i5);
    }

    public void g(MotionEvent motionEvent, int i5) {
        boolean zD = d(motionEvent, i5);
        if (this.f19027j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f19022e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f19022e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i5) * this.f19019b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f19023f) && fSignum != 0.0f)) {
            this.f19019b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f19027j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i6 = iArr[1];
        float fMax = Math.max(-i6, Math.min(fE, i6));
        this.f19023f = this.f19019b.a(fMax) ? fMax : 0.0f;
    }

    C1306o(Context context, InterfaceC1307p interfaceC1307p, b bVar, a aVar) {
        this.f19024g = -1;
        this.f19025h = -1;
        this.f19026i = -1;
        this.f19027j = new int[]{Integer.MAX_VALUE, 0};
        this.f19018a = context;
        this.f19019b = interfaceC1307p;
        this.f19020c = bVar;
        this.f19021d = aVar;
    }
}
