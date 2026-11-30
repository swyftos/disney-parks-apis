package androidx.compose.foundation.selection;

import androidx.compose.foundation.b0;
import androidx.compose.foundation.k1;
import f0.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.j;
import z2.d2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011JQ\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u000e*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/selection/g;", "Landroidx/compose/foundation/b0;", "Li3/a;", "state", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/k1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "Lg3/j;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Li3/a;Lf0/m;Landroidx/compose/foundation/k1;ZZLg3/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "B3", "(Li3/a;Lf0/m;Landroidx/compose/foundation/k1;ZZLg3/j;Lkotlin/jvm/functions/Function0;)V", "Lg3/g0;", "c3", "(Lg3/g0;)V", "A", "Li3/a;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g extends b0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private i3.a state;

    public /* synthetic */ g(i3.a aVar, m mVar, k1 k1Var, boolean z5, boolean z6, j jVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, mVar, k1Var, z5, z6, jVar, function0);
    }

    public final void B3(@NotNull i3.a state, @Nullable m interactionSource, @Nullable k1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, @Nullable j role, @NotNull Function0<Unit> onClick) {
        if (this.state != state) {
            this.state = state;
            d2.b(this);
        }
        super.A3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, null, role, onClick);
    }

    @Override // androidx.compose.foundation.c
    public void c3(@NotNull g0 g0Var) {
        d0.E0(g0Var, this.state);
    }

    private g(i3.a aVar, m mVar, k1 k1Var, boolean z5, boolean z6, j jVar, Function0<Unit> function0) {
        super(mVar, k1Var, z5, z6, null, jVar, function0, null);
        this.state = aVar;
    }
}
