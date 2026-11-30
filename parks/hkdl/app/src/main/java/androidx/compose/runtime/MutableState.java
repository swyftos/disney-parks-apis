package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.l3;

/* JADX INFO: renamed from: androidx.compose.runtime.c0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001%B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR*\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Landroidx/compose/runtime/c0;", "T", "Lv1/a0;", "Lv1/n;", "value", "Lk1/l3;", "policy", "<init>", "(Ljava/lang/Object;Lk1/l3;)V", "Lv1/b0;", "", "t", "(Lv1/b0;)V", "previous", "current", "applied", "i", "(Lv1/b0;Lv1/b0;Lv1/b0;)Lv1/b0;", "", "toString", "()Ljava/lang/String;", "b", "Lk1/l3;", "()Lk1/l3;", "Landroidx/compose/runtime/c0$a;", "c", "Landroidx/compose/runtime/c0$a;", "next", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "getValue$annotations", "()V", "u", "()Lv1/b0;", "firstStateRecord", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotMutableStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n2474#2:338\n2391#2,2:339\n1893#2:341\n2393#2,4:343\n2474#2:349\n2474#2:350\n33#3:342\n1#4:347\n1#4:348\n*S KotlinDebug\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotMutableStateImpl\n*L\n144#1:338\n146#1:339,2\n146#1:341\n146#1:343,4\n189#1:349\n226#1:350\n146#1:342\n146#1:347\n*E\n"})
public class MutableState<T> extends v1.a0 implements v1.n<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l3<T> policy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a<T> next;

    /* JADX INFO: renamed from: androidx.compose.runtime.c0$a */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001b\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\u00028\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/c0$a;", "T", "Lv1/b0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "myValue", "<init>", "(JLjava/lang/Object;)V", "value", "", "c", "(Lv1/b0;)V", "j", "()Landroidx/compose/runtime/c0$a;", "k", "(J)Landroidx/compose/runtime/c0$a;", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "m", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a<T> extends v1.b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private T value;

        public a(long j6, T t6) {
            super(j6);
            this.value = t6;
        }

        @Override // v1.b0
        public void c(v1.b0 value) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.value = ((a) value).value;
        }

        @Override // v1.b0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a<T> d() {
            return new a<>(androidx.compose.runtime.snapshots.j.M().getSnapshotId(), this.value);
        }

        @Override // v1.b0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public a<T> e(long snapshotId) {
            return new a<>(androidx.compose.runtime.snapshots.j.M().getSnapshotId(), this.value);
        }

        public final T l() {
            return this.value;
        }

        public final void m(T t6) {
            this.value = t6;
        }
    }

    public MutableState(T t6, l3<T> l3Var) {
        this.policy = l3Var;
        androidx.compose.runtime.snapshots.g gVarM = androidx.compose.runtime.snapshots.j.M();
        a<T> aVar = new a<>(gVarM.getSnapshotId(), t6);
        if (!(gVarM instanceof androidx.compose.runtime.snapshots.a)) {
            aVar.h(new a(v1.i.c(1), t6));
        }
        this.next = aVar;
    }

    @Override // v1.n
    public l3<T> b() {
        return this.policy;
    }

    @Override // p008k1.o1, p008k1.n3
    public T getValue() {
        return (T) ((a) androidx.compose.runtime.snapshots.j.e0(this.next, this)).l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v1.z
    public v1.b0 i(v1.b0 previous, v1.b0 current, v1.b0 applied) {
        Intrinsics.checkNotNull(previous, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar = (a) previous;
        Intrinsics.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar2 = (a) current;
        Intrinsics.checkNotNull(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar3 = (a) applied;
        if (b().a(aVar2.l(), aVar3.l())) {
            return current;
        }
        Object objB = b().b(aVar.l(), aVar2.l(), aVar3.l());
        if (objB == null) {
            return null;
        }
        a aVarE = aVar3.e(aVar3.getSnapshotId());
        aVarE.m(objB);
        return aVarE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p008k1.o1
    public void setValue(T t6) {
        androidx.compose.runtime.snapshots.g gVarC;
        a aVar = (a) androidx.compose.runtime.snapshots.j.K(this.next);
        if (b().a(aVar.l(), t6)) {
            return;
        }
        a<T> aVar2 = this.next;
        synchronized (androidx.compose.runtime.snapshots.j.O()) {
            gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
            ((a) androidx.compose.runtime.snapshots.j.Z(aVar2, this, gVarC, aVar)).m(t6);
            Unit unit = Unit.INSTANCE;
        }
        androidx.compose.runtime.snapshots.j.X(gVarC, this);
    }

    @Override // v1.z
    public void t(v1.b0 value) {
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.next = (a) value;
    }

    public String toString() {
        return "MutableState(value=" + ((a) androidx.compose.runtime.snapshots.j.K(this.next)).l() + ")@" + hashCode();
    }

    @Override // v1.z
    /* JADX INFO: renamed from: u */
    public v1.b0 getFirstStateRecord() {
        return this.next;
    }
}
