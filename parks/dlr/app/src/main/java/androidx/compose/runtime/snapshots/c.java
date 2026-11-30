package androidx.compose.runtime.snapshots;

import androidx.collection.u0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y1.b0;
import y1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/snapshots/c;", "Landroidx/compose/runtime/snapshots/b;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "parent", "<init>", "(JLandroidx/compose/runtime/snapshots/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/snapshots/b;)V", "U", "()V", "d", "Landroidx/compose/runtime/snapshots/h;", "C", "()Landroidx/compose/runtime/snapshots/h;", "s", "Landroidx/compose/runtime/snapshots/b;", "getParent", "()Landroidx/compose/runtime/snapshots/b;", "", "t", "Z", "deactivated", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedMutableSnapshot\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,2486:1\n1893#2:2487\n33#3:2488\n1#4:2489\n31#5:2490\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedMutableSnapshot\n*L\n1589#1:2487\n1589#1:2488\n1607#1:2490\n*E\n"})
public final class c extends b {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b parent;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean deactivated;

    public c(long j6, @NotNull i iVar, @Nullable Function1<Object, Unit> function1, @Nullable Function1<Object, Unit> function2, @NotNull b bVar) {
        super(j6, iVar, function1, function2);
        this.parent = bVar;
        bVar.m(this);
    }

    private final void U() {
        if (this.deactivated) {
            return;
        }
        this.deactivated = true;
        this.parent.n(this);
    }

    @Override // androidx.compose.runtime.snapshots.b
    @NotNull
    public h C() {
        c cVar;
        if (this.parent.getApplied() || this.parent.getDisposed()) {
            return new h.a(this);
        }
        u0<z> u0VarE = E();
        long snapshotId = getSnapshotId();
        Map<b0, ? extends b0> mapY = u0VarE != null ? j.Y(this.parent.getSnapshotId(), this, this.parent.getInvalid()) : null;
        synchronized (j.O()) {
            try {
                j.o0(this);
                if (u0VarE == null || u0VarE.get_size() == 0) {
                    cVar = this;
                    cVar.b();
                    Unit unit = Unit.INSTANCE;
                } else {
                    cVar = this;
                    h hVarJ = cVar.J(this.parent.getSnapshotId(), u0VarE, mapY, this.parent.getInvalid());
                    if (!Intrinsics.areEqual(hVarJ, h.b.f4844a)) {
                        return hVarJ;
                    }
                    u0<z> u0VarE2 = cVar.parent.E();
                    if (u0VarE2 != null) {
                        u0VarE2.i(u0VarE);
                    } else {
                        cVar.parent.Q(u0VarE);
                        cVar.Q(null);
                    }
                }
                if (Intrinsics.compare(cVar.parent.getSnapshotId(), snapshotId) < 0) {
                    cVar.parent.B();
                }
                b bVar = cVar.parent;
                bVar.u(bVar.getInvalid().k(snapshotId).j(cVar.getPreviousIds()));
                cVar.parent.K(snapshotId);
                cVar.parent.M(cVar.y());
                cVar.parent.L(cVar.getPreviousIds());
                cVar.parent.N(cVar.getPreviousPinnedSnapshots());
                Unit unit2 = Unit.INSTANCE;
                cVar.P(true);
                cVar.U();
                z1.d.d(cVar, u0VarE);
                return h.b.f4844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    public void d() {
        if (getDisposed()) {
            return;
        }
        super.d();
        U();
    }
}
