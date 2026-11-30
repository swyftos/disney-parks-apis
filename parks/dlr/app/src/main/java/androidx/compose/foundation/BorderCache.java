package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.compose.foundation.j, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/j;", "", "Landroidx/compose/ui/graphics/z0;", "imageBitmap", "Landroidx/compose/ui/graphics/c0;", "canvas", "Lj2/a;", "canvasDrawScope", "Landroidx/compose/ui/graphics/k1;", "borderPath", "<init>", "(Landroidx/compose/ui/graphics/z0;Landroidx/compose/ui/graphics/c0;Lj2/a;Landroidx/compose/ui/graphics/k1;)V", "g", "()Landroidx/compose/ui/graphics/k1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/graphics/z0;", "b", "Landroidx/compose/ui/graphics/c0;", "c", "Lj2/a;", "d", "Landroidx/compose/ui/graphics/k1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n1#1,477:1\n57#2:478\n61#2:481\n60#3:479\n70#3:482\n85#3:485\n90#3:487\n22#4:480\n22#4:483\n54#5:484\n59#5:486\n1#6:488\n536#7,17:489\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderCache\n*L\n384#1:478\n385#1:481\n384#1:479\n385#1:482\n389#1:485\n389#1:487\n384#1:480\n385#1:483\n389#1:484\n389#1:486\n398#1:489,17\n*E\n"})
final /* data */ class BorderCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private androidx.compose.ui.graphics.z0 imageBitmap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private androidx.compose.ui.graphics.c0 canvas;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private j2.a canvasDrawScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private androidx.compose.ui.graphics.k1 borderPath;

    public BorderCache(@Nullable androidx.compose.ui.graphics.z0 z0Var, @Nullable androidx.compose.ui.graphics.c0 c0Var, @Nullable j2.a aVar, @Nullable androidx.compose.ui.graphics.k1 k1Var) {
        this.imageBitmap = z0Var;
        this.canvas = c0Var;
        this.canvasDrawScope = aVar;
        this.borderPath = k1Var;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderCache)) {
            return false;
        }
        BorderCache borderCache = (BorderCache) other;
        return Intrinsics.areEqual(this.imageBitmap, borderCache.imageBitmap) && Intrinsics.areEqual(this.canvas, borderCache.canvas) && Intrinsics.areEqual(this.canvasDrawScope, borderCache.canvasDrawScope) && Intrinsics.areEqual(this.borderPath, borderCache.borderPath);
    }

    @NotNull
    public final androidx.compose.ui.graphics.k1 g() {
        androidx.compose.ui.graphics.k1 k1Var = this.borderPath;
        if (k1Var != null) {
            return k1Var;
        }
        androidx.compose.ui.graphics.k1 k1VarA = androidx.compose.ui.graphics.s.a();
        this.borderPath = k1VarA;
        return k1VarA;
    }

    public int hashCode() {
        androidx.compose.ui.graphics.z0 z0Var = this.imageBitmap;
        int iHashCode = (z0Var == null ? 0 : z0Var.hashCode()) * 31;
        androidx.compose.ui.graphics.c0 c0Var = this.canvas;
        int iHashCode2 = (iHashCode + (c0Var == null ? 0 : c0Var.hashCode())) * 31;
        j2.a aVar = this.canvasDrawScope;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        androidx.compose.ui.graphics.k1 k1Var = this.borderPath;
        return iHashCode3 + (k1Var != null ? k1Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BorderCache(imageBitmap=" + this.imageBitmap + ", canvas=" + this.canvas + ", canvasDrawScope=" + this.canvasDrawScope + ", borderPath=" + this.borderPath + ')';
    }

    public /* synthetic */ BorderCache(androidx.compose.ui.graphics.z0 z0Var, androidx.compose.ui.graphics.c0 c0Var, j2.a aVar, androidx.compose.ui.graphics.k1 k1Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : z0Var, (i6 & 2) != 0 ? null : c0Var, (i6 & 4) != 0 ? null : aVar, (i6 & 8) != 0 ? null : k1Var);
    }
}
