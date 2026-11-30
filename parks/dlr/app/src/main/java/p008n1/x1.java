package p008n1;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0017\u0010'R6\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b!\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b%\u0010.R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b(\u0010*¨\u0006/"}, d2 = {"Ln1/x1;", "", "Ln1/u1;", "content", "parameter", "Ln1/p0;", "composition", "Ln1/a4;", "slotTable", "Ln1/b;", "anchor", "", "Lkotlin/Pair;", "Ln1/a3;", "invalidations", "Ln1/p2;", "locals", "nestedReferences", "<init>", "(Ln1/u1;Ljava/lang/Object;Ln1/p0;Ln1/a4;Ln1/b;Ljava/util/List;Ln1/p2;Ljava/util/List;)V", "", "j", "()V", "a", "Ln1/u1;", "c", "()Ln1/u1;", "b", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "Ln1/p0;", "()Ln1/p0;", "d", "Ln1/a4;", "h", "()Ln1/a4;", "e", "Ln1/b;", "()Ln1/b;", "f", "Ljava/util/List;", "()Ljava/util/List;", "i", "(Ljava/util/List;)V", "Ln1/p2;", "()Ln1/p2;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u1<Object> content;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Object parameter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 composition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a4 slotTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b anchor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private List<? extends Pair<a3, ? extends Object>> invalidations;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p2 locals;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final List<x1> nestedReferences;

    public x1(@NotNull u1<Object> u1Var, @Nullable Object obj, @NotNull p0 p0Var, @NotNull a4 a4Var, @NotNull b bVar, @NotNull List<? extends Pair<a3, ? extends Object>> list, @NotNull p2 p2Var, @Nullable List<x1> list2) {
        this.content = u1Var;
        this.parameter = obj;
        this.composition = p0Var;
        this.slotTable = a4Var;
        this.anchor = bVar;
        this.invalidations = list;
        this.locals = p2Var;
        this.nestedReferences = list2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getAnchor() {
        return this.anchor;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final p0 getComposition() {
        return this.composition;
    }

    @NotNull
    public final u1<Object> c() {
        return this.content;
    }

    @NotNull
    public final List<Pair<a3, Object>> d() {
        return this.invalidations;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final p2 getLocals() {
        return this.locals;
    }

    @Nullable
    public final List<x1> f() {
        return this.nestedReferences;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Object getParameter() {
        return this.parameter;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final a4 getSlotTable() {
        return this.slotTable;
    }

    public final void i(@NotNull List<? extends Pair<a3, ? extends Object>> list) {
        this.invalidations = list;
    }

    public final void j() {
        List<? extends Pair<a3, ? extends Object>> list = this.invalidations;
        p0 p0Var = this.composition;
        Intrinsics.checkNotNull(p0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        this.invalidations = CollectionsKt.plus(list, ((b0) p0Var).M(this.anchor));
    }
}
