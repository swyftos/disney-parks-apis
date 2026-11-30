package androidx.compose.foundation;

import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0018*\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00103¨\u00064"}, d2 = {"Landroidx/compose/foundation/ScrollingContainerElement;", "Lw2/z0;", "Landroidx/compose/foundation/y2;", "Lc0/y1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "enabled", "reverseScrolling", "Lc0/w0;", "flingBehavior", "Le0/m;", "interactionSource", "Lc0/s;", "bringIntoViewSpec", "useLocalOverscrollFactory", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "<init>", "(Lc0/y1;Lc0/j1;ZZLc0/w0;Le0/m;Lc0/s;ZLandroidx/compose/foundation/OverscrollEffect;)V", "p", "()Landroidx/compose/foundation/y2;", "node", "", "s", "(Landroidx/compose/foundation/y2;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Lc0/y1;", "f", "Lc0/j1;", "g", "Z", "h", "i", "Lc0/w0;", "j", "Le0/m;", "k", "Lc0/s;", "l", "Landroidx/compose/foundation/OverscrollEffect;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ScrollingContainerElement extends w2.z0<y2> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p002c0.y1 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p002c0.j1 orientation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseScrolling;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p002c0.w0 flingBehavior;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final e0.m interactionSource;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final p002c0.s bringIntoViewSpec;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean useLocalOverscrollFactory;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final OverscrollEffect overscrollEffect;

    public ScrollingContainerElement(p002c0.y1 y1Var, p002c0.j1 j1Var, boolean z6, boolean z7, p002c0.w0 w0Var, e0.m mVar, p002c0.s sVar, boolean z8, OverscrollEffect overscrollEffect) {
        this.state = y1Var;
        this.orientation = j1Var;
        this.enabled = z6;
        this.reverseScrolling = z7;
        this.flingBehavior = w0Var;
        this.interactionSource = mVar;
        this.bringIntoViewSpec = sVar;
        this.useLocalOverscrollFactory = z8;
        this.overscrollEffect = overscrollEffect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ScrollingContainerElement.class != other.getClass()) {
            return false;
        }
        ScrollingContainerElement scrollingContainerElement = (ScrollingContainerElement) other;
        return Intrinsics.areEqual(this.state, scrollingContainerElement.state) && this.orientation == scrollingContainerElement.orientation && this.enabled == scrollingContainerElement.enabled && this.reverseScrolling == scrollingContainerElement.reverseScrolling && Intrinsics.areEqual(this.flingBehavior, scrollingContainerElement.flingBehavior) && Intrinsics.areEqual(this.interactionSource, scrollingContainerElement.interactionSource) && Intrinsics.areEqual(this.bringIntoViewSpec, scrollingContainerElement.bringIntoViewSpec) && this.useLocalOverscrollFactory == scrollingContainerElement.useLocalOverscrollFactory && Intrinsics.areEqual(this.overscrollEffect, scrollingContainerElement.overscrollEffect);
    }

    public int hashCode() {
        int iHashCode = ((((((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.reverseScrolling)) * 31;
        p002c0.w0 w0Var = this.flingBehavior;
        int iHashCode2 = (iHashCode + (w0Var != null ? w0Var.hashCode() : 0)) * 31;
        e0.m mVar = this.interactionSource;
        int iHashCode3 = (iHashCode2 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        p002c0.s sVar = this.bringIntoViewSpec;
        int iHashCode4 = (((iHashCode3 + (sVar != null ? sVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.useLocalOverscrollFactory)) * 31;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        return iHashCode4 + (overscrollEffect != null ? overscrollEffect.hashCode() : 0);
    }

    @Override // w2.z0
    public void m(androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("scrollingContainer");
        y1Var.getProperties().a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, this.state);
        y1Var.getProperties().a("orientation", this.orientation);
        y1Var.getProperties().a("enabled", Boolean.valueOf(this.enabled));
        y1Var.getProperties().a("reverseScrolling", Boolean.valueOf(this.reverseScrolling));
        y1Var.getProperties().a("flingBehavior", this.flingBehavior);
        y1Var.getProperties().a("interactionSource", this.interactionSource);
        y1Var.getProperties().a("bringIntoViewSpec", this.bringIntoViewSpec);
        y1Var.getProperties().a("useLocalOverscrollFactory", Boolean.valueOf(this.useLocalOverscrollFactory));
        y1Var.getProperties().a("overscrollEffect", this.overscrollEffect);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public y2 i() {
        return new y2(this.state, this.orientation, this.enabled, this.reverseScrolling, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec, this.useLocalOverscrollFactory, this.overscrollEffect);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(y2 node) {
        node.X2(this.state, this.orientation, this.useLocalOverscrollFactory, this.overscrollEffect, this.enabled, this.reverseScrolling, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
    }
}
