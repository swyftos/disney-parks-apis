package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.t0;
import z2.s0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JN\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJk\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/m;", "Lx2/o;", "", "width", "height", "", "Lx2/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Lx2/e0;", "E1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "Lx2/t0;", "rulers", "Z1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureScope.kt\nandroidx/compose/ui/layout/MeasureScope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,131:1\n394#2:132\n395#2,2:135\n398#2:138\n57#3,2:133\n60#3:137\n*S KotlinDebug\n*F\n+ 1 MeasureScope.kt\nandroidx/compose/ui/layout/MeasureScope\n*L\n76#1:132\n76#1:135,2\n76#1:138\n76#1:133,2\n76#1:137\n*E\n"})
public interface m extends x2.o {

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"androidx/compose/ui/layout/m$a", "Lx2/e0;", "", "s", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Lx2/a;", "c", "Ljava/util/Map;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements x2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<x2.a, Integer> alignmentLines;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Function1<t0, Unit> rulers;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f5479e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ m f5480f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<v.a, Unit> f5481g;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i6, int i7, Map<x2.a, Integer> map, Function1<? super t0, Unit> function1, m mVar, Function1<? super v.a, Unit> function2) {
            this.f5479e = i6;
            this.f5480f = mVar;
            this.f5481g = function2;
            this.width = i6;
            this.height = i7;
            this.alignmentLines = map;
            this.rulers = function1;
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getHeight, reason: from getter */
        public int getF23475b() {
            return this.height;
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getWidth, reason: from getter */
        public int getF23474a() {
            return this.width;
        }

        @Override // x2.e0
        public Map<x2.a, Integer> q() {
            return this.alignmentLines;
        }

        @Override // x2.e0
        public Function1<t0, Unit> r() {
            return this.rulers;
        }

        @Override // x2.e0
        public void s() {
            m mVar = this.f5480f;
            if (mVar instanceof s0) {
                this.f5481g.invoke(((s0) mVar).getPlacementScope());
            } else {
                this.f5481g.invoke(new e0(this.f5479e, this.f5480f.getLayoutDirection(), this.f5480f.getDensity(), this.f5480f.getFontScale()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ x2.e0 Q0(m mVar, int i6, int i7, Map map, Function1 function1, Function1 function2, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i8 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map2 = map;
        if ((i8 & 8) != 0) {
            function1 = null;
        }
        return mVar.Z1(i6, i7, map2, function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ x2.e0 s1(m mVar, int i6, int i7, Map map, Function1 function1, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i8 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return mVar.E1(i6, i7, map, function1);
    }

    @NotNull
    default x2.e0 E1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @NotNull Function1<? super v.a, Unit> placementBlock) {
        return Z1(width, height, alignmentLines, null, placementBlock);
    }

    @NotNull
    default x2.e0 Z1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @Nullable Function1<? super t0, Unit> rulers, @NotNull Function1<? super v.a, Unit> placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            w2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(width, height, alignmentLines, rulers, this, placementBlock);
    }
}
