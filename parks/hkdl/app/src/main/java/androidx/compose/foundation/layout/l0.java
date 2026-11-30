package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/l0;", "Landroidx/compose/foundation/layout/s3;", "included", "excluded", "<init>", "(Landroidx/compose/foundation/layout/s3;Landroidx/compose/foundation/layout/s3;)V", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "", "a", "(Lu3/d;Lu3/t;)I", "b", "(Lu3/d;)I", "c", "d", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/layout/s3;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l0 implements s3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s3 included;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final s3 excluded;

    public l0(s3 s3Var, s3 s3Var2) {
        this.included = s3Var;
        this.excluded = s3Var2;
    }

    @Override // androidx.compose.foundation.layout.s3
    public int a(u3.d density, u3.t layoutDirection) {
        return RangesKt.coerceAtLeast(this.included.a(density, layoutDirection) - this.excluded.a(density, layoutDirection), 0);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int b(u3.d density) {
        return RangesKt.coerceAtLeast(this.included.b(density) - this.excluded.b(density), 0);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int c(u3.d density, u3.t layoutDirection) {
        return RangesKt.coerceAtLeast(this.included.c(density, layoutDirection) - this.excluded.c(density, layoutDirection), 0);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int d(u3.d density) {
        return RangesKt.coerceAtLeast(this.included.d(density) - this.excluded.d(density), 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) other;
        return Intrinsics.areEqual(l0Var.included, this.included) && Intrinsics.areEqual(l0Var.excluded, this.excluded);
    }

    public int hashCode() {
        return (this.included.hashCode() * 31) + this.excluded.hashCode();
    }

    public String toString() {
        return '(' + this.included + " - " + this.excluded + ')';
    }
}
