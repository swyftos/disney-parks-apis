package nf0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes36.dex */
@Instrumented
public abstract class g extends b<i> {
    public g(mf0.a aVar) {
        super(aVar);
    }

    @Override // nf0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(i iVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemMoveAnimMgr", "dispatchMoveStarting(" + g0Var + ")");
        }
        this.a.dispatchMoveStarting(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // nf0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(i iVar, RecyclerView.g0 g0Var) {
        RecyclerView.g0 g0Var2 = iVar.a;
        if (g0Var2 == null) {
            return false;
        }
        if (g0Var != null && g0Var2 != g0Var) {
            return false;
        }
        r(iVar, g0Var2);
        e(iVar, iVar.a);
        iVar.a(iVar.a);
        return true;
    }

    public long C() {
        return this.a.getMoveDuration();
    }

    public abstract boolean y(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4);

    @Override // nf0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(i iVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemMoveAnimMgr", "dispatchMoveFinished(" + g0Var + ")");
        }
        this.a.dispatchMoveFinished(g0Var);
    }
}
