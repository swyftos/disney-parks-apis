package p001d0;

import h2.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import t2.PointerInputChange;
import t2.o;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lt2/o;", "", "e", "(Lt2/o;)F", "Lh2/e;", "a", "(J)F", "f", "d", "(Lt2/o;)J", "", "useCurrent", "c", "(Lt2/o;Z)F", "b", "(Lt2/o;Z)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,255:1\n134#2,2:256\n35#2,5:258\n136#2:263\n35#2,5:264\n35#2,5:274\n35#2,5:279\n65#3:269\n69#3:272\n60#4:270\n70#4:273\n22#5:271\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n*L\n116#1:256,2\n116#1:258,5\n116#1:263\n131#1:264,5\n217#1:274,5\n242#1:279,5\n162#1:269\n162#1:272\n162#1:270\n162#1:273\n162#1:271\n*E\n"})
public final class k2 {
    private static final float a(long j6) {
        int i6 = (int) (j6 >> 32);
        if (Float.intBitsToFloat(i6) == 0.0f && Float.intBitsToFloat((int) (j6 & 4294967295L)) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(i6), Float.intBitsToFloat((int) (j6 & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    public static final long b(@NotNull o oVar, boolean z5) {
        long jC = e.INSTANCE.c();
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            PointerInputChange pointerInputChange = listC.get(i7);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                jC = e.q(jC, z5 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition());
                i6++;
            }
        }
        return i6 == 0 ? e.INSTANCE.b() : e.h(jC, i6);
    }

    public static final float c(@NotNull o oVar, boolean z5) {
        long jB = b(oVar, z5);
        float fK = 0.0f;
        if (e.j(jB, e.INSTANCE.b())) {
            return 0.0f;
        }
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            PointerInputChange pointerInputChange = listC.get(i7);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                fK += e.k(e.p(z5 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition(), jB));
                i6++;
            }
        }
        return fK / i6;
    }

    public static final long d(@NotNull o oVar) {
        long jB = b(oVar, true);
        e.Companion companion = e.INSTANCE;
        return e.j(jB, companion.b()) ? companion.c() : e.p(jB, b(oVar, false));
    }

    public static final float e(@NotNull o oVar) {
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = 1;
            if (i6 >= size) {
                break;
            }
            PointerInputChange pointerInputChange = listC.get(i6);
            if (!pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) {
                i8 = 0;
            }
            i7 += i8;
            i6++;
        }
        if (i7 < 2) {
            return 0.0f;
        }
        long jB = b(oVar, true);
        long jB2 = b(oVar, false);
        List<PointerInputChange> listC2 = oVar.c();
        int size2 = listC2.size();
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i9 = 0; i9 < size2; i9++) {
            PointerInputChange pointerInputChange2 = listC2.get(i9);
            if (pointerInputChange2.getPressed() && pointerInputChange2.getPreviousPressed()) {
                long position = pointerInputChange2.getPosition();
                long jP = e.p(pointerInputChange2.getPreviousPosition(), jB2);
                long jP2 = e.p(position, jB);
                float fA = a(jP2) - a(jP);
                float fK = e.k(e.q(jP2, jP)) / 2.0f;
                if (fA > 180.0f) {
                    fA -= 360.0f;
                } else if (fA < -180.0f) {
                    fA += 360.0f;
                }
                f7 += fA * fK;
                f6 += fK;
            }
        }
        if (f6 == 0.0f) {
            return 0.0f;
        }
        return f7 / f6;
    }

    public static final float f(@NotNull o oVar) {
        float fC = c(oVar, true);
        float fC2 = c(oVar, false);
        if (fC == 0.0f || fC2 == 0.0f) {
            return 1.0f;
        }
        return fC / fC2;
    }
}
