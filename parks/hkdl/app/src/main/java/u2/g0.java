package u2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001:\u0004\u0011\u0010\u000f\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\rJ-\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lu2/g0;", "", "<init>", "()V", "Lu2/x;", "modifier", "Lu2/o;", "intrinsicMeasureScope", "Lu2/n;", "intrinsicMeasurable", "", "h", "d", "(Lu2/x;Lu2/o;Lu2/n;I)I", "w", "c", "b", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f22116a = new g0();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lu2/g0$a;", "Lu2/c0;", "Lu2/n;", "measurable", "Lu2/g0$c;", "minMax", "Lu2/g0$d;", "widthHeight", "<init>", "(Lu2/n;Lu2/g0$c;Lu2/g0$d;)V", "Lu3/b;", "constraints", "Landroidx/compose/ui/layout/v;", "n0", "(J)Landroidx/compose/ui/layout/v;", "", "height", "k0", "(I)I", "m0", "width", "a0", "S", "a", "Lu2/n;", "getMeasurable", "()Lu2/n;", "b", "Lu2/g0$c;", "getMinMax", "()Lu2/g0$c;", "c", "Lu2/g0$d;", "getWidthHeight", "()Lu2/g0$d;", "", "e", "()Ljava/lang/Object;", "parentData", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a implements c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final n measurable;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final c minMax;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final d widthHeight;

        public a(n nVar, c cVar, d dVar) {
            this.measurable = nVar;
            this.minMax = cVar;
            this.widthHeight = dVar;
        }

        @Override // u2.n
        public int S(int width) {
            return this.measurable.S(width);
        }

        @Override // u2.n
        public int a0(int width) {
            return this.measurable.a0(width);
        }

        @Override // u2.n
        public Object e() {
            return this.measurable.e();
        }

        @Override // u2.n
        public int k0(int height) {
            return this.measurable.k0(height);
        }

        @Override // u2.n
        public int m0(int height) {
            return this.measurable.m0(height);
        }

        @Override // u2.c0
        public androidx.compose.ui.layout.v n0(long constraints) {
            if (this.widthHeight == d.Width) {
                return new b(this.minMax == c.Max ? this.measurable.m0(u3.b.k(constraints)) : this.measurable.k0(u3.b.k(constraints)), u3.b.g(constraints) ? u3.b.k(constraints) : 32767);
            }
            return new b(u3.b.h(constraints) ? u3.b.l(constraints) : 32767, this.minMax == c.Max ? this.measurable.S(u3.b.l(constraints)) : this.measurable.a0(u3.b.l(constraints)));
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ:\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0002\b\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lu2/g0$b;", "Landroidx/compose/ui/layout/v;", "", "width", "height", "<init>", "(II)V", "Lu2/a;", "alignmentLine", "o0", "(Lu2/a;)I", "Lu3/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "T0", "(JFLkotlin/jvm/functions/Function1;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLayoutModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifier.kt\nandroidx/compose/ui/layout/MeasuringIntrinsics$EmptyPlaceable\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,284:1\n30#2:285\n80#3:286\n*S KotlinDebug\n*F\n+ 1 LayoutModifier.kt\nandroidx/compose/ui/layout/MeasuringIntrinsics$EmptyPlaceable\n*L\n209#1:285\n209#1:286\n*E\n"})
    private static final class b extends androidx.compose.ui.layout.v {
        public b(int i6, int i7) {
            W0(u3.r.c((((long) i7) & 4294967295L) | (((long) i6) << 32)));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.ui.layout.v
        public void T0(long position, float zIndex, Function1<? super androidx.compose.ui.graphics.x0, Unit> layerBlock) {
        }

        @Override // u2.f0
        public int o0(u2.a alignmentLine) {
            return Integer.MIN_VALUE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lu2/g0$c;", "", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum c {
        Min,
        Max;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lu2/g0$d;", "", "<init>", "(Ljava/lang/String;I)V", "Width", "Height", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum d {
        Width,
        Height;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    private g0() {
    }

    public final int a(x modifier, o intrinsicMeasureScope, n intrinsicMeasurable, int w6) {
        return modifier.mo7measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Max, d.Height), u3.c.b(0, w6, 0, 0, 13, null)).getHeight();
    }

    public final int b(x modifier, o intrinsicMeasureScope, n intrinsicMeasurable, int h6) {
        return modifier.mo7measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Max, d.Width), u3.c.b(0, 0, 0, h6, 7, null)).getWidth();
    }

    public final int c(x modifier, o intrinsicMeasureScope, n intrinsicMeasurable, int w6) {
        return modifier.mo7measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Min, d.Height), u3.c.b(0, w6, 0, 0, 13, null)).getHeight();
    }

    public final int d(x modifier, o intrinsicMeasureScope, n intrinsicMeasurable, int h6) {
        return modifier.mo7measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Min, d.Width), u3.c.b(0, 0, 0, h6, 7, null)).getWidth();
    }
}
