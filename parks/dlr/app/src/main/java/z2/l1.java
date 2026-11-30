package z2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u0004\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/e$c;", "Lz2/k1;", "T", "Lkotlin/Function0;", "", "block", "a", "(Landroidx/compose/ui/e$c;Lkotlin/jvm/functions/Function0;)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObserverModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObserverModifierNode.kt\nandroidx/compose/ui/node/ObserverModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class l1 {
    public static final <T extends androidx.compose.ui.e.c & k1> void a(@NotNull T t5, @NotNull Function0<Unit> function0) {
        m1 ownerScope = t5.getOwnerScope();
        if (ownerScope == null) {
            ownerScope = new m1(t5);
            t5.H2(ownerScope);
        }
        k.q(t5).getSnapshotObserver().i(ownerScope, m1.INSTANCE.a(), function0);
    }
}
