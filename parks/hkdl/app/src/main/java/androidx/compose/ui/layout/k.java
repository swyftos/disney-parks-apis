package androidx.compose.ui.layout;

import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.u2;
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
import p008k1.a3;
import p008k1.e3;
import p008k1.o1;
import p008k1.u1;
import p008k1.x1;
import u2.w0;
import w2.d1;
import w2.j2;
import w2.k2;
import w2.l2;
import w2.n0;
import w2.p1;
import w2.u0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0003[cDB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u0004\u0018\u00010\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u000e*\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u000e*\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010$J/\u0010*\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u00020\u000e*\u00020\u00122\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020\u000e*\u00020\u0012H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0002032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u00020\u000e*\u00020\u00122\u0006\u0010=\u001a\u00020\u000bH\u0002¢\u0006\u0004\b>\u0010.J-\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010$J\u000f\u0010C\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010$J\u000f\u0010D\u001a\u00020\u000eH\u0016¢\u0006\u0004\bD\u0010$J+\u0010E\u001a\b\u0012\u0004\u0012\u00020?0\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bE\u0010AJ\u0015\u0010G\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u0018¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u000e¢\u0006\u0004\bI\u0010$J,\u0010Q\u001a\u00020P2\u001d\u0010O\u001a\u0019\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020M0J¢\u0006\u0002\bN¢\u0006\u0004\bQ\u0010RJ%\u0010S\u001a\u0002032\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bS\u0010TJ%\u0010V\u001a\u00020U2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u000e¢\u0006\u0004\bX\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010YR$\u0010a\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010b\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010IR\u0016\u0010l\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010IR \u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010nR\"\u0010q\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010u\u001a\u00060rR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u00060vR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\"\u0010{\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010nR\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R$\u0010\u0081\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u0002030m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010nR \u0010\u0085\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0086\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010IR\u0018\u0010\u0088\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010IR\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001"}, d2 = {"Landroidx/compose/ui/layout/k;", "Lk1/h;", "Lw2/j0;", "root", "Landroidx/compose/ui/layout/h0;", "slotReusePolicy", "<init>", "(Lw2/j0;Landroidx/compose/ui/layout/h0;)V", "node", "", "slotId", "", "pausable", "Lkotlin/Function0;", "", "content", "V", "(Lw2/j0;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/k$b;", "nodeState", "U", "(Lw2/j0;Landroidx/compose/ui/layout/k$b;Z)V", "", "foldedChildren", "", "index", "H", "(Ljava/util/List;I)Ljava/lang/Object;", "Lw2/p1;", "executor", "A", "(Landroidx/compose/ui/layout/k$b;Lw2/p1;)V", "deactivate", "J", "(Z)V", "B", "()V", "P", "(Lw2/j0;)V", "W", "(Ljava/lang/Object;)Lw2/j0;", "E", "N", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Z)V", "forceDeactivate", "Q", "(Landroidx/compose/ui/layout/k$b;Z)V", "w", "(Landroidx/compose/ui/layout/k$b;)V", "D", "(Ljava/lang/Object;)V", "Landroidx/compose/ui/layout/g0$b;", "z", "(Ljava/lang/Object;)Landroidx/compose/ui/layout/g0$b;", "y", "(I)Lw2/j0;", "from", "to", "count", "K", "(III)V", "shouldComplete", "t", "Lu2/c0;", "v", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "n", "f", "a", "T", "startIndex", "C", "(I)V", "I", "Lkotlin/Function2;", "Lu2/w0;", "Lu3/b;", "Lu2/e0;", "Lkotlin/ExtensionFunctionType;", "block", "Lu2/d0;", "x", "(Lkotlin/jvm/functions/Function2;)Lu2/d0;", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/g0$b;", "Landroidx/compose/ui/layout/g0$a;", "O", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/g0$a;", "F", "Lw2/j0;", "Lk1/t;", "b", "Lk1/t;", "getCompositionContext", "()Lk1/t;", "R", "(Lk1/t;)V", "compositionContext", "value", "c", "Landroidx/compose/ui/layout/h0;", "getSlotReusePolicy", "()Landroidx/compose/ui/layout/h0;", "S", "(Landroidx/compose/ui/layout/h0;)V", "d", "currentIndex", "e", "currentApproachIndex", "Landroidx/collection/t0;", "Landroidx/collection/t0;", "nodeToNodeState", "g", "slotIdToNode", "Landroidx/compose/ui/layout/k$c;", "h", "Landroidx/compose/ui/layout/k$c;", "scope", "Landroidx/compose/ui/layout/k$a;", "i", "Landroidx/compose/ui/layout/k$a;", "approachMeasureScope", "j", "precomposeMap", "Landroidx/compose/ui/layout/h0$a;", "k", "Landroidx/compose/ui/layout/h0$a;", "reusableSlotIdsSet", "l", "approachPrecomposeSlotHandleMap", "Lm1/c;", "m", "Lm1/c;", "approachComposedSlotIds", "reusableCount", "o", "precomposedCount", "", "p", "Ljava/lang/String;", "NoIntrinsicsMessage", "G", "()Lw2/p1;", "outOfFrameExecutor", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1351:1\n1184#1:1380\n1184#1:1391\n1184#1:1504\n1184#1:1509\n1184#1:1523\n1107#2:1352\n1085#2,2:1353\n57#3,4:1355\n66#3,4:1360\n103#3,4:1365\n103#3,4:1371\n103#3,4:1432\n103#3,4:1436\n103#3,4:1440\n57#3,4:1472\n57#3,4:1476\n103#3,4:1529\n683#4:1359\n683#4:1369\n842#4:1445\n844#4,4:1459\n848#4:1469\n683#4:1470\n1#5:1364\n1#5:1370\n1#5:1444\n1#5:1471\n1#5:1533\n604#6,5:1375\n610#6:1385\n604#6,5:1386\n610#6:1396\n604#6,7:1397\n604#6,5:1518\n610#6:1528\n1220#7,4:1381\n1220#7,4:1392\n1220#7,2:1404\n1222#7,2:1430\n1220#7,4:1505\n1220#7,4:1510\n1220#7,4:1514\n1220#7,4:1524\n372#8,3:1406\n329#8,6:1409\n339#8,3:1416\n342#8,9:1420\n375#8:1429\n329#8,6:1446\n339#8,3:1453\n342#8,2:1457\n345#8,6:1463\n372#8,3:1480\n329#8,6:1483\n339#8,3:1490\n342#8,9:1494\n375#8:1503\n1399#9:1415\n1270#9:1419\n1399#9:1452\n1270#9:1456\n1399#9:1489\n1270#9:1493\n35#10,5:1534\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n659#1:1380\n743#1:1391\n1176#1:1504\n1180#1:1509\n1190#1:1523\n544#1:1352\n544#1:1353,2\n573#1:1355,4\n586#1:1360,4\n597#1:1365,4\n655#1:1371,4\n813#1:1432,4\n819#1:1436,4\n823#1:1440,4\n1029#1:1472,4\n1031#1:1476,4\n1290#1:1529,4\n583#1:1359\n624#1:1369\n927#1:1445\n927#1:1459,4\n927#1:1469\n974#1:1470\n583#1:1364\n624#1:1370\n974#1:1471\n658#1:1375,5\n658#1:1385\n727#1:1386,5\n727#1:1396\n779#1:1397,7\n1189#1:1518,5\n1189#1:1528\n659#1:1381,4\n743#1:1392,4\n797#1:1404,2\n797#1:1430,2\n1176#1:1505,4\n1180#1:1510,4\n1184#1:1514,4\n1190#1:1524,4\n798#1:1406,3\n798#1:1409,6\n798#1:1416,3\n798#1:1420,9\n798#1:1429\n927#1:1446,6\n927#1:1453,3\n927#1:1457,2\n927#1:1463,6\n1158#1:1480,3\n1158#1:1483,6\n1158#1:1490,3\n1158#1:1494,9\n1158#1:1503\n798#1:1415\n798#1:1419\n927#1:1452\n927#1:1456\n1158#1:1489\n1158#1:1493\n1319#1:1534,5\n*E\n"})
public final class k implements p008k1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w2.j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p008k1.t compositionContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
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
    private final t0<w2.j0, b> nodeToNodeState = g1.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, w2.j0> slotIdToNode = g1.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final c scope = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final a approachMeasureScope = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, w2.j0> precomposeMap = g1.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final h0.a reusableSlotIdsSet = new h0.a(null, 1, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, g0.b> approachPrecomposeSlotHandleMap = g1.c();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final m1.c<Object> approachComposedSlotIds = new m1.c<>(new Object[16], 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    @Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJM\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJh\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0019\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010!\u001a\u00020 *\u00020\u001fH\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010$\u001a\u00020 *\u00020#H\u0097\u0001¢\u0006\u0004\b$\u0010%J\u0014\u0010&\u001a\u00020\u000e*\u00020\u001fH\u0097\u0001¢\u0006\u0004\b&\u0010'J\u0014\u0010(\u001a\u00020\u000e*\u00020#H\u0097\u0001¢\u0006\u0004\b(\u0010)J\u0014\u0010*\u001a\u00020\u001f*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b*\u0010+J\u0014\u0010,\u001a\u00020\u001f*\u00020 H\u0097\u0001¢\u0006\u0004\b,\u0010\"J\u0014\u0010-\u001a\u00020\u001f*\u00020#H\u0097\u0001¢\u0006\u0004\b-\u0010%J\u0014\u0010.\u001a\u00020#*\u00020 H\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020#*\u00020\u001fH\u0097\u0001¢\u0006\u0004\b0\u0010/J\u0014\u00103\u001a\u000202*\u000201H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00105\u001a\u000201*\u000202H\u0097\u0001¢\u0006\u0004\b5\u00104R\u0014\u00109\u001a\u0002068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bA\u0010?¨\u0006C"}, d2 = {"Landroidx/compose/ui/layout/k$a;", "Lu2/w0;", "Landroidx/compose/ui/layout/m;", "<init>", "(Landroidx/compose/ui/layout/k;)V", "", "slotId", "Lkotlin/Function0;", "", "content", "", "Lu2/c0;", "U0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", "width", "height", "", "Lu2/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/v$a;", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Lu2/e0;", "E1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "Lu2/t0;", "rulers", "b2", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "Lu3/h;", "", "V1", "(F)F", "Lu3/v;", "u1", "(J)F", "o1", "(F)I", "Z1", "(J)I", "z0", "(I)F", "A0", "M", "Q", "(F)J", "V0", "Lu3/k;", "Le2/k;", "J0", "(J)J", "L", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "", "i1", "()Z", "isLookingAhead", "getDensity", "()F", "density", "R1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements w0, m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ c f5373a;

        public a() {
            this.f5373a = k.this.scope;
        }

        @Override // u3.d
        public float A0(float f6) {
            return this.f5373a.A0(f6);
        }

        @Override // androidx.compose.ui.layout.m
        public u2.e0 E1(int width, int height, Map<u2.a, Integer> alignmentLines, Function1<? super v.a, Unit> placementBlock) {
            return this.f5373a.E1(width, height, alignmentLines, placementBlock);
        }

        @Override // u3.d
        public long J0(long j6) {
            return this.f5373a.J0(j6);
        }

        @Override // u3.d
        public long L(long j6) {
            return this.f5373a.L(j6);
        }

        @Override // u3.l
        public float M(long j6) {
            return this.f5373a.M(j6);
        }

        @Override // u3.d
        public long Q(float f6) {
            return this.f5373a.Q(f6);
        }

        @Override // u3.l
        /* JADX INFO: renamed from: R1 */
        public float getFontScale() {
            return this.f5373a.getFontScale();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // u2.w0
        public List<u2.c0> U0(Object slotId, Function2<? super Composer, ? super Integer, Unit> content) {
            w2.j0 j0Var = (w2.j0) k.this.slotIdToNode.e(slotId);
            return (j0Var == null || k.this.root.T().indexOf(j0Var) >= k.this.currentIndex) ? k.this.v(slotId, content) : j0Var.P();
        }

        @Override // u3.l
        public long V0(float f6) {
            return this.f5373a.V0(f6);
        }

        @Override // u3.d
        public float V1(float f6) {
            return this.f5373a.V1(f6);
        }

        @Override // u3.d
        public int Z1(long j6) {
            return this.f5373a.Z1(j6);
        }

        @Override // androidx.compose.ui.layout.m
        public u2.e0 b2(int width, int height, Map<u2.a, Integer> alignmentLines, Function1<? super u2.t0, Unit> rulers, Function1<? super v.a, Unit> placementBlock) {
            return this.f5373a.b2(width, height, alignmentLines, rulers, placementBlock);
        }

        @Override // u3.d
        public float getDensity() {
            return this.f5373a.getDensity();
        }

        @Override // u2.o
        public u3.t getLayoutDirection() {
            return this.f5373a.getLayoutDirection();
        }

        @Override // u2.o
        public boolean i1() {
            return this.f5373a.i1();
        }

        @Override // u3.d
        public int o1(float f6) {
            return this.f5373a.o1(f6);
        }

        @Override // u3.d
        public float u1(long j6) {
            return this.f5373a.u1(j6);
        }

        @Override // u3.d
        public float z0(int i6) {
            return this.f5373a.z0(i6);
        }
    }

    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJg\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\u0002\b\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/ui/layout/k$c;", "Lu2/w0;", "<init>", "(Landroidx/compose/ui/layout/k;)V", "", "slotId", "Lkotlin/Function0;", "", "content", "", "Lu2/c0;", "U0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", "width", "height", "", "Lu2/a;", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/v$a;", "placementBlock", "Lu2/e0;", "b2", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "Lu3/t;", "a", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "q", "(Lu3/t;)V", "layoutDirection", "", "b", "F", "getDensity", "()F", "e", "(F)V", "density", "c", "R1", "j", "fontScale", "", "i1", "()Z", "isLookingAhead", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1351:1\n394#2:1352\n395#2,2:1355\n398#2:1358\n57#3,2:1353\n60#3:1357\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n*L\n1240#1:1352\n1240#1:1355,2\n1240#1:1358\n1240#1:1353,2\n1240#1:1357\n*E\n"})
    private final class c implements w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private u3.t layoutDirection = u3.t.Rtl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private float density;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float fontScale;

        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/k$c$a", "Lu2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lu2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements u2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f5387a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f5388b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map<u2.a, Integer> f5389c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1<u2.t0, Unit> f5390d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f5391e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ k f5392f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1<v.a, Unit> f5393g;

            /* JADX WARN: Multi-variable type inference failed */
            a(int i6, int i7, Map<u2.a, Integer> map, Function1<? super u2.t0, Unit> function1, c cVar, k kVar, Function1<? super v.a, Unit> function2) {
                this.f5387a = i6;
                this.f5388b = i7;
                this.f5389c = map;
                this.f5390d = function1;
                this.f5391e = cVar;
                this.f5392f = kVar;
                this.f5393g = function2;
            }

            @Override // u2.e0
            public int getHeight() {
                return this.f5388b;
            }

            @Override // u2.e0
            public int getWidth() {
                return this.f5387a;
            }

            @Override // u2.e0
            public Map<u2.a, Integer> q() {
                return this.f5389c;
            }

            @Override // u2.e0
            public Function1<u2.t0, Unit> r() {
                return this.f5390d;
            }

            @Override // u2.e0
            public void s() {
                w2.t0 lookaheadDelegate;
                if (!this.f5391e.i1() || (lookaheadDelegate = this.f5392f.root.X().getLookaheadDelegate()) == null) {
                    this.f5393g.invoke(this.f5392f.root.X().getPlacementScope());
                } else {
                    this.f5393g.invoke(lookaheadDelegate.getPlacementScope());
                }
            }
        }

        public c() {
        }

        @Override // u3.l
        /* JADX INFO: renamed from: R1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }

        @Override // u2.w0
        public List<u2.c0> U0(Object slotId, Function2<? super Composer, ? super Integer, Unit> content) {
            return k.this.T(slotId, content);
        }

        @Override // androidx.compose.ui.layout.m
        public u2.e0 b2(int width, int height, Map<u2.a, Integer> alignmentLines, Function1<? super u2.t0, Unit> rulers, Function1<? super v.a, Unit> placementBlock) {
            if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
                t2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(width, height, alignmentLines, rulers, this, k.this, placementBlock);
        }

        public void e(float f6) {
            this.density = f6;
        }

        @Override // u3.d
        public float getDensity() {
            return this.density;
        }

        @Override // u2.o
        public u3.t getLayoutDirection() {
            return this.layoutDirection;
        }

        @Override // u2.o
        public boolean i1() {
            return k.this.root.f0() == w2.j0.e.LookaheadLayingOut || k.this.root.f0() == w2.j0.e.LookaheadMeasuring;
        }

        public void j(float f6) {
            this.fontScale = f6;
        }

        public void q(u3.t tVar) {
            this.layoutDirection = tVar;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/ui/layout/k$d", "Lw2/j0$f;", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n1#1,1351:1\n943#2,5:1352\n943#2,5:1357\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n905#1:1352,5\n916#1:1357,5\n*E\n"})
    public static final class d extends w2.j0.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<w0, u3.b, u2.e0> f5395c;

        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/k$d$a", "Lu2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lu2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,946:1\n906#2,5:947\n*E\n"})
        public static final class a implements u2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ u2.e0 f5396a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f5397b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f5398c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ u2.e0 f5399d;

            public a(u2.e0 e0Var, k kVar, int i6, u2.e0 e0Var2) {
                this.f5397b = kVar;
                this.f5398c = i6;
                this.f5399d = e0Var2;
                this.f5396a = e0Var;
            }

            @Override // u2.e0
            public int getHeight() {
                return this.f5396a.getHeight();
            }

            @Override // u2.e0
            public int getWidth() {
                return this.f5396a.getWidth();
            }

            @Override // u2.e0
            public Map<u2.a, Integer> q() {
                return this.f5396a.q();
            }

            @Override // u2.e0
            public Function1<u2.t0, Unit> r() {
                return this.f5396a.r();
            }

            @Override // u2.e0
            public void s() {
                this.f5397b.currentApproachIndex = this.f5398c;
                this.f5399d.s();
                this.f5397b.E();
            }
        }

        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/k$d$b", "Lu2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lu2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,946:1\n917#2,4:947\n*E\n"})
        public static final class b implements u2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ u2.e0 f5400a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f5401b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f5402c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ u2.e0 f5403d;

            public b(u2.e0 e0Var, k kVar, int i6, u2.e0 e0Var2) {
                this.f5401b = kVar;
                this.f5402c = i6;
                this.f5403d = e0Var2;
                this.f5400a = e0Var;
            }

            @Override // u2.e0
            public int getHeight() {
                return this.f5400a.getHeight();
            }

            @Override // u2.e0
            public int getWidth() {
                return this.f5400a.getWidth();
            }

            @Override // u2.e0
            public Map<u2.a, Integer> q() {
                return this.f5400a.q();
            }

            @Override // u2.e0
            public Function1<u2.t0, Unit> r() {
                return this.f5400a.r();
            }

            @Override // u2.e0
            public void s() {
                this.f5401b.currentIndex = this.f5402c;
                this.f5403d.s();
                k kVar = this.f5401b;
                kVar.C(kVar.currentIndex);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super w0, ? super u3.b, ? extends u2.e0> function2, String str) {
            super(str);
            this.f5395c = function2;
        }

        @Override // u2.d0
        public u2.e0 e(m mVar, List<? extends u2.c0> list, long j6) {
            k.this.scope.q(mVar.getLayoutDirection());
            k.this.scope.e(mVar.getDensity());
            k.this.scope.j(mVar.getFontScale());
            if (mVar.i1() || k.this.root.getLookaheadRoot() == null) {
                k.this.currentIndex = 0;
                u2.e0 e0Var = (u2.e0) this.f5395c.invoke(k.this.scope, u3.b.a(j6));
                return new b(e0Var, k.this, k.this.currentIndex, e0Var);
            }
            k.this.currentApproachIndex = 0;
            u2.e0 e0Var2 = (u2.e0) this.f5395c.invoke(k.this.approachMeasureScope, u3.b.a(j6));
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

    @Metadata(d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/compose/ui/layout/k$f", "Landroidx/compose/ui/layout/g0$b;", "", "dispose", "()V", "", "index", "Lu3/b;", "constraints", "d", "(IJ)V", "", "key", "Lkotlin/Function1;", "Lw2/k2;", "Lw2/j2;", "block", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lu3/r;", "c", "(I)J", "Landroidx/collection/k0;", "Landroidx/collection/k0;", "getHasPremeasured", "()Landroidx/collection/k0;", "hasPremeasured", "b", "()I", "placeablesCount", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1351:1\n103#2,4:1352\n1220#3,4:1356\n30#4:1360\n80#5:1361\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2\n*L\n1072#1:1352,4\n1075#1:1356,4\n1100#1:1360\n1100#1:1361\n*E\n"})
    public static final class f implements g0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final androidx.collection.k0 hasPremeasured = androidx.collection.u.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f5406c;

        f(Object obj) {
            this.f5406c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public void a(Object key, Function1<? super k2, ? extends j2> block) {
            d1 nodes;
            Modifier.c head;
            w2.j0 j0Var = (w2.j0) k.this.precomposeMap.e(this.f5406c);
            if (j0Var == null || (nodes = j0Var.getNodes()) == null || (head = nodes.getHead()) == null) {
                return;
            }
            l2.e(head, key, block);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public int b() {
            List<w2.j0> listQ;
            w2.j0 j0Var = (w2.j0) k.this.precomposeMap.e(this.f5406c);
            if (j0Var == null || (listQ = j0Var.Q()) == null) {
                return 0;
            }
            return listQ.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public long c(int index) {
            w2.j0 j0Var = (w2.j0) k.this.precomposeMap.e(this.f5406c);
            if (j0Var != null && j0Var.t()) {
                int size = j0Var.Q().size();
                if (index < 0 || index >= size) {
                    t2.a.d("Index (" + index + ") is out of bound of [0, " + size + ')');
                }
                if (this.hasPremeasured.a(index)) {
                    int iF0 = j0Var.Q().get(index).F0();
                    return u3.r.c((((long) j0Var.Q().get(index).W()) & 4294967295L) | (((long) iF0) << 32));
                }
            }
            return u3.r.INSTANCE.a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.g0.b
        public void d(int index, long constraints) {
            w2.j0 j0Var = (w2.j0) k.this.precomposeMap.e(this.f5406c);
            if (j0Var == null || !j0Var.t()) {
                return;
            }
            int size = j0Var.Q().size();
            if (index < 0 || index >= size) {
                t2.a.d("Index (" + index + ") is out of bound of [0, " + size + ')');
            }
            if (j0Var.u()) {
                t2.a.a("Pre-measure called on node that is not placed");
            }
            w2.j0 j0Var2 = k.this.root;
            j0Var2.ignoreRemeasureRequests = true;
            n0.b(j0Var).o(j0Var.Q().get(index), constraints);
            Unit unit = Unit.INSTANCE;
            j0Var2.ignoreRemeasureRequests = false;
            this.hasPremeasured.g(index);
        }

        @Override // androidx.compose.ui.layout.g0.b
        public void dispose() {
            k.this.D(this.f5406c);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f5407a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(b bVar) {
            super(0);
            this.f5407a = bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m16invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m16invoke() {
            a3 composition;
            if (this.f5407a.a() || (composition = this.f5407a.getComposition()) == null) {
                return;
            }
            composition.deactivate();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"androidx/compose/ui/layout/k$h", "", "Lk1/e3;", "shouldPause", "", "b", "(Lk1/e3;)Z", "Landroidx/compose/ui/layout/g0$b;", "apply", "()Landroidx/compose/ui/layout/g0$b;", "", "cancel", "()V", "a", "Z", "()Z", "isComplete", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h implements g0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean isComplete = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f5410c;

        h(Object obj) {
            this.f5410c = obj;
        }

        @Override // androidx.compose.ui.layout.g0.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getIsComplete() {
            return this.isComplete;
        }

        @Override // androidx.compose.ui.layout.g0.a
        public g0.b apply() {
            return k.this.z(this.f5410c);
        }

        @Override // androidx.compose.ui.layout.g0.a
        public boolean b(e3 shouldPause) {
            return true;
        }

        @Override // androidx.compose.ui.layout.g0.a
        public void cancel() {
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"androidx/compose/ui/layout/k$i", "", "", "cancel", "()V", "Lk1/e3;", "shouldPause", "", "b", "(Lk1/e3;)Z", "Landroidx/compose/ui/layout/g0$b;", "apply", "()Landroidx/compose/ui/layout/g0$b;", "Landroidx/compose/ui/layout/k$b;", "c", "()Landroidx/compose/ui/layout/k$b;", "nodeState", "a", "()Z", "isComplete", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n+ 5 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n1#1,1351:1\n1#2:1352\n604#3,5:1353\n610#3:1363\n1184#4:1358\n1220#5,4:1359\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n*L\n1138#1:1353,5\n1138#1:1363\n1139#1:1358\n1139#1:1359,4\n*E\n"})
    public static final class i implements g0.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f5412b;

        i(Object obj) {
            this.f5412b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final b c() {
            w2.j0 j0Var = (w2.j0) k.this.precomposeMap.e(this.f5412b);
            if (j0Var != null) {
                return (b) k.this.nodeToNodeState.e(j0Var);
            }
            return null;
        }

        @Override // androidx.compose.ui.layout.g0.a
        /* JADX INFO: renamed from: a */
        public boolean getIsComplete() {
            x1 pausedComposition;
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
            return k.this.z(this.f5412b);
        }

        @Override // androidx.compose.ui.layout.g0.a
        public boolean b(e3 shouldPause) {
            b bVarC = c();
            x1 pausedComposition = bVarC != null ? bVarC.getPausedComposition() : null;
            if (pausedComposition == null || pausedComposition.a()) {
                return true;
            }
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            k kVar = k.this;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                w2.j0 j0Var = kVar.root;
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
                k.this.D(this.f5412b);
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$4$1$composable$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1351:1\n166#2,10:1352\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$4$1$composable$1\n*L\n684#1:1352,10\n*E\n"})
    static final class j extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f5413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f5414b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(b bVar, Function2<? super Composer, ? super Integer, Unit> function2) {
            super(2);
            this.f5413a = bVar;
            this.f5414b = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1524156494, i6, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:683)");
            }
            boolean zA = this.f5413a.a();
            Function2<Composer, Integer, Unit> function2 = this.f5414b;
            composer.q(207, Boolean.valueOf(zA));
            boolean zW = composer.w(zA);
            if (zA) {
                function2.invoke(composer, 0);
            } else {
                composer.b(zW);
            }
            composer.M();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public k(w2.j0 j0Var, h0 h0Var) {
        this.root = j0Var;
        this.slotReusePolicy = h0Var;
    }

    private final void A(b bVar, p1 p1Var) {
        p1Var.l(new g(bVar));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[LOOP:0: B:5:0x0013->B:17:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[EDGE_INSN: B:21:0x0053->B:18:0x0053 BREAK  A[LOOP:0: B:5:0x0013->B:17:0x0050], SYNTHETIC] */
    private final void B() throws KotlinNothingValueException {
        a3 composition;
        w2.j0 j0Var = this.root;
        j0Var.ignoreRemeasureRequests = true;
        t0<w2.j0, b> t0Var = this.nodeToNodeState;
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
        w2.j0 j0VarU = this.precomposeMap.u(slotId);
        if (j0VarU != null) {
            if (!(this.precomposedCount > 0)) {
                t2.a.b("No pre-composed items to dispose");
            }
            int iIndexOf = this.root.T().indexOf(j0VarU);
            if (!(iIndexOf >= this.root.T().size() - this.precomposedCount)) {
                t2.a.b("Item is not in pre-composed item range");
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
        if (y1.h.isOutOfFrameDeactivationEnabled) {
            return n0.b(this.root).getOutOfFrameExecutor();
        }
        return null;
    }

    private final Object H(List<w2.j0> foldedChildren, int index) {
        b bVarE = this.nodeToNodeState.e(foldedChildren.get(index));
        Intrinsics.checkNotNull(bVarE);
        return bVarE.getSlotId();
    }

    private final void J(boolean deactivate) {
        this.precomposedCount = 0;
        this.precomposeMap.k();
        List<w2.j0> listT = this.root.T();
        int size = listT.size();
        if (this.reusableCount != size) {
            this.reusableCount = size;
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            for (int i6 = 0; i6 < size; i6++) {
                try {
                    w2.j0 j0Var = listT.get(i6);
                    b bVarE = this.nodeToNodeState.e(j0Var);
                    if (bVarE != null && bVarE.a()) {
                        P(j0Var);
                        Q(bVarE, deactivate);
                        bVarE.q(f0.f5304a);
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
        w2.j0 j0Var = this.root;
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
    private final void N(Object slotId, Function2<? super Composer, ? super Integer, Unit> content, boolean pausable) throws KotlinNothingValueException {
        if (this.root.t()) {
            I();
            if (this.slotIdToNode.c(slotId)) {
                return;
            }
            this.approachPrecomposeSlotHandleMap.u(slotId);
            t0<Object, w2.j0> t0Var = this.precomposeMap;
            w2.j0 j0VarE = t0Var.e(slotId);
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

    private final void P(w2.j0 j0Var) {
        w2.w0 w0VarL0 = j0Var.l0();
        w2.j0.g gVar = w2.j0.g.NotUsed;
        w0VarL0.x2(gVar);
        u0 u0VarI0 = j0Var.i0();
        if (u0VarI0 != null) {
            u0VarI0.v2(gVar);
        }
    }

    private final void Q(b bVar, boolean z6) {
        a3 composition;
        if (z6 || !bVar.getComposedWithReusableContentHost()) {
            bVar.j(androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null));
        } else {
            bVar.i(false);
        }
        if (bVar.getPausedComposition() != null) {
            w(bVar);
            return;
        }
        if (z6) {
            a3 composition2 = bVar.getComposition();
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

    private final void U(w2.j0 node, b nodeState, boolean pausable) {
        if (!(nodeState.getPausedComposition() == null)) {
            t2.a.a("new subcompose call while paused composition is still active");
        }
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            w2.j0 j0Var = this.root;
            j0Var.ignoreRemeasureRequests = true;
            a3 composition = nodeState.getComposition();
            p008k1.t tVar = this.compositionContext;
            if (tVar == null) {
                t2.a.c("parent composition reference not set");
                throw new KotlinNothingValueException();
            }
            if (composition == null || composition.d()) {
                composition = pausable ? u2.a(node, tVar) : u2.b(node, tVar);
            }
            nodeState.l(composition);
            Function2<? super Composer, ? super Integer, Unit> function2D = nodeState.d();
            if (G() != null) {
                nodeState.k(false);
            } else {
                nodeState.k(true);
                function2D = s1.v.c(1524156494, true, new j(nodeState, function2D));
            }
            if (pausable) {
                Intrinsics.checkNotNull(composition, "null cannot be cast to non-null type androidx.compose.runtime.PausableComposition");
                if (nodeState.getForceReuse()) {
                    nodeState.p(((u1) composition).i(function2D));
                } else {
                    nodeState.p(((u1) composition).b(function2D));
                }
            } else if (nodeState.getForceReuse()) {
                composition.h(function2D);
            } else {
                composition.e(function2D);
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

    private final void V(w2.j0 node, Object slotId, boolean pausable, Function2<? super Composer, ? super Integer, Unit> content) {
        t0<w2.j0, b> t0Var = this.nodeToNodeState;
        b bVarE = t0Var.e(node);
        if (bVarE == null) {
            b bVar = new b(slotId, u2.g.f22113a.a(), null, 4, null);
            t0Var.x(node, bVar);
            bVarE = bVar;
        }
        b bVar2 = bVarE;
        boolean z6 = bVar2.d() != content;
        if (bVar2.getPausedComposition() != null) {
            if (z6) {
                w(bVar2);
            } else if (pausable) {
                return;
            } else {
                t(bVar2, true);
            }
        }
        a3 composition = bVar2.getComposition();
        boolean zX = composition != null ? composition.x() : true;
        if (z6 || zX || bVar2.getForceRecompose()) {
            bVar2.m(content);
            U(node, bVar2, pausable);
            bVar2.n(false);
        }
    }

    private final w2.j0 W(Object slotId) {
        int i6;
        if (this.reusableCount == 0) {
            return null;
        }
        List<w2.j0> listT = this.root.T();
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
                if (bVar.getSlotId() == f0.f5304a || this.slotReusePolicy.b(slotId, bVar.getSlotId())) {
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
        w2.j0 j0Var = listT.get(i7);
        b bVarE2 = this.nodeToNodeState.e(j0Var);
        Intrinsics.checkNotNull(bVarE2);
        b bVar2 = bVarE2;
        bVar2.j(androidx.compose.runtime.k0.d(Boolean.TRUE, null, 2, null));
        bVar2.o(true);
        bVar2.n(true);
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(b bVar, boolean z6) {
        x1 pausedComposition = bVar.getPausedComposition();
        if (pausedComposition != null) {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                w2.j0 j0Var = this.root;
                j0Var.ignoreRemeasureRequests = true;
                if (z6) {
                    while (!pausedComposition.a()) {
                        pausedComposition.b(new e3() { // from class: u2.z
                            @Override // p008k1.e3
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
    public final List<u2.c0> v(Object slotId, Function2<? super Composer, ? super Integer, Unit> content) {
        if (!(this.approachComposedSlotIds.getSize() >= this.currentApproachIndex)) {
            t2.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        int size = this.approachComposedSlotIds.getSize();
        int i6 = this.currentApproachIndex;
        if (size == i6) {
            this.approachComposedSlotIds.c(slotId);
        } else {
            this.approachComposedSlotIds.y(i6, slotId);
        }
        this.currentApproachIndex++;
        if (this.precomposeMap.b(slotId)) {
            w2.j0 j0VarE = this.precomposeMap.e(slotId);
            b bVarE = j0VarE != null ? this.nodeToNodeState.e(j0VarE) : null;
            if (bVarE != null && bVarE.getForceRecompose()) {
                V(j0VarE, slotId, false, content);
            }
        } else {
            this.approachPrecomposeSlotHandleMap.x(slotId, M(slotId, content));
            if (this.root.f0() == w2.j0.e.LayingOut) {
                this.root.B1(true);
            } else {
                w2.j0.E1(this.root, true, false, false, 6, null);
            }
        }
        w2.j0 j0VarE2 = this.precomposeMap.e(slotId);
        if (j0VarE2 != null) {
            List<w2.w0> listX1 = j0VarE2.l0().x1();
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
        x1 pausedComposition = bVar.getPausedComposition();
        if (pausedComposition != null) {
            pausedComposition.cancel();
            bVar.p(null);
            a3 composition = bVar.getComposition();
            if (composition != null) {
                composition.dispose();
            }
            bVar.l(null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final w2.j0 y(int index) throws KotlinNothingValueException {
        w2.j0 j0Var = new w2.j0(true, 0, 2, null);
        w2.j0 j0Var2 = this.root;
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
        boolean z6 = false;
        this.reusableCount = 0;
        List<w2.j0> listT = this.root.T();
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
            boolean z7 = false;
            while (size >= startIndex) {
                try {
                    w2.j0 j0Var = listT.get(size);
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
                                z7 = true;
                            }
                        }
                    } else {
                        w2.j0 j0Var2 = this.root;
                        j0Var2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.u(j0Var);
                        a3 composition = bVar.getComposition();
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
            z6 = z7;
        }
        if (z6) {
            androidx.compose.runtime.snapshots.g.INSTANCE.m();
        }
        I();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:7:0x001b->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0056 A[EDGE_INSN: B:28:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:7:0x001b->B:17:0x0053], SYNTHETIC] */
    public final void F() {
        if (this.reusableCount != this.root.T().size()) {
            t0<w2.j0, b> t0Var = this.nodeToNodeState;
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
                w2.j0.E1(this.root, false, false, false, 7, null);
            } else {
                if (this.root.m0()) {
                    return;
                }
                w2.j0.I1(this.root, false, false, false, 7, null);
            }
        }
    }

    public final void I() {
        int size = this.root.T().size();
        if (!(this.nodeToNodeState.get_size() == size)) {
            t2.a.a("Inconsistency between the count of nodes tracked by the state (" + this.nodeToNodeState.get_size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.reusableCount) - this.precomposedCount >= 0)) {
            t2.a.a("Incorrect state. Total children " + size + ". Reusable children " + this.reusableCount + ". Precomposed children " + this.precomposedCount);
        }
        if (this.precomposeMap.get_size() == this.precomposedCount) {
            return;
        }
        t2.a.a("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + this.precomposeMap.get_size());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final g0.b M(Object slotId, Function2<? super Composer, ? super Integer, Unit> content) throws KotlinNothingValueException {
        N(slotId, content, false);
        return z(slotId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final g0.a O(Object slotId, Function2<? super Composer, ? super Integer, Unit> content) throws KotlinNothingValueException {
        if (!this.root.t()) {
            return new h(slotId);
        }
        N(slotId, content, true);
        return new i(slotId);
    }

    public final void R(p008k1.t tVar) {
        this.compositionContext = tVar;
    }

    public final void S(h0 h0Var) {
        if (this.slotReusePolicy != h0Var) {
            this.slotReusePolicy = h0Var;
            J(false);
            w2.j0.I1(this.root, false, false, false, 7, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    public final List<u2.c0> T(Object slotId, Function2<? super Composer, ? super Integer, Unit> content) throws KotlinNothingValueException {
        k kVar;
        I();
        w2.j0.e eVarF0 = this.root.f0();
        w2.j0.e eVar = w2.j0.e.Measuring;
        if (!(eVarF0 == eVar || eVarF0 == w2.j0.e.LayingOut || eVarF0 == w2.j0.e.LookaheadMeasuring || eVarF0 == w2.j0.e.LookaheadLayingOut)) {
            t2.a.b("subcompose can only be used inside the measure or layout blocks");
        }
        t0<Object, w2.j0> t0Var = this.slotIdToNode;
        w2.j0 j0VarE = t0Var.e(slotId);
        if (j0VarE == null) {
            j0VarE = this.precomposeMap.u(slotId);
            if (j0VarE != null) {
                if (!(this.precomposedCount > 0)) {
                    t2.a.b("Check failed.");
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
        w2.j0 j0Var = j0VarE;
        if (CollectionsKt.getOrNull(this.root.T(), this.currentIndex) == j0Var) {
            kVar = this;
        } else {
            int iIndexOf = this.root.T().indexOf(j0Var);
            if (!(iIndexOf >= this.currentIndex)) {
                t2.a.a("Key \"" + slotId + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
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
        return (eVarF0 == eVar || eVarF0 == w2.j0.e.LayingOut) ? j0Var.P() : j0Var.O();
    }

    @Override // p008k1.h
    public void a() {
        B();
    }

    @Override // p008k1.h
    public void f() {
        J(true);
    }

    @Override // p008k1.h
    public void n() {
        J(false);
    }

    public final u2.d0 x(Function2<? super w0, ? super u3.b, ? extends u2.e0> block) {
        return new d(block, this.NoIntrinsicsMessage);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010$\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010+\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u00102\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00104\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u0010\u0010\u001e\"\u0004\b3\u0010 R$\u00107\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u001e\"\u0004\b6\u0010 ¨\u00068"}, d2 = {"Landroidx/compose/ui/layout/k$b;", "", "slotId", "Lkotlin/Function0;", "", "content", "Lk1/a3;", "composition", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lk1/a3;)V", "a", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "q", "(Ljava/lang/Object;)V", "b", "Lkotlin/jvm/functions/Function2;", "d", "()Lkotlin/jvm/functions/Function2;", "m", "(Lkotlin/jvm/functions/Function2;)V", "c", "Lk1/a3;", "()Lk1/a3;", "l", "(Lk1/a3;)V", "", "Z", "e", "()Z", "n", "(Z)V", "forceRecompose", "f", "o", "forceReuse", "Lk1/x1;", "Lk1/x1;", "g", "()Lk1/x1;", "p", "(Lk1/x1;)V", "pausedComposition", "Lk1/o1;", "Lk1/o1;", "getActiveState", "()Lk1/o1;", "j", "(Lk1/o1;)V", "activeState", "k", "composedWithReusableContentHost", "value", "i", "active", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Object slotId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Function2<? super Composer, ? super Integer, Unit> content;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private a3 composition;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean forceRecompose;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean forceReuse;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private x1 pausedComposition;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private o1<Boolean> activeState;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean composedWithReusableContentHost;

        public b(Object obj, Function2<? super Composer, ? super Integer, Unit> function2, a3 a3Var) {
            this.slotId = obj;
            this.content = function2;
            this.composition = a3Var;
            this.activeState = androidx.compose.runtime.k0.d(Boolean.TRUE, null, 2, null);
        }

        public final boolean a() {
            return this.activeState.getValue().booleanValue();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getComposedWithReusableContentHost() {
            return this.composedWithReusableContentHost;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final a3 getComposition() {
            return this.composition;
        }

        public final Function2<Composer, Integer, Unit> d() {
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

        /* JADX INFO: renamed from: g, reason: from getter */
        public final x1 getPausedComposition() {
            return this.pausedComposition;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Object getSlotId() {
            return this.slotId;
        }

        public final void i(boolean z6) {
            this.activeState.setValue(Boolean.valueOf(z6));
        }

        public final void j(o1<Boolean> o1Var) {
            this.activeState = o1Var;
        }

        public final void k(boolean z6) {
            this.composedWithReusableContentHost = z6;
        }

        public final void l(a3 a3Var) {
            this.composition = a3Var;
        }

        public final void m(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.content = function2;
        }

        public final void n(boolean z6) {
            this.forceRecompose = z6;
        }

        public final void o(boolean z6) {
            this.forceReuse = z6;
        }

        public final void p(x1 x1Var) {
            this.pausedComposition = x1Var;
        }

        public final void q(Object obj) {
            this.slotId = obj;
        }

        public /* synthetic */ b(Object obj, Function2 function2, a3 a3Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i6 & 4) != 0 ? null : a3Var);
        }
    }
}
