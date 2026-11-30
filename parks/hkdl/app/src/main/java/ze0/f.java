package ze0;

import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public abstract class f extends b<c> {
    public f(ye0.a aVar) {
        super(aVar);
    }

    @Override // ze0.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void g(c cVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemChangeAnimMgr", "dispatchChangeStarting(" + f0Var + ")");
        }
        this.a.dispatchChangeStarting(f0Var, f0Var == cVar.b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ze0.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean l(c cVar, RecyclerView.f0 f0Var) {
        RecyclerView.f0 f0Var2 = cVar.b;
        if (f0Var2 != null && (f0Var == null || f0Var2 == f0Var)) {
            r(cVar, f0Var2);
            e(cVar, cVar.b);
            cVar.a(cVar.b);
        }
        RecyclerView.f0 f0Var3 = cVar.a;
        if (f0Var3 != null && (f0Var == null || f0Var3 == f0Var)) {
            r(cVar, f0Var3);
            e(cVar, cVar.a);
            cVar.a(cVar.a);
        }
        return cVar.b == null && cVar.a == null;
    }

    public long C() {
        return this.a.getChangeDuration();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ze0.b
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

    public abstract boolean y(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4);

    @Override // ze0.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(c cVar, RecyclerView.f0 f0Var) {
        if (d()) {
            LogInstrumentation.d("ARVItemChangeAnimMgr", "dispatchChangeFinished(" + f0Var + ")");
        }
        this.a.dispatchChangeFinished(f0Var, f0Var == cVar.b);
    }
}
