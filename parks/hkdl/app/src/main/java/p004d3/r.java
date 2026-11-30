package p004d3;

import androidx.collection.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ld3/q;", "Ld3/o;", "a", "(Ld3/q;)Ld3/o;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,104:1\n1#2:105\n80#3:106\n*S KotlinDebug\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n*L\n88#1:106\n*E\n"})
public final class r {
    public static final o a(q qVar) {
        o oVarB = qVar.b();
        if (oVarB != null && oVarB.getIsMergingSemanticsOfDescendants() && !oVarB.getIsClearingSemantics()) {
            oVarB = oVarB.h();
            q0 q0Var = new q0(qVar.i().size());
            q0Var.r(qVar.i());
            while (q0Var.h()) {
                q qVar2 = (q) q0Var.B(q0Var._size - 1);
                o oVarB2 = qVar2.b();
                if (oVarB2 != null && !oVarB2.getIsMergingSemanticsOfDescendants()) {
                    oVarB.r(oVarB2);
                    if (!oVarB2.getIsClearingSemantics()) {
                        q0Var.r(qVar2.i());
                    }
                }
            }
        }
        return oVarB;
    }
}
