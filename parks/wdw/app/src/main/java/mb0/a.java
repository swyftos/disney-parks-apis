package mb0;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import kb0.b;
import kb0.d;
import kb0.e;

/* JADX INFO: loaded from: classes30.dex */
public class a implements b {
    private kb0.a a;
    private e b;

    @Override // kb0.b
    public Task<e> a(d dVar) {
        kb0.a aVar = this.a;
        if (aVar != null) {
            return Tasks.forException(aVar);
        }
        e eVar = this.b;
        return eVar != null ? Tasks.forResult(eVar) : Tasks.forException(new IllegalStateException("FakeAgeSignalsManager not configured with a response or exception."));
    }

    public void b(kb0.a aVar) {
        this.a = aVar;
        this.b = null;
    }

    public void c(e eVar) {
        this.a = null;
        this.b = eVar;
    }
}
