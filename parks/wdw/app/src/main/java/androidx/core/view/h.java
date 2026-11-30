package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f7170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f7171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f7172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VelocityTracker f7173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f7178j;

    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i6);
    }

    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i6);
    }

    public h(Context context, i iVar) {
        this(context, iVar, new b() { // from class: androidx.core.view.f
            @Override // androidx.core.view.h.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i6) {
                h.c(context2, iArr, motionEvent, i6);
            }
        }, new a() { // from class: androidx.core.view.g
            @Override // androidx.core.view.h.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i6) {
                return h.f(velocityTracker, motionEvent, i6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = u0.g(context, viewConfiguration, motionEvent.getDeviceId(), i6, motionEvent.getSource());
        iArr[1] = u0.f(context, viewConfiguration, motionEvent.getDeviceId(), i6, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i6) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f7176h == source && this.f7177i == deviceId && this.f7175g == i6) {
            return false;
        }
        this.f7171c.a(this.f7169a, this.f7178j, motionEvent, i6);
        this.f7176h = source;
        this.f7177i = deviceId;
        this.f7175g = i6;
        return true;
    }

    private float e(MotionEvent motionEvent, int i6) {
        if (this.f7173e == null) {
            this.f7173e = VelocityTracker.obtain();
        }
        return this.f7172d.a(this.f7173e, motionEvent, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i6) {
        o0.a(velocityTracker, motionEvent);
        o0.b(velocityTracker, CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
        return o0.d(velocityTracker, i6);
    }

    public void g(MotionEvent motionEvent, int i6) {
        boolean zD = d(motionEvent, i6);
        if (this.f7178j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f7173e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f7173e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i6) * this.f7170b.a();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f7174f) && fSignum != 0.0f)) {
            this.f7170b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f7178j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i7 = iArr[1];
        float fMax = Math.max(-i7, Math.min(fE, i7));
        this.f7174f = this.f7170b.b(fMax) ? fMax : 0.0f;
    }

    h(Context context, i iVar, b bVar, a aVar) {
        this.f7175g = -1;
        this.f7176h = -1;
        this.f7177i = -1;
        this.f7178j = new int[]{Integer.MAX_VALUE, 0};
        this.f7169a = context;
        this.f7170b = iVar;
        this.f7171c = bVar;
        this.f7172d = aVar;
    }
}
