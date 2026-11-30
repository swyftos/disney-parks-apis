package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.v2, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/v2;", "Landroidx/compose/foundation/layout/u3;", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/s2;)V", "Lx3/d;", "density", "Lx3/t;", "layoutDirection", "", "d", "(Lx3/d;Lx3/t;)I", "a", "(Lx3/d;)I", "b", "c", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/layout/s2;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/PaddingValuesInsets\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,715:1\n1#2:716\n*E\n"})
final class PaddingValues implements u3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2 paddingValues;

    public PaddingValues(@NotNull s2 s2Var) {
        this.paddingValues = s2Var;
    }

    @Override // androidx.compose.foundation.layout.u3
    public int a(@NotNull x3.d density) {
        return density.r1(this.paddingValues.getTop());
    }

    @Override // androidx.compose.foundation.layout.u3
    public int b(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return density.r1(this.paddingValues.b(layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.u3
    public int c(@NotNull x3.d density) {
        return density.r1(this.paddingValues.getBottom());
    }

    @Override // androidx.compose.foundation.layout.u3
    public int d(@NotNull x3.d density, @NotNull x3.t layoutDirection) {
        return density.r1(this.paddingValues.c(layoutDirection));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof PaddingValues) {
            return Intrinsics.areEqual(((PaddingValues) other).paddingValues, this.paddingValues);
        }
        return false;
    }

    public int hashCode() {
        return this.paddingValues.hashCode();
    }

    @NotNull
    public String toString() {
        x3.t tVar = x3.t.Ltr;
        return "PaddingValues(" + ((Object) x3.h.l(this.paddingValues.c(tVar))) + ", " + ((Object) x3.h.l(this.paddingValues.getTop())) + ", " + ((Object) x3.h.l(this.paddingValues.b(tVar))) + ", " + ((Object) x3.h.l(this.paddingValues.getBottom())) + ')';
    }
}
