package mf0;

import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import nf0.d;
import nf0.f;
import nf0.g;
import nf0.h;

/* JADX INFO: loaded from: classes36.dex */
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

    @Override // mf0.a
    public boolean a() {
        return this.a;
    }

    public boolean animateAdd(RecyclerView.g0 g0Var) {
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateAdd(id = " + g0Var.getItemId() + ", position = " + g0Var.getLayoutPosition() + ")");
        }
        return this.c.y(g0Var);
    }

    public boolean animateChange(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4) {
        if (g0Var == g0Var2) {
            return this.e.y(g0Var, i, i2, i3, i4);
        }
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateChange(old.id = " + (g0Var != null ? Long.toString(g0Var.getItemId()) : "-") + ", old.position = " + (g0Var != null ? Long.toString(g0Var.getLayoutPosition()) : "-") + ", new.id = " + (g0Var2 != null ? Long.toString(g0Var2.getItemId()) : "-") + ", new.position = " + (g0Var2 != null ? Long.toString(g0Var2.getLayoutPosition()) : "-") + ", fromX = " + i + ", fromY = " + i2 + ", toX = " + i3 + ", toY = " + i4 + ")");
        }
        return this.d.y(g0Var, g0Var2, i, i2, i3, i4);
    }

    public boolean animateMove(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateMove(id = " + g0Var.getItemId() + ", position = " + g0Var.getLayoutPosition() + ", fromX = " + i + ", fromY = " + i2 + ", toX = " + i3 + ", toY = " + i4 + ")");
        }
        return this.e.y(g0Var, i, i2, i3, i4);
    }

    public boolean animateRemove(RecyclerView.g0 g0Var) {
        if (this.a) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "animateRemove(id = " + g0Var.getItemId() + ", position = " + g0Var.getLayoutPosition() + ")");
        }
        return this.b.y(g0Var);
    }

    @Override // mf0.a
    public boolean b() {
        if (this.a && !isRunning()) {
            LogInstrumentation.d("ARVGeneralItemAnimator", "dispatchFinishedWhenDone()");
        }
        return super.b();
    }

    public void endAnimation(RecyclerView.g0 g0Var) {
        k(g0Var);
        this.e.m(g0Var);
        this.d.m(g0Var);
        this.b.m(g0Var);
        this.c.m(g0Var);
        this.e.k(g0Var);
        this.d.k(g0Var);
        this.b.k(g0Var);
        this.c.k(g0Var);
        if (this.b.u(g0Var) && this.a) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [remove]");
        }
        if (this.c.u(g0Var) && this.a) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [add]");
        }
        if (this.d.u(g0Var) && this.a) {
            throw new IllegalStateException("after animation is cancelled, item should not be in the active animation list [change]");
        }
        if (this.e.u(g0Var) && this.a) {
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

    protected void k(RecyclerView.g0 g0Var) {
        r0.e(g0Var.itemView).c();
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
