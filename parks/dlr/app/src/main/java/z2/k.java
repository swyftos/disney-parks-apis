package z2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\u0001*\u00020\u000b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0000*\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u000bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\b*\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0011\u0010\u001f\u001a\u00020\u001e*\u00020\u000b¢\u0006\u0004\b\u001f\u0010 \u001a\u0011\u0010\"\u001a\u00020!*\u00020\u000b¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010%\u001a\u00020$*\u00020\u000b¢\u0006\u0004\b%\u0010&\u001a\u0011\u0010(\u001a\u00020'*\u00020\u000b¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010,\u001a\u00020\b*\u00020\u000b2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-\u001a\u0015\u0010/\u001a\u0004\u0018\u00010.*\u00020\u0006H\u0000¢\u0006\u0004\b/\u00100\u001a\u001d\u00101\u001a\u0004\u0018\u00010\u0006*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0002¢\u0006\u0004\b1\u00102\"\u0018\u00105\u001a\u00020\u0001*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lz2/j0;", "", "zOrder", "Lp1/c;", "f", "(Lz2/j0;Z)Lp1/c;", "Landroidx/compose/ui/e$c;", "node", "", "c", "(Lp1/c;Landroidx/compose/ui/e$c;Z)V", "Lz2/j;", "Lz2/h1;", "type", "g", "(Lz2/j;I)Z", "kind", "Lz2/f1;", "k", "(Lz2/j;I)Lz2/f1;", "p", "(Lz2/j;)Lz2/j0;", "Lg3/q;", "r", "(Lz2/j;)Lg3/q;", "Lz2/r1;", "q", "(Lz2/j;)Lz2/r1;", "j", "(Lz2/j;)V", "Lx3/d;", "l", "(Lz2/j;)Lx3/d;", "Landroidx/compose/ui/graphics/v0;", "m", "(Lz2/j;)Landroidx/compose/ui/graphics/v0;", "Lx3/t;", "o", "(Lz2/j;)Lx3/t;", "Lx2/r;", "n", "(Lz2/j;)Lx2/r;", "Lh2/e;", "delta", "e", "(Lz2/j;J)V", "Lz2/e0;", "d", "(Landroidx/compose/ui/e$c;)Lz2/e0;", "i", "(Lp1/c;)Landroidx/compose/ui/e$c;", "h", "(Lz2/j;)Z", "isDelegationRoot", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDelegatableNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,491:1\n210#1:525\n211#1,10:530\n210#1:548\n211#1,6:553\n450#1,6:559\n460#1,2:566\n462#1,8:571\n470#1,9:582\n479#1,8:594\n218#1,3:602\n203#1,8:605\n211#1,6:617\n450#1,6:623\n460#1,2:630\n462#1,8:635\n470#1,9:646\n479#1,8:658\n218#1,3:666\n223#1:669\n224#1,4:674\n450#1,6:678\n460#1,2:685\n462#1,8:690\n470#1,9:701\n479#1,8:713\n229#1,3:721\n91#1:724\n92#1,8:729\n450#1,6:737\n460#1,2:744\n462#1,8:749\n470#1,9:760\n479#1,8:772\n101#1,7:780\n91#1,9:787\n450#1,12:796\n462#1,8:811\n470#1,9:822\n479#1,8:834\n101#1,7:842\n91#1:849\n92#1,8:854\n450#1,6:864\n460#1,2:871\n462#1,8:876\n470#1,9:887\n479#1,8:899\n101#1,7:907\n248#1,5:914\n91#1:919\n92#1,8:924\n450#1,6:932\n460#1,2:939\n462#1,8:944\n470#1,9:955\n479#1,8:967\n101#1,7:975\n248#1,5:982\n91#1:987\n92#1,8:992\n450#1,6:1000\n460#1,2:1007\n462#1,8:1012\n470#1,9:1023\n479#1,8:1035\n101#1,7:1043\n149#1:1050\n150#1:1055\n151#1,3:1059\n154#1:1063\n155#1,9:1065\n450#1,6:1074\n460#1,2:1081\n462#1,17:1086\n479#1,8:1106\n164#1,6:1114\n149#1,2:1120\n151#1,3:1125\n154#1:1129\n155#1,9:1131\n450#1,12:1140\n462#1,17:1155\n479#1,8:1175\n164#1,6:1183\n450#1,6:1189\n460#1,2:1196\n462#1,8:1201\n470#1,9:1212\n479#1,8:1224\n149#1:1232\n150#1:1237\n151#1,3:1241\n154#1:1245\n155#1,9:1247\n450#1,6:1256\n460#1,2:1263\n462#1,8:1268\n470#1,9:1279\n479#1,8:1291\n164#1,6:1299\n450#1,6:1305\n460#1,2:1312\n462#1,8:1317\n470#1,9:1328\n479#1,8:1340\n149#1,2:1348\n151#1,3:1353\n154#1:1357\n155#1,9:1359\n450#1,6:1368\n460#1,2:1375\n462#1,8:1380\n470#1,9:1391\n479#1,8:1403\n164#1,6:1411\n180#1:1417\n181#1:1422\n182#1,3:1426\n185#1,6:1430\n450#1,6:1436\n460#1,2:1443\n462#1,8:1448\n470#1,9:1459\n479#1,8:1471\n191#1,8:1479\n180#1,2:1487\n182#1,9:1492\n450#1,12:1501\n462#1,8:1516\n470#1,9:1527\n479#1,8:1539\n191#1,8:1547\n180#1:1555\n181#1:1560\n182#1,3:1564\n185#1,6:1568\n450#1,6:1574\n460#1,2:1581\n462#1,8:1586\n470#1,9:1597\n479#1,8:1609\n191#1,8:1617\n180#1,2:1625\n182#1,9:1630\n450#1,12:1639\n462#1,8:1654\n470#1,9:1665\n479#1,8:1677\n191#1,8:1685\n57#2,4:492\n57#2,4:496\n57#2,4:508\n57#2,4:517\n57#2,4:526\n57#2,4:540\n57#2,4:544\n57#2,4:549\n57#2,4:613\n57#2,4:670\n57#2,4:725\n57#2,4:850\n57#2,4:920\n57#2,4:988\n57#2,4:1051\n57#2,4:1233\n57#2,4:1418\n57#2,4:1556\n78#2,5:1693\n78#2,5:1698\n57#2,4:1703\n57#2,4:1708\n448#3,8:500\n519#3:515\n44#3:516\n519#3:524\n519#3:1062\n44#3:1064\n519#3:1128\n44#3:1130\n519#3:1244\n44#3:1246\n519#3:1356\n44#3:1358\n519#3:1429\n519#3:1567\n516#3:1727\n1107#4:512\n1085#4,2:513\n1107#4:521\n1085#4,2:522\n1107#4:579\n1085#4,2:580\n1107#4:643\n1085#4,2:644\n1107#4:698\n1085#4,2:699\n1107#4:757\n1085#4,2:758\n1107#4:819\n1085#4,2:820\n1107#4:884\n1085#4,2:885\n1107#4:952\n1085#4,2:953\n1107#4:1020\n1085#4,2:1021\n1107#4:1056\n1085#4,2:1057\n1107#4:1122\n1085#4,2:1123\n1107#4:1209\n1085#4,2:1210\n1107#4:1238\n1085#4,2:1239\n1107#4:1276\n1085#4,2:1277\n1107#4:1325\n1085#4,2:1326\n1107#4:1350\n1085#4,2:1351\n1107#4:1388\n1085#4,2:1389\n1107#4:1423\n1085#4,2:1424\n1107#4:1456\n1085#4,2:1457\n1107#4:1489\n1085#4,2:1490\n1107#4:1524\n1085#4,2:1525\n1107#4:1561\n1085#4,2:1562\n1107#4:1594\n1085#4,2:1595\n1107#4:1627\n1085#4,2:1628\n1107#4:1662\n1085#4,2:1663\n1107#4:1721\n1085#4,2:1722\n247#5:565\n247#5:629\n247#5:684\n247#5:743\n247#5:862\n247#5:863\n247#5:870\n247#5:938\n247#5:1006\n247#5:1080\n247#5:1195\n247#5:1262\n247#5:1311\n247#5:1374\n247#5:1442\n247#5:1580\n247#5:1713\n247#5:1715\n247#5:1716\n247#5:1720\n240#6,3:568\n243#6,3:591\n240#6,3:632\n243#6,3:655\n240#6,3:687\n243#6,3:710\n240#6,3:746\n243#6,3:769\n240#6,3:808\n243#6,3:831\n240#6,3:873\n243#6,3:896\n240#6,3:941\n243#6,3:964\n240#6,3:1009\n243#6,3:1032\n240#6,3:1083\n243#6,3:1103\n240#6,3:1152\n243#6,3:1172\n240#6,3:1198\n243#6,3:1221\n240#6,3:1265\n243#6,3:1288\n240#6,3:1314\n243#6,3:1337\n240#6,3:1377\n243#6,3:1400\n240#6,3:1445\n243#6,3:1468\n240#6,3:1513\n243#6,3:1536\n240#6,3:1583\n243#6,3:1606\n240#6,3:1651\n243#6,3:1674\n240#6,3:1717\n243#6,3:1724\n82#7:1707\n82#7:1712\n82#7:1714\n*S KotlinDebug\n*F\n+ 1 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n*L\n203#1:525\n203#1:530,10\n236#1:548\n236#1:553,6\n236#1:559,6\n236#1:566,2\n236#1:571,8\n236#1:582,9\n236#1:594,8\n236#1:602,3\n241#1:605,8\n241#1:617,6\n241#1:623,6\n241#1:630,2\n241#1:635,8\n241#1:646,9\n241#1:658,8\n241#1:666,3\n246#1:669\n246#1:674,4\n246#1:678,6\n246#1:685,2\n246#1:690,8\n246#1:701,9\n246#1:713,8\n246#1:721,3\n252#1:724\n252#1:729,8\n252#1:737,6\n252#1:744,2\n252#1:749,8\n252#1:760,9\n252#1:772,8\n252#1:780,7\n252#1:787,9\n252#1:796,12\n252#1:811,8\n252#1:822,9\n252#1:834,8\n252#1:842,7\n260#1:849\n260#1:854,8\n263#1:864,6\n263#1:871,2\n263#1:876,8\n263#1:887,9\n263#1:899,8\n260#1:907,7\n270#1:914,5\n270#1:919\n270#1:924,8\n270#1:932,6\n270#1:939,2\n270#1:944,8\n270#1:955,9\n270#1:967,8\n270#1:975,7\n278#1:982,5\n278#1:987\n278#1:992,8\n278#1:1000,6\n278#1:1007,2\n278#1:1012,8\n278#1:1023,9\n278#1:1035,8\n278#1:1043,7\n288#1:1050\n288#1:1055\n288#1:1059,3\n288#1:1063\n288#1:1065,9\n288#1:1074,6\n288#1:1081,2\n288#1:1086,17\n288#1:1106,8\n288#1:1114,6\n288#1:1120,2\n288#1:1125,3\n288#1:1129\n288#1:1131,9\n288#1:1140,12\n288#1:1155,17\n288#1:1175,8\n288#1:1183,6\n295#1:1189,6\n295#1:1196,2\n295#1:1201,8\n295#1:1212,9\n295#1:1224,8\n296#1:1232\n296#1:1237\n296#1:1241,3\n296#1:1245\n296#1:1247,9\n296#1:1256,6\n296#1:1263,2\n296#1:1268,8\n296#1:1279,9\n296#1:1291,8\n296#1:1299,6\n295#1:1305,6\n295#1:1312,2\n295#1:1317,8\n295#1:1328,9\n295#1:1340,8\n296#1:1348,2\n296#1:1353,3\n296#1:1357\n296#1:1359,9\n296#1:1368,6\n296#1:1375,2\n296#1:1380,8\n296#1:1391,9\n296#1:1403,8\n296#1:1411,6\n304#1:1417\n304#1:1422\n304#1:1426,3\n304#1:1430,6\n305#1:1436,6\n305#1:1443,2\n305#1:1448,8\n305#1:1459,9\n305#1:1471,8\n304#1:1479,8\n304#1:1487,2\n304#1:1492,9\n305#1:1501,12\n305#1:1516,8\n305#1:1527,9\n305#1:1539,8\n304#1:1547,8\n314#1:1555\n314#1:1560\n314#1:1564,3\n314#1:1568,6\n315#1:1574,6\n315#1:1581,2\n315#1:1586,8\n315#1:1597,9\n315#1:1609,8\n314#1:1617,8\n314#1:1625,2\n314#1:1630,9\n315#1:1639,12\n315#1:1654,8\n315#1:1665,9\n315#1:1677,8\n314#1:1685,8\n91#1:492,4\n111#1:496,4\n149#1:508,4\n180#1:517,4\n203#1:526,4\n210#1:540,4\n223#1:544,4\n236#1:549,4\n241#1:613,4\n246#1:670,4\n252#1:725,4\n260#1:850,4\n270#1:920,4\n278#1:988,4\n288#1:1051,4\n296#1:1233,4\n304#1:1418,4\n314#1:1556,4\n329#1:1693,5\n337#1:1698,5\n371#1:1703,4\n375#1:1708,4\n141#1:500,8\n153#1:515\n154#1:516\n184#1:524\n288#1:1062\n288#1:1064\n288#1:1128\n288#1:1130\n296#1:1244\n296#1:1246\n296#1:1356\n296#1:1358\n304#1:1429\n314#1:1567\n489#1:1727\n150#1:512\n150#1:513,2\n181#1:521\n181#1:522,2\n236#1:579\n236#1:580,2\n241#1:643\n241#1:644,2\n246#1:698\n246#1:699,2\n252#1:757\n252#1:758,2\n252#1:819\n252#1:820,2\n263#1:884\n263#1:885,2\n270#1:952\n270#1:953,2\n278#1:1020\n278#1:1021,2\n288#1:1056\n288#1:1057,2\n288#1:1122\n288#1:1123,2\n295#1:1209\n295#1:1210,2\n296#1:1238\n296#1:1239,2\n296#1:1276\n296#1:1277,2\n295#1:1325\n295#1:1326,2\n296#1:1350\n296#1:1351,2\n296#1:1388\n296#1:1389,2\n304#1:1423\n304#1:1424,2\n305#1:1456\n305#1:1457,2\n304#1:1489\n304#1:1490,2\n305#1:1524\n305#1:1525,2\n314#1:1561\n314#1:1562,2\n315#1:1594\n315#1:1595,2\n314#1:1627\n314#1:1628,2\n315#1:1662\n315#1:1663,2\n469#1:1721\n469#1:1722,2\n236#1:565\n241#1:629\n246#1:684\n252#1:743\n261#1:862\n262#1:863\n263#1:870\n270#1:938\n278#1:1006\n288#1:1080\n295#1:1195\n296#1:1262\n295#1:1311\n296#1:1374\n305#1:1442\n315#1:1580\n408#1:1713\n415#1:1715\n455#1:1716\n462#1:1720\n236#1:568,3\n236#1:591,3\n241#1:632,3\n241#1:655,3\n246#1:687,3\n246#1:710,3\n252#1:746,3\n252#1:769,3\n252#1:808,3\n252#1:831,3\n263#1:873,3\n263#1:896,3\n270#1:941,3\n270#1:964,3\n278#1:1009,3\n278#1:1032,3\n288#1:1083,3\n288#1:1103,3\n288#1:1152,3\n288#1:1172,3\n295#1:1198,3\n295#1:1221,3\n296#1:1265,3\n296#1:1288,3\n295#1:1314,3\n295#1:1337,3\n296#1:1377,3\n296#1:1400,3\n305#1:1445,3\n305#1:1468,3\n305#1:1513,3\n305#1:1536,3\n315#1:1583,3\n315#1:1606,3\n315#1:1651,3\n315#1:1674,3\n461#1:1717,3\n461#1:1724,3\n374#1:1707\n408#1:1712\n415#1:1714\n*E\n"})
public final class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(p1.c<androidx.compose.ui.e.c> cVar, androidx.compose.ui.e.c cVar2, boolean z5) {
        p1.c<j0> cVarF = f(p(cVar2), z5);
        int size = cVarF.getSize() - 1;
        j0[] j0VarArr = cVarF.content;
        if (size < j0VarArr.length) {
            while (size >= 0) {
                cVar.d(j0VarArr[size].getNodes().getHead());
                size--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final e0 d(@NotNull androidx.compose.ui.e.c cVar) {
        if ((h1.a(2) & cVar.getKindSet()) != 0) {
            if (cVar instanceof e0) {
                return (e0) cVar;
            }
            if (cVar instanceof m) {
                androidx.compose.ui.e.c cVarN2 = ((m) cVar).getDelegate();
                while (cVarN2 != 0) {
                    if (cVarN2 instanceof e0) {
                        return (e0) cVarN2;
                    }
                    cVarN2 = (!(cVarN2 instanceof m) || (h1.a(2) & cVarN2.getKindSet()) == 0) ? cVarN2.getChild() : ((m) cVarN2).getDelegate();
                }
            }
        }
        return null;
    }

    public static final void e(@NotNull j jVar, long j6) {
        q(jVar).z(j6);
    }

    private static final p1.c<j0> f(j0 j0Var, boolean z5) {
        return z5 ? j0Var.H0() : j0Var.I0();
    }

    public static final boolean g(@NotNull j jVar, int i6) {
        return (jVar.getNode().getAggregateChildKindSet() & i6) != 0;
    }

    public static final boolean h(@NotNull j jVar) {
        return jVar.getNode() == jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e.c i(p1.c<androidx.compose.ui.e.c> cVar) {
        if (cVar == null || cVar.getSize() == 0) {
            return null;
        }
        return cVar.u(cVar.getSize() - 1);
    }

    public static final void j(@NotNull j jVar) {
        p(jVar).A1();
    }

    @NotNull
    public static final f1 k(@NotNull j jVar, int i6) {
        f1 coordinator = jVar.getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        if (coordinator.U2() != jVar || !i1.i(i6)) {
            return coordinator;
        }
        f1 f1VarV2 = coordinator.getWrapped();
        Intrinsics.checkNotNull(f1VarV2);
        return f1VarV2;
    }

    @NotNull
    public static final x3.d l(@NotNull j jVar) {
        return p(jVar).getDensity();
    }

    @NotNull
    public static final androidx.compose.ui.graphics.v0 m(@NotNull j jVar) {
        return q(jVar).getGraphicsContext();
    }

    @NotNull
    public static final x2.r n(@NotNull j jVar) {
        if (!jVar.getNode().getIsAttached()) {
            w2.a.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        x2.r rVarP = k(jVar, h1.a(2)).p();
        if (!rVarP.t()) {
            w2.a.b("LayoutCoordinates is not attached.");
        }
        return rVarP;
    }

    @NotNull
    public static final x3.t o(@NotNull j jVar) {
        return p(jVar).getLayoutDirection();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final j0 p(@NotNull j jVar) throws KotlinNothingValueException {
        f1 coordinator = jVar.getNode().getCoordinator();
        if (coordinator != null) {
            return coordinator.getLayoutNode();
        }
        w2.a.c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final r1 q(@NotNull j jVar) throws KotlinNothingValueException {
        r1 r1VarZ0 = p(jVar).getOwner();
        if (r1VarZ0 != null) {
            return r1VarZ0;
        }
        w2.a.c("This node does not have an owner.");
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final p002g3.q r(@NotNull j jVar) {
        return p(jVar);
    }
}
