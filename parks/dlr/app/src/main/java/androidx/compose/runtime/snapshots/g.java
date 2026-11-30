package androidx.compose.runtime.snapshots;

import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q2;
import v1.j0;
import y1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 22\u00020\u0001:\u0001$B\u001d\b\u0004\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00002\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0000H ¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0000H ¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H ¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH ¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\tH\u0010¢\u0006\u0004\b\u001d\u0010\u000bJ\u000f\u0010\u001e\u001a\u00020\tH\u0010¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010\u001f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001f\u0010\u000bJ\u000f\u0010 \u001a\u00020\tH\u0000¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00058\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R2\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\n\u0010*\u001a\u00060\u0002j\u0002`\u00038\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00106\u001a\u0002008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00109\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\n\u00107\u0012\u0004\b8\u0010\u000bR$\u0010=\u001a\u00020!2\u0006\u0010*\u001a\u00020!8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b:\u0010#\"\u0004\b;\u0010<R\u0014\u0010?\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u00103R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\f8 X¡\u0004¢\u0006\f\u0012\u0004\bB\u0010\u000b\u001a\u0004\b@\u0010AR\"\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\f8 X \u0004¢\u0006\u0006\u001a\u0004\bC\u0010A\u0082\u0001\u0004EFGH¨\u0006I"}, d2 = {"Landroidx/compose/runtime/snapshots/g;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "<init>", "(JLandroidx/compose/runtime/snapshots/i;)V", "", "d", "()V", "Lkotlin/Function1;", "readObserver", "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/g;", "l", "()Landroidx/compose/runtime/snapshots/g;", "snapshot", "s", "(Landroidx/compose/runtime/snapshots/g;)V", "m", "n", "Ly1/z;", "state", "p", "(Ly1/z;)V", "o", "b", "c", "r", "z", "q", "", "y", "()I", "a", "Landroidx/compose/runtime/snapshots/i;", "f", "()Landroidx/compose/runtime/snapshots/i;", "u", "(Landroidx/compose/runtime/snapshots/i;)V", "value", "J", "i", "()J", "v", "(J)V", "", "Z", "e", "()Z", "t", "(Z)V", "disposed", "I", "getPinningTrackingHandle$annotations", "pinningTrackingHandle", "j", "w", "(I)V", "writeCount", "h", "readOnly", "g", "()Lkotlin/jvm/functions/Function1;", "getReadObserver$annotations", "k", "writeObserver", "Landroidx/compose/runtime/snapshots/b;", "Landroidx/compose/runtime/snapshots/d;", "Landroidx/compose/runtime/snapshots/f;", "Landroidx/compose/runtime/snapshots/m;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 2 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2486:1\n46#2:2487\n1893#3:2488\n1893#3:2494\n33#4:2489\n33#4:2495\n49#5,4:2490\n34#5,4:2496\n1#6:2500\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n81#1:2487\n113#1:2488\n245#1:2494\n113#1:2489\n245#1:2495\n190#1:2490,4\n274#1:2496,4\n*E\n"})
public abstract class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4838f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i invalid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long snapshotId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int pinningTrackingHandle;

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJQ\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u00020\u001c2\u001e\u0010\u0017\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u001c2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b\"\u0010\u0003R\u0011\u0010%\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001c\u0010(\u001a\u0004\u0018\u00010\u00078@X\u0081\u0004¢\u0006\f\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010$¨\u0006)"}, d2 = {"Landroidx/compose/runtime/snapshots/g$a;", "", "<init>", "()V", "Lkotlin/Function1;", "", "readObserver", "Landroidx/compose/runtime/snapshots/g;", "p", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/g;", "writeObserver", "Landroidx/compose/runtime/snapshots/b;", "n", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/b;", "T", "Lkotlin/Function0;", "block", "g", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "previous", "e", "(Landroidx/compose/runtime/snapshots/g;)Landroidx/compose/runtime/snapshots/g;", "nonObservable", "observer", "l", "(Landroidx/compose/runtime/snapshots/g;Landroidx/compose/runtime/snapshots/g;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "", "Ly1/c;", "h", "(Lkotlin/jvm/functions/Function2;)Ly1/c;", "j", "(Lkotlin/jvm/functions/Function1;)Ly1/c;", "f", "m", "c", "()Landroidx/compose/runtime/snapshots/g;", "current", "d", "getCurrentThreadSnapshot$annotations", "currentThreadSnapshot", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,2486:1\n547#1:2492\n547#1:2498\n550#1:2499\n149#2,5:2487\n149#2,5:2493\n1893#3:2500\n1893#3:2502\n1893#3:2504\n1893#3:2506\n1893#3:2508\n33#4:2501\n33#4:2503\n33#4:2505\n33#4:2507\n33#4:2509\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n493#1:2492\n555#1:2498\n559#1:2499\n456#1:2487,5\n528#1:2493,5\n624#1:2500\n645#1:2502\n679#1:2504\n625#1:2506\n648#1:2508\n624#1:2501\n645#1:2503\n679#1:2505\n625#1:2507\n648#1:2509\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(Function2 function2) {
            synchronized (j.O()) {
                j.f4865i = CollectionsKt.minus(j.f4865i, function2);
                Unit unit = Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(Function1 function1) {
            synchronized (j.O()) {
                j.f4866j = CollectionsKt.minus(j.f4866j, function1);
                Unit unit = Unit.INSTANCE;
            }
            j.G();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b o(Companion companion, Function1 function1, Function1 function2, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                function1 = null;
            }
            if ((i6 & 2) != 0) {
                function2 = null;
            }
            return companion.n(function1, function2);
        }

        @NotNull
        public final g c() {
            return j.M();
        }

        @Nullable
        public final g d() {
            return (g) j.f4859c.a();
        }

        @PublishedApi
        @NotNull
        public final g e(@Nullable g previous) {
            if (previous instanceof l) {
                l lVar = (l) previous;
                if (lVar.getThreadId() == j0.a()) {
                    lVar.Y(null);
                    return previous;
                }
            }
            if (previous instanceof m) {
                m mVar = (m) previous;
                if (mVar.C() == j0.a()) {
                    mVar.F(null);
                    return previous;
                }
            }
            g gVarJ = j.J(previous, null, false, 6, null);
            gVarJ.l();
            return gVarJ;
        }

        public final void f() {
            j.M().o();
        }

        public final <T> T g(@Nullable Function1<Object, Unit> readObserver, @Nullable Function1<Object, Unit> writeObserver, @NotNull Function0<? extends T> block) {
            g lVar;
            if (readObserver == null && writeObserver == null) {
                return (T) block.invoke();
            }
            g gVar = (g) j.f4859c.a();
            if (gVar instanceof l) {
                l lVar2 = (l) gVar;
                if (lVar2.getThreadId() == j0.a()) {
                    Function1<Object, Unit> function1H = lVar2.g();
                    Function1<Object, Unit> function1K = lVar2.k();
                    try {
                        ((l) gVar).Y(j.Q(readObserver, function1H, false, 4, null));
                        ((l) gVar).Z(j.S(writeObserver, function1K));
                        return (T) block.invoke();
                    } finally {
                        lVar2.Y(function1H);
                        lVar2.Z(function1K);
                    }
                }
            }
            if (gVar == null || (gVar instanceof b)) {
                lVar = new l(gVar instanceof b ? (b) gVar : null, readObserver, writeObserver, true, false);
            } else {
                if (readObserver == null) {
                    return (T) block.invoke();
                }
                lVar = gVar.x(readObserver);
            }
            try {
                g gVarL = lVar.l();
                try {
                    T t5 = (T) block.invoke();
                    lVar.s(gVarL);
                    lVar.d();
                    return t5;
                } catch (Throwable th) {
                    lVar.s(gVarL);
                    throw th;
                }
            } catch (Throwable th2) {
                lVar.d();
                throw th2;
            }
        }

        @NotNull
        public final y1.c h(@NotNull final Function2<? super Set<? extends Object>, ? super g, Unit> observer) {
            j.F(j.f4857a);
            synchronized (j.O()) {
                j.f4865i = CollectionsKt.plus(j.f4865i, observer);
                Unit unit = Unit.INSTANCE;
            }
            return new y1.c() { // from class: y1.e
                @Override // y1.c
                public final void dispose() {
                    androidx.compose.runtime.snapshots.g.Companion.i(observer);
                }
            };
        }

        @NotNull
        public final y1.c j(@NotNull final Function1<Object, Unit> observer) {
            synchronized (j.O()) {
                j.f4866j = CollectionsKt.plus(j.f4866j, observer);
                Unit unit = Unit.INSTANCE;
            }
            j.G();
            return new y1.c() { // from class: y1.d
                @Override // y1.c
                public final void dispose() {
                    androidx.compose.runtime.snapshots.g.Companion.k(observer);
                }
            };
        }

        @PublishedApi
        public final void l(@Nullable g previous, @NotNull g nonObservable, @Nullable Function1<Object, Unit> observer) {
            if (previous != nonObservable) {
                nonObservable.s(previous);
                nonObservable.d();
            } else if (previous instanceof l) {
                ((l) previous).Y(observer);
            } else {
                if (previous instanceof m) {
                    ((m) previous).F(observer);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + previous).toString());
            }
        }

        public final void m() {
            boolean zI;
            synchronized (j.O()) {
                zI = j.f4867k.I();
            }
            if (zI) {
                j.G();
            }
        }

        @NotNull
        public final b n(@Nullable Function1<Object, Unit> readObserver, @Nullable Function1<Object, Unit> writeObserver) {
            b bVarR;
            g gVarM = j.M();
            b bVar = gVarM instanceof b ? (b) gVarM : null;
            if (bVar == null || (bVarR = bVar.R(readObserver, writeObserver)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return bVarR;
        }

        @NotNull
        public final g p(@Nullable Function1<Object, Unit> readObserver) {
            return j.M().x(readObserver);
        }

        private Companion() {
        }
    }

    public /* synthetic */ g(long j6, i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, iVar);
    }

    public final void b() {
        synchronized (j.O()) {
            c();
            r();
            Unit unit = Unit.INSTANCE;
        }
    }

    public void c() {
        j.f4861e = j.f4861e.k(getSnapshotId());
    }

    public void d() {
        this.disposed = true;
        synchronized (j.O()) {
            q();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getDisposed() {
        return this.disposed;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public i getInvalid() {
        return this.invalid;
    }

    @Nullable
    public abstract Function1<Object, Unit> g();

    public abstract boolean h();

    /* JADX INFO: renamed from: i, reason: from getter */
    public long getSnapshotId() {
        return this.snapshotId;
    }

    public int j() {
        return 0;
    }

    @Nullable
    public abstract Function1<Object, Unit> k();

    @PublishedApi
    @Nullable
    public g l() {
        g gVar = (g) j.f4859c.a();
        j.f4859c.b(this);
        return gVar;
    }

    public abstract void m(@NotNull g snapshot);

    public abstract void n(@NotNull g snapshot);

    public abstract void o();

    public abstract void p(@NotNull z state);

    public final void q() {
        int i6 = this.pinningTrackingHandle;
        if (i6 >= 0) {
            j.f0(i6);
            this.pinningTrackingHandle = -1;
        }
    }

    public void r() {
        q();
    }

    @PublishedApi
    public void s(@Nullable g snapshot) {
        j.f4859c.b(snapshot);
    }

    public final void t(boolean z5) {
        this.disposed = z5;
    }

    public void u(@NotNull i iVar) {
        this.invalid = iVar;
    }

    public void v(long j6) {
        this.snapshotId = j6;
    }

    public void w(int i6) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    @NotNull
    public abstract g x(@Nullable Function1<Object, Unit> readObserver);

    public final int y() {
        int i6 = this.pinningTrackingHandle;
        this.pinningTrackingHandle = -1;
        return i6;
    }

    public final void z() {
        if (this.disposed) {
            q2.a("Cannot use a disposed snapshot");
        }
    }

    private g(long j6, i iVar) {
        this.invalid = iVar;
        this.snapshotId = j6;
        this.pinningTrackingHandle = j6 != j.f4858b ? j.k0(j6, getInvalid()) : -1;
    }
}
