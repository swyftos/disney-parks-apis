package b1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lh2/e;", "position", "a", "(J)J", "", "isStartHandle", "Lu3/i;", "direction", "handlesCrossed", "f", "(ZLu3/i;Z)Z", "areHandlesCrossed", "e", "(Lu3/i;Z)Z", "Lx3/h;", "F", "c", "()F", "HandleWidth", "b", "HandleHeight", "Lg3/f0;", "Lb1/p0;", "Lg3/f0;", "d", "()Lg3/f0;", "SelectionHandleInfoKey", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionHandles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/SelectionHandlesKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,164:1\n65#2:165\n69#2:168\n60#3:166\n70#3:169\n53#3,3:171\n22#4:167\n30#5:170\n113#6:174\n113#6:175\n*S KotlinDebug\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/SelectionHandlesKt\n*L\n99#1:165\n99#1:168\n99#1:166\n99#1:169\n99#1:171,3\n99#1:167\n99#1:170\n36#1:174\n37#1:175\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f8252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f8253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final p002g3.f0<SelectionHandleInfo> f8254c = new p002g3.f0<>("SelectionHandleInfo", (Function2) null, 2, (DefaultConstructorMarker) null);

    static {
        float f6 = 25;
        f8252a = x3.h.h(f6);
        f8253b = x3.h.h(f6);
    }

    public static final long a(long j6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
        return h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j6 & 4294967295L)) - 1.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public static final float b() {
        return f8253b;
    }

    public static final float c() {
        return f8252a;
    }

    @NotNull
    public static final p002g3.f0<SelectionHandleInfo> d() {
        return f8254c;
    }

    public static final boolean e(@NotNull u3.i iVar, boolean z5) {
        if (iVar != u3.i.Ltr || z5) {
            return iVar == u3.i.Rtl && z5;
        }
        return true;
    }

    public static final boolean f(boolean z5, @NotNull u3.i iVar, boolean z6) {
        if (z5) {
            return e(iVar, z6);
        }
        return !e(iVar, z6);
    }
}
