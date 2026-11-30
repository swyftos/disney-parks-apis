package ze0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public abstract class h extends b<j> {
    public h(ye0.a aVar) {
        super(aVar);
    }

    @Override // ze0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(j jVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemRemoveAnimMgr", "dispatchRemoveStarting(" + f0Var + ")");
        }
        this.a.dispatchRemoveStarting(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ze0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(j jVar, RecyclerView.f0 f0Var) {
        RecyclerView.f0 f0Var2 = jVar.a;
        if (f0Var2 == null) {
            return false;
        }
        if (f0Var != null && f0Var2 != f0Var) {
            return false;
        }
        r(jVar, f0Var2);
        e(jVar, jVar.a);
        jVar.a(jVar.a);
        return true;
    }

    public long C() {
        return this.a.getRemoveDuration();
    }

    public abstract boolean y(RecyclerView.f0 f0Var);

    @Override // ze0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(j jVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemRemoveAnimMgr", "dispatchRemoveFinished(" + f0Var + ")");
        }
        this.a.dispatchRemoveFinished(f0Var);
    }
}
