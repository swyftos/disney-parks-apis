package ea0;

import ca0.b;
import ca0.d;
import ca0.e;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes4.dex */
public class a implements b {
    private ca0.a a;
    private e b;

    @Override // ca0.b
    public Task<e> a(d dVar) {
        ApiException apiException = this.a;
        if (apiException != null) {
            return Tasks.forException(apiException);
        }
        e eVar = this.b;
        return eVar != null ? Tasks.forResult(eVar) : Tasks.forException(new IllegalStateException("FakeAgeSignalsManager not configured with a response or exception."));
    }

    public void b(ca0.a aVar) {
        this.a = aVar;
        this.b = null;
    }

    public void c(e eVar) {
        this.a = null;
        this.b = eVar;
    }
}
