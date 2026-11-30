package m9;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.coroutines.f0;
import java.io.File;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"m9/d", "m9/e"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class c {
    @Deprecated(message = "Use constructor", replaceWith = @ReplaceWith(expression = "CancellationSignal()", imports = {"android.os.CancellationSignal"}))
    @NotNull
    public static final CancellationSignal a() {
        return e.a();
    }

    public static final void b(@NotNull q9.b bVar) {
        d.a(bVar);
    }

    @Deprecated(message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)")
    public static final void c(@NotNull r9.c cVar) {
        e.b(cVar);
    }

    public static final void d(@NotNull q9.b bVar, @NotNull String str) {
        d.b(bVar, str);
    }

    @Nullable
    public static final Object e(@NotNull f0 f0Var, boolean z, @NotNull Continuation<? super CoroutineContext> continuation) {
        return e.c(f0Var, z, continuation);
    }

    public static final <R> R f(@NotNull f0 f0Var, boolean z, boolean z2, @NotNull Function1<? super q9.b, ? extends R> function1) {
        return (R) e.d(f0Var, z, z2, function1);
    }

    @Nullable
    public static final <R> Object g(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return e.e(f0Var, function1, continuation);
    }

    @Nullable
    public static final <R> Object h(@NotNull f0 f0Var, boolean z, boolean z2, @NotNull Function1<? super q9.b, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
        return e.f(f0Var, z, z2, function1, continuation);
    }

    @NotNull
    public static final Cursor i(@NotNull f0 f0Var, @NotNull r9.f fVar, boolean z, @Nullable CancellationSignal cancellationSignal) {
        return e.g(f0Var, fVar, z, cancellationSignal);
    }

    public static final int j(@NotNull File file) throws IOException {
        return e.h(file);
    }
}
