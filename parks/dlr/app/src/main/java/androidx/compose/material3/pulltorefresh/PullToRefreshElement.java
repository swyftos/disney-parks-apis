package androidx.compose.material3.pulltorefresh;

import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l1.q;
import l1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;
import z2.z0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0006*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0004\u0010 R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshElement;", "Lz2/z0;", "Ll1/q;", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "enabled", "Ll1/r;", "state", "Lx3/h;", "threshold", "<init>", "(ZLkotlin/jvm/functions/Function0;ZLl1/r;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "m", "()Ll1/q;", "node", "r", "(Ll1/q;)V", "Landroidx/compose/ui/platform/y1;", "k", "(Landroidx/compose/ui/platform/y1;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Z", "()Z", "f", "Lkotlin/jvm/functions/Function0;", "getOnRefresh", "()Lkotlin/jvm/functions/Function0;", "g", "getEnabled", "h", "Ll1/r;", "getState", "()Ll1/r;", "i", "F", "getThreshold-D9Ej5fM", "()F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PullToRefreshElement extends z0<q> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isRefreshing;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> onRefresh;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r state;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final float threshold;

    public /* synthetic */ PullToRefreshElement(boolean z5, Function0 function0, boolean z6, r rVar, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, function0, z6, rVar, f6);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PullToRefreshElement)) {
            return false;
        }
        PullToRefreshElement pullToRefreshElement = (PullToRefreshElement) other;
        return this.isRefreshing == pullToRefreshElement.isRefreshing && this.enabled == pullToRefreshElement.enabled && this.onRefresh == pullToRefreshElement.onRefresh && Intrinsics.areEqual(this.state, pullToRefreshElement.state) && h.j(this.threshold, pullToRefreshElement.threshold);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isRefreshing) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.onRefresh.hashCode()) * 31) + this.state.hashCode()) * 31) + h.k(this.threshold);
    }

    @Override // z2.z0
    public void k(@NotNull y1 y1Var) {
        y1Var.d("PullToRefreshModifierNode");
        y1Var.getProperties().a("isRefreshing", Boolean.valueOf(this.isRefreshing));
        y1Var.getProperties().a("onRefresh", this.onRefresh);
        y1Var.getProperties().a("enabled", Boolean.valueOf(this.enabled));
        y1Var.getProperties().a("state", this.state);
        y1Var.getProperties().a("threshold", h.e(this.threshold));
    }

    @Override // z2.z0
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public q f() {
        return new q(this.isRefreshing, this.onRefresh, this.enabled, this.state, this.threshold, null);
    }

    @Override // z2.z0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void l(@NotNull q node) {
        node.l3(this.onRefresh);
        node.k3(this.enabled);
        node.n3(this.state);
        node.o3(this.threshold);
        boolean isRefreshing = node.getIsRefreshing();
        boolean z5 = this.isRefreshing;
        if (isRefreshing != z5) {
            node.m3(z5);
            node.q3();
        }
    }

    private PullToRefreshElement(boolean z5, Function0<Unit> function0, boolean z6, r rVar, float f6) {
        this.isRefreshing = z5;
        this.onRefresh = function0;
        this.enabled = z6;
        this.state = rVar;
        this.threshold = f6;
    }
}
