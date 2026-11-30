package androidx.compose.ui.layout;

import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.ui.platform.w2;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.i2;
import p008n1.q4;
import p008n1.t3;
import p008n1.x3;
import x2.w0;
import z2.d1;
import z2.j2;
import z2.k2;
import z2.l2;
import z2.n0;
import z2.p1;
import z2.u0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0003DcYB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u0004\u0018\u00010\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u000e*\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u000e*\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010$J/\u0010*\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u00020\u000e*\u00020\u00122\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020\u000e*\u00020\u0012H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0002032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u00020\u000e*\u00020\u00122\u0006\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b>\u0010.J-\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010$J\u000f\u0010C\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010$J\u000f\u0010D\u001a\u00020\u000eH\u0016¢\u0006\u0004\bD\u0010$J+\u0010E\u001a\b\u0012\u0004\u0012\u00020?0\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bE\u0010AJ\u0015\u0010G\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u0018¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u000e¢\u0006\u0004\bI\u0010$J,\u0010Q\u001a\u00020P2\u001d\u0010O\u001a\u0019\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0J¢\u0006\u0002\bN¢\u0006\u0004\bQ\u0010RJ%\u0010S\u001a\u0002032\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bS\u0010TJ%\u0010V\u001a\u00020U2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u000e¢\u0006\u0004\bX\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010a\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010b\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010IR\u0016\u0010l\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010IR \u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\"\u0010q\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010oR\u0018\u0010u\u001a\u00060rR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u00060vR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\"\u0010{\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010oR\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R$\u0010\u0081\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u0002030m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010oR \u0010\u0085\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010IR\u0017\u0010\u0088\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010IR\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"Landroidx/compose/ui/layout/k;", "Ln1/i;", "Lz2/j0;", "root", "Landroidx/compose/ui/layout/h0;", "slotReusePolicy", "<init>", "(Lz2/j0;Landroidx/compose/ui/layout/h0;)V", "node", "", "slotId", "", "pausable", "Lkotlin/Function0;", "", "content", "V", "(Lz2/j0;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/k$b;", "nodeState", "U", "(Lz2/j0;Landroidx/compose/ui/layout/k$b;Z)V", "", "foldedChildren", "", "index", "H", "(Ljava/util/List;I)Ljava/lang/Object;", "Lz2/p1;", "executor", "A", "(Landroidx/compose/ui/layout/k$b;Lz2/p1;)V", "deactivate", "J", "(Z)V", "B", "()V", "P", "(Lz2/j0;)V", "W", "(Ljava/lang/Object;)Lz2/j0;", "E", "N", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Z)V", "forceDeactivate", "Q", "(Landroidx/compose/ui/layout/k$b;Z)V", "w", "(Landroidx/compose/ui/layout/k$b;)V", "D", "(Ljava/lang/Object;)V", "Landroidx/compose/ui/layout/g0$b;", "z", "(Ljava/lang/Object;)Landroidx/compose/ui/layout/g0$b;", "y", "(I)Lz2/j0;", "from", "to", "count", "K", "(III)V", "shouldComplete", "t", "Lx2/c0;", "v", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "o", "g", "b", "T", "startIndex", "C", "(I)V", "I", "Lkotlin/Function2;", "Lx2/w0;", "Lx3/b;", "Lx2/e0;", "Lkotlin/ExtensionFunctionType;", "block", "Lx2/d0;", "x", "(Lkotlin/jvm/functions/Function2;)Lx2/d0;", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/g0$b;", "Landroidx/compose/ui/layout/g0$a;", "O", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/g0$a;", "F", "a", "Lz2/j0;", "Ln1/y;", "Ln1/y;", "getCompositionContext", "()Ln1/y;", "R", "(Ln1/y;)V", "compositionContext", "value", "c", "Landroidx/compose/ui/layout/h0;", "getSlotReusePolicy", "()Landroidx/compose/ui/layout/h0;", "S", "(Landroidx/compose/ui/layout/h0;)V", "d", "currentIndex", "e", "currentApproachIndex", "Landroidx/collection/t0;", "f", "Landroidx/collection/t0;", "nodeToNodeState", "slotIdToNode", "Landroidx/compose/ui/layout/k$c;", "h", "Landroidx/compose/ui/layout/k$c;", "scope", "Landroidx/compose/ui/layout/k$a;", "i", "Landroidx/compose/ui/layout/k$a;", "approachMeasureScope", "j", "precomposeMap", "Landroidx/compose/ui/layout/h0$a;", "k", "Landroidx/compose/ui/layout/h0$a;", "reusableSlotIdsSet", "l", "approachPrecomposeSlotHandleMap", "Lp1/c;", "m", "Lp1/c;", "approachComposedSlotIds", "n", "reusableCount", "precomposedCount", "", "p", "Ljava/lang/String;", "NoIntrinsicsMessage", "G", "()Lz2/p1;", "outOfFrameExecutor", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1351:1\n1184#1:1380\n1184#1:1391\n1184#1:1504\n1184#1:1509\n1184#1:1523\n1107#2:1352\n1085#2,2:1353\n57#3,4:1355\n66#3,4:1360\n103#3,4:1365\n103#3,4:1371\n103#3,4:1432\n103#3,4:1436\n103#3,4:1440\n57#3,4:1472\n57#3,4:1476\n103#3,4:1529\n683#4:1359\n683#4:1369\n842#4:1445\n844#4,4:1459\n848#4:1469\n683#4:1470\n1#5:1364\n1#5:1370\n1#5:1444\n1#5:1471\n1#5:1533\n604#6,5:1375\n610#6:1385\n604#6,5:1386\n610#6:1396\n604#6,7:1397\n604#6,5:1518\n610#6:1528\n1220#7,4:1381\n1220#7,4:1392\n1220#7,2:1404\n1222#7,2:1430\n1220#7,4:1505\n1220#7,4:1510\n1220#7,4:1514\n1220#7,4:1524\n372#8,3:1406\n329#8,6:1409\n339#8,3:1416\n342#8,9:1420\n375#8:1429\n329#8,6:1446\n339#8,3:1453\n342#8,2:1457\n345#8,6:1463\n372#8,3:1480\n329#8,6:1483\n339#8,3:1490\n342#8,9:1494\n375#8:1503\n1399#9:1415\n1270#9:1419\n1399#9:1452\n1270#9:1456\n1399#9:1489\n1270#9:1493\n35#10,5:1534\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n659#1:1380\n743#1:1391\n1176#1:1504\n1180#1:1509\n1190#1:1523\n544#1:1352\n544#1:1353,2\n573#1:1355,4\n586#1:1360,4\n597#1:1365,4\n655#1:1371,4\n813#1:1432,4\n819#1:1436,4\n823#1:1440,4\n1029#1:1472,4\n1031#1:1476,4\n1290#1:1529,4\n583#1:1359\n624#1:1369\n927#1:1445\n927#1:1459,4\n927#1:1469\n974#1:1470\n583#1:1364\n624#1:1370\n974#1:1471\n658#1:1375,5\n658#1:1385\n727#1:1386,5\n727#1:1396\n779#1:1397,7\n1189#1:1518,5\n1189#1:1528\n659#1:1381,4\n743#1:1392,4\n797#1:1404,2\n797#1:1430,2\n1176#1:1505,4\n1180#1:1510,4\n1184#1:1514,4\n1190#1:1524,4\n798#1:1406,3\n798#1:1409,6\n798#1:1416,3\n798#1:1420,9\n798#1:1429\n927#1:1446,6\n927#1:1453,3\n927#1:1457,2\n927#1:1463,6\n1158#1:1480,3\n1158#1:1483,6\n1158#1:1490,3\n1158#1:1494,9\n1158#1:1503\n798#1:1415\n798#1:1419\n927#1:1452\n927#1:1456\n1158#1:1489\n1158#1:1493\n1319#1:1534,5\n*E\n"})
public final class k implements p008n1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z2.j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p008n1.y compositionContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h0 slotReusePolicy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int currentIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int currentApproachIndex;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int reusableCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int precomposedCount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<z2.j0, b> nodeToNodeState = g1.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, z2.j0> slotIdToNode = g1.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c scope = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a approachMeasureScope = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, z2.j0> precomposeMap = g1.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h0.a reusableSlotIdsSet = new h0.a(null, 1, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, g0.b> approachPrecomposeSlotHandleMap = g1.c();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<Object> approachComposedSlotIds = new p1.c<>(new Object[16], 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    @Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJM\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJh\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0019\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010!\u001a\u00020 *\u00020\u001fH\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010$\u001a\u00020 *\u00020#H\u0097\u0001¢\u0006\u0004\b$\u0010%J\u0014\u0010&\u001a\u00020\u000e*\u00020\u001fH\u0097\u0001¢\u0006\u0004\b&\u0010'J\u0014\u0010(\u001a\u00020\u000e*\u00020#H\u0097\u0001¢\u0006\u0004\b(\u0010)J\u0014\u0010*\u001a\u00020\u001f*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b*\u0010+J\u0014\u0010,\u001a\u00020\u001f*\u00020 H\u0097\u0001¢\u0006\u0004\b,\u0010\"J\u0014\u0010-\u001a\u00020\u001f*\u00020#H\u0097\u0001¢\u0006\u0004\b-\u0010%J\u0014\u0010.\u001a\u00020#*\u00020 H\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020#*\u00020\u001fH\u0097\u0001¢\u0006\u0004\b0\u0010/J\u0014\u00103\u001a\u000202*\u000201H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00105\u001a\u000201*\u000202H\u0097\u0001¢\u0006\u0004\b5\u00104R\u0014\u00109\u001a\u0002068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bA\u0010?¨\u0006C"}, d2 = {"Landroidx/compose/ui/layout/k$a;", "Lx2/w0;", "Landroidx/compose/ui/layout/m;", "<init>", "(Landroidx/compose/ui/layout/k;)V", "", "slotId", "Lkotlin/Function0;", "", "content", "", "Lx2/c0;", "W0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", "width", "height", "", "Lx2/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/v$a;", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Lx2/e0;", "E1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "Lx2/t0;", "rulers", "Z1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "Lx3/h;", "", "T1", "(F)F", "Lx3/v;", "v1", "(J)F", "r1", "(F)I", "Y1", "(J)I", "v0", "(I)F", "w0", "P", "V", "(F)J", "X0", "Lx3/k;", "Lh2/k;", "K0", "(J)J", "O", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "", "m1", "()Z", "isLookingAhead", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements w0, m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ c f5426a;

        public a() {
            this.f5426a = k.this.scope;
        }

        @Override // androidx.compose.ui.layout.m
        @NotNull
        public x2.e0 E1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @NotNull Function1<? super v.a, Unit> placementBlock) {
            return this.f5426a.E1(width, height, alignmentLines, placementBlock);
        }

        @Override // x3.d
        public long K0(long j6) {
            return this.f5426a.K0(j6);
        }

        @Override // x3.d
        public long O(long j6) {
            return this.f5426a.O(j6);
        }

        @Override // x3.l
        public float P(long j6) {
            return this.f5426a.P(j6);
        }

        @Override // x3.l
        /* JADX INFO: renamed from: Q1 */
        public float getFontScale() {
            return this.f5426a.getFontScale();
        }

        @Override // x3.d
        public float T1(float f6) {
            return this.f5426a.T1(f6);
        }

        @Override // x3.d
        public long V(float f6) {
            return this.f5426a.V(f6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // x2.w0
        @NotNull
        public List<x2.c0> W0(@Nullable Object slotId, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) {
            z2.j0 j0Var = (z2.j0) k.this.slotIdToNode.e(slotId);
            return (j0Var == null || k.this.root.T().indexOf(j0Var) >= k.this.currentIndex) ? k.this.v(slotId, content) : j0Var.P();
        }

        @Override // x3.l
        public long X0(float f6) {
            return this.f5426a.X0(f6);
        }

        @Override // x3.d
        public int Y1(long j6) {
            return this.f5426a.Y1(j6);
        }

        @Override // androidx.compose.ui.layout.m
        @NotNull
        public x2.e0 Z1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @Nullable Function1<? super x2.t0, Unit> rulers, @NotNull Function1<? super v.a, Unit> placementBlock) {
            return this.f5426a.Z1(width, height, alignmentLines, rulers, placementBlock);
        }

        @Override // x3.d
        public float getDensity() {
            return this.f5426a.getDensity();
        }

        @Override // x2.o
        @NotNull
        public x3.t getLayoutDirection() {
            return this.f5426a.getLayoutDirection();
        }

        @Override // x2.o
        public boolean m1() {
            return this.f5426a.m1();
        }

        @Override // x3.d
        public int r1(float f6) {
            return this.f5426a.r1(f6);
        }

        @Override // x3.d
        public float v0(int i6) {
            return this.f5426a.v0(i6);
        }

        @Override // x3.d
        public float v1(long j6) {
            return this.f5426a.v1(j6);
        }

        @Override // x3.d
        public float w0(float f6) {
            return this.f5426a.w0(f6);
        }
    }

    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJg\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\u0002\b\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/ui/layout/k$c;", "Lx2/w0;", "<init>", "(Landroidx/compose/ui/layout/k;)V", "", "slotId", "Lkotlin/Function0;", "", "content", "", "Lx2/c0;", "W0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", "width", "height", "", "Lx2/a;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/v$a;", "placementBlock", "Lx2/e0;", "Z1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "Lx3/t;", "a", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "q", "(Lx3/t;)V", "layoutDirection", "", "b", "F", "getDensity", "()F", "g", "(F)V", "density", "c", "Q1", "j", "fontScale", "", "m1", "()Z", "isLookingAhead", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1351:1\n394#2:1352\n395#2,2:1355\n398#2:1358\n57#3,2:1353\n60#3:1357\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n*L\n1240#1:1352\n1240#1:1355,2\n1240#1:1358\n1240#1:1353,2\n1240#1:1357\n*E\n"})
    private final class c implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private x3.t layoutDirection = x3.t.Rtl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private float density;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float fontScale;

        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/k$c$a", "Lx2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lx2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements x2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f5440a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f5441b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map<x2.a, Integer> f5442c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1<x2.t0, Unit> f5443d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f5444e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ k f5445f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1<v.a, Unit> f5446g;

            /* JADX WARN: Multi-variable type inference failed */
            a(int i6, int i7, Map<x2.a, Integer> map, Function1<? super x2.t0, Unit> function1, c cVar, k kVar, Function1<? super v.a, Unit> function2) {
                this.f5440a = i6;
                this.f5441b = i7;
                this.f5442c = map;
                this.f5443d = function1;
                this.f5444e = cVar;
                this.f5445f = kVar;
                this.f5446g = function2;
            }

            @Override // x2.e0
            public int getHeight() {
                return this.f5441b;
            }

            @Override // x2.e0
            public int getWidth() {
                return this.f5440a;
            }

            @Override // x2.e0
            public Map<x2.a, Integer> q() {
                return this.f5442c;
            }

            @Override // x2.e0
            public Function1<x2.t0, Unit> r() {
                return this.f5443d;
            }

            @Override // x2.e0
            public void s() {
                z2.t0 lookaheadDelegate;
                if (!this.f5444e.m1() || (lookaheadDelegate = this.f5445f.root.X().getLookaheadDelegate()) == null) {
                    this.f5446g.invoke(this.f5445f.root.X().getPlacementScope());
                } else {
                    this.f5446g.invoke(lookaheadDelegate.getPlacementScope());
                }
            }
        }

        public c() {
        }

        @Override // x3.l
        /* JADX INFO: renamed from: Q1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }

        @Override // x2.w0
        @NotNull
        public List<x2.c0> W0(@Nullable Object slotId, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) {
            return k.this.T(slotId, content);
        }

        @Override // androidx.compose.ui.layout.m
        @NotNull
        public x2.e0 Z1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @Nullable Function1<? super x2.t0, Unit> rulers, @NotNull Function1<? super v.a, Unit> placementBlock) {
            if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
                w2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(width, height, alignmentLines, rulers, this, k.this, placementBlock);
        }

        public void g(float f6) {
            this.density = f6;
        }

        @Override // x3.d
        public float getDensity() {
            return this.density;
        }

        @Override // x2.o
        @NotNull
        public x3.t getLayoutDirection() {
            return this.layoutDirection;
        }

        public void j(float f6) {
            this.fontScale = f6;
        }

        @Override // x2.o
        public boolean m1() {
            return k.this.root.f0() == z2.j0.e.LookaheadLayingOut || k.this.root.f0() == z2.j0.e.LookaheadMeasuring;
        }

        public void q(@NotNull x3.t tVar) {
            this.layoutDirection = tVar;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/ui/layout/k$d", "Lz2/j0$f;", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n1#1,1351:1\n943#2,5:1352\n943#2,5:1357\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n905#1:1352,5\n916#1:1357,5\n*E\n"})
    public static final class d extends z2.j0.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<w0, x3.b, x2.e0> f5448c;

        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/k$d$a", "Lx2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lx2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,946:1\n906#2,5:947\n*E\n"})
        public static final class a implements x2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ x2.e0 f5449a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f5450b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f5451c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ x2.e0 f5452d;

            public a(x2.e0 e0Var, k kVar, int i6, x2.e0 e0Var2) {
                this.f5450b = kVar;
                this.f5451c = i6;
                this.f5452d = e0Var2;
                this.f5449a = e0Var;
            }

            @Override // x2.e0
            public int getHeight() {
                return this.f5449a.getHeight();
            }

            @Override // x2.e0
            public int getWidth() {
                return this.f5449a.getWidth();
            }

            @Override // x2.e0
            public Map<x2.a, Integer> q() {
                return this.f5449a.q();
            }

            @Override // x2.e0
            public Function1<x2.t0, Unit> r() {
                return this.f5449a.r();
            }

            @Override // x2.e0
            public void s() {
                this.f5450b.currentApproachIndex = this.f5451c;
                this.f5452d.s();
                this.f5450b.E();
            }
        }

        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/k$d$b", "Lx2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lx2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,946:1\n917#2,4:947\n*E\n"})
        public static final class b implements x2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ x2.e0 f5453a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f5454b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f5455c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ x2.e0 f5456d;

            public b(x2.e0 e0Var, k kVar, int i6, x2.e0 e0Var2) {
                this.f5454b = kVar;
                this.f5455c = i6;
                this.f5456d = e0Var2;
                this.f5453a = e0Var;
            }

            @Override // x2.e0
            public int getHeight() {
                return this.f5453a.getHeight();
            }

            @Override // x2.e0
            public int getWidth() {
                return this.f5453a.getWidth();
            }

            @Override // x2.e0
            public Map<x2.a, Integer> q() {
                return this.f5453a.q();
            }

            @Override // x2.e0
            public Function1<x2.t0, Unit> r() {
                return this.f5453a.r();
            }

            @Override // x2.e0
            public void s() {
                this.f5454b.currentIndex = this.f5455c;
                this.f5456d.s();
                k kVar = this.f5454b;
                kVar.C(kVar.currentIndex);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super w0, ? super x3.b, ? extends x2.e0> function2, String str) {
            super(str);
            this.f5448c = function2;
        }

        @Override // x2.d0
        public x2.e0 c(m mVar, List<? extends x2.c0> list, long j6) {
            k.this.scope.q(mVar.getLayoutDirection());
            k.this.scope.g(mVar.getDensity());
            k.this.scope.j(mVar.getFontScale());
            if (mVar.m1() || k.this.root.getLookaheadRoot() == null) {
                k.this.currentIndex = 0;
                x2.e0 e0Var = (x2.e0) this.f5448c.invoke(k.this.scope, x3.b.a(j6));
                return new b(e0Var, k.this, k.this.currentIndex, e0Var);
            }
            k.this.currentApproachIndex = 0;
            x2.e0 e0Var2 = (x2.e0) this.f5448c.invoke(k.this.approachMeasureScope, x3.b.a(j6));
            return new a(e0Var2, k.this, k.this.currentApproachIndex, e0Var2);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/layout/k$e", "Landroidx/compose/ui/layout/g0$b;", "", "dispose", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e implements g0.b {
        e() {
        }

        @Override // androidx.compose.ui.layout.g0.b
        public void dispose() {
        }
    }

    @Metadata(d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/compose/ui/layout/k$f", "Landroidx/compose/ui/layout/g0$b;", "", "dispose", "()V", "", "index", "Lx3/b;", "constraints", "d", "(IJ)V", "", "key", "Lkotlin/Function1;", "Lz2/k2;", "Lz2/j2;", "block", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lx3/r;", "c", "(I)J", "Landroidx/collection/k0;", "Landroidx/collection/k0;", "getHasPremeasured", "()Landroidx/collection/k0;", "hasPremeasured", "b", "()I", "placeablesCount", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1351:1\n103#2,4:1352\n1220#3,4:1356\n30#4:1360\n80#5:1361\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2\n*L\n1072#1:1352,4\n1075#1:1356,4\n1100#1:1360\n1100#1:1361\n*E\n"})
    public static final class f implements g0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final androidx.collection.k0 hasPremeasured = androidx.collection.u.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f5459c;

        f(Object obj) {
            this.f5459c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public void a(Object key, Function1<? super k2, ? extends j2> block) {
            d1 nodes;
            androidx.compose.ui.e.c head;
            z2.j0 j0Var = (z2.j0) k.this.precomposeMap.e(this.f5459c);
            if (j0Var == null || (nodes = j0Var.getNodes()) == null || (head = nodes.getHead()) == null) {
                return;
            }
            l2.e(head, key, block);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public int b() {
            List<z2.j0> listQ;
            z2.j0 j0Var = (z2.j0) k.this.precomposeMap.e(this.f5459c);
            if (j0Var == null || (listQ = j0Var.Q()) == null) {
                return 0;
            }
            return listQ.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public long c(int index) {
            z2.j0 j0Var = (z2.j0) k.this.precomposeMap.e(this.f5459c);
            if (j0Var != null && j0Var.t()) {
                int size = j0Var.Q().size();
                if (index < 0 || index >= size) {
                    w2.a.d("Index (" + index + ") is out of bound of [0, " + size + ')');
                }
                if (this.hasPremeasured.a(index)) {
                    int iF0 = j0Var.Q().get(index).F0();
                    return x3.r.c((((long) j0Var.Q().get(index).W()) & 4294967295L) | (((long) iF0) << 32));
                }
            }
            return x3.r.INSTANCE.a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public void d(int index, long constraints) {
            z2.j0 j0Var = (z2.j0) k.this.precomposeMap.e(this.f5459c);
            if (j0Var == null || !j0Var.t()) {
                return;
            }
            int size = j0Var.Q().size();
            if (index < 0 || index >= size) {
                w2.a.d("Index (" + index + ") is out of bound of [0, " + size + ')');
            }
            if (j0Var.v()) {
                w2.a.a("Pre-measure called on node that is not placed");
            }
            z2.j0 j0Var2 = k.this.root;
            j0Var2.ignoreRemeasureRequests = true;
            n0.b(j0Var).i(j0Var.Q().get(index), constraints);
            Unit unit = Unit.INSTANCE;
            j0Var2.ignoreRemeasureRequests = false;
            this.hasPremeasured.g(index);
        }

        @Override // androidx.compose.ui.layout.g0.b
        public void dispose() {
            k.this.D(this.f5459c);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ b f5460l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(b bVar) {
            super(0);
            this.f5460l = bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m20invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m20invoke() {
            t3 composition;
            if (this.f5460l.a() || (composition = this.f5460l.getComposition()) == null) {
                return;
            }
            composition.deactivate();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/compose/ui/layout/k$h", "", "Ln1/x3;", "shouldPause", "", "b", "(Ln1/x3;)Z", "Landroidx/compose/ui/layout/g0$b;", "apply", "()Landroidx/compose/ui/layout/g0$b;", "", "cancel", "()V", "a", "Z", "()Z", "isComplete", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h implements g0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean isComplete = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f5463c;

        h(Object obj) {
            this.f5463c = obj;
        }

        @Override // androidx.compose.ui.layout.g0.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getIsComplete() {
            return this.isComplete;
        }

        @Override // androidx.compose.ui.layout.g0.a
        public g0.b apply() {
            return k.this.z(this.f5463c);
        }

        @Override // androidx.compose.ui.layout.g0.a
        public boolean b(x3 shouldPause) {
            return true;
        }

        @Override // androidx.compose.ui.layout.g0.a
        public void cancel() {
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"androidx/compose/ui/layout/k$i", "", "", "cancel", "()V", "Ln1/x3;", "shouldPause", "", "b", "(Ln1/x3;)Z", "Landroidx/compose/ui/layout/g0$b;", "apply", "()Landroidx/compose/ui/layout/g0$b;", "Landroidx/compose/ui/layout/k$b;", "c", "()Landroidx/compose/ui/layout/k$b;", "nodeState", "a", "()Z", "isComplete", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n+ 5 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n1#1,1351:1\n1#2:1352\n604#3,5:1353\n610#3:1363\n1184#4:1358\n1220#5,4:1359\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n*L\n1138#1:1353,5\n1138#1:1363\n1139#1:1358\n1139#1:1359,4\n*E\n"})
    public static final class i implements g0.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f5465b;

        i(Object obj) {
            this.f5465b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final b c() {
            z2.j0 j0Var = (z2.j0) k.this.precomposeMap.e(this.f5465b);
            if (j0Var != null) {
                return (b) k.this.nodeToNodeState.e(j0Var);
            }
            return null;
        }

        @Override // androidx.compose.ui.layout.g0.a
        /* JADX INFO: renamed from: a */
        public boolean getIsComplete() {
            p008n1.l2 pausedComposition;
            b bVarC = c();
            if (bVarC == null || (pausedComposition = bVarC.getPausedComposition()) == null) {
                return true;
            }
            return pausedComposition.a();
        }

        @Override // androidx.compose.ui.layout.g0.a
        public g0.b apply() {
            b bVarC = c();
            if (bVarC != null) {
                k.this.t(bVarC, false);
            }
            return k.this.z(this.f5465b);
        }

        @Override // androidx.compose.ui.layout.g0.a
        public boolean b(x3 shouldPause) {
            b bVarC = c();
            p008n1.l2 pausedComposition = bVarC != null ? bVarC.getPausedComposition() : null;
            if (pausedComposition == null || pausedComposition.a()) {
                return true;
            }
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            k kVar = k.this;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                z2.j0 j0Var = kVar.root;
                j0Var.ignoreRemeasureRequests = true;
                boolean zB = pausedComposition.b(shouldPause);
                j0Var.ignoreRemeasureRequests = false;
                return zB;
            } finally {
                companion.l(gVarD, gVarE, function1G);
            }
        }

        @Override // androidx.compose.ui.layout.g0.a
        public void cancel() {
            b bVarC = c();
            if ((bVarC != null ? bVarC.getPausedComposition() : null) != null) {
                k.this.D(this.f5465b);
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$4$1$composable$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1351:1\n166#2,10:1352\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$4$1$composable$1\n*L\n684#1:1352,10\n*E\n"})
    static final class j extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ b f5466l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f5467p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(b bVar, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            super(2);
            this.f5466l = bVar;
            this.f5467p = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1524156494, i6, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:683)");
            }
            boolean zA = this.f5466l.a();
            Function2<p008n1.m, Integer, Unit> function2 = this.f5467p;
            mVar.m(207, Boolean.valueOf(zA));
            boolean zT = mVar.t(zA);
            if (zA) {
                function2.invoke(mVar, 0);
            } else {
                mVar.a(zT);
            }
            mVar.K();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public k(@NotNull z2.j0 j0Var, @NotNull h0 h0Var) {
        this.root = j0Var;
        this.slotReusePolicy = h0Var;
    }

    private final void A(b bVar, p1 p1Var) {
        p1Var.k(new g(bVar));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[LOOP:0: B:5:0x0013->B:17:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[EDGE_INSN: B:21:0x0053->B:18:0x0053 BREAK  A[LOOP:0: B:5:0x0013->B:17:0x0050], SYNTHETIC] */
    private final void B() throws KotlinNothingValueException {
        t3 composition;
        z2.j0 j0Var = this.root;
        j0Var.ignoreRemeasureRequests = true;
        t0<z2.j0, b> t0Var = this.nodeToNodeState;
        Object[] objArr = t0Var.values;
        long[] jArr = t0Var.metadata;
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
                        if ((255 & j6) < 128 && (composition = ((b) objArr[(i6 << 3) + i8]).getComposition()) != null) {
                            composition.dispose();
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
        this.root.x1();
        Unit unit = Unit.INSTANCE;
        j0Var.ignoreRemeasureRequests = false;
        this.nodeToNodeState.k();
        this.slotIdToNode.k();
        this.precomposedCount = 0;
        this.reusableCount = 0;
        this.precomposeMap.k();
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(Object slotId) {
        I();
        z2.j0 j0VarU = this.precomposeMap.u(slotId);
        if (j0VarU != null) {
            if (!(this.precomposedCount > 0)) {
                w2.a.b("No pre-composed items to dispose");
            }
            int iIndexOf = this.root.T().indexOf(j0VarU);
            if (!(iIndexOf >= this.root.T().size() - this.precomposedCount)) {
                w2.a.b("Item is not in pre-composed item range");
            }
            this.reusableCount++;
            this.precomposedCount--;
            b bVarE = this.nodeToNodeState.e(j0VarU);
            if (bVarE != null) {
                w(bVarE);
            }
            int size = (this.root.T().size() - this.precomposedCount) - this.reusableCount;
            K(iIndexOf, size, 1);
            C(size);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        t0<Object, g0.b> t0Var = this.approachPrecomposeSlotHandleMap;
        long[] jArr = t0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        int i9 = (i6 << 3) + i8;
                        Object obj = t0Var.keys[i9];
                        g0.b bVar = (g0.b) t0Var.values[i9];
                        int iP = this.approachComposedSlotIds.p(obj);
                        if (iP < 0 || iP >= this.currentApproachIndex) {
                            bVar.dispose();
                            t0Var.v(i9);
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    private final p1 G() {
        if (b2.h.isOutOfFrameDeactivationEnabled) {
            return n0.b(this.root).getOutOfFrameExecutor();
        }
        return null;
    }

    private final Object H(List<z2.j0> foldedChildren, int index) {
        b bVarE = this.nodeToNodeState.e(foldedChildren.get(index));
        Intrinsics.checkNotNull(bVarE);
        return bVarE.getSlotId();
    }

    private final void J(boolean deactivate) {
        this.precomposedCount = 0;
        this.precomposeMap.k();
        List<z2.j0> listT = this.root.T();
        int size = listT.size();
        if (this.reusableCount != size) {
            this.reusableCount = size;
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            for (int i6 = 0; i6 < size; i6++) {
                try {
                    z2.j0 j0Var = listT.get(i6);
                    b bVarE = this.nodeToNodeState.e(j0Var);
                    if (bVarE != null && bVarE.a()) {
                        P(j0Var);
                        Q(bVarE, deactivate);
                        bVarE.q(f0.f5357a);
                    }
                } catch (Throwable th) {
                    companion.l(gVarD, gVarE, function1G);
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
            companion.l(gVarD, gVarE, function1G);
            this.slotIdToNode.k();
        }
        I();
    }

    private final void K(int from, int to, int count) {
        z2.j0 j0Var = this.root;
        j0Var.ignoreRemeasureRequests = true;
        this.root.o1(from, to, count);
        Unit unit = Unit.INSTANCE;
        j0Var.ignoreRemeasureRequests = false;
    }

    static /* synthetic */ void L(k kVar, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            i8 = 1;
        }
        kVar.K(i6, i7, i8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void N(Object slotId, Function2<? super p008n1.m, ? super Integer, Unit> content, boolean pausable) throws KotlinNothingValueException {
        if (this.root.t()) {
            I();
            if (this.slotIdToNode.c(slotId)) {
                return;
            }
            this.approachPrecomposeSlotHandleMap.u(slotId);
            t0<Object, z2.j0> t0Var = this.precomposeMap;
            z2.j0 j0VarE = t0Var.e(slotId);
            if (j0VarE == null) {
                j0VarE = W(slotId);
                if (j0VarE != null) {
                    K(this.root.T().indexOf(j0VarE), this.root.T().size(), 1);
                    this.precomposedCount++;
                } else {
                    j0VarE = y(this.root.T().size());
                    this.precomposedCount++;
                }
                t0Var.x(slotId, j0VarE);
            }
            V(j0VarE, slotId, pausable, content);
        }
    }

    private final void P(z2.j0 j0Var) {
        z2.w0 w0VarL0 = j0Var.l0();
        z2.j0.g gVar = z2.j0.g.NotUsed;
        w0VarL0.x2(gVar);
        u0 u0VarI0 = j0Var.i0();
        if (u0VarI0 != null) {
            u0VarI0.v2(gVar);
        }
    }

    private final void Q(b bVar, boolean z5) {
        t3 composition;
        if (z5 || !bVar.getComposedWithReusableContentHost()) {
            bVar.j(q4.d(Boolean.FALSE, null, 2, null));
        } else {
            bVar.i(false);
        }
        if (bVar.getPausedComposition() != null) {
            w(bVar);
            return;
        }
        if (z5) {
            t3 composition2 = bVar.getComposition();
            if (composition2 != null) {
                composition2.deactivate();
                return;
            }
            return;
        }
        p1 p1VarG = G();
        if (p1VarG != null) {
            A(bVar, p1VarG);
        } else {
            if (bVar.getComposedWithReusableContentHost() || (composition = bVar.getComposition()) == null) {
                return;
            }
            composition.deactivate();
        }
    }

    private final void U(z2.j0 node, b nodeState, boolean pausable) {
        if (!(nodeState.getPausedComposition() == null)) {
            w2.a.a("new subcompose call while paused composition is still active");
        }
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            z2.j0 j0Var = this.root;
            j0Var.ignoreRemeasureRequests = true;
            t3 composition = nodeState.getComposition();
            p008n1.y yVar = this.compositionContext;
            if (yVar == null) {
                w2.a.c("parent composition reference not set");
                throw new KotlinNothingValueException();
            }
            if (composition == null || composition.e()) {
                composition = pausable ? w2.a(node, yVar) : w2.b(node, yVar);
            }
            nodeState.l(composition);
            Function2<? super p008n1.m, ? super Integer, Unit> function2D = nodeState.d();
            if (G() != null) {
                nodeState.k(false);
            } else {
                nodeState.k(true);
                function2D = v1.v.c(1524156494, true, new j(nodeState, function2D));
            }
            if (pausable) {
                Intrinsics.checkNotNull(composition, "null cannot be cast to non-null type androidx.compose.runtime.PausableComposition");
                if (nodeState.getForceReuse()) {
                    nodeState.p(((i2) composition).k(function2D));
                } else {
                    nodeState.p(((i2) composition).c(function2D));
                }
            } else if (nodeState.getForceReuse()) {
                composition.j(function2D);
            } else {
                composition.f(function2D);
            }
            nodeState.o(false);
            Unit unit = Unit.INSTANCE;
            j0Var.ignoreRemeasureRequests = false;
            companion.l(gVarD, gVarE, function1G);
        } catch (Throwable th) {
            companion.l(gVarD, gVarE, function1G);
            throw th;
        }
    }

    private final void V(z2.j0 node, Object slotId, boolean pausable, Function2<? super p008n1.m, ? super Integer, Unit> content) {
        t0<z2.j0, b> t0Var = this.nodeToNodeState;
        b bVarE = t0Var.e(node);
        if (bVarE == null) {
            b bVar = new b(slotId, x2.g.f22747a.a(), null, 4, null);
            t0Var.x(node, bVar);
            bVarE = bVar;
        }
        b bVar2 = bVarE;
        boolean z5 = bVar2.d() != content;
        if (bVar2.getPausedComposition() != null) {
            if (z5) {
                w(bVar2);
            } else if (pausable) {
                return;
            } else {
                t(bVar2, true);
            }
        }
        t3 composition = bVar2.getComposition();
        boolean zX = composition != null ? composition.x() : true;
        if (z5 || zX || bVar2.getForceRecompose()) {
            bVar2.m(content);
            U(node, bVar2, pausable);
            bVar2.n(false);
        }
    }

    private final z2.j0 W(Object slotId) {
        int i6;
        if (this.reusableCount == 0) {
            return null;
        }
        List<z2.j0> listT = this.root.T();
        int size = listT.size() - this.precomposedCount;
        int i7 = size - this.reusableCount;
        int i8 = size - 1;
        int i9 = i8;
        while (true) {
            if (i9 < i7) {
                i6 = -1;
                break;
            }
            if (Intrinsics.areEqual(H(listT, i9), slotId)) {
                i6 = i9;
                break;
            }
            i9--;
        }
        if (i6 == -1) {
            while (true) {
                if (i8 < i7) {
                    i9 = i8;
                    break;
                }
                b bVarE = this.nodeToNodeState.e(listT.get(i8));
                Intrinsics.checkNotNull(bVarE);
                b bVar = bVarE;
                if (bVar.getSlotId() == f0.f5357a || this.slotReusePolicy.b(slotId, bVar.getSlotId())) {
                    bVar.q(slotId);
                    i9 = i8;
                    i6 = i9;
                    break;
                }
                i8--;
            }
        }
        if (i6 == -1) {
            return null;
        }
        if (i9 != i7) {
            K(i9, i7, 1);
        }
        this.reusableCount--;
        z2.j0 j0Var = listT.get(i7);
        b bVarE2 = this.nodeToNodeState.e(j0Var);
        Intrinsics.checkNotNull(bVarE2);
        b bVar2 = bVarE2;
        bVar2.j(q4.d(Boolean.TRUE, null, 2, null));
        bVar2.o(true);
        bVar2.n(true);
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(b bVar, boolean z5) {
        p008n1.l2 pausedComposition = bVar.getPausedComposition();
        if (pausedComposition != null) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                z2.j0 j0Var = this.root;
                j0Var.ignoreRemeasureRequests = true;
                if (z5) {
                    while (!pausedComposition.a()) {
                        pausedComposition.b(new x3() { // from class: x2.z
                            @Override // p008n1.x3
                            public final boolean a() {
                                return androidx.compose.ui.layout.k.u();
                            }
                        });
                    }
                }
                pausedComposition.apply();
                bVar.p(null);
                Unit unit = Unit.INSTANCE;
                j0Var.ignoreRemeasureRequests = false;
            } finally {
                companion.l(gVarD, gVarE, function1G);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<x2.c0> v(Object slotId, Function2<? super p008n1.m, ? super Integer, Unit> content) {
        if (!(this.approachComposedSlotIds.getSize() >= this.currentApproachIndex)) {
            w2.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        int size = this.approachComposedSlotIds.getSize();
        int i6 = this.currentApproachIndex;
        if (size == i6) {
            this.approachComposedSlotIds.d(slotId);
        } else {
            this.approachComposedSlotIds.y(i6, slotId);
        }
        this.currentApproachIndex++;
        if (this.precomposeMap.b(slotId)) {
            z2.j0 j0VarE = this.precomposeMap.e(slotId);
            b bVarE = j0VarE != null ? this.nodeToNodeState.e(j0VarE) : null;
            if (bVarE != null && bVarE.getForceRecompose()) {
                V(j0VarE, slotId, false, content);
            }
        } else {
            this.approachPrecomposeSlotHandleMap.x(slotId, M(slotId, content));
            if (this.root.f0() == z2.j0.e.LayingOut) {
                this.root.B1(true);
            } else {
                z2.j0.E1(this.root, true, false, false, 6, null);
            }
        }
        z2.j0 j0VarE2 = this.precomposeMap.e(slotId);
        if (j0VarE2 != null) {
            List<z2.w0> listX1 = j0VarE2.l0().x1();
            int size2 = listX1.size();
            for (int i7 = 0; i7 < size2; i7++) {
                listX1.get(i7).e2();
            }
            if (listX1 != null) {
                return listX1;
            }
        }
        return CollectionsKt.emptyList();
    }

    private final void w(b bVar) {
        p008n1.l2 pausedComposition = bVar.getPausedComposition();
        if (pausedComposition != null) {
            pausedComposition.cancel();
            bVar.p(null);
            t3 composition = bVar.getComposition();
            if (composition != null) {
                composition.dispose();
            }
            bVar.l(null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final z2.j0 y(int index) throws KotlinNothingValueException {
        z2.j0 j0Var = new z2.j0(true, 0, 2, null);
        z2.j0 j0Var2 = this.root;
        j0Var2.ignoreRemeasureRequests = true;
        this.root.N0(index, j0Var);
        Unit unit = Unit.INSTANCE;
        j0Var2.ignoreRemeasureRequests = false;
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g0.b z(Object slotId) {
        return !this.root.t() ? new e() : new f(slotId);
    }

    public final void C(int startIndex) {
        boolean z5 = false;
        this.reusableCount = 0;
        List<z2.j0> listT = this.root.T();
        int size = (listT.size() - this.precomposedCount) - 1;
        if (startIndex <= size) {
            this.reusableSlotIdsSet.clear();
            if (startIndex <= size) {
                int i6 = startIndex;
                while (true) {
                    this.reusableSlotIdsSet.add(H(listT, i6));
                    if (i6 == size) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.slotReusePolicy.a(this.reusableSlotIdsSet);
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            boolean z6 = false;
            while (size >= startIndex) {
                try {
                    z2.j0 j0Var = listT.get(size);
                    b bVarE = this.nodeToNodeState.e(j0Var);
                    Intrinsics.checkNotNull(bVarE);
                    b bVar = bVarE;
                    Object slotId = bVar.getSlotId();
                    if (this.reusableSlotIdsSet.contains(slotId)) {
                        this.reusableCount++;
                        if (bVar.a()) {
                            P(j0Var);
                            Q(bVar, false);
                            if (bVar.getComposedWithReusableContentHost()) {
                                z6 = true;
                            }
                        }
                    } else {
                        z2.j0 j0Var2 = this.root;
                        j0Var2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.u(j0Var);
                        t3 composition = bVar.getComposition();
                        if (composition != null) {
                            composition.dispose();
                        }
                        this.root.y1(size, 1);
                        Unit unit = Unit.INSTANCE;
                        j0Var2.ignoreRemeasureRequests = false;
                    }
                    this.slotIdToNode.u(slotId);
                    size--;
                } catch (Throwable th) {
                    companion.l(gVarD, gVarE, function1G);
                    throw th;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            companion.l(gVarD, gVarE, function1G);
            z5 = z6;
        }
        if (z5) {
            androidx.compose.runtime.snapshots.g.INSTANCE.m();
        }
        I();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:7:0x001b->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0056 A[EDGE_INSN: B:28:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:7:0x001b->B:17:0x0053], SYNTHETIC] */
    public final void F() {
        if (this.reusableCount != this.root.T().size()) {
            t0<z2.j0, b> t0Var = this.nodeToNodeState;
            Object[] objArr = t0Var.values;
            long[] jArr = t0Var.metadata;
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
                                ((b) objArr[(i6 << 3) + i8]).n(true);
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
            if (this.root.getLookaheadRoot() != null) {
                if (this.root.h0()) {
                    return;
                }
                z2.j0.E1(this.root, false, false, false, 7, null);
            } else {
                if (this.root.m0()) {
                    return;
                }
                z2.j0.I1(this.root, false, false, false, 7, null);
            }
        }
    }

    public final void I() {
        int size = this.root.T().size();
        if (!(this.nodeToNodeState.get_size() == size)) {
            w2.a.a("Inconsistency between the count of nodes tracked by the state (" + this.nodeToNodeState.get_size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.reusableCount) - this.precomposedCount >= 0)) {
            w2.a.a("Incorrect state. Total children " + size + ". Reusable children " + this.reusableCount + ". Precomposed children " + this.precomposedCount);
        }
        if (this.precomposeMap.get_size() == this.precomposedCount) {
            return;
        }
        w2.a.a("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + this.precomposeMap.get_size());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public final g0.b M(@Nullable Object slotId, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) throws KotlinNothingValueException {
        N(slotId, content, false);
        return z(slotId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public final g0.a O(@Nullable Object slotId, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) throws KotlinNothingValueException {
        if (!this.root.t()) {
            return new h(slotId);
        }
        N(slotId, content, true);
        return new i(slotId);
    }

    public final void R(@Nullable p008n1.y yVar) {
        this.compositionContext = yVar;
    }

    public final void S(@NotNull h0 h0Var) {
        if (this.slotReusePolicy != h0Var) {
            this.slotReusePolicy = h0Var;
            J(false);
            z2.j0.I1(this.root, false, false, false, 7, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    @NotNull
    public final List<x2.c0> T(@Nullable Object slotId, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) throws KotlinNothingValueException {
        k kVar;
        I();
        z2.j0.e eVarF0 = this.root.f0();
        z2.j0.e eVar = z2.j0.e.Measuring;
        if (!(eVarF0 == eVar || eVarF0 == z2.j0.e.LayingOut || eVarF0 == z2.j0.e.LookaheadMeasuring || eVarF0 == z2.j0.e.LookaheadLayingOut)) {
            w2.a.b("subcompose can only be used inside the measure or layout blocks");
        }
        t0<Object, z2.j0> t0Var = this.slotIdToNode;
        z2.j0 j0VarE = t0Var.e(slotId);
        if (j0VarE == null) {
            j0VarE = this.precomposeMap.u(slotId);
            if (j0VarE != null) {
                if (!(this.precomposedCount > 0)) {
                    w2.a.b("Check failed.");
                }
                this.precomposedCount--;
            } else {
                j0VarE = W(slotId);
                if (j0VarE == null) {
                    j0VarE = y(this.currentIndex);
                }
            }
            t0Var.x(slotId, j0VarE);
        }
        z2.j0 j0Var = j0VarE;
        if (CollectionsKt.getOrNull(this.root.T(), this.currentIndex) == j0Var) {
            kVar = this;
        } else {
            int iIndexOf = this.root.T().indexOf(j0Var);
            if (!(iIndexOf >= this.currentIndex)) {
                w2.a.a("Key \"" + slotId + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i6 = this.currentIndex;
            if (i6 != iIndexOf) {
                kVar = this;
                L(kVar, iIndexOf, i6, 0, 4, null);
            } else {
                kVar = this;
            }
        }
        kVar.currentIndex++;
        kVar.V(j0Var, slotId, false, content);
        return (eVarF0 == eVar || eVarF0 == z2.j0.e.LayingOut) ? j0Var.P() : j0Var.O();
    }

    @Override // p008n1.i
    public void b() {
        B();
    }

    @Override // p008n1.i
    public void g() {
        J(true);
    }

    @Override // p008n1.i
    public void o() {
        J(false);
    }

    @NotNull
    public final x2.d0 x(@NotNull Function2<? super w0, ? super x3.b, ? extends x2.e0> block) {
        return new d(block, this.NoIntrinsicsMessage);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010$\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010+\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u00102\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00104\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u0010\u0010\u001e\"\u0004\b3\u0010 R$\u00107\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u001e\"\u0004\b6\u0010 ¨\u00068"}, d2 = {"Landroidx/compose/ui/layout/k$b;", "", "slotId", "Lkotlin/Function0;", "", "content", "Ln1/t3;", "composition", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Ln1/t3;)V", "a", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "q", "(Ljava/lang/Object;)V", "b", "Lkotlin/jvm/functions/Function2;", "d", "()Lkotlin/jvm/functions/Function2;", "m", "(Lkotlin/jvm/functions/Function2;)V", "c", "Ln1/t3;", "()Ln1/t3;", "l", "(Ln1/t3;)V", "", "Z", "e", "()Z", "n", "(Z)V", "forceRecompose", "f", "o", "forceReuse", "Ln1/l2;", "Ln1/l2;", "g", "()Ln1/l2;", "p", "(Ln1/l2;)V", "pausedComposition", "Ln1/b2;", "Ln1/b2;", "getActiveState", "()Ln1/b2;", "j", "(Ln1/b2;)V", "activeState", "k", "composedWithReusableContentHost", "value", "i", "active", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private Object slotId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private Function2<? super p008n1.m, ? super Integer, Unit> content;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private t3 composition;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean forceRecompose;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean forceReuse;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private p008n1.l2 pausedComposition;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private b2<Boolean> activeState;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean composedWithReusableContentHost;

        public b(@Nullable Object obj, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable t3 t3Var) {
            this.slotId = obj;
            this.content = function2;
            this.composition = t3Var;
            this.activeState = q4.d(Boolean.TRUE, null, 2, null);
        }

        public final boolean a() {
            return this.activeState.getValue().booleanValue();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getComposedWithReusableContentHost() {
            return this.composedWithReusableContentHost;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final t3 getComposition() {
            return this.composition;
        }

        @NotNull
        public final Function2<p008n1.m, Integer, Unit> d() {
            return this.content;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getForceRecompose() {
            return this.forceRecompose;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getForceReuse() {
            return this.forceReuse;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final p008n1.l2 getPausedComposition() {
            return this.pausedComposition;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final Object getSlotId() {
            return this.slotId;
        }

        public final void i(boolean z5) {
            this.activeState.setValue(Boolean.valueOf(z5));
        }

        public final void j(@NotNull b2<Boolean> b2Var) {
            this.activeState = b2Var;
        }

        public final void k(boolean z5) {
            this.composedWithReusableContentHost = z5;
        }

        public final void l(@Nullable t3 t3Var) {
            this.composition = t3Var;
        }

        public final void m(@NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.content = function2;
        }

        public final void n(boolean z5) {
            this.forceRecompose = z5;
        }

        public final void o(boolean z5) {
            this.forceReuse = z5;
        }

        public final void p(@Nullable p008n1.l2 l2Var) {
            this.pausedComposition = l2Var;
        }

        public final void q(@Nullable Object obj) {
            this.slotId = obj;
        }

        public /* synthetic */ b(Object obj, Function2 function2, t3 t3Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i6 & 4) != 0 ? null : t3Var);
        }
    }
}
