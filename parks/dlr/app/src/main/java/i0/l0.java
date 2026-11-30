package i0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0017\u0010&\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010.\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Li0/l0;", "Lk0/m0;", "Li0/k0;", "Lx3/b;", "constraints", "", "isVertical", "Li0/t;", "itemProvider", "Lk0/h0;", "measureScope", "<init>", "(JZLi0/t;Lk0/h0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "index", "lane", "span", "d", "(IIIJ)Li0/k0;", "e", "(IJ)Li0/k0;", "", "j", "(I)V", "", "key", "contentType", "", "Landroidx/compose/ui/layout/v;", "placeables", "c", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Li0/k0;", "b", "Li0/t;", "Lk0/h0;", "J", "g", "()J", "childConstraints", "Lk0/a0;", "i", "()Lk0/a0;", "keyIndexMap", "Landroidx/collection/p;", "h", "()Landroidx/collection/p;", "headerIndexes", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class l0 extends p005k0.m0<k0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t itemProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p005k0.h0 measureScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long childConstraints;

    public /* synthetic */ l0(long j6, boolean z5, t tVar, p005k0.h0 h0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, z5, tVar, h0Var);
    }

    public static /* synthetic */ k0 f(l0 l0Var, int i6, long j6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw");
        }
        if ((i7 & 2) != 0) {
            j6 = l0Var.childConstraints;
        }
        return l0Var.e(i6, j6);
    }

    @NotNull
    public abstract k0 c(int index, @NotNull Object key, @Nullable Object contentType, @NotNull List<? extends androidx.compose.ui.layout.v> placeables, long constraints);

    @Override // p005k0.m0
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public k0 a(int index, int lane, int span, long constraints) {
        return e(index, constraints);
    }

    @NotNull
    public final k0 e(int index, long constraints) {
        return c(index, this.itemProvider.c(index), this.itemProvider.e(index), b(this.measureScope, index, constraints), constraints);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getChildConstraints() {
        return this.childConstraints;
    }

    @NotNull
    public final androidx.collection.p h() {
        return this.itemProvider.d();
    }

    @NotNull
    public final p005k0.a0 i() {
        return this.itemProvider.a();
    }

    public final void j(int index) {
        this.measureScope.a2(index);
    }

    private l0(long j6, boolean z5, t tVar, p005k0.h0 h0Var) {
        this.itemProvider = tVar;
        this.measureScope = h0Var;
        this.childConstraints = x3.c.b(0, z5 ? x3.b.l(j6) : Integer.MAX_VALUE, 0, z5 ? Integer.MAX_VALUE : x3.b.k(j6), 5, null);
    }
}
