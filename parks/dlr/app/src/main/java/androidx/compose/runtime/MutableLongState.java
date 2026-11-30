package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.a2;
import p008n1.i4;
import p008n1.j4;
import y1.a0;
import y1.b0;
import y1.i;
import y1.n;

/* JADX INFO: renamed from: androidx.compose.runtime.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\"B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0007R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010 ¨\u0006#"}, d2 = {"Landroidx/compose/runtime/f;", "Ly1/a0;", "Ln1/a2;", "Ly1/n;", "", "value", "<init>", "(J)V", "Ly1/b0;", "", "v", "(Ly1/b0;)V", "previous", "current", "applied", "k", "(Ly1/b0;Ly1/b0;Ly1/b0;)Ly1/b0;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/f$a;", "b", "Landroidx/compose/runtime/f$a;", "next", "s", "()Ly1/b0;", "firstStateRecord", "d", "()J", "x", "longValue", "Ln1/i4;", "()Ln1/i4;", "policy", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotLongState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotMutableLongStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n2474#2:193\n2391#2,2:194\n1893#2:196\n2393#2,4:198\n2474#2:203\n33#3:197\n1#4:202\n*S KotlinDebug\n*F\n+ 1 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotMutableLongStateImpl\n*L\n144#1:193\n146#1:194,2\n146#1:196\n146#1:198,4\n178#1:203\n146#1:197\n146#1:202\n*E\n"})
public class MutableLongState extends a0 implements a2, n<Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private a next;

    /* JADX INFO: renamed from: androidx.compose.runtime.f$a */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/f$a;", "Ly1/b0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "value", "<init>", "(JJ)V", "", "c", "(Ly1/b0;)V", "d", "()Ly1/b0;", "e", "(J)Ly1/b0;", "J", "j", "()J", "k", "(J)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private long value;

        public a(long j6, long j7) {
            super(j6);
            this.value = j7;
        }

        @Override // y1.b0
        public void c(@NotNull b0 value) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.value = ((a) value).value;
        }

        @Override // y1.b0
        @NotNull
        public b0 d() {
            return e(j.M().getSnapshotId());
        }

        @Override // y1.b0
        @NotNull
        public b0 e(long snapshotId) {
            return new a(snapshotId, this.value);
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getValue() {
            return this.value;
        }

        public final void k(long j6) {
            this.value = j6;
        }
    }

    public MutableLongState(long j6) {
        androidx.compose.runtime.snapshots.g gVarM = j.M();
        a aVar = new a(gVarM.getSnapshotId(), j6);
        if (!(gVarM instanceof androidx.compose.runtime.snapshots.a)) {
            aVar.h(new a(i.c(1), j6));
        }
        this.next = aVar;
    }

    @Override // y1.n
    @NotNull
    public i4<Long> b() {
        return j4.q();
    }

    @Override // p008n1.a2, p008n1.q1
    public long d() {
        return ((a) j.e0(this.next, this)).getValue();
    }

    @Override // y1.z
    @Nullable
    public b0 k(@NotNull b0 previous, @NotNull b0 current, @NotNull b0 applied) {
        Intrinsics.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        Intrinsics.checkNotNull(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((a) current).getValue() == ((a) applied).getValue()) {
            return current;
        }
        return null;
    }

    @Override // y1.z
    @NotNull
    /* JADX INFO: renamed from: s */
    public b0 getFirstStateRecord() {
        return this.next;
    }

    @NotNull
    public String toString() {
        return "MutableLongState(value=" + ((a) j.K(this.next)).getValue() + ")@" + hashCode();
    }

    @Override // y1.z
    public void v(@NotNull b0 value) {
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.next = (a) value;
    }

    @Override // p008n1.a2
    public void x(long j6) {
        androidx.compose.runtime.snapshots.g gVarC;
        a aVar = (a) j.K(this.next);
        if (aVar.getValue() != j6) {
            a aVar2 = this.next;
            synchronized (j.O()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                ((a) j.Z(aVar2, this, gVarC, aVar)).k(j6);
                Unit unit = Unit.INSTANCE;
            }
            j.X(gVarC, this);
        }
    }
}
