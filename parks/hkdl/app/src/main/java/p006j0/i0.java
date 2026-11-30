package p006j0;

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
import u2.a;
import u2.c0;
import u2.e0;
import u2.t0;
import u2.w0;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0010*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u000f*\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJM\u0010+\u001a\u00020*2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0096\u0001¢\u0006\u0004\b+\u0010,Jh\u0010/\u001a\u00020*2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0019\u0010.\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'\u0018\u00010%¢\u0006\u0002\b(2\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0096\u0001¢\u0006\u0004\b/\u00100J\u0014\u00101\u001a\u00020\u0015*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b1\u0010\u0017J\u0014\u00102\u001a\u00020\u0015*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b2\u0010\u0012J\u0014\u00103\u001a\u00020\t*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00105\u001a\u00020\t*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b5\u00106R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u000b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u0014\u0010I\u001a\u00020F8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u00158\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010O¨\u0006S"}, d2 = {"Lj0/i0;", "Lj0/h0;", "Landroidx/compose/ui/layout/m;", "Lj0/u;", "itemContentFactory", "Lu2/w0;", "subcomposeMeasureScope", "<init>", "(Lj0/u;Lu2/w0;)V", "", "index", "", "Lu2/c0;", "c2", "(I)Ljava/util/List;", "Lu3/v;", "Lu3/h;", "M", "(J)F", "z0", "(I)F", "", "A0", "(F)F", "Q", "(F)J", "V0", "Lu3/k;", "Le2/k;", "J0", "(J)J", "L", "width", "height", "", "Lu2/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Lu2/e0;", "E1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "Lu2/t0;", "rulers", "b2", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "V1", "u1", "o1", "(F)I", "Z1", "(J)I", "a", "Lj0/u;", "b", "Lu2/w0;", "Lj0/x;", "c", "Lj0/x;", "itemProvider", "Landroidx/collection/j0;", "Landroidx/compose/ui/layout/v;", "d", "Landroidx/collection/j0;", "placeablesCache", "e", "measurablesCache", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "", "i1", "()Z", "isLookingAhead", "getDensity", "()F", "density", "R1", "fontScale", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class i0 implements h0, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u itemContentFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final w0 subcomposeMeasureScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final x itemProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final j0<List<v>> placeablesCache = s.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final j0<List<c0>> measurablesCache = s.c();

    public i0(u uVar, w0 w0Var) {
        this.itemContentFactory = uVar;
        this.subcomposeMeasureScope = w0Var;
        this.itemProvider = (x) uVar.d().invoke();
    }

    @Override // u3.d
    public float A0(float f6) {
        return this.subcomposeMeasureScope.A0(f6);
    }

    @Override // androidx.compose.ui.layout.m
    public e0 E1(int width, int height, Map<a, Integer> alignmentLines, Function1<? super v.a, Unit> placementBlock) {
        return this.subcomposeMeasureScope.E1(width, height, alignmentLines, placementBlock);
    }

    @Override // u3.d
    public long J0(long j6) {
        return this.subcomposeMeasureScope.J0(j6);
    }

    @Override // u3.d
    public long L(long j6) {
        return this.subcomposeMeasureScope.L(j6);
    }

    @Override // u3.l
    public float M(long j6) {
        return this.subcomposeMeasureScope.M(j6);
    }

    @Override // u3.d
    public long Q(float f6) {
        return this.subcomposeMeasureScope.Q(f6);
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.subcomposeMeasureScope.getFontScale();
    }

    @Override // u3.l
    public long V0(float f6) {
        return this.subcomposeMeasureScope.V0(f6);
    }

    @Override // u3.d
    public float V1(float f6) {
        return this.subcomposeMeasureScope.V1(f6);
    }

    @Override // u3.d
    public int Z1(long j6) {
        return this.subcomposeMeasureScope.Z1(j6);
    }

    @Override // androidx.compose.ui.layout.m
    public e0 b2(int width, int height, Map<a, Integer> alignmentLines, Function1<? super t0, Unit> rulers, Function1<? super v.a, Unit> placementBlock) {
        return this.subcomposeMeasureScope.b2(width, height, alignmentLines, rulers, placementBlock);
    }

    @Override // p006j0.h0
    public List<c0> c2(int index) {
        List<c0> listB = this.measurablesCache.b(index);
        if (listB != null) {
            return listB;
        }
        Object objC = this.itemProvider.c(index);
        List<c0> listU0 = this.subcomposeMeasureScope.U0(objC, this.itemContentFactory.b(index, objC, this.itemProvider.e(index)));
        this.measurablesCache.r(index, listU0);
        return listU0;
    }

    @Override // u3.d
    public float getDensity() {
        return this.subcomposeMeasureScope.getDensity();
    }

    @Override // u2.o
    public t getLayoutDirection() {
        return this.subcomposeMeasureScope.getLayoutDirection();
    }

    @Override // u2.o
    public boolean i1() {
        return this.subcomposeMeasureScope.i1();
    }

    @Override // u3.d
    public int o1(float f6) {
        return this.subcomposeMeasureScope.o1(f6);
    }

    @Override // u3.d
    public float u1(long j6) {
        return this.subcomposeMeasureScope.u1(j6);
    }

    @Override // u3.d
    public float z0(int i6) {
        return this.subcomposeMeasureScope.z0(i6);
    }
}
