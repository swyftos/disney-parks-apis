package androidx.compose.runtime.snapshots;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.j0;
import y1.s;
import y1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR0\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b&\u0010#R\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R,\u00108\u001a\u00060(j\u0002`42\n\u00105\u001a\u00060(j\u0002`48V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010,\"\u0004\b6\u00107R$\u0010>\u001a\u0002092\u0006\u00105\u001a\u0002098P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010?¨\u0006A"}, d2 = {"Landroidx/compose/runtime/snapshots/m;", "Landroidx/compose/runtime/snapshots/g;", "parentSnapshot", "Lkotlin/Function1;", "", "", "specifiedReadObserver", "", "mergeParentObservers", "ownsParentSnapshot", "<init>", "(Landroidx/compose/runtime/snapshots/g;Lkotlin/jvm/functions/Function1;ZZ)V", "d", "()V", "Ly1/z;", "state", "p", "(Ly1/z;)V", "readObserver", "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/g;", "o", "snapshot", "", "D", "(Landroidx/compose/runtime/snapshots/g;)Ljava/lang/Void;", "E", "g", "Landroidx/compose/runtime/snapshots/g;", "h", "Z", "i", "j", "Lkotlin/jvm/functions/Function1;", "B", "()Lkotlin/jvm/functions/Function1;", "F", "(Lkotlin/jvm/functions/Function1;)V", "k", "writeObserver", "", "l", "J", "C", "()J", "threadId", "m", "getRoot", "()Landroidx/compose/runtime/snapshots/g;", "root", "A", "currentSnapshot", "Landroidx/compose/runtime/snapshots/SnapshotId;", "value", "setSnapshotId$runtime", "(J)V", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "f", "()Landroidx/compose/runtime/snapshots/i;", "setInvalid$runtime", "(Landroidx/compose/runtime/snapshots/i;)V", "invalid", "()Z", "readOnly", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final g parentSnapshot;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean mergeParentObservers;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean ownsParentSnapshot;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<Object, Unit> readObserver;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Function1<Object, Unit> writeObserver;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long threadId;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g root;

    public m(@Nullable g gVar, @Nullable Function1<Object, Unit> function1, boolean z5, boolean z6) {
        Function1<Object, Unit> function1G;
        super(j.f4858b, i.INSTANCE.a(), null);
        this.parentSnapshot = gVar;
        this.mergeParentObservers = z5;
        this.ownsParentSnapshot = z6;
        this.readObserver = j.P(function1, (gVar == null || (function1G = gVar.g()) == null) ? j.f4867k.g() : function1G, z5);
        this.threadId = j0.a();
        this.root = this;
    }

    private final g A() {
        g gVar = this.parentSnapshot;
        return gVar == null ? j.f4867k : gVar;
    }

    @Override // androidx.compose.runtime.snapshots.g
    @Nullable
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Function1<Object, Unit> g() {
        return this.readObserver;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final long getThreadId() {
        return this.threadId;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.runtime.snapshots.g
    @NotNull
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void m(@NotNull g snapshot) throws KotlinNothingValueException {
        s.a();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.runtime.snapshots.g
    @NotNull
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void n(@NotNull g snapshot) throws KotlinNothingValueException {
        s.a();
        throw new KotlinNothingValueException();
    }

    public void F(@Nullable Function1<Object, Unit> function1) {
        this.readObserver = function1;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void d() {
        g gVar;
        t(true);
        if (!this.ownsParentSnapshot || (gVar = this.parentSnapshot) == null) {
            return;
        }
        gVar.d();
    }

    @Override // androidx.compose.runtime.snapshots.g
    @NotNull
    /* JADX INFO: renamed from: f */
    public i getInvalid() {
        return A().getInvalid();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public boolean h() {
        return A().h();
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: i */
    public long getSnapshotId() {
        return A().getSnapshotId();
    }

    @Override // androidx.compose.runtime.snapshots.g
    @Nullable
    public Function1<Object, Unit> k() {
        return this.writeObserver;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void o() {
        A().o();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void p(@NotNull z state) {
        A().p(state);
    }

    @Override // androidx.compose.runtime.snapshots.g
    @NotNull
    public g x(@Nullable Function1<Object, Unit> readObserver) {
        Function1<Object, Unit> function1Q = j.Q(readObserver, g(), false, 4, null);
        return !this.mergeParentObservers ? j.I(A().x(null), function1Q, true) : A().x(function1Q);
    }
}
