package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/n3;", "Lx2/d0;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n3 implements x2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n3 f3704a = new n3();

    private n3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(androidx.compose.ui.layout.v.a aVar) {
        return Unit.INSTANCE;
    }

    @Override // x2.d0
    @NotNull
    public x2.e0 c(@NotNull androidx.compose.ui.layout.m mVar, @NotNull List<? extends x2.c0> list, long j6) {
        return androidx.compose.ui.layout.m.s1(mVar, x3.b.j(j6) ? x3.b.l(j6) : 0, x3.b.i(j6) ? x3.b.k(j6) : 0, null, new Function1() { // from class: androidx.compose.foundation.layout.m3
            public final Object invoke(Object obj) {
                return n3.b((androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }
}
