package va0;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import ta0.b;
import ta0.d;
import ta0.e;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class a implements b {
    private ta0.a a;
    private e b;

    @Override // ta0.b
    public Task<e> a(d dVar) {
        ApiException apiException = this.a;
        if (apiException != null) {
            return Tasks.forException(apiException);
        }
        e eVar = this.b;
        return eVar != null ? Tasks.forResult(eVar) : Tasks.forException(new IllegalStateException("FakeAgeSignalsManager not configured with a response or exception."));
    }

    public void b(ta0.a aVar) {
        this.a = aVar;
        this.b = null;
    }

    public void c(e eVar) {
        this.a = null;
        this.b = eVar;
    }
}
