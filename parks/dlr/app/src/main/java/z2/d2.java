package z2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0018\u0010\u0006\u001a\u00020\u0005*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lz2/c2;", "", "b", "(Lz2/c2;)V", "Landroidx/compose/ui/e$c;", "", "useMinimumTouchTarget", "Lh2/g;", "c", "(Landroidx/compose/ui/e$c;Z)Lh2/g;", "Lg3/o;", "a", "(Lg3/o;)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,131:1\n90#2:132\n90#2:133\n*S KotlinDebug\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n*L\n126#1:132\n129#1:133\n*E\n"})
public final class d2 {
    public static final boolean a(@NotNull p002g3.o oVar) {
        return p002g3.p.a(oVar, p002g3.n.f11672a.l()) != null;
    }

    public static final void b(@NotNull c2 c2Var) {
        k.p(c2Var).U0();
    }

    @NotNull
    public static final h2.g c(@NotNull androidx.compose.ui.e.c cVar, boolean z5) {
        if (cVar.getNode().getIsAttached()) {
            return !z5 ? x2.s.b(k.k(cVar, h1.a(8))) : k.k(cVar, h1.a(8)).K3();
        }
        return h2.g.INSTANCE.a();
    }
}
