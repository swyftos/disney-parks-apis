package kotlin;

import androidx.compose.foundation.k1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import e0.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import u3.h;
import w2.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lb1/l3;", "Landroidx/compose/foundation/k1;", "", "bounded", "Lu3/h;", "radius", "Landroidx/compose/ui/graphics/l0;", "colorProducer", "Landroidx/compose/ui/graphics/i0;", "color", "<init>", "(ZFLandroidx/compose/ui/graphics/l0;J)V", "(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Le0/k;", "interactionSource", "Lw2/j;", "a", "(Le0/k;)Lw2/j;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "b", "F", "c", "Landroidx/compose/ui/graphics/l0;", "d", "J", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l3 implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l0 colorProducer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long color;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements l0 {
        a() {
        }

        @Override // androidx.compose.ui.graphics.l0
        public final long a() {
            return l3.this.color;
        }
    }

    public /* synthetic */ l3(boolean z6, float f6, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, f6, j6);
    }

    @Override // androidx.compose.foundation.k1
    public j a(k interactionSource) {
        l0 aVar = this.colorProducer;
        if (aVar == null) {
            aVar = new a();
        }
        return new u0(interactionSource, this.bounded, this.radius, aVar, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof l3)) {
            return false;
        }
        l3 l3Var = (l3) other;
        if (this.bounded == l3Var.bounded && h.l(this.radius, l3Var.radius) && Intrinsics.areEqual(this.colorProducer, l3Var.colorProducer)) {
            return i0.r(this.color, l3Var.color);
        }
        return false;
    }

    @Override // androidx.compose.foundation.k1
    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.bounded) * 31) + h.m(this.radius)) * 31;
        l0 l0Var = this.colorProducer;
        return ((iHashCode + (l0Var != null ? l0Var.hashCode() : 0)) * 31) + i0.x(this.color);
    }

    private l3(boolean z6, float f6, l0 l0Var, long j6) {
        this.bounded = z6;
        this.radius = f6;
        this.colorProducer = l0Var;
        this.color = j6;
    }

    private l3(boolean z6, float f6, long j6) {
        this(z6, f6, (l0) null, j6);
    }
}
