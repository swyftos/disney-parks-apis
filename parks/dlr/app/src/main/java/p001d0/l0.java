package p001d0;

import androidx.compose.ui.platform.j3;
import androidx.core.app.NotificationCompat;
import h2.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.PointerInputChange;
import t2.j0;
import t2.o;
import t2.o0;
import t2.p;
import t2.r;
import t2.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a0\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001a\u0082\u0001\u0010\u0017\u001a\u00020\u0005*\u00020\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f26\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00050\u0012H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018\u001aê\u0001\u0010 \u001a\u00020\u0005*\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192M\b\u0002\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00050\u001b2#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00050\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f26\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00050\u0012H\u0086@¢\u0006\u0004\b \u0010!\u001a^\u0010'\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\"26\u0010&\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110$¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00050\u0012H\u0086@¢\u0006\u0004\b'\u0010(\u001a0\u0010)\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0086@¢\u0006\u0004\b)\u0010\t\u001a\u0082\u0001\u0010+\u001a\u00020\u0005*\u00020\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f26\u0010*\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110$¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00050\u0012H\u0086@¢\u0006\u0004\b+\u0010\u0018\u001a\u001e\u0010,\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b,\u0010\u000b\u001a\u001b\u0010.\u001a\u00020\u0007*\u00020-2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b.\u0010/\u001a\u001b\u00101\u001a\u00020$*\u0002002\u0006\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b1\u00102\"\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105\"\u0014\u00108\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105\"\u0014\u0010:\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00105¨\u0006;"}, d2 = {"Lt2/c;", "Lt2/z;", "pointerId", "Lkotlin/Function1;", "Lt2/a0;", "", "onDrag", "", "B", "(Lt2/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lt2/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/j0;", "Lh2/e;", "onDragStart", "Lkotlin/Function0;", "onDragEnd", "onDragCancel", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "change", "dragAmount", "o", "(Lt2/j0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld0/j1;", "orientationLock", "Lkotlin/Function3;", "down", "slopTriggerChange", "overSlopOffset", "shouldAwaitTouchSlop", "n", "(Lt2/j0;Ld0/j1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/o0;", "pointerType", "", "overSlop", "onPointerSlopReached", "m", "(Lt2/c;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "onVerticalDrag", "w", "l", "Lt2/o;", "C", "(Lt2/o;J)Z", "Landroidx/compose/ui/platform/j3;", "D", "(Landroidx/compose/ui/platform/j3;I)F", "Lx3/h;", "a", "F", "mouseSlop", "b", "defaultTouchSlop", "c", "mouseToTouchSlopRatio", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1089:1\n831#1,17:1090\n848#1,4:1114\n852#1,9:1124\n861#1,11:1134\n790#1,4:1145\n794#1,2:1156\n796#1,8:1164\n831#1,17:1172\n848#1,4:1196\n852#1,9:1206\n861#1:1216\n862#1,10:1220\n831#1,17:1230\n848#1,4:1254\n852#1,9:1264\n861#1:1274\n862#1,10:1278\n746#1,7:1288\n790#1,4:1295\n794#1,2:1306\n796#1,7:1314\n753#1,6:1321\n759#1:1330\n754#1,8:1333\n803#1:1341\n762#1:1342\n751#1:1343\n764#1,10:1344\n790#1,4:1354\n794#1,2:1365\n796#1,7:1373\n803#1:1383\n831#1,17:1384\n848#1,4:1408\n852#1,9:1418\n861#1:1428\n862#1,10:1432\n831#1,17:1442\n848#1,4:1466\n852#1,9:1476\n861#1:1486\n862#1,10:1490\n746#1,7:1500\n790#1,4:1507\n794#1,2:1518\n796#1,7:1526\n753#1,6:1533\n759#1:1542\n754#1,8:1545\n803#1:1553\n762#1:1554\n751#1:1555\n764#1,10:1556\n790#1,4:1566\n794#1,2:1577\n796#1,7:1585\n803#1:1595\n790#1,4:1596\n794#1,2:1607\n796#1,7:1615\n803#1:1628\n790#1,4:1629\n794#1,2:1640\n796#1,7:1648\n803#1:1661\n118#2:1107\n35#2,5:1108\n119#2:1113\n35#2,5:1118\n119#2:1123\n118#2:1149\n35#2,5:1150\n119#2:1155\n35#2,5:1158\n119#2:1163\n118#2:1189\n35#2,5:1190\n119#2:1195\n35#2,5:1200\n119#2:1205\n118#2:1247\n35#2,5:1248\n119#2:1253\n35#2,5:1258\n119#2:1263\n118#2:1299\n35#2,5:1300\n119#2:1305\n35#2,5:1308\n119#2:1313\n118#2:1358\n35#2,5:1359\n119#2:1364\n35#2,5:1367\n119#2:1372\n118#2:1401\n35#2,5:1402\n119#2:1407\n35#2,5:1412\n119#2:1417\n118#2:1459\n35#2,5:1460\n119#2:1465\n35#2,5:1470\n119#2:1475\n118#2:1511\n35#2,5:1512\n119#2:1517\n35#2,5:1520\n119#2:1525\n118#2:1570\n35#2,5:1571\n119#2:1576\n35#2,5:1579\n119#2:1584\n118#2:1600\n35#2,5:1601\n119#2:1606\n35#2,5:1609\n119#2:1614\n118#2:1633\n35#2,5:1634\n119#2:1639\n35#2,5:1642\n119#2:1647\n118#2:1662\n35#2,5:1663\n119#2:1668\n118#2:1669\n35#2,5:1670\n119#2:1675\n118#2:1676\n35#2,5:1677\n119#2:1682\n118#2:1683\n35#2,5:1684\n119#2:1689\n118#2:1691\n35#2,5:1692\n119#2:1697\n118#2:1698\n35#2,5:1699\n119#2:1704\n118#2:1705\n35#2,5:1706\n119#2:1711\n118#2:1712\n35#2,5:1713\n119#2:1718\n118#2:1719\n35#2,5:1720\n119#2:1725\n118#2:1726\n35#2,5:1727\n119#2:1732\n103#2:1734\n35#2,5:1735\n104#2:1740\n118#2:1741\n35#2,5:1742\n119#2:1747\n118#2:1748\n35#2,5:1749\n119#2:1754\n273#3:1133\n273#3:1215\n273#3:1273\n273#3:1427\n273#3:1485\n273#3:1690\n273#3:1733\n69#4:1217\n69#4:1275\n69#4:1327\n65#4:1331\n69#4:1380\n65#4:1429\n65#4:1487\n69#4:1539\n65#4:1543\n65#4:1592\n69#4:1622\n65#4:1625\n69#4:1655\n65#4:1658\n70#5:1218\n70#5:1276\n70#5:1328\n60#5:1332\n70#5:1381\n60#5:1430\n60#5:1488\n70#5:1540\n60#5:1544\n60#5:1593\n70#5:1623\n60#5:1626\n70#5:1656\n60#5:1659\n22#6:1219\n22#6:1277\n22#6:1329\n22#6:1382\n22#6:1431\n22#6:1489\n22#6:1541\n22#6:1594\n22#6:1624\n22#6:1627\n22#6:1657\n22#6:1660\n118#7:1755\n113#7:1756\n63#8:1757\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n*L\n81#1:1090,17\n81#1:1114,4\n81#1:1124,9\n81#1:1134,11\n144#1:1145,4\n144#1:1156,2\n144#1:1164,8\n414#1:1172,17\n414#1:1196,4\n414#1:1206,9\n414#1:1216\n414#1:1220,10\n444#1:1230,17\n444#1:1254,4\n444#1:1264,9\n444#1:1274\n444#1:1278,10\n471#1:1288,7\n471#1:1295,4\n471#1:1306,2\n471#1:1314,7\n471#1:1321,6\n471#1:1330\n471#1:1333,8\n471#1:1341\n471#1:1342\n471#1:1343\n471#1:1344,10\n500#1:1354,4\n500#1:1365,2\n500#1:1373,7\n500#1:1383\n586#1:1384,17\n586#1:1408,4\n586#1:1418,9\n586#1:1428\n586#1:1432,10\n616#1:1442,17\n616#1:1466,4\n616#1:1476,9\n616#1:1486\n616#1:1490,10\n640#1:1500,7\n640#1:1507,4\n640#1:1518,2\n640#1:1526,7\n640#1:1533,6\n640#1:1542\n640#1:1545,8\n640#1:1553\n640#1:1554\n640#1:1555\n640#1:1556,10\n669#1:1566,4\n669#1:1577,2\n669#1:1585,7\n669#1:1595\n752#1:1596,4\n752#1:1607,2\n752#1:1615,7\n752#1:1628\n752#1:1629,4\n752#1:1640,2\n752#1:1648,7\n752#1:1661\n81#1:1107\n81#1:1108,5\n81#1:1113\n81#1:1118,5\n81#1:1123\n144#1:1149\n144#1:1150,5\n144#1:1155\n144#1:1158,5\n144#1:1163\n414#1:1189\n414#1:1190,5\n414#1:1195\n414#1:1200,5\n414#1:1205\n444#1:1247\n444#1:1248,5\n444#1:1253\n444#1:1258,5\n444#1:1263\n471#1:1299\n471#1:1300,5\n471#1:1305\n471#1:1308,5\n471#1:1313\n500#1:1358\n500#1:1359,5\n500#1:1364\n500#1:1367,5\n500#1:1372\n586#1:1401\n586#1:1402,5\n586#1:1407\n586#1:1412,5\n586#1:1417\n616#1:1459\n616#1:1460,5\n616#1:1465\n616#1:1470,5\n616#1:1475\n640#1:1511\n640#1:1512,5\n640#1:1517\n640#1:1520,5\n640#1:1525\n669#1:1570\n669#1:1571,5\n669#1:1576\n669#1:1579,5\n669#1:1584\n752#1:1600\n752#1:1601,5\n752#1:1606\n752#1:1609,5\n752#1:1614\n752#1:1633\n752#1:1634,5\n752#1:1639\n752#1:1642,5\n752#1:1647\n793#1:1662\n793#1:1663,5\n793#1:1668\n795#1:1669\n795#1:1670,5\n795#1:1675\n847#1:1676\n847#1:1677,5\n847#1:1682\n851#1:1683\n851#1:1684,5\n851#1:1689\n847#1:1691\n847#1:1692,5\n847#1:1697\n851#1:1698\n851#1:1699,5\n851#1:1704\n847#1:1705\n847#1:1706,5\n847#1:1711\n851#1:1712\n851#1:1713,5\n851#1:1718\n896#1:1719\n896#1:1720,5\n896#1:1725\n898#1:1726\n898#1:1727,5\n898#1:1732\n911#1:1734\n911#1:1735,5\n911#1:1740\n1004#1:1741\n1004#1:1742,5\n1004#1:1747\n1069#1:1748\n1069#1:1749,5\n1069#1:1754\n81#1:1133\n414#1:1215\n444#1:1273\n586#1:1427\n616#1:1485\n860#1:1690\n907#1:1733\n417#1:1217\n447#1:1275\n471#1:1327\n471#1:1331\n500#1:1380\n589#1:1429\n619#1:1487\n640#1:1539\n640#1:1543\n669#1:1592\n758#1:1622\n759#1:1625\n758#1:1655\n759#1:1658\n417#1:1218\n447#1:1276\n471#1:1328\n471#1:1332\n500#1:1381\n589#1:1430\n619#1:1488\n640#1:1540\n640#1:1544\n669#1:1593\n758#1:1623\n759#1:1626\n758#1:1656\n759#1:1659\n417#1:1219\n447#1:1277\n471#1:1329\n500#1:1382\n589#1:1431\n619#1:1489\n640#1:1541\n669#1:1594\n758#1:1624\n759#1:1627\n758#1:1657\n759#1:1660\n1075#1:1755\n1076#1:1756\n1077#1:1757\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f10808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f10809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f10810c;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {1092}, m = "awaitDragOrCancellation-rnUCldI", n = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10811o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10812p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f10813q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10814r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10813q = obj;
            this.f10814r |= androidx.customview.widget.a.INVALID_ID;
            return l0.k(null, 0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0}, l = {1012}, m = "awaitLongPressOrCancellation-rnUCldI", n = {"initialDown", "longPress", "deepPress"}, s = {"L$0", "L$1", "L$2"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10815o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10816p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10817q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f10818r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f10819s;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10818r = obj;
            this.f10819s |= androidx.customview.widget.a.INVALID_ID;
            return l0.l(null, 0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", i = {0, 0, 1, 1, 1}, l = {1015, 1037}, m = "invokeSuspend", n = {"$this$withTimeout", "finished", "$this$withTimeout", NotificationCompat.CATEGORY_EVENT, "finished"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1089:1\n88#2:1090\n35#2,5:1091\n89#2:1096\n103#2:1097\n35#2,5:1098\n104#2:1103\n103#2:1104\n35#2,5:1105\n104#2:1110\n118#2:1111\n35#2,5:1112\n119#2:1117\n118#2:1118\n35#2,5:1119\n119#2:1124\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n*L\n1016#1:1090\n1016#1:1091,5\n1016#1:1096\n1022#1:1097\n1022#1:1098,5\n1022#1:1103\n1038#1:1104\n1038#1:1105,5\n1038#1:1110\n1042#1:1111\n1042#1:1112,5\n1042#1:1117\n1052#1:1118\n1052#1:1119,5\n1052#1:1124\n*E\n"})
    static final class c extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10820o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10821p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10822q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private /* synthetic */ Object f10823r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f10824s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<PointerInputChange> f10825t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<PointerInputChange> f10826u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.BooleanRef booleanRef, Ref.ObjectRef<PointerInputChange> objectRef, Ref.ObjectRef<PointerInputChange> objectRef2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10824s = booleanRef;
            this.f10825t = objectRef;
            this.f10826u = objectRef2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f10824s, this.f10825t, this.f10826u, continuation);
            cVar.f10823r = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0063  */
        /* JADX WARN: Code duplicated, block: B:20:0x0070 A[LOOP:2: B:16:0x0061->B:20:0x0070, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:72:0x0073 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:73:0x0074 A[EDGE_INSN: B:73:0x0074->B:22:0x0074 BREAK  A[LOOP:2: B:16:0x0061->B:20:0x0070], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00be -> B:38:0x00c1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 355
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.l0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1105, 1145}, m = "awaitVerticalPointerSlopOrCancellation-gDDlDlE", n = {"onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10827o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10828p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10829q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f10830r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f10831s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        float f10832t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f10833u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f10834v;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10833u = obj;
            this.f10834v |= androidx.customview.widget.a.INVALID_ID;
            return l0.m(null, 0L, 0, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", f = "DragGestureDetector.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7}, l = {249, 255, 1105, 1142, 282, 1181, 1219, 1231}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "initialDown", "awaitTouchSlop", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "drag", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "F$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "F$0", "L$0", "L$2", "L$3", "L$4"})
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$13\n+ 2 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1089:1\n831#2,17:1090\n848#2,4:1114\n852#2,9:1124\n861#2,11:1134\n838#2,10:1173\n848#2,4:1190\n852#2,9:1201\n861#2,11:1211\n746#2,7:1222\n790#2,4:1229\n794#2,2:1240\n796#2,7:1248\n753#2,6:1255\n759#2:1264\n754#2,8:1267\n803#2:1275\n762#2:1276\n751#2:1277\n764#2,10:1278\n118#3:1107\n35#3,5:1108\n119#3:1113\n35#3,5:1118\n119#3:1123\n103#3:1145\n35#3,5:1146\n104#3:1151\n103#3:1152\n35#3,5:1153\n104#3:1158\n103#3:1159\n35#3,5:1160\n104#3:1165\n103#3:1166\n35#3,5:1167\n104#3:1172\n118#3:1183\n35#3,5:1184\n119#3:1189\n118#3:1194\n35#3,5:1195\n119#3:1200\n118#3:1233\n35#3,5:1234\n119#3:1239\n35#3,5:1242\n119#3:1247\n273#4:1133\n273#4:1210\n69#5:1261\n65#5:1265\n70#6:1262\n60#6:1266\n22#7:1263\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$13\n*L\n261#1:1090,17\n261#1:1114,4\n261#1:1124,9\n261#1:1134,11\n295#1:1173,10\n295#1:1190,4\n295#1:1201,9\n295#1:1211,11\n312#1:1222,7\n312#1:1229,4\n312#1:1240,2\n312#1:1248,7\n312#1:1255,6\n312#1:1264\n312#1:1267,8\n312#1:1275\n312#1:1276\n312#1:1277\n312#1:1278,10\n261#1:1107\n261#1:1108,5\n261#1:1113\n261#1:1118,5\n261#1:1123\n276#1:1145\n276#1:1146,5\n276#1:1151\n284#1:1152\n284#1:1153,5\n284#1:1158\n284#1:1159\n284#1:1160,5\n284#1:1165\n288#1:1166\n288#1:1167,5\n288#1:1172\n295#1:1183\n295#1:1184,5\n295#1:1189\n295#1:1194\n295#1:1195,5\n295#1:1200\n312#1:1233\n312#1:1234,5\n312#1:1239\n312#1:1242,5\n312#1:1247\n261#1:1133\n295#1:1210\n312#1:1261\n312#1:1265\n312#1:1262\n312#1:1266\n312#1:1263\n*E\n"})
    static final class e extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {
        final /* synthetic */ j1 A;
        final /* synthetic */ Function3<PointerInputChange, PointerInputChange, h2.e, Unit> B;
        final /* synthetic */ Function2<PointerInputChange, h2.e, Unit> C;
        final /* synthetic */ Function0<Unit> D;
        final /* synthetic */ Function1<PointerInputChange, Unit> E;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10835o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10836p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10837q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f10838r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f10839s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f10840t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f10841u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        float f10842v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f10843w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f10844x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f10845y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f10846z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function0<Boolean> function0, Ref.LongRef longRef, j1 j1Var, Function3<? super PointerInputChange, ? super PointerInputChange, ? super h2.e, Unit> function3, Function2<? super PointerInputChange, ? super h2.e, Unit> function2, Function0<Unit> function1, Function1<? super PointerInputChange, Unit> function4, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f10845y = function0;
            this.f10846z = longRef;
            this.A = j1Var;
            this.B = function3;
            this.C = function2;
            this.D = function1;
            this.E = function4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f10845y, this.f10846z, this.A, this.B, this.C, this.D, this.E, continuation);
            eVar.f10844x = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:242:0x0217 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:38:0x020d A[LOOP:8: B:34:0x01f4->B:38:0x020d, LOOP_END] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0389 -> B:113:0x038b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x03f7 -> B:113:0x038b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x044c -> B:81:0x02be). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x0453 -> B:115:0x03a4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:154:0x0473 -> B:155:0x0475). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x0485 -> B:81:0x02be). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x04e6 -> B:174:0x04e9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x01b2 -> B:74:0x02a4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x021d -> B:43:0x021e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x026f -> B:74:0x02a4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0297 -> B:71:0x029a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0333 -> B:89:0x02e3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 1480
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.l0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {536, 539, 547}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectVerticalDragGestures$5\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1089:1\n69#2:1090\n70#3:1091\n22#4:1092\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectVerticalDragGestures$5\n*L\n548#1:1090\n548#1:1091\n548#1:1092\n*E\n"})
    static final class f extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10847o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10848p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f10849q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function1<h2.e, Unit> f10850r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<PointerInputChange, Float, Unit> f10851s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f10852t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f10853u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super h2.e, Unit> function1, Function2<? super PointerInputChange, ? super Float, Unit> function2, Function0<Unit> function0, Function0<Unit> function3, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f10850r = function1;
            this.f10851s = function2;
            this.f10852t = function0;
            this.f10853u = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Ref.FloatRef floatRef, PointerInputChange pointerInputChange, float f6) {
            pointerInputChange.a();
            floatRef.element = f6;
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(Function2 function2, PointerInputChange pointerInputChange) {
            function2.invoke(pointerInputChange, Float.valueOf(Float.intBitsToFloat((int) (p.h(pointerInputChange) & 4294967295L))));
            pointerInputChange.a();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f10850r, this.f10851s, this.f10852t, this.f10853u, continuation);
            fVar.f10849q = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        
            if (r13 == r0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            f fVar;
            t2.c cVar;
            final Ref.FloatRef floatRef;
            f fVar2;
            t2.c cVar2;
            PointerInputChange pointerInputChange;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10848p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                t2.c cVar3 = (t2.c) this.f10849q;
                this.f10849q = cVar3;
                this.f10848p = 1;
                fVar = this;
                obj = e2.f(cVar3, false, null, fVar, 2, null);
                if (obj != coroutine_suspended) {
                    cVar = cVar3;
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                t2.c cVar4 = (t2.c) this.f10849q;
                ResultKt.throwOnFailure(obj);
                fVar = this;
                cVar = cVar4;
            } else {
                if (i6 == 2) {
                    floatRef = (Ref.FloatRef) this.f10847o;
                    cVar2 = (t2.c) this.f10849q;
                    ResultKt.throwOnFailure(obj);
                    fVar2 = this;
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange != null) {
                        fVar2.f10850r.invoke(h2.e.d(pointerInputChange.getPosition()));
                        fVar2.f10851s.invoke(pointerInputChange, Boxing.boxFloat(floatRef.element));
                        long id = pointerInputChange.getId();
                        final Function2<PointerInputChange, Float, Unit> function2 = fVar2.f10851s;
                        Function1 function1 = new Function1() { // from class: d0.n0
                            public final Object invoke(Object obj2) {
                                return l0.f.e(function2, (PointerInputChange) obj2);
                            }
                        };
                        fVar2.f10849q = null;
                        fVar2.f10847o = null;
                        fVar2.f10848p = 3;
                        obj = l0.E(cVar2, id, function1, fVar2);
                    }
                    return Unit.INSTANCE;
                }
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                fVar2 = this;
            }
            if (((Boolean) obj).booleanValue()) {
                fVar2.f10852t.invoke();
            } else {
                fVar2.f10853u.invoke();
            }
            return Unit.INSTANCE;
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
            floatRef = new Ref.FloatRef();
            f fVar3 = fVar;
            long id2 = pointerInputChange2.getId();
            int type = pointerInputChange2.getType();
            Function2 function3 = new Function2() { // from class: d0.m0
                public final Object invoke(Object obj2, Object obj3) {
                    return l0.f.d(floatRef, (PointerInputChange) obj2, ((Float) obj3).floatValue());
                }
            };
            fVar3.f10849q = cVar;
            fVar3.f10847o = floatRef;
            fVar3.f10848p = 2;
            obj = l0.m(cVar, id2, type, function3, fVar3);
            fVar2 = fVar3;
            if (obj != coroutine_suspended) {
                cVar2 = cVar;
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                    fVar2.f10850r.invoke(h2.e.d(pointerInputChange.getPosition()));
                    fVar2.f10851s.invoke(pointerInputChange, Boxing.boxFloat(floatRef.element));
                    long id3 = pointerInputChange.getId();
                    final Function2 function4 = fVar2.f10851s;
                    Function1 function5 = new Function1() { // from class: d0.n0
                        public final Object invoke(Object obj2) {
                            return l0.f.e(function4, (PointerInputChange) obj2);
                        }
                    };
                    fVar2.f10849q = null;
                    fVar2.f10847o = null;
                    fVar2.f10848p = 3;
                    obj = l0.E(cVar2, id3, function5, fVar2);
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {111}, m = "drag-jO51t88", n = {"$this$drag_u2djO51t88", "onDrag"}, s = {"L$0", "L$1"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10854o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10855p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f10856q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10857r;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10856q = obj;
            this.f10857r |= androidx.customview.widget.a.INVALID_ID;
            return l0.B(null, 0L, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0}, l = {1099}, m = "verticalDrag-jO51t88", n = {"onDrag", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10858o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10859p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10860q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f10861r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f10862s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f10863t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10864u;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10863t = obj;
            this.f10864u |= androidx.customview.widget.a.INVALID_ID;
            return l0.E(null, 0L, null, this);
        }
    }

    static {
        float fH = x3.h.h((float) 0.125d);
        f10808a = fH;
        float fH2 = x3.h.h(18);
        f10809b = fH2;
        f10810c = fH / fH2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object B(@org.jetbrains.annotations.NotNull t2.c r4, long r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super t2.PointerInputChange, kotlin.Unit> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof d0.l0.g
            if (r0 == 0) goto L13
            r0 = r8
            d0.l0$g r0 = (d0.l0.g) r0
            int r1 = r0.f10857r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10857r = r1
            goto L18
        L13:
            d0.l0$g r0 = new d0.l0$g
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f10856q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10857r
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f10855p
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r0.f10854o
            t2.c r5 = (t2.c) r5
            kotlin.ResultKt.throwOnFailure(r8)
            r7 = r4
            r4 = r5
            goto L4b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
        L3e:
            r0.f10854o = r4
            r0.f10855p = r7
            r0.f10857r = r3
            java.lang.Object r8 = k(r4, r5, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            t2.a0 r8 = (t2.PointerInputChange) r8
            if (r8 != 0) goto L55
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        L55:
            boolean r5 = t2.p.d(r8)
            if (r5 == 0) goto L60
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        L60:
            r7.invoke(r8)
            long r5 = r8.getId()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.l0.B(t2.c, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(o oVar, long j6) {
        PointerInputChange pointerInputChange;
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = listC.get(i6);
            if (z.b(pointerInputChange.getId(), j6)) {
                break;
            }
            i6++;
        }
        PointerInputChange pointerInputChange2 = pointerInputChange;
        if (pointerInputChange2 != null && pointerInputChange2.getPressed()) {
            z5 = true;
        }
        return true ^ z5;
    }

    public static final float D(@NotNull j3 j3Var, int i6) {
        return o0.g(i6, o0.INSTANCE.b()) ? j3Var.c() * f10810c : j3Var.c();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:28:0x00af A[LOOP:0: B:24:0x0097->B:28:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00b9 A[EDGE_INSN: B:75:0x00b9->B:30:0x00b9 BREAK  A[LOOP:0: B:24:0x0097->B:28:0x00af], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0083 -> B:23:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object E(@org.jetbrains.annotations.NotNull t2.c r17, long r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super t2.PointerInputChange, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.l0.E(t2.c, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091 A[LOOP:0: B:23:0x007b->B:27:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0095 A[EDGE_INSN: B:54:0x0095->B:29:0x0095 BREAK  A[LOOP:0: B:23:0x007b->B:27:0x0091], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object k(@org.jetbrains.annotations.NotNull t2.c r17, long r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super t2.PointerInputChange> r20) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.l0.k(t2.c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    @Nullable
    public static final Object l(@NotNull t2.c cVar, long j6, @NotNull Continuation<? super PointerInputChange> continuation) {
        b bVar;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f10819s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f10819s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f10818r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f10819s;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                if (C(cVar.A1(), j6)) {
                    return null;
                }
                List<PointerInputChange> listC = cVar.A1().c();
                int size = listC.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        pointerInputChange = null;
                        break;
                    }
                    pointerInputChange = listC.get(i8);
                    if (z.b(pointerInputChange.getId(), j6)) {
                        break;
                    }
                    i8++;
                }
                pointerInputChange2 = pointerInputChange;
                if (pointerInputChange2 == null) {
                    return null;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = pointerInputChange2;
                long jF = cVar.getViewConfiguration().f();
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                c cVar2 = new c(booleanRef2, objectRef2, objectRef, null);
                bVar.f10815o = pointerInputChange2;
                bVar.f10816p = objectRef;
                bVar.f10817q = booleanRef2;
                bVar.f10819s = 1;
                if (cVar.f0(jF, cVar2, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
                j6 = objectRef;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) bVar.f10817q;
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) bVar.f10816p;
                pointerInputChange2 = (PointerInputChange) bVar.f10815o;
                ResultKt.throwOnFailure(obj);
                j6 = objectRef3;
            }
            if (!booleanRef.element) {
                return null;
            }
            PointerInputChange pointerInputChange3 = (PointerInputChange) ((Ref.ObjectRef) j6).element;
            return pointerInputChange3 == null ? pointerInputChange2 : pointerInputChange3;
        } catch (r unused) {
            PointerInputChange pointerInputChange4 = (PointerInputChange) j6.element;
            return pointerInputChange4 == null ? pointerInputChange2 : pointerInputChange4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9 A[LOOP:0: B:25:0x00ce->B:29:0x00e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3 A[EDGE_INSN: B:67:0x00f3->B:31:0x00f3 BREAK  A[LOOP:0: B:25:0x00ce->B:29:0x00e9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0181 -> B:61:0x0187). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object m(@org.jetbrains.annotations.NotNull t2.c r21, long r22, int r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super t2.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super t2.PointerInputChange> r26) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.l0.m(t2.c, long, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final Object n(@NotNull j0 j0Var, @Nullable j1 j1Var, @NotNull Function3<? super PointerInputChange, ? super PointerInputChange, ? super h2.e, Unit> function3, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Boolean> function2, @NotNull Function2<? super PointerInputChange, ? super h2.e, Unit> function4, @NotNull Continuation<? super Unit> continuation) {
        Object objD = y0.d(j0Var, new e(function2, new Ref.LongRef(), j1Var, function3, function4, function0, function1, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    @Nullable
    public static final Object o(@NotNull j0 j0Var, @NotNull final Function1<? super h2.e, Unit> function1, @NotNull final Function0<Unit> function0, @NotNull Function0<Unit> function2, @NotNull Function2<? super PointerInputChange, ? super h2.e, Unit> function3, @NotNull Continuation<? super Unit> continuation) {
        Object objN = n(j0Var, null, new Function3() { // from class: d0.i0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l0.t(function1, (PointerInputChange) obj, (PointerInputChange) obj2, (e) obj3);
            }
        }, new Function1() { // from class: d0.j0
            public final Object invoke(Object obj) {
                return l0.u(function0, (PointerInputChange) obj);
            }
        }, function2, new Function0() { // from class: d0.k0
            public final Object invoke() {
                return Boolean.valueOf(l0.v());
            }
        }, function3, continuation);
        return objN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN : Unit.INSTANCE;
    }

    public static /* synthetic */ Object p(j0 j0Var, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            function1 = new Function1() { // from class: d0.c0
                public final Object invoke(Object obj2) {
                    return l0.q((e) obj2);
                }
            };
        }
        if ((i6 & 2) != 0) {
            function0 = new Function0() { // from class: d0.d0
                public final Object invoke() {
                    return l0.r();
                }
            };
        }
        if ((i6 & 4) != 0) {
            function2 = new Function0() { // from class: d0.e0
                public final Object invoke() {
                    return l0.s();
                }
            };
        }
        Function0 function4 = function2;
        return o(j0Var, function1, function0, function4, function3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(h2.e eVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function1 function1, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, h2.e eVar) {
        function1.invoke(h2.e.d(pointerInputChange2.getPosition()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function0 function0, PointerInputChange pointerInputChange) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v() {
        return true;
    }

    @Nullable
    public static final Object w(@NotNull j0 j0Var, @NotNull Function1<? super h2.e, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function2, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function3, @NotNull Continuation<? super Unit> continuation) {
        Object objD = y0.d(j0Var, new f(function1, function3, function0, function2, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    public static /* synthetic */ Object x(j0 j0Var, Function1 function1, Function0 function0, Function0 function2, Function2 function3, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            function1 = new Function1() { // from class: d0.f0
                public final Object invoke(Object obj2) {
                    return l0.y((e) obj2);
                }
            };
        }
        if ((i6 & 2) != 0) {
            function0 = new Function0() { // from class: d0.g0
                public final Object invoke() {
                    return l0.z();
                }
            };
        }
        if ((i6 & 4) != 0) {
            function2 = new Function0() { // from class: d0.h0
                public final Object invoke() {
                    return l0.A();
                }
            };
        }
        Function0 function4 = function2;
        return w(j0Var, function1, function0, function4, function3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(h2.e eVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z() {
        return Unit.INSTANCE;
    }
}
