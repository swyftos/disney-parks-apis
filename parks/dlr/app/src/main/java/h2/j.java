package h2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001c\u001a\u00020\u000e*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0015\u0010 \u001a\u00020\u001d*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"", "left", "top", "right", "bottom", "radiusX", "radiusY", "Lh2/i;", "a", "(FFFFFF)Lh2/i;", "Lh2/a;", "cornerRadius", "e", "(FFFFJ)Lh2/i;", "Lh2/g;", "rect", "b", "(Lh2/g;FF)Lh2/i;", "f", "(Lh2/g;J)Lh2/i;", "topLeft", "topRight", "bottomRight", "bottomLeft", "c", "(Lh2/g;JJJJ)Lh2/i;", "g", "(Lh2/i;)Lh2/g;", "boundingRect", "", "h", "(Lh2/i;)Z", "isSimple", "ui-geometry"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,423:1\n33#2:424\n53#3,3:425\n60#3:429\n70#3:432\n60#3:434\n70#3:437\n60#3:439\n70#3:442\n60#3:445\n70#3:448\n60#3:451\n70#3:454\n60#3:457\n70#3:460\n60#3:472\n70#3:475\n53#3,3:478\n48#4:428\n53#4:431\n48#4:433\n53#4:436\n48#4:450\n53#4:453\n48#4:456\n53#4:459\n79#4,2:463\n79#4,2:465\n79#4,2:467\n79#4,2:469\n48#4:471\n53#4:474\n86#4:481\n22#5:430\n22#5:435\n22#5:440\n22#5:443\n22#5:446\n22#5:449\n22#5:452\n22#5:455\n22#5:458\n22#5:461\n22#5:473\n22#5:476\n65#6:438\n69#6:441\n65#6:444\n69#6:447\n139#7:462\n30#8:477\n*S KotlinDebug\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n*L\n235#1:424\n235#1:425,3\n253#1:429\n253#1:432\n273#1:434\n273#1:437\n302#1:439\n303#1:442\n304#1:445\n305#1:448\n325#1:451\n326#1:454\n327#1:457\n328#1:460\n361#1:472\n362#1:475\n383#1:478,3\n253#1:428\n253#1:431\n273#1:433\n273#1:436\n325#1:450\n326#1:453\n327#1:456\n328#1:459\n350#1:463,2\n351#1:465,2\n352#1:467,2\n353#1:469,2\n361#1:471\n362#1:474\n391#1:481\n253#1:430\n273#1:435\n302#1:440\n303#1:443\n304#1:446\n305#1:449\n325#1:452\n326#1:455\n327#1:458\n328#1:461\n361#1:473\n362#1:476\n302#1:438\n303#1:441\n304#1:444\n305#1:447\n345#1:462\n383#1:477\n*E\n"})
public final class j {
    @NotNull
    public static final i a(float f6, float f7, float f8, float f9, float f10, float f11) {
        long jB = a.b((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        return new i(f6, f7, f8, f9, jB, jB, jB, jB, null);
    }

    @NotNull
    public static final i b(@NotNull g gVar, float f6, float f7) {
        return a(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom(), f6, f7);
    }

    @NotNull
    public static final i c(@NotNull g gVar, long j6, long j7, long j8, long j9) {
        return new i(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom(), j6, j7, j8, j9, null);
    }

    @NotNull
    public static final i e(float f6, float f7, float f8, float f9, long j6) {
        return a(f6, f7, f8, f9, Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (j6 & 4294967295L)));
    }

    @NotNull
    public static final i f(@NotNull g gVar, long j6) {
        return b(gVar, Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (j6 & 4294967295L)));
    }

    @NotNull
    public static final g g(@NotNull i iVar) {
        return new g(iVar.getLeft(), iVar.getTop(), iVar.getRight(), iVar.getBottom());
    }

    public static final boolean h(@NotNull i iVar) {
        long topLeftCornerRadius = iVar.getTopLeftCornerRadius();
        return (topLeftCornerRadius >>> 32) == (topLeftCornerRadius & 4294967295L) && iVar.getTopLeftCornerRadius() == iVar.getTopRightCornerRadius() && iVar.getTopLeftCornerRadius() == iVar.getBottomRightCornerRadius() && iVar.getTopLeftCornerRadius() == iVar.getBottomLeftCornerRadius();
    }
}
