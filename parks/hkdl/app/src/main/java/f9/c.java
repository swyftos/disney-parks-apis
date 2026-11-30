package f9;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.coroutines.f0;
import java.io.File;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"f9/d", "f9/e"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final void a(j9.b bVar) {
        d.a(bVar);
    }

    @Deprecated(message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)")
    public static final void b(k9.c cVar) {
        e.a(cVar);
    }

    public static final void c(j9.b bVar, String str) {
        d.b(bVar, str);
    }

    public static final Object d(f0 f0Var, boolean z, Continuation<? super CoroutineContext> continuation) {
        return e.b(f0Var, z, continuation);
    }

    public static final <R> R e(f0 f0Var, boolean z, boolean z2, Function1<? super j9.b, ? extends R> function1) {
        return (R) e.c(f0Var, z, z2, function1);
    }

    public static final <R> Object f(f0 f0Var, boolean z, boolean z2, Function1<? super j9.b, ? extends R> function1, Continuation<? super R> continuation) {
        return e.d(f0Var, z, z2, function1, continuation);
    }

    public static final Cursor g(f0 f0Var, k9.f fVar, boolean z, CancellationSignal cancellationSignal) {
        return e.e(f0Var, fVar, z, cancellationSignal);
    }

    public static final int h(File file) throws IOException {
        return e.f(file);
    }
}
