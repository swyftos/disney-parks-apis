package nf0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes36.dex */
@Instrumented
public abstract class d extends b<a> {
    public d(mf0.a aVar) {
        super(aVar);
    }

    @Override // nf0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(a aVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemAddAnimMgr", "dispatchAddStarting(" + g0Var + ")");
        }
        this.a.dispatchAddStarting(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // nf0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(a aVar, RecyclerView.g0 g0Var) {
        RecyclerView.g0 g0Var2 = aVar.a;
        if (g0Var2 == null) {
            return false;
        }
        if (g0Var != null && g0Var2 != g0Var) {
            return false;
        }
        r(aVar, g0Var2);
        e(aVar, aVar.a);
        aVar.a(aVar.a);
        return true;
    }

    public long C() {
        return this.a.getAddDuration();
    }

    public abstract boolean y(RecyclerView.g0 g0Var);

    @Override // nf0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(a aVar, RecyclerView.g0 g0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemAddAnimMgr", "dispatchAddFinished(" + g0Var + ")");
        }
        this.a.dispatchAddFinished(g0Var);
    }
}
