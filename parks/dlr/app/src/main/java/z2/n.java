package z2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001e"}, d2 = {"Lz2/n;", "", "", "extraAssertions", "<init>", "(Z)V", "Landroidx/collection/p0;", "Lz2/j0;", "f", "()Landroidx/collection/p0;", "node", "b", "(Lz2/j0;)Z", "", "a", "(Lz2/j0;)V", "e", "d", "()Lz2/j0;", "c", "()Z", "", "toString", "()Ljava/lang/String;", "Z", "Landroidx/collection/p0;", "mapOfOriginalDepth", "Lz2/f2;", "Lz2/f2;", "set", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthSortedSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n*L\n1#1,265:1\n107#1:287\n57#2,4:266\n57#2,4:270\n57#2,4:274\n57#2,4:278\n57#2,4:283\n438#3:282\n*S KotlinDebug\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n*L\n99#1:287\n55#1:266,4\n63#1:270,4\n70#1:274,4\n77#1:278,4\n84#1:283,4\n81#1:282\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean extraAssertions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.collection.p0<j0> mapOfOriginalDepth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f2<j0> set = new f2<>(o.f23420a);

    public n(boolean z5) {
        this.extraAssertions = z5;
    }

    private final androidx.collection.p0<j0> f() {
        if (this.mapOfOriginalDepth == null) {
            this.mapOfOriginalDepth = androidx.collection.z0.b();
        }
        androidx.collection.p0<j0> p0Var = this.mapOfOriginalDepth;
        Intrinsics.checkNotNull(p0Var);
        return p0Var;
    }

    public final void a(@NotNull j0 node) {
        if (!node.t()) {
            w2.a.b("DepthSortedSet.add called on an unattached node");
        }
        if (this.extraAssertions) {
            androidx.collection.p0<j0> p0VarF = f();
            int iE = p0VarF.e(node, Integer.MAX_VALUE);
            if (iE == Integer.MAX_VALUE) {
                p0VarF.u(node, node.getDepth());
            } else {
                if (!(iE == node.getDepth())) {
                    w2.a.b("invalid node depth");
                }
            }
        }
        this.set.add(node);
    }

    public final boolean b(@NotNull j0 node) {
        boolean zContains = this.set.contains(node);
        if (this.extraAssertions) {
            if (!(zContains == f().a(node))) {
                w2.a.b("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final boolean c() {
        return this.set.isEmpty();
    }

    @NotNull
    public final j0 d() {
        j0 j0VarFirst = this.set.first();
        e(j0VarFirst);
        return j0VarFirst;
    }

    public final boolean e(@NotNull j0 node) {
        if (!node.t()) {
            w2.a.b("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.set.remove(node);
        if (this.extraAssertions) {
            androidx.collection.p0<j0> p0VarF = f();
            if (p0VarF.a(node)) {
                int iC = p0VarF.c(node);
                p0VarF.r(node);
                if (!(iC == (zRemove ? node.getDepth() : Integer.MAX_VALUE))) {
                    w2.a.b("invalid node depth");
                }
            }
        }
        return zRemove;
    }

    @NotNull
    public String toString() {
        return this.set.toString();
    }
}
