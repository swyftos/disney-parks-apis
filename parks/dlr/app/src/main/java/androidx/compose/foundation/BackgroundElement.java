package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BF\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\r*\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R%\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Lz2/z0;", "Landroidx/compose/foundation/BackgroundNode;", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/a0;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/x1;", "shape", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/y1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(JLandroidx/compose/ui/graphics/a0;FLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "m", "()Landroidx/compose/foundation/BackgroundNode;", "node", "r", "(Landroidx/compose/foundation/BackgroundNode;)V", "k", "(Landroidx/compose/ui/platform/y1;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "J", "f", "Landroidx/compose/ui/graphics/a0;", "g", "F", "h", "Landroidx/compose/ui/graphics/x1;", "i", "Lkotlin/jvm/functions/Function1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class BackgroundElement extends z2.z0<BackgroundNode> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long color;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final androidx.compose.ui.graphics.a0 brush;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float alpha;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.graphics.x1 shape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<androidx.compose.ui.platform.y1, Unit> inspectorInfo;

    public /* synthetic */ BackgroundElement(long j6, androidx.compose.ui.graphics.a0 a0Var, float f6, androidx.compose.ui.graphics.x1 x1Var, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, a0Var, f6, x1Var, function1);
    }

    public boolean equals(@Nullable Object other) {
        BackgroundElement backgroundElement = other instanceof BackgroundElement ? (BackgroundElement) other : null;
        return backgroundElement != null && androidx.compose.ui.graphics.i0.s(this.color, backgroundElement.color) && Intrinsics.areEqual(this.brush, backgroundElement.brush) && this.alpha == backgroundElement.alpha && Intrinsics.areEqual(this.shape, backgroundElement.shape);
    }

    public int hashCode() {
        int iY = androidx.compose.ui.graphics.i0.y(this.color) * 31;
        androidx.compose.ui.graphics.a0 a0Var = this.brush;
        return ((((iY + (a0Var != null ? a0Var.hashCode() : 0)) * 31) + Float.hashCode(this.alpha)) * 31) + this.shape.hashCode();
    }

    @Override // z2.z0
    public void k(@NotNull androidx.compose.ui.platform.y1 y1Var) {
        this.inspectorInfo.invoke(y1Var);
    }

    @Override // z2.z0
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public BackgroundNode f() {
        return new BackgroundNode(this.color, this.brush, this.alpha, this.shape, null);
    }

    @Override // z2.z0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void l(@NotNull BackgroundNode node) {
        node.S2(this.color);
        node.R2(this.brush);
        node.c(this.alpha);
        node.z0(this.shape);
        z2.u.a(node);
    }

    public /* synthetic */ BackgroundElement(long j6, androidx.compose.ui.graphics.a0 a0Var, float f6, androidx.compose.ui.graphics.x1 x1Var, Function1 function1, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? androidx.compose.ui.graphics.i0.INSTANCE.j() : j6, (i6 & 2) != 0 ? null : a0Var, f6, x1Var, function1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BackgroundElement(long j6, androidx.compose.ui.graphics.a0 a0Var, float f6, androidx.compose.ui.graphics.x1 x1Var, Function1<? super androidx.compose.ui.platform.y1, Unit> function1) {
        this.color = j6;
        this.brush = a0Var;
        this.alpha = f6;
        this.shape = x1Var;
        this.inspectorInfo = function1;
    }
}
