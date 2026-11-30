package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/m0;", "Landroidx/compose/foundation/layout/u3;", "included", "excluded", "<init>", "(Landroidx/compose/foundation/layout/u3;Landroidx/compose/foundation/layout/u3;)V", "Lx3/d;", "density", "Lx3/t;", "layoutDirection", "", "d", "(Lx3/d;Lx3/t;)I", "a", "(Lx3/d;)I", "b", "c", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/layout/u3;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m0 implements u3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 included;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 excluded;

    public m0(@NotNull u3 u3Var, @NotNull u3 u3Var2) {
        this.included = u3Var;
        this.excluded = u3Var2;
    }

    @Override // androidx.compose.foundation.layout.u3
    public int a(@NotNull x3.d density) {
        return RangesKt.coerceAtLeast(this.included.a(density) - this.excluded.a(density), 0);
    }

    @Override // androidx.compose.foundation.layout.u3
    public int b(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return RangesKt.coerceAtLeast(this.included.b(density, layoutDirection) - this.excluded.b(density, layoutDirection), 0);
    }

    @Override // androidx.compose.foundation.layout.u3
    public int c(@NotNull x3.d density) {
        return RangesKt.coerceAtLeast(this.included.c(density) - this.excluded.c(density), 0);
    }

    @Override // androidx.compose.foundation.layout.u3
    public int d(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return RangesKt.coerceAtLeast(this.included.d(density, layoutDirection) - this.excluded.d(density, layoutDirection), 0);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) other;
        return Intrinsics.areEqual(m0Var.included, this.included) && Intrinsics.areEqual(m0Var.excluded, this.excluded);
    }

    public int hashCode() {
        return (this.included.hashCode() * 31) + this.excluded.hashCode();
    }

    @NotNull
    public String toString() {
        return '(' + this.included + " - " + this.excluded + ')';
    }
}
