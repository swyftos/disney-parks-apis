package xd0;

import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes36.dex */
public interface a extends Closeable, d0, OptionalModuleApi {
    Task<List<yd0.a>> a0(de0.a aVar);

    @t0(u.a.ON_DESTROY)
    void close();
}
