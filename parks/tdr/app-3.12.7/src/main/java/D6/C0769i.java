package D6;

import W4.C2004l;
import android.content.Context;
import com.google.android.gms.common.internal.C2608m;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: D6.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0769i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f1548b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C0769i f1549c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C5.n f1550a;

    private C0769i() {
    }

    public static C0769i c() {
        C0769i c0769i;
        synchronized (f1548b) {
            C2608m.q(f1549c != null, "MlKitContext has not been initialized");
            c0769i = (C0769i) C2608m.l(f1549c);
        }
        return c0769i;
    }

    public static C0769i d(Context context) {
        C0769i c0769iE;
        synchronized (f1548b) {
            c0769iE = e(context, C2004l.f12690a);
        }
        return c0769iE;
    }

    public static C0769i e(Context context, Executor executor) {
        C0769i c0769i;
        synchronized (f1548b) {
            C2608m.q(f1549c == null, "MlKitContext is already initialized");
            C0769i c0769i2 = new C0769i();
            f1549c = c0769i2;
            Context contextF = f(context);
            C5.n nVarE = C5.n.m(executor).d(C5.f.c(contextF, MlKitComponentDiscoveryService.class).b()).b(C5.c.q(contextF, Context.class, new Class[0])).b(C5.c.q(c0769i2, C0769i.class, new Class[0])).e();
            c0769i2.f1550a = nVarE;
            nVarE.p(true);
            c0769i = f1549c;
        }
        return c0769i;
    }

    private static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public <T> T a(Class<T> cls) {
        C2608m.q(f1549c == this, "MlKitContext has been deleted");
        C2608m.l(this.f1550a);
        return (T) this.f1550a.a(cls);
    }

    public Context b() {
        return (Context) a(Context.class);
    }
}
