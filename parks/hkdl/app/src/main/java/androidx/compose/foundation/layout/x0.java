package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001an\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001ad\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a]\u0010&\u001a\u00020%2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'\u001aY\u00104\u001a\u000203*\u00020(2\u0006\u0010*\u001a\u00020)2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00102\u001a\u0002012\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0017H\u0000¢\u0006\u0004\b4\u00105\u001a%\u00108\u001a\u0004\u0018\u00010,*\b\u0012\u0004\u0012\u00020,0+2\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109\u001a#\u0010=\u001a\u00020\b*\u00020\u001d2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\bH\u0000¢\u0006\u0004\b=\u0010>\u001a#\u0010@\u001a\u00020\b*\u00020\u001d2\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020\bH\u0000¢\u0006\u0004\b@\u0010>\u001a9\u0010D\u001a\u00020%*\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u00102\u001a\u00020A2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010B\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0004\bD\u0010E\u001aQ\u0010L\u001a\u000203*\u00020(2\u0006\u00102\u001a\u0002012\u0006\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001f2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002030H2\u0006\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020\u001fH\u0000¢\u0006\u0004\bL\u0010M\"\u001a\u0010S\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u001a\u0010V\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010R¨\u0006W"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/i$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/i$m;", "verticalArrangement", "Ly1/e$c;", "itemVerticalAlignment", "", "maxItemsInEachRow", "maxLines", "Landroidx/compose/foundation/layout/i1;", "overflow", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/j1;", "", "Lkotlin/ExtensionFunctionType;", "content", "f", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/i$e;Landroidx/compose/foundation/layout/i$m;Ly1/e$c;IILandroidx/compose/foundation/layout/i1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/i$e;Landroidx/compose/foundation/layout/i$m;Ly1/e$c;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/b1;", "overflowState", "Lu2/i0;", "t", "(Landroidx/compose/foundation/layout/i$e;Landroidx/compose/foundation/layout/i$m;Ly1/e$c;IILandroidx/compose/foundation/layout/b1;Landroidx/compose/runtime/Composer;I)Lu2/i0;", "", "Lu2/n;", "children", "", "mainAxisSizes", "crossAxisSizes", "mainAxisAvailable", "mainAxisSpacing", "crossAxisSpacing", "Landroidx/collection/o;", "o", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/b1;)J", "Landroidx/compose/ui/layout/m;", "Landroidx/compose/foundation/layout/e1;", "measurePolicy", "", "Lu2/c0;", "measurablesIterator", "Lu3/h;", "mainAxisSpacingDp", "crossAxisSpacingDp", "Landroidx/compose/foundation/layout/j2;", "constraints", "Lu2/e0;", "k", "(Landroidx/compose/ui/layout/m;Landroidx/compose/foundation/layout/e1;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/b1;)Lu2/e0;", "Landroidx/compose/foundation/layout/c1;", "info", "u", "(Ljava/util/Iterator;Landroidx/compose/foundation/layout/c1;)Lu2/c0;", "", "isHorizontal", "crossAxisSize", "p", "(Lu2/n;ZI)I", "mainAxisSize", "n", "Lu3/b;", "Landroidx/compose/ui/layout/v;", "storePlaceable", "q", "(Lu2/c0;Landroidx/compose/foundation/layout/e1;JLkotlin/jvm/functions/Function1;)J", "mainAxisTotalSize", "crossAxisTotalSize", "Lm1/c;", "items", "measureHelper", "outPosition", "r", "(Landroidx/compose/ui/layout/m;JII[ILm1/c;Landroidx/compose/foundation/layout/e1;[I)Lu2/e0;", "Landroidx/compose/foundation/layout/j0;", "a", "Landroidx/compose/foundation/layout/j0;", "getCROSS_AXIS_ALIGNMENT_TOP", "()Landroidx/compose/foundation/layout/j0;", "CROSS_AXIS_ALIGNMENT_TOP", "b", "getCROSS_AXIS_ALIGNMENT_START", "CROSS_AXIS_ALIGNMENT_START", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n+ 10 IntList.kt\nandroidx/collection/IntListKt\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 12 IntList.kt\nandroidx/collection/IntList\n+ 13 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1585:1\n1085#1,111:1724\n1282#2,6:1586\n1282#2,6:1592\n1282#2,6:1603\n1282#2,6:1640\n1282#2,6:1646\n1282#2,6:1657\n1282#2,6:1694\n1282#2,6:1700\n1282#2,6:1706\n1282#2,6:1712\n166#3,5:1598\n80#3,6:1609\n87#3,3:1624\n90#3,2:1633\n94#3:1638\n172#3:1639\n166#3,5:1652\n80#3,6:1663\n87#3,3:1678\n90#3,2:1687\n94#3:1692\n172#3:1693\n391#4,9:1615\n400#4,3:1635\n391#4,9:1669\n400#4,3:1689\n4360#5,6:1627\n4360#5,6:1681\n71#6,5:1718\n1#7:1723\n1107#8:1835\n1085#8,2:1836\n213#9:1838\n210#9:1839\n219#9:1840\n219#9:1853\n219#9:1854\n216#9:1855\n213#9:1856\n216#9,4:1859\n216#9,4:1873\n210#9,4:1887\n905#10:1841\n905#10:1842\n105#11:1843\n105#11:1844\n101#11,10:1863\n101#11,10:1877\n101#11,10:1891\n70#12:1845\n65#12:1846\n65#12:1847\n65#12:1848\n251#12,4:1849\n256#12:1857\n516#13:1858\n424#13,8:1901\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n*L\n1057#1:1724,111\n101#1:1586,6\n112#1:1592,6\n119#1:1603,6\n215#1:1640,6\n226#1:1646,6\n232#1:1657,6\n441#1:1694,6\n472#1:1700,6\n502#1:1706,6\n530#1:1712,6\n119#1:1598,5\n119#1:1609,6\n119#1:1624,3\n119#1:1633,2\n119#1:1638\n119#1:1639\n232#1:1652,5\n232#1:1663,6\n232#1:1678,3\n232#1:1687,2\n232#1:1692\n232#1:1693\n119#1:1615,9\n119#1:1635,3\n232#1:1669,9\n232#1:1689,3\n119#1:1627,6\n232#1:1681,6\n935#1:1718,5\n1213#1:1835\n1213#1:1836,2\n1214#1:1838\n1215#1:1839\n1216#1:1840\n1429#1:1853\n1430#1:1854\n1435#1:1855\n1436#1:1856\n1555#1:1859,4\n1563#1:1873,4\n1569#1:1887,4\n1261#1:1841\n1262#1:1842\n1333#1:1843\n1343#1:1844\n1555#1:1863,10\n1563#1:1877,10\n1569#1:1891,10\n1406#1:1845\n1408#1:1846\n1419#1:1847\n1420#1:1848\n1424#1:1849,4\n1424#1:1857\n1462#1:1858\n1582#1:1901,8\n*E\n"})
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j0 f3667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j0 f3668b;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<j1, Composer, Integer, Unit> f3669a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super j1, ? super Composer, ? super Integer, Unit> function3) {
            this.f3669a = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1192950673, i6, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:113)");
            }
            this.f3669a.invoke(k1.f3487b, composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        j0.Companion companion = j0.INSTANCE;
        y1.e.Companion companion2 = y1.e.INSTANCE;
        f3667a = companion.b(companion2.l());
        f3668b = companion.a(companion2.k());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:106:0x013a  */
    /* JADX WARN: Code duplicated, block: B:107:0x013c  */
    /* JADX WARN: Code duplicated, block: B:109:0x013f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:112:0x0145  */
    /* JADX WARN: Code duplicated, block: B:113:0x014c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0154  */
    /* JADX WARN: Code duplicated, block: B:119:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x0166  */
    /* JADX WARN: Code duplicated, block: B:123:0x016d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:128:0x0195  */
    /* JADX WARN: Code duplicated, block: B:129:0x0197  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x01af  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:150:0x021a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0226  */
    /* JADX WARN: Code duplicated, block: B:154:0x022a  */
    /* JADX WARN: Code duplicated, block: B:157:0x024b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0259  */
    /* JADX WARN: Code duplicated, block: B:162:0x0280  */
    /* JADX WARN: Code duplicated, block: B:165:0x028e  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011a  */
    @Deprecated(message = "The overflow parameter has been deprecated")
    public static final void f(Modifier modifier, i.e eVar, i.m mVar, y1.e.c cVar, int i6, int i7, i1 i1Var, final Function3<? super j1, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i8, final int i9) {
        int i10;
        i.e eVar2;
        int i11;
        int i12;
        int i13;
        y1.e.c cVarL;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z6;
        final Modifier modifier2;
        final i.m mVar2;
        final i.e eVar3;
        Composer composer2;
        final int i23;
        final int i24;
        final i1 i1Var2;
        final y1.e.c cVar2;
        p008k1.d3 d3VarF;
        Modifier modifier3;
        i.e eVarJ;
        int i25;
        i.m mVarK;
        int i26;
        int i27;
        i1 i1VarA;
        int i28;
        boolean z7;
        Object objO;
        FlowLayoutOverflowState flowLayoutOverflowState;
        u2.i0 i0VarT;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objO2;
        Object obj;
        boolean zChanged;
        Object objO3;
        int iHashCode;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        Composer composerD = composer.D(-1956591841);
        int i29 = i9 & 1;
        if (i29 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (composerD.changed(modifier) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i30 = i9 & 2;
        if (i30 == 0) {
            if ((i8 & 48) == 0) {
                eVar2 = eVar;
                i10 |= composerD.changed(eVar2) ? 32 : 16;
            }
            i11 = i9 & 4;
            if (i11 != 0) {
                if ((i8 & 384) == 0) {
                    if (composerD.changed(mVar)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i10 |= i12;
                }
                i13 = i9 & 8;
                if (i13 != 0) {
                    if ((i8 & 3072) == 0) {
                        cVarL = cVar;
                        if (composerD.changed(cVarL)) {
                            i14 = 2048;
                        } else {
                            i14 = 1024;
                        }
                        i10 |= i14;
                    }
                    i15 = i9 & 16;
                    if (i15 != 0) {
                        if ((i8 & 24576) == 0) {
                            i16 = i6;
                            if (composerD.z(i16)) {
                                i17 = 16384;
                            } else {
                                i17 = 8192;
                            }
                            i10 |= i17;
                        }
                        i18 = i9 & 32;
                        if (i18 != 0) {
                            i10 |= 196608;
                        } else if ((i8 & 196608) == 0) {
                            if (composerD.z(i7)) {
                                i19 = 131072;
                            } else {
                                i19 = 65536;
                            }
                            i10 |= i19;
                        }
                        i20 = i9 & 64;
                        if (i20 != 0) {
                            i10 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.changed(i1Var)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i10 |= i21;
                        }
                        if ((i9 & 128) != 0) {
                            i10 |= 12582912;
                        } else if ((i8 & 12582912) == 0) {
                            if (composerD.R(function3)) {
                                i22 = 8388608;
                            } else {
                                i22 = 4194304;
                            }
                            i10 |= i22;
                        }
                        if ((i10 & 4793491) != 4793490) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i10 & 1)) {
                            if (i29 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i30 != 0) {
                                eVarJ = i.f3440a.j();
                            } else {
                                eVarJ = eVar2;
                            }
                            if (i11 != 0) {
                                mVarK = i.f3440a.k();
                                i25 = i13;
                            } else {
                                i25 = i13;
                                mVarK = mVar;
                            }
                            if (i25 != 0) {
                                cVarL = y1.e.INSTANCE.l();
                            }
                            if (i15 != 0) {
                                i26 = Integer.MAX_VALUE;
                            } else {
                                i26 = i16;
                            }
                            if (i18 != 0) {
                                i27 = Integer.MAX_VALUE;
                            } else {
                                i27 = i7;
                            }
                            if (i20 != 0) {
                                i1VarA = i1.INSTANCE.a();
                            } else {
                                i1VarA = i1Var;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                            }
                            i28 = 3670016 & i10;
                            if (i28 == 1048576) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objO = composerD.O();
                            if (z7 || objO == Composer.INSTANCE.a()) {
                                objO = i1VarA.b();
                                composerD.I(objO);
                            }
                            flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                            i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                            if (i28 == 1048576) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            boolean z12 = z8;
                            if ((29360128 & i10) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean z13 = z12 | z9;
                            if ((i10 & 458752) == 131072) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z13 | z10;
                            objO2 = composerD.O();
                            if (z11 || objO2 == Composer.INSTANCE.a()) {
                                obj = objO2;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(s1.v.c(-1192950673, true, new a(function3)));
                                i1VarA.a(flowLayoutOverflowState, arrayList);
                                composerD.I(arrayList);
                                obj = arrayList;
                            }
                            obj = objO2;
                            Function2<Composer, Integer, Unit> function2A = u2.w.a((List) obj);
                            zChanged = composerD.changed(i0VarT);
                            objO3 = composerD.O();
                            if (zChanged || objO3 == Composer.INSTANCE.a()) {
                                objO3 = u2.k0.a(i0VarT);
                                composerD.I(objO3);
                            }
                            u2.d0 d0Var = (u2.d0) objO3;
                            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                            p008k1.c0 c0VarI = composerD.i();
                            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier3);
                            w2.g.Companion aVar = w2.g.INSTANCE;
                            Modifier modifier4 = modifier3;
                            function0A = aVar.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = p008k1.q3.a(composerD);
                            p008k1.q3.b(composerA, d0Var, aVar.e());
                            p008k1.q3.b(composerA, c0VarI, aVar.g());
                            function2B = aVar.b();
                            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            p008k1.q3.b(composerA, modifierE, aVar.f());
                            function2A.invoke(composerD, 0);
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            composer2 = composerD;
                            mVar2 = mVarK;
                            i23 = i26;
                            i24 = i27;
                            modifier2 = modifier4;
                            i1Var2 = i1VarA;
                            eVar3 = eVarJ;
                        } else {
                            composerD.r();
                            modifier2 = modifier;
                            mVar2 = mVar;
                            eVar3 = eVar2;
                            composer2 = composerD;
                            i23 = i16;
                            i24 = i7;
                            i1Var2 = i1Var;
                        }
                        cVar2 = cVarL;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                                public final Object invoke(Object obj2, Object obj3) {
                                    return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 24576;
                    i16 = i6;
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (composerD.z(i7)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i10 |= i19;
                    }
                    i20 = i9 & 64;
                    if (i20 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.changed(i1Var)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function3)) {
                            i22 = 8388608;
                        } else {
                            i22 = 4194304;
                        }
                        i10 |= i22;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i29 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i30 != 0) {
                            eVarJ = i.f3440a.j();
                        } else {
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                            i25 = i13;
                        } else {
                            i25 = i13;
                            mVarK = mVar;
                        }
                        if (i25 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                        }
                        if (i15 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i16;
                        }
                        if (i18 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i7;
                        }
                        if (i20 != 0) {
                            i1VarA = i1.INSTANCE.a();
                        } else {
                            i1VarA = i1Var;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                        }
                        i28 = 3670016 & i10;
                        if (i28 == 1048576) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        } else {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                        i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                        if (i28 == 1048576) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z14 = z8;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z15 = z14 | z9;
                        if ((i10 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z15 | z10;
                        objO2 = composerD.O();
                        if (z11) {
                            obj = objO2;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList2);
                            composerD.I(arrayList2);
                            obj = arrayList2;
                        } else {
                            obj = objO2;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList3);
                            composerD.I(arrayList3);
                            obj = arrayList3;
                        }
                        obj = objO2;
                        Function2<Composer, Integer, Unit> function2A2 = u2.w.a((List) obj);
                        zChanged = composerD.changed(i0VarT);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        } else {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        }
                        u2.d0 d0Var2 = (u2.d0) objO3;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        p008k1.c0 c0VarI2 = composerD.i();
                        Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier3);
                        w2.g.Companion aVar2 = w2.g.INSTANCE;
                        Modifier modifier5 = modifier3;
                        function0A = aVar2.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = p008k1.q3.a(composerD);
                        p008k1.q3.b(composerA, d0Var2, aVar2.e());
                        p008k1.q3.b(composerA, c0VarI2, aVar2.g());
                        function2B = aVar2.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        p008k1.q3.b(composerA, modifierE2, aVar2.f());
                        function2A2.invoke(composerD, 0);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        mVar2 = mVarK;
                        i23 = i26;
                        i24 = i27;
                        modifier2 = modifier5;
                        i1Var2 = i1VarA;
                        eVar3 = eVarJ;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        mVar2 = mVar;
                        eVar3 = eVar2;
                        composer2 = composerD;
                        i23 = i16;
                        i24 = i7;
                        i1Var2 = i1Var;
                    }
                    cVar2 = cVarL;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                            public final Object invoke(Object obj2, Object obj3) {
                                return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i10 |= 3072;
                cVarL = cVar;
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        i16 = i6;
                        if (composerD.z(i16)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i10 |= i17;
                    }
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (composerD.z(i7)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i10 |= i19;
                    }
                    i20 = i9 & 64;
                    if (i20 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.changed(i1Var)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function3)) {
                            i22 = 8388608;
                        } else {
                            i22 = 4194304;
                        }
                        i10 |= i22;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i29 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i30 != 0) {
                            eVarJ = i.f3440a.j();
                        } else {
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                            i25 = i13;
                        } else {
                            i25 = i13;
                            mVarK = mVar;
                        }
                        if (i25 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                        }
                        if (i15 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i16;
                        }
                        if (i18 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i7;
                        }
                        if (i20 != 0) {
                            i1VarA = i1.INSTANCE.a();
                        } else {
                            i1VarA = i1Var;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                        }
                        i28 = 3670016 & i10;
                        if (i28 == 1048576) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        } else {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                        i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                        if (i28 == 1048576) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z16 = z8;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z17 = z16 | z9;
                        if ((i10 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10;
                        objO2 = composerD.O();
                        if (z11) {
                            obj = objO2;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList4);
                            composerD.I(arrayList4);
                            obj = arrayList4;
                        } else {
                            obj = objO2;
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList5);
                            composerD.I(arrayList5);
                            obj = arrayList5;
                        }
                        obj = objO2;
                        Function2<Composer, Integer, Unit> function2A3 = u2.w.a((List) obj);
                        zChanged = composerD.changed(i0VarT);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        } else {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        }
                        u2.d0 d0Var3 = (u2.d0) objO3;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        p008k1.c0 c0VarI3 = composerD.i();
                        Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifier3);
                        w2.g.Companion aVar3 = w2.g.INSTANCE;
                        Modifier modifier6 = modifier3;
                        function0A = aVar3.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = p008k1.q3.a(composerD);
                        p008k1.q3.b(composerA, d0Var3, aVar3.e());
                        p008k1.q3.b(composerA, c0VarI3, aVar3.g());
                        function2B = aVar3.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        p008k1.q3.b(composerA, modifierE3, aVar3.f());
                        function2A3.invoke(composerD, 0);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        mVar2 = mVarK;
                        i23 = i26;
                        i24 = i27;
                        modifier2 = modifier6;
                        i1Var2 = i1VarA;
                        eVar3 = eVarJ;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        mVar2 = mVar;
                        eVar3 = eVar2;
                        composer2 = composerD;
                        i23 = i16;
                        i24 = i7;
                        i1Var2 = i1Var;
                    }
                    cVar2 = cVarL;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                            public final Object invoke(Object obj2, Object obj3) {
                                return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                i16 = i6;
                i18 = i9 & 32;
                if (i18 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (composerD.z(i7)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i10 |= i19;
                }
                i20 = i9 & 64;
                if (i20 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.changed(i1Var)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i10 |= i22;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i29 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i30 != 0) {
                        eVarJ = i.f3440a.j();
                    } else {
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                        i25 = i13;
                    } else {
                        i25 = i13;
                        mVarK = mVar;
                    }
                    if (i25 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                    }
                    if (i15 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i16;
                    }
                    if (i18 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i7;
                    }
                    if (i20 != 0) {
                        i1VarA = i1.INSTANCE.a();
                    } else {
                        i1VarA = i1Var;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                    }
                    i28 = 3670016 & i10;
                    if (i28 == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    } else {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                    i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                    if (i28 == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z18 = z8;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z19 = z18 | z9;
                    if ((i10 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z19 | z10;
                    objO2 = composerD.O();
                    if (z11) {
                        obj = objO2;
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList6);
                        composerD.I(arrayList6);
                        obj = arrayList6;
                    } else {
                        obj = objO2;
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList7);
                        composerD.I(arrayList7);
                        obj = arrayList7;
                    }
                    obj = objO2;
                    Function2<Composer, Integer, Unit> function2A4 = u2.w.a((List) obj);
                    zChanged = composerD.changed(i0VarT);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    } else {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    }
                    u2.d0 d0Var4 = (u2.d0) objO3;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    p008k1.c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.Companion aVar4 = w2.g.INSTANCE;
                    Modifier modifier7 = modifier3;
                    function0A = aVar4.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = p008k1.q3.a(composerD);
                    p008k1.q3.b(composerA, d0Var4, aVar4.e());
                    p008k1.q3.b(composerA, c0VarI4, aVar4.g());
                    function2B = aVar4.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    p008k1.q3.b(composerA, modifierE4, aVar4.f());
                    function2A4.invoke(composerD, 0);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    mVar2 = mVarK;
                    i23 = i26;
                    i24 = i27;
                    modifier2 = modifier7;
                    i1Var2 = i1VarA;
                    eVar3 = eVarJ;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    mVar2 = mVar;
                    eVar3 = eVar2;
                    composer2 = composerD;
                    i23 = i16;
                    i24 = i7;
                    i1Var2 = i1Var;
                }
                cVar2 = cVarL;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                        public final Object invoke(Object obj2, Object obj3) {
                            return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i10 |= 384;
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    cVarL = cVar;
                    if (composerD.changed(cVarL)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i10 |= i14;
                }
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        i16 = i6;
                        if (composerD.z(i16)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i10 |= i17;
                    }
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (composerD.z(i7)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i10 |= i19;
                    }
                    i20 = i9 & 64;
                    if (i20 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.changed(i1Var)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function3)) {
                            i22 = 8388608;
                        } else {
                            i22 = 4194304;
                        }
                        i10 |= i22;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i29 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i30 != 0) {
                            eVarJ = i.f3440a.j();
                        } else {
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                            i25 = i13;
                        } else {
                            i25 = i13;
                            mVarK = mVar;
                        }
                        if (i25 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                        }
                        if (i15 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i16;
                        }
                        if (i18 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i7;
                        }
                        if (i20 != 0) {
                            i1VarA = i1.INSTANCE.a();
                        } else {
                            i1VarA = i1Var;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                        }
                        i28 = 3670016 & i10;
                        if (i28 == 1048576) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        } else {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                        i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                        if (i28 == 1048576) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z110 = z8;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z111 = z110 | z9;
                        if ((i10 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z111 | z10;
                        objO2 = composerD.O();
                        if (z11) {
                            obj = objO2;
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList8);
                            composerD.I(arrayList8);
                            obj = arrayList8;
                        } else {
                            obj = objO2;
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList9);
                            composerD.I(arrayList9);
                            obj = arrayList9;
                        }
                        obj = objO2;
                        Function2<Composer, Integer, Unit> function2A5 = u2.w.a((List) obj);
                        zChanged = composerD.changed(i0VarT);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        } else {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        }
                        u2.d0 d0Var5 = (u2.d0) objO3;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        p008k1.c0 c0VarI5 = composerD.i();
                        Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifier3);
                        w2.g.Companion aVar5 = w2.g.INSTANCE;
                        Modifier modifier8 = modifier3;
                        function0A = aVar5.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = p008k1.q3.a(composerD);
                        p008k1.q3.b(composerA, d0Var5, aVar5.e());
                        p008k1.q3.b(composerA, c0VarI5, aVar5.g());
                        function2B = aVar5.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        p008k1.q3.b(composerA, modifierE5, aVar5.f());
                        function2A5.invoke(composerD, 0);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        mVar2 = mVarK;
                        i23 = i26;
                        i24 = i27;
                        modifier2 = modifier8;
                        i1Var2 = i1VarA;
                        eVar3 = eVarJ;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        mVar2 = mVar;
                        eVar3 = eVar2;
                        composer2 = composerD;
                        i23 = i16;
                        i24 = i7;
                        i1Var2 = i1Var;
                    }
                    cVar2 = cVarL;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                            public final Object invoke(Object obj2, Object obj3) {
                                return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                i16 = i6;
                i18 = i9 & 32;
                if (i18 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (composerD.z(i7)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i10 |= i19;
                }
                i20 = i9 & 64;
                if (i20 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.changed(i1Var)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i10 |= i22;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i29 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i30 != 0) {
                        eVarJ = i.f3440a.j();
                    } else {
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                        i25 = i13;
                    } else {
                        i25 = i13;
                        mVarK = mVar;
                    }
                    if (i25 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                    }
                    if (i15 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i16;
                    }
                    if (i18 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i7;
                    }
                    if (i20 != 0) {
                        i1VarA = i1.INSTANCE.a();
                    } else {
                        i1VarA = i1Var;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                    }
                    i28 = 3670016 & i10;
                    if (i28 == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    } else {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                    i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                    if (i28 == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z112 = z8;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z113 = z112 | z9;
                    if ((i10 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z113 | z10;
                    objO2 = composerD.O();
                    if (z11) {
                        obj = objO2;
                        ArrayList arrayList10 = new ArrayList();
                        arrayList10.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList10);
                        composerD.I(arrayList10);
                        obj = arrayList10;
                    } else {
                        obj = objO2;
                        ArrayList arrayList11 = new ArrayList();
                        arrayList11.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList11);
                        composerD.I(arrayList11);
                        obj = arrayList11;
                    }
                    obj = objO2;
                    Function2<Composer, Integer, Unit> function2A6 = u2.w.a((List) obj);
                    zChanged = composerD.changed(i0VarT);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    } else {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    }
                    u2.d0 d0Var6 = (u2.d0) objO3;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    p008k1.c0 c0VarI6 = composerD.i();
                    Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.Companion aVar6 = w2.g.INSTANCE;
                    Modifier modifier9 = modifier3;
                    function0A = aVar6.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = p008k1.q3.a(composerD);
                    p008k1.q3.b(composerA, d0Var6, aVar6.e());
                    p008k1.q3.b(composerA, c0VarI6, aVar6.g());
                    function2B = aVar6.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    p008k1.q3.b(composerA, modifierE6, aVar6.f());
                    function2A6.invoke(composerD, 0);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    mVar2 = mVarK;
                    i23 = i26;
                    i24 = i27;
                    modifier2 = modifier9;
                    i1Var2 = i1VarA;
                    eVar3 = eVarJ;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    mVar2 = mVar;
                    eVar3 = eVar2;
                    composer2 = composerD;
                    i23 = i16;
                    i24 = i7;
                    i1Var2 = i1Var;
                }
                cVar2 = cVarL;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                        public final Object invoke(Object obj2, Object obj3) {
                            return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            cVarL = cVar;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    i16 = i6;
                    if (composerD.z(i16)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 32;
                if (i18 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (composerD.z(i7)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i10 |= i19;
                }
                i20 = i9 & 64;
                if (i20 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.changed(i1Var)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i10 |= i22;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i29 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i30 != 0) {
                        eVarJ = i.f3440a.j();
                    } else {
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                        i25 = i13;
                    } else {
                        i25 = i13;
                        mVarK = mVar;
                    }
                    if (i25 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                    }
                    if (i15 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i16;
                    }
                    if (i18 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i7;
                    }
                    if (i20 != 0) {
                        i1VarA = i1.INSTANCE.a();
                    } else {
                        i1VarA = i1Var;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                    }
                    i28 = 3670016 & i10;
                    if (i28 == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    } else {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                    i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                    if (i28 == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z114 = z8;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z115 = z114 | z9;
                    if ((i10 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z115 | z10;
                    objO2 = composerD.O();
                    if (z11) {
                        obj = objO2;
                        ArrayList arrayList12 = new ArrayList();
                        arrayList12.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList12);
                        composerD.I(arrayList12);
                        obj = arrayList12;
                    } else {
                        obj = objO2;
                        ArrayList arrayList13 = new ArrayList();
                        arrayList13.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList13);
                        composerD.I(arrayList13);
                        obj = arrayList13;
                    }
                    obj = objO2;
                    Function2<Composer, Integer, Unit> function2A7 = u2.w.a((List) obj);
                    zChanged = composerD.changed(i0VarT);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    } else {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    }
                    u2.d0 d0Var7 = (u2.d0) objO3;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    p008k1.c0 c0VarI7 = composerD.i();
                    Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.Companion aVar7 = w2.g.INSTANCE;
                    Modifier modifier10 = modifier3;
                    function0A = aVar7.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = p008k1.q3.a(composerD);
                    p008k1.q3.b(composerA, d0Var7, aVar7.e());
                    p008k1.q3.b(composerA, c0VarI7, aVar7.g());
                    function2B = aVar7.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    p008k1.q3.b(composerA, modifierE7, aVar7.f());
                    function2A7.invoke(composerD, 0);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    mVar2 = mVarK;
                    i23 = i26;
                    i24 = i27;
                    modifier2 = modifier10;
                    i1Var2 = i1VarA;
                    eVar3 = eVarJ;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    mVar2 = mVar;
                    eVar3 = eVar2;
                    composer2 = composerD;
                    i23 = i16;
                    i24 = i7;
                    i1Var2 = i1Var;
                }
                cVar2 = cVarL;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                        public final Object invoke(Object obj2, Object obj3) {
                            return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            i16 = i6;
            i18 = i9 & 32;
            if (i18 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (composerD.z(i7)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i10 |= i19;
            }
            i20 = i9 & 64;
            if (i20 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.changed(i1Var)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function3)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i10 |= i22;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i29 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i30 != 0) {
                    eVarJ = i.f3440a.j();
                } else {
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                    i25 = i13;
                } else {
                    i25 = i13;
                    mVarK = mVar;
                }
                if (i25 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                }
                if (i15 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i16;
                }
                if (i18 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i7;
                }
                if (i20 != 0) {
                    i1VarA = i1.INSTANCE.a();
                } else {
                    i1VarA = i1Var;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                }
                i28 = 3670016 & i10;
                if (i28 == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = i1VarA.b();
                    composerD.I(objO);
                } else {
                    objO = i1VarA.b();
                    composerD.I(objO);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                if (i28 == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z116 = z8;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z117 = z116 | z9;
                if ((i10 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z117 | z10;
                objO2 = composerD.O();
                if (z11) {
                    obj = objO2;
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList14);
                    composerD.I(arrayList14);
                    obj = arrayList14;
                } else {
                    obj = objO2;
                    ArrayList arrayList15 = new ArrayList();
                    arrayList15.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList15);
                    composerD.I(arrayList15);
                    obj = arrayList15;
                }
                obj = objO2;
                Function2<Composer, Integer, Unit> function2A8 = u2.w.a((List) obj);
                zChanged = composerD.changed(i0VarT);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                } else {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                }
                u2.d0 d0Var8 = (u2.d0) objO3;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                p008k1.c0 c0VarI8 = composerD.i();
                Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.Companion aVar8 = w2.g.INSTANCE;
                Modifier modifier11 = modifier3;
                function0A = aVar8.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = p008k1.q3.a(composerD);
                p008k1.q3.b(composerA, d0Var8, aVar8.e());
                p008k1.q3.b(composerA, c0VarI8, aVar8.g());
                function2B = aVar8.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                p008k1.q3.b(composerA, modifierE8, aVar8.f());
                function2A8.invoke(composerD, 0);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                mVar2 = mVarK;
                i23 = i26;
                i24 = i27;
                modifier2 = modifier11;
                i1Var2 = i1VarA;
                eVar3 = eVarJ;
            } else {
                composerD.r();
                modifier2 = modifier;
                mVar2 = mVar;
                eVar3 = eVar2;
                composer2 = composerD;
                i23 = i16;
                i24 = i7;
                i1Var2 = i1Var;
            }
            cVar2 = cVarL;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                    public final Object invoke(Object obj2, Object obj3) {
                        return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i10 |= 48;
        eVar2 = eVar;
        i11 = i9 & 4;
        if (i11 != 0) {
            if ((i8 & 384) == 0) {
                if (composerD.changed(mVar)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i10 |= i12;
            }
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    cVarL = cVar;
                    if (composerD.changed(cVarL)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i10 |= i14;
                }
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        i16 = i6;
                        if (composerD.z(i16)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i10 |= i17;
                    }
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (composerD.z(i7)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i10 |= i19;
                    }
                    i20 = i9 & 64;
                    if (i20 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.changed(i1Var)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function3)) {
                            i22 = 8388608;
                        } else {
                            i22 = 4194304;
                        }
                        i10 |= i22;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i29 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i30 != 0) {
                            eVarJ = i.f3440a.j();
                        } else {
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                            i25 = i13;
                        } else {
                            i25 = i13;
                            mVarK = mVar;
                        }
                        if (i25 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                        }
                        if (i15 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i16;
                        }
                        if (i18 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i7;
                        }
                        if (i20 != 0) {
                            i1VarA = i1.INSTANCE.a();
                        } else {
                            i1VarA = i1Var;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                        }
                        i28 = 3670016 & i10;
                        if (i28 == 1048576) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO = composerD.O();
                        if (z7) {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        } else {
                            objO = i1VarA.b();
                            composerD.I(objO);
                        }
                        flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                        i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                        if (i28 == 1048576) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z118 = z8;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z119 = z118 | z9;
                        if ((i10 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z119 | z10;
                        objO2 = composerD.O();
                        if (z11) {
                            obj = objO2;
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList16);
                            composerD.I(arrayList16);
                            obj = arrayList16;
                        } else {
                            obj = objO2;
                            ArrayList arrayList17 = new ArrayList();
                            arrayList17.add(s1.v.c(-1192950673, true, new a(function3)));
                            i1VarA.a(flowLayoutOverflowState, arrayList17);
                            composerD.I(arrayList17);
                            obj = arrayList17;
                        }
                        obj = objO2;
                        Function2<Composer, Integer, Unit> function2A9 = u2.w.a((List) obj);
                        zChanged = composerD.changed(i0VarT);
                        objO3 = composerD.O();
                        if (zChanged) {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        } else {
                            objO3 = u2.k0.a(i0VarT);
                            composerD.I(objO3);
                        }
                        u2.d0 d0Var9 = (u2.d0) objO3;
                        iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                        p008k1.c0 c0VarI9 = composerD.i();
                        Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifier3);
                        w2.g.Companion aVar9 = w2.g.INSTANCE;
                        Modifier modifier12 = modifier3;
                        function0A = aVar9.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = p008k1.q3.a(composerD);
                        p008k1.q3.b(composerA, d0Var9, aVar9.e());
                        p008k1.q3.b(composerA, c0VarI9, aVar9.g());
                        function2B = aVar9.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        p008k1.q3.b(composerA, modifierE9, aVar9.f());
                        function2A9.invoke(composerD, 0);
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        mVar2 = mVarK;
                        i23 = i26;
                        i24 = i27;
                        modifier2 = modifier12;
                        i1Var2 = i1VarA;
                        eVar3 = eVarJ;
                    } else {
                        composerD.r();
                        modifier2 = modifier;
                        mVar2 = mVar;
                        eVar3 = eVar2;
                        composer2 = composerD;
                        i23 = i16;
                        i24 = i7;
                        i1Var2 = i1Var;
                    }
                    cVar2 = cVarL;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                            public final Object invoke(Object obj2, Object obj3) {
                                return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                i16 = i6;
                i18 = i9 & 32;
                if (i18 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (composerD.z(i7)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i10 |= i19;
                }
                i20 = i9 & 64;
                if (i20 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.changed(i1Var)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i10 |= i22;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i29 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i30 != 0) {
                        eVarJ = i.f3440a.j();
                    } else {
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                        i25 = i13;
                    } else {
                        i25 = i13;
                        mVarK = mVar;
                    }
                    if (i25 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                    }
                    if (i15 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i16;
                    }
                    if (i18 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i7;
                    }
                    if (i20 != 0) {
                        i1VarA = i1.INSTANCE.a();
                    } else {
                        i1VarA = i1Var;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                    }
                    i28 = 3670016 & i10;
                    if (i28 == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    } else {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                    i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                    if (i28 == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z1110 = z8;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z1111 = z1110 | z9;
                    if ((i10 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z1111 | z10;
                    objO2 = composerD.O();
                    if (z11) {
                        obj = objO2;
                        ArrayList arrayList18 = new ArrayList();
                        arrayList18.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList18);
                        composerD.I(arrayList18);
                        obj = arrayList18;
                    } else {
                        obj = objO2;
                        ArrayList arrayList19 = new ArrayList();
                        arrayList19.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList19);
                        composerD.I(arrayList19);
                        obj = arrayList19;
                    }
                    obj = objO2;
                    Function2<Composer, Integer, Unit> function2A10 = u2.w.a((List) obj);
                    zChanged = composerD.changed(i0VarT);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    } else {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    }
                    u2.d0 d0Var10 = (u2.d0) objO3;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    p008k1.c0 c0VarI10 = composerD.i();
                    Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.Companion aVar10 = w2.g.INSTANCE;
                    Modifier modifier13 = modifier3;
                    function0A = aVar10.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = p008k1.q3.a(composerD);
                    p008k1.q3.b(composerA, d0Var10, aVar10.e());
                    p008k1.q3.b(composerA, c0VarI10, aVar10.g());
                    function2B = aVar10.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    p008k1.q3.b(composerA, modifierE10, aVar10.f());
                    function2A10.invoke(composerD, 0);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    mVar2 = mVarK;
                    i23 = i26;
                    i24 = i27;
                    modifier2 = modifier13;
                    i1Var2 = i1VarA;
                    eVar3 = eVarJ;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    mVar2 = mVar;
                    eVar3 = eVar2;
                    composer2 = composerD;
                    i23 = i16;
                    i24 = i7;
                    i1Var2 = i1Var;
                }
                cVar2 = cVarL;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                        public final Object invoke(Object obj2, Object obj3) {
                            return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            cVarL = cVar;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    i16 = i6;
                    if (composerD.z(i16)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 32;
                if (i18 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (composerD.z(i7)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i10 |= i19;
                }
                i20 = i9 & 64;
                if (i20 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.changed(i1Var)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i10 |= i22;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i29 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i30 != 0) {
                        eVarJ = i.f3440a.j();
                    } else {
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                        i25 = i13;
                    } else {
                        i25 = i13;
                        mVarK = mVar;
                    }
                    if (i25 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                    }
                    if (i15 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i16;
                    }
                    if (i18 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i7;
                    }
                    if (i20 != 0) {
                        i1VarA = i1.INSTANCE.a();
                    } else {
                        i1VarA = i1Var;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                    }
                    i28 = 3670016 & i10;
                    if (i28 == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    } else {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                    i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                    if (i28 == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z1112 = z8;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z1113 = z1112 | z9;
                    if ((i10 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z1113 | z10;
                    objO2 = composerD.O();
                    if (z11) {
                        obj = objO2;
                        ArrayList arrayList110 = new ArrayList();
                        arrayList110.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList110);
                        composerD.I(arrayList110);
                        obj = arrayList110;
                    } else {
                        obj = objO2;
                        ArrayList arrayList111 = new ArrayList();
                        arrayList111.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList111);
                        composerD.I(arrayList111);
                        obj = arrayList111;
                    }
                    obj = objO2;
                    Function2<Composer, Integer, Unit> function2A11 = u2.w.a((List) obj);
                    zChanged = composerD.changed(i0VarT);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    } else {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    }
                    u2.d0 d0Var11 = (u2.d0) objO3;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    p008k1.c0 c0VarI11 = composerD.i();
                    Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.Companion aVar11 = w2.g.INSTANCE;
                    Modifier modifier14 = modifier3;
                    function0A = aVar11.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = p008k1.q3.a(composerD);
                    p008k1.q3.b(composerA, d0Var11, aVar11.e());
                    p008k1.q3.b(composerA, c0VarI11, aVar11.g());
                    function2B = aVar11.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    p008k1.q3.b(composerA, modifierE11, aVar11.f());
                    function2A11.invoke(composerD, 0);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    mVar2 = mVarK;
                    i23 = i26;
                    i24 = i27;
                    modifier2 = modifier14;
                    i1Var2 = i1VarA;
                    eVar3 = eVarJ;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    mVar2 = mVar;
                    eVar3 = eVar2;
                    composer2 = composerD;
                    i23 = i16;
                    i24 = i7;
                    i1Var2 = i1Var;
                }
                cVar2 = cVarL;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                        public final Object invoke(Object obj2, Object obj3) {
                            return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            i16 = i6;
            i18 = i9 & 32;
            if (i18 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (composerD.z(i7)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i10 |= i19;
            }
            i20 = i9 & 64;
            if (i20 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.changed(i1Var)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function3)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i10 |= i22;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i29 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i30 != 0) {
                    eVarJ = i.f3440a.j();
                } else {
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                    i25 = i13;
                } else {
                    i25 = i13;
                    mVarK = mVar;
                }
                if (i25 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                }
                if (i15 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i16;
                }
                if (i18 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i7;
                }
                if (i20 != 0) {
                    i1VarA = i1.INSTANCE.a();
                } else {
                    i1VarA = i1Var;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                }
                i28 = 3670016 & i10;
                if (i28 == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = i1VarA.b();
                    composerD.I(objO);
                } else {
                    objO = i1VarA.b();
                    composerD.I(objO);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                if (i28 == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1114 = z8;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z1115 = z1114 | z9;
                if ((i10 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z1115 | z10;
                objO2 = composerD.O();
                if (z11) {
                    obj = objO2;
                    ArrayList arrayList112 = new ArrayList();
                    arrayList112.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList112);
                    composerD.I(arrayList112);
                    obj = arrayList112;
                } else {
                    obj = objO2;
                    ArrayList arrayList113 = new ArrayList();
                    arrayList113.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList113);
                    composerD.I(arrayList113);
                    obj = arrayList113;
                }
                obj = objO2;
                Function2<Composer, Integer, Unit> function2A12 = u2.w.a((List) obj);
                zChanged = composerD.changed(i0VarT);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                } else {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                }
                u2.d0 d0Var12 = (u2.d0) objO3;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                p008k1.c0 c0VarI12 = composerD.i();
                Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.Companion aVar12 = w2.g.INSTANCE;
                Modifier modifier15 = modifier3;
                function0A = aVar12.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = p008k1.q3.a(composerD);
                p008k1.q3.b(composerA, d0Var12, aVar12.e());
                p008k1.q3.b(composerA, c0VarI12, aVar12.g());
                function2B = aVar12.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                p008k1.q3.b(composerA, modifierE12, aVar12.f());
                function2A12.invoke(composerD, 0);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                mVar2 = mVarK;
                i23 = i26;
                i24 = i27;
                modifier2 = modifier15;
                i1Var2 = i1VarA;
                eVar3 = eVarJ;
            } else {
                composerD.r();
                modifier2 = modifier;
                mVar2 = mVar;
                eVar3 = eVar2;
                composer2 = composerD;
                i23 = i16;
                i24 = i7;
                i1Var2 = i1Var;
            }
            cVar2 = cVarL;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                    public final Object invoke(Object obj2, Object obj3) {
                        return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        i13 = i9 & 8;
        if (i13 != 0) {
            if ((i8 & 3072) == 0) {
                cVarL = cVar;
                if (composerD.changed(cVarL)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i10 |= i14;
            }
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    i16 = i6;
                    if (composerD.z(i16)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 32;
                if (i18 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (composerD.z(i7)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i10 |= i19;
                }
                i20 = i9 & 64;
                if (i20 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.changed(i1Var)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i10 |= i22;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i29 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i30 != 0) {
                        eVarJ = i.f3440a.j();
                    } else {
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                        i25 = i13;
                    } else {
                        i25 = i13;
                        mVarK = mVar;
                    }
                    if (i25 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                    }
                    if (i15 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i16;
                    }
                    if (i18 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i7;
                    }
                    if (i20 != 0) {
                        i1VarA = i1.INSTANCE.a();
                    } else {
                        i1VarA = i1Var;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                    }
                    i28 = 3670016 & i10;
                    if (i28 == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO = composerD.O();
                    if (z7) {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    } else {
                        objO = i1VarA.b();
                        composerD.I(objO);
                    }
                    flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                    i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                    if (i28 == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z1116 = z8;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z1117 = z1116 | z9;
                    if ((i10 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z1117 | z10;
                    objO2 = composerD.O();
                    if (z11) {
                        obj = objO2;
                        ArrayList arrayList114 = new ArrayList();
                        arrayList114.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList114);
                        composerD.I(arrayList114);
                        obj = arrayList114;
                    } else {
                        obj = objO2;
                        ArrayList arrayList115 = new ArrayList();
                        arrayList115.add(s1.v.c(-1192950673, true, new a(function3)));
                        i1VarA.a(flowLayoutOverflowState, arrayList115);
                        composerD.I(arrayList115);
                        obj = arrayList115;
                    }
                    obj = objO2;
                    Function2<Composer, Integer, Unit> function2A13 = u2.w.a((List) obj);
                    zChanged = composerD.changed(i0VarT);
                    objO3 = composerD.O();
                    if (zChanged) {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    } else {
                        objO3 = u2.k0.a(i0VarT);
                        composerD.I(objO3);
                    }
                    u2.d0 d0Var13 = (u2.d0) objO3;
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    p008k1.c0 c0VarI13 = composerD.i();
                    Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifier3);
                    w2.g.Companion aVar13 = w2.g.INSTANCE;
                    Modifier modifier16 = modifier3;
                    function0A = aVar13.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = p008k1.q3.a(composerD);
                    p008k1.q3.b(composerA, d0Var13, aVar13.e());
                    p008k1.q3.b(composerA, c0VarI13, aVar13.g());
                    function2B = aVar13.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    p008k1.q3.b(composerA, modifierE13, aVar13.f());
                    function2A13.invoke(composerD, 0);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    mVar2 = mVarK;
                    i23 = i26;
                    i24 = i27;
                    modifier2 = modifier16;
                    i1Var2 = i1VarA;
                    eVar3 = eVarJ;
                } else {
                    composerD.r();
                    modifier2 = modifier;
                    mVar2 = mVar;
                    eVar3 = eVar2;
                    composer2 = composerD;
                    i23 = i16;
                    i24 = i7;
                    i1Var2 = i1Var;
                }
                cVar2 = cVarL;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                        public final Object invoke(Object obj2, Object obj3) {
                            return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            i16 = i6;
            i18 = i9 & 32;
            if (i18 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (composerD.z(i7)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i10 |= i19;
            }
            i20 = i9 & 64;
            if (i20 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.changed(i1Var)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function3)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i10 |= i22;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i29 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i30 != 0) {
                    eVarJ = i.f3440a.j();
                } else {
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                    i25 = i13;
                } else {
                    i25 = i13;
                    mVarK = mVar;
                }
                if (i25 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                }
                if (i15 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i16;
                }
                if (i18 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i7;
                }
                if (i20 != 0) {
                    i1VarA = i1.INSTANCE.a();
                } else {
                    i1VarA = i1Var;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                }
                i28 = 3670016 & i10;
                if (i28 == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = i1VarA.b();
                    composerD.I(objO);
                } else {
                    objO = i1VarA.b();
                    composerD.I(objO);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                if (i28 == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z1118 = z8;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z1119 = z1118 | z9;
                if ((i10 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z1119 | z10;
                objO2 = composerD.O();
                if (z11) {
                    obj = objO2;
                    ArrayList arrayList116 = new ArrayList();
                    arrayList116.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList116);
                    composerD.I(arrayList116);
                    obj = arrayList116;
                } else {
                    obj = objO2;
                    ArrayList arrayList117 = new ArrayList();
                    arrayList117.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList117);
                    composerD.I(arrayList117);
                    obj = arrayList117;
                }
                obj = objO2;
                Function2<Composer, Integer, Unit> function2A14 = u2.w.a((List) obj);
                zChanged = composerD.changed(i0VarT);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                } else {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                }
                u2.d0 d0Var14 = (u2.d0) objO3;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                p008k1.c0 c0VarI14 = composerD.i();
                Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.Companion aVar14 = w2.g.INSTANCE;
                Modifier modifier17 = modifier3;
                function0A = aVar14.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = p008k1.q3.a(composerD);
                p008k1.q3.b(composerA, d0Var14, aVar14.e());
                p008k1.q3.b(composerA, c0VarI14, aVar14.g());
                function2B = aVar14.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                p008k1.q3.b(composerA, modifierE14, aVar14.f());
                function2A14.invoke(composerD, 0);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                mVar2 = mVarK;
                i23 = i26;
                i24 = i27;
                modifier2 = modifier17;
                i1Var2 = i1VarA;
                eVar3 = eVarJ;
            } else {
                composerD.r();
                modifier2 = modifier;
                mVar2 = mVar;
                eVar3 = eVar2;
                composer2 = composerD;
                i23 = i16;
                i24 = i7;
                i1Var2 = i1Var;
            }
            cVar2 = cVarL;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                    public final Object invoke(Object obj2, Object obj3) {
                        return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i10 |= 3072;
        cVarL = cVar;
        i15 = i9 & 16;
        if (i15 != 0) {
            if ((i8 & 24576) == 0) {
                i16 = i6;
                if (composerD.z(i16)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i10 |= i17;
            }
            i18 = i9 & 32;
            if (i18 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (composerD.z(i7)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i10 |= i19;
            }
            i20 = i9 & 64;
            if (i20 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.changed(i1Var)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function3)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i10 |= i22;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i29 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i30 != 0) {
                    eVarJ = i.f3440a.j();
                } else {
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                    i25 = i13;
                } else {
                    i25 = i13;
                    mVarK = mVar;
                }
                if (i25 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                }
                if (i15 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i16;
                }
                if (i18 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i7;
                }
                if (i20 != 0) {
                    i1VarA = i1.INSTANCE.a();
                } else {
                    i1VarA = i1Var;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                }
                i28 = 3670016 & i10;
                if (i28 == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO = composerD.O();
                if (z7) {
                    objO = i1VarA.b();
                    composerD.I(objO);
                } else {
                    objO = i1VarA.b();
                    composerD.I(objO);
                }
                flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
                i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
                if (i28 == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z11110 = z8;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z11111 = z11110 | z9;
                if ((i10 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z11111 | z10;
                objO2 = composerD.O();
                if (z11) {
                    obj = objO2;
                    ArrayList arrayList118 = new ArrayList();
                    arrayList118.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList118);
                    composerD.I(arrayList118);
                    obj = arrayList118;
                } else {
                    obj = objO2;
                    ArrayList arrayList119 = new ArrayList();
                    arrayList119.add(s1.v.c(-1192950673, true, new a(function3)));
                    i1VarA.a(flowLayoutOverflowState, arrayList119);
                    composerD.I(arrayList119);
                    obj = arrayList119;
                }
                obj = objO2;
                Function2<Composer, Integer, Unit> function2A15 = u2.w.a((List) obj);
                zChanged = composerD.changed(i0VarT);
                objO3 = composerD.O();
                if (zChanged) {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                } else {
                    objO3 = u2.k0.a(i0VarT);
                    composerD.I(objO3);
                }
                u2.d0 d0Var15 = (u2.d0) objO3;
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                p008k1.c0 c0VarI15 = composerD.i();
                Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifier3);
                w2.g.Companion aVar15 = w2.g.INSTANCE;
                Modifier modifier18 = modifier3;
                function0A = aVar15.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = p008k1.q3.a(composerD);
                p008k1.q3.b(composerA, d0Var15, aVar15.e());
                p008k1.q3.b(composerA, c0VarI15, aVar15.g());
                function2B = aVar15.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                p008k1.q3.b(composerA, modifierE15, aVar15.f());
                function2A15.invoke(composerD, 0);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                mVar2 = mVarK;
                i23 = i26;
                i24 = i27;
                modifier2 = modifier18;
                i1Var2 = i1VarA;
                eVar3 = eVarJ;
            } else {
                composerD.r();
                modifier2 = modifier;
                mVar2 = mVar;
                eVar3 = eVar2;
                composer2 = composerD;
                i23 = i16;
                i24 = i7;
                i1Var2 = i1Var;
            }
            cVar2 = cVarL;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                    public final Object invoke(Object obj2, Object obj3) {
                        return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i10 |= 24576;
        i16 = i6;
        i18 = i9 & 32;
        if (i18 != 0) {
            i10 |= 196608;
        } else if ((i8 & 196608) == 0) {
            if (composerD.z(i7)) {
                i19 = 131072;
            } else {
                i19 = 65536;
            }
            i10 |= i19;
        }
        i20 = i9 & 64;
        if (i20 != 0) {
            i10 |= 1572864;
        } else if ((i8 & 1572864) == 0) {
            if (composerD.changed(i1Var)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i10 |= i21;
        }
        if ((i9 & 128) != 0) {
            i10 |= 12582912;
        } else if ((i8 & 12582912) == 0) {
            if (composerD.R(function3)) {
                i22 = 8388608;
            } else {
                i22 = 4194304;
            }
            i10 |= i22;
        }
        if ((i10 & 4793491) != 4793490) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i10 & 1)) {
            if (i29 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier;
            }
            if (i30 != 0) {
                eVarJ = i.f3440a.j();
            } else {
                eVarJ = eVar2;
            }
            if (i11 != 0) {
                mVarK = i.f3440a.k();
                i25 = i13;
            } else {
                i25 = i13;
                mVarK = mVar;
            }
            if (i25 != 0) {
                cVarL = y1.e.INSTANCE.l();
            }
            if (i15 != 0) {
                i26 = Integer.MAX_VALUE;
            } else {
                i26 = i16;
            }
            if (i18 != 0) {
                i27 = Integer.MAX_VALUE;
            } else {
                i27 = i7;
            }
            if (i20 != 0) {
                i1VarA = i1.INSTANCE.a();
            } else {
                i1VarA = i1Var;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1956591841, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
            }
            i28 = 3670016 & i10;
            if (i28 == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            objO = composerD.O();
            if (z7) {
                objO = i1VarA.b();
                composerD.I(objO);
            } else {
                objO = i1VarA.b();
                composerD.I(objO);
            }
            flowLayoutOverflowState = (FlowLayoutOverflowState) objO;
            i0VarT = t(eVarJ, mVarK, cVarL, i26, i27, flowLayoutOverflowState, composerD, (i10 >> 3) & 65534);
            if (i28 == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z11112 = z8;
            if ((29360128 & i10) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z11113 = z11112 | z9;
            if ((i10 & 458752) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z11113 | z10;
            objO2 = composerD.O();
            if (z11) {
                obj = objO2;
                ArrayList arrayList1110 = new ArrayList();
                arrayList1110.add(s1.v.c(-1192950673, true, new a(function3)));
                i1VarA.a(flowLayoutOverflowState, arrayList1110);
                composerD.I(arrayList1110);
                obj = arrayList1110;
            } else {
                obj = objO2;
                ArrayList arrayList1111 = new ArrayList();
                arrayList1111.add(s1.v.c(-1192950673, true, new a(function3)));
                i1VarA.a(flowLayoutOverflowState, arrayList1111);
                composerD.I(arrayList1111);
                obj = arrayList1111;
            }
            obj = objO2;
            Function2<Composer, Integer, Unit> function2A16 = u2.w.a((List) obj);
            zChanged = composerD.changed(i0VarT);
            objO3 = composerD.O();
            if (zChanged) {
                objO3 = u2.k0.a(i0VarT);
                composerD.I(objO3);
            } else {
                objO3 = u2.k0.a(i0VarT);
                composerD.I(objO3);
            }
            u2.d0 d0Var16 = (u2.d0) objO3;
            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            p008k1.c0 c0VarI16 = composerD.i();
            Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifier3);
            w2.g.Companion aVar16 = w2.g.INSTANCE;
            Modifier modifier19 = modifier3;
            function0A = aVar16.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = p008k1.q3.a(composerD);
            p008k1.q3.b(composerA, d0Var16, aVar16.e());
            p008k1.q3.b(composerA, c0VarI16, aVar16.g());
            function2B = aVar16.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            p008k1.q3.b(composerA, modifierE16, aVar16.f());
            function2A16.invoke(composerD, 0);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer2 = composerD;
            mVar2 = mVarK;
            i23 = i26;
            i24 = i27;
            modifier2 = modifier19;
            i1Var2 = i1VarA;
            eVar3 = eVarJ;
        } else {
            composerD.r();
            modifier2 = modifier;
            mVar2 = mVar;
            eVar3 = eVar2;
            composer2 = composerD;
            i23 = i16;
            i24 = i7;
            i1Var2 = i1Var;
        }
        cVar2 = cVarL;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.t0
                public final Object invoke(Object obj2, Object obj3) {
                    return x0.h(modifier2, eVar3, mVar2, cVar2, i23, i24, i1Var2, function3, i8, i9, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0166  */
    /* JADX WARN: Code duplicated, block: B:110:0x0170  */
    /* JADX WARN: Code duplicated, block: B:113:0x0183  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0117  */
    /* JADX WARN: Code duplicated, block: B:98:0x011f  */
    public static final void g(Modifier modifier, i.e eVar, i.m mVar, y1.e.c cVar, int i6, int i7, final Function3<? super j1, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i8, final int i9) {
        Modifier modifier2;
        int i10;
        i.e eVar2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z6;
        Composer composer2;
        final y1.e.c cVar2;
        final Modifier modifier3;
        final i.e eVar3;
        final int i22;
        final i.m mVar2;
        final int i23;
        p008k1.d3 d3VarF;
        Modifier modifier4;
        int i24;
        i.e eVarJ;
        i.m mVarK;
        int i25;
        y1.e.c cVarL;
        int i26;
        Composer composerD = composer.D(-1303174015);
        int i27 = i9 & 1;
        if (i27 != 0) {
            i10 = i8 | 6;
            modifier2 = modifier;
        } else if ((i8 & 6) == 0) {
            modifier2 = modifier;
            i10 = (composerD.changed(modifier2) ? 4 : 2) | i8;
        } else {
            modifier2 = modifier;
            i10 = i8;
        }
        int i28 = i9 & 2;
        if (i28 == 0) {
            if ((i8 & 48) == 0) {
                eVar2 = eVar;
                i10 |= composerD.changed(eVar2) ? 32 : 16;
            }
            i11 = i9 & 4;
            if (i11 != 0) {
                if ((i8 & 384) == 0) {
                    if (composerD.changed(mVar)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i10 |= i12;
                }
                i13 = i9 & 8;
                if (i13 != 0) {
                    if ((i8 & 3072) == 0) {
                        if (composerD.changed(cVar)) {
                            i14 = 2048;
                        } else {
                            i14 = 1024;
                        }
                        i10 |= i14;
                    }
                    i15 = i9 & 16;
                    if (i15 != 0) {
                        if ((i8 & 24576) == 0) {
                            i16 = i6;
                            if (composerD.z(i16)) {
                                i17 = 16384;
                            } else {
                                i17 = 8192;
                            }
                            i10 |= i17;
                        }
                        i18 = i9 & 32;
                        if (i18 != 0) {
                            if ((196608 & i8) == 0) {
                                i19 = i7;
                                if (composerD.z(i19)) {
                                    i20 = 131072;
                                } else {
                                    i20 = 65536;
                                }
                                i10 |= i20;
                            }
                            if ((i9 & 64) != 0) {
                                i10 |= 1572864;
                            } else if ((i8 & 1572864) == 0) {
                                if (composerD.R(function3)) {
                                    i21 = 1048576;
                                } else {
                                    i21 = 524288;
                                }
                                i10 |= i21;
                            }
                            if ((i10 & 599187) != 599186) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerD.g(z6, i10 & 1)) {
                                if (i27 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (i28 != 0) {
                                    eVarJ = i.f3440a.j();
                                    i24 = i13;
                                } else {
                                    i24 = i13;
                                    eVarJ = eVar2;
                                }
                                if (i11 != 0) {
                                    mVarK = i.f3440a.k();
                                } else {
                                    mVarK = mVar;
                                }
                                if (i24 != 0) {
                                    cVarL = y1.e.INSTANCE.l();
                                    i25 = i15;
                                } else {
                                    i25 = i15;
                                    cVarL = cVar;
                                }
                                if (i25 != 0) {
                                    i16 = Integer.MAX_VALUE;
                                }
                                if (i18 != 0) {
                                    i26 = Integer.MAX_VALUE;
                                } else {
                                    i26 = i19;
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                                }
                                composer2 = composerD;
                                f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier4;
                                eVar3 = eVarJ;
                                mVar2 = mVarK;
                                cVar2 = cVarL;
                                i22 = i26;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                cVar2 = cVar;
                                modifier3 = modifier2;
                                eVar3 = eVar2;
                                i22 = i19;
                                mVar2 = mVar;
                            }
                            i23 = i16;
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                                    public final Object invoke(Object obj, Object obj2) {
                                        return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i10 |= 196608;
                        i19 = i7;
                        if ((i9 & 64) != 0) {
                            i10 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i10 |= i21;
                        }
                        if ((i10 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i10 & 1)) {
                            if (i27 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i28 != 0) {
                                eVarJ = i.f3440a.j();
                                i24 = i13;
                            } else {
                                i24 = i13;
                                eVarJ = eVar2;
                            }
                            if (i11 != 0) {
                                mVarK = i.f3440a.k();
                            } else {
                                mVarK = mVar;
                            }
                            if (i24 != 0) {
                                cVarL = y1.e.INSTANCE.l();
                                i25 = i15;
                            } else {
                                i25 = i15;
                                cVarL = cVar;
                            }
                            if (i25 != 0) {
                                i16 = Integer.MAX_VALUE;
                            }
                            if (i18 != 0) {
                                i26 = Integer.MAX_VALUE;
                            } else {
                                i26 = i19;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                            }
                            composer2 = composerD;
                            f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                            eVar3 = eVarJ;
                            mVar2 = mVarK;
                            cVar2 = cVarL;
                            i22 = i26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            cVar2 = cVar;
                            modifier3 = modifier2;
                            eVar3 = eVar2;
                            i22 = i19;
                            mVar2 = mVar;
                        }
                        i23 = i16;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                                public final Object invoke(Object obj, Object obj2) {
                                    return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 24576;
                    i16 = i6;
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        if ((196608 & i8) == 0) {
                            i19 = i7;
                            if (composerD.z(i19)) {
                                i20 = 131072;
                            } else {
                                i20 = 65536;
                            }
                            i10 |= i20;
                        }
                        if ((i9 & 64) != 0) {
                            i10 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i10 |= i21;
                        }
                        if ((i10 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i10 & 1)) {
                            if (i27 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i28 != 0) {
                                eVarJ = i.f3440a.j();
                                i24 = i13;
                            } else {
                                i24 = i13;
                                eVarJ = eVar2;
                            }
                            if (i11 != 0) {
                                mVarK = i.f3440a.k();
                            } else {
                                mVarK = mVar;
                            }
                            if (i24 != 0) {
                                cVarL = y1.e.INSTANCE.l();
                                i25 = i15;
                            } else {
                                i25 = i15;
                                cVarL = cVar;
                            }
                            if (i25 != 0) {
                                i16 = Integer.MAX_VALUE;
                            }
                            if (i18 != 0) {
                                i26 = Integer.MAX_VALUE;
                            } else {
                                i26 = i19;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                            }
                            composer2 = composerD;
                            f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                            eVar3 = eVarJ;
                            mVar2 = mVarK;
                            cVar2 = cVarL;
                            i22 = i26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            cVar2 = cVar;
                            modifier3 = modifier2;
                            eVar3 = eVar2;
                            i22 = i19;
                            mVar2 = mVar;
                        }
                        i23 = i16;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                                public final Object invoke(Object obj, Object obj2) {
                                    return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 196608;
                    i19 = i7;
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 3072;
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        i16 = i6;
                        if (composerD.z(i16)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i10 |= i17;
                    }
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        if ((196608 & i8) == 0) {
                            i19 = i7;
                            if (composerD.z(i19)) {
                                i20 = 131072;
                            } else {
                                i20 = 65536;
                            }
                            i10 |= i20;
                        }
                        if ((i9 & 64) != 0) {
                            i10 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i10 |= i21;
                        }
                        if ((i10 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i10 & 1)) {
                            if (i27 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i28 != 0) {
                                eVarJ = i.f3440a.j();
                                i24 = i13;
                            } else {
                                i24 = i13;
                                eVarJ = eVar2;
                            }
                            if (i11 != 0) {
                                mVarK = i.f3440a.k();
                            } else {
                                mVarK = mVar;
                            }
                            if (i24 != 0) {
                                cVarL = y1.e.INSTANCE.l();
                                i25 = i15;
                            } else {
                                i25 = i15;
                                cVarL = cVar;
                            }
                            if (i25 != 0) {
                                i16 = Integer.MAX_VALUE;
                            }
                            if (i18 != 0) {
                                i26 = Integer.MAX_VALUE;
                            } else {
                                i26 = i19;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                            }
                            composer2 = composerD;
                            f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                            eVar3 = eVarJ;
                            mVar2 = mVarK;
                            cVar2 = cVarL;
                            i22 = i26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            cVar2 = cVar;
                            modifier3 = modifier2;
                            eVar3 = eVar2;
                            i22 = i19;
                            mVar2 = mVar;
                        }
                        i23 = i16;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                                public final Object invoke(Object obj, Object obj2) {
                                    return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 196608;
                    i19 = i7;
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                i16 = i6;
                i18 = i9 & 32;
                if (i18 != 0) {
                    if ((196608 & i8) == 0) {
                        i19 = i7;
                        if (composerD.z(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 196608;
                i19 = i7;
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 384;
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    if (composerD.changed(cVar)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i10 |= i14;
                }
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        i16 = i6;
                        if (composerD.z(i16)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i10 |= i17;
                    }
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        if ((196608 & i8) == 0) {
                            i19 = i7;
                            if (composerD.z(i19)) {
                                i20 = 131072;
                            } else {
                                i20 = 65536;
                            }
                            i10 |= i20;
                        }
                        if ((i9 & 64) != 0) {
                            i10 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i10 |= i21;
                        }
                        if ((i10 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i10 & 1)) {
                            if (i27 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i28 != 0) {
                                eVarJ = i.f3440a.j();
                                i24 = i13;
                            } else {
                                i24 = i13;
                                eVarJ = eVar2;
                            }
                            if (i11 != 0) {
                                mVarK = i.f3440a.k();
                            } else {
                                mVarK = mVar;
                            }
                            if (i24 != 0) {
                                cVarL = y1.e.INSTANCE.l();
                                i25 = i15;
                            } else {
                                i25 = i15;
                                cVarL = cVar;
                            }
                            if (i25 != 0) {
                                i16 = Integer.MAX_VALUE;
                            }
                            if (i18 != 0) {
                                i26 = Integer.MAX_VALUE;
                            } else {
                                i26 = i19;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                            }
                            composer2 = composerD;
                            f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                            eVar3 = eVarJ;
                            mVar2 = mVarK;
                            cVar2 = cVarL;
                            i22 = i26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            cVar2 = cVar;
                            modifier3 = modifier2;
                            eVar3 = eVar2;
                            i22 = i19;
                            mVar2 = mVar;
                        }
                        i23 = i16;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                                public final Object invoke(Object obj, Object obj2) {
                                    return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 196608;
                    i19 = i7;
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                i16 = i6;
                i18 = i9 & 32;
                if (i18 != 0) {
                    if ((196608 & i8) == 0) {
                        i19 = i7;
                        if (composerD.z(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 196608;
                i19 = i7;
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    i16 = i6;
                    if (composerD.z(i16)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 32;
                if (i18 != 0) {
                    if ((196608 & i8) == 0) {
                        i19 = i7;
                        if (composerD.z(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 196608;
                i19 = i7;
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            i16 = i6;
            i18 = i9 & 32;
            if (i18 != 0) {
                if ((196608 & i8) == 0) {
                    i19 = i7;
                    if (composerD.z(i19)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i10 |= i20;
                }
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 196608;
            i19 = i7;
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i10 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i27 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i28 != 0) {
                    eVarJ = i.f3440a.j();
                    i24 = i13;
                } else {
                    i24 = i13;
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                } else {
                    mVarK = mVar;
                }
                if (i24 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                    i25 = i15;
                } else {
                    i25 = i15;
                    cVarL = cVar;
                }
                if (i25 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i19;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                }
                composer2 = composerD;
                f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                eVar3 = eVarJ;
                mVar2 = mVarK;
                cVar2 = cVarL;
                i22 = i26;
            } else {
                composer2 = composerD;
                composer2.r();
                cVar2 = cVar;
                modifier3 = modifier2;
                eVar3 = eVar2;
                i22 = i19;
                mVar2 = mVar;
            }
            i23 = i16;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 48;
        eVar2 = eVar;
        i11 = i9 & 4;
        if (i11 != 0) {
            if ((i8 & 384) == 0) {
                if (composerD.changed(mVar)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i10 |= i12;
            }
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    if (composerD.changed(cVar)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i10 |= i14;
                }
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        i16 = i6;
                        if (composerD.z(i16)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i10 |= i17;
                    }
                    i18 = i9 & 32;
                    if (i18 != 0) {
                        if ((196608 & i8) == 0) {
                            i19 = i7;
                            if (composerD.z(i19)) {
                                i20 = 131072;
                            } else {
                                i20 = 65536;
                            }
                            i10 |= i20;
                        }
                        if ((i9 & 64) != 0) {
                            i10 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 1048576;
                            } else {
                                i21 = 524288;
                            }
                            i10 |= i21;
                        }
                        if ((i10 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i10 & 1)) {
                            if (i27 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i28 != 0) {
                                eVarJ = i.f3440a.j();
                                i24 = i13;
                            } else {
                                i24 = i13;
                                eVarJ = eVar2;
                            }
                            if (i11 != 0) {
                                mVarK = i.f3440a.k();
                            } else {
                                mVarK = mVar;
                            }
                            if (i24 != 0) {
                                cVarL = y1.e.INSTANCE.l();
                                i25 = i15;
                            } else {
                                i25 = i15;
                                cVarL = cVar;
                            }
                            if (i25 != 0) {
                                i16 = Integer.MAX_VALUE;
                            }
                            if (i18 != 0) {
                                i26 = Integer.MAX_VALUE;
                            } else {
                                i26 = i19;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                            }
                            composer2 = composerD;
                            f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier4;
                            eVar3 = eVarJ;
                            mVar2 = mVarK;
                            cVar2 = cVarL;
                            i22 = i26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            cVar2 = cVar;
                            modifier3 = modifier2;
                            eVar3 = eVar2;
                            i22 = i19;
                            mVar2 = mVar;
                        }
                        i23 = i16;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                                public final Object invoke(Object obj, Object obj2) {
                                    return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 196608;
                    i19 = i7;
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                i16 = i6;
                i18 = i9 & 32;
                if (i18 != 0) {
                    if ((196608 & i8) == 0) {
                        i19 = i7;
                        if (composerD.z(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 196608;
                i19 = i7;
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    i16 = i6;
                    if (composerD.z(i16)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 32;
                if (i18 != 0) {
                    if ((196608 & i8) == 0) {
                        i19 = i7;
                        if (composerD.z(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 196608;
                i19 = i7;
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            i16 = i6;
            i18 = i9 & 32;
            if (i18 != 0) {
                if ((196608 & i8) == 0) {
                    i19 = i7;
                    if (composerD.z(i19)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i10 |= i20;
                }
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 196608;
            i19 = i7;
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i10 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i27 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i28 != 0) {
                    eVarJ = i.f3440a.j();
                    i24 = i13;
                } else {
                    i24 = i13;
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                } else {
                    mVarK = mVar;
                }
                if (i24 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                    i25 = i15;
                } else {
                    i25 = i15;
                    cVarL = cVar;
                }
                if (i25 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i19;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                }
                composer2 = composerD;
                f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                eVar3 = eVarJ;
                mVar2 = mVarK;
                cVar2 = cVarL;
                i22 = i26;
            } else {
                composer2 = composerD;
                composer2.r();
                cVar2 = cVar;
                modifier3 = modifier2;
                eVar3 = eVar2;
                i22 = i19;
                mVar2 = mVar;
            }
            i23 = i16;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        i13 = i9 & 8;
        if (i13 != 0) {
            if ((i8 & 3072) == 0) {
                if (composerD.changed(cVar)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i10 |= i14;
            }
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    i16 = i6;
                    if (composerD.z(i16)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i10 |= i17;
                }
                i18 = i9 & 32;
                if (i18 != 0) {
                    if ((196608 & i8) == 0) {
                        i19 = i7;
                        if (composerD.z(i19)) {
                            i20 = 131072;
                        } else {
                            i20 = 65536;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 64) != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i10 & 1)) {
                        if (i27 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i28 != 0) {
                            eVarJ = i.f3440a.j();
                            i24 = i13;
                        } else {
                            i24 = i13;
                            eVarJ = eVar2;
                        }
                        if (i11 != 0) {
                            mVarK = i.f3440a.k();
                        } else {
                            mVarK = mVar;
                        }
                        if (i24 != 0) {
                            cVarL = y1.e.INSTANCE.l();
                            i25 = i15;
                        } else {
                            i25 = i15;
                            cVarL = cVar;
                        }
                        if (i25 != 0) {
                            i16 = Integer.MAX_VALUE;
                        }
                        if (i18 != 0) {
                            i26 = Integer.MAX_VALUE;
                        } else {
                            i26 = i19;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                        }
                        composer2 = composerD;
                        f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        eVar3 = eVarJ;
                        mVar2 = mVarK;
                        cVar2 = cVarL;
                        i22 = i26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        cVar2 = cVar;
                        modifier3 = modifier2;
                        eVar3 = eVar2;
                        i22 = i19;
                        mVar2 = mVar;
                    }
                    i23 = i16;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 196608;
                i19 = i7;
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            i16 = i6;
            i18 = i9 & 32;
            if (i18 != 0) {
                if ((196608 & i8) == 0) {
                    i19 = i7;
                    if (composerD.z(i19)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i10 |= i20;
                }
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 196608;
            i19 = i7;
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i10 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i27 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i28 != 0) {
                    eVarJ = i.f3440a.j();
                    i24 = i13;
                } else {
                    i24 = i13;
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                } else {
                    mVarK = mVar;
                }
                if (i24 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                    i25 = i15;
                } else {
                    i25 = i15;
                    cVarL = cVar;
                }
                if (i25 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i19;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                }
                composer2 = composerD;
                f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                eVar3 = eVarJ;
                mVar2 = mVarK;
                cVar2 = cVarL;
                i22 = i26;
            } else {
                composer2 = composerD;
                composer2.r();
                cVar2 = cVar;
                modifier3 = modifier2;
                eVar3 = eVar2;
                i22 = i19;
                mVar2 = mVar;
            }
            i23 = i16;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 3072;
        i15 = i9 & 16;
        if (i15 != 0) {
            if ((i8 & 24576) == 0) {
                i16 = i6;
                if (composerD.z(i16)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i10 |= i17;
            }
            i18 = i9 & 32;
            if (i18 != 0) {
                if ((196608 & i8) == 0) {
                    i19 = i7;
                    if (composerD.z(i19)) {
                        i20 = 131072;
                    } else {
                        i20 = 65536;
                    }
                    i10 |= i20;
                }
                if ((i9 & 64) != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i10 |= i21;
                }
                if ((i10 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i10 & 1)) {
                    if (i27 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i28 != 0) {
                        eVarJ = i.f3440a.j();
                        i24 = i13;
                    } else {
                        i24 = i13;
                        eVarJ = eVar2;
                    }
                    if (i11 != 0) {
                        mVarK = i.f3440a.k();
                    } else {
                        mVarK = mVar;
                    }
                    if (i24 != 0) {
                        cVarL = y1.e.INSTANCE.l();
                        i25 = i15;
                    } else {
                        i25 = i15;
                        cVarL = cVar;
                    }
                    if (i25 != 0) {
                        i16 = Integer.MAX_VALUE;
                    }
                    if (i18 != 0) {
                        i26 = Integer.MAX_VALUE;
                    } else {
                        i26 = i19;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                    }
                    composer2 = composerD;
                    f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    eVar3 = eVarJ;
                    mVar2 = mVarK;
                    cVar2 = cVarL;
                    i22 = i26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    cVar2 = cVar;
                    modifier3 = modifier2;
                    eVar3 = eVar2;
                    i22 = i19;
                    mVar2 = mVar;
                }
                i23 = i16;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 196608;
            i19 = i7;
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i10 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i27 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i28 != 0) {
                    eVarJ = i.f3440a.j();
                    i24 = i13;
                } else {
                    i24 = i13;
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                } else {
                    mVarK = mVar;
                }
                if (i24 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                    i25 = i15;
                } else {
                    i25 = i15;
                    cVarL = cVar;
                }
                if (i25 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i19;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                }
                composer2 = composerD;
                f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                eVar3 = eVarJ;
                mVar2 = mVarK;
                cVar2 = cVarL;
                i22 = i26;
            } else {
                composer2 = composerD;
                composer2.r();
                cVar2 = cVar;
                modifier3 = modifier2;
                eVar3 = eVar2;
                i22 = i19;
                mVar2 = mVar;
            }
            i23 = i16;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 24576;
        i16 = i6;
        i18 = i9 & 32;
        if (i18 != 0) {
            if ((196608 & i8) == 0) {
                i19 = i7;
                if (composerD.z(i19)) {
                    i20 = 131072;
                } else {
                    i20 = 65536;
                }
                i10 |= i20;
            }
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i10 |= i21;
            }
            if ((i10 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i10 & 1)) {
                if (i27 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i28 != 0) {
                    eVarJ = i.f3440a.j();
                    i24 = i13;
                } else {
                    i24 = i13;
                    eVarJ = eVar2;
                }
                if (i11 != 0) {
                    mVarK = i.f3440a.k();
                } else {
                    mVarK = mVar;
                }
                if (i24 != 0) {
                    cVarL = y1.e.INSTANCE.l();
                    i25 = i15;
                } else {
                    i25 = i15;
                    cVarL = cVar;
                }
                if (i25 != 0) {
                    i16 = Integer.MAX_VALUE;
                }
                if (i18 != 0) {
                    i26 = Integer.MAX_VALUE;
                } else {
                    i26 = i19;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                }
                composer2 = composerD;
                f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                eVar3 = eVarJ;
                mVar2 = mVarK;
                cVar2 = cVarL;
                i22 = i26;
            } else {
                composer2 = composerD;
                composer2.r();
                cVar2 = cVar;
                modifier3 = modifier2;
                eVar3 = eVar2;
                i22 = i19;
                mVar2 = mVar;
            }
            i23 = i16;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 196608;
        i19 = i7;
        if ((i9 & 64) != 0) {
            i10 |= 1572864;
        } else if ((i8 & 1572864) == 0) {
            if (composerD.R(function3)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i10 |= i21;
        }
        if ((i10 & 599187) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i10 & 1)) {
            if (i27 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i28 != 0) {
                eVarJ = i.f3440a.j();
                i24 = i13;
            } else {
                i24 = i13;
                eVarJ = eVar2;
            }
            if (i11 != 0) {
                mVarK = i.f3440a.k();
            } else {
                mVarK = mVar;
            }
            if (i24 != 0) {
                cVarL = y1.e.INSTANCE.l();
                i25 = i15;
            } else {
                i25 = i15;
                cVarL = cVar;
            }
            if (i25 != 0) {
                i16 = Integer.MAX_VALUE;
            }
            if (i18 != 0) {
                i26 = Integer.MAX_VALUE;
            } else {
                i26 = i19;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1303174015, i10, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
            }
            composer2 = composerD;
            f(modifier4, eVarJ, mVarK, cVarL, i16, i26, i1.INSTANCE.a(), function3, composer2, (i10 & 14) | 1572864 | (i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
            eVar3 = eVarJ;
            mVar2 = mVarK;
            cVar2 = cVarL;
            i22 = i26;
        } else {
            composer2 = composerD;
            composer2.r();
            cVar2 = cVar;
            modifier3 = modifier2;
            eVar3 = eVar2;
            i22 = i19;
            mVar2 = mVar;
        }
        i23 = i16;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: androidx.compose.foundation.layout.s0
                public final Object invoke(Object obj, Object obj2) {
                    return x0.i(modifier3, eVar3, mVar2, cVar2, i23, i22, function3, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Modifier modifier, i.e eVar, i.m mVar, y1.e.c cVar, int i6, int i7, i1 i1Var, Function3 function3, int i8, int i9, Composer composer, int i10) {
        f(modifier, eVar, mVar, cVar, i6, i7, i1Var, function3, composer, p008k1.k2.a(i8 | 1), i9);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, i.e eVar, i.m mVar, y1.e.c cVar, int i6, int i7, Function3 function3, int i8, int i9, Composer composer, int i10) {
        g(modifier, eVar, mVar, cVar, i6, i7, function3, composer, p008k1.k2.a(i8 | 1), i9);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final u2.e0 k(androidx.compose.ui.layout.m mVar, e1 e1Var, Iterator<? extends u2.c0> it, float f6, float f7, long j6, int i6, int i7, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i8;
        q0.a aVarA;
        androidx.collection.j0 j0Var;
        int i9;
        int i10;
        int height;
        int width;
        androidx.collection.j0 j0Var2;
        androidx.collection.o oVarA;
        int i11;
        androidx.collection.i0 i0Var;
        androidx.collection.i0 i0Var2;
        q0.a aVar;
        int i12;
        int i13;
        androidx.compose.ui.layout.m mVar2 = mVar;
        e1 e1Var2 = e1Var;
        Iterator<? extends u2.c0> it2 = it;
        m1.c cVar = new m1.c(new u2.e0[16], 0);
        int iL = u3.b.l(j6);
        int iN = u3.b.n(j6);
        int iK = u3.b.k(j6);
        androidx.collection.j0 j0VarC = androidx.collection.s.c();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(mVar2.V1(f6));
        int iCeil2 = (int) Math.ceil(mVar2.V1(f7));
        long jA = j2.a(0, iL, 0, iK);
        long jF = j2.f(j2.e(jA, 0, 0, 0, 0, 14, null), e1Var2.getIsHorizontal() ? z1.Horizontal : z1.Vertical);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c1 c1Var = it2 instanceof i0 ? new c1(0, 0, mVar2.z0(iL), mVar2.z0(iK), null) : null;
        u2.c0 c0VarU = !it2.hasNext() ? null : u(it2, c1Var);
        androidx.collection.o oVarA2 = c0VarU != null ? androidx.collection.o.a(q(c0VarU, e1Var2, jF, new Function1() { // from class: androidx.compose.foundation.layout.u0
            public final Object invoke(Object obj) {
                return x0.l(objectRef, (androidx.compose.ui.layout.v) obj);
            }
        })) : null;
        Integer numValueOf = oVarA2 != null ? Integer.valueOf(androidx.collection.o.e(oVarA2.getPackedValue())) : null;
        Integer numValueOf2 = oVarA2 != null ? Integer.valueOf(androidx.collection.o.f(oVarA2.getPackedValue())) : null;
        Integer num = numValueOf;
        u2.c0 c0Var = c0VarU;
        androidx.collection.i0 i0Var3 = new androidx.collection.i0(0, 1, null);
        androidx.collection.i0 i0Var4 = new androidx.collection.i0(0, 1, null);
        androidx.collection.k0 k0VarB = androidx.collection.u.b();
        c1 c1Var2 = c1Var;
        q0 q0Var = new q0(i6, flowLayoutOverflowState, j6, i7, iCeil, iCeil2, null);
        int i14 = iCeil;
        q0.b bVarB = q0Var.b(it2.hasNext(), 0, androidx.collection.o.b(iL, iK), oVarA2, 0, 0, 0, false, false);
        if (bVarB.getIsLastItemInContainer()) {
            aVarA = q0Var.a(bVarB, oVarA2 != null, -1, 0, iL, 0);
            i8 = iL;
        } else {
            i8 = iL;
            aVarA = null;
        }
        Integer numValueOf3 = num;
        q0.a aVar2 = aVarA;
        androidx.collection.i0 i0Var5 = i0Var3;
        int i15 = 0;
        int i16 = 0;
        boolean z6 = false;
        int i17 = 0;
        q0.b bVar = bVarB;
        u2.c0 c0VarU2 = c0Var;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = i8;
        int i22 = iN;
        androidx.collection.k0 k0Var = k0VarB;
        int i23 = iK;
        while (!bVar.getIsLastItemInContainer() && c0VarU2 != null) {
            Intrinsics.checkNotNull(numValueOf3);
            int iIntValue = numValueOf3.intValue();
            Intrinsics.checkNotNull(numValueOf2);
            androidx.collection.i0 i0Var6 = i0Var4;
            int i24 = i8;
            int i25 = i16 + iIntValue;
            int iMax = Math.max(i19, numValueOf2.intValue());
            int i26 = i21 - iIntValue;
            int i27 = i15 + 1;
            int i28 = i22;
            flowLayoutOverflowState.i(i27);
            arrayList.add(c0VarU2);
            j0VarC.r(i15, objectRef.element);
            Object objE = c0VarU2.getParentData();
            RowColumnParentData rowColumnParentData = objE instanceof RowColumnParentData ? (RowColumnParentData) objE : null;
            if (rowColumnParentData != null) {
                rowColumnParentData.c();
            }
            int i29 = i27 - i20;
            boolean z7 = i29 < i6;
            if (c1Var2 != null) {
                int i30 = z7 ? i18 : i18 + 1;
                int i31 = z7 ? i29 : 0;
                if (z7) {
                    int i32 = i26 - i14;
                    i12 = i32 < 0 ? 0 : i32;
                } else {
                    i12 = i24;
                }
                float fZ0 = mVar2.z0(i12);
                if (z7) {
                    j0Var2 = j0VarC;
                    i13 = i23;
                } else {
                    int i33 = (i23 - iMax) - iCeil2;
                    j0Var2 = j0VarC;
                    i13 = i33 < 0 ? 0 : i33;
                }
                c1Var2.a(i30, i31, fZ0, mVar2.z0(i13));
                Unit unit = Unit.INSTANCE;
            } else {
                i29 = i29;
                j0Var2 = j0VarC;
            }
            c0VarU2 = !it2.hasNext() ? null : u(it2, c1Var2);
            objectRef.element = null;
            androidx.collection.o oVarA3 = c0VarU2 != null ? androidx.collection.o.a(q(c0VarU2, e1Var2, jF, new Function1() { // from class: androidx.compose.foundation.layout.v0
                public final Object invoke(Object obj) {
                    return x0.m(objectRef, (androidx.compose.ui.layout.v) obj);
                }
            })) : null;
            Integer numValueOf4 = oVarA3 != null ? Integer.valueOf(androidx.collection.o.e(oVarA3.getPackedValue()) + i14) : null;
            numValueOf2 = oVarA3 != null ? Integer.valueOf(androidx.collection.o.f(oVarA3.getPackedValue())) : null;
            boolean zHasNext = it2.hasNext();
            int i34 = i18;
            long jB = androidx.collection.o.b(i26, i23);
            if (oVarA3 == null) {
                oVarA = null;
            } else {
                Intrinsics.checkNotNull(numValueOf4);
                int iIntValue2 = numValueOf4.intValue();
                Intrinsics.checkNotNull(numValueOf2);
                oVarA = androidx.collection.o.a(androidx.collection.o.b(iIntValue2, numValueOf2.intValue()));
            }
            q0.b bVarB2 = q0Var.b(zHasNext, i29, jB, oVarA, i34, i17, iMax, false, false);
            if (bVarB2.getIsLastItemInLine()) {
                int iMin = Math.min(Math.max(i28, i25), i24);
                int i35 = i17 + iMax;
                q0.a aVarA2 = q0Var.a(bVarB2, oVarA3 != null, i34, i35, i26, i29);
                i0Var = i0Var6;
                i0Var.k(iMax);
                androidx.collection.k0 k0Var2 = k0Var;
                if (z6) {
                    k0Var2.r(i34);
                }
                int i36 = (iK - i35) - iCeil2;
                k0Var = k0Var2;
                i0Var2 = i0Var5;
                i0Var2.k(i27);
                i18 = i34 + 1;
                i17 = i35 + iCeil2;
                i24 = i24;
                i20 = i27;
                numValueOf3 = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - i14) : null;
                i25 = 0;
                z6 = false;
                i11 = 0;
                i22 = iMin;
                aVar = aVarA2;
                i23 = i36;
                i21 = i24;
            } else {
                i11 = iMax;
                i0Var = i0Var6;
                i0Var2 = i0Var5;
                numValueOf3 = numValueOf4;
                i21 = i26;
                i18 = i34;
                i22 = i28;
                aVar = aVar2;
            }
            i0Var5 = i0Var2;
            aVar2 = aVar;
            k0Var = k0Var;
            i15 = i27;
            bVar = bVarB2;
            i19 = i11;
            it2 = it;
            i0Var4 = i0Var;
            j0VarC = j0Var2;
            i16 = i25;
            i8 = i24;
        }
        androidx.collection.j0 j0Var3 = j0VarC;
        androidx.collection.i0 i0Var7 = i0Var4;
        int i37 = i22;
        androidx.collection.i0 i0Var8 = i0Var5;
        androidx.collection.k0 k0Var3 = k0Var;
        if (aVar2 != null) {
            arrayList.add(aVar2.getEllipsis());
            j0Var = j0Var3;
            j0Var.r(arrayList.size() - 1, aVar2.getPlaceable());
            int i38 = i0Var8._size - 1;
            if (aVar2.getPlaceEllipsisOnLastContentLine()) {
                int i39 = i0Var8._size - 1;
                i0Var7.r(i38, Math.max(i0Var7.e(i38), androidx.collection.o.f(aVar2.getEllipsisSize())));
                i0Var8.r(i39, i0Var8.i() + 1);
                Unit unit2 = Unit.INSTANCE;
            } else {
                i0Var7.k(androidx.collection.o.f(aVar2.getEllipsisSize()));
                i0Var8.k(i0Var8.i() + 1);
            }
        } else {
            j0Var = j0Var3;
        }
        int size = arrayList.size();
        androidx.compose.ui.layout.v[] vVarArr = new androidx.compose.ui.layout.v[size];
        for (int i40 = 0; i40 < size; i40++) {
            vVarArr[i40] = j0Var.b(i40);
        }
        int i41 = i0Var8._size;
        int[] iArr = new int[i41];
        int[] iArr2 = new int[i41];
        int[] iArr3 = i0Var8.content;
        int iMax2 = i37;
        int i42 = 0;
        int i43 = 0;
        int i44 = 0;
        while (i43 < i41) {
            int i45 = iArr3[i43];
            int iE = i0Var7.e(i43);
            if (!k0Var3.a(i43)) {
                iE = u3.b.k(jA) == Integer.MAX_VALUE ? Integer.MAX_VALUE : u3.b.k(jA) - i44;
            }
            androidx.collection.k0 k0Var4 = k0Var3;
            androidx.collection.i0 i0Var9 = i0Var7;
            int i46 = iE;
            e1 e1Var3 = e1Var2;
            ArrayList arrayList2 = arrayList;
            int i47 = i14;
            u2.e0 e0VarA = z2.a(e1Var3, iMax2, u3.b.m(jA), u3.b.l(jA), i46, i47, mVar2, arrayList2, vVarArr, i42, i45, iArr, i43);
            if (e1Var.getIsHorizontal()) {
                height = e0VarA.getWidth();
                width = e0VarA.getHeight();
            } else {
                height = e0VarA.getHeight();
                width = e0VarA.getWidth();
            }
            iArr2[i43] = width;
            i44 += width;
            iMax2 = Math.max(iMax2, height);
            cVar.c(e0VarA);
            i43++;
            arrayList = arrayList2;
            i42 = i45;
            i0Var7 = i0Var9;
            i14 = i47;
            k0Var3 = k0Var4;
            mVar2 = mVar;
            e1Var2 = e1Var;
        }
        if (cVar.getSize() == 0) {
            i9 = 0;
            i10 = 0;
        } else {
            i9 = iMax2;
            i10 = i44;
        }
        return r(mVar, j6, i9, i10, iArr2, cVar, e1Var, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Ref.ObjectRef objectRef, androidx.compose.ui.layout.v vVar) {
        objectRef.element = vVar;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Ref.ObjectRef objectRef, androidx.compose.ui.layout.v vVar) {
        objectRef.element = vVar;
        return Unit.INSTANCE;
    }

    public static final int n(u2.n nVar, boolean z6, int i6) {
        return z6 ? nVar.a0(i6) : nVar.k0(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long o(List<? extends u2.n> list, int[] iArr, int[] iArr2, int i6, int i7, int i8, int i9, int i10, FlowLayoutOverflowState flowLayoutOverflowState) throws NoWhenBranchMatchedException {
        if (list.isEmpty()) {
            return androidx.collection.o.b(0, 0);
        }
        q0 q0Var = new q0(i9, flowLayoutOverflowState, j2.a(0, i6, 0, Integer.MAX_VALUE), i10, i7, i8, null);
        u2.n nVar = (u2.n) CollectionsKt.getOrNull(list, 0);
        int i11 = nVar != null ? iArr2[0] : 0;
        int i12 = nVar != null ? iArr[0] : 0;
        int i13 = 0;
        if (q0Var.b(list.size() > 1, 0, androidx.collection.o.b(i6, Integer.MAX_VALUE), nVar == null ? null : androidx.collection.o.a(androidx.collection.o.b(i12, i11)), 0, 0, 0, false, false).getIsLastItemInContainer()) {
            androidx.collection.o oVarD = flowLayoutOverflowState.d(nVar != null, 0, 0);
            return androidx.collection.o.b(oVarD != null ? androidx.collection.o.f(oVarD.getPackedValue()) : 0, 0);
        }
        int size = list.size();
        int i14 = i6;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i15 < size) {
            int i20 = i14 - i12;
            int i21 = i15 + 1;
            int iMax = Math.max(i19, i11);
            u2.n nVar2 = (u2.n) CollectionsKt.getOrNull(list, i21);
            int i22 = nVar2 != null ? iArr2[i21] : 0;
            int i23 = nVar2 != null ? iArr[i21] + i7 : 0;
            int i24 = i21 - i17;
            int i25 = i18;
            int i26 = i22;
            int i27 = i23;
            q0.b bVarB = q0Var.b(i15 + 2 < list.size(), i24, androidx.collection.o.b(i20, Integer.MAX_VALUE), nVar2 == null ? null : androidx.collection.o.a(androidx.collection.o.b(i23, i22)), i25, i13, iMax, false, false);
            if (bVarB.getIsLastItemInLine()) {
                int iF = i13 + iMax + i8;
                q0.a aVarA = q0Var.a(bVarB, nVar2 != null, i25, iF, i20, i24);
                int i28 = i27 - i7;
                i18 = i25 + 1;
                if (bVarB.getIsLastItemInContainer()) {
                    if (aVarA != null) {
                        long ellipsisSize = aVarA.getEllipsisSize();
                        if (!aVarA.getPlaceEllipsisOnLastContentLine()) {
                            iF += androidx.collection.o.f(ellipsisSize) + i8;
                        }
                    }
                    i13 = iF;
                    i16 = i21;
                    break;
                }
                i19 = 0;
                i13 = iF;
                i12 = i28;
                i17 = i21;
                i14 = i6;
            } else {
                i14 = i20;
                i18 = i25;
                i19 = iMax;
                i12 = i27;
            }
            i15 = i21;
            i16 = i15;
            i11 = i26;
        }
        return androidx.collection.o.b(i13 - i8, i16);
    }

    public static final int p(u2.n nVar, boolean z6, int i6) {
        return z6 ? nVar.k0(i6) : nVar.a0(i6);
    }

    public static final long q(u2.c0 c0Var, e1 e1Var, long j6, Function1<? super androidx.compose.ui.layout.v, Unit> function1) {
        if (x2.e(x2.d(c0Var)) != 0.0f) {
            int iP = p(c0Var, e1Var.getIsHorizontal(), Integer.MAX_VALUE);
            return androidx.collection.o.b(iP, n(c0Var, e1Var.getIsHorizontal(), iP));
        }
        RowColumnParentData rowColumnParentDataD = x2.d(c0Var);
        if (rowColumnParentDataD != null) {
            rowColumnParentDataD.c();
        }
        androidx.compose.ui.layout.v vVarN0 = c0Var.n0(j6);
        function1.invoke(vVarN0);
        return androidx.collection.o.b(e1Var.k(vVarN0), e1Var.g(vVarN0));
    }

    public static final u2.e0 r(androidx.compose.ui.layout.m mVar, long j6, int i6, int i7, int[] iArr, final m1.c<u2.e0> cVar, e1 e1Var, int[] iArr2) {
        int iK;
        int i8;
        int i9;
        boolean zH = e1Var.getIsHorizontal();
        i.m mVarO = e1Var.getVerticalArrangement();
        i.e eVarR = e1Var.getHorizontalArrangement();
        if (zH) {
            int iO1 = i7 + (mVar.o1(mVarO.getSpacing()) * (cVar.getSize() - 1));
            int iM = u3.b.m(j6);
            iK = u3.b.k(j6);
            if (iO1 < iM) {
                iO1 = iM;
            }
            if (iO1 <= iK) {
                iK = iO1;
            }
            mVarO.b(mVar, iK, iArr, iArr2);
        } else {
            int iO2 = i7 + (mVar.o1(eVarR.getSpacing()) * (cVar.getSize() - 1));
            int iM2 = u3.b.m(j6);
            int iK2 = u3.b.k(j6);
            if (iO2 < iM2) {
                iO2 = iM2;
            }
            int i10 = iO2 > iK2 ? iK2 : iO2;
            eVarR.c(mVar, i10, iArr, mVar.getLayoutDirection(), iArr2);
            iK = i10;
        }
        int iN = u3.b.n(j6);
        int iL = u3.b.l(j6);
        if (i6 < iN) {
            i6 = iN;
        }
        if (i6 <= iL) {
            iL = i6;
        }
        if (zH) {
            i9 = iL;
            i8 = iK;
        } else {
            i8 = iL;
            i9 = iK;
        }
        return androidx.compose.ui.layout.m.q1(mVar, i9, i8, null, new Function1() { // from class: androidx.compose.foundation.layout.w0
            public final Object invoke(Object obj) {
                return x0.s(cVar, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(m1.c cVar, androidx.compose.ui.layout.v.a aVar) {
        Object[] objArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            ((u2.e0) objArr[i6]).s();
        }
        return Unit.INSTANCE;
    }

    public static final u2.i0 t(i.e eVar, i.m mVar, y1.e.c cVar, int i6, int i7, FlowLayoutOverflowState flowLayoutOverflowState, Composer composer, int i8) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-2010142641, i8, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:470)");
        }
        boolean zChanged = ((((i8 & 14) ^ 6) > 4 && composer.changed(eVar)) || (i8 & 6) == 4) | ((((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(mVar)) || (i8 & 48) == 32) | ((((i8 & 896) ^ 384) > 256 && composer.changed(cVar)) || (i8 & 384) == 256) | ((((i8 & 7168) ^ 3072) > 2048 && composer.z(i6)) || (i8 & 3072) == 2048) | ((((57344 & i8) ^ 24576) > 16384 && composer.z(i7)) || (i8 & 24576) == 16384) | composer.changed(flowLayoutOverflowState);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            FlowMeasurePolicy h1Var = new FlowMeasurePolicy(true, eVar, mVar, eVar.getSpacing(), j0.INSTANCE.b(cVar), mVar.getSpacing(), i6, i7, flowLayoutOverflowState, null);
            composer.I(h1Var);
            objO = h1Var;
        }
        FlowMeasurePolicy h1Var2 = (FlowMeasurePolicy) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return h1Var2;
    }

    private static final u2.c0 u(Iterator<? extends u2.c0> it, c1 c1Var) {
        try {
            if (!(it instanceof i0)) {
                return it.next();
            }
            Intrinsics.checkNotNull(c1Var);
            return ((i0) it).b(c1Var);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }
}
