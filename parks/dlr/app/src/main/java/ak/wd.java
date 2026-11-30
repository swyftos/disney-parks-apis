package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class wd {
    public static final void a(@NotNull cj.c cVar, @NotNull String str, @Nullable Throwable th2) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "description");
        cVar.i(th2, str);
        ub ubVar = ub.a;
        String name = th2 != null ? th2.getClass().getName() : null;
        String str2 = name == null ? "" : name;
        String message = th2 != null ? th2.getMessage() : null;
        String str3 = message == null ? "" : message;
        String strB = th2 != null ? gj.g.b(th2, 0, 1, null) : null;
        vi.c.a.b(ubVar, str, str2, str3, strB == null ? "" : strB, null, 16, null);
    }
}
