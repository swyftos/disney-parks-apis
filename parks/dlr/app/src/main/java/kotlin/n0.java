package kotlin;

import a9.o;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.o0;
import androidx.core.app.TaskStackBuilder;
import androidx.view.e0;
import androidx.view.w1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.SerializersKt;
import n9.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t4.e;
import z8.h;
import z8.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 C2\u00020\u0001:\u0003yupB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ5\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00140\u00122\u0006\u0010\u0016\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0003¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\u00060)R\u00020\u00002\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0'H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\"2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\"2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\bH\u0017¢\u0006\u0004\b1\u0010\u000eJ!\u00102\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b2\u00103J)\u00104\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0017¢\u0006\u0004\b4\u0010\fJ)\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\bH\u0017¢\u0006\u0004\b8\u0010\u000eJ\u0019\u0010:\u001a\u00020\"2\b\b\u0001\u00109\u001a\u00020\u0006H\u0017¢\u0006\u0004\b:\u0010;J)\u0010=\u001a\u00020\"2\b\b\u0001\u00109\u001a\u00020\u00062\u000e\u0010<\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\b=\u0010>J'\u0010A\u001a\u00020\"2\u0006\u0010@\u001a\u00020?2\u000e\u0010<\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\bH\u0000¢\u0006\u0004\bC\u0010\u000eJ\u0019\u0010F\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010DH\u0017¢\u0006\u0004\bF\u0010GJ'\u0010I\u001a\u0004\u0018\u00010\u001c2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\bI\u0010JJ3\u0010L\u001a\u0004\u0018\u00010\u001c*\u00020\u001c2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\b2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\bL\u0010MJ)\u0010O\u001a\u00020\"2\b\b\u0001\u0010N\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bO\u0010>J3\u0010P\u001a\u00020\"2\b\b\u0001\u0010N\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bP\u0010QJ=\u0010R\u001a\u00020\"2\b\b\u0001\u0010N\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\bR\u0010SJ#\u0010V\u001a\u00020\"2\u0006\u0010U\u001a\u00020T2\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0000¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020\"2\u0006\u0010Y\u001a\u00020XH\u0017¢\u0006\u0004\bZ\u0010[J/\u0010\\\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\\\u0010]J9\u0010^\u001a\u00020\"\"\b\b\u0000\u00104*\u00020\u00012\u0006\u00105\u001a\u00028\u00002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b^\u0010_J\u000f\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bc\u0010dJ\u001f\u0010f\u001a\u00020\"2\u000e\u0010e\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\"2\u0006\u0010i\u001a\u00020hH\u0017¢\u0006\u0004\bj\u0010kJ\u0017\u0010n\u001a\u00020\"2\u0006\u0010m\u001a\u00020lH\u0017¢\u0006\u0004\bn\u0010oR\u0017\u0010\u0003\u001a\u00020\u00028G¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010}\u001a\u00020x8\u0000X\u0080\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R'\u0010\u008a\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0086\u0001\u0010f\u001a\u0005\b\u0087\u0001\u0010\u000e\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u0090\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010fR \u0010\u0094\u0001\u001a\u00030\u0082\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b.\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u00068BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R(\u0010@\u001a\u00020?2\u0006\u0010@\u001a\u00020?8W@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R#\u0010¡\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00010\u009c\u00018F¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R,\u0010¨\u0001\u001a\u00030¢\u00012\b\u0010£\u0001\u001a\u00030¢\u00018V@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010«\u0001\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010®\u0001\u001a\u0005\u0018\u00010\u009e\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u001a\u0010°\u0001\u001a\u0005\u0018\u00010\u009e\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010\u00ad\u0001¨\u0006±\u0001"}, d2 = {"Lu8/n0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "destinationId", "", "inclusive", "saveState", "W", "(IZZ)Z", "h0", "()Z", "i0", "", "deepLink", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "newTask", "C", "([I[Landroid/os/Bundle;Z)Z", "", "q", "([I)Ljava/lang/String;", "Lu8/k1;", "node", "Lu8/y1;", "navOptions", "Lu8/l2$a;", "navigatorExtras", "", "N", "(Lu8/k1;Landroid/os/Bundle;Lu8/y1;Lu8/l2$a;)V", "j0", "()V", "Lu8/l2;", "navigator", "Lu8/n0$b;", "l", "(Lu8/l2;)Lu8/n0$b;", "Lu8/n0$c;", "listener", "i", "(Lu8/n0$c;)V", "Y", "R", "S", "(IZ)Z", "T", "route", "U", "(Ljava/lang/String;ZZ)Z", "Q", "graphResId", "b0", "(I)V", "startDestinationArgs", "c0", "(ILandroid/os/Bundle;)V", "Lu8/o1;", "graph", "e0", "(Lu8/o1;Landroid/os/Bundle;)V", "j", "Landroid/content/Intent;", "intent", "B", "(Landroid/content/Intent;)Z", "matchingDest", "m", "(ILu8/k1;)Lu8/k1;", "searchChildren", "o", "(Lu8/k1;IZLu8/k1;)Lu8/k1;", "resId", "I", "J", "(ILandroid/os/Bundle;Lu8/y1;)V", "K", "(ILandroid/os/Bundle;Lu8/y1;Lu8/l2$a;)V", "Lu8/i1;", "request", "k0", "(Lu8/i1;Landroid/os/Bundle;)V", "Lu8/m1;", "directions", "O", "(Lu8/m1;)V", "M", "(Ljava/lang/String;Lu8/y1;Lu8/l2$a;)V", "L", "(Ljava/lang/Object;Lu8/y1;Lu8/l2$a;)V", "Lu8/h1;", "k", "()Lu8/h1;", "a0", "()Landroid/os/Bundle;", "navState", "Z", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/e0;", "owner", "f0", "(Landroidx/lifecycle/e0;)V", "Landroidx/lifecycle/w1;", "viewModelStore", "g0", "(Landroidx/lifecycle/w1;)V", "a", "Landroid/content/Context;", "r", "()Landroid/content/Context;", "Lz8/u;", "b", "Lz8/u;", "impl", "Lz8/h;", "c", "Lz8/h;", "w", "()Lz8/h;", "navContext", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "activity", "Lu8/x1;", "e", "Lu8/x1;", "inflater", "f", "getDeepLinkHandled$navigation_runtime_release", "setDeepLinkHandled$navigation_runtime_release", "(Z)V", "deepLinkHandled", "Landroidx/activity/o0;", "g", "Landroidx/activity/o0;", "onBackPressedCallback", "h", "enableOnBackPressedCallback", "Lkotlin/Lazy;", "x", "()Lu8/x1;", "navInflater", "u", "()I", "destinationCountOnBackStack", "v", "()Lu8/o1;", "d0", "(Lu8/o1;)V", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lu8/f0;", "A", "()Lkotlinx/coroutines/flow/StateFlow;", "visibleEntries", "Lu8/m2;", "value", "y", "()Lu8/m2;", "setNavigatorProvider", "(Lu8/m2;)V", "navigatorProvider", "t", "()Lu8/k1;", "currentDestination", "s", "()Lu8/f0;", "currentBackStackEntry", "z", "previousBackStackEntry", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavController.android.kt\nandroidx/navigation/NavController\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,1206:1\n233#1:1417\n245#1:1418\n238#1:1419\n183#2,2:1207\n2163#2,2:1420\n27#3:1209\n46#3:1210\n32#3,4:1211\n31#3,7:1221\n27#3:1234\n46#3:1235\n32#3,4:1236\n31#3,7:1246\n27#3:1260\n46#3:1261\n32#3,4:1262\n31#3,7:1272\n27#3:1285\n46#3:1286\n32#3,4:1287\n31#3,7:1297\n27#3:1306\n46#3:1307\n32#3,4:1308\n31#3,7:1318\n27#3:1327\n46#3:1328\n32#3,4:1329\n31#3,7:1339\n27#3:1348\n46#3:1349\n32#3,4:1350\n31#3,7:1360\n27#3:1369\n46#3:1370\n32#3,4:1371\n31#3,7:1381\n27#3:1393\n46#3:1394\n32#3,4:1395\n31#3,7:1405\n126#4:1215\n153#4,3:1216\n126#4:1240\n153#4,3:1241\n126#4:1266\n153#4,3:1267\n126#4:1291\n153#4,3:1292\n126#4:1312\n153#4,3:1313\n126#4:1333\n153#4,3:1334\n126#4:1354\n153#4,3:1355\n126#4:1375\n153#4,3:1376\n126#4:1399\n153#4,3:1400\n37#5,2:1219\n37#5,2:1244\n37#5,2:1270\n37#5,2:1295\n37#5,2:1316\n37#5,2:1337\n37#5,2:1358\n37#5,2:1379\n37#5,2:1403\n1#6:1228\n1#6:1230\n1#6:1253\n1#6:1255\n1#6:1279\n1#6:1304\n1#6:1325\n1#6:1346\n1#6:1367\n1#6:1388\n1#6:1412\n106#7:1229\n106#7:1254\n106#7:1280\n106#7:1282\n106#7:1283\n106#7:1284\n106#7:1305\n106#7:1326\n106#7:1347\n106#7:1368\n106#7:1389\n106#7:1391\n106#7:1392\n106#7:1413\n106#7:1415\n90#7:1416\n1872#8,3:1231\n1782#8,4:1256\n46#9:1281\n46#9:1390\n46#9:1414\n*S KotlinDebug\n*F\n+ 1 NavController.android.kt\nandroidx/navigation/NavController\n*L\n-1#1:1417\n-1#1:1418\n-1#1:1419\n71#1:1207,2\n658#1:1420,2\n359#1:1209\n359#1:1210\n359#1:1211,4\n359#1:1221,7\n384#1:1234\n384#1:1235\n384#1:1236,4\n384#1:1246,7\n524#1:1260\n524#1:1261\n524#1:1262,4\n524#1:1272,7\n563#1:1285\n563#1:1286\n563#1:1287,4\n563#1:1297,7\n609#1:1306\n609#1:1307\n609#1:1308,4\n609#1:1318,7\n617#1:1327\n617#1:1328\n617#1:1329,4\n617#1:1339,7\n860#1:1348\n860#1:1349\n860#1:1350,4\n860#1:1360,7\n865#1:1369\n865#1:1370\n865#1:1371,4\n865#1:1381,7\n1045#1:1393\n1045#1:1394\n1045#1:1395,4\n1045#1:1405,7\n359#1:1215\n359#1:1216,3\n384#1:1240\n384#1:1241,3\n524#1:1266\n524#1:1267,3\n563#1:1291\n563#1:1292,3\n609#1:1312\n609#1:1313,3\n617#1:1333\n617#1:1334,3\n860#1:1354\n860#1:1355,3\n865#1:1375\n865#1:1376,3\n1045#1:1399\n1045#1:1400,3\n359#1:1219,2\n384#1:1244,2\n524#1:1270,2\n563#1:1295,2\n609#1:1316,2\n617#1:1337,2\n860#1:1358,2\n865#1:1379,2\n1045#1:1403,2\n359#1:1228\n384#1:1253\n524#1:1279\n563#1:1304\n609#1:1325\n617#1:1346\n860#1:1367\n865#1:1388\n1045#1:1412\n359#1:1229\n384#1:1254\n524#1:1280\n527#1:1282\n544#1:1283\n560#1:1284\n563#1:1305\n609#1:1326\n617#1:1347\n860#1:1368\n865#1:1389\n867#1:1391\n956#1:1392\n1045#1:1413\n1047#1:1415\n1056#1:1416\n365#1:1231,3\n428#1:1256,4\n524#1:1281\n865#1:1390\n1045#1:1414\n*E\n"})
public class n0 {
    private static boolean k = true;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final u impl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final h navContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private Activity activity;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private x1 inflater;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean deepLinkHandled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final o0 onBackPressedCallback;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean enableOnBackPressedCallback;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Lazy navInflater;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0090\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lu8/n0$b;", "Lu8/n2;", "Lu8/l2;", "Lu8/k1;", "navigator", "<init>", "(Lu8/n0;Lu8/l2;)V", "Lu8/f0;", "backStackEntry", "", "l", "(Lu8/f0;)V", "q", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "b", "(Lu8/k1;Landroid/os/Bundle;)Lu8/f0;", "popUpTo", "", "saveState", "i", "(Lu8/f0;Z)V", "j", "entry", "f", "k", "g", "Lu8/l2;", "r", "()Lu8/l2;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public class b extends n2 {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        private final l2<? extends k1> navigator;
        final /* synthetic */ n0 h;

        public b(@NotNull n0 n0Var, l2<? extends k1> l2Var) {
            Intrinsics.checkNotNullParameter(l2Var, "navigator");
            this.h = n0Var;
            this.navigator = l2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit s(b bVar, f0 f0Var) {
            super.f(f0Var);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit t(b bVar, f0 f0Var, boolean z) {
            super.i(f0Var, z);
            return Unit.INSTANCE;
        }

        @Override // kotlin.n2
        @NotNull
        public f0 b(@NotNull k1 destination, @Nullable Bundle arguments) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return this.h.impl.r(destination, arguments);
        }

        @Override // kotlin.n2
        public void f(@NotNull final f0 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.h.impl.Z(this, entry, new Function0() { // from class: u8.o0
                public final Object invoke() {
                    return n0.b.s(this.a, entry);
                }
            });
        }

        @Override // kotlin.n2
        public void i(@NotNull final f0 popUpTo, final boolean saveState) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            this.h.impl.h0(this, popUpTo, saveState, new Function0() { // from class: u8.p0
                public final Object invoke() {
                    return n0.b.t(this.a, popUpTo, saveState);
                }
            });
        }

        @Override // kotlin.n2
        public void j(@NotNull f0 popUpTo, boolean saveState) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            super.j(popUpTo, saveState);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // kotlin.n2
        public void k(@NotNull f0 entry) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(entry, "entry");
            super.k(entry);
            this.h.impl.v0(entry);
        }

        @Override // kotlin.n2
        public void l(@NotNull f0 backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            this.h.impl.w0(this, backStackEntry);
        }

        public final void q(@NotNull f0 backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            super.l(backStackEntry);
        }

        @NotNull
        public final l2<? extends k1> r() {
            return this.navigator;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lu8/n0$c;", "", "Lu8/n0;", "controller", "Lu8/k1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "", "onDestinationChanged", "(Lu8/n0;Lu8/k1;Landroid/os/Bundle;)V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {
        void onDestinationChanged(@NotNull n0 controller, @NotNull k1 destination, @Nullable Bundle arguments);
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"u8/n0$d", "Landroidx/activity/o0;", "", "handleOnBackPressed", "()V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends o0 {
        d() {
            super(false);
        }

        public void handleOnBackPressed() {
            n0.this.R();
        }
    }

    public n0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.impl = new u(this, new Function0() { // from class: u8.h0
            public final Object invoke() {
                return n0.G(this.a);
            }
        });
        this.navContext = new h(context);
        for (Object obj : SequencesKt.generateSequence(context, new Function1() { // from class: u8.i0
            public final Object invoke(Object obj2) {
                return n0.h((Context) obj2);
            }
        })) {
            if (((Context) obj) instanceof Activity) {
                this.activity = (Activity) obj;
                this.onBackPressedCallback = new d();
                this.enableOnBackPressedCallback = true;
                this.impl.T().c(new u1(this.impl.T()));
                this.impl.T().c(new e(this.context));
                this.navInflater = LazyKt.lazy(new Function0() { // from class: u8.j0
                    public final Object invoke() {
                        return n0.H(this.a);
                    }
                });
            }
        }
        obj = null;
        this.activity = (Activity) obj;
        this.onBackPressedCallback = new d();
        this.enableOnBackPressedCallback = true;
        this.impl.T().c(new u1(this.impl.T()));
        this.impl.T().c(new e(this.context));
        this.navInflater = LazyKt.lazy(new Function0() { // from class: u8.j0
            public final Object invoke() {
                return n0.H(this.a);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean C(int[] deepLink, Bundle[] args, boolean newTask) throws NoWhenBranchMatchedException {
        k1 k1VarH;
        o1 o1Var;
        int i = 0;
        if (newTask) {
            if (!this.impl.H().isEmpty()) {
                o1 o1Var2 = this.impl.get_graph();
                Intrinsics.checkNotNull(o1Var2);
                X(this, o1Var2.o(), true, false, 4, null);
            }
            while (i < deepLink.length) {
                int i2 = deepLink[i];
                int i3 = i + 1;
                Bundle bundle = args[i];
                final k1 k1VarN = n(this, i2, null, 2, null);
                if (k1VarN == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + k1.INSTANCE.d(this.navContext, i2) + " cannot be found from the current destination " + t());
                }
                N(k1VarN, bundle, Function1.a(new Function1() { // from class: u8.k0
                    public final Object invoke(Object obj) {
                        return n0.D(k1VarN, this, (z1) obj);
                    }
                }), null);
                i = i3;
            }
            this.deepLinkHandled = true;
            return true;
        }
        o1 o1Var3 = this.impl.get_graph();
        int length = deepLink.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = deepLink[i4];
            Bundle bundle2 = args[i4];
            if (i4 == 0) {
                k1VarH = this.impl.get_graph();
            } else {
                Intrinsics.checkNotNull(o1Var3);
                k1VarH = o1Var3.H(i5);
            }
            if (k1VarH == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + k1.INSTANCE.d(this.navContext, i5) + " cannot be found in graph " + o1Var3);
            }
            if (i4 == deepLink.length - 1) {
                y1.a aVar = new y1.a();
                o1 o1Var4 = this.impl.get_graph();
                Intrinsics.checkNotNull(o1Var4);
                N(k1VarH, bundle2, y1.a.k(aVar, o1Var4.o(), true, false, 4, null).b(0).c(0).a(), null);
            } else if (k1VarH instanceof o1) {
                while (true) {
                    o1Var = (o1) k1VarH;
                    Intrinsics.checkNotNull(o1Var);
                    if (!(o1Var.H(o1Var.N()) instanceof o1)) {
                        break;
                    }
                    k1VarH = o1Var.H(o1Var.N());
                }
                o1Var3 = o1Var;
            }
        }
        this.deepLinkHandled = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(k1 k1Var, n0 n0Var, z1 z1Var) {
        Intrinsics.checkNotNullParameter(z1Var, "$this$navOptions");
        z1Var.a(new Function1() { // from class: u8.l0
            public final Object invoke(Object obj) {
                return n0.E((f) obj);
            }
        });
        if (k1Var instanceof o1) {
            for (k1 k1Var2 : k1.INSTANCE.e(k1Var)) {
                k1 k1VarT = n0Var.t();
                if (Intrinsics.areEqual(k1Var2, k1VarT != null ? k1VarT.getParent() : null)) {
                }
            }
            if (k) {
                z1Var.c(o1.INSTANCE.d(n0Var.v()).o(), new Function1() { // from class: u8.m0
                    public final Object invoke(Object obj) {
                        return n0.F((o2) obj);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$anim");
        fVar.e(0);
        fVar.f(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(o2 o2Var) {
        Intrinsics.checkNotNullParameter(o2Var, "$this$popUpTo");
        o2Var.d(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(n0 n0Var) {
        n0Var.j0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x1 H(n0 n0Var) {
        x1 x1Var = n0Var.inflater;
        return x1Var == null ? new x1(n0Var.context, n0Var.impl.T()) : x1Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void N(k1 node, Bundle args, y1 navOptions, l2.a navigatorExtras) throws NoWhenBranchMatchedException {
        this.impl.d0(node, args, navOptions, navigatorExtras);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void P(n0 n0Var, Object obj, y1 y1Var, l2.a aVar, int i, Object obj2) throws NoWhenBranchMatchedException {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i & 2) != 0) {
            y1Var = null;
        }
        if ((i & 4) != 0) {
            aVar = null;
        }
        n0Var.L(obj, y1Var, aVar);
    }

    public static /* synthetic */ boolean V(n0 n0Var, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return n0Var.U(str, z, z2);
    }

    private final boolean W(int destinationId, boolean inclusive, boolean saveState) {
        return this.impl.o0(destinationId, inclusive, saveState);
    }

    static /* synthetic */ boolean X(n0 n0Var, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return n0Var.W(i, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context h(Context context) {
        Intrinsics.checkNotNullParameter(context, "it");
        if (context instanceof ContextWrapper) {
            return ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private final boolean h0() {
        Pair[] pairArr;
        int i = 0;
        if (!this.deepLinkHandled) {
            return false;
        }
        Activity activity = this.activity;
        Intrinsics.checkNotNull(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        Intrinsics.checkNotNull(intArray);
        List mutableList = ArraysKt.toMutableList(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        if (mutableList.size() < 2) {
            return false;
        }
        int iIntValue = ((Number) CollectionsKt.removeLast(mutableList)).intValue();
        if (parcelableArrayList != null) {
        }
        k1 k1VarP = p(this, v(), iIntValue, false, null, 4, null);
        if (k1VarP instanceof o1) {
            iIntValue = o1.INSTANCE.d((o1) k1VarP).o();
        }
        k1 k1VarT = t();
        if (k1VarT == null || iIntValue != k1VarT.o()) {
            return false;
        }
        h1 h1VarK = k();
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleA2 = k.a(bundleA);
        Intrinsics.checkNotNull(intent);
        k.n(bundleA2, "android-support-nav:controller:deepLinkIntent", intent);
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            k.b(bundleA2, bundle);
        }
        h1VarK.i(bundleA);
        for (Object obj : mutableList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            h1VarK.e(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i) : null);
            i = i2;
        }
        h1VarK.f().startActivities();
        Activity activity2 = this.activity;
        if (activity2 == null) {
            return true;
        }
        activity2.finish();
        return true;
    }

    private final boolean i0() {
        Pair[] pairArr;
        Bundle bundleG;
        k1 k1VarT = t();
        Intrinsics.checkNotNull(k1VarT);
        int iO = k1VarT.o();
        for (o1 parent = k1VarT.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.N() != iO) {
                Map mapEmptyMap = MapsKt.emptyMap();
                if (mapEmptyMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                    for (Map.Entry entry : mapEmptyMap.entrySet()) {
                        arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                Bundle bundleA2 = k.a(bundleA);
                Activity activity = this.activity;
                if (activity != null) {
                    Intrinsics.checkNotNull(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.activity;
                        Intrinsics.checkNotNull(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.activity;
                            Intrinsics.checkNotNull(activity3);
                            Intent intent = activity3.getIntent();
                            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                            k.n(bundleA2, "android-support-nav:controller:deepLinkIntent", intent);
                            o1 o1VarQ = this.impl.Q();
                            Activity activity4 = this.activity;
                            Intrinsics.checkNotNull(activity4);
                            Intent intent2 = activity4.getIntent();
                            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                            k1.b bVarQ = o1VarQ.Q(q0.a(intent2), true, true, o1VarQ);
                            if ((bVarQ != null ? bVarQ.getMatchingArgs() : null) != null && (bundleG = bVarQ.getDestination().g(bVarQ.getMatchingArgs())) != null) {
                                k.b(bundleA2, bundleG);
                            }
                        }
                    }
                }
                h1.k(new h1(this), parent.o(), null, 2, null).i(bundleA).f().startActivities();
                Activity activity5 = this.activity;
                if (activity5 != null) {
                    activity5.finish();
                }
                return true;
            }
            iO = parent.o();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    private final void j0() {
        boolean z;
        o0 o0Var = this.onBackPressedCallback;
        if (this.enableOnBackPressedCallback) {
            z = u() > 1;
        }
        o0Var.setEnabled(z);
    }

    public static /* synthetic */ k1 n(n0 n0Var, int i, k1 k1Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestination");
        }
        if ((i2 & 2) != 0) {
            k1Var = null;
        }
        return n0Var.m(i, k1Var);
    }

    public static /* synthetic */ k1 p(n0 n0Var, k1 k1Var, int i, boolean z, k1 k1Var2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestinationComprehensive");
        }
        if ((i2 & 4) != 0) {
            k1Var2 = null;
        }
        return n0Var.o(k1Var, i, z, k1Var2);
    }

    private final String q(int[] deepLink) {
        return this.impl.F(deepLink);
    }

    private final int u() {
        ArrayDeque<f0> arrayDequeH = this.impl.H();
        int i = 0;
        if (arrayDequeH != null && arrayDequeH.isEmpty()) {
            return 0;
        }
        Iterator it = arrayDequeH.iterator();
        while (it.hasNext()) {
            if (!(((f0) it.next()).getDestination() instanceof o1) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @NotNull
    public final StateFlow<List<f0>> A() {
        return this.impl.R();
    }

    public boolean B(@Nullable Intent intent) {
        int[] intArray;
        Pair[] pairArr;
        o1 o1VarQ;
        k1.b bVarQ;
        Pair[] pairArr2;
        Bundle bundle;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        ArrayList arrayList = null;
        if (extras != null) {
            try {
                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            } catch (Exception unused) {
                intent.toString();
                intArray = null;
            }
        } else {
            intArray = null;
        }
        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList2 = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList2.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
        }
        Bundle bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        k.a(bundleA);
        Bundle bundle2 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle2 != null) {
            k.b(k.a(bundleA), bundle2);
        }
        if ((intArray == null || intArray.length == 0) && (bVarQ = (o1VarQ = this.impl.Q()).Q(q0.a(intent), true, true, o1VarQ)) != null) {
            k1 destination = bVarQ.getDestination();
            int[] iArrI = k1.i(destination, null, 1, null);
            Bundle bundleG = destination.g(bVarQ.getMatchingArgs());
            if (bundleG != null) {
                k.b(k.a(bundleA), bundleG);
            }
            intArray = iArrI;
        } else {
            arrayList = parcelableArrayList;
        }
        if (intArray == null || intArray.length == 0) {
            return false;
        }
        String strQ = q(intArray);
        if (strQ != null) {
            z8.b.INSTANCE.a("NavController", "Could not find destination " + strQ + " in the navigation graph, ignoring the deep link from " + intent);
            return false;
        }
        k.n(k.a(bundleA), "android-support-nav:controller:deepLinkIntent", intent);
        int length = intArray.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i = 0; i < length; i++) {
            Map mapEmptyMap2 = MapsKt.emptyMap();
            if (mapEmptyMap2.isEmpty()) {
                pairArr2 = new Pair[0];
            } else {
                ArrayList arrayList3 = new ArrayList(mapEmptyMap2.size());
                for (Map.Entry entry2 : mapEmptyMap2.entrySet()) {
                    arrayList3.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                }
                pairArr2 = (Pair[]) arrayList3.toArray(new Pair[0]);
            }
            Bundle bundleA2 = e.a((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
            Bundle bundleA3 = k.a(bundleA2);
            k.b(bundleA3, bundleA);
            if (arrayList != null && (bundle = (Bundle) arrayList.get(i)) != null) {
                k.b(bundleA3, bundle);
            }
            bundleArr[i] = bundleA2;
        }
        int flags = intent.getFlags();
        int i2 = 268435456 & flags;
        if (i2 == 0 || (flags & 32768) != 0) {
            return C(intArray, bundleArr, i2 != 0);
        }
        intent.addFlags(32768);
        TaskStackBuilder taskStackBuilderAddNextIntentWithParentStack = TaskStackBuilder.create(this.context).addNextIntentWithParentStack(intent);
        Intrinsics.checkNotNullExpressionValue(taskStackBuilderAddNextIntentWithParentStack, "addNextIntentWithParentStack(...)");
        taskStackBuilderAddNextIntentWithParentStack.startActivities();
        Activity activity = this.activity;
        if (activity != null) {
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void I(int resId, @Nullable Bundle args) throws NoWhenBranchMatchedException {
        J(resId, args, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void J(int resId, @Nullable Bundle args, @Nullable y1 navOptions) throws NoWhenBranchMatchedException {
        K(resId, args, navOptions, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[LOOP:0: B:30:0x00ba->B:32:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0156  */
    /* JADX WARN: Code duplicated, block: B:59:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:63:0x0186  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x0169, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0186, please report this as an issue */
    public void K(int resId, @Nullable Bundle args, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) throws NoWhenBranchMatchedException {
        int destinationId;
        Bundle bundleA;
        k1 k1VarN;
        k1.Companion companion;
        String strD;
        Map mapEmptyMap;
        ArrayList arrayList;
        Pair[] pairArr;
        Pair[] pairArr2;
        k1 destination = this.impl.H().isEmpty() ? this.impl.get_graph() : ((f0) this.impl.H().last()).getDestination();
        if (destination == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + '.');
        }
        x xVarJ = destination.j(resId);
        if (xVarJ != null) {
            if (navOptions == null) {
                navOptions = xVarJ.getNavOptions();
            }
            destinationId = xVarJ.getDestinationId();
            Bundle defaultArguments = xVarJ.getDefaultArguments();
            if (defaultArguments != null) {
                Map mapEmptyMap2 = MapsKt.emptyMap();
                if (mapEmptyMap2.isEmpty()) {
                    pairArr2 = new Pair[0];
                } else {
                    ArrayList arrayList2 = new ArrayList(mapEmptyMap2.size());
                    for (Map.Entry entry : mapEmptyMap2.entrySet()) {
                        arrayList2.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
                    }
                    pairArr2 = (Pair[]) arrayList2.toArray(new Pair[0]);
                }
                bundleA = e.a((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
                k.b(k.a(bundleA), defaultArguments);
            }
            if (args != null) {
                if (bundleA == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                    if (mapEmptyMap.isEmpty()) {
                        pairArr = new Pair[0];
                    } else {
                        arrayList = new ArrayList(mapEmptyMap.size());
                        for (Map.Entry entry2 : mapEmptyMap.entrySet()) {
                            arrayList.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                        }
                        pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                    }
                    bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                    k.a(bundleA);
                }
                k.b(k.a(bundleA), args);
            }
            if (destinationId != 0 && navOptions != null && (navOptions.getPopUpToId() != -1 || navOptions.getPopUpToRoute() != null || navOptions.g() != null)) {
                if (navOptions.getPopUpToRoute() != null) {
                    String popUpToRoute = navOptions.getPopUpToRoute();
                    Intrinsics.checkNotNull(popUpToRoute);
                    V(this, popUpToRoute, navOptions.getPopUpToInclusive(), false, 4, null);
                    return;
                } else if (navOptions.g() != null) {
                    KClass<?> kClassG = navOptions.g();
                    Intrinsics.checkNotNull(kClassG);
                    S(o.j(SerializersKt.serializer(kClassG)), navOptions.getPopUpToInclusive());
                    return;
                } else {
                    if (navOptions.getPopUpToId() != -1) {
                        S(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive());
                        return;
                    }
                    return;
                }
            }
            if (destinationId != 0) {
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            }
            k1VarN = n(this, destinationId, null, 2, null);
            if (k1VarN == null) {
                N(k1VarN, bundleA, navOptions, navigatorExtras);
                return;
            }
            companion = k1.INSTANCE;
            strD = companion.d(this.navContext, destinationId);
            if (xVarJ == null) {
                throw new IllegalArgumentException("Navigation action/destination " + strD + " cannot be found from the current destination " + destination);
            }
            throw new IllegalArgumentException(("Navigation destination " + strD + " referenced from action " + companion.d(this.navContext, resId) + " cannot be found from the current destination " + destination).toString());
        }
        destinationId = resId;
        bundleA = null;
        if (args != null) {
            if (bundleA == null) {
                mapEmptyMap = MapsKt.emptyMap();
                if (mapEmptyMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    arrayList = new ArrayList(mapEmptyMap.size());
                    while (r5.hasNext()) {
                        arrayList.add(TuplesKt.to((String) entry2.getKey(), entry2.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                bundleA = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                k.a(bundleA);
            }
            k.b(k.a(bundleA), args);
        }
        if (destinationId != 0) {
        }
        if (destinationId != 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        k1VarN = n(this, destinationId, null, 2, null);
        if (k1VarN == null) {
            N(k1VarN, bundleA, navOptions, navigatorExtras);
            return;
        }
        companion = k1.INSTANCE;
        strD = companion.d(this.navContext, destinationId);
        if (xVarJ == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strD + " cannot be found from the current destination " + destination);
        }
        throw new IllegalArgumentException(("Navigation destination " + strD + " referenced from action " + companion.d(this.navContext, resId) + " cannot be found from the current destination " + destination).toString());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmOverloads
    public final <T> void L(@NotNull T route, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(route, "route");
        this.impl.b0(route, navOptions, navigatorExtras);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmOverloads
    public final void M(@NotNull String route, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(route, "route");
        this.impl.c0(route, navOptions, navigatorExtras);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void O(@NotNull m1 directions) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(directions, "directions");
        J(directions.getActionId(), directions.getArguments(), null);
    }

    public boolean Q() {
        Intent intent;
        if (u() != 1) {
            return R();
        }
        Activity activity = this.activity;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        return (extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null ? h0() : i0();
    }

    public boolean R() {
        return this.impl.i0();
    }

    public boolean S(int destinationId, boolean inclusive) {
        return this.impl.j0(destinationId, inclusive);
    }

    public boolean T(int destinationId, boolean inclusive, boolean saveState) {
        return this.impl.k0(destinationId, inclusive, saveState);
    }

    @JvmOverloads
    public final boolean U(@NotNull String route, boolean inclusive, boolean saveState) {
        Intrinsics.checkNotNullParameter(route, "route");
        return this.impl.l0(route, inclusive, saveState);
    }

    public void Y(@NotNull c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.impl.x0(listener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public void Z(@Nullable Bundle navState) throws KotlinNothingValueException {
        if (navState != null) {
            navState.setClassLoader(this.context.getClassLoader());
        }
        this.impl.y0(navState);
        if (navState != null) {
            Boolean boolG = n9.c.g(n9.c.a(navState), "android-support-nav:controller:deepLinkHandled");
            this.deepLinkHandled = boolG != null ? boolG.booleanValue() : false;
        }
    }

    @Nullable
    public Bundle a0() {
        Pair[] pairArr;
        Bundle bundleB0 = this.impl.B0();
        if (this.deepLinkHandled) {
            if (bundleB0 == null) {
                Map mapEmptyMap = MapsKt.emptyMap();
                if (mapEmptyMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                    for (Map.Entry entry : mapEmptyMap.entrySet()) {
                        arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                bundleB0 = e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                k.a(bundleB0);
            }
            k.c(k.a(bundleB0), "android-support-nav:controller:deepLinkHandled", this.deepLinkHandled);
        }
        return bundleB0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void b0(int graphResId) throws NoWhenBranchMatchedException {
        this.impl.D0(x().b(graphResId), null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void c0(int graphResId, @Nullable Bundle startDestinationArgs) throws NoWhenBranchMatchedException {
        this.impl.D0(x().b(graphResId), startDestinationArgs);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void d0(@NotNull o1 o1Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(o1Var, "graph");
        this.impl.C0(o1Var);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void e0(@NotNull o1 graph, @Nullable Bundle startDestinationArgs) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(graph, "graph");
        this.impl.D0(graph, startDestinationArgs);
    }

    public void f0(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.impl.E0(owner);
    }

    public void g0(@NotNull w1 viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        this.impl.F0(viewModelStore);
    }

    public void i(@NotNull c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.impl.o(listener);
    }

    public final boolean j() {
        Activity activity;
        if (this.deepLinkHandled || (activity = this.activity) == null) {
            return false;
        }
        Intrinsics.checkNotNull(activity);
        return B(activity.getIntent());
    }

    @NotNull
    public h1 k() {
        return new h1(this);
    }

    public final void k0(@NotNull i1 request, @NotNull Bundle args) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(args, "args");
        Intent intent = new Intent();
        intent.setDataAndType(request.getUri(), request.getMimeType());
        intent.setAction(request.getCom.disney.wdpro.analytics.f.KEY_TRACK_ACTION java.lang.String());
        k.n(k.a(args), "android-support-nav:controller:deepLinkIntent", intent);
    }

    @NotNull
    public final b l(@NotNull l2<? extends k1> navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        return new b(this, navigator);
    }

    @Nullable
    public final k1 m(int destinationId, @Nullable k1 matchingDest) {
        return this.impl.B(destinationId, matchingDest);
    }

    @Nullable
    public final k1 o(@NotNull k1 k1Var, int i, boolean z, @Nullable k1 k1Var2) {
        Intrinsics.checkNotNullParameter(k1Var, "<this>");
        return this.impl.D(k1Var, i, z, k1Var2);
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public f0 s() {
        return this.impl.J();
    }

    @Nullable
    public k1 t() {
        return this.impl.K();
    }

    @NotNull
    public o1 v() {
        return this.impl.L();
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final h getNavContext() {
        return this.navContext;
    }

    @NotNull
    public x1 x() {
        return (x1) this.navInflater.getValue();
    }

    @NotNull
    public m2 y() {
        return this.impl.get_navigatorProvider();
    }

    @Nullable
    public f0 z() {
        return this.impl.P();
    }
}
