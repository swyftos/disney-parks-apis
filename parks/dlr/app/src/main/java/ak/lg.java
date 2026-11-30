package ak;

import android.app.Application;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class lg {

    @Nullable
    public final Application a;

    @NotNull
    public final gj.t b;

    @Nullable
    public VelocityTracker c;
    public double d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public double n;
    public long o;

    @Nullable
    public a p;

    public interface a {
        void a(@NotNull fk fkVar);
    }

    public lg(@Nullable Application application, @NotNull gj.t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        this.a = application;
        this.b = tVar;
        this.m = Long.MIN_VALUE;
    }

    public void a() {
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        this.m = Long.MIN_VALUE;
    }

    public void b(@NotNull fk fkVar) {
        Intrinsics.checkNotNullParameter(fkVar, "gestureResult");
    }

    public final void c(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        this.e = rawX;
        this.f = rawY;
        this.g = u2.a.a(rawX, this.a);
        this.h = u2.a.a(rawY, this.a);
        this.m = this.b.a();
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker == null) {
            this.c = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        VelocityTracker velocityTracker2 = this.c;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
    }

    public final void d(@NotNull MotionEvent motionEvent) {
        int i;
        Resources resources;
        DisplayMetrics displayMetrics;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        if (this.m == Long.MIN_VALUE) {
            return;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        VelocityTracker velocityTracker = this.c;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        VelocityTracker velocityTracker2 = this.c;
        if (velocityTracker2 != null) {
            velocityTracker2.computeCurrentVelocity(ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
            VelocityTracker velocityTracker3 = this.c;
            int xVelocity = (int) ((velocityTracker3 != null ? velocityTracker3.getXVelocity(pointerId) : 0.0f) + 0.5f);
            VelocityTracker velocityTracker4 = this.c;
            int yVelocity = (int) ((velocityTracker4 != null ? velocityTracker4.getYVelocity(pointerId) : 0.0f) + 0.5f);
            Application application = this.a;
            int i2 = 160;
            float f = 160;
            int i3 = (int) ((xVelocity / (((application == null || (resources2 = application.getResources()) == null || (displayMetrics2 = resources2.getDisplayMetrics()) == null) ? 160 : displayMetrics2.densityDpi) / f)) + 0.5f);
            Application application2 = this.a;
            if (application2 != null && (resources = application2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                i2 = displayMetrics.densityDpi;
            }
            this.d = Math.sqrt(Math.pow((int) ((yVelocity / (i2 / f)) + 0.5f), 2.0d) + Math.pow(i3, 2.0d));
        }
        this.i = u2.a.a(rawX, this.a);
        int iA = u2.a.a(rawY, this.a);
        this.j = iA;
        this.k = rawX;
        this.l = rawY;
        float f2 = this.g;
        float f3 = this.h;
        float f4 = this.i - f2;
        float f5 = iA - f3;
        this.n = Math.sqrt((f5 * f5) + (f4 * f4));
        this.o = this.b.a() - this.m;
        fk fkVar = new fk();
        fkVar.e = this.n;
        fkVar.f = this.d;
        double d = this.k;
        fkVar.g = d;
        fkVar.h = this.l;
        fkVar.i = u2.a.a((int) d, this.a);
        fkVar.j = u2.a.a((int) fkVar.h, this.a);
        if (this.n > 24.0d) {
            if (this.d > 1000.0d) {
                fkVar.b = 10;
            } else {
                fkVar.b = 9;
            }
            float f10 = this.i - this.g;
            float f11 = this.j - this.h;
            if (Math.abs(f10) > Math.abs(f11)) {
                i = f10 > 0.0f ? 4 : 3;
            } else {
                i = f11 > 0.0f ? 2 : 1;
            }
            fkVar.d = i;
        } else if (this.o < 500) {
            fkVar.b = 6;
        } else {
            fkVar.b = 8;
        }
        b(fkVar);
        a aVar = this.p;
        if (aVar != null) {
            aVar.a(fkVar);
        }
        a();
    }
}
