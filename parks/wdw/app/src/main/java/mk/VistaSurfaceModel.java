package mk;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import gl.Elevation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: mk.l, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001\u0017B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001a\u0010\"¨\u0006$"}, d2 = {"Lmk/l;", C4Constants.LogDomain.DEFAULT, "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Lgl/c;", "elevation", "Landroidx/compose/ui/graphics/x1;", "cornerRadius", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, jl.a.CHILD, "<init>", "(JLgl/c;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Lgl/c;", "d", "()Lgl/c;", "c", "Landroidx/compose/ui/graphics/x1;", "()Landroidx/compose/ui/graphics/x1;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "e", "vista-components_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VistaSurfaceModel {
    public static final int f = Elevation.f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final Elevation elevation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final x1 cornerRadius;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final Function2<n1.m, Integer, Unit> child;

    public /* synthetic */ VistaSurfaceModel(long j, Elevation elevation, x1 x1Var, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, elevation, x1Var, function2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final Function2<n1.m, Integer, Unit> b() {
        return this.child;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final x1 getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Elevation getElevation() {
        return this.elevation;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VistaSurfaceModel)) {
            return false;
        }
        VistaSurfaceModel vistaSurfaceModel = (VistaSurfaceModel) other;
        return i0.s(this.backgroundColor, vistaSurfaceModel.backgroundColor) && Intrinsics.areEqual(this.elevation, vistaSurfaceModel.elevation) && Intrinsics.areEqual(this.cornerRadius, vistaSurfaceModel.cornerRadius) && Intrinsics.areEqual(this.child, vistaSurfaceModel.child);
    }

    public int hashCode() {
        int iY = ((i0.y(this.backgroundColor) * 31) + this.elevation.hashCode()) * 31;
        x1 x1Var = this.cornerRadius;
        int iHashCode = (iY + (x1Var == null ? 0 : x1Var.hashCode())) * 31;
        Function2<n1.m, Integer, Unit> function2 = this.child;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VistaSurfaceModel(backgroundColor=" + i0.z(this.backgroundColor) + ", elevation=" + this.elevation + ", cornerRadius=" + this.cornerRadius + ", child=" + this.child + ")";
    }

    private VistaSurfaceModel(long j, Elevation elevation, x1 x1Var, Function2<? super n1.m, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(elevation, "elevation");
        this.backgroundColor = j;
        this.elevation = elevation;
        this.cornerRadius = x1Var;
        this.child = function2;
    }
}
