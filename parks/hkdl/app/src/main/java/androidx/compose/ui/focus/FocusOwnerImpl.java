package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.collection.n0;
import androidx.collection.q0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.y1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.d1;
import w2.h1;
import w2.j0;
import w2.r1;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J/\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b*\u0010+J7\u0010/\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010,\u001a\u0004\u0018\u00010\u001a2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0-H\u0016¢\u0006\u0004\b/\u00100J%\u00103\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u00102\u001a\b\u0012\u0004\u0012\u00020\b01H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b5\u0010\u0017J%\u00108\u001a\u00020\b2\u0006\u00107\u001a\u0002062\f\u00102\u001a\b\u0012\u0004\u0012\u00020\b01H\u0016¢\u0006\u0004\b8\u00109J%\u0010;\u001a\u00020\b2\u0006\u00107\u001a\u00020:2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\b01H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020 2\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020 2\u0006\u0010=\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020 H\u0016¢\u0006\u0004\bC\u0010\"J\u0011\u0010D\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010GR\"\u0010L\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\u000f\"\u0004\bK\u0010?R\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010NR\u001a\u0010U\u001a\u00020P8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010WR \u0010]\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010[\u001a\u0004\bH\u0010\\R.\u0010a\u001a\u0004\u0018\u00010\r2\b\u0010^\u001a\u0004\u0018\u00010\r8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010I\u001a\u0004\bQ\u0010\u000f\"\u0004\b`\u0010?R*\u0010e\u001a\u00020\b2\u0006\u0010^\u001a\u00020\b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010b\u001a\u0004\b_\u0010c\"\u0004\bd\u0010&R\u0014\u0010i\u001a\u00020f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006j"}, d2 = {"Landroidx/compose/ui/focus/FocusOwnerImpl;", "Ld2/l;", "Ld2/t;", "platformFocusOwner", "Lw2/r1;", "owner", "<init>", "(Ld2/t;Lw2/r1;)V", "", "forced", "refreshFocusEvents", "x", "(ZZ)Z", "Landroidx/compose/ui/focus/FocusTargetNode;", "y", "()Landroidx/compose/ui/focus/FocusTargetNode;", "Lw2/j;", "Landroidx/compose/ui/Modifier$c;", "A", "(Lw2/j;)Landroidx/compose/ui/Modifier$c;", "Lo2/b;", "keyEvent", "D", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/focus/d;", "focusDirection", "Le2/g;", "previouslyFocusedRect", "a", "(Landroidx/compose/ui/focus/d;Le2/g;)Z", "C", "(ILe2/g;)Z", "", "v", "()V", "b", "force", "w", "(Z)V", "clearOwnerFocus", "i", "(ZZZI)Z", "o", "(I)Z", "focusedRect", "Lkotlin/Function1;", "onFound", "r", "(ILe2/g;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "Lkotlin/Function0;", "onFocusedItem", "q", "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", "d", "Ls2/b;", "event", "m", "(Ls2/b;Lkotlin/jvm/functions/Function0;)Z", "Ln2/c;", "u", "(Ln2/c;Lkotlin/jvm/functions/Function0;)Z", "node", "p", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Ld2/e;", "j", "(Ld2/e;)V", "f", "t", "()Le2/g;", "Ld2/t;", "Lw2/r1;", "c", "Landroidx/compose/ui/focus/FocusTargetNode;", "z", "setRootFocusNode$ui_release", "rootFocusNode", "Ld2/g;", "Ld2/g;", "focusInvalidationManager", "Landroidx/compose/ui/Modifier;", "e", "Landroidx/compose/ui/Modifier;", "g", "()Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/collection/n0;", "Landroidx/collection/n0;", "keysCurrentlyDown", "Landroidx/collection/q0;", "Ld2/h;", "Landroidx/collection/q0;", "()Landroidx/collection/q0;", "listeners", "value", "h", "k", "activeFocusTargetNode", "Z", "()Z", "B", "isFocusCaptured", "Ld2/q;", "s", "()Ld2/q;", "rootState", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusOwnerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusOwnerImpl.kt\nandroidx/compose/ui/focus/FocusOwnerImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 ObjectList.kt\nandroidx/collection/ObjectList\n+ 11 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,503:1\n420#1:579\n421#1:599\n423#1:645\n409#1:719\n410#1:794\n411#1:800\n412#1,2:847\n414#1:895\n415#1:901\n420#1:903\n421#1:923\n423#1:969\n409#1:971\n410#1:1046\n411#1:1052\n412#1,2:1099\n414#1:1147\n415#1:1153\n420#1:1155\n421#1:1175\n423#1:1221\n409#1:1223\n410#1:1298\n411#1:1304\n412#1,2:1351\n414#1:1399\n415#1:1405\n420#1:1407\n421#1:1427\n423#1:1473\n409#1:1475\n410#1:1550\n411#1:1556\n412#1,2:1603\n414#1:1651\n415#1:1657\n118#2:504\n130#2:578\n130#2:646\n130#2:718\n142#2:902\n142#2:970\n134#2:1154\n134#2:1222\n159#2:1406\n159#2:1474\n118#2:1902\n130#2:1903\n118#2:1923\n248#3,5:505\n91#3:510\n92#3,8:515\n450#3,6:523\n460#3,2:530\n462#3,8:535\n470#3,9:546\n479#3,8:558\n101#3,7:566\n252#3:580\n91#3:581\n92#3,8:586\n450#3,5:594\n455#3:600\n460#3,2:602\n462#3,8:607\n470#3,9:618\n479#3,8:630\n101#3,7:638\n278#3:647\n248#3,5:648\n91#3:653\n92#3,8:658\n450#3,5:666\n279#3:671\n455#3:672\n460#3,2:674\n462#3,8:679\n470#3,9:690\n479#3,8:702\n101#3,7:710\n281#3:717\n269#3,2:720\n248#3,5:722\n91#3:727\n92#3,8:732\n450#3,5:740\n271#3,3:745\n455#3:748\n460#3,2:750\n462#3,8:755\n470#3,9:766\n479#3,8:778\n101#3,7:786\n274#3:793\n450#3,12:801\n462#3,8:816\n470#3,9:827\n479#3,8:839\n450#3,12:849\n462#3,8:864\n470#3,9:875\n479#3,8:887\n252#3:904\n91#3:905\n92#3,8:910\n450#3,5:918\n455#3:924\n460#3,2:926\n462#3,8:931\n470#3,9:942\n479#3,8:954\n101#3,7:962\n269#3,2:972\n248#3,5:974\n91#3:979\n92#3,8:984\n450#3,5:992\n271#3,3:997\n455#3:1000\n460#3,2:1002\n462#3,8:1007\n470#3,9:1018\n479#3,8:1030\n101#3,7:1038\n274#3:1045\n450#3,12:1053\n462#3,8:1068\n470#3,9:1079\n479#3,8:1091\n450#3,12:1101\n462#3,8:1116\n470#3,9:1127\n479#3,8:1139\n252#3:1156\n91#3:1157\n92#3,8:1162\n450#3,5:1170\n455#3:1176\n460#3,2:1178\n462#3,8:1183\n470#3,9:1194\n479#3,8:1206\n101#3,7:1214\n269#3,2:1224\n248#3,5:1226\n91#3:1231\n92#3,8:1236\n450#3,5:1244\n271#3,3:1249\n455#3:1252\n460#3,2:1254\n462#3,8:1259\n470#3,9:1270\n479#3,8:1282\n101#3,7:1290\n274#3:1297\n450#3,12:1305\n462#3,8:1320\n470#3,9:1331\n479#3,8:1343\n450#3,12:1353\n462#3,8:1368\n470#3,9:1379\n479#3,8:1391\n252#3:1408\n91#3:1409\n92#3,8:1414\n450#3,5:1422\n455#3:1428\n460#3,2:1430\n462#3,8:1435\n470#3,9:1446\n479#3,8:1458\n101#3,7:1466\n269#3,2:1476\n248#3,5:1478\n91#3:1483\n92#3,8:1488\n450#3,5:1496\n271#3,3:1501\n455#3:1504\n460#3,2:1506\n462#3,8:1511\n470#3,9:1522\n479#3,8:1534\n101#3,7:1542\n274#3:1549\n450#3,12:1557\n462#3,8:1572\n470#3,9:1583\n479#3,8:1595\n450#3,12:1605\n462#3,8:1620\n470#3,9:1631\n479#3,8:1643\n269#3,2:1658\n248#3,5:1660\n91#3:1665\n92#3,8:1670\n450#3,5:1678\n271#3,3:1683\n455#3:1686\n460#3,2:1688\n462#3,8:1693\n470#3,9:1704\n479#3,8:1716\n101#3,7:1724\n274#3:1731\n450#3,6:1737\n460#3,2:1744\n462#3,8:1749\n470#3,9:1760\n479#3,8:1772\n450#3,6:1780\n460#3,2:1787\n462#3,8:1792\n470#3,9:1803\n479#3,8:1815\n252#3:1828\n91#3:1829\n92#3,8:1834\n450#3,6:1842\n460#3,2:1849\n462#3,8:1854\n470#3,9:1865\n479#3,8:1877\n101#3,7:1885\n203#3,8:1905\n211#3,6:1917\n218#3,3:1925\n57#4,4:511\n57#4,4:582\n57#4,4:654\n57#4,4:728\n57#4,4:906\n57#4,4:980\n57#4,4:1158\n57#4,4:1232\n57#4,4:1410\n57#4,4:1484\n57#4,4:1666\n57#4,4:1830\n103#4,4:1898\n57#4,4:1913\n247#5:529\n247#5:601\n247#5:673\n247#5:749\n247#5:925\n247#5:1001\n247#5:1177\n247#5:1253\n247#5:1429\n247#5:1505\n247#5:1687\n247#5:1743\n247#5:1786\n247#5:1848\n247#5:1924\n240#6,3:532\n243#6,3:555\n240#6,3:604\n243#6,3:627\n240#6,3:676\n243#6,3:699\n240#6,3:752\n243#6,3:775\n240#6,3:813\n243#6,3:836\n240#6,3:861\n243#6,3:884\n240#6,3:928\n243#6,3:951\n240#6,3:1004\n243#6,3:1027\n240#6,3:1065\n243#6,3:1088\n240#6,3:1113\n243#6,3:1136\n240#6,3:1180\n243#6,3:1203\n240#6,3:1256\n243#6,3:1279\n240#6,3:1317\n243#6,3:1340\n240#6,3:1365\n243#6,3:1388\n240#6,3:1432\n243#6,3:1455\n240#6,3:1508\n243#6,3:1531\n240#6,3:1569\n243#6,3:1592\n240#6,3:1617\n243#6,3:1640\n240#6,3:1690\n243#6,3:1713\n240#6,3:1746\n243#6,3:1769\n240#6,3:1789\n243#6,3:1812\n240#6,3:1851\n243#6,3:1874\n1107#7:543\n1085#7,2:544\n1107#7:615\n1085#7,2:616\n1107#7:687\n1085#7,2:688\n1107#7:763\n1085#7,2:764\n1107#7:824\n1085#7,2:825\n1107#7:872\n1085#7,2:873\n1107#7:939\n1085#7,2:940\n1107#7:1015\n1085#7,2:1016\n1107#7:1076\n1085#7,2:1077\n1107#7:1124\n1085#7,2:1125\n1107#7:1191\n1085#7,2:1192\n1107#7:1267\n1085#7,2:1268\n1107#7:1328\n1085#7,2:1329\n1107#7:1376\n1085#7,2:1377\n1107#7:1443\n1085#7,2:1444\n1107#7:1519\n1085#7,2:1520\n1107#7:1580\n1085#7,2:1581\n1107#7:1628\n1085#7,2:1629\n1107#7:1701\n1085#7,2:1702\n1107#7:1757\n1085#7,2:1758\n1107#7:1800\n1085#7,2:1801\n1107#7:1862\n1085#7,2:1863\n27#8,5:573\n53#9,5:795\n35#9,5:896\n53#9,5:1047\n35#9,5:1148\n53#9,5:1299\n35#9,5:1400\n53#9,5:1551\n35#9,5:1652\n53#9,5:1732\n35#9,5:1823\n287#10,6:1892\n54#11:1904\n1#12:1928\n*S KotlinDebug\n*F\n+ 1 FocusOwnerImpl.kt\nandroidx/compose/ui/focus/FocusOwnerImpl\n*L\n303#1:579\n303#1:599\n303#1:645\n306#1:719\n306#1:794\n306#1:800\n306#1:847,2\n306#1:895\n306#1:901\n329#1:903\n329#1:923\n329#1:969\n331#1:971\n331#1:1046\n331#1:1052\n331#1:1099,2\n331#1:1147\n331#1:1153\n354#1:1155\n354#1:1175\n354#1:1221\n356#1:1223\n356#1:1298\n356#1:1304\n356#1:1351,2\n356#1:1399\n356#1:1405\n380#1:1407\n380#1:1427\n380#1:1473\n381#1:1475\n381#1:1550\n381#1:1556\n381#1:1603,2\n381#1:1651\n381#1:1657\n201#1:504\n303#1:578\n304#1:646\n307#1:718\n329#1:902\n332#1:970\n354#1:1154\n357#1:1222\n380#1:1406\n382#1:1474\n460#1:1902\n460#1:1903\n461#1:1923\n201#1:505,5\n201#1:510\n201#1:515,8\n201#1:523,6\n201#1:530,2\n201#1:535,8\n201#1:546,9\n201#1:558,8\n201#1:566,7\n303#1:580\n303#1:581\n303#1:586,8\n303#1:594,5\n303#1:600\n303#1:602,2\n303#1:607,8\n303#1:618,9\n303#1:630,8\n303#1:638,7\n304#1:647\n304#1:648,5\n304#1:653\n304#1:658,8\n304#1:666,5\n304#1:671\n304#1:672\n304#1:674,2\n304#1:679,8\n304#1:690,9\n304#1:702,8\n304#1:710,7\n304#1:717\n306#1:720,2\n306#1:722,5\n306#1:727\n306#1:732,8\n306#1:740,5\n306#1:745,3\n306#1:748\n306#1:750,2\n306#1:755,8\n306#1:766,9\n306#1:778,8\n306#1:786,7\n306#1:793\n306#1:801,12\n306#1:816,8\n306#1:827,9\n306#1:839,8\n306#1:849,12\n306#1:864,8\n306#1:875,9\n306#1:887,8\n329#1:904\n329#1:905\n329#1:910,8\n329#1:918,5\n329#1:924\n329#1:926,2\n329#1:931,8\n329#1:942,9\n329#1:954,8\n329#1:962,7\n331#1:972,2\n331#1:974,5\n331#1:979\n331#1:984,8\n331#1:992,5\n331#1:997,3\n331#1:1000\n331#1:1002,2\n331#1:1007,8\n331#1:1018,9\n331#1:1030,8\n331#1:1038,7\n331#1:1045\n331#1:1053,12\n331#1:1068,8\n331#1:1079,9\n331#1:1091,8\n331#1:1101,12\n331#1:1116,8\n331#1:1127,9\n331#1:1139,8\n354#1:1156\n354#1:1157\n354#1:1162,8\n354#1:1170,5\n354#1:1176\n354#1:1178,2\n354#1:1183,8\n354#1:1194,9\n354#1:1206,8\n354#1:1214,7\n356#1:1224,2\n356#1:1226,5\n356#1:1231\n356#1:1236,8\n356#1:1244,5\n356#1:1249,3\n356#1:1252\n356#1:1254,2\n356#1:1259,8\n356#1:1270,9\n356#1:1282,8\n356#1:1290,7\n356#1:1297\n356#1:1305,12\n356#1:1320,8\n356#1:1331,9\n356#1:1343,8\n356#1:1353,12\n356#1:1368,8\n356#1:1379,9\n356#1:1391,8\n380#1:1408\n380#1:1409\n380#1:1414,8\n380#1:1422,5\n380#1:1428\n380#1:1430,2\n380#1:1435,8\n380#1:1446,9\n380#1:1458,8\n380#1:1466,7\n381#1:1476,2\n381#1:1478,5\n381#1:1483\n381#1:1488,8\n381#1:1496,5\n381#1:1501,3\n381#1:1504\n381#1:1506,2\n381#1:1511,8\n381#1:1522,9\n381#1:1534,8\n381#1:1542,7\n381#1:1549\n381#1:1557,12\n381#1:1572,8\n381#1:1583,9\n381#1:1595,8\n381#1:1605,12\n381#1:1620,8\n381#1:1631,9\n381#1:1643,8\n409#1:1658,2\n409#1:1660,5\n409#1:1665\n409#1:1670,8\n409#1:1678,5\n409#1:1683,3\n409#1:1686\n409#1:1688,2\n409#1:1693,8\n409#1:1704,9\n409#1:1716,8\n409#1:1724,7\n409#1:1731\n411#1:1737,6\n411#1:1744,2\n411#1:1749,8\n411#1:1760,9\n411#1:1772,8\n413#1:1780,6\n413#1:1787,2\n413#1:1792,8\n413#1:1803,9\n413#1:1815,8\n420#1:1828\n420#1:1829\n420#1:1834,8\n420#1:1842,6\n420#1:1849,2\n420#1:1854,8\n420#1:1865,9\n420#1:1877,8\n420#1:1885,7\n460#1:1905,8\n460#1:1917,6\n460#1:1925,3\n201#1:511,4\n303#1:582,4\n304#1:654,4\n306#1:728,4\n329#1:906,4\n331#1:980,4\n354#1:1158,4\n356#1:1232,4\n380#1:1410,4\n381#1:1484,4\n409#1:1666,4\n420#1:1830,4\n452#1:1898,4\n460#1:1913,4\n201#1:529\n303#1:601\n304#1:673\n306#1:749\n329#1:925\n331#1:1001\n354#1:1177\n356#1:1253\n380#1:1429\n381#1:1505\n409#1:1687\n411#1:1743\n413#1:1786\n420#1:1848\n461#1:1924\n201#1:532,3\n201#1:555,3\n303#1:604,3\n303#1:627,3\n304#1:676,3\n304#1:699,3\n306#1:752,3\n306#1:775,3\n306#1:813,3\n306#1:836,3\n306#1:861,3\n306#1:884,3\n329#1:928,3\n329#1:951,3\n331#1:1004,3\n331#1:1027,3\n331#1:1065,3\n331#1:1088,3\n331#1:1113,3\n331#1:1136,3\n354#1:1180,3\n354#1:1203,3\n356#1:1256,3\n356#1:1279,3\n356#1:1317,3\n356#1:1340,3\n356#1:1365,3\n356#1:1388,3\n380#1:1432,3\n380#1:1455,3\n381#1:1508,3\n381#1:1531,3\n381#1:1569,3\n381#1:1592,3\n381#1:1617,3\n381#1:1640,3\n409#1:1690,3\n409#1:1713,3\n411#1:1746,3\n411#1:1769,3\n413#1:1789,3\n413#1:1812,3\n420#1:1851,3\n420#1:1874,3\n201#1:543\n201#1:544,2\n303#1:615\n303#1:616,2\n304#1:687\n304#1:688,2\n306#1:763\n306#1:764,2\n306#1:824\n306#1:825,2\n306#1:872\n306#1:873,2\n329#1:939\n329#1:940,2\n331#1:1015\n331#1:1016,2\n331#1:1076\n331#1:1077,2\n331#1:1124\n331#1:1125,2\n354#1:1191\n354#1:1192,2\n356#1:1267\n356#1:1268,2\n356#1:1328\n356#1:1329,2\n356#1:1376\n356#1:1377,2\n380#1:1443\n380#1:1444,2\n381#1:1519\n381#1:1520,2\n381#1:1580\n381#1:1581,2\n381#1:1628\n381#1:1629,2\n409#1:1701\n409#1:1702,2\n411#1:1757\n411#1:1758,2\n413#1:1800\n413#1:1801,2\n420#1:1862\n420#1:1863,2\n292#1:573,5\n306#1:795,5\n306#1:896,5\n331#1:1047,5\n331#1:1148,5\n356#1:1299,5\n356#1:1400,5\n381#1:1551,5\n381#1:1652,5\n410#1:1732,5\n414#1:1823,5\n446#1:1892,6\n460#1:1904\n*E\n"})
public final class FocusOwnerImpl implements d2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d2.t platformFocusOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final r1 owner;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final d2.g focusInvalidationManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private n0 keysCurrentlyDown;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private FocusTargetNode activeFocusTargetNode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isFocusCaptured;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FocusTargetNode rootFocusNode = new FocusTargetNode(s.INSTANCE.b(), null, null, 6, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Modifier modifier = new z0<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return this.f4920e.getRootFocusNode().hashCode();
        }

        @Override // w2.z0
        public void m(y1 y1Var) {
            y1Var.d("RootFocusTarget");
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public FocusTargetNode getNode() {
            return this.f4920e.getRootFocusNode();
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void o(FocusTargetNode node) {
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final q0<d2.h> listeners = new q0<>(1);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4913a;

        static {
            int[] iArr = new int[d2.b.values().length];
            try {
                iArr[d2.b.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d2.b.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d2.b.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d2.b.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4913a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f4914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FocusOwnerImpl f4915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<FocusTargetNode, Boolean> f4916c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(FocusTargetNode focusTargetNode, FocusOwnerImpl focusOwnerImpl, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.f4914a = focusTargetNode;
            this.f4915b = focusOwnerImpl;
            this.f4916c = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            boolean zBooleanValue;
            if (Intrinsics.areEqual(focusTargetNode, this.f4914a)) {
                zBooleanValue = false;
            } else {
                if (Intrinsics.areEqual(focusTargetNode, this.f4915b.getRootFocusNode())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = ((Boolean) this.f4916c.invoke(focusTargetNode)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Boolean> f4917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4918b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.ObjectRef<Boolean> objectRef, int i6) {
            super(1);
            this.f4917a = objectRef;
            this.f4918b = i6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            this.f4917a.element = Boolean.valueOf(focusTargetNode.R0(this.f4918b));
            return (Boolean) this.f4917a.element;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4919a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i6) {
            super(1);
            this.f4919a = i6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            return Boolean.valueOf(focusTargetNode.R0(this.f4919a));
        }
    }

    public FocusOwnerImpl(d2.t tVar, r1 r1Var) {
        this.platformFocusOwner = tVar;
        this.owner = r1Var;
        this.focusInvalidationManager = new d2.g(this, r1Var);
    }

    private final Modifier.c A(w2.j jVar) {
        int iA = h1.a(1024) | h1.a(8192);
        if (!jVar.getNode().getIsAttached()) {
            t2.a.b("visitLocalDescendants called on an unattached node");
        }
        Modifier.c node = jVar.getNode();
        Modifier.c cVar = null;
        if ((node.getAggregateChildKindSet() & iA) != 0) {
            for (Modifier.c child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iA) != 0) {
                    if ((h1.a(1024) & child.getKindSet()) != 0) {
                        return cVar;
                    }
                    cVar = child;
                }
            }
        }
        return cVar;
    }

    private final boolean D(KeyEvent keyEvent) {
        long jA = o2.d.a(keyEvent);
        int iB = o2.d.b(keyEvent);
        o2.c.Companion companion = o2.c.INSTANCE;
        if (o2.c.e(iB, companion.a())) {
            n0 n0Var = this.keysCurrentlyDown;
            if (n0Var == null) {
                n0Var = new n0(3);
                this.keysCurrentlyDown = n0Var;
            }
            n0Var.l(jA);
        } else if (o2.c.e(iB, companion.b())) {
            n0 n0Var2 = this.keysCurrentlyDown;
            if (n0Var2 == null || !n0Var2.a(jA)) {
                return false;
            }
            n0 n0Var3 = this.keysCurrentlyDown;
            if (n0Var3 != null) {
                n0Var3.m(jA);
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final boolean x(boolean forced, boolean refreshFocusEvents) throws KotlinNothingValueException {
        d1 nodes;
        if (getActiveFocusTargetNode() == null) {
            return true;
        }
        if (getIsFocusCaptured() && !forced) {
            return false;
        }
        FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
        k(null);
        if (refreshFocusEvents && activeFocusTargetNode != null) {
            activeFocusTargetNode.Q2(getIsFocusCaptured() ? d2.r.Captured : d2.r.Active, d2.r.Inactive);
            int iA = h1.a(1024);
            if (!activeFocusTargetNode.getNode().getIsAttached()) {
                t2.a.b("visitAncestors called on an unattached node");
            }
            Modifier.c parent = activeFocusTargetNode.getNode().getParent();
            j0 j0VarP = w2.k.p(activeFocusTargetNode);
            while (j0VarP != null) {
                if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA) != 0) {
                            Modifier.c cVarI = parent;
                            m1.c cVar = null;
                            while (cVarI != null) {
                                if (cVarI instanceof FocusTargetNode) {
                                    ((FocusTargetNode) cVarI).Q2(d2.r.ActiveParent, d2.r.Inactive);
                                } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                                    int i6 = 0;
                                    for (Modifier.c delegate = ((w2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i6++;
                                            if (i6 == 1) {
                                                cVarI = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new m1.c(new Modifier.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar.c(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar.c(delegate);
                                            }
                                        }
                                    }
                                    if (i6 == 1) {
                                    }
                                }
                                cVarI = w2.k.i(cVar);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                j0VarP = j0VarP.A0();
                parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
            }
        }
        return true;
    }

    private final FocusTargetNode y() {
        return r.b(this.rootFocusNode);
    }

    public void B(boolean z6) {
        if (!((z6 && getActiveFocusTargetNode() == null) ? false : true)) {
            t2.a.a("Cannot capture focus when the active focus target node is unset");
        }
        this.isFocusCaptured = z6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public boolean C(int focusDirection, e2.g previouslyFocusedRect) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        Boolean boolR = r(focusDirection, previouslyFocusedRect, new d(focusDirection));
        if (boolR != null) {
            return boolR.booleanValue();
        }
        return false;
    }

    @Override // d2.l
    public boolean a(androidx.compose.ui.focus.d focusDirection, e2.g previouslyFocusedRect) {
        return this.platformFocusOwner.a(focusDirection, previouslyFocusedRect);
    }

    @Override // d2.l
    public void b() {
        this.platformFocusOwner.b();
    }

    @Override // d2.l
    public q0<d2.h> c() {
        return this.listeners;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // d2.l
    public boolean d(android.view.KeyEvent r14) throws kotlin.KotlinNothingValueException {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.d(android.view.KeyEvent):boolean");
    }

    @Override // d2.l
    /* JADX INFO: renamed from: e, reason: from getter */
    public FocusTargetNode getActiveFocusTargetNode() {
        return this.activeFocusTargetNode;
    }

    @Override // d2.l
    public void f() {
        this.focusInvalidationManager.e();
    }

    @Override // d2.l
    /* JADX INFO: renamed from: g, reason: from getter */
    public Modifier getModifier() {
        return this.modifier;
    }

    @Override // d2.l
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getIsFocusCaptured() {
        return this.isFocusCaptured;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // d2.l
    public boolean i(boolean force, boolean refreshFocusEvents, boolean clearOwnerFocus, int focusDirection) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        boolean zX;
        if (force) {
            zX = x(force, refreshFocusEvents);
        } else {
            int i6 = a.f4913a[q.e(this.rootFocusNode, focusDirection).ordinal()];
            if (i6 == 1 || i6 == 2 || i6 == 3) {
                zX = false;
            } else {
                if (i6 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                zX = x(force, refreshFocusEvents);
            }
        }
        if (zX && clearOwnerFocus) {
            b();
        }
        return zX;
    }

    @Override // d2.l
    public void j(d2.e node) {
        this.focusInvalidationManager.g(node);
    }

    @Override // d2.l
    public void k(FocusTargetNode focusTargetNode) {
        FocusTargetNode focusTargetNode2 = this.activeFocusTargetNode;
        this.activeFocusTargetNode = focusTargetNode;
        if (focusTargetNode == null || focusTargetNode2 != focusTargetNode) {
            B(false);
        }
        if (y1.h.isSemanticAutofillEnabled) {
            q0<d2.h> q0VarC = c();
            Object[] objArr = q0VarC.content;
            int i6 = q0VarC._size;
            for (int i7 = 0; i7 < i6; i7++) {
                ((d2.h) objArr[i7]).a(focusTargetNode2, focusTargetNode);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v4, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r15v5, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // d2.l
    public boolean m(s2.RotaryScrollEvent r14, kotlin.jvm.functions.Function0<java.lang.Boolean> r15) throws kotlin.KotlinNothingValueException {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.m(s2.b, kotlin.jvm.functions.Function0):boolean");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // d2.i
    public boolean o(int focusDirection) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        if (y1.h.isViewFocusFixEnabled && this.platformFocusOwner.u(focusDirection)) {
            return true;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Boolean.FALSE;
        FocusTargetNode activeFocusTargetNode = getActiveFocusTargetNode();
        Boolean boolR = r(focusDirection, this.platformFocusOwner.getEmbeddedViewFocusRect(), new c(objectRef, focusDirection));
        if (Intrinsics.areEqual(boolR, Boolean.TRUE) && activeFocusTargetNode != getActiveFocusTargetNode()) {
            return true;
        }
        if (boolR != null && objectRef.element != null) {
            if (boolR.booleanValue() && ((Boolean) objectRef.element).booleanValue()) {
                return true;
            }
            if (h.a(focusDirection)) {
                return i(false, true, false, focusDirection) && C(focusDirection, null);
            }
            if (!y1.h.isViewFocusFixEnabled && this.platformFocusOwner.u(focusDirection)) {
                return true;
            }
        }
        return false;
    }

    @Override // d2.l
    public void p(FocusTargetNode node) {
        this.focusInvalidationManager.f(node);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0183 A[Catch: all -> 0x038e, TryCatch #0 {all -> 0x038e, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0035, B:112:0x018b, B:114:0x0199, B:115:0x019c, B:117:0x01ab, B:120:0x01bc, B:124:0x01c7, B:127:0x01cd, B:128:0x01d2, B:148:0x0214, B:129:0x01d6, B:131:0x01dd, B:133:0x01e1, B:135:0x01eb, B:137:0x01f2, B:139:0x01f6, B:141:0x01fc, B:143:0x0205, B:144:0x0209, B:145:0x020c, B:149:0x0219, B:150:0x021e, B:152:0x0224, B:154:0x022a, B:157:0x0235, B:159:0x023d, B:166:0x0254, B:167:0x0256, B:168:0x0266, B:170:0x026a, B:172:0x026e, B:199:0x02cd, B:176:0x027a, B:178:0x0283, B:180:0x0289, B:182:0x0292, B:184:0x0299, B:186:0x029d, B:187:0x02a2, B:189:0x02a8, B:190:0x02af, B:192:0x02b7, B:193:0x02bc, B:195:0x02c2, B:196:0x02c5, B:200:0x02d8, B:204:0x02e8, B:205:0x02f8, B:207:0x02fc, B:209:0x0300, B:236:0x035f, B:213:0x030c, B:215:0x0315, B:217:0x031b, B:219:0x0324, B:221:0x032b, B:223:0x032f, B:224:0x0334, B:226:0x033a, B:227:0x0341, B:229:0x0349, B:230:0x034e, B:232:0x0354, B:233:0x0357, B:238:0x036c, B:240:0x0373, B:245:0x0386, B:246:0x0388, B:18:0x003d, B:20:0x004b, B:21:0x004e, B:23:0x0058, B:26:0x0069, B:30:0x0074, B:61:0x00d6, B:63:0x00da, B:33:0x007a, B:35:0x0081, B:37:0x0085, B:39:0x008f, B:41:0x0096, B:43:0x009a, B:45:0x00a0, B:47:0x00a9, B:48:0x00ad, B:49:0x00b0, B:52:0x00b8, B:53:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00ce, B:64:0x00e0, B:66:0x00f0, B:67:0x00f3, B:69:0x0101, B:72:0x0112, B:76:0x011d, B:107:0x017f, B:109:0x0183, B:79:0x0123, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:87:0x013f, B:89:0x0143, B:91:0x0149, B:93:0x0152, B:94:0x0156, B:95:0x0159, B:98:0x0161, B:99:0x0166, B:100:0x016b, B:102:0x0171, B:104:0x0177), top: B:252:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0188  */
    /* JADX WARN: Code duplicated, block: B:331:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0 A[Catch: all -> 0x038e, TryCatch #0 {all -> 0x038e, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0035, B:112:0x018b, B:114:0x0199, B:115:0x019c, B:117:0x01ab, B:120:0x01bc, B:124:0x01c7, B:127:0x01cd, B:128:0x01d2, B:148:0x0214, B:129:0x01d6, B:131:0x01dd, B:133:0x01e1, B:135:0x01eb, B:137:0x01f2, B:139:0x01f6, B:141:0x01fc, B:143:0x0205, B:144:0x0209, B:145:0x020c, B:149:0x0219, B:150:0x021e, B:152:0x0224, B:154:0x022a, B:157:0x0235, B:159:0x023d, B:166:0x0254, B:167:0x0256, B:168:0x0266, B:170:0x026a, B:172:0x026e, B:199:0x02cd, B:176:0x027a, B:178:0x0283, B:180:0x0289, B:182:0x0292, B:184:0x0299, B:186:0x029d, B:187:0x02a2, B:189:0x02a8, B:190:0x02af, B:192:0x02b7, B:193:0x02bc, B:195:0x02c2, B:196:0x02c5, B:200:0x02d8, B:204:0x02e8, B:205:0x02f8, B:207:0x02fc, B:209:0x0300, B:236:0x035f, B:213:0x030c, B:215:0x0315, B:217:0x031b, B:219:0x0324, B:221:0x032b, B:223:0x032f, B:224:0x0334, B:226:0x033a, B:227:0x0341, B:229:0x0349, B:230:0x034e, B:232:0x0354, B:233:0x0357, B:238:0x036c, B:240:0x0373, B:245:0x0386, B:246:0x0388, B:18:0x003d, B:20:0x004b, B:21:0x004e, B:23:0x0058, B:26:0x0069, B:30:0x0074, B:61:0x00d6, B:63:0x00da, B:33:0x007a, B:35:0x0081, B:37:0x0085, B:39:0x008f, B:41:0x0096, B:43:0x009a, B:45:0x00a0, B:47:0x00a9, B:48:0x00ad, B:49:0x00b0, B:52:0x00b8, B:53:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00ce, B:64:0x00e0, B:66:0x00f0, B:67:0x00f3, B:69:0x0101, B:72:0x0112, B:76:0x011d, B:107:0x017f, B:109:0x0183, B:79:0x0123, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:87:0x013f, B:89:0x0143, B:91:0x0149, B:93:0x0152, B:94:0x0156, B:95:0x0159, B:98:0x0161, B:99:0x0166, B:100:0x016b, B:102:0x0171, B:104:0x0177), top: B:252:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f0 A[Catch: all -> 0x038e, TryCatch #0 {all -> 0x038e, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0035, B:112:0x018b, B:114:0x0199, B:115:0x019c, B:117:0x01ab, B:120:0x01bc, B:124:0x01c7, B:127:0x01cd, B:128:0x01d2, B:148:0x0214, B:129:0x01d6, B:131:0x01dd, B:133:0x01e1, B:135:0x01eb, B:137:0x01f2, B:139:0x01f6, B:141:0x01fc, B:143:0x0205, B:144:0x0209, B:145:0x020c, B:149:0x0219, B:150:0x021e, B:152:0x0224, B:154:0x022a, B:157:0x0235, B:159:0x023d, B:166:0x0254, B:167:0x0256, B:168:0x0266, B:170:0x026a, B:172:0x026e, B:199:0x02cd, B:176:0x027a, B:178:0x0283, B:180:0x0289, B:182:0x0292, B:184:0x0299, B:186:0x029d, B:187:0x02a2, B:189:0x02a8, B:190:0x02af, B:192:0x02b7, B:193:0x02bc, B:195:0x02c2, B:196:0x02c5, B:200:0x02d8, B:204:0x02e8, B:205:0x02f8, B:207:0x02fc, B:209:0x0300, B:236:0x035f, B:213:0x030c, B:215:0x0315, B:217:0x031b, B:219:0x0324, B:221:0x032b, B:223:0x032f, B:224:0x0334, B:226:0x033a, B:227:0x0341, B:229:0x0349, B:230:0x034e, B:232:0x0354, B:233:0x0357, B:238:0x036c, B:240:0x0373, B:245:0x0386, B:246:0x0388, B:18:0x003d, B:20:0x004b, B:21:0x004e, B:23:0x0058, B:26:0x0069, B:30:0x0074, B:61:0x00d6, B:63:0x00da, B:33:0x007a, B:35:0x0081, B:37:0x0085, B:39:0x008f, B:41:0x0096, B:43:0x009a, B:45:0x00a0, B:47:0x00a9, B:48:0x00ad, B:49:0x00b0, B:52:0x00b8, B:53:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00ce, B:64:0x00e0, B:66:0x00f0, B:67:0x00f3, B:69:0x0101, B:72:0x0112, B:76:0x011d, B:107:0x017f, B:109:0x0183, B:79:0x0123, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:87:0x013f, B:89:0x0143, B:91:0x0149, B:93:0x0152, B:94:0x0156, B:95:0x0159, B:98:0x0161, B:99:0x0166, B:100:0x016b, B:102:0x0171, B:104:0x0177), top: B:252:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0101 A[Catch: all -> 0x038e, TryCatch #0 {all -> 0x038e, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0035, B:112:0x018b, B:114:0x0199, B:115:0x019c, B:117:0x01ab, B:120:0x01bc, B:124:0x01c7, B:127:0x01cd, B:128:0x01d2, B:148:0x0214, B:129:0x01d6, B:131:0x01dd, B:133:0x01e1, B:135:0x01eb, B:137:0x01f2, B:139:0x01f6, B:141:0x01fc, B:143:0x0205, B:144:0x0209, B:145:0x020c, B:149:0x0219, B:150:0x021e, B:152:0x0224, B:154:0x022a, B:157:0x0235, B:159:0x023d, B:166:0x0254, B:167:0x0256, B:168:0x0266, B:170:0x026a, B:172:0x026e, B:199:0x02cd, B:176:0x027a, B:178:0x0283, B:180:0x0289, B:182:0x0292, B:184:0x0299, B:186:0x029d, B:187:0x02a2, B:189:0x02a8, B:190:0x02af, B:192:0x02b7, B:193:0x02bc, B:195:0x02c2, B:196:0x02c5, B:200:0x02d8, B:204:0x02e8, B:205:0x02f8, B:207:0x02fc, B:209:0x0300, B:236:0x035f, B:213:0x030c, B:215:0x0315, B:217:0x031b, B:219:0x0324, B:221:0x032b, B:223:0x032f, B:224:0x0334, B:226:0x033a, B:227:0x0341, B:229:0x0349, B:230:0x034e, B:232:0x0354, B:233:0x0357, B:238:0x036c, B:240:0x0373, B:245:0x0386, B:246:0x0388, B:18:0x003d, B:20:0x004b, B:21:0x004e, B:23:0x0058, B:26:0x0069, B:30:0x0074, B:61:0x00d6, B:63:0x00da, B:33:0x007a, B:35:0x0081, B:37:0x0085, B:39:0x008f, B:41:0x0096, B:43:0x009a, B:45:0x00a0, B:47:0x00a9, B:48:0x00ad, B:49:0x00b0, B:52:0x00b8, B:53:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00ce, B:64:0x00e0, B:66:0x00f0, B:67:0x00f3, B:69:0x0101, B:72:0x0112, B:76:0x011d, B:107:0x017f, B:109:0x0183, B:79:0x0123, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:87:0x013f, B:89:0x0143, B:91:0x0149, B:93:0x0152, B:94:0x0156, B:95:0x0159, B:98:0x0161, B:99:0x0166, B:100:0x016b, B:102:0x0171, B:104:0x0177), top: B:252:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0110 A[ADDED_TO_REGION, LOOP:15: B:71:0x0110->B:99:0x0166, LOOP_START, PHI: r9
  0x0110: PHI (r9v11 androidx.compose.ui.Modifier$c) = (r9v4 androidx.compose.ui.Modifier$c), (r9v12 androidx.compose.ui.Modifier$c) binds: [B:70:0x010e, B:99:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0112 A[Catch: all -> 0x038e, TryCatch #0 {all -> 0x038e, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0035, B:112:0x018b, B:114:0x0199, B:115:0x019c, B:117:0x01ab, B:120:0x01bc, B:124:0x01c7, B:127:0x01cd, B:128:0x01d2, B:148:0x0214, B:129:0x01d6, B:131:0x01dd, B:133:0x01e1, B:135:0x01eb, B:137:0x01f2, B:139:0x01f6, B:141:0x01fc, B:143:0x0205, B:144:0x0209, B:145:0x020c, B:149:0x0219, B:150:0x021e, B:152:0x0224, B:154:0x022a, B:157:0x0235, B:159:0x023d, B:166:0x0254, B:167:0x0256, B:168:0x0266, B:170:0x026a, B:172:0x026e, B:199:0x02cd, B:176:0x027a, B:178:0x0283, B:180:0x0289, B:182:0x0292, B:184:0x0299, B:186:0x029d, B:187:0x02a2, B:189:0x02a8, B:190:0x02af, B:192:0x02b7, B:193:0x02bc, B:195:0x02c2, B:196:0x02c5, B:200:0x02d8, B:204:0x02e8, B:205:0x02f8, B:207:0x02fc, B:209:0x0300, B:236:0x035f, B:213:0x030c, B:215:0x0315, B:217:0x031b, B:219:0x0324, B:221:0x032b, B:223:0x032f, B:224:0x0334, B:226:0x033a, B:227:0x0341, B:229:0x0349, B:230:0x034e, B:232:0x0354, B:233:0x0357, B:238:0x036c, B:240:0x0373, B:245:0x0386, B:246:0x0388, B:18:0x003d, B:20:0x004b, B:21:0x004e, B:23:0x0058, B:26:0x0069, B:30:0x0074, B:61:0x00d6, B:63:0x00da, B:33:0x007a, B:35:0x0081, B:37:0x0085, B:39:0x008f, B:41:0x0096, B:43:0x009a, B:45:0x00a0, B:47:0x00a9, B:48:0x00ad, B:49:0x00b0, B:52:0x00b8, B:53:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00ce, B:64:0x00e0, B:66:0x00f0, B:67:0x00f3, B:69:0x0101, B:72:0x0112, B:76:0x011d, B:107:0x017f, B:109:0x0183, B:79:0x0123, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:87:0x013f, B:89:0x0143, B:91:0x0149, B:93:0x0152, B:94:0x0156, B:95:0x0159, B:98:0x0161, B:99:0x0166, B:100:0x016b, B:102:0x0171, B:104:0x0177), top: B:252:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0119  */
    /* JADX WARN: Code duplicated, block: B:76:0x011d A[Catch: all -> 0x038e, TryCatch #0 {all -> 0x038e, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0035, B:112:0x018b, B:114:0x0199, B:115:0x019c, B:117:0x01ab, B:120:0x01bc, B:124:0x01c7, B:127:0x01cd, B:128:0x01d2, B:148:0x0214, B:129:0x01d6, B:131:0x01dd, B:133:0x01e1, B:135:0x01eb, B:137:0x01f2, B:139:0x01f6, B:141:0x01fc, B:143:0x0205, B:144:0x0209, B:145:0x020c, B:149:0x0219, B:150:0x021e, B:152:0x0224, B:154:0x022a, B:157:0x0235, B:159:0x023d, B:166:0x0254, B:167:0x0256, B:168:0x0266, B:170:0x026a, B:172:0x026e, B:199:0x02cd, B:176:0x027a, B:178:0x0283, B:180:0x0289, B:182:0x0292, B:184:0x0299, B:186:0x029d, B:187:0x02a2, B:189:0x02a8, B:190:0x02af, B:192:0x02b7, B:193:0x02bc, B:195:0x02c2, B:196:0x02c5, B:200:0x02d8, B:204:0x02e8, B:205:0x02f8, B:207:0x02fc, B:209:0x0300, B:236:0x035f, B:213:0x030c, B:215:0x0315, B:217:0x031b, B:219:0x0324, B:221:0x032b, B:223:0x032f, B:224:0x0334, B:226:0x033a, B:227:0x0341, B:229:0x0349, B:230:0x034e, B:232:0x0354, B:233:0x0357, B:238:0x036c, B:240:0x0373, B:245:0x0386, B:246:0x0388, B:18:0x003d, B:20:0x004b, B:21:0x004e, B:23:0x0058, B:26:0x0069, B:30:0x0074, B:61:0x00d6, B:63:0x00da, B:33:0x007a, B:35:0x0081, B:37:0x0085, B:39:0x008f, B:41:0x0096, B:43:0x009a, B:45:0x00a0, B:47:0x00a9, B:48:0x00ad, B:49:0x00b0, B:52:0x00b8, B:53:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00ce, B:64:0x00e0, B:66:0x00f0, B:67:0x00f3, B:69:0x0101, B:72:0x0112, B:76:0x011d, B:107:0x017f, B:109:0x0183, B:79:0x0123, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:87:0x013f, B:89:0x0143, B:91:0x0149, B:93:0x0152, B:94:0x0156, B:95:0x0159, B:98:0x0161, B:99:0x0166, B:100:0x016b, B:102:0x0171, B:104:0x0177), top: B:252:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0123 A[Catch: all -> 0x038e, TryCatch #0 {all -> 0x038e, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0035, B:112:0x018b, B:114:0x0199, B:115:0x019c, B:117:0x01ab, B:120:0x01bc, B:124:0x01c7, B:127:0x01cd, B:128:0x01d2, B:148:0x0214, B:129:0x01d6, B:131:0x01dd, B:133:0x01e1, B:135:0x01eb, B:137:0x01f2, B:139:0x01f6, B:141:0x01fc, B:143:0x0205, B:144:0x0209, B:145:0x020c, B:149:0x0219, B:150:0x021e, B:152:0x0224, B:154:0x022a, B:157:0x0235, B:159:0x023d, B:166:0x0254, B:167:0x0256, B:168:0x0266, B:170:0x026a, B:172:0x026e, B:199:0x02cd, B:176:0x027a, B:178:0x0283, B:180:0x0289, B:182:0x0292, B:184:0x0299, B:186:0x029d, B:187:0x02a2, B:189:0x02a8, B:190:0x02af, B:192:0x02b7, B:193:0x02bc, B:195:0x02c2, B:196:0x02c5, B:200:0x02d8, B:204:0x02e8, B:205:0x02f8, B:207:0x02fc, B:209:0x0300, B:236:0x035f, B:213:0x030c, B:215:0x0315, B:217:0x031b, B:219:0x0324, B:221:0x032b, B:223:0x032f, B:224:0x0334, B:226:0x033a, B:227:0x0341, B:229:0x0349, B:230:0x034e, B:232:0x0354, B:233:0x0357, B:238:0x036c, B:240:0x0373, B:245:0x0386, B:246:0x0388, B:18:0x003d, B:20:0x004b, B:21:0x004e, B:23:0x0058, B:26:0x0069, B:30:0x0074, B:61:0x00d6, B:63:0x00da, B:33:0x007a, B:35:0x0081, B:37:0x0085, B:39:0x008f, B:41:0x0096, B:43:0x009a, B:45:0x00a0, B:47:0x00a9, B:48:0x00ad, B:49:0x00b0, B:52:0x00b8, B:53:0x00bd, B:54:0x00c2, B:56:0x00c8, B:58:0x00ce, B:64:0x00e0, B:66:0x00f0, B:67:0x00f3, B:69:0x0101, B:72:0x0112, B:76:0x011d, B:107:0x017f, B:109:0x0183, B:79:0x0123, B:81:0x012a, B:83:0x012e, B:85:0x0138, B:87:0x013f, B:89:0x0143, B:91:0x0149, B:93:0x0152, B:94:0x0156, B:95:0x0159, B:98:0x0161, B:99:0x0166, B:100:0x016b, B:102:0x0171, B:104:0x0177), top: B:252:0x0009 }] */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // d2.l
    public boolean q(android.view.KeyEvent r17, kotlin.jvm.functions.Function0<java.lang.Boolean> r18) {
        /*
            Method dump skipped, instruction units count: 915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.q(android.view.KeyEvent, kotlin.jvm.functions.Function0):boolean");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // d2.l
    public Boolean r(int focusDirection, e2.g focusedRect, Function1<? super FocusTargetNode, Boolean> onFound) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        FocusTargetNode focusTargetNodeY = y();
        if (focusTargetNodeY != null) {
            k kVarA = r.a(focusTargetNodeY, focusDirection, this.owner.getLayoutDirection());
            k.Companion companion = k.INSTANCE;
            if (Intrinsics.areEqual(kVarA, companion.a())) {
                return null;
            }
            if (Intrinsics.areEqual(kVarA, companion.c())) {
                FocusTargetNode focusTargetNodeY2 = y();
                if (focusTargetNodeY2 != null) {
                    return (Boolean) onFound.invoke(focusTargetNodeY2);
                }
                return null;
            }
            if (!Intrinsics.areEqual(kVarA, companion.b())) {
                return Boolean.valueOf(kVarA.d(onFound));
            }
        } else {
            focusTargetNodeY = null;
        }
        return r.e(this.rootFocusNode, focusDirection, this.owner.getLayoutDirection(), focusedRect, new b(focusTargetNodeY, this, onFound));
    }

    @Override // d2.l
    public d2.q s() {
        return this.rootFocusNode.W0();
    }

    @Override // d2.l
    public e2.g t() {
        FocusTargetNode focusTargetNodeY = y();
        if (focusTargetNodeY != null) {
            return r.d(focusTargetNodeY);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r15v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v4, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r15v5, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [androidx.compose.ui.Modifier$c] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    @Override // d2.l
    public boolean u(n2.c r14, kotlin.jvm.functions.Function0<java.lang.Boolean> r15) throws kotlin.KotlinNothingValueException {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.u(n2.c, kotlin.jvm.functions.Function0):boolean");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // d2.l
    public void v() throws NoWhenBranchMatchedException, KotlinNothingValueException {
        q.b(this.rootFocusNode, true, true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // d2.i
    public void w(boolean force) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        i(force, true, true, androidx.compose.ui.focus.d.INSTANCE.c());
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final FocusTargetNode getRootFocusNode() {
        return this.rootFocusNode;
    }
}
