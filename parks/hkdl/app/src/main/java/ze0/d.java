package ze0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public abstract class d extends b<a> {
    public d(ye0.a aVar) {
        super(aVar);
    }

    @Override // ze0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(a aVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemAddAnimMgr", "dispatchAddStarting(" + f0Var + ")");
        }
        this.a.dispatchAddStarting(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ze0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(a aVar, RecyclerView.f0 f0Var) {
        RecyclerView.f0 f0Var2 = aVar.a;
        if (f0Var2 == null) {
            return false;
        }
        if (f0Var != null && f0Var2 != f0Var) {
            return false;
        }
        r(aVar, f0Var2);
        e(aVar, aVar.a);
        aVar.a(aVar.a);
        return true;
    }

    public long C() {
        return this.a.getAddDuration();
    }

    public abstract boolean y(RecyclerView.f0 f0Var);

    @Override // ze0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(a aVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemAddAnimMgr", "dispatchAddFinished(" + f0Var + ")");
        }
        this.a.dispatchAddFinished(f0Var);
    }
}
