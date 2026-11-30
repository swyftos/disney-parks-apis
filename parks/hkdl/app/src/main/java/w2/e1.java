package w2;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/Modifier$b;", "prev", "next", "", "c", "(Landroidx/compose/ui/Modifier$b;Landroidx/compose/ui/Modifier$b;)I", "Landroidx/compose/ui/Modifier$c;", "T", "Lw2/z0;", "node", "", "e", "(Lw2/z0;Landroidx/compose/ui/Modifier$c;)V", "Landroidx/compose/ui/Modifier;", "Lm1/c;", "result", "stack", "d", "(Landroidx/compose/ui/Modifier;Lm1/c;Lm1/c;)Lm1/c;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,778:1\n519#2:779\n1#3:780\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n*L\n755#1:779\n*E\n"})
public final class e1 {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/Modifier$b;", "element", "", "a", "(Landroidx/compose/ui/Modifier$b;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<Modifier.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m1.c<Modifier.b> f22442a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m1.c<Modifier.b> cVar) {
            super(1);
            this.f22442a = cVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Modifier.b bVar) {
            this.f22442a.c(bVar);
            return Boolean.TRUE;
        }
    }

    public static final int c(Modifier.b bVar, Modifier.b bVar2) {
        if (Intrinsics.areEqual(bVar, bVar2)) {
            return 2;
        }
        return y1.d.a(bVar, bVar2) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final m1.c<Modifier.b> d(Modifier modifier, m1.c<Modifier.b> cVar, m1.c<Modifier> cVar2) {
        cVar2.c(modifier);
        a aVar = null;
        while (cVar2.getSize() != 0) {
            Modifier modifierU = cVar2.u(cVar2.getSize() - 1);
            if (modifierU instanceof androidx.compose.ui.a) {
                androidx.compose.ui.a aVar2 = (androidx.compose.ui.a) modifierU;
                cVar2.c(aVar2.getInner());
                cVar2.c(aVar2.getOuter());
            } else if (modifierU instanceof Modifier.b) {
                cVar.c(modifierU);
            } else {
                if (aVar == null) {
                    aVar = new a(cVar);
                }
                modifierU.all(aVar);
                aVar = aVar;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends Modifier.c> void e(z0<T> z0Var, Modifier.c cVar) {
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        z0Var.o(cVar);
    }
}
