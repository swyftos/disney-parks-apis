package H6;

import X4.C0768l;
import android.content.Context;
import com.google.android.gms.common.internal.C0819m;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: H6.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0189i {
    private static final Object b = new Object();
    private static C0189i c;
    private F5.n a;

    private C0189i() {
    }

    public static C0189i c() {
        C0189i c0189i;
        synchronized (b) {
            C0819m.q(c != null, "MlKitContext has not been initialized");
            c0189i = (C0189i) C0819m.l(c);
        }
        return c0189i;
    }

    public static C0189i d(Context context) {
        C0189i c0189iE;
        synchronized (b) {
            c0189iE = e(context, C0768l.a);
        }
        return c0189iE;
    }

    public static C0189i e(Context context, Executor executor) {
        C0189i c0189i;
        synchronized (b) {
            C0819m.q(c == null, "MlKitContext is already initialized");
            C0189i c0189i2 = new C0189i();
            c = c0189i2;
            Context contextF = f(context);
            F5.n nVarE = F5.n.m(executor).d(F5.f.c(contextF, MlKitComponentDiscoveryService.class).b()).b(F5.c.q(contextF, Context.class, new Class[0])).b(F5.c.q(c0189i2, C0189i.class, new Class[0])).e();
            c0189i2.a = nVarE;
            nVarE.p(true);
            c0189i = c;
        }
        return c0189i;
    }

    private static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public <T> T a(Class<T> cls) {
        C0819m.q(c == this, "MlKitContext has been deleted");
        C0819m.l(this.a);
        return (T) this.a.a(cls);
    }

    public Context b() {
        return (Context) a(Context.class);
    }
}
