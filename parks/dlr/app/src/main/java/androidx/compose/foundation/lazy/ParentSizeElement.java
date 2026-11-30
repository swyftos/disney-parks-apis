package androidx.compose.foundation.lazy;

import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;
import z2.z0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeElement;", "Lz2/z0;", "Landroidx/compose/foundation/lazy/d;", "", "fraction", "Ln1/v4;", "", "widthState", "heightState", "", "inspectorName", "<init>", "(FLn1/v4;Ln1/v4;Ljava/lang/String;)V", "m", "()Landroidx/compose/foundation/lazy/d;", "node", "", "r", "(Landroidx/compose/foundation/lazy/d;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/y1;", "k", "(Landroidx/compose/ui/platform/y1;)V", "e", "F", "getFraction", "()F", "f", "Ln1/v4;", "getWidthState", "()Ln1/v4;", "g", "getHeightState", "h", "Ljava/lang/String;", "getInspectorName", "()Ljava/lang/String;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ParentSizeElement extends z0<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float fraction;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final v4<Integer> widthState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final v4<Integer> heightState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String inspectorName;

    public /* synthetic */ ParentSizeElement(float f6, v4 v4Var, v4 v4Var2, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, (i6 & 2) != 0 ? null : v4Var, (i6 & 4) != 0 ? null : v4Var2, str);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentSizeElement)) {
            return false;
        }
        ParentSizeElement parentSizeElement = (ParentSizeElement) other;
        return this.fraction == parentSizeElement.fraction && Intrinsics.areEqual(this.widthState, parentSizeElement.widthState) && Intrinsics.areEqual(this.heightState, parentSizeElement.heightState);
    }

    public int hashCode() {
        v4<Integer> v4Var = this.widthState;
        int iHashCode = (v4Var != null ? v4Var.hashCode() : 0) * 31;
        v4<Integer> v4Var2 = this.heightState;
        return ((iHashCode + (v4Var2 != null ? v4Var2.hashCode() : 0)) * 31) + Float.hashCode(this.fraction);
    }

    @Override // z2.z0
    public void k(@NotNull y1 y1Var) {
        y1Var.d(this.inspectorName);
        y1Var.e(Float.valueOf(this.fraction));
    }

    @Override // z2.z0
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public d f() {
        return new d(this.fraction, this.widthState, this.heightState);
    }

    @Override // z2.z0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void l(@NotNull d node) {
        node.O2(this.fraction);
        node.Q2(this.widthState);
        node.P2(this.heightState);
    }

    public ParentSizeElement(float f6, @Nullable v4<Integer> v4Var, @Nullable v4<Integer> v4Var2, @NotNull String str) {
        this.fraction = f6;
        this.widthState = v4Var;
        this.heightState = v4Var2;
        this.inspectorName = str;
    }
}
