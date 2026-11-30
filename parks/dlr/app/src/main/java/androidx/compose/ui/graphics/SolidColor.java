package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.y1, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/graphics/y1;", "Landroidx/compose/ui/graphics/a0;", "Landroidx/compose/ui/graphics/i0;", "value", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lh2/k;", "size", "Landroidx/compose/ui/graphics/i1;", "p", "", "alpha", "", "a", "(JLandroidx/compose/ui/graphics/i1;F)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "c", "J", "b", "()J", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SolidColor extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long value;

    public /* synthetic */ SolidColor(long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6);
    }

    @Override // androidx.compose.ui.graphics.a0
    public void a(long size, @NotNull i1 p6, float alpha) {
        long jQ;
        p6.c(1.0f);
        if (alpha == 1.0f) {
            jQ = this.value;
        } else {
            long j6 = this.value;
            jQ = i0.q(j6, i0.t(j6) * alpha, 0.0f, 0.0f, 0.0f, 14, null);
        }
        p6.l(jQ);
        if (p6.p() != null) {
            p6.w(null);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getValue() {
        return this.value;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SolidColor) && i0.s(this.value, ((SolidColor) other).value);
    }

    public int hashCode() {
        return i0.y(this.value);
    }

    @NotNull
    public String toString() {
        return "SolidColor(value=" + ((Object) i0.z(this.value)) + ')';
    }

    private SolidColor(long j6) {
        super(null);
        this.value = j6;
    }
}
