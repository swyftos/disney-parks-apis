package x4;

import android.content.Context;
import androidx.p000work.a0;
import androidx.p000work.f;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.l0;
import androidx.p000work.s0;
import androidx.p000work.x;
import com.google.common.util.concurrent.p;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import ua.q;
import ua.u;
import wa.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class g0 implements l0 {
    static final String c = a0.i("WorkProgressUpdater");
    final WorkDatabase a;
    final b b;

    public g0(WorkDatabase workDatabase, b bVar) {
        this.a = workDatabase;
        this.b = bVar;
    }

    public static /* synthetic */ Void b(g0 g0Var, UUID uuid, f fVar) {
        g0Var.getClass();
        String string = uuid.toString();
        a0 a0VarE = a0.e();
        String str = c;
        a0VarE.a(str, "Updating progress for " + uuid + " (" + fVar + ")");
        g0Var.a.beginTransaction();
        try {
            u uVarU = g0Var.a.j().u(string);
            if (uVarU == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (uVarU.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String == s0.c.RUNNING) {
                g0Var.a.i().a(new q(string, fVar));
            } else {
                a0.e().k(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            g0Var.a.setTransactionSuccessful();
            g0Var.a.endTransaction();
            return null;
        } catch (Throwable th2) {
            try {
                a0.e().d(c, "Error updating Worker progress", th2);
                throw th2;
            } catch (Throwable th3) {
                g0Var.a.endTransaction();
                throw th3;
            }
        }
    }

    @Override // androidx.p000work.l0
    public p<Void> a(Context context, final UUID uuid, final f fVar) {
        return x.f(this.b.d(), "updateProgress", new Function0() { // from class: va.f0
            public final Object invoke() {
                return g0.b(this.a, uuid, fVar);
            }
        });
    }
}
