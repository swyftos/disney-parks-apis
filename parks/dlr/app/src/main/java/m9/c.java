package m9;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"m9/d", "m9/e"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final void a(@NotNull q9.b bVar) {
        d.a(bVar);
    }

    @Deprecated(message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)")
    public static final void b(@NotNull r9.c cVar) {
        e.a(cVar);
    }

    public static final void c(@NotNull q9.b bVar, @NotNull String str) {
        d.b(bVar, str);
    }

    @Nullable
    public static final Object d(@NotNull f0 f0Var, boolean z, @NotNull Continuation<? super CoroutineContext> continuation) {
        return e.b(f0Var, z, continuation);
    }

    public static final <R> R e(@NotNull f0 f0Var, boolean z, boolean z2, @NotNull Function1<? super q9.b, ? extends R> function1) {
        return (R) e.c(f0Var, z, z2, function1);
    }

    @Nullable
    public static final <R> Object f(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return e.d(f0Var, function1, continuation);
    }

    @Nullable
    public static final <R> Object g(@NotNull f0 f0Var, boolean z, boolean z2, @NotNull Function1<? super q9.b, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
        return e.e(f0Var, z, z2, function1, continuation);
    }

    @NotNull
    public static final Cursor h(@NotNull f0 f0Var, @NotNull r9.f fVar, boolean z, @Nullable CancellationSignal cancellationSignal) {
        return e.f(f0Var, fVar, z, cancellationSignal);
    }

    public static final int i(@NotNull File file) throws IOException {
        return e.g(file);
    }
}
