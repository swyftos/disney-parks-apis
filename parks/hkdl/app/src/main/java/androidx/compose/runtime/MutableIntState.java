package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.l3;
import p008k1.m1;

/* JADX INFO: renamed from: androidx.compose.runtime.a0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\"B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0007R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010 ¨\u0006#"}, d2 = {"Landroidx/compose/runtime/a0;", "Lv1/a0;", "Lk1/m1;", "Lv1/n;", "", "value", "<init>", "(I)V", "Lv1/b0;", "", "t", "(Lv1/b0;)V", "previous", "current", "applied", "i", "(Lv1/b0;Lv1/b0;Lv1/b0;)Lv1/b0;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/a0$a;", "b", "Landroidx/compose/runtime/a0$a;", "next", "u", "()Lv1/b0;", "firstStateRecord", "c", "()I", "g", "intValue", "Lk1/l3;", "()Lk1/l3;", "policy", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotIntState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotMutableIntStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n2474#2:200\n2391#2,2:201\n1893#2:203\n2393#2,4:205\n2474#2:210\n2474#2:211\n33#3:204\n1#4:209\n*S KotlinDebug\n*F\n+ 1 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotMutableIntStateImpl\n*L\n147#1:200\n149#1:201,2\n149#1:203\n149#1:205,4\n181#1:210\n185#1:211\n149#1:204\n149#1:209\n*E\n"})
public class MutableIntState extends v1.a0 implements m1, v1.n<Integer> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a next;

    /* JADX INFO: renamed from: androidx.compose.runtime.a0$a */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/a0$a;", "Lv1/b0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "", "value", "<init>", "(JI)V", "", "c", "(Lv1/b0;)V", "d", "()Lv1/b0;", "e", "(J)Lv1/b0;", "I", "j", "()I", "k", "(I)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a extends v1.b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int value;

        public a(long j6, int i6) {
            super(j6);
            this.value = i6;
        }

        @Override // v1.b0
        public void c(v1.b0 value) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.value = ((a) value).value;
        }

        @Override // v1.b0
        public v1.b0 d() {
            return e(androidx.compose.runtime.snapshots.j.M().getSnapshotId());
        }

        @Override // v1.b0
        public v1.b0 e(long snapshotId) {
            return new a(snapshotId, this.value);
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        public final void k(int i6) {
            this.value = i6;
        }
    }

    public MutableIntState(int i6) {
        androidx.compose.runtime.snapshots.g gVarM = androidx.compose.runtime.snapshots.j.M();
        a aVar = new a(gVarM.getSnapshotId(), i6);
        if (!(gVarM instanceof androidx.compose.runtime.snapshots.a)) {
            aVar.h(new a(v1.i.c(1), i6));
        }
        this.next = aVar;
    }

    @Override // v1.n
    public l3<Integer> b() {
        return d0.q();
    }

    @Override // p008k1.m1, p008k1.v0
    public int c() {
        return ((a) androidx.compose.runtime.snapshots.j.e0(this.next, this)).getValue();
    }

    @Override // p008k1.m1
    public void g(int i6) {
        androidx.compose.runtime.snapshots.g gVarC;
        a aVar = (a) androidx.compose.runtime.snapshots.j.K(this.next);
        if (aVar.getValue() != i6) {
            a aVar2 = this.next;
            synchronized (androidx.compose.runtime.snapshots.j.O()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                ((a) androidx.compose.runtime.snapshots.j.Z(aVar2, this, gVarC, aVar)).k(i6);
                Unit unit = Unit.INSTANCE;
            }
            androidx.compose.runtime.snapshots.j.X(gVarC, this);
        }
    }

    @Override // v1.z
    public v1.b0 i(v1.b0 previous, v1.b0 current, v1.b0 applied) {
        Intrinsics.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        Intrinsics.checkNotNull(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((a) current).getValue() == ((a) applied).getValue()) {
            return current;
        }
        return null;
    }

    @Override // v1.z
    public void t(v1.b0 value) {
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.next = (a) value;
    }

    public String toString() {
        return "MutableIntState(value=" + ((a) androidx.compose.runtime.snapshots.j.K(this.next)).getValue() + ")@" + hashCode();
    }

    @Override // v1.z
    /* JADX INFO: renamed from: u */
    public v1.b0 getFirstStateRecord() {
        return this.next;
    }
}
