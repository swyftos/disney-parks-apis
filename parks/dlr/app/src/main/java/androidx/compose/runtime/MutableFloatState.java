package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.i4;
import p008n1.j4;
import p008n1.y1;
import y1.a0;
import y1.b0;
import y1.i;
import y1.n;

/* JADX INFO: renamed from: androidx.compose.runtime.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0007R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/runtime/d;", "Ly1/a0;", "Ln1/y1;", "Ly1/n;", "", "value", "<init>", "(F)V", "Ly1/b0;", "", "v", "(Ly1/b0;)V", "previous", "current", "applied", "k", "(Ly1/b0;Ly1/b0;Ly1/b0;)Ly1/b0;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/d$a;", "b", "Landroidx/compose/runtime/d$a;", "next", "s", "()Ly1/b0;", "firstStateRecord", "a", "()F", "n", "floatValue", "Ln1/i4;", "()Ln1/i4;", "policy", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotFloatState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFloatState.kt\nandroidx/compose/runtime/SnapshotMutableFloatStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 FloatingPointEquality.android.kt\nandroidx/compose/runtime/internal/FloatingPointEquality_androidKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n2474#2:195\n2391#2,2:201\n1893#2:203\n2393#2,4:205\n2474#2:215\n41#3,5:196\n41#3,5:210\n33#4:204\n1#5:209\n*S KotlinDebug\n*F\n+ 1 SnapshotFloatState.kt\nandroidx/compose/runtime/SnapshotMutableFloatStateImpl\n*L\n146#1:195\n148#1:201,2\n148#1:203\n148#1:205,4\n180#1:215\n147#1:196,5\n172#1:210,5\n148#1:204\n148#1:209\n*E\n"})
public class MutableFloatState extends a0 implements y1, n<Float> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private a next;

    /* JADX INFO: renamed from: androidx.compose.runtime.d$a */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/d$a;", "Ly1/b0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "", "value", "<init>", "(JF)V", "", "c", "(Ly1/b0;)V", "d", "()Ly1/b0;", "e", "(J)Ly1/b0;", "F", "j", "()F", "k", "(F)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float value;

        public a(long j6, float f6) {
            super(j6);
            this.value = f6;
        }

        @Override // y1.b0
        public void c(@NotNull b0 value) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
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
        public final float getValue() {
            return this.value;
        }

        public final void k(float f6) {
            this.value = f6;
        }
    }

    public MutableFloatState(float f6) {
        androidx.compose.runtime.snapshots.g gVarM = j.M();
        a aVar = new a(gVarM.getSnapshotId(), f6);
        if (!(gVarM instanceof androidx.compose.runtime.snapshots.a)) {
            aVar.h(new a(i.c(1), f6));
        }
        this.next = aVar;
    }

    @Override // p008n1.y1, p008n1.a1
    public float a() {
        return ((a) j.e0(this.next, this)).getValue();
    }

    @Override // y1.n
    @NotNull
    public i4<Float> b() {
        return j4.q();
    }

    @Override // y1.z
    @Nullable
    public b0 k(@NotNull b0 previous, @NotNull b0 current, @NotNull b0 applied) {
        Intrinsics.checkNotNull(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        Intrinsics.checkNotNull(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((a) current).getValue() == ((a) applied).getValue()) {
            return current;
        }
        return null;
    }

    @Override // p008n1.y1
    public void n(float f6) {
        androidx.compose.runtime.snapshots.g gVarC;
        a aVar = (a) j.K(this.next);
        if (aVar.getValue() == f6) {
            return;
        }
        a aVar2 = this.next;
        synchronized (j.O()) {
            gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
            ((a) j.Z(aVar2, this, gVarC, aVar)).k(f6);
            Unit unit = Unit.INSTANCE;
        }
        j.X(gVarC, this);
    }

    @Override // y1.z
    @NotNull
    /* JADX INFO: renamed from: s */
    public b0 getFirstStateRecord() {
        return this.next;
    }

    @NotNull
    public String toString() {
        return "MutableFloatState(value=" + ((a) j.K(this.next)).getValue() + ")@" + hashCode();
    }

    @Override // y1.z
    public void v(@NotNull b0 value) {
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.next = (a) value;
    }
}
