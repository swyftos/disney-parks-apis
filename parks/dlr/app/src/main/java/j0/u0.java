package j0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J_\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0011\u0010%\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lj0/u0;", "Lk0/m0;", "Lj0/t0;", "Lj0/x;", "itemProvider", "Lk0/h0;", "measureScope", "", "defaultMainAxisSpacing", "<init>", "(Lj0/x;Lk0/h0;I)V", "index", "lane", "span", "Lx3/b;", "constraints", "d", "(IIIJ)Lj0/t0;", "mainAxisSpacing", "e", "(IJIII)Lj0/t0;", "", "key", "contentType", "crossAxisSize", "", "Landroidx/compose/ui/layout/v;", "placeables", "c", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Lj0/t0;", "b", "Lj0/x;", "Lk0/h0;", "I", "Lk0/a0;", "g", "()Lk0/a0;", "keyIndexMap", "Landroidx/collection/p;", "f", "()Landroidx/collection/p;", "headerIndices", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridMeasuredItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,105:1\n97#2,4:106\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider\n*L\n67#1:106,4\n*E\n"})
public abstract class u0 extends p005k0.m0<t0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x itemProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p005k0.h0 measureScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int defaultMainAxisSpacing;

    public u0(@NotNull x xVar, @NotNull p005k0.h0 h0Var, int i6) {
        this.itemProvider = xVar;
        this.measureScope = h0Var;
        this.defaultMainAxisSpacing = i6;
    }

    @NotNull
    public abstract t0 c(int index, @NotNull Object key, @Nullable Object contentType, int crossAxisSize, int mainAxisSpacing, @NotNull List<? extends androidx.compose.ui.layout.v> placeables, long constraints, int lane, int span);

    @Override // p005k0.m0
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public t0 a(int index, int lane, int span, long constraints) {
        return e(index, constraints, lane, span, this.defaultMainAxisSpacing);
    }

    @NotNull
    public final t0 e(int index, long constraints, int lane, int span, int mainAxisSpacing) {
        int iM;
        Object objC = this.itemProvider.c(index);
        Object objE = this.itemProvider.e(index);
        List<androidx.compose.ui.layout.v> listB = b(this.measureScope, index, constraints);
        if (x3.b.j(constraints)) {
            iM = x3.b.n(constraints);
        } else {
            if (!x3.b.i(constraints)) {
                g0.e.a("does not have fixed height");
            }
            iM = x3.b.m(constraints);
        }
        return c(index, objC, objE, iM, mainAxisSpacing, listB, constraints, lane, span);
    }

    @NotNull
    public final androidx.collection.p f() {
        return this.itemProvider.d();
    }

    @NotNull
    public final p005k0.a0 g() {
        return this.itemProvider.a();
    }
}
