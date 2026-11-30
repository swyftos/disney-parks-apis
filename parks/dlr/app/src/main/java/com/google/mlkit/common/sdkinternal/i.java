package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class i {
    private static final Object b = new Object();
    private static i c;
    private gb0.n a;

    private i() {
    }

    @KeepForSdk
    public static i c() {
        i iVar;
        synchronized (b) {
            Preconditions.checkState(c != null, "MlKitContext has not been initialized");
            iVar = (i) Preconditions.checkNotNull(c);
        }
        return iVar;
    }

    public static i d(Context context) {
        i iVarE;
        synchronized (b) {
            iVarE = e(context, TaskExecutors.MAIN_THREAD);
        }
        return iVarE;
    }

    public static i e(Context context, Executor executor) {
        i iVar;
        synchronized (b) {
            Preconditions.checkState(c == null, "MlKitContext is already initialized");
            i iVar2 = new i();
            c = iVar2;
            Context contextF = f(context);
            gb0.n nVarE = gb0.n.j(executor).d(gb0.f.c(contextF, MlKitComponentDiscoveryService.class).b()).b(gb0.c.q(contextF, Context.class, new Class[0])).b(gb0.c.q(iVar2, i.class, new Class[0])).e();
            iVar2.a = nVarE;
            nVarE.m(true);
            iVar = c;
        }
        return iVar;
    }

    private static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @KeepForSdk
    public <T> T a(Class<T> cls) {
        Preconditions.checkState(c == this, "MlKitContext has been deleted");
        Preconditions.checkNotNull(this.a);
        return (T) this.a.get(cls);
    }

    @KeepForSdk
    public Context b() {
        return (Context) a(Context.class);
    }
}
