package z;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005R+\u0010\u0016\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011\"\u0004\b\u0015\u0010\u0005¨\u0006\u0017"}, d2 = {"Lz/a1;", "S", "Lz/t2;", "initialState", "<init>", "(Ljava/lang/Object;)V", "Lz/h2;", "transition", "", "f", "(Lz/h2;)V", "g", "()V", "<set-?>", "b", "Lk1/o1;", "a", "()Ljava/lang/Object;", "d", "currentState", "c", "h", "targetState", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/MutableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n85#2:2172\n117#2,2:2173\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/MutableTransitionState\n*L\n168#1:2169\n168#1:2170,2\n180#1:2172\n180#1:2173,2\n*E\n"})
public final class a1<S> extends t2<S> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24045d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 currentState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 targetState;

    public a1(S s6) {
        super(null);
        this.currentState = androidx.compose.runtime.k0.d(s6, null, 2, null);
        this.targetState = androidx.compose.runtime.k0.d(s6, null, 2, null);
    }

    @Override // z.t2
    public S a() {
        return (S) this.currentState.getValue();
    }

    @Override // z.t2
    public S b() {
        return (S) this.targetState.getValue();
    }

    @Override // z.t2
    public void d(S s6) {
        this.currentState.setValue(s6);
    }

    @Override // z.t2
    public void f(h2<S> transition) {
    }

    @Override // z.t2
    public void g() {
    }

    public void h(S s6) {
        this.targetState.setValue(s6);
    }
}
