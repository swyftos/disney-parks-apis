package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.ui.platform.y1;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import p002c0.j1;
import p002c0.v0;
import q2.PointerInputChange;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018Bµ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012<\u0010\u0016\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u0015\u0012<\u0010\u0019\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020\u0013*\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100RJ\u0010\u0016\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105RJ\u0010\u0019\u001a8\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f¢\u0006\u0002\b\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00100¨\u00069"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "Lw2/z0;", "Landroidx/compose/foundation/gestures/o;", "Lc0/v0;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "enabled", "Le0/m;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lkotlinx/coroutines/p0;", "Le2/e;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStarted", "", "velocity", "onDragStopped", "reverseDirection", "<init>", "(Lc0/v0;Lc0/j1;ZLe0/m;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "t", "()Landroidx/compose/foundation/gestures/o;", "node", "v", "(Landroidx/compose/foundation/gestures/o;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "e", "Lc0/v0;", "f", "Lc0/j1;", "g", "Z", "h", "Le0/m;", "i", "j", "Lkotlin/jvm/functions/Function3;", "k", "l", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DraggableElement extends z0<o> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Function1<PointerInputChange, Boolean> f2962n = new Function1() { // from class: c0.s0
        public final Object invoke(Object obj) {
            return Boolean.valueOf(DraggableElement.s((PointerInputChange) obj));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final v0 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final j1 orientation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final e0.m interactionSource;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean startDragImmediately;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Function3<p0, e2.e, Continuation<? super Unit>, Object> onDragStarted;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Function3<p0, Float, Continuation<? super Unit>, Object> onDragStopped;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseDirection;

    public DraggableElement(v0 v0Var, j1 j1Var, boolean z6, e0.m mVar, boolean z7, Function3<? super p0, ? super e2.e, ? super Continuation<? super Unit>, ? extends Object> function3, Function3<? super p0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function4, boolean z8) {
        this.state = v0Var;
        this.orientation = j1Var;
        this.enabled = z6;
        this.interactionSource = mVar;
        this.startDragImmediately = z7;
        this.onDragStarted = function3;
        this.onDragStopped = function4;
        this.reverseDirection = z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(PointerInputChange pointerInputChange) {
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || DraggableElement.class != other.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) other;
        return Intrinsics.areEqual(this.state, draggableElement.state) && this.orientation == draggableElement.orientation && this.enabled == draggableElement.enabled && Intrinsics.areEqual(this.interactionSource, draggableElement.interactionSource) && this.startDragImmediately == draggableElement.startDragImmediately && Intrinsics.areEqual(this.onDragStarted, draggableElement.onDragStarted) && Intrinsics.areEqual(this.onDragStopped, draggableElement.onDragStopped) && this.reverseDirection == draggableElement.reverseDirection;
    }

    public int hashCode() {
        int iHashCode = ((((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        e0.m mVar = this.interactionSource;
        return ((((((((iHashCode + (mVar != null ? mVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.startDragImmediately)) * 31) + this.onDragStarted.hashCode()) * 31) + this.onDragStopped.hashCode()) * 31) + Boolean.hashCode(this.reverseDirection);
    }

    @Override // w2.z0
    public void m(y1 y1Var) {
        y1Var.d("draggable");
        y1Var.getProperties().a("orientation", this.orientation);
        y1Var.getProperties().a("enabled", Boolean.valueOf(this.enabled));
        y1Var.getProperties().a("reverseDirection", Boolean.valueOf(this.reverseDirection));
        y1Var.getProperties().a("interactionSource", this.interactionSource);
        y1Var.getProperties().a("startDragImmediately", Boolean.valueOf(this.startDragImmediately));
        y1Var.getProperties().a("onDragStarted", this.onDragStarted);
        y1Var.getProperties().a("onDragStopped", this.onDragStopped);
        y1Var.getProperties().a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, this.state);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public o i() {
        return new o(this.state, f2962n, this.orientation, this.enabled, this.interactionSource, this.startDragImmediately, this.onDragStarted, this.onDragStopped, this.reverseDirection);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void o(o node) {
        node.z3(this.state, f2962n, this.orientation, this.enabled, this.interactionSource, this.startDragImmediately, this.onDragStarted, this.onDragStopped, this.reverseDirection);
    }
}
