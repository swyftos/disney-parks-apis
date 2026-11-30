package p002g3;

import androidx.collection.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lg3/q;", "Lg3/o;", "a", "(Lg3/q;)Lg3/o;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,104:1\n1#2:105\n80#3:106\n*S KotlinDebug\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n*L\n88#1:106\n*E\n"})
public final class r {
    @Nullable
    public static final o a(@NotNull q qVar) {
        o oVarD = qVar.d();
        if (oVarD != null && oVarD.getIsMergingSemanticsOfDescendants() && !oVarD.getIsClearingSemantics()) {
            oVarD = oVarD.i();
            q0 q0Var = new q0(qVar.j().size());
            q0Var.r(qVar.j());
            while (q0Var.h()) {
                q qVar2 = (q) q0Var.B(q0Var._size - 1);
                o oVarD2 = qVar2.d();
                if (oVarD2 != null && !oVarD2.getIsMergingSemanticsOfDescendants()) {
                    oVarD.r(oVarD2);
                    if (!oVarD2.getIsClearingSemantics()) {
                        q0Var.r(qVar2.j());
                    }
                }
            }
        }
        return oVarD;
    }
}
