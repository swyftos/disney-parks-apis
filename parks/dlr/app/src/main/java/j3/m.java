package j3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lj3/m;", "Landroidx/compose/ui/graphics/x1;", "<init>", "()V", "Lh2/k;", "size", "Lx3/t;", "layoutDirection", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLx3/t;Lx3/d;)Landroidx/compose/ui/graphics/g1;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBullet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Bullet.kt\nandroidx/compose/ui/text/CircleShape\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,139:1\n33#2:140\n53#3,3:141\n*S KotlinDebug\n*F\n+ 1 Bullet.kt\nandroidx/compose/ui/text/CircleShape\n*L\n127#1:140\n127#1:141,3\n*E\n"})
final class m implements androidx.compose.ui.graphics.x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m f17024a = new m();

    private m() {
    }

    @Override // androidx.compose.ui.graphics.x1
    @NotNull
    public androidx.compose.ui.graphics.g1 a(long size, @NotNull x3.t layoutDirection, @NotNull x3.d density) {
        float fJ = h2.k.j(size) / 2.0f;
        long jB = h2.a.b((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fJ)) & 4294967295L));
        return new androidx.compose.ui.graphics.g1.c(h2.j.c(h2.l.c(size), jB, jB, jB, jB));
    }
}
