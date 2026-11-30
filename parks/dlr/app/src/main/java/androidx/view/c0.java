package androidx.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/u;", "Landroidx/lifecycle/x;", "a", "(Landroidx/lifecycle/u;)Landroidx/lifecycle/x;", "coroutineScope", "lifecycle-common"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c0 {
    @NotNull
    public static final x a(@NotNull u uVar) {
        y yVar;
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        do {
            y yVar2 = (y) uVar.c().b();
            if (yVar2 != null) {
                return yVar2;
            }
            yVar = new y(uVar, b3.b((f2) null, 1, (Object) null).plus(g1.c().getImmediate()));
        } while (!uVar.c().a(null, yVar));
        yVar.e();
        return yVar;
    }
}
