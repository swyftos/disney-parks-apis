package x4;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.p000work.a0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.n;
import androidx.p000work.o;
import androidx.p000work.x;
import com.google.common.util.concurrent.p;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import ta.a;
import ua.u;
import ua.v;
import ua.z;
import wa.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class e0 implements o {
    private static final String d = a0.i("WMFgUpdater");
    private final b a;
    final a b;
    final v c;

    @SuppressLint({"LambdaLast"})
    public e0(WorkDatabase workDatabase, a aVar, b bVar) {
        this.b = aVar;
        this.a = bVar;
        this.c = workDatabase.j();
    }

    public static /* synthetic */ Void b(e0 e0Var, UUID uuid, n nVar, Context context) {
        e0Var.getClass();
        String string = uuid.toString();
        u uVarU = e0Var.c.u(string);
        if (uVarU == null || uVarU.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.isFinished()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        e0Var.b.a(string, nVar);
        context.startService(androidx.p000work.impl.foreground.a.e(context, z.a(uVarU), nVar));
        return null;
    }

    @Override // androidx.p000work.o
    public p<Void> a(final Context context, final UUID uuid, final n nVar) {
        return x.f(this.a.d(), "setForegroundAsync", new Function0() { // from class: va.d0
            public final Object invoke() {
                return e0.b(this.a, uuid, nVar, context);
            }
        });
    }
}
