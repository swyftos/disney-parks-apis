package l2;

import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x3.n;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/z0;", "image", "Lx3/n;", "srcOffset", "Lx3/r;", "srcSize", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "Ll2/a;", "a", "(Landroidx/compose/ui/graphics/z0;JJI)Ll2/a;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,155:1\n1#2:156\n30#3:157\n80#4:158\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n*L\n49#1:157\n49#1:158\n*E\n"})
public final class b {
    @NotNull
    public static final BitmapPainter a(@NotNull z0 z0Var, long j6, long j7, int i6) {
        BitmapPainter bitmapPainter = new BitmapPainter(z0Var, j6, j7, null);
        bitmapPainter.n(i6);
        return bitmapPainter;
    }

    public static /* synthetic */ BitmapPainter b(z0 z0Var, long j6, long j7, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j6 = n.INSTANCE.b();
        }
        long j8 = j6;
        if ((i7 & 4) != 0) {
            j7 = r.c((((long) z0Var.getHeight()) & 4294967295L) | (((long) z0Var.getWidth()) << 32));
        }
        long j9 = j7;
        if ((i7 & 8) != 0) {
            i6 = t0.INSTANCE.a();
        }
        return a(z0Var, j8, j9, i6);
    }
}
