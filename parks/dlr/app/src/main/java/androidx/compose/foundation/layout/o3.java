package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/o3;", "Landroidx/compose/foundation/layout/u3;", "first", "second", "<init>", "(Landroidx/compose/foundation/layout/u3;Landroidx/compose/foundation/layout/u3;)V", "Lx3/d;", "density", "Lx3/t;", "layoutDirection", "", "d", "(Lx3/d;Lx3/t;)I", "a", "(Lx3/d;)I", "b", "c", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/layout/u3;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class o3 implements u3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 first;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 second;

    public o3(@NotNull u3 u3Var, @NotNull u3 u3Var2) {
        this.first = u3Var;
        this.second = u3Var2;
    }

    @Override // androidx.compose.foundation.layout.u3
    public int a(@NotNull x3.d density) {
        return Math.max(this.first.a(density), this.second.a(density));
    }

    @Override // androidx.compose.foundation.layout.u3
    public int b(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return Math.max(this.first.b(density, layoutDirection), this.second.b(density, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.u3
    public int c(@NotNull x3.d density) {
        return Math.max(this.first.c(density), this.second.c(density));
    }

    @Override // androidx.compose.foundation.layout.u3
    public int d(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return Math.max(this.first.d(density, layoutDirection), this.second.d(density, layoutDirection));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) other;
        return Intrinsics.areEqual(o3Var.first, this.first) && Intrinsics.areEqual(o3Var.second, this.second);
    }

    public int hashCode() {
        return this.first.hashCode() + (this.second.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return '(' + this.first + " ∪ " + this.second + ')';
    }
}
