package ye0;

import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import ze0.d;
import ze0.f;
import ze0.g;
import ze0.h;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public abstract class b extends a {
    private boolean a;
    private h b;
    private d c;
    private f d;
    private g e;

    protected b() {
        t();
    }

    private void t() {
        n();
        if (this.b == null || this.c == null || this.d == null || this.e == null) {
            throw new IllegalStateException("setup incomplete");
        }
    }

    @Override // ye0.a
    public boolean a() {
        return this.a;
    }

    public boolean animateAdd(RecyclerView.f0 f0Var) {
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateAdd(id = " + f0Var.getItemId() + ", position = " + f0Var.getLayoutPosition() + ")");
        }
        return this.c.y(f0Var);
    }

    public boolean animateChange(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
        if (f0Var == f0Var2) {
            return this.e.y(f0Var, i, i2, i3, i4);
        }
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateChange(old.id = " + (f0Var != null ? Long.toString(f0Var.getItemId()) : "-") + ", old.position = " + (f0Var != null ? Long.toString(f0Var.getLayoutPosition()) : "-") + ", new.id = " + (f0Var2 != null ? Long.toString(f0Var2.getItemId()) : "-") + ", new.position = " + (f0Var2 != null ? Long.toString(f0Var2.getLayoutPosition()) : "-") + ", fromX = " + i + ", fromY = " + i2 + ", toX = " + i3 + ", toY = " + i4 + ")");
        }
        return this.d.y(f0Var, f0Var2, i, i2, i3, i4);
    }

    public boolean animateMove(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateMove(id = " + f0Var.getItemId() + ", position = " + f0Var.getLayoutPosition() + ", fromX = " + i + ", fromY = " + i2 + ", toX = " + i3 + ", toY = " + i4 + ")");
        }
        return this.e.y(f0Var, i, i2, i3, i4);
    }

    public boolean animateRemove(RecyclerView.f0 f0Var) {
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateRemove(id = " + f0Var.getItemId() + ", position = " + f0Var.getLayoutPosition() + ")");
        }
        return this.b.y(f0Var);
    }

    @Override // ye0.a
    public boolean b() {
        if (this.a && !isRunning()) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "dispatchFinishedWhenDone()");
        }
        return super.b();
    }

    public void endAnimation(RecyclerView.f0 f0Var) {
        k(f0Var);
        this.e.m(f0Var);
        this.d.m(f0Var);
        this.b.m(f0Var);
        this.c.m(f0Var);
        this.e.k(f0Var);
        this.d.k(f0Var);
        this.b.k(f0Var);
        this.c.k(f0Var);
        if (this.b.u(f0Var) && this.a) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [remove]");
        }
        if (this.c.u(f0Var) && this.a) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [add]");
        }
        if (this.d.u(f0Var) && this.a) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [change]");
        }
        if (this.e.u(f0Var) && this.a) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [move]");
        }
        b();
    }

    public void endAnimations() {
        this.e.i();
        this.b.i();
        this.c.i();
        this.d.i();
        if (isRunning()) {
            this.e.h();
            this.c.h();
            this.d.h();
            this.b.b();
            this.e.b();
            this.c.b();
            this.d.b();
            dispatchAnimationsFinished();
        }
    }

    public boolean isRunning() {
        return this.b.p() || this.c.p() || this.d.p() || this.e.p();
    }

    protected void k(RecyclerView.f0 f0Var) {
        q0.e(f0Var.itemView).c();
    }

    protected boolean l() {
        return this.b.o() || this.e.o() || this.d.o() || this.c.o();
    }

    protected abstract void m();

    protected abstract void n();

    protected void o() {
        boolean zO = this.b.o();
        boolean zO2 = this.e.o();
        boolean zO3 = this.d.o();
        boolean zO4 = this.c.o();
        long removeDuration = zO ? getRemoveDuration() : 0L;
        long moveDuration = zO2 ? getMoveDuration() : 0L;
        long changeDuration = zO3 ? getChangeDuration() : 0L;
        if (zO) {
            this.b.w(false, 0L);
        }
        if (zO2) {
            this.e.w(zO, removeDuration);
        }
        if (zO3) {
            this.d.w(zO, removeDuration);
        }
        if (zO4) {
            boolean z = zO || zO2 || zO3;
            this.c.w(z, z ? removeDuration + Math.max(moveDuration, changeDuration) : 0L);
        }
    }

    protected void p(d dVar) {
        this.c = dVar;
    }

    protected void q(f fVar) {
        this.d = fVar;
    }

    protected void r(g gVar) {
        this.e = gVar;
    }

    public void runPendingAnimations() {
        if (l()) {
            m();
        }
    }

    protected void s(h hVar) {
        this.b = hVar;
    }
}
