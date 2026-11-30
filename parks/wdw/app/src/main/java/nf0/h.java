package nf0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes36.dex */
@Instrumented
public abstract class h extends b<j> {
    public h(mf0.a aVar) {
        super(aVar);
    }

    @Override // nf0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(j jVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemRemoveAnimMgr", "dispatchRemoveStarting(" + g0Var + ")");
        }
        this.a.dispatchRemoveStarting(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // nf0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(j jVar, RecyclerView.g0 g0Var) {
        RecyclerView.g0 g0Var2 = jVar.a;
        if (g0Var2 == null) {
            return false;
        }
        if (g0Var != null && g0Var2 != g0Var) {
            return false;
        }
        r(jVar, g0Var2);
        e(jVar, jVar.a);
        jVar.a(jVar.a);
        return true;
    }

    public long C() {
        return this.a.getRemoveDuration();
    }

    public abstract boolean y(RecyclerView.g0 g0Var);

    @Override // nf0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(j jVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemRemoveAnimMgr", "dispatchRemoveFinished(" + g0Var + ")");
        }
        this.a.dispatchRemoveFinished(g0Var);
    }
}
