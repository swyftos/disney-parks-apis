package pc0;

import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface a extends Closeable, d0, OptionalModuleApi {
    Task<List<qc0.a>> I0(vc0.a aVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @t0(u.a.ON_DESTROY)
    void close();
}
