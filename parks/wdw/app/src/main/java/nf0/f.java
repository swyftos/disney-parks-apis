package nf0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes36.dex */
@Instrumented
public abstract class f extends b<c> {
    public f(mf0.a aVar) {
        super(aVar);
    }

    @Override // nf0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(c cVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemChangeAnimMgr", "dispatchChangeStarting(" + g0Var + ")");
        }
        this.a.dispatchChangeStarting(g0Var, g0Var == cVar.b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // nf0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(c cVar, RecyclerView.g0 g0Var) {
        RecyclerView.g0 g0Var2 = cVar.b;
        if (g0Var2 != null && (g0Var == null || g0Var2 == g0Var)) {
            r(cVar, g0Var2);
            e(cVar, cVar.b);
            cVar.a(cVar.b);
        }
        RecyclerView.g0 g0Var3 = cVar.a;
        if (g0Var3 != null && (g0Var == null || g0Var3 == g0Var)) {
            r(cVar, g0Var3);
            e(cVar, cVar.a);
            cVar.a(cVar.a);
        }
        return cVar.b == null && cVar.a == null;
    }

    public long C() {
        return this.a.getChangeDuration();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // nf0.b
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void t(c cVar) {
        if (cVar.b != null) {
            F(cVar);
        }
        if (cVar.a != null) {
            E(cVar);
        }
    }

    protected abstract void E(c cVar);

    protected abstract void F(c cVar);

    public abstract boolean y(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4);

    @Override // nf0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(c cVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemChangeAnimMgr", "dispatchChangeFinished(" + g0Var + ")");
        }
        this.a.dispatchChangeFinished(g0Var, g0Var == cVar.b);
    }
}
