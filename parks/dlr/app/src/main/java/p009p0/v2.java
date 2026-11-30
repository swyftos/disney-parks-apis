package p009p0;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.d0;
import x2.e0;
import x3.b;
import x3.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000e\u001a\u00020\r*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lp0/v2;", "Lx2/d0;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "a", "Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/LinksTextMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,749:1\n35#2,5:750\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/LinksTextMeasurePolicy\n*L\n540#1:750,5\n*E\n"})
final class v2 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Boolean> shouldMeasureLinks;

    public v2(@NotNull Function0<Boolean> function0) {
        this.shouldMeasureLinks = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(List list, v2 v2Var, v.a aVar) {
        List listI = i0.I(list, v2Var.shouldMeasureLinks);
        if (listI != null) {
            int size = listI.size();
            for (int i6 = 0; i6 < size; i6++) {
                Pair pair = (Pair) listI.get(i6);
                v vVar = (v) pair.component1();
                Function0 function0 = (Function0) pair.component2();
                v.a.M(aVar, vVar, function0 != null ? ((n) function0.invoke()).getPackedValue() : n.INSTANCE.b(), 0.0f, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull m mVar, @NotNull final List<? extends c0> list, long j6) {
        return m.s1(mVar, b.l(j6), b.k(j6), null, new Function1() { // from class: p0.u2
            public final Object invoke(Object obj) {
                return v2.b(list, this, (v.a) obj);
            }
        }, 4, null);
    }
}
