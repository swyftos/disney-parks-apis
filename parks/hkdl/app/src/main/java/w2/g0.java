package w2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lw2/s0;", "Lu2/a;", "alignmentLine", "", "b", "(Lw2/s0;Lu2/a;)I", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,316:1\n57#2,4:317\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n*L\n294#1:317,4\n*E\n"})
public final class g0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(s0 s0Var, u2.a aVar) {
        s0 s0VarY1 = s0Var.y1();
        if (!(s0VarY1 != null)) {
            t2.a.b("Child of " + s0Var + " cannot be null when calculating alignment line");
        }
        if (s0Var.B1().q().containsKey(aVar)) {
            Integer num = s0Var.B1().q().get(aVar);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iO0 = s0VarY1.o0(aVar);
        if (iO0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        s0VarY1.j2(true);
        s0Var.i2(true);
        s0Var.e2();
        s0VarY1.j2(false);
        s0Var.i2(false);
        return iO0 + (aVar instanceof u2.m ? u3.n.j(s0VarY1.getPosition()) : u3.n.i(s0VarY1.getPosition()));
    }
}
