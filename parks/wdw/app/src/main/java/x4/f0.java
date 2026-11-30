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

/* JADX INFO: loaded from: classes13.dex */
public class f0 implements o {
    private static final String d = a0.i("WMFgUpdater");
    private final b a;
    final a b;
    final v c;

    @SuppressLint({"LambdaLast"})
    public f0(WorkDatabase workDatabase, a aVar, b bVar) {
        this.b = aVar;
        this.a = bVar;
        this.c = workDatabase.j();
    }

    public static /* synthetic */ Void b(f0 f0Var, UUID uuid, n nVar, Context context) {
        f0Var.getClass();
        String string = uuid.toString();
        u uVarV = f0Var.c.v(string);
        if (uVarV == null || uVarV.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.isFinished()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        f0Var.b.a(string, nVar);
        context.startService(androidx.p000work.impl.foreground.a.e(context, z.a(uVarV), nVar));
        return null;
    }

    @Override // androidx.p000work.o
    public p<Void> a(final Context context, final UUID uuid, final n nVar) {
        return x.f(this.a.d(), "setForegroundAsync", new Function0() { // from class: va.e0
            public final Object invoke() {
                return f0.b(this.a, uuid, nVar, context);
            }
        });
    }
}
