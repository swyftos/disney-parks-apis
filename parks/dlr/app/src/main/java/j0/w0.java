package j0;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b!\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ;\u0010#\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lj0/w0;", "", "", "isVertical", "Lj0/e1;", "slots", "", "gridItemsCount", "spaceBetweenLines", "Lj0/u0;", "measuredItemProvider", "Lj0/i1;", "spanLayoutProvider", "<init>", "(ZLj0/e1;IILj0/u0;Lj0/i1;)V", "startSlot", "span", "Lx3/b;", "a", "(II)J", "index", "e", "(I)I", "lineIndex", "Lj0/v0;", "c", "(I)Lj0/v0;", "d", "", "Lj0/t0;", "items", "", "Lj0/c;", "spans", "mainAxisSpacing", "b", "(I[Lj0/t0;Ljava/util/List;I)Lj0/v0;", "Z", "Lj0/e1;", "I", "Lj0/u0;", "f", "Lj0/i1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridMeasuredLineProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredLineProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e1 slots;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int gridItemsCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int spaceBetweenLines;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u0 measuredItemProvider;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i1 spanLayoutProvider;

    public w0(boolean z5, @NotNull e1 e1Var, int i6, int i7, @NotNull u0 u0Var, @NotNull i1 i1Var) {
        this.isVertical = z5;
        this.slots = e1Var;
        this.gridItemsCount = i6;
        this.spaceBetweenLines = i7;
        this.measuredItemProvider = u0Var;
        this.spanLayoutProvider = i1Var;
    }

    public final long a(int startSlot, int span) {
        int i6;
        if (span == 1) {
            i6 = this.slots.getSizes()[startSlot];
        } else {
            int i7 = (span + startSlot) - 1;
            i6 = (this.slots.getPositions()[i7] + this.slots.getSizes()[i7]) - this.slots.getPositions()[startSlot];
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i6, 0);
        return this.isVertical ? x3.b.INSTANCE.e(iCoerceAtLeast) : x3.b.INSTANCE.d(iCoerceAtLeast);
    }

    @NotNull
    public abstract v0 b(int index, @NotNull t0[] items, @NotNull List<c> spans, int mainAxisSpacing);

    @NotNull
    public final v0 c(int lineIndex) {
        i1.c cVarD = this.spanLayoutProvider.d(lineIndex);
        int size = cVarD.b().size();
        int i6 = (size == 0 || cVarD.getFirstItemIndex() + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        t0[] t0VarArr = new t0[size];
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            int iD = c.d(cVarD.b().get(i8).getPackedValue());
            t0 t0VarE = this.measuredItemProvider.e(cVarD.getFirstItemIndex() + i8, a(i7, iD), i7, iD, i6);
            i7 += iD;
            Unit unit = Unit.INSTANCE;
            t0VarArr[i8] = t0VarE;
        }
        return b(lineIndex, t0VarArr, cVarD.b(), i6);
    }

    @NotNull
    public final v0 d(int lineIndex) {
        return c(lineIndex);
    }

    public final int e(int index) {
        i1 i1Var = this.spanLayoutProvider;
        return i1Var.k(index, i1Var.getSlotsPerLine());
    }
}
