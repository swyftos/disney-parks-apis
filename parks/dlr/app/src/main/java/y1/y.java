package y1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\b\u0000\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010 \u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Ly1/y;", "T", "Ly1/b0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Lq1/e;", "list", "<init>", "(JLq1/e;)V", "value", "", "c", "(Ly1/b0;)V", "d", "()Ly1/b0;", "e", "(J)Ly1/b0;", "Lq1/e;", "j", "()Lq1/e;", "m", "(Lq1/e;)V", "", "I", "k", "()I", "n", "(I)V", "modification", "l", "o", "structuralChange", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/StateListStateRecord\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,511:1\n33#2:512\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/StateListStateRecord\n*L\n244#1:512\n*E\n"})
public final class y<T> extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private q1.e<? extends T> list;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int modification;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int structuralChange;

    public y(long j6, @NotNull q1.e<? extends T> eVar) {
        super(j6);
        this.list = eVar;
    }

    @Override // y1.b0
    public void c(@NotNull b0 value) {
        synchronized (r.f22879a) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.list = ((y) value).list;
            this.modification = ((y) value).modification;
            this.structuralChange = ((y) value).structuralChange;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // y1.b0
    @NotNull
    public b0 d() {
        return e(androidx.compose.runtime.snapshots.j.M().getSnapshotId());
    }

    @Override // y1.b0
    @NotNull
    public b0 e(long snapshotId) {
        return new y(snapshotId, this.list);
    }

    @NotNull
    public final q1.e<T> j() {
        return this.list;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getModification() {
        return this.modification;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getStructuralChange() {
        return this.structuralChange;
    }

    public final void m(@NotNull q1.e<? extends T> eVar) {
        this.list = eVar;
    }

    public final void n(int i6) {
        this.modification = i6;
    }

    public final void o(int i6) {
        this.structuralChange = i6;
    }
}
