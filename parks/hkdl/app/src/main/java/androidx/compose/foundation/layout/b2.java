package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010\u0018¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/b2;", "Landroidx/compose/foundation/layout/s3;", "insets", "Landroidx/compose/foundation/layout/z3;", "sides", "<init>", "(Landroidx/compose/foundation/layout/s3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "", "a", "(Lu3/d;Lu3/t;)I", "b", "(Lu3/d;)I", "c", "d", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/layout/s3;", "getInsets", "()Landroidx/compose/foundation/layout/s3;", "I", "getSides-JoeWqyM", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b2 implements s3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s3 insets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int sides;

    public /* synthetic */ b2(s3 s3Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(s3Var, i6);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int a(u3.d density, u3.t layoutDirection) {
        if (z3.j(this.sides, layoutDirection == u3.t.Ltr ? z3.INSTANCE.a() : z3.INSTANCE.b())) {
            return this.insets.a(density, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.s3
    public int b(u3.d density) {
        if (z3.j(this.sides, z3.INSTANCE.g())) {
            return this.insets.b(density);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.s3
    public int c(u3.d density, u3.t layoutDirection) {
        if (z3.j(this.sides, layoutDirection == u3.t.Ltr ? z3.INSTANCE.c() : z3.INSTANCE.d())) {
            return this.insets.c(density, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.s3
    public int d(u3.d density) {
        if (z3.j(this.sides, z3.INSTANCE.e())) {
            return this.insets.d(density);
        }
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) other;
        return Intrinsics.areEqual(this.insets, b2Var.insets) && z3.i(this.sides, b2Var.sides);
    }

    public int hashCode() {
        return (this.insets.hashCode() * 31) + z3.k(this.sides);
    }

    public String toString() {
        return '(' + this.insets + " only " + ((Object) z3.m(this.sides)) + ')';
    }

    private b2(s3 s3Var, int i6) {
        this.insets = s3Var;
        this.sides = i6;
    }
}
