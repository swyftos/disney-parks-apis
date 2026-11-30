package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p002c0.j1;
import p002c0.w0;
import p002c0.y1;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u00020\u0017*\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006B"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Lw2/z0;", "Landroidx/compose/foundation/gestures/s;", "Lc0/y1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "", "enabled", "reverseDirection", "Lc0/w0;", "flingBehavior", "Le0/m;", "interactionSource", "Lc0/s;", "bringIntoViewSpec", "<init>", "(Lc0/y1;Lc0/j1;Landroidx/compose/foundation/OverscrollEffect;ZZLc0/w0;Le0/m;Lc0/s;)V", "p", "()Landroidx/compose/foundation/gestures/s;", "node", "", "s", "(Landroidx/compose/foundation/gestures/s;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "e", "Lc0/y1;", "getState", "()Lc0/y1;", "f", "Lc0/j1;", "getOrientation", "()Lc0/j1;", "g", "Landroidx/compose/foundation/OverscrollEffect;", "getOverscrollEffect", "()Landroidx/compose/foundation/OverscrollEffect;", "h", "Z", "getEnabled", "()Z", "i", "getReverseDirection", "j", "Lc0/w0;", "getFlingBehavior", "()Lc0/w0;", "k", "Le0/m;", "getInteractionSource", "()Le0/m;", "l", "Lc0/s;", "getBringIntoViewSpec", "()Lc0/s;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ScrollableElement extends z0<s> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final y1 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final j1 orientation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseDirection;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final w0 flingBehavior;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final e0.m interactionSource;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final p002c0.s bringIntoViewSpec;

    public ScrollableElement(y1 y1Var, j1 j1Var, OverscrollEffect overscrollEffect, boolean z6, boolean z7, w0 w0Var, e0.m mVar, p002c0.s sVar) {
        this.state = y1Var;
        this.orientation = j1Var;
        this.overscrollEffect = overscrollEffect;
        this.enabled = z6;
        this.reverseDirection = z7;
        this.flingBehavior = w0Var;
        this.interactionSource = mVar;
        this.bringIntoViewSpec = sVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) other;
        return Intrinsics.areEqual(this.state, scrollableElement.state) && this.orientation == scrollableElement.orientation && Intrinsics.areEqual(this.overscrollEffect, scrollableElement.overscrollEffect) && this.enabled == scrollableElement.enabled && this.reverseDirection == scrollableElement.reverseDirection && Intrinsics.areEqual(this.flingBehavior, scrollableElement.flingBehavior) && Intrinsics.areEqual(this.interactionSource, scrollableElement.interactionSource) && Intrinsics.areEqual(this.bringIntoViewSpec, scrollableElement.bringIntoViewSpec);
    }

    public int hashCode() {
        int iHashCode = ((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        int iHashCode2 = (((((iHashCode + (overscrollEffect != null ? overscrollEffect.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.reverseDirection)) * 31;
        w0 w0Var = this.flingBehavior;
        int iHashCode3 = (iHashCode2 + (w0Var != null ? w0Var.hashCode() : 0)) * 31;
        e0.m mVar = this.interactionSource;
        int iHashCode4 = (iHashCode3 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        p002c0.s sVar = this.bringIntoViewSpec;
        return iHashCode4 + (sVar != null ? sVar.hashCode() : 0);
    }

    @Override // w2.z0
    public void m(androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("scrollable");
        y1Var.getProperties().a("orientation", this.orientation);
        y1Var.getProperties().a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, this.state);
        y1Var.getProperties().a("overscrollEffect", this.overscrollEffect);
        y1Var.getProperties().a("enabled", Boolean.valueOf(this.enabled));
        y1Var.getProperties().a("reverseDirection", Boolean.valueOf(this.reverseDirection));
        y1Var.getProperties().a("flingBehavior", this.flingBehavior);
        y1Var.getProperties().a("interactionSource", this.interactionSource);
        y1Var.getProperties().a("bringIntoViewSpec", this.bringIntoViewSpec);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public s i() {
        return new s(this.state, this.overscrollEffect, this.flingBehavior, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.bringIntoViewSpec);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(s node) {
        node.F3(this.state, this.orientation, this.overscrollEffect, this.enabled, this.reverseDirection, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
    }
}
