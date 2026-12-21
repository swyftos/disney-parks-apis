package p030c2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.p013lifecycle.LiveData;
import androidx.work.a;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p043d2.i;

/* JADX INFO: compiled from: WorkManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class v {
    protected v() {
    }

    public static v g(Context context) {
        return i.p(context);
    }

    public static void i(Context context, a aVar) {
        i.i(context, aVar);
    }

    public abstract o a(String str);

    public final o b(w wVar) {
        return c(Collections.singletonList(wVar));
    }

    public abstract o c(List<? extends w> list);

    public abstract o d(String str, d dVar, q qVar);

    public o e(String str, e eVar, n nVar) {
        return f(str, eVar, Collections.singletonList(nVar));
    }

    public abstract o f(String str, e eVar, List<n> list);

    public abstract LiveData<u> h(UUID uuid);
}
