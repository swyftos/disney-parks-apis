package ze0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public abstract class g extends b<i> {
    public g(ye0.a aVar) {
        super(aVar);
    }

    @Override // ze0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(i iVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemMoveAnimMgr", "dispatchMoveStarting(" + f0Var + ")");
        }
        this.a.dispatchMoveStarting(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ze0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(i iVar, RecyclerView.f0 f0Var) {
        RecyclerView.f0 f0Var2 = iVar.a;
        if (f0Var2 == null) {
            return false;
        }
        if (f0Var != null && f0Var2 != f0Var) {
            return false;
        }
        r(iVar, f0Var2);
        e(iVar, iVar.a);
        iVar.a(iVar.a);
        return true;
    }

    public long C() {
        return this.a.getMoveDuration();
    }

    public abstract boolean y(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4);

    @Override // ze0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(i iVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemMoveAnimMgr", "dispatchMoveFinished(" + f0Var + ")");
        }
        this.a.dispatchMoveFinished(f0Var);
    }
}
