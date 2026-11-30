package w2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0006\u0015\u0011\u0017\u0010\u0016\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000f\u0010\rJ/\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\rJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\rJ/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\u0014J/\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0014J/\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Lw2/j1;", "", "<init>", "()V", "Lw2/j1$a;", "measureBlock", "Lu2/c;", "intrinsicMeasureScope", "Lu2/n;", "intrinsicMeasurable", "", "h", "g", "(Lw2/j1$a;Lu2/c;Lu2/n;I)I", "w", "e", "c", "a", "Lw2/j1$f;", "Lu2/o;", "(Lw2/j1$f;Lu2/o;Lu2/n;I)I", "f", "d", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f22538a = new j1();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lw2/j1$a;", "", "Lu2/d;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Lu2/d;Lu2/c0;J)Lu2/e0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        u2.e0 a(u2.d dVar, u2.c0 c0Var, long j6);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lw2/j1$b;", "Lu2/c0;", "Lu2/n;", "measurable", "Lw2/j1$d;", "minMax", "Lw2/j1$e;", "widthHeight", "<init>", "(Lu2/n;Lw2/j1$d;Lw2/j1$e;)V", "Lu3/b;", "constraints", "Landroidx/compose/ui/layout/v;", "n0", "(J)Landroidx/compose/ui/layout/v;", "", "height", "k0", "(I)I", "m0", "width", "a0", "S", "a", "Lu2/n;", "getMeasurable", "()Lu2/n;", "b", "Lw2/j1$d;", "getMinMax", "()Lw2/j1$d;", "c", "Lw2/j1$e;", "getWidthHeight", "()Lw2/j1$e;", "", "e", "()Ljava/lang/Object;", "parentData", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements u2.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final u2.n measurable;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final d minMax;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final e widthHeight;

        public b(u2.n nVar, d dVar, e eVar) {
            this.measurable = nVar;
            this.minMax = dVar;
            this.widthHeight = eVar;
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
            if (this.widthHeight == e.Width) {
                return new c(this.minMax == d.Max ? this.measurable.m0(u3.b.k(constraints)) : this.measurable.k0(u3.b.k(constraints)), u3.b.g(constraints) ? u3.b.k(constraints) : 32767);
            }
            return new c(u3.b.h(constraints) ? u3.b.l(constraints) : 32767, this.minMax == d.Max ? this.measurable.S(u3.b.l(constraints)) : this.measurable.a0(u3.b.l(constraints)));
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ:\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0002\b\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lw2/j1$c;", "Landroidx/compose/ui/layout/v;", "", "width", "height", "<init>", "(II)V", "Lu2/a;", "alignmentLine", "o0", "(Lu2/a;)I", "Lu3/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "T0", "(JFLkotlin/jvm/functions/Function1;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLayoutModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/NodeMeasuringIntrinsics$EmptyPlaceable\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,398:1\n30#2:399\n80#3:400\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/NodeMeasuringIntrinsics$EmptyPlaceable\n*L\n376#1:399\n376#1:400\n*E\n"})
    private static final class c extends androidx.compose.ui.layout.v {
        public c(int i6, int i7) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lw2/j1$d;", "", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum d {
        Min,
        Max;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lw2/j1$e;", "", "<init>", "(Ljava/lang/String;I)V", "Width", "Height", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum e {
        Width,
        Height;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bà\u0080\u0001\u0018\u00002\u00020\u0001J#\u0010\n\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lw2/j1$f;", "", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface f {
        /* JADX INFO: renamed from: measure-3p2s80s */
        u2.e0 mo69measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6);
    }

    private j1() {
    }

    public final int a(a measureBlock, u2.c intrinsicMeasureScope, u2.n intrinsicMeasurable, int w6) {
        return measureBlock.a(new androidx.compose.ui.layout.a(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Height), u3.c.b(0, w6, 0, 0, 13, null)).getF5335b();
    }

    public final int b(f measureBlock, u2.o intrinsicMeasureScope, u2.n intrinsicMeasurable, int w6) {
        return measureBlock.mo69measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Height), u3.c.b(0, w6, 0, 0, 13, null)).getF5335b();
    }

    public final int c(a measureBlock, u2.c intrinsicMeasureScope, u2.n intrinsicMeasurable, int h6) {
        return measureBlock.a(new androidx.compose.ui.layout.a(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Width), u3.c.b(0, 0, 0, h6, 7, null)).getF5334a();
    }

    public final int d(f measureBlock, u2.o intrinsicMeasureScope, u2.n intrinsicMeasurable, int h6) {
        return measureBlock.mo69measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Width), u3.c.b(0, 0, 0, h6, 7, null)).getF5334a();
    }

    public final int e(a measureBlock, u2.c intrinsicMeasureScope, u2.n intrinsicMeasurable, int w6) {
        return measureBlock.a(new androidx.compose.ui.layout.a(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Height), u3.c.b(0, w6, 0, 0, 13, null)).getF5335b();
    }

    public final int f(f measureBlock, u2.o intrinsicMeasureScope, u2.n intrinsicMeasurable, int w6) {
        return measureBlock.mo69measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Height), u3.c.b(0, w6, 0, 0, 13, null)).getF5335b();
    }

    public final int g(a measureBlock, u2.c intrinsicMeasureScope, u2.n intrinsicMeasurable, int h6) {
        return measureBlock.a(new androidx.compose.ui.layout.a(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Width), u3.c.b(0, 0, 0, h6, 7, null)).getF5334a();
    }

    public final int h(f measureBlock, u2.o intrinsicMeasureScope, u2.n intrinsicMeasurable, int h6) {
        return measureBlock.mo69measure3p2s80s(new androidx.compose.ui.layout.h(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Width), u3.c.b(0, 0, 0, h6, 7, null)).getF5334a();
    }
}
