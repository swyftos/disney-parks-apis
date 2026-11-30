package p005k0;

import androidx.collection.j0;
import androidx.collection.s;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.a;
import x2.c0;
import x2.e0;
import x2.t0;
import x2.w0;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0010*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u000f*\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJM\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0096\u0001¢\u0006\u0004\b+\u0010,Jh\u0010/\u001a\u00020*2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0019\u0010.\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'\u0018\u00010%¢\u0006\u0002\b(2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0096\u0001¢\u0006\u0004\b/\u00100J\u0014\u00101\u001a\u00020\u0015*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b1\u0010\u0017J\u0014\u00102\u001a\u00020\u0015*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b2\u0010\u0012J\u0014\u00103\u001a\u00020\t*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00105\u001a\u00020\t*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b5\u00106R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u000b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u0014\u0010I\u001a\u00020F8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010O¨\u0006S"}, d2 = {"Lk0/i0;", "Lk0/h0;", "Landroidx/compose/ui/layout/m;", "Lk0/u;", "itemContentFactory", "Lx2/w0;", "subcomposeMeasureScope", "<init>", "(Lk0/u;Lx2/w0;)V", "", "index", "", "Lx2/c0;", "a2", "(I)Ljava/util/List;", "Lx3/v;", "Lx3/h;", "P", "(J)F", "v0", "(I)F", "", "w0", "(F)F", "V", "(F)J", "X0", "Lx3/k;", "Lh2/k;", "K0", "(J)J", "O", "width", "height", "", "Lx2/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Lx2/e0;", "E1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "Lx2/t0;", "rulers", "Z1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "T1", "v1", "r1", "(F)I", "Y1", "(J)I", "a", "Lk0/u;", "b", "Lx2/w0;", "Lk0/x;", "c", "Lk0/x;", "itemProvider", "Landroidx/collection/j0;", "Landroidx/compose/ui/layout/v;", "d", "Landroidx/collection/j0;", "placeablesCache", "e", "measurablesCache", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "", "m1", "()Z", "isLookingAhead", "getDensity", "()F", "density", "Q1", "fontScale", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class i0 implements h0, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u itemContentFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final w0 subcomposeMeasureScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x itemProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0<List<v>> placeablesCache = s.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0<List<c0>> measurablesCache = s.c();

    public i0(@NotNull u uVar, @NotNull w0 w0Var) {
        this.itemContentFactory = uVar;
        this.subcomposeMeasureScope = w0Var;
        this.itemProvider = (x) uVar.d().invoke();
    }

    @Override // androidx.compose.ui.layout.m
    @NotNull
    public e0 E1(int width, int height, @NotNull Map<a, Integer> alignmentLines, @NotNull Function1<? super v.a, Unit> placementBlock) {
        return this.subcomposeMeasureScope.E1(width, height, alignmentLines, placementBlock);
    }

    @Override // x3.d
    public long K0(long j6) {
        return this.subcomposeMeasureScope.K0(j6);
    }

    @Override // x3.d
    public long O(long j6) {
        return this.subcomposeMeasureScope.O(j6);
    }

    @Override // x3.l
    public float P(long j6) {
        return this.subcomposeMeasureScope.P(j6);
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.subcomposeMeasureScope.getFontScale();
    }

    @Override // x3.d
    public float T1(float f6) {
        return this.subcomposeMeasureScope.T1(f6);
    }

    @Override // x3.d
    public long V(float f6) {
        return this.subcomposeMeasureScope.V(f6);
    }

    @Override // x3.l
    public long X0(float f6) {
        return this.subcomposeMeasureScope.X0(f6);
    }

    @Override // x3.d
    public int Y1(long j6) {
        return this.subcomposeMeasureScope.Y1(j6);
    }

    @Override // androidx.compose.ui.layout.m
    @NotNull
    public e0 Z1(int width, int height, @NotNull Map<a, Integer> alignmentLines, @Nullable Function1<? super t0, Unit> rulers, @NotNull Function1<? super v.a, Unit> placementBlock) {
        return this.subcomposeMeasureScope.Z1(width, height, alignmentLines, rulers, placementBlock);
    }

    @Override // p005k0.h0
    @NotNull
    public List<c0> a2(int index) {
        List<c0> listB = this.measurablesCache.b(index);
        if (listB != null) {
            return listB;
        }
        Object objC = this.itemProvider.c(index);
        List<c0> listW0 = this.subcomposeMeasureScope.W0(objC, this.itemContentFactory.b(index, objC, this.itemProvider.e(index)));
        this.measurablesCache.r(index, listW0);
        return listW0;
    }

    @Override // x3.d
    public float getDensity() {
        return this.subcomposeMeasureScope.getDensity();
    }

    @Override // x2.o
    @NotNull
    public t getLayoutDirection() {
        return this.subcomposeMeasureScope.getLayoutDirection();
    }

    @Override // x2.o
    public boolean m1() {
        return this.subcomposeMeasureScope.m1();
    }

    @Override // x3.d
    public int r1(float f6) {
        return this.subcomposeMeasureScope.r1(f6);
    }

    @Override // x3.d
    public float v0(int i6) {
        return this.subcomposeMeasureScope.v0(i6);
    }

    @Override // x3.d
    public float v1(long j6) {
        return this.subcomposeMeasureScope.v1(j6);
    }

    @Override // x3.d
    public float w0(float f6) {
        return this.subcomposeMeasureScope.w0(f6);
    }
}
