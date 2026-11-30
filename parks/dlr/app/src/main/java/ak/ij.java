package ak;

import android.app.Application;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class ij implements lg.a {

    @NotNull
    public final gj.t a;

    @NotNull
    public final lg b;
    public long c;

    @Nullable
    public vh d;

    public ij(Application application, gj.t tVar) {
        lg lgVar = new lg(application, tVar);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(lgVar, "genericGestureDetector");
        this.a = tVar;
        this.b = lgVar;
        lgVar.p = this;
    }

    @Override // ak.lg.a
    public final void a(@NotNull fk fkVar) {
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

    public final void b(@NotNull MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        if (motionEvent.getPointerCount() > 1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = this.a.a();
            this.b.a();
            this.b.c(motionEvent);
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
