package z2;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/e$b;", "prev", "next", "", "c", "(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;)I", "Landroidx/compose/ui/e$c;", "T", "Lz2/z0;", "node", "", "e", "(Lz2/z0;Landroidx/compose/ui/e$c;)V", "Landroidx/compose/ui/e;", "Lp1/c;", "result", "stack", "d", "(Landroidx/compose/ui/e;Lp1/c;Lp1/c;)Lp1/c;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,778:1\n519#2:779\n1#3:780\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n*L\n755#1:779\n*E\n"})
public final class e1 {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/e$b;", "element", "", "a", "(Landroidx/compose/ui/e$b;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.e.b, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p1.c<androidx.compose.ui.e.b> f23299l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p1.c<androidx.compose.ui.e.b> cVar) {
            super(1);
            this.f23299l = cVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.ui.e.b bVar) {
            this.f23299l.d(bVar);
            return Boolean.TRUE;
        }
    }

    public static final int c(@NotNull androidx.compose.ui.e.b bVar, @NotNull androidx.compose.ui.e.b bVar2) {
        if (Intrinsics.areEqual(bVar, bVar2)) {
            return 2;
        }
        return b2.d.a(bVar, bVar2) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p1.c<androidx.compose.ui.e.b> d(androidx.compose.ui.e eVar, p1.c<androidx.compose.ui.e.b> cVar, p1.c<androidx.compose.ui.e> cVar2) {
        cVar2.d(eVar);
        a aVar = null;
        while (cVar2.getSize() != 0) {
            androidx.compose.ui.e eVarU = cVar2.u(cVar2.getSize() - 1);
            if (eVarU instanceof androidx.compose.ui.a) {
                androidx.compose.ui.a aVar2 = (androidx.compose.ui.a) eVarU;
                cVar2.d(aVar2.getInner());
                cVar2.d(aVar2.getOuter());
            } else if (eVarU instanceof androidx.compose.ui.e.b) {
                cVar.d(eVarU);
            } else {
                if (aVar == null) {
                    aVar = new a(cVar);
                }
                eVarU.all(aVar);
                aVar = aVar;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends androidx.compose.ui.e.c> void e(z0<T> z0Var, androidx.compose.ui.e.c cVar) {
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        z0Var.l(cVar);
    }
}
