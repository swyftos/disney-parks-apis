package t2;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0015\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0019\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lt2/a0;", "", "a", "(Lt2/a0;)Z", "b", "c", "d", "k", "l", "Lh2/e;", "h", "(Lt2/a0;)J", "i", "ignoreConsumed", "j", "(Lt2/a0;Z)J", "", "e", "(Lt2/a0;)V", "Lx3/r;", "size", "f", "(Lt2/a0;J)Z", "Lh2/k;", "extendedTouchPadding", "g", "(Lt2/a0;JJ)Z", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointerEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,1056:1\n1055#1:1067\n65#2:1057\n69#2:1060\n65#2:1068\n69#2:1071\n60#3:1058\n70#3:1061\n85#3:1064\n90#3:1066\n60#3:1069\n70#3:1072\n60#3:1075\n85#3:1078\n70#3:1080\n90#3:1083\n22#4:1059\n22#4:1062\n22#4:1070\n22#4:1073\n22#4:1076\n22#4:1081\n54#5:1063\n59#5:1065\n54#5:1077\n59#5:1082\n57#6:1074\n61#6:1079\n*S KotlinDebug\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n*L\n1037#1:1067\n1019#1:1057\n1020#1:1060\n1040#1:1068\n1041#1:1071\n1019#1:1058\n1020#1:1061\n1021#1:1064\n1022#1:1066\n1040#1:1069\n1041#1:1072\n1044#1:1075\n1045#1:1078\n1048#1:1080\n1049#1:1083\n1019#1:1059\n1020#1:1062\n1040#1:1070\n1041#1:1073\n1044#1:1076\n1048#1:1081\n1021#1:1063\n1022#1:1065\n1045#1:1077\n1049#1:1082\n1044#1:1074\n1048#1:1079\n*E\n"})
public final class p {
    public static final boolean a(@NotNull PointerInputChange pointerInputChange) {
        return (pointerInputChange.p() || pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) ? false : true;
    }

    public static final boolean b(@NotNull PointerInputChange pointerInputChange) {
        return !pointerInputChange.getPreviousPressed() && pointerInputChange.getPressed();
    }

    public static final boolean c(@NotNull PointerInputChange pointerInputChange) {
        return (pointerInputChange.p() || !pointerInputChange.getPreviousPressed() || pointerInputChange.getPressed()) ? false : true;
    }

    public static final boolean d(@NotNull PointerInputChange pointerInputChange) {
        return pointerInputChange.getPreviousPressed() && !pointerInputChange.getPressed();
    }

    @Deprecated(message = "Use consume() instead", replaceWith = @ReplaceWith(expression = "consume()", imports = {}))
    public static final void e(@NotNull PointerInputChange pointerInputChange) {
        pointerInputChange.a();
    }

    @Deprecated(message = "Use isOutOfBounds() that supports minimum touch target", replaceWith = @ReplaceWith(expression = "this.isOutOfBounds(size, extendedTouchPadding)", imports = {}))
    public static final boolean f(@NotNull PointerInputChange pointerInputChange, long j6) {
        long position = pointerInputChange.getPosition();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (position >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (position & 4294967295L));
        int i6 = (int) (j6 >> 32);
        int i7 = (int) (j6 & 4294967295L);
        return (fIntBitsToFloat > ((float) i6)) | (fIntBitsToFloat < 0.0f) | (fIntBitsToFloat2 < 0.0f) | (fIntBitsToFloat2 > ((float) i7));
    }

    public static final boolean g(@NotNull PointerInputChange pointerInputChange, long j6, long j7) {
        boolean zG = o0.g(pointerInputChange.getType(), o0.INSTANCE.d());
        long position = pointerInputChange.getPosition();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (position >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (position & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j7 >> 32));
        float f6 = zG ? 1.0f : 0.0f;
        float f7 = fIntBitsToFloat3 * f6;
        float f8 = ((int) (j6 >> 32)) + f7;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j7 & 4294967295L)) * f6;
        return (fIntBitsToFloat > f8) | (fIntBitsToFloat < (-f7)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j6 & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final long h(@NotNull PointerInputChange pointerInputChange) {
        return j(pointerInputChange, false);
    }

    public static final long i(@NotNull PointerInputChange pointerInputChange) {
        return j(pointerInputChange, true);
    }

    private static final long j(PointerInputChange pointerInputChange, boolean z5) {
        return (z5 || !pointerInputChange.p()) ? h2.e.p(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()) : h2.e.INSTANCE.c();
    }

    public static final boolean k(@NotNull PointerInputChange pointerInputChange) {
        return !h2.e.j(j(pointerInputChange, false), h2.e.INSTANCE.c());
    }

    public static final boolean l(@NotNull PointerInputChange pointerInputChange) {
        return !h2.e.j(j(pointerInputChange, true), h2.e.INSTANCE.c());
    }
}
