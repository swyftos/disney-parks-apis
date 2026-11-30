package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b3\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR+\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/n1;", "Ly2/d;", "Ly2/j;", "Landroidx/compose/foundation/layout/u3;", "<init>", "()V", "modifierLocalInsets", "a", "(Landroidx/compose/foundation/layout/u3;)Landroidx/compose/foundation/layout/u3;", "Ly2/k;", "scope", "", "o", "(Ly2/k;)V", "<set-?>", "d", "Ln1/b2;", "c", "()Landroidx/compose/foundation/layout/u3;", "f", "(Landroidx/compose/foundation/layout/u3;)V", "consumedInsets", "Ly2/l;", "getKey", "()Ly2/l;", "key", "e", "value", "Landroidx/compose/foundation/layout/t2;", "Landroidx/compose/foundation/layout/p3;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsConsumingModifier\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,623:1\n85#2:624\n117#2,2:625\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsConsumingModifier\n*L\n426#1:624\n426#1:625,2\n*E\n"})
abstract class n1 implements y2.d, y2.j<u3> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 consumedInsets;

    public /* synthetic */ n1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final u3 c() {
        return (u3) this.consumedInsets.getValue();
    }

    private final void f(u3 u3Var) {
        this.consumedInsets.setValue(u3Var);
    }

    @NotNull
    public abstract u3 a(@NotNull u3 modifierLocalInsets);

    @Override // y2.j
    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public u3 getValue() {
        return c();
    }

    @Override // y2.j
    @NotNull
    public y2.l<u3> getKey() {
        return z3.e();
    }

    @Override // y2.d
    public void o(@NotNull y2.k scope) {
        f(a((u3) scope.j(z3.e())));
    }

    private n1() {
        this.consumedInsets = q4.d(x3.a(0, 0, 0, 0), null, 2, null);
    }
}
