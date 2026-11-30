package p008k1;

import androidx.compose.runtime.e;
import androidx.compose.runtime.p;
import androidx.compose.runtime.t;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0017\u0010'R6\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b!\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b%\u0010.R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b(\u0010*¨\u0006/"}, d2 = {"Lk1/k1;", "", "Lk1/h1;", "content", "parameter", "Lk1/j0;", "composition", "Landroidx/compose/runtime/t;", "slotTable", "Lk1/b;", "anchor", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/p;", "invalidations", "Lk1/a2;", "locals", "nestedReferences", "<init>", "(Lk1/h1;Ljava/lang/Object;Lk1/j0;Landroidx/compose/runtime/t;Lk1/b;Ljava/util/List;Lk1/a2;Ljava/util/List;)V", "", "j", "()V", "a", "Lk1/h1;", "c", "()Lk1/h1;", "b", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "Lk1/j0;", "()Lk1/j0;", "d", "Landroidx/compose/runtime/t;", "h", "()Landroidx/compose/runtime/t;", "e", "Lk1/b;", "()Lk1/b;", "f", "Ljava/util/List;", "()Ljava/util/List;", "i", "(Ljava/util/List;)V", "Lk1/a2;", "()Lk1/a2;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h1<Object> content;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object parameter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final j0 composition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final t slotTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final b anchor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<? extends Pair<p, ? extends Object>> invalidations;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final a2 locals;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<k1> nestedReferences;

    public k1(h1<Object> h1Var, Object obj, j0 j0Var, t tVar, b bVar, List<? extends Pair<p, ? extends Object>> list, a2 a2Var, List<k1> list2) {
        this.content = h1Var;
        this.parameter = obj;
        this.composition = j0Var;
        this.slotTable = tVar;
        this.anchor = bVar;
        this.invalidations = list;
        this.locals = a2Var;
        this.nestedReferences = list2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final j0 getComposition() {
        return this.composition;
    }

    public final h1<Object> c() {
        return this.content;
    }

    public final List<Pair<p, Object>> d() {
        return this.invalidations;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final a2 getLocals() {
        return this.locals;
    }

    public final List<k1> f() {
        return this.nestedReferences;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Object getParameter() {
        return this.parameter;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final t getSlotTable() {
        return this.slotTable;
    }

    public final void i(List<? extends Pair<p, ? extends Object>> list) {
        this.invalidations = list;
    }

    public final void j() {
        List<? extends Pair<p, ? extends Object>> list = this.invalidations;
        j0 j0Var = this.composition;
        Intrinsics.checkNotNull(j0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        this.invalidations = CollectionsKt.plus(list, ((e) j0Var).M(this.anchor));
    }
}
