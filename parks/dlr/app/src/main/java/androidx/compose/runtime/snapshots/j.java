package androidx.compose.runtime.snapshots;

import androidx.collection.u0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v1.e0;
import v1.m0;
import y1.b0;
import y1.w;
import y1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0015\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aS\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aI\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a@\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010 \u001a\u00020\u001f2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b$\u0010%\u001a8\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010)\u001a<\u0010*\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u00020\f2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010.\u001a/\u00101\u001a\u00020\u00132\n\u0010/\u001a\u00060\u0000j\u0002`\u00012\n\u00100\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102\u001a+\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u0002032\n\u0010,\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b5\u00106\u001a7\u00109\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001e*\u0002032\u0006\u00107\u001a\u00028\u00002\n\u00108\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b9\u0010:\u001a#\u0010=\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000203*\u00028\u00002\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>\u001a\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0019\u0010B\u001a\u0004\u0018\u0001032\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bB\u0010C\u001a\u0017\u0010D\u001a\u00020\u00132\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bD\u0010E\u001a\u000f\u0010F\u001a\u00020\tH\u0002¢\u0006\u0004\bF\u0010)\u001a\u0017\u0010G\u001a\u00020\t2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bG\u0010H\u001a-\u0010I\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000203*\u00028\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010,\u001a\u00020\fH\u0001¢\u0006\u0004\bI\u0010J\u001a5\u0010L\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000203*\u00028\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010,\u001a\u00020\f2\u0006\u0010K\u001a\u00028\u0000H\u0000¢\u0006\u0004\bL\u0010M\u001a-\u0010N\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000203*\u00028\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010,\u001a\u00020\fH\u0000¢\u0006\u0004\bN\u0010J\u001a-\u0010O\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000203*\u00028\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\bO\u0010J\u001a%\u0010P\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000203*\u00028\u00002\u0006\u0010<\u001a\u00020;H\u0000¢\u0006\u0004\bP\u0010>\u001a\u001f\u0010Q\u001a\u00020\t2\u0006\u0010,\u001a\u00020\f2\u0006\u0010<\u001a\u00020;H\u0001¢\u0006\u0004\bQ\u0010R\u001a9\u0010X\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000203\u0018\u00010W2\n\u0010S\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0003H\u0002¢\u0006\u0004\bX\u0010Y\u001a\u000f\u0010Z\u001a\u00020?H\u0002¢\u0006\u0004\bZ\u0010A\u001a)\u0010[\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u0002032\u0006\u00107\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\fH\u0001¢\u0006\u0004\b[\u0010\\\u001a!\u0010]\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u0002032\u0006\u00107\u001a\u00028\u0000H\u0001¢\u0006\u0004\b]\u0010^\u001a+\u0010a\u001a\u00020\u0003*\u00020\u00032\n\u0010_\u001a\u00060\u0000j\u0002`\u00012\n\u0010`\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\ba\u0010b\"/\u0010e\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d\"\u0018\u0010h\u001a\u00060\u0000j\u0002`\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g\"\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\f0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k\"$\u0010s\u001a\u00060\u0011j\u0002`m8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bn\u0010o\u0012\u0004\br\u0010)\u001a\u0004\bp\u0010q\"\u0016\u0010v\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010u\"\u001a\u0010x\u001a\u00060\u0000j\u0002`\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010g\"\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{\"\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020;0}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007f\":\u0010\u0086\u0001\u001a#\u0012\u001e\u0012\u001c\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00110\u0083\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0082\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001\",\u0010\u0088\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00100\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001\"\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001\"%\u0010\u008f\u0001\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0016\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u0012\u0005\b\u008e\u0001\u0010)\u001a\u0005\b\u008d\u0001\u0010\u000e\"\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0094\u0001"}, d2 = {"", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "", "k0", "(JLandroidx/compose/runtime/snapshots/i;)I", "handle", "", "f0", "(I)V", "Landroidx/compose/runtime/snapshots/g;", "M", "()Landroidx/compose/runtime/snapshots/g;", "previousSnapshot", "Lkotlin/Function1;", "", "readObserver", "", "ownsPreviousSnapshot", "I", "(Landroidx/compose/runtime/snapshots/g;Lkotlin/jvm/functions/Function1;Z)Landroidx/compose/runtime/snapshots/g;", "parentObserver", "mergeReadObserver", "P", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;", "writeObserver", "S", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "T", "Landroidx/compose/runtime/snapshots/a;", "globalSnapshot", "Lkotlin/ParameterName;", "name", "block", "h0", "(Landroidx/compose/runtime/snapshots/a;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "F", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "G", "()V", "i0", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/g;", "snapshot", "o0", "(Landroidx/compose/runtime/snapshots/g;)V", "currentSnapshot", "candidateSnapshot", "m0", "(JJLandroidx/compose/runtime/snapshots/i;)Z", "Ly1/b0;", "data", "n0", "(Ly1/b0;JLandroidx/compose/runtime/snapshots/i;)Z", "r", "id", "d0", "(Ly1/b0;JLandroidx/compose/runtime/snapshots/i;)Ly1/b0;", "Ly1/z;", "state", "e0", "(Ly1/b0;Ly1/z;)Ly1/b0;", "", "c0", "()Ljava/lang/Void;", "l0", "(Ly1/z;)Ly1/b0;", "a0", "(Ly1/z;)Z", "H", "b0", "(Ly1/z;)V", "p0", "(Ly1/b0;Ly1/z;Landroidx/compose/runtime/snapshots/g;)Ly1/b0;", "candidate", "Z", "(Ly1/b0;Ly1/z;Landroidx/compose/runtime/snapshots/g;Ly1/b0;)Ly1/b0;", "V", "W", "U", "X", "(Landroidx/compose/runtime/snapshots/g;Ly1/z;)V", "currentSnapshotId", "Landroidx/compose/runtime/snapshots/b;", "applyingSnapshot", "invalidSnapshots", "", "Y", "(JLandroidx/compose/runtime/snapshots/b;Landroidx/compose/runtime/snapshots/i;)Ljava/util/Map;", "g0", "L", "(Ly1/b0;Landroidx/compose/runtime/snapshots/g;)Ly1/b0;", "K", "(Ly1/b0;)Ly1/b0;", "from", "until", "E", "(Landroidx/compose/runtime/snapshots/i;JJ)Landroidx/compose/runtime/snapshots/i;", "a", "Lkotlin/jvm/functions/Function1;", "emptyLambda", "b", "J", "INVALID_SNAPSHOT", "Lv1/e0;", "c", "Lv1/e0;", "threadSnapshot", "Landroidx/compose/runtime/platform/SynchronizedObject;", "d", "Ljava/lang/Object;", "O", "()Ljava/lang/Object;", "getLock$annotations", "lock", "e", "Landroidx/compose/runtime/snapshots/i;", "openSnapshots", "f", "nextSnapshotId", "Ly1/g;", "g", "Ly1/g;", "pinningTable", "Ly1/w;", "h", "Ly1/w;", "extraStateObjects", "", "Lkotlin/Function2;", "", "i", "Ljava/util/List;", "applyObservers", "j", "globalWriteObservers", "k", "Landroidx/compose/runtime/snapshots/a;", "l", "Landroidx/compose/runtime/snapshots/g;", "getSnapshotInitializer", "getSnapshotInitializer$annotations", "snapshotInitializer", "Lv1/a;", "m", "Lv1/a;", "pendingApplyObserverCount", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 SnapshotWeakSet.kt\nandroidx/compose/runtime/snapshots/SnapshotWeakSet\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2486:1\n1893#1:2487\n1893#1:2491\n1893#1:2498\n1893#1:2525\n1893#1:2529\n1893#1:2531\n2212#1,4:2537\n2216#1,4:2542\n1893#1:2575\n1893#1:2577\n1893#1:2579\n1893#1:2582\n1893#1:2584\n1893#1:2586\n1893#1:2613\n1893#1:2615\n1893#1:2619\n33#2:2488\n33#2:2489\n33#2:2492\n33#2:2499\n33#2:2526\n33#2:2530\n33#2:2532\n33#2:2576\n33#2:2578\n33#2:2580\n33#2:2583\n33#2:2585\n33#2:2587\n33#2:2614\n33#2:2616\n33#2:2620\n25#2,5:2621\n36#3:2490\n31#3:2527\n31#3:2528\n40#3:2533\n31#3:2534\n31#3:2535\n31#3:2536\n31#3:2541\n31#3:2546\n31#3:2617\n36#3:2618\n36#3:2626\n36#3:2627\n34#4,5:2493\n231#5,3:2500\n200#5,7:2503\n211#5,3:2511\n214#5,9:2515\n234#5:2524\n231#5,3:2588\n200#5,7:2591\n211#5,3:2599\n214#5,9:2603\n234#5:2612\n1399#6:2510\n1270#6:2514\n1399#6:2598\n1270#6:2602\n125#7,28:2547\n1#8:2581\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n*L\n707#1:2487\n1967#1:2491\n1986#1:2498\n2014#1:2525\n2074#1:2529\n2096#1:2531\n2196#1:2537,4\n2196#1:2542,4\n2248#1:2575\n2276#1:2577\n2286#1:2579\n2354#1:2582\n2365#1:2584\n2392#1:2586\n2448#1:2613\n2459#1:2615\n1999#1:2619\n707#1:2488\n1893#1:2489\n1967#1:2492\n1986#1:2499\n2014#1:2526\n2074#1:2530\n2096#1:2532\n2248#1:2576\n2276#1:2578\n2286#1:2580\n2354#1:2583\n2365#1:2585\n2392#1:2587\n2448#1:2614\n2459#1:2616\n1999#1:2620\n1886#1:2621,5\n1944#1:2490\n2038#1:2527\n2055#1:2528\n2121#1:2533\n2136#1:2534\n2175#1:2535\n2184#1:2536\n2196#1:2541\n2216#1:2546\n2480#1:2617\n2482#1:2618\n1904#1:2626\n1928#1:2627\n1980#1:2493,5\n1988#1:2500,3\n1988#1:2503,7\n1988#1:2511,3\n1988#1:2515,9\n1988#1:2524\n2414#1:2588,3\n2414#1:2591,7\n2414#1:2599,3\n2414#1:2603,9\n2414#1:2612\n1988#1:2510\n1988#1:2514\n2414#1:2598\n2414#1:2602\n2223#1:2547,28\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f4858b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static i f4861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f4862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final y1.g f4863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final w<z> f4864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static List<? extends Function2<? super Set<? extends Object>, ? super g, Unit>> f4865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static List<? extends Function1<Object, Unit>> f4866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final a f4867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private static final g f4868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private static v1.a f4869m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Function1<i, Unit> f4857a = new Function1() { // from class: y1.k
        public final Object invoke(Object obj) {
            return androidx.compose.runtime.snapshots.j.N((androidx.compose.runtime.snapshots.i) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final e0<g> f4859c = new e0<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final Object f4860d = new Object();

    static {
        i.Companion aVar = i.INSTANCE;
        f4861e = aVar.a();
        long j6 = 1;
        f4862f = y1.i.c(1) + j6;
        f4863g = new y1.g();
        f4864h = new w<>();
        f4865i = CollectionsKt.emptyList();
        f4866j = CollectionsKt.emptyList();
        long j7 = f4862f;
        f4862f = j6 + j7;
        a aVar2 = new a(j7, aVar.a());
        f4861e = f4861e.p(aVar2.getSnapshotId());
        f4867k = aVar2;
        f4868l = aVar2;
        f4869m = new v1.a(0);
    }

    @NotNull
    public static final i E(@NotNull i iVar, long j6, long j7) {
        while (Intrinsics.compare(j6, j7) < 0) {
            iVar = iVar.p(j6);
            j6 += (long) 1;
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0098 A[Catch: all -> 0x008e, LOOP:1: B:30:0x005e->B:42:0x0098, LOOP_END, TryCatch #2 {all -> 0x008e, blocks: (B:25:0x004f, B:27:0x0054, B:30:0x005e, B:32:0x006e, B:34:0x007a, B:36:0x0083, B:39:0x0090, B:42:0x0098, B:43:0x009b), top: B:54:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x009b A[EDGE_INSN: B:58:0x009b->B:43:0x009b BREAK  A[LOOP:1: B:30:0x005e->B:42:0x0098], SYNTHETIC] */
    public static final <T> T F(Function1<? super i, ? extends T> function1) {
        u0<z> u0VarE;
        T t5;
        a aVar = f4867k;
        synchronized (O()) {
            try {
                u0VarE = aVar.E();
                if (u0VarE != null) {
                    f4869m.a(1);
                }
                t5 = (T) h0(aVar, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (u0VarE != null) {
            try {
                List<? extends Function2<? super Set<? extends Object>, ? super g, Unit>> list = f4865i;
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    list.get(i6).invoke(p1.f.a(u0VarE), aVar);
                }
                f4869m.a(-1);
            } catch (Throwable th2) {
                f4869m.a(-1);
                throw th2;
            }
        }
        synchronized (O()) {
            try {
                H();
                if (u0VarE != null) {
                    Object[] objArr = u0VarE.elements;
                    long[] jArr = u0VarE.metadata;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j6 = jArr[i7];
                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i7 != length) {
                                    break;
                                    break;
                                }
                                i7++;
                            } else {
                                int i8 = 8 - ((~(i7 - length)) >>> 31);
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if ((255 & j6) < 128) {
                                        b0((z) objArr[(i7 << 3) + i9]);
                                    }
                                    j6 >>= 8;
                                }
                                if (i8 != 8) {
                                    break;
                                }
                                if (i7 != length) {
                                    break;
                                }
                                i7++;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return t5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G() {
        F(f4857a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H() {
        w<z> wVar = f4864h;
        int size = wVar.getSize();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= size) {
                break;
            }
            m0<z> m0Var = wVar.f()[i6];
            z zVar = m0Var != null ? m0Var.get() : null;
            if (zVar != null && a0(zVar)) {
                if (i7 != i6) {
                    wVar.f()[i7] = m0Var;
                    wVar.getHashes()[i7] = wVar.getHashes()[i6];
                }
                i7++;
            }
            i6++;
        }
        for (int i8 = i7; i8 < size; i8++) {
            wVar.f()[i8] = null;
            wVar.getHashes()[i8] = 0;
        }
        if (i7 != size) {
            wVar.g(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g I(g gVar, Function1<Object, Unit> function1, boolean z5) {
        boolean z6 = gVar instanceof b;
        if (z6 || gVar == null) {
            return new l(z6 ? (b) gVar : null, function1, null, false, z5);
        }
        return new m(gVar, function1, false, z5);
    }

    static /* synthetic */ g J(g gVar, Function1 function1, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            function1 = null;
        }
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        return I(gVar, function1, z5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @PublishedApi
    @NotNull
    public static final <T extends b0> T K(@NotNull T t5) throws KotlinNothingValueException {
        T t6;
        g.Companion companion = g.INSTANCE;
        g gVarC = companion.c();
        T t7 = (T) d0(t5, gVarC.getSnapshotId(), gVarC.getInvalid());
        if (t7 != null) {
            return t7;
        }
        synchronized (O()) {
            g gVarC2 = companion.c();
            t6 = (T) d0(t5, gVarC2.getSnapshotId(), gVarC2.getInvalid());
        }
        if (t6 != null) {
            return t6;
        }
        c0();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @PublishedApi
    @NotNull
    public static final <T extends b0> T L(@NotNull T t5, @NotNull g gVar) throws KotlinNothingValueException {
        T t6;
        T t7 = (T) d0(t5, gVar.getSnapshotId(), gVar.getInvalid());
        if (t7 != null) {
            return t7;
        }
        synchronized (O()) {
            t6 = (T) d0(t5, gVar.getSnapshotId(), gVar.getInvalid());
        }
        if (t6 != null) {
            return t6;
        }
        c0();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final g M() {
        g gVarA = f4859c.a();
        return gVarA == null ? f4867k : gVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(i iVar) {
        return Unit.INSTANCE;
    }

    @NotNull
    public static final Object O() {
        return f4860d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Object, Unit> P(final Function1<Object, Unit> function1, final Function1<Object, Unit> function2, boolean z5) {
        if (!z5) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1() { // from class: y1.j
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.j.R(function1, function2, obj);
            }
        };
    }

    static /* synthetic */ Function1 Q(Function1 function1, Function1 function2, boolean z5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        return P(function1, function2, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(Function1 function1, Function1 function2, Object obj) {
        function1.invoke(obj);
        function2.invoke(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Object, Unit> S(final Function1<Object, Unit> function1, final Function1<Object, Unit> function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1() { // from class: y1.l
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.j.T(function1, function2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(Function1 function1, Function1 function2, Object obj) {
        function1.invoke(obj);
        function2.invoke(obj);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final <T extends b0> T U(@NotNull T t5, @NotNull z zVar) {
        T t6 = (T) l0(zVar);
        if (t6 != null) {
            t6.i(Long.MAX_VALUE);
            return t6;
        }
        T t7 = (T) t5.e(Long.MAX_VALUE);
        t7.h(zVar.getFirstStateRecord());
        Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        zVar.v(t7);
        Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return t7;
    }

    @NotNull
    public static final <T extends b0> T V(@NotNull T t5, @NotNull z zVar, @NotNull g gVar) {
        T t6;
        synchronized (O()) {
            t6 = (T) W(t5, zVar, gVar);
        }
        return t6;
    }

    private static final <T extends b0> T W(T t5, z zVar, g gVar) {
        T t6 = (T) U(t5, zVar);
        t6.c(t5);
        t6.i(gVar.getSnapshotId());
        return t6;
    }

    @PublishedApi
    public static final void X(@NotNull g gVar, @NotNull z zVar) {
        gVar.w(gVar.j() + 1);
        Function1<Object, Unit> function1K = gVar.k();
        if (function1K != null) {
            function1K.invoke(zVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final Map<b0, b0> Y(long j6, b bVar, i iVar) throws KotlinNothingValueException {
        long[] jArr;
        Map<b0, b0> map;
        i iVar2;
        long[] jArr2;
        Map<b0, b0> map2;
        int i6;
        u0<z> u0VarE = bVar.E();
        Map<b0, b0> map3 = null;
        if (u0VarE == null) {
            return null;
        }
        i iVarO = bVar.getInvalid().p(bVar.getSnapshotId()).o(bVar.F());
        Object[] objArr = u0VarE.elements;
        long[] jArr3 = u0VarE.metadata;
        int length = jArr3.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i7 = 0;
        while (true) {
            long j7 = jArr3[i7];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8;
                int i9 = 8 - ((~(i7 - length)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((255 & j7) < 128) {
                        z zVar = (z) objArr[(i7 << 3) + i10];
                        map2 = map3;
                        b0 b0VarS = zVar.getFirstStateRecord();
                        i6 = i8;
                        b0 b0VarD0 = d0(b0VarS, j6, iVar);
                        if (b0VarD0 == null) {
                            jArr2 = jArr3;
                        } else {
                            jArr2 = jArr3;
                            b0 b0VarD1 = d0(b0VarS, j6, iVarO);
                            if (b0VarD1 != null && !Intrinsics.areEqual(b0VarD0, b0VarD1)) {
                                b0 b0VarD2 = d0(b0VarS, bVar.getSnapshotId(), bVar.getInvalid());
                                if (b0VarD2 == null) {
                                    c0();
                                    throw new KotlinNothingValueException();
                                }
                                b0 b0VarK = zVar.k(b0VarD1, b0VarD0, b0VarD2);
                                if (b0VarK == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(b0VarD0, b0VarK);
                                map4 = map4;
                            }
                        }
                    } else {
                        jArr2 = jArr3;
                        map2 = map3;
                        i6 = i8;
                    }
                    j7 >>= i6;
                    i10++;
                    j6 = j6;
                    map3 = map2;
                    i8 = i6;
                    jArr3 = jArr2;
                    iVarO = iVarO;
                }
                jArr = jArr3;
                map = map3;
                iVar2 = iVarO;
                if (i9 != i8) {
                    return map4;
                }
            } else {
                jArr = jArr3;
                map = map3;
                iVar2 = iVarO;
            }
            if (i7 == length) {
                return map4;
            }
            i7++;
            map3 = map;
            jArr3 = jArr;
            iVarO = iVar2;
        }
    }

    @NotNull
    public static final <T extends b0> T Z(@NotNull T t5, @NotNull z zVar, @NotNull g gVar, @NotNull T t6) {
        T t7;
        if (gVar.h()) {
            gVar.p(zVar);
        }
        long snapshotId = gVar.getSnapshotId();
        if (t6.getSnapshotId() == snapshotId) {
            return t6;
        }
        synchronized (O()) {
            t7 = (T) U(t5, zVar);
        }
        t7.i(snapshotId);
        if (t6.getSnapshotId() != y1.i.c(1)) {
            gVar.p(zVar);
        }
        return t7;
    }

    private static final boolean a0(z zVar) {
        b0 b0Var;
        long jE = f4863g.e(f4862f);
        b0 b0Var2 = null;
        b0 b0VarS = null;
        int i6 = 0;
        for (b0 b0VarS2 = zVar.getFirstStateRecord(); b0VarS2 != null; b0VarS2 = b0VarS2.getNext()) {
            long jG = b0VarS2.getSnapshotId();
            if (jG != f4858b) {
                if (Intrinsics.compare(jG, jE) >= 0) {
                    i6++;
                } else if (b0Var2 == null) {
                    i6++;
                    b0Var2 = b0VarS2;
                } else {
                    if (Intrinsics.compare(b0VarS2.getSnapshotId(), b0Var2.getSnapshotId()) < 0) {
                        b0Var = b0Var2;
                        b0Var2 = b0VarS2;
                    } else {
                        b0Var = b0VarS2;
                    }
                    if (b0VarS == null) {
                        b0VarS = zVar.getFirstStateRecord();
                        b0 b0Var3 = b0VarS;
                        while (true) {
                            if (b0VarS == null) {
                                b0VarS = b0Var3;
                                break;
                            }
                            if (Intrinsics.compare(b0VarS.getSnapshotId(), jE) >= 0) {
                                break;
                            }
                            if (Intrinsics.compare(b0Var3.getSnapshotId(), b0VarS.getSnapshotId()) < 0) {
                                b0Var3 = b0VarS;
                            }
                            b0VarS = b0VarS.getNext();
                        }
                    }
                    b0Var2.i(f4858b);
                    b0Var2.c(b0VarS);
                    b0Var2 = b0Var;
                }
            }
        }
        return i6 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(z zVar) {
        if (a0(zVar)) {
            f4864h.a(zVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void c0() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends b0> T d0(T t5, long j6, i iVar) {
        T t6 = null;
        while (t5 != null) {
            if (n0(t5, j6, iVar) && (t6 == null || Intrinsics.compare(t6.getSnapshotId(), t5.getSnapshotId()) < 0)) {
                t6 = t5;
            }
            t5 = (T) t5.getNext();
        }
        if (t6 != null) {
            return t6;
        }
        return null;
    }

    @NotNull
    public static final <T extends b0> T e0(@NotNull T t5, @NotNull z zVar) {
        T t6;
        g.Companion companion = g.INSTANCE;
        g gVarC = companion.c();
        Function1<Object, Unit> function1G = gVarC.g();
        if (function1G != null) {
            function1G.invoke(zVar);
        }
        T t7 = (T) d0(t5, gVarC.getSnapshotId(), gVarC.getInvalid());
        if (t7 != null) {
            return t7;
        }
        synchronized (O()) {
            g gVarC2 = companion.c();
            b0 b0VarS = zVar.getFirstStateRecord();
            Intrinsics.checkNotNull(b0VarS, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t6 = (T) d0(b0VarS, gVarC2.getSnapshotId(), gVarC2.getInvalid());
            if (t6 == null) {
                c0();
                throw new KotlinNothingValueException();
            }
        }
        return t6;
    }

    public static final void f0(int i6) {
        f4863g.f(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void g0() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T h0(a aVar, Function1<? super i, ? extends T> function1) {
        long snapshotId = aVar.getSnapshotId();
        T t5 = (T) function1.invoke(f4861e.k(snapshotId));
        long j6 = f4862f;
        f4862f = ((long) 1) + j6;
        f4861e = f4861e.k(snapshotId);
        aVar.v(j6);
        aVar.u(f4861e);
        aVar.w(0);
        aVar.Q(null);
        aVar.q();
        f4861e = f4861e.p(j6);
        return t5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends g> T i0(final Function1<? super i, ? extends T> function1) {
        return (T) F(new Function1() { // from class: y1.m
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.j.j0(function1, (androidx.compose.runtime.snapshots.i) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g j0(Function1 function1, i iVar) {
        g gVar = (g) function1.invoke(iVar);
        synchronized (O()) {
            f4861e = f4861e.p(gVar.getSnapshotId());
            Unit unit = Unit.INSTANCE;
        }
        return gVar;
    }

    public static final int k0(long j6, @NotNull i iVar) {
        int iA;
        long jM = iVar.m(j6);
        synchronized (O()) {
            iA = f4863g.a(jM);
        }
        return iA;
    }

    private static final b0 l0(z zVar) {
        long jE = f4863g.e(f4862f) - ((long) 1);
        i iVarA = i.INSTANCE.a();
        b0 b0Var = null;
        for (b0 b0VarS = zVar.getFirstStateRecord(); b0VarS != null; b0VarS = b0VarS.getNext()) {
            if (b0VarS.getSnapshotId() != f4858b) {
                if (n0(b0VarS, jE, iVarA)) {
                    if (b0Var == null) {
                        b0Var = b0VarS;
                    } else if (Intrinsics.compare(b0VarS.getSnapshotId(), b0Var.getSnapshotId()) >= 0) {
                        return b0Var;
                    }
                }
            }
            return b0VarS;
        }
        return null;
    }

    private static final boolean m0(long j6, long j7, i iVar) {
        return (j7 == f4858b || Intrinsics.compare(j7, j6) > 0 || iVar.l(j7)) ? false : true;
    }

    private static final boolean n0(b0 b0Var, long j6, i iVar) {
        return m0(j6, b0Var.getSnapshotId(), iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(g gVar) {
        long jE;
        if (f4861e.l(gVar.getSnapshotId())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Snapshot is not open: snapshotId=");
        sb.append(gVar.getSnapshotId());
        sb.append(", disposed=");
        sb.append(gVar.getDisposed());
        sb.append(", applied=");
        b bVar = gVar instanceof b ? (b) gVar : null;
        sb.append(bVar != null ? Boolean.valueOf(bVar.D()) : "read-only");
        sb.append(", lowestPin=");
        synchronized (O()) {
            jE = f4863g.e(-1L);
        }
        sb.append(jE);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @PublishedApi
    @NotNull
    public static final <T extends b0> T p0(@NotNull T t5, @NotNull z zVar, @NotNull g gVar) throws KotlinNothingValueException {
        T t6;
        if (gVar.h()) {
            gVar.p(zVar);
        }
        long snapshotId = gVar.getSnapshotId();
        T t7 = (T) d0(t5, snapshotId, gVar.getInvalid());
        if (t7 == null) {
            c0();
            throw new KotlinNothingValueException();
        }
        if (t7.getSnapshotId() == gVar.getSnapshotId()) {
            return t7;
        }
        synchronized (O()) {
            t6 = (T) d0(zVar.getFirstStateRecord(), snapshotId, gVar.getInvalid());
            if (t6 == null) {
                c0();
                throw new KotlinNothingValueException();
            }
            if (t6.getSnapshotId() != snapshotId) {
                t6 = (T) W(t6, zVar, gVar);
            }
        }
        Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (t7.getSnapshotId() != y1.i.c(1)) {
            gVar.p(zVar);
        }
        return t6;
    }
}
