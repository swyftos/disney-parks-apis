package androidx.compose.ui.graphics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/a0;", "", "<init>", "()V", "Lh2/k;", "size", "Landroidx/compose/ui/graphics/i1;", "p", "", "alpha", "", "a", "(JLandroidx/compose/ui/graphics/i1;F)V", "J", "getIntrinsicSize-NH-jbRc", "()J", "intrinsicSize", "b", "Landroidx/compose/ui/graphics/t1;", "Landroidx/compose/ui/graphics/y1;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long intrinsicSize;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.a0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u000f\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u0018JY\u0010\u001c\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/a0$a;", "", "<init>", "()V", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/i0;", "colorStops", "Lh2/e;", "start", "end", "Landroidx/compose/ui/graphics/c2;", "tileMode", "Landroidx/compose/ui/graphics/a0;", "d", "([Lkotlin/Pair;JJI)Landroidx/compose/ui/graphics/a0;", "", "colors", "c", "(Ljava/util/List;JJI)Landroidx/compose/ui/graphics/a0;", "startX", "endX", "a", "(Ljava/util/List;FFI)Landroidx/compose/ui/graphics/a0;", "startY", "endY", "g", "h", "([Lkotlin/Pair;FFI)Landroidx/compose/ui/graphics/a0;", "center", "f", "(Ljava/util/List;J)Landroidx/compose/ui/graphics/a0;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/Brush$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,742:1\n1#2:743\n30#3:744\n30#3:748\n30#3:752\n30#3:756\n30#3:760\n30#3:764\n53#4,3:745\n53#4,3:749\n53#4,3:753\n53#4,3:757\n53#4,3:761\n53#4,3:765\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/Brush$Companion\n*L\n150#1:744\n187#1:748\n188#1:752\n219#1:756\n256#1:760\n257#1:764\n150#1:745,3\n187#1:749,3\n188#1:753,3\n219#1:757,3\n256#1:761,3\n257#1:765,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ a0 b(Companion companion, List list, float f6, float f7, int i6, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                f6 = 0.0f;
            }
            if ((i7 & 4) != 0) {
                f7 = Float.POSITIVE_INFINITY;
            }
            if ((i7 & 8) != 0) {
                i6 = c2.INSTANCE.a();
            }
            return companion.a(list, f6, f7, i6);
        }

        public static /* synthetic */ a0 e(Companion companion, List list, long j6, long j7, int i6, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                j6 = h2.e.INSTANCE.c();
            }
            long j8 = j6;
            if ((i7 & 4) != 0) {
                j7 = h2.e.INSTANCE.a();
            }
            long j9 = j7;
            if ((i7 & 8) != 0) {
                i6 = c2.INSTANCE.a();
            }
            return companion.c(list, j8, j9, i6);
        }

        public static /* synthetic */ a0 i(Companion companion, List list, float f6, float f7, int i6, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                f6 = 0.0f;
            }
            if ((i7 & 4) != 0) {
                f7 = Float.POSITIVE_INFINITY;
            }
            if ((i7 & 8) != 0) {
                i6 = c2.INSTANCE.a();
            }
            return companion.g(list, f6, f7, i6);
        }

        public static /* synthetic */ a0 j(Companion companion, Pair[] pairArr, float f6, float f7, int i6, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                f6 = 0.0f;
            }
            if ((i7 & 4) != 0) {
                f7 = Float.POSITIVE_INFINITY;
            }
            if ((i7 & 8) != 0) {
                i6 = c2.INSTANCE.a();
            }
            return companion.h(pairArr, f6, f7, i6);
        }

        @NotNull
        public final a0 a(@NotNull List<i0> colors, float startX, float endX, int tileMode) {
            return c(colors, h2.e.e((((long) Float.floatToRawIntBits(startX)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(endX)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), tileMode);
        }

        @NotNull
        public final a0 c(@NotNull List<i0> colors, long start, long end, int tileMode) {
            return new d1(colors, null, start, end, tileMode, null);
        }

        @NotNull
        public final a0 d(@NotNull Pair<Float, i0>[] colorStops, long start, long end, int tileMode) {
            ArrayList arrayList = new ArrayList(colorStops.length);
            for (Pair<Float, i0> pair : colorStops) {
                arrayList.add(i0.m(((i0) pair.getSecond()).getValue()));
            }
            ArrayList arrayList2 = new ArrayList(colorStops.length);
            for (Pair<Float, i0> pair2 : colorStops) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            return new d1(arrayList, arrayList2, start, end, tileMode, null);
        }

        @NotNull
        public final a0 f(@NotNull List<i0> colors, long center) {
            return new b2(center, colors, null, null);
        }

        @NotNull
        public final a0 g(@NotNull List<i0> colors, float startY, float endY, int tileMode) {
            return c(colors, h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(startY)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(endY)) & 4294967295L)), tileMode);
        }

        @NotNull
        public final a0 h(@NotNull Pair<Float, i0>[] colorStops, float startY, float endY, int tileMode) {
            return d((Pair[]) Arrays.copyOf(colorStops, colorStops.length), h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(startY)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(endY)) & 4294967295L)), tileMode);
        }

        private Companion() {
        }
    }

    public /* synthetic */ a0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract void a(long size, @NotNull i1 p6, float alpha);

    private a0() {
        this.intrinsicSize = h2.k.INSTANCE.a();
    }
}
