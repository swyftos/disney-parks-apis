package androidx.compose.runtime.snapshots;

import androidx.collection.i1;
import androidx.collection.u0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q2;
import y1.b0;
import y1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u0019\b\u0017\u0018\u0000 >2\u00020\u0001:\u0001hBI\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0016\u001a\u00020\u00002\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ%\u0010\u001c\u001a\u00020\u00012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0001H\u0010¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\tH\u0010¢\u0006\u0004\b\"\u0010\u000fJ\u000f\u0010#\u001a\u00020\tH\u0010¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\tH\u0010¢\u0006\u0004\b$\u0010\u000fJG\u0010-\u001a\u00020\u00182\n\u0010%\u001a\u00060\u0002j\u0002`\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010,\u001a\u00020\u0005H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0000¢\u0006\u0004\b/\u0010\u000fJ\u001b\u00101\u001a\u00020\t2\n\u00100\u001a\u00060\u0002j\u0002`\u0003H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\t2\u0006\u00100\u001a\u000203H\u0000¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0005H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020'H\u0010¢\u0006\u0004\b>\u0010?R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\bD\u0010A\u001a\u0004\bE\u0010CR\"\u0010J\u001a\u0002038\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0014\u001a\u0004\bG\u0010H\"\u0004\bI\u00105R*\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\bG\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010V\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010P8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010\\\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010<R\"\u0010a\u001a\u0002068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u00109R\u0016\u0010:\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0014R\"\u0010f\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010b\u001a\u0004\bc\u0010\u0015\"\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0015¨\u0006i"}, d2 = {"Landroidx/compose/runtime/snapshots/b;", "Landroidx/compose/runtime/snapshots/g;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "<init>", "(JLandroidx/compose/runtime/snapshots/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "S", "()V", "T", "A", "O", "", "I", "()Z", "R", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/b;", "Landroidx/compose/runtime/snapshots/h;", "C", "()Landroidx/compose/runtime/snapshots/h;", "d", "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/g;", "snapshot", "m", "(Landroidx/compose/runtime/snapshots/g;)V", "n", "o", "c", "r", "nextId", "Landroidx/collection/u0;", "Ly1/z;", "modified", "", "Ly1/b0;", "optimisticMerges", "invalidSnapshots", "J", "(JLandroidx/collection/u0;Ljava/util/Map;Landroidx/compose/runtime/snapshots/i;)Landroidx/compose/runtime/snapshots/h;", "B", "id", "K", "(J)V", "", "M", "(I)V", "", "handles", "N", "([I)V", "snapshots", "L", "(Landroidx/compose/runtime/snapshots/i;)V", "state", "p", "(Ly1/z;)V", "g", "Lkotlin/jvm/functions/Function1;", "H", "()Lkotlin/jvm/functions/Function1;", "h", "k", "i", "j", "()I", "w", "writeCount", "Landroidx/collection/u0;", "E", "()Landroidx/collection/u0;", "Q", "(Landroidx/collection/u0;)V", "", "Ljava/util/List;", "getMerged$runtime", "()Ljava/util/List;", "setMerged$runtime", "(Ljava/util/List;)V", "merged", "l", "Landroidx/compose/runtime/snapshots/i;", "F", "()Landroidx/compose/runtime/snapshots/i;", "setPreviousIds$runtime", "previousIds", "[I", "G", "()[I", "setPreviousPinnedSnapshots$runtime", "previousPinnedSnapshots", "Z", "D", "P", "(Z)V", "applied", "readOnly", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/MutableSnapshot\n+ 2 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 8 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 11 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,2486:1\n1102#1,2:2499\n1108#1,3:2505\n1111#1:2510\n1112#1,5:2513\n1102#1,2:2601\n1108#1,3:2608\n1111#1:2613\n1112#1,5:2616\n1102#1,9:2701\n1111#1:2712\n1112#1,5:2715\n166#2,12:2487\n178#2,2:2518\n166#2,12:2589\n178#2,2:2621\n1893#3:2501\n1893#3:2508\n1893#3:2520\n1893#3:2532\n1893#3:2603\n1893#3:2611\n1893#3:2689\n1893#3:2697\n1893#3:2710\n1893#3:2720\n1893#3:2722\n33#4:2502\n33#4:2509\n33#4:2521\n33#4:2533\n33#4:2604\n33#4:2612\n33#4:2690\n33#4:2698\n33#4:2711\n33#4:2721\n33#4:2723\n36#5:2503\n36#5:2504\n36#5:2512\n36#5:2606\n36#5:2607\n36#5:2615\n36#5:2699\n36#5:2700\n36#5:2714\n1#6:2511\n1#6:2605\n1#6:2614\n1#6:2678\n1#6:2713\n1#6:2724\n34#7,5:2522\n34#7,5:2527\n34#7,5:2584\n34#7,3:2686\n38#7:2691\n34#7,5:2692\n231#8,3:2534\n200#8,7:2537\n211#8,3:2545\n214#8,9:2549\n234#8:2558\n231#8,3:2559\n200#8,7:2562\n211#8,3:2570\n214#8,9:2574\n234#8:2583\n231#8,3:2636\n200#8,7:2639\n211#8,3:2647\n214#8,9:2651\n234#8:2660\n231#8,3:2661\n200#8,7:2664\n211#8,3:2672\n214#8,2:2676\n217#8,6:2679\n234#8:2685\n1399#9:2544\n1270#9:2548\n1399#9:2569\n1270#9:2573\n1399#9:2646\n1270#9:2650\n1399#9:2671\n1270#9:2675\n34#10,4:2623\n49#10,4:2627\n49#10,4:2632\n206#11:2631\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/MutableSnapshot\n*L\n772#1:2499,2\n772#1:2505,3\n772#1:2510\n772#1:2513,5\n924#1:2601,2\n924#1:2608,3\n924#1:2613\n924#1:2616,5\n1119#1:2701,9\n1119#1:2712\n1119#1:2715,5\n769#1:2487,12\n769#1:2518,2\n918#1:2589,12\n918#1:2621,2\n773#1:2501\n772#1:2508\n831#1:2520\n887#1:2532\n925#1:2603\n924#1:2611\n1085#1:2689\n1110#1:2697\n1119#1:2710\n1122#1:2720\n1143#1:2722\n773#1:2502\n772#1:2509\n831#1:2521\n887#1:2533\n925#1:2604\n924#1:2612\n1085#1:2690\n1110#1:2698\n1119#1:2711\n1122#1:2721\n1143#1:2723\n775#1:2503\n781#1:2504\n772#1:2512\n926#1:2606\n930#1:2607\n924#1:2615\n1111#1:2699\n1114#1:2700\n1119#1:2714\n772#1:2511\n924#1:2614\n1119#1:2713\n873#1:2522,5\n879#1:2527,5\n892#1:2584,5\n1082#1:2686,3\n1082#1:2691\n1093#1:2692,5\n890#1:2534,3\n890#1:2537,7\n890#1:2545,3\n890#1:2549,9\n890#1:2558\n891#1:2559,3\n891#1:2562,7\n891#1:2570,3\n891#1:2574,9\n891#1:2583\n990#1:2636,3\n990#1:2639,7\n990#1:2647,3\n990#1:2651,9\n990#1:2660\n1025#1:2661,3\n1025#1:2664,7\n1025#1:2672,3\n1025#1:2676,2\n1025#1:2679,6\n1025#1:2685\n890#1:2544\n890#1:2548\n891#1:2569\n891#1:2573\n990#1:2646\n990#1:2650\n1025#1:2671\n1025#1:2675\n944#1:2623,4\n968#1:2627,4\n972#1:2632,4\n972#1:2631\n*E\n"})
public class b extends g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private static final a f4818p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f4819q = 8;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private static final int[] f4820r = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Function1<Object, Unit> readObserver;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Function1<Object, Unit> writeObserver;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int writeCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private u0<z> modified;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private List<? extends z> merged;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i previousIds;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private int[] previousPinnedSnapshots;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int snapshots;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean applied;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/b$a;", "", "<init>", "()V", "", "EmptyIntArray", "[I", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(long j6, @NotNull i iVar, @Nullable Function1<Object, Unit> function1, @Nullable Function1<Object, Unit> function2) {
        super(j6, iVar, null);
        this.readObserver = function1;
        this.writeObserver = function2;
        this.previousIds = i.INSTANCE.a();
        this.previousPinnedSnapshots = f4820r;
        this.snapshots = 1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[LOOP:0: B:7:0x001e->B:24:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[EDGE_INSN: B:28:0x007f->B:25:0x007f BREAK  A[LOOP:0: B:7:0x001e->B:24:0x007c], SYNTHETIC] */
    private final void A() {
        u0<z> u0VarE = E();
        if (u0VarE != null) {
            S();
            Q(null);
            long snapshotId = getSnapshotId();
            Object[] objArr = u0VarE.elements;
            long[] jArr = u0VarE.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                for (b0 firstStateRecord = ((z) objArr[(i6 << 3) + i8]).getFirstStateRecord(); firstStateRecord != null; firstStateRecord = firstStateRecord.getNext()) {
                                    if (firstStateRecord.getSnapshotId() == snapshotId || CollectionsKt.contains(this.previousIds, Long.valueOf(firstStateRecord.getSnapshotId()))) {
                                        firstStateRecord.i(j.f4858b);
                                    }
                                }
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        }
        b();
    }

    private final void O() {
        int length = this.previousPinnedSnapshots.length;
        for (int i6 = 0; i6 < length; i6++) {
            j.f0(this.previousPinnedSnapshots[i6]);
        }
    }

    private final void S() {
        if (this.applied) {
            q2.b("Unsupported operation on a snapshot that has been applied");
        }
    }

    private final void T() {
        if (!this.applied || ((g) this).pinningTrackingHandle >= 0) {
            return;
        }
        q2.b("Unsupported operation on a disposed or applied snapshot");
    }

    public final void B() {
        long j6;
        K(getSnapshotId());
        Unit unit = Unit.INSTANCE;
        if (getApplied() || getDisposed()) {
            return;
        }
        long snapshotId = getSnapshotId();
        synchronized (j.O()) {
            long j7 = j.f4862f;
            j6 = 1;
            j.f4862f += j6;
            v(j7);
            j.f4861e = j.f4861e.p(getSnapshotId());
        }
        u(j.E(getInvalid(), snapshotId + j6, getSnapshotId()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:102:0x0180 A[EDGE_INSN: B:102:0x0180->B:77:0x0180 BREAK  A[LOOP:4: B:66:0x0151->B:76:0x017d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x013e A[Catch: all -> 0x0133, LOOP:2: B:48:0x010b->B:60:0x013e, LOOP_END, TryCatch #0 {all -> 0x0133, blocks: (B:43:0x00ef, B:45:0x00ff, B:48:0x010b, B:50:0x0117, B:52:0x0121, B:54:0x0127, B:57:0x0136, B:63:0x0147, B:66:0x0151, B:68:0x015b, B:70:0x0165, B:72:0x016b, B:73:0x0175, B:76:0x017d, B:77:0x0180, B:79:0x0184, B:81:0x018e, B:82:0x019a, B:60:0x013e), top: B:90:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:75:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x017d A[Catch: all -> 0x0133, LOOP:4: B:66:0x0151->B:76:0x017d, LOOP_END, TryCatch #0 {all -> 0x0133, blocks: (B:43:0x00ef, B:45:0x00ff, B:48:0x010b, B:50:0x0117, B:52:0x0121, B:54:0x0127, B:57:0x0136, B:63:0x0147, B:66:0x0151, B:68:0x015b, B:70:0x0165, B:72:0x016b, B:73:0x0175, B:76:0x017d, B:77:0x0180, B:79:0x0184, B:81:0x018e, B:82:0x019a, B:60:0x013e), top: B:90:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0145 A[EDGE_INSN: B:97:0x0145->B:62:0x0145 BREAK  A[LOOP:2: B:48:0x010b->B:60:0x013e], SYNTHETIC] */
    @NotNull
    public h C() throws KotlinNothingValueException {
        Map<b0, ? extends b0> mapY;
        List list;
        u0<z> u0VarE;
        long j6;
        long j7;
        u0<z> u0VarE2 = E();
        if (u0VarE2 != null) {
            androidx.compose.runtime.snapshots.a aVar = j.f4867k;
            mapY = j.Y(aVar.getSnapshotId(), this, j.f4861e.k(aVar.getSnapshotId()));
        } else {
            mapY = null;
        }
        List listEmptyList = CollectionsKt.emptyList();
        synchronized (j.O()) {
            try {
                j.o0(this);
                if (u0VarE2 == null || u0VarE2.get_size() == 0) {
                    c();
                    androidx.compose.runtime.snapshots.a aVar2 = j.f4867k;
                    u0<z> u0VarE3 = aVar2.E();
                    j.h0(aVar2, j.f4857a);
                    if (u0VarE3 == null || !u0VarE3.e()) {
                        list = listEmptyList;
                        u0VarE = null;
                    } else {
                        list = j.f4865i;
                        u0VarE = u0VarE3;
                    }
                } else {
                    androidx.compose.runtime.snapshots.a aVar3 = j.f4867k;
                    h hVarJ = J(j.f4862f, u0VarE2, mapY, j.f4861e.k(aVar3.getSnapshotId()));
                    if (!Intrinsics.areEqual(hVarJ, h.b.f4844a)) {
                        return hVarJ;
                    }
                    c();
                    u0VarE = aVar3.E();
                    j.h0(aVar3, j.f4857a);
                    Q(null);
                    aVar3.Q(null);
                    list = j.f4865i;
                }
                Unit unit = Unit.INSTANCE;
                this.applied = true;
                if (u0VarE != null) {
                    Set setA = p1.f.a(u0VarE);
                    if (!setA.isEmpty()) {
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((Function2) list.get(i6)).invoke(setA, this);
                        }
                    }
                }
                if (u0VarE2 != null && u0VarE2.e()) {
                    Set setA2 = p1.f.a(u0VarE2);
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ((Function2) list.get(i7)).invoke(setA2, this);
                    }
                }
                z1.d.d(this, u0VarE2);
                synchronized (j.O()) {
                    try {
                        r();
                        j.H();
                        if (u0VarE != null) {
                            Object[] objArr = u0VarE.elements;
                            long[] jArr = u0VarE.metadata;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i8 = 0;
                                j6 = 128;
                                while (true) {
                                    long j8 = jArr[i8];
                                    j7 = 255;
                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i8 != length) {
                                            break;
                                            break;
                                        }
                                        i8++;
                                    } else {
                                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                                        for (int i10 = 0; i10 < i9; i10++) {
                                            if ((j8 & 255) < 128) {
                                                j.b0((z) objArr[(i8 << 3) + i10]);
                                            }
                                            j8 >>= 8;
                                        }
                                        if (i9 != 8) {
                                            break;
                                        }
                                        if (i8 != length) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                            } else {
                                j6 = 128;
                                j7 = 255;
                            }
                        } else {
                            j6 = 128;
                            j7 = 255;
                        }
                        if (u0VarE2 != null) {
                            Object[] objArr2 = u0VarE2.elements;
                            long[] jArr2 = u0VarE2.metadata;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j9 = jArr2[i11];
                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i11 != length2) {
                                            break;
                                            break;
                                        }
                                        i11++;
                                    } else {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        for (int i13 = 0; i13 < i12; i13++) {
                                            if ((j9 & j7) < j6) {
                                                j.b0((z) objArr2[(i11 << 3) + i13]);
                                            }
                                            j9 >>= 8;
                                        }
                                        if (i12 != 8) {
                                            break;
                                        }
                                        if (i11 != length2) {
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                            }
                        }
                        List<? extends z> list2 = this.merged;
                        if (list2 != null) {
                            int size3 = list2.size();
                            for (int i14 = 0; i14 < size3; i14++) {
                                j.b0(list2.get(i14));
                            }
                        }
                        this.merged = null;
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return h.b.f4844a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getApplied() {
        return this.applied;
    }

    @Nullable
    public u0<z> E() {
        return this.modified;
    }

    @NotNull
    /* JADX INFO: renamed from: F, reason: from getter */
    public final i getPreviousIds() {
        return this.previousIds;
    }

    @NotNull
    /* JADX INFO: renamed from: G, reason: from getter */
    public final int[] getPreviousPinnedSnapshots() {
        return this.previousPinnedSnapshots;
    }

    @Override // androidx.compose.runtime.snapshots.g
    @Nullable
    /* JADX INFO: renamed from: H */
    public Function1<Object, Unit> g() {
        return this.readObserver;
    }

    public boolean I() {
        u0<z> u0VarE = E();
        return u0VarE != null && u0VarE.e();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public final h J(long nextId, @NotNull u0<z> modified, @Nullable Map<b0, ? extends b0> optimisticMerges, @NotNull i invalidSnapshots) throws KotlinNothingValueException {
        i iVar;
        Object[] objArr;
        long[] jArr;
        i iVar2;
        Object[] objArr2;
        long[] jArr2;
        int i6;
        long j6;
        int i7;
        b0 b0VarK;
        i iVarO = getInvalid().p(getSnapshotId()).o(this.previousIds);
        Object[] objArr3 = modified.elements;
        long[] jArr3 = modified.metadata;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        List<? extends z> listPlus = null;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j7 = jArr3[i8];
                List<? extends z> arrayList2 = listPlus;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8;
                    int i10 = 8 - ((~(i8 - length)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j7 & 255) < 128) {
                            i6 = i9;
                            z zVar = (z) objArr3[(i8 << 3) + i11];
                            objArr2 = objArr3;
                            b0 firstStateRecord = zVar.getFirstStateRecord();
                            jArr2 = jArr3;
                            ArrayList arrayList3 = arrayList;
                            b0 b0VarD0 = j.d0(firstStateRecord, nextId, invalidSnapshots);
                            if (b0VarD0 == null) {
                                j6 = j7;
                            } else {
                                j6 = j7;
                                b0 b0VarD1 = j.d0(firstStateRecord, getSnapshotId(), iVarO);
                                if (b0VarD1 != null && b0VarD1.getSnapshotId() != y1.i.c(1) && !Intrinsics.areEqual(b0VarD0, b0VarD1)) {
                                    i7 = i11;
                                    iVar2 = iVarO;
                                    b0 b0VarD2 = j.d0(firstStateRecord, getSnapshotId(), getInvalid());
                                    if (b0VarD2 == null) {
                                        j.c0();
                                        throw new KotlinNothingValueException();
                                    }
                                    if (optimisticMerges == null || (b0VarK = optimisticMerges.get(b0VarD0)) == null) {
                                        b0VarK = zVar.k(b0VarD1, b0VarD0, b0VarD2);
                                    }
                                    if (b0VarK == null) {
                                        return new h.a(this);
                                    }
                                    if (!Intrinsics.areEqual(b0VarK, b0VarD2)) {
                                        if (Intrinsics.areEqual(b0VarK, b0VarD0)) {
                                            ArrayList arrayList4 = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList4.add(TuplesKt.to(zVar, b0VarD0.e(getSnapshotId())));
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList<>();
                                            }
                                            List<? extends z> list = arrayList2;
                                            list.add(zVar);
                                            arrayList = arrayList4;
                                            arrayList2 = list;
                                        } else {
                                            arrayList = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList.add(!Intrinsics.areEqual(b0VarK, b0VarD1) ? TuplesKt.to(zVar, b0VarK) : TuplesKt.to(zVar, b0VarD1.e(getSnapshotId())));
                                        }
                                    }
                                }
                                arrayList = arrayList3;
                            }
                            iVar2 = iVarO;
                            i7 = i11;
                            arrayList = arrayList3;
                        } else {
                            iVar2 = iVarO;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i6 = i9;
                            j6 = j7;
                            i7 = i11;
                        }
                        j7 = j6 >> i6;
                        i11 = i7 + 1;
                        objArr3 = objArr2;
                        i9 = i6;
                        jArr3 = jArr2;
                        iVarO = iVar2;
                    }
                    iVar = iVarO;
                    objArr = objArr3;
                    jArr = jArr3;
                    ArrayList arrayList5 = arrayList;
                    if (i10 != i9) {
                        listPlus = arrayList2;
                        arrayList = arrayList5;
                        break;
                    }
                    arrayList = arrayList5;
                } else {
                    iVar = iVarO;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                listPlus = arrayList2;
                if (i8 == length) {
                    break;
                }
                i8++;
                objArr3 = objArr;
                jArr3 = jArr;
                iVarO = iVar;
            }
        }
        if (arrayList != null) {
            B();
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                Pair pair = (Pair) arrayList.get(i12);
                z zVar2 = (z) pair.component1();
                b0 b0Var = (b0) pair.component2();
                b0Var.i(nextId);
                synchronized (j.O()) {
                    b0Var.h(zVar2.getFirstStateRecord());
                    zVar2.v(b0Var);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        if (listPlus != null) {
            int size2 = listPlus.size();
            for (int i13 = 0; i13 < size2; i13++) {
                modified.y(listPlus.get(i13));
            }
            List<? extends z> list2 = this.merged;
            if (list2 != null) {
                listPlus = CollectionsKt.plus(list2, listPlus);
            }
            this.merged = listPlus;
        }
        return h.b.f4844a;
    }

    public final void K(long id) {
        synchronized (j.O()) {
            this.previousIds = this.previousIds.p(id);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void L(@NotNull i snapshots) {
        synchronized (j.O()) {
            this.previousIds = this.previousIds.o(snapshots);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void M(int id) {
        if (id >= 0) {
            this.previousPinnedSnapshots = ArraysKt.plus(this.previousPinnedSnapshots, id);
        }
    }

    public final void N(@NotNull int[] handles) {
        if (handles.length == 0) {
            return;
        }
        int[] iArr = this.previousPinnedSnapshots;
        if (iArr.length != 0) {
            handles = ArraysKt.plus(iArr, handles);
        }
        this.previousPinnedSnapshots = handles;
    }

    public final void P(boolean z5) {
        this.applied = z5;
    }

    public void Q(@Nullable u0<z> u0Var) {
        this.modified = u0Var;
    }

    @NotNull
    public b R(@Nullable Function1<Object, Unit> readObserver, @Nullable Function1<Object, Unit> writeObserver) {
        Map map;
        long j6;
        c cVar;
        z();
        T();
        q1.e eVar = z1.d.f23231a;
        Function1<Object, Unit> function1 = readObserver;
        Function1<Object, Unit> function1B = writeObserver;
        if (eVar != null) {
            Pair<z1.a, Map<z1.b, z1.a>> pairF = z1.d.f(eVar, this, false, function1, function1B);
            z1.a aVar = (z1.a) pairF.getFirst();
            Function1<Object, Unit> function1A = aVar.a();
            function1B = aVar.b();
            map = (Map) pairF.getSecond();
            function1 = function1A;
        } else {
            map = null;
        }
        K(getSnapshotId());
        synchronized (j.O()) {
            long j7 = j.f4862f;
            j6 = 1;
            j.f4862f += j6;
            j.f4861e = j.f4861e.p(j7);
            i invalid = getInvalid();
            u(invalid.p(j7));
            cVar = new c(j7, j.E(invalid, getSnapshotId() + j6, j7), j.Q(function1, g(), false, 4, null), j.S(function1B, k()), this);
        }
        if (!getApplied() && !getDisposed()) {
            long snapshotId = getSnapshotId();
            synchronized (j.O()) {
                long j8 = j.f4862f;
                j.f4862f += j6;
                v(j8);
                j.f4861e = j.f4861e.p(getSnapshotId());
                Unit unit = Unit.INSTANCE;
            }
            u(j.E(getInvalid(), snapshotId + j6, getSnapshotId()));
        }
        if (eVar != null) {
            z1.d.c(eVar, this, cVar, map);
        }
        return cVar;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void c() {
        j.f4861e = j.f4861e.k(getSnapshotId()).j(this.previousIds);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void d() {
        if (getDisposed()) {
            return;
        }
        super.d();
        n(this);
        z1.d.e(this);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public boolean h() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.g
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getWriteCount() {
        return this.writeCount;
    }

    @Override // androidx.compose.runtime.snapshots.g
    @Nullable
    public Function1<Object, Unit> k() {
        return this.writeObserver;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void m(@NotNull g snapshot) {
        this.snapshots++;
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void n(@NotNull g snapshot) {
        if (!(this.snapshots > 0)) {
            q2.a("no pending nested snapshots");
        }
        int i6 = this.snapshots - 1;
        this.snapshots = i6;
        if (i6 != 0 || this.applied) {
            return;
        }
        A();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void o() {
        if (this.applied || getDisposed()) {
            return;
        }
        B();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void p(@NotNull z state) {
        u0<z> u0VarE = E();
        if (u0VarE == null) {
            u0VarE = i1.b();
            Q(u0VarE);
        }
        u0VarE.h(state);
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void r() {
        O();
        super.r();
    }

    @Override // androidx.compose.runtime.snapshots.g
    public void w(int i6) {
        this.writeCount = i6;
    }

    @Override // androidx.compose.runtime.snapshots.g
    @NotNull
    public g x(@Nullable Function1<Object, Unit> readObserver) {
        Map map;
        long j6;
        d dVar;
        z();
        T();
        long snapshotId = getSnapshotId();
        b bVar = this instanceof androidx.compose.runtime.snapshots.a ? null : this;
        q1.e eVar = z1.d.f23231a;
        Function1<Object, Unit> function1 = readObserver;
        if (eVar != null) {
            Pair<z1.a, Map<z1.b, z1.a>> pairF = z1.d.f(eVar, bVar, true, function1, null);
            z1.a aVar = (z1.a) pairF.getFirst();
            Function1<Object, Unit> function1A = aVar.a();
            aVar.b();
            map = (Map) pairF.getSecond();
            function1 = function1A;
        } else {
            map = null;
        }
        K(getSnapshotId());
        synchronized (j.O()) {
            long j7 = j.f4862f;
            j6 = 1;
            j.f4862f += j6;
            j.f4861e = j.f4861e.p(j7);
            dVar = new d(j7, j.E(getInvalid(), snapshotId + j6, j7), j.Q(function1, g(), false, 4, null), this);
        }
        if (!getApplied() && !getDisposed()) {
            long snapshotId2 = getSnapshotId();
            synchronized (j.O()) {
                long j8 = j.f4862f;
                j.f4862f += j6;
                v(j8);
                j.f4861e = j.f4861e.p(getSnapshotId());
                Unit unit = Unit.INSTANCE;
            }
            u(j.E(getInvalid(), snapshotId2 + j6, getSnapshotId()));
        }
        if (eVar != null) {
            z1.d.c(eVar, bVar, dVar, map);
        }
        return dVar;
    }
}
