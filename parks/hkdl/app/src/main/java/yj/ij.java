package yj;

import android.app.Application;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ij implements lg.a {
    public final ej.t a;
    public final lg b;
    public long c;
    public vh d;

    public ij(Application application, ej.t tVar) {
        lg lgVar = new lg(application, tVar);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(lgVar, "genericGestureDetector");
        this.a = tVar;
        this.b = lgVar;
        lgVar.p = this;
    }

    @Override // yj.lg.a
    public final void a(fk fkVar) {
        ih ihVar;
        vh vhVar;
        Intrinsics.checkNotNullParameter(fkVar, "result");
        switch (fkVar.b) {
            case 6:
            case 8:
            case 9:
            case 10:
                ihVar = new ih(this.c, fkVar);
                break;
            case 7:
            default:
                ihVar = null;
                break;
        }
        if (ihVar == null || (vhVar = this.d) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(ihVar, "event");
        a9 a9Var = vhVar.c;
        synchronized (a9Var) {
            Intrinsics.checkNotNullParameter(ihVar, "event");
            a9Var.a.add(ihVar);
        }
    }

    public final void b(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        if (motionEvent.getPointerCount() > 1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = this.a.a();
            this.b.a();
            this.b.b(motionEvent);
        } else {
            if (actionMasked == 1) {
                this.b.d(motionEvent);
                return;
            }
            if (actionMasked != 2) {
                this.b.a();
                return;
            }
            lg lgVar = this.b;
            lgVar.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            if (lgVar.m == Long.MIN_VALUE || (velocityTracker = lgVar.c) == null) {
                return;
            }
            velocityTracker.addMovement(motionEvent);
        }
    }
}
