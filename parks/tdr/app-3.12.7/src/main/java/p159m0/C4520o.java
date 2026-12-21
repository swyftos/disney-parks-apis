package p159m0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: m0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DifferentialMotionFlingController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C4520o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f47763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC4521p f47764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f47765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f47766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f47767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f47768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f47769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f47770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f47772j;

    /* JADX INFO: renamed from: m0.o$a */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: renamed from: m0.o$b */
    /* JADX INFO: compiled from: DifferentialMotionFlingController.java */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public C4520o(Context context, InterfaceC4521p interfaceC4521p) {
        this(context, interfaceC4521p, new b() { // from class: m0.m
            @Override // p159m0.C4520o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                C4520o.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: m0.n
            @Override // p159m0.C4520o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return C4520o.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = U.g(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = U.f(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f47770h == source && this.f47771i == deviceId && this.f47769g == i10) {
            return false;
        }
        this.f47765c.a(this.f47763a, this.f47772j, motionEvent, i10);
        this.f47770h = source;
        this.f47771i = deviceId;
        this.f47769g = i10;
        return true;
    }

    private float e(MotionEvent motionEvent, int i10) {
        if (this.f47767e == null) {
            this.f47767e = VelocityTracker.obtain();
        }
        return this.f47766d.a(this.f47767e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        N.a(velocityTracker, motionEvent);
        N.b(velocityTracker, 1000);
        return N.d(velocityTracker, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f47772j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f47767e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f47767e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.f47764b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f47768f) && fSignum != 0.0f)) {
            this.f47764b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f47772j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fE, i11));
        this.f47768f = this.f47764b.a(fMax) ? fMax : 0.0f;
    }

    C4520o(Context context, InterfaceC4521p interfaceC4521p, b bVar, a aVar) {
        this.f47769g = -1;
        this.f47770h = -1;
        this.f47771i = -1;
        this.f47772j = new int[]{Integer.MAX_VALUE, 0};
        this.f47763a = context;
        this.f47764b = interfaceC4521p;
        this.f47765c = bVar;
        this.f47766d = aVar;
    }
}
