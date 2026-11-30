package androidx.compose.foundation.selection;

import androidx.compose.foundation.b0;
import androidx.compose.foundation.k1;
import f0.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p002g3.j;
import z2.d2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\r*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/selection/f;", "Landroidx/compose/foundation/b0;", "", "value", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/k1;", "indicationNodeFactory", "useLocalIndication", "enabled", "Lg3/j;", "role", "Lkotlin/Function1;", "", "onValueChange", "<init>", "(ZLf0/m;Landroidx/compose/foundation/k1;ZZLg3/j;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F3", "(ZLf0/m;Landroidx/compose/foundation/k1;ZZLg3/j;Lkotlin/jvm/functions/Function1;)V", "Lg3/g0;", "c3", "(Lg3/g0;)V", "A", "Z", "B", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function0;", "C", "Lkotlin/jvm/functions/Function0;", "get_onClick", "()Lkotlin/jvm/functions/Function0;", "_onClick", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f extends b0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean value;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private Function1<? super Boolean, Unit> onValueChange;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> _onClick;

    public /* synthetic */ f(boolean z5, m mVar, k1 k1Var, boolean z6, boolean z7, j jVar, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, mVar, k1Var, z6, z7, jVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D3(Function1 function1, boolean z5) {
        function1.invoke(Boolean.valueOf(!z5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E3(f fVar) {
        fVar.onValueChange.invoke(Boolean.valueOf(!fVar.value));
        return Unit.INSTANCE;
    }

    public final void F3(boolean value, @Nullable m interactionSource, @Nullable k1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, @Nullable j role, @NotNull Function1<? super Boolean, Unit> onValueChange) {
        if (this.value != value) {
            this.value = value;
            d2.b(this);
        }
        this.onValueChange = onValueChange;
        super.A3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, null, role, this._onClick);
    }

    @Override // androidx.compose.foundation.c
    public void c3(@NotNull g0 g0Var) {
        d0.E0(g0Var, i3.b.a(this.value));
    }

    private f(final boolean z5, m mVar, k1 k1Var, boolean z6, boolean z7, j jVar, final Function1<? super Boolean, Unit> function1) {
        super(mVar, k1Var, z6, z7, null, jVar, new Function0() { // from class: androidx.compose.foundation.selection.d
            public final Object invoke() {
                return f.D3(function1, z5);
            }
        }, null);
        this.value = z5;
        this.onValueChange = function1;
        this._onClick = new Function0() { // from class: androidx.compose.foundation.selection.e
            public final Object invoke() {
                return f.E3(this.f4340a);
            }
        };
    }
}
