package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/l3;", "Lu2/d0;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l3 implements u2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l3 f3499a = new l3();

    private l3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(androidx.compose.ui.layout.v.a aVar) {
        return Unit.INSTANCE;
    }

    @Override // u2.d0
    public u2.e0 e(androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) {
        return androidx.compose.ui.layout.m.q1(mVar, u3.b.j(j6) ? u3.b.l(j6) : 0, u3.b.i(j6) ? u3.b.k(j6) : 0, null, new Function1() { // from class: androidx.compose.foundation.layout.k3
            public final Object invoke(Object obj) {
                return l3.d((androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }
}
