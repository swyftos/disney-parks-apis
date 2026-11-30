package p004i1;

import androidx.compose.foundation.k1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import f0.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;
import z2.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Li1/cb;", "Landroidx/compose/foundation/k1;", "", "bounded", "Lx3/h;", "radius", "Landroidx/compose/ui/graphics/l0;", "colorProducer", "Landroidx/compose/ui/graphics/i0;", "color", "<init>", "(ZFLandroidx/compose/ui/graphics/l0;J)V", "(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf0/k;", "interactionSource", "Lz2/j;", "b", "(Lf0/k;)Lz2/j;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "F", "c", "Landroidx/compose/ui/graphics/l0;", "d", "J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class cb implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final l0 colorProducer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long color;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements l0 {
        a() {
        }

        @Override // androidx.compose.ui.graphics.l0
        public final long a() {
            return cb.this.color;
        }
    }

    public /* synthetic */ cb(boolean z5, float f6, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, f6, j6);
    }

    @Override // androidx.compose.foundation.k1
    @NotNull
    public j b(@NotNull k interactionSource) {
        l0 aVar = this.colorProducer;
        if (aVar == null) {
            aVar = new a();
        }
        return new a6(interactionSource, this.bounded, this.radius, aVar, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof cb)) {
            return false;
        }
        cb cbVar = (cb) other;
        if (this.bounded == cbVar.bounded && h.j(this.radius, cbVar.radius) && Intrinsics.areEqual(this.colorProducer, cbVar.colorProducer)) {
            return i0.s(this.color, cbVar.color);
        }
        return false;
    }

    @Override // androidx.compose.foundation.k1
    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.bounded) * 31) + h.k(this.radius)) * 31;
        l0 l0Var = this.colorProducer;
        return ((iHashCode + (l0Var != null ? l0Var.hashCode() : 0)) * 31) + i0.y(this.color);
    }

    private cb(boolean z5, float f6, l0 l0Var, long j6) {
        this.bounded = z5;
        this.radius = f6;
        this.colorProducer = l0Var;
        this.color = j6;
    }

    private cb(boolean z5, float f6, long j6) {
        this(z5, f6, (l0) null, j6);
    }
}
