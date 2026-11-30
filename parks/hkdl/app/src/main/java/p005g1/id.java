package p005g1;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import com.baidu.location.LocationConst;
import g3.TextStyle;
import j1.q0;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p008k1.b0;
import p008k1.d3;
import p008k1.g;
import p008k1.h2;
import p008k1.k2;
import p008k1.q3;
import u2.c0;
import u2.d0;
import u2.e0;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0087\u0001\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ag\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aS\u0010\u001a\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aU\u0010\u001e\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001e\u0010\u001b\"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!\"\u0014\u0010&\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!\"\u0014\u0010(\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!\"\u0014\u0010)\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!\"\u0014\u0010+\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!\"\u0014\u0010,\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!\"\u0014\u0010.\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010!¨\u0006/"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "action", "dismissAction", "", "actionOnNewLine", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "actionContentColor", "dismissActionContentColor", "content", "i", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/x1;JJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lg1/rc;", "snackbarData", "actionColor", "j", "(Lg1/rc;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/x1;JJJJJLandroidx/compose/runtime/Composer;II)V", "text", "Lg3/z2;", "actionTextStyle", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lg3/z2;JJLandroidx/compose/runtime/Composer;I)V", "actionTextColor", "dismissActionColor", "g", "Lu3/h;", "a", "F", "ContainerMaxWidth", "b", "HeightToFirstLine", "c", "HorizontalSpacing", "d", "HorizontalSpacingButtonSide", "SeparateButtonExtraY", "f", "SnackbarVerticalPadding", "TextEndExtraSpacing", "h", "LongButtonVerticalOffset", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n113#2:446\n113#2:525\n113#2:613\n113#2:773\n113#2:774\n113#2:775\n113#2:776\n113#2:777\n113#2:778\n113#2:779\n113#2:780\n87#3:447\n84#3,9:448\n94#3:612\n79#4,6:457\n86#4,3:472\n89#4,2:481\n79#4,6:494\n86#4,3:509\n89#4,2:518\n93#4:523\n79#4,6:536\n86#4,3:551\n89#4,2:560\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n93#4:607\n93#4:611\n79#4,6:620\n86#4,3:635\n89#4,2:644\n79#4,6:657\n86#4,3:672\n89#4,2:681\n93#4:686\n79#4,6:698\n86#4,3:713\n89#4,2:722\n93#4:727\n79#4,6:739\n86#4,3:754\n89#4,2:763\n93#4:768\n93#4:772\n347#5,9:463\n356#5:483\n347#5,9:500\n356#5,3:520\n347#5,9:542\n356#5:562\n347#5,9:580\n356#5,3:600\n357#5,2:605\n357#5,2:609\n347#5,9:626\n356#5:646\n347#5,9:663\n356#5,3:683\n347#5,9:704\n356#5,3:724\n347#5,9:745\n356#5,3:765\n357#5,2:770\n4206#6,6:475\n4206#6,6:512\n4206#6,6:554\n4206#6,6:592\n4206#6,6:638\n4206#6,6:675\n4206#6,6:716\n4206#6,6:757\n70#7:484\n67#7,9:485\n77#7:524\n70#7:526\n67#7,9:527\n77#7:608\n70#7:647\n67#7,9:648\n77#7:687\n70#7:688\n67#7,9:689\n77#7:728\n70#7:729\n67#7,9:730\n77#7:769\n99#8:563\n95#8,10:564\n106#8:604\n1282#9,6:614\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt\n*L\n238#1:446\n277#1:525\n332#1:613\n437#1:773\n438#1:774\n439#1:775\n440#1:776\n441#1:777\n442#1:778\n443#1:779\n444#1:780\n260#1:447\n260#1:448,9\n260#1:612\n260#1:457,6\n260#1:472,3\n260#1:481,2\n268#1:494,6\n268#1:509,3\n268#1:518,2\n268#1:523\n275#1:536,6\n275#1:551,3\n275#1:560,2\n279#1:574,6\n279#1:589,3\n279#1:598,2\n279#1:603\n275#1:607\n260#1:611\n308#1:620,6\n308#1:635,3\n308#1:644,2\n310#1:657,6\n310#1:672,3\n310#1:681,2\n310#1:686\n312#1:698,6\n312#1:713,3\n312#1:722,2\n312#1:727\n321#1:739,6\n321#1:754,3\n321#1:763,2\n321#1:768\n308#1:772\n260#1:463,9\n260#1:483\n268#1:500,9\n268#1:520,3\n275#1:542,9\n275#1:562\n279#1:580,9\n279#1:600,3\n275#1:605,2\n260#1:609,2\n308#1:626,9\n308#1:646\n310#1:663,9\n310#1:683,3\n312#1:704,9\n312#1:724,3\n321#1:745,9\n321#1:765,3\n308#1:770,2\n260#1:475,6\n268#1:512,6\n275#1:554,6\n279#1:592,6\n308#1:638,6\n310#1:675,6\n312#1:716,6\n321#1:757,6\n268#1:484\n268#1:485,9\n268#1:524\n275#1:526\n275#1:527,9\n275#1:608\n310#1:647\n310#1:648,9\n310#1:687\n312#1:688\n312#1:689,9\n312#1:728\n321#1:729\n321#1:730,9\n321#1:769\n279#1:563\n279#1:564,10\n279#1:604\n334#1:614,6\n*E\n"})
public final class id {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13592d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f13595g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13589a = h.h(600);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13590b = h.h(30);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13591c = h.h(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f13593e = h.h(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f13594f = h.h(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f13596h = h.h(12);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n117#2,2:446\n34#2,6:448\n119#2:454\n117#2,2:455\n34#2,6:457\n119#2:463\n563#2,2:464\n34#2,6:466\n565#2:472\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n*L\n337#1:446,2\n337#1:448,6\n337#1:454\n339#1:455,2\n339#1:457,6\n339#1:463\n350#1:464,2\n350#1:466,6\n350#1:472\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f13598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f13599c;

        a(String str, String str2, String str3) {
            this.f13597a = str;
            this.f13598b = str2;
            this.f13599c = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v vVar, int i6, v vVar2, int i7, int i8, v vVar3, int i9, int i10, v.a aVar) {
            v.a.R(aVar, vVar, 0, i6, 0.0f, 4, null);
            if (vVar2 != null) {
                v.a.R(aVar, vVar2, i7, i8, 0.0f, 4, null);
            }
            if (vVar3 != null) {
                v.a.R(aVar, vVar3, i9, i10, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Code duplicated, block: B:60:0x0127 A[PHI: r3 r5
  0x0127: PHI (r3v8 int) = (r3v7 int), (r3v16 int), (r3v16 int) binds: [B:63:0x014a, B:56:0x0118, B:58:0x0122] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r5v10 int) = (r5v9 int), (r5v16 int), (r5v16 int) binds: [B:63:0x014a, B:56:0x0118, B:58:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // u2.d0
        public final e0 e(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            c0 c0Var;
            c0 c0Var2;
            int iO1;
            int iMax;
            int height;
            int iO0;
            m mVar2 = mVar;
            int iMin = Math.min(u3.b.l(j6), mVar2.o1(id.f13589a));
            String str = this.f13597a;
            List<? extends c0> list2 = list;
            int size = list2.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    c0Var = null;
                    break;
                }
                c0Var = list.get(i6);
                if (Intrinsics.areEqual(i.a(c0Var), str)) {
                    break;
                }
                i6++;
            }
            c0 c0Var3 = c0Var;
            v vVarN0 = c0Var3 != null ? c0Var3.n0(j6) : null;
            String str2 = this.f13598b;
            int size2 = list2.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size2) {
                    c0Var2 = null;
                    break;
                }
                c0Var2 = list.get(i7);
                if (Intrinsics.areEqual(i.a(c0Var2), str2)) {
                    break;
                }
                i7++;
            }
            c0 c0Var4 = c0Var2;
            final v vVarN1 = c0Var4 != null ? c0Var4.n0(j6) : null;
            int width = vVarN0 != null ? vVarN0.getWidth() : 0;
            int height2 = vVarN0 != null ? vVarN0.getHeight() : 0;
            int width2 = vVarN1 != null ? vVarN1.getWidth() : 0;
            int height3 = vVarN1 != null ? vVarN1.getHeight() : 0;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(((iMin - width) - width2) - (width2 == 0 ? mVar2.o1(id.f13595g) : 0), u3.b.n(j6));
            String str3 = this.f13599c;
            int size3 = list2.size();
            int i8 = 0;
            while (i8 < size3) {
                c0 c0Var5 = list.get(i8);
                if (Intrinsics.areEqual(i.a(c0Var5), str3)) {
                    int i9 = height3;
                    final v vVarN2 = c0Var5.n0(u3.b.d(j6, 0, iCoerceAtLeast, 0, 0, 9, null));
                    int iO2 = vVarN2.o0(u2.b.a());
                    int iO3 = vVarN2.o0(u2.b.b());
                    boolean z6 = true;
                    boolean z7 = (iO2 == Integer.MIN_VALUE || iO3 == Integer.MIN_VALUE) ? false : true;
                    if (iO2 != iO3 && z7) {
                        z6 = false;
                    }
                    final int i10 = iMin - width2;
                    final int i11 = i10 - width;
                    if (z6) {
                        iMax = Math.max(mVar2.o1(q0.f18045a.g()), Math.max(height2, i9));
                        iO1 = (iMax - vVarN2.getHeight()) / 2;
                        if (vVarN0 == null || (iO0 = vVarN0.o0(u2.b.a())) == Integer.MIN_VALUE) {
                            height = 0;
                        } else {
                            height = (iO2 + iO1) - iO0;
                        }
                    } else {
                        iO1 = mVar2.o1(id.f13590b) - iO2;
                        iMax = Math.max(mVar2.o1(q0.f18045a.j()), vVarN2.getHeight() + iO1);
                        if (vVarN0 != null) {
                            height = (iMax - vVarN0.getHeight()) / 2;
                        } else {
                            height = 0;
                        }
                    }
                    final int i12 = height;
                    int i13 = iMax;
                    final int i14 = iO1;
                    final int height4 = vVarN1 != null ? (i13 - vVarN1.getHeight()) / 2 : 0;
                    final v vVar = vVarN0;
                    return m.q1(mVar2, iMin, i13, null, new Function1() { // from class: g1.hd
                        public final Object invoke(Object obj) {
                            return id.a.d(vVarN2, i14, vVarN1, i10, height4, vVar, i11, i12, (v.a) obj);
                        }
                    }, 4, null);
                }
                i8++;
                height3 = height3;
                mVar2 = mVar;
            }
            w3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f13600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f13604e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f13605f;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f13606a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13607b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13608c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13609d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ TextStyle f13610e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f13611f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f13612g;

            /* JADX WARN: Multi-variable type inference failed */
            a(boolean z6, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, TextStyle textStyle, long j6, long j7) {
                this.f13606a = z6;
                this.f13607b = function2;
                this.f13608c = function3;
                this.f13609d = function4;
                this.f13610e = textStyle;
                this.f13611f = j6;
                this.f13612g = j7;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(969655473, i6, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:121)");
                }
                if (!this.f13606a || this.f13607b == null) {
                    composer.v(-168976609);
                    id.g(this.f13608c, this.f13607b, this.f13609d, this.f13610e, this.f13611f, this.f13612g, composer, 0);
                    composer.t();
                } else {
                    composer.v(-168990288);
                    id.e(this.f13608c, this.f13607b, this.f13609d, this.f13610e, this.f13611f, this.f13612g, composer, 0);
                    composer.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(boolean z6, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, long j6, long j7) {
            this.f13600a = z6;
            this.f13601b = function2;
            this.f13602c = function3;
            this.f13603d = function4;
            this.f13604e = j6;
            this.f13605f = j7;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1343524879, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:118)");
            }
            q0 q0Var = q0.f18045a;
            b0.c(af.i().d(zh.e(q0Var.i(), composer, 6)), s1.v.e(969655473, true, new a(this.f13600a, this.f13601b, this.f13602c, this.f13603d, zh.e(q0Var.b(), composer, 6), this.f13604e, this.f13605f), composer, 54), composer, h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ rc f13613a;

        c(rc rcVar) {
            this.f13613a = rcVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1266389126, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:246)");
            }
            af.g(this.f13613a.getVisuals().getMessage(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n*L\n214#1:446,6\n*E\n"})
    static final class d implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f13614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ rc f13615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f13616c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<e3, Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f13617a;

            a(String str) {
                this.f13617a = str;
            }

            public final void a(e3 e3Var, Composer composer, int i6) {
                if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(521110564, i6, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:214)");
                }
                af.g(this.f13617a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((e3) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        d(long j6, rc rcVar, String str) {
            this.f13614a = j6;
            this.f13615b = rcVar;
            this.f13616c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(rc rcVar) {
            rcVar.b();
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1378313599, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:211)");
            }
            r0 r0VarW = s0.f14739a.w(0L, this.f13614a, 0L, 0L, composer, 24576, 13);
            boolean zChanged = composer.changed(this.f13615b);
            final rc rcVar = this.f13615b;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: g1.jd
                    public final Object invoke() {
                        return id.d.c(rcVar);
                    }
                };
                composer.I(objO);
            }
            C0341z0.m((Function0) objO, null, false, null, r0VarW, null, null, null, null, s1.v.e(521110564, true, new a(this.f13616c), composer, 54), composer, 805306368, 494);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n*L\n225#1:446,6\n*E\n"})
    static final class e implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ rc f13618a;

        e(rc rcVar) {
            this.f13618a = rcVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(rc rcVar) {
            rcVar.dismiss();
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1812633777, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:223)");
            }
            boolean zChanged = composer.changed(this.f13618a);
            final rc rcVar = this.f13618a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: g1.kd
                    public final Object invoke() {
                        return id.e.c(rcVar);
                    }
                };
                composer.I(objO);
            }
            C0336g7.c((Function0) objO, null, false, null, null, null, k2.f13748a.a(), composer, 1572864, 62);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f6 = 8;
        f13592d = h.h(f6);
        f13595g = h.h(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v31 */
    public static final void e(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final TextStyle textStyle, final long j6, final long j7, Composer composer, final int i6) {
        int i7;
        ?? r7;
        Composer composerD = composer.D(-264666338);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function3) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function4) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(textStyle) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.A(j6) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.A(j7) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i7) != 74898, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-264666338, i7, -1, "androidx.compose.material3.NewLineButtonSnackbar (Snackbar.kt:258)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierR = o2.r(g3.h(g3.y(companion, 0.0f, f13589a, 1, null), 0.0f, 1, null), f13591c, 0.0f, 0.0f, f13593e, 6, null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.f3440a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.Companion companion2 = y1.e.INSTANCE;
            int i8 = i7;
            d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, companion2.k(), composerD, 0);
            int iA = g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            f0 f0Var = f0.f3379a;
            Modifier modifierH = androidx.compose.foundation.layout.c.h(companion, f13590b, f13596h);
            float fH = f13592d;
            Modifier modifierR2 = o2.r(modifierH, 0.0f, 0.0f, fH, 0.0f, 11, null);
            d0 d0VarI = p.i(companion2.o(), false);
            int iA2 = g.a(composerD, 0);
            p008k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierR2);
            Function0<w2.g> function0A2 = companion3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI, companion3.e());
            q3.b(composerA2, c0VarI2, companion3.g());
            Function2<w2.g, Integer, Unit> function2B2 = companion3.b();
            if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE2, companion3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composerD, Integer.valueOf(i8 & 14));
            composerD.l();
            Modifier modifierB = f0Var.b(companion, companion2.j());
            if (function4 == null) {
                r7 = 0;
            } else {
                r7 = 0;
                fH = h.h(0);
            }
            Modifier modifierR3 = o2.r(modifierB, 0.0f, 0.0f, fH, 0.0f, 11, null);
            d0 d0VarI2 = p.i(companion2.o(), r7);
            int iA3 = g.a(composerD, r7);
            p008k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierR3);
            Function0<w2.g> function0A3 = companion3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarI2, companion3.e());
            q3.b(composerA3, c0VarI3, companion3.g());
            Function2<w2.g, Integer, Unit> function2B3 = companion3.b();
            if (composerA3.getInserting() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iA3))) {
                composerA3.I(Integer.valueOf(iA3));
                composerA3.e(Integer.valueOf(iA3), function2B3);
            }
            q3.b(composerA3, modifierE3, companion3.f());
            d0 d0VarB = b3.b(iVar.j(), companion2.l(), composerD, 0);
            int iA4 = g.a(composerD, 0);
            p008k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, companion);
            Function0<w2.g> function0A4 = companion3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            Composer composerA4 = q3.a(composerD);
            q3.b(composerA4, d0VarB, companion3.e());
            q3.b(composerA4, c0VarI4, companion3.g());
            Function2<w2.g, Integer, Unit> function2B4 = companion3.b();
            if (composerA4.getInserting() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iA4))) {
                composerA4.I(Integer.valueOf(iA4));
                composerA4.e(Integer.valueOf(iA4), function2B4);
            }
            q3.b(composerA4, modifierE4, companion3.f());
            f3 f3Var = f3.f3382a;
            h2[] h2VarArr = {n2.a().d(i0.l(j6)), af.i().d(textStyle)};
            int i9 = h2.f19058i;
            b0.d(h2VarArr, function3, composerD, (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | i9);
            if (function4 != null) {
                composerD.v(916269829);
                b0.c(n2.a().d(i0.l(j7)), function4, composerD, i9 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                composerD.t();
            } else {
                composerD.v(916475483);
                composerD.t();
            }
            composerD.l();
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.gd
                public final Object invoke(Object obj, Object obj2) {
                    return id.f(function2, function3, function4, textStyle, j6, j7, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function2 function2, Function2 function3, Function2 function4, TextStyle textStyle, long j6, long j7, int i6, Composer composer, int i7) {
        e(function2, function3, function4, textStyle, j6, j7, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final TextStyle textStyle, final long j6, final long j7, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-931325388);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function3) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function4) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(textStyle) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.A(j6) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.A(j7) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i7) != 74898, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-931325388, i7, -1, "androidx.compose.material3.OneRowSnackbar (Snackbar.kt:303)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierR = o2.r(companion, f13591c, 0.0f, function4 == null ? f13592d : h.h(0), 0.0f, 10, null);
            Object objO = composerD.O();
            int i8 = i7;
            if (objO == Composer.INSTANCE.a()) {
                objO = new a("action", "dismissAction", "text");
                composerD.I(objO);
            }
            d0 d0Var = (d0) objO;
            int iA = g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0Var, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            Modifier modifierP = o2.p(i.b(companion, "text"), 0.0f, f13594f, 1, null);
            y1.e.Companion companion3 = y1.e.INSTANCE;
            d0 d0VarI = p.i(companion3.o(), false);
            int iA2 = g.a(composerD, 0);
            p008k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierP);
            Function0<w2.g> function0A2 = companion2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI, companion2.e());
            q3.b(composerA2, c0VarI2, companion2.g());
            Function2<w2.g, Integer, Unit> function2B2 = companion2.b();
            if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE2, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composerD, Integer.valueOf(i8 & 14));
            composerD.l();
            if (function3 != null) {
                composerD.v(-1014168049);
                Modifier modifierB = i.b(companion, "action");
                d0 d0VarI2 = p.i(companion3.o(), false);
                int iA3 = g.a(composerD, 0);
                p008k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierB);
                Function0<w2.g> function0A3 = companion2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                Composer composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarI2, companion2.e());
                q3.b(composerA3, c0VarI3, companion2.g());
                Function2<w2.g, Integer, Unit> function2B3 = companion2.b();
                if (composerA3.getInserting() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iA3))) {
                    composerA3.I(Integer.valueOf(iA3));
                    composerA3.e(Integer.valueOf(iA3), function2B3);
                }
                q3.b(composerA3, modifierE3, companion2.f());
                b0.d(new h2[]{n2.a().d(i0.l(j6)), af.i().d(textStyle)}, function3, composerD, h2.f19058i | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                composerD.l();
                composerD.t();
            } else {
                composerD.v(-1013852841);
                composerD.t();
            }
            if (function4 != null) {
                composerD.v(-1013804481);
                Modifier modifierB2 = i.b(companion, "dismissAction");
                d0 d0VarI3 = p.i(companion3.o(), false);
                int iA4 = g.a(composerD, 0);
                p008k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierB2);
                Function0<w2.g> function0A4 = companion2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A4);
                } else {
                    composerD.j();
                }
                Composer composerA4 = q3.a(composerD);
                q3.b(composerA4, d0VarI3, companion2.e());
                q3.b(composerA4, c0VarI4, companion2.g());
                Function2<w2.g, Integer, Unit> function2B4 = companion2.b();
                if (composerA4.getInserting() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iA4))) {
                    composerA4.I(Integer.valueOf(iA4));
                    composerA4.e(Integer.valueOf(iA4), function2B4);
                }
                q3.b(composerA4, modifierE4, companion2.f());
                b0.c(n2.a().d(i0.l(j7)), function4, composerD, h2.f19058i | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                composerD.l();
                composerD.t();
            } else {
                composerD.v(-1013535401);
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.fd
                public final Object invoke(Object obj, Object obj2) {
                    return id.h(function2, function3, function4, textStyle, j6, j7, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Function2 function3, Function2 function4, TextStyle textStyle, long j6, long j7, int i6, Composer composer, int i7) {
        g(function2, function3, function4, textStyle, j6, j7, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0114  */
    /* JADX WARN: Code duplicated, block: B:104:0x0118  */
    /* JADX WARN: Code duplicated, block: B:106:0x0120  */
    /* JADX WARN: Code duplicated, block: B:107:0x0123  */
    /* JADX WARN: Code duplicated, block: B:111:0x0131  */
    /* JADX WARN: Code duplicated, block: B:112:0x0133  */
    /* JADX WARN: Code duplicated, block: B:115:0x013c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0152  */
    /* JADX WARN: Code duplicated, block: B:136:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x018b  */
    /* JADX WARN: Code duplicated, block: B:138:0x018e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0194  */
    /* JADX WARN: Code duplicated, block: B:144:0x0199  */
    /* JADX WARN: Code duplicated, block: B:146:0x019d  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:150:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:155:0x01be  */
    /* JADX WARN: Code duplicated, block: B:158:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:159:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:163:0x01db  */
    /* JADX WARN: Code duplicated, block: B:166:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:170:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:173:0x025a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0269  */
    /* JADX WARN: Code duplicated, block: B:178:0x0280  */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:95:0x0103  */
    /* JADX WARN: Code duplicated, block: B:97:0x0107  */
    public static final void i(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z6, x1 x1Var, long j6, long j7, long j8, long j9, final Function2<? super Composer, ? super Integer, Unit> function4, Composer composer, final int i6, final int i7) {
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function5;
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function6;
        int i10;
        int i11;
        boolean z7;
        int i12;
        x1 x1Var2;
        long j10;
        int i13;
        boolean z8;
        Composer composer2;
        final Modifier modifier2;
        final Function2<? super Composer, ? super Integer, Unit> function7;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        final boolean z9;
        final x1 x1Var3;
        final long j11;
        final long j12;
        final long j13;
        final long j14;
        d3 d3VarF;
        Modifier modifier3;
        Function2<? super Composer, ? super Integer, Unit> function9;
        boolean z10;
        x1 x1VarF;
        long jC;
        long jD;
        long jB;
        long jE;
        int i14;
        int i15;
        int i16;
        Composer composerD = composer.D(-1218779924);
        int i17 = i7 & 1;
        if (i17 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i18 = i7 & 2;
        if (i18 == 0) {
            if ((i6 & 48) == 0) {
                function5 = function2;
                i8 |= composerD.R(function5) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function6 = function3;
                    if (composerD.R(function6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            x1Var2 = x1Var;
                            int i19 = composerD.changed(x1Var2) ? 16384 : 8192;
                            i8 |= i19;
                        } else {
                            x1Var2 = x1Var;
                        }
                        i8 |= i19;
                    } else {
                        x1Var2 = x1Var;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            j10 = j6;
                            int i20 = composerD.A(j10) ? 131072 : 65536;
                            i8 |= i20;
                        } else {
                            j10 = j6;
                        }
                        i8 |= i20;
                    } else {
                        j10 = j6;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & 64) == 0 || !composerD.A(j7)) {
                            i16 = 524288;
                        } else {
                            i16 = 1048576;
                        }
                        i8 |= i16;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0 || !composerD.A(j8)) {
                            i15 = 4194304;
                        } else {
                            i15 = 8388608;
                        }
                        i8 |= i15;
                    }
                    if ((100663296 & i6) != 0) {
                        if ((i7 & 256) == 0 || !composerD.A(j9)) {
                            i14 = 33554432;
                        } else {
                            i14 = 67108864;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function4)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i8 |= i13;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i17 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i18 != 0) {
                                    function5 = null;
                                }
                                function9 = i9 == 0 ? function6 : null;
                                if (i11 != 0) {
                                    z10 = false;
                                } else {
                                    z10 = z7;
                                }
                                if ((i7 & 16) != 0) {
                                    x1VarF = sc.f14789a.f(composerD, 6);
                                    i8 &= -57345;
                                } else {
                                    x1VarF = x1Var2;
                                }
                                if ((i7 & 32) != 0) {
                                    jC = sc.f14789a.c(composerD, 6);
                                    i8 &= -458753;
                                } else {
                                    jC = j10;
                                }
                                if ((i7 & 64) != 0) {
                                    jD = sc.f14789a.d(composerD, 6);
                                    i8 &= -3670017;
                                } else {
                                    jD = j7;
                                }
                                if ((i7 & 128) != 0) {
                                    jB = sc.f14789a.b(composerD, 6);
                                    i8 &= -29360129;
                                } else {
                                    jB = j8;
                                }
                                if ((i7 & 256) != 0) {
                                    jE = sc.f14789a.e(composerD, 6);
                                    i8 &= -234881025;
                                } else {
                                    jE = j9;
                                }
                            } else {
                                composerD.r();
                                if ((i7 & 16) != 0) {
                                    i8 &= -57345;
                                }
                                if ((i7 & 32) != 0) {
                                    i8 &= -458753;
                                }
                                if ((i7 & 64) != 0) {
                                    i8 &= -3670017;
                                }
                                if ((i7 & 128) != 0) {
                                    i8 &= -29360129;
                                }
                                if ((i7 & 256) != 0) {
                                    i8 &= -234881025;
                                }
                                modifier3 = modifier;
                                jE = j9;
                                function9 = function6;
                                z10 = z7;
                                x1VarF = x1Var2;
                                jC = j10;
                                jD = j7;
                                jB = j8;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                            }
                            Modifier modifier4 = modifier3;
                            int i21 = i8 >> 9;
                            pd.c(modifier4, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168), 80);
                            modifier2 = modifier4;
                            composer2 = composerD;
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            x1Var3 = x1VarF;
                            function7 = function5;
                            j11 = jC;
                            j12 = jD;
                            j13 = jB;
                            z9 = z10;
                            j14 = jE;
                            function8 = function9;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            function7 = function5;
                            function8 = function6;
                            z9 = z7;
                            x1Var3 = x1Var2;
                            j11 = j10;
                            j12 = j7;
                            j13 = j8;
                            j14 = j9;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ed
                                public final Object invoke(Object obj, Object obj2) {
                                    return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 805306368;
                    if ((i8 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        Modifier modifier5 = modifier3;
                        int i22 = i8 >> 9;
                        pd.c(modifier5, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i22 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i22 & 896) | (i22 & 7168), 80);
                        modifier2 = modifier5;
                        composer2 = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z9 = z10;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function7 = function5;
                        function8 = function6;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ed
                            public final Object invoke(Object obj, Object obj2) {
                                return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                z7 = z6;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (composerD.changed(x1Var2)) {
                        }
                        i8 |= i19;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j10 = j6;
                        if (composerD.A(j10)) {
                        }
                        i8 |= i20;
                    } else {
                        j10 = j6;
                    }
                    i8 |= i20;
                } else {
                    j10 = j6;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0) {
                        i14 = 33554432;
                    } else {
                        i14 = 33554432;
                    }
                    i8 |= i14;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function4)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        Modifier modifier6 = modifier3;
                        int i23 = i8 >> 9;
                        pd.c(modifier6, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i23 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i23 & 896) | (i23 & 7168), 80);
                        modifier2 = modifier6;
                        composer2 = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z9 = z10;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function7 = function5;
                        function8 = function6;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ed
                            public final Object invoke(Object obj, Object obj2) {
                                return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    Modifier modifier7 = modifier3;
                    int i24 = i8 >> 9;
                    pd.c(modifier7, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i24 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i24 & 896) | (i24 & 7168), 80);
                    modifier2 = modifier7;
                    composer2 = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z9 = z10;
                    j14 = jE;
                    function8 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function7 = function5;
                    function8 = function6;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ed
                        public final Object invoke(Object obj, Object obj2) {
                            return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            function6 = function3;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (composerD.changed(x1Var2)) {
                        }
                        i8 |= i19;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j10 = j6;
                        if (composerD.A(j10)) {
                        }
                        i8 |= i20;
                    } else {
                        j10 = j6;
                    }
                    i8 |= i20;
                } else {
                    j10 = j6;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0) {
                        i14 = 33554432;
                    } else {
                        i14 = 33554432;
                    }
                    i8 |= i14;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function4)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        Modifier modifier8 = modifier3;
                        int i25 = i8 >> 9;
                        pd.c(modifier8, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i25 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i25 & 896) | (i25 & 7168), 80);
                        modifier2 = modifier8;
                        composer2 = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z9 = z10;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function7 = function5;
                        function8 = function6;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ed
                            public final Object invoke(Object obj, Object obj2) {
                                return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    Modifier modifier9 = modifier3;
                    int i26 = i8 >> 9;
                    pd.c(modifier9, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i26 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i26 & 896) | (i26 & 7168), 80);
                    modifier2 = modifier9;
                    composer2 = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z9 = z10;
                    j14 = jE;
                    function8 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function7 = function5;
                    function8 = function6;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ed
                        public final Object invoke(Object obj, Object obj2) {
                            return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z7 = z6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                    }
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i19;
            } else {
                x1Var2 = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j10 = j6;
                    if (composerD.A(j10)) {
                    }
                    i8 |= i20;
                } else {
                    j10 = j6;
                }
                i8 |= i20;
            } else {
                j10 = j6;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i14 = 33554432;
                } else {
                    i14 = 33554432;
                }
                i8 |= i14;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function4)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    Modifier modifier10 = modifier3;
                    int i27 = i8 >> 9;
                    pd.c(modifier10, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i27 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i27 & 896) | (i27 & 7168), 80);
                    modifier2 = modifier10;
                    composer2 = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z9 = z10;
                    j14 = jE;
                    function8 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function7 = function5;
                    function8 = function6;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ed
                        public final Object invoke(Object obj, Object obj2) {
                            return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                Modifier modifier11 = modifier3;
                int i28 = i8 >> 9;
                pd.c(modifier11, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i28 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i28 & 896) | (i28 & 7168), 80);
                modifier2 = modifier11;
                composer2 = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z9 = z10;
                j14 = jE;
                function8 = function9;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function7 = function5;
                function8 = function6;
                z9 = z7;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ed
                    public final Object invoke(Object obj, Object obj2) {
                        return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        function5 = function2;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function6 = function3;
                if (composerD.R(function6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (composerD.changed(x1Var2)) {
                        }
                        i8 |= i19;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j10 = j6;
                        if (composerD.A(j10)) {
                        }
                        i8 |= i20;
                    } else {
                        j10 = j6;
                    }
                    i8 |= i20;
                } else {
                    j10 = j6;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 64) == 0) {
                        i16 = 524288;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i15 = 4194304;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0) {
                        i14 = 33554432;
                    } else {
                        i14 = 33554432;
                    }
                    i8 |= i14;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function4)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z10 = false;
                            } else {
                                z10 = z7;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = sc.f14789a.f(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = sc.f14789a.c(composerD, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = sc.f14789a.d(composerD, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = sc.f14789a.b(composerD, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = sc.f14789a.e(composerD, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        Modifier modifier12 = modifier3;
                        int i29 = i8 >> 9;
                        pd.c(modifier12, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896) | (i29 & 7168), 80);
                        modifier2 = modifier12;
                        composer2 = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z9 = z10;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function7 = function5;
                        function8 = function6;
                        z9 = z7;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ed
                            public final Object invoke(Object obj, Object obj2) {
                                return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    Modifier modifier13 = modifier3;
                    int i210 = i8 >> 9;
                    pd.c(modifier13, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i210 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i210 & 896) | (i210 & 7168), 80);
                    modifier2 = modifier13;
                    composer2 = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z9 = z10;
                    j14 = jE;
                    function8 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function7 = function5;
                    function8 = function6;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ed
                        public final Object invoke(Object obj, Object obj2) {
                            return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z7 = z6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                    }
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i19;
            } else {
                x1Var2 = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j10 = j6;
                    if (composerD.A(j10)) {
                    }
                    i8 |= i20;
                } else {
                    j10 = j6;
                }
                i8 |= i20;
            } else {
                j10 = j6;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i14 = 33554432;
                } else {
                    i14 = 33554432;
                }
                i8 |= i14;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function4)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    Modifier modifier14 = modifier3;
                    int i211 = i8 >> 9;
                    pd.c(modifier14, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i211 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211 & 896) | (i211 & 7168), 80);
                    modifier2 = modifier14;
                    composer2 = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z9 = z10;
                    j14 = jE;
                    function8 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function7 = function5;
                    function8 = function6;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ed
                        public final Object invoke(Object obj, Object obj2) {
                            return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                Modifier modifier15 = modifier3;
                int i212 = i8 >> 9;
                pd.c(modifier15, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i212 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i212 & 896) | (i212 & 7168), 80);
                modifier2 = modifier15;
                composer2 = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z9 = z10;
                j14 = jE;
                function8 = function9;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function7 = function5;
                function8 = function6;
                z9 = z7;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ed
                    public final Object invoke(Object obj, Object obj2) {
                        return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        function6 = function3;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                    }
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i19;
            } else {
                x1Var2 = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j10 = j6;
                    if (composerD.A(j10)) {
                    }
                    i8 |= i20;
                } else {
                    j10 = j6;
                }
                i8 |= i20;
            } else {
                j10 = j6;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 64) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i14 = 33554432;
                } else {
                    i14 = 33554432;
                }
                i8 |= i14;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function4)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = sc.f14789a.e(composerD, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    Modifier modifier16 = modifier3;
                    int i213 = i8 >> 9;
                    pd.c(modifier16, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i213 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i213 & 896) | (i213 & 7168), 80);
                    modifier2 = modifier16;
                    composer2 = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z9 = z10;
                    j14 = jE;
                    function8 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function7 = function5;
                    function8 = function6;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ed
                        public final Object invoke(Object obj, Object obj2) {
                            return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                Modifier modifier17 = modifier3;
                int i214 = i8 >> 9;
                pd.c(modifier17, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i214 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i214 & 896) | (i214 & 7168), 80);
                modifier2 = modifier17;
                composer2 = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z9 = z10;
                j14 = jE;
                function8 = function9;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function7 = function5;
                function8 = function6;
                z9 = z7;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ed
                    public final Object invoke(Object obj, Object obj2) {
                        return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z7 = z6;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
                }
                i8 |= i19;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i19;
        } else {
            x1Var2 = x1Var;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                j10 = j6;
                if (composerD.A(j10)) {
                }
                i8 |= i20;
            } else {
                j10 = j6;
            }
            i8 |= i20;
        } else {
            j10 = j6;
        }
        if ((i6 & 1572864) != 0) {
            if ((i7 & 64) == 0) {
                i16 = 524288;
            } else {
                i16 = 524288;
            }
            i8 |= i16;
        }
        if ((i6 & 12582912) != 0) {
            if ((i7 & 128) == 0) {
                i15 = 4194304;
            } else {
                i15 = 4194304;
            }
            i8 |= i15;
        }
        if ((100663296 & i6) != 0) {
            if ((i7 & 256) == 0) {
                i14 = 33554432;
            } else {
                i14 = 33554432;
            }
            i8 |= i14;
        }
        if ((i7 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.R(function4)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i8 |= i13;
            }
            if ((i8 & 306783379) != 306783378) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = sc.f14789a.e(composerD, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                Modifier modifier18 = modifier3;
                int i215 = i8 >> 9;
                pd.c(modifier18, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i215 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i215 & 896) | (i215 & 7168), 80);
                modifier2 = modifier18;
                composer2 = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z9 = z10;
                j14 = jE;
                function8 = function9;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function7 = function5;
                function8 = function6;
                z9 = z7;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ed
                    public final Object invoke(Object obj, Object obj2) {
                        return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i8 & 306783379) != 306783378) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i18 != 0) {
                    function5 = null;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z7;
                }
                if ((i7 & 16) != 0) {
                    x1VarF = sc.f14789a.f(composerD, 6);
                    i8 &= -57345;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    jC = sc.f14789a.c(composerD, 6);
                    i8 &= -458753;
                } else {
                    jC = j10;
                }
                if ((i7 & 64) != 0) {
                    jD = sc.f14789a.d(composerD, 6);
                    i8 &= -3670017;
                } else {
                    jD = j7;
                }
                if ((i7 & 128) != 0) {
                    jB = sc.f14789a.b(composerD, 6);
                    i8 &= -29360129;
                } else {
                    jB = j8;
                }
                if ((i7 & 256) != 0) {
                    jE = sc.f14789a.e(composerD, 6);
                    i8 &= -234881025;
                } else {
                    jE = j9;
                }
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i18 != 0) {
                    function5 = null;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    z10 = false;
                } else {
                    z10 = z7;
                }
                if ((i7 & 16) != 0) {
                    x1VarF = sc.f14789a.f(composerD, 6);
                    i8 &= -57345;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    jC = sc.f14789a.c(composerD, 6);
                    i8 &= -458753;
                } else {
                    jC = j10;
                }
                if ((i7 & 64) != 0) {
                    jD = sc.f14789a.d(composerD, 6);
                    i8 &= -3670017;
                } else {
                    jD = j7;
                }
                if ((i7 & 128) != 0) {
                    jB = sc.f14789a.b(composerD, 6);
                    i8 &= -29360129;
                } else {
                    jB = j8;
                }
                if ((i7 & 256) != 0) {
                    jE = sc.f14789a.e(composerD, 6);
                    i8 &= -234881025;
                } else {
                    jE = j9;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
            }
            Modifier modifier19 = modifier3;
            int i216 = i8 >> 9;
            pd.c(modifier19, x1VarF, jC, jD, 0.0f, q0.f18045a.d(), null, s1.v.e(-1343524879, true, new b(z10, function5, function4, function9, jB, jE), composerD, 54), composerD, (i8 & 14) | 12779520 | (i216 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i216 & 896) | (i216 & 7168), 80);
            modifier2 = modifier19;
            composer2 = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            x1Var3 = x1VarF;
            function7 = function5;
            j11 = jC;
            j12 = jD;
            j13 = jB;
            z9 = z10;
            j14 = jE;
            function8 = function9;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            function7 = function5;
            function8 = function6;
            z9 = z7;
            x1Var3 = x1Var2;
            j11 = j10;
            j12 = j7;
            j13 = j8;
            j14 = j9;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ed
                public final Object invoke(Object obj, Object obj2) {
                    return id.k(modifier2, function7, function8, z9, x1Var3, j11, j12, j13, j14, function4, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0113  */
    /* JADX WARN: Code duplicated, block: B:102:0x0115  */
    /* JADX WARN: Code duplicated, block: B:105:0x011e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0134  */
    /* JADX WARN: Code duplicated, block: B:129:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0174  */
    /* JADX WARN: Code duplicated, block: B:131:0x0177  */
    /* JADX WARN: Code duplicated, block: B:133:0x017a  */
    /* JADX WARN: Code duplicated, block: B:134:0x017d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0184  */
    /* JADX WARN: Code duplicated, block: B:138:0x018d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0192  */
    /* JADX WARN: Code duplicated, block: B:142:0x019b  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:157:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:165:0x020e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0226  */
    /* JADX WARN: Code duplicated, block: B:169:0x023b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0253  */
    /* JADX WARN: Code duplicated, block: B:174:0x029e  */
    /* JADX WARN: Code duplicated, block: B:176:0x02af  */
    /* JADX WARN: Code duplicated, block: B:179:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x0103  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    public static final void j(final rc rcVar, Modifier modifier, boolean z6, x1 x1Var, long j6, long j7, long j8, long j9, long j10, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        int i10;
        x1 x1Var2;
        long j11;
        long j12;
        int i11;
        int i12;
        boolean z8;
        Composer composer2;
        final Modifier modifier3;
        final boolean z9;
        final x1 x1Var3;
        final long j13;
        final long j14;
        final long j15;
        final long j16;
        final long j17;
        d3 d3VarF;
        boolean z10;
        x1 x1VarF;
        long jC;
        long jD;
        long jA;
        long jB;
        long jE;
        boolean z11;
        String actionLabel;
        s1.b bVarE;
        s1.b bVar;
        int i13;
        int i14;
        int i15;
        Composer composerD = composer.D(274621471);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(rcVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        x1Var2 = x1Var;
                        int i17 = composerD.changed(x1Var2) ? 2048 : 1024;
                        i8 |= i17;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i8 |= i17;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        j11 = j6;
                        int i18 = composerD.A(j11) ? 16384 : 8192;
                        i8 |= i18;
                    } else {
                        j11 = j6;
                    }
                    i8 |= i18;
                } else {
                    j11 = j6;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j12 = j7;
                        int i19 = composerD.A(j12) ? 131072 : 65536;
                        i8 |= i19;
                    } else {
                        j12 = j7;
                    }
                    i8 |= i19;
                } else {
                    j12 = j7;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i15 = i8;
                        i12 = i16;
                        int i20 = composerD.A(j8) ? 1048576 : 524288;
                        i11 = i15 | i20;
                    } else {
                        i15 = i8;
                        i12 = i16;
                    }
                    i11 = i15 | i20;
                } else {
                    i11 = i8;
                    i12 = i16;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0 || !composerD.A(j9)) {
                        i14 = 4194304;
                    } else {
                        i14 = 8388608;
                    }
                    i11 |= i14;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0 || !composerD.A(j10)) {
                        i13 = 33554432;
                    } else {
                        i13 = 67108864;
                    }
                    i11 |= i13;
                }
                if ((38347923 & i11) != 38347922) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i11 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0 || composerD.s()) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i9 != 0) {
                            z10 = false;
                        } else {
                            z10 = z7;
                        }
                        if ((i7 & 8) != 0) {
                            x1VarF = sc.f14789a.f(composerD, 6);
                            i11 &= -7169;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 16) != 0) {
                            jC = sc.f14789a.c(composerD, 6);
                            i11 &= -57345;
                        } else {
                            jC = j11;
                        }
                        if ((i7 & 32) != 0) {
                            jD = sc.f14789a.d(composerD, 6);
                            i11 &= -458753;
                        } else {
                            jD = j12;
                        }
                        if ((i7 & 64) != 0) {
                            jA = sc.f14789a.a(composerD, 6);
                            i11 &= -3670017;
                        } else {
                            jA = j8;
                        }
                        if ((i7 & 128) != 0) {
                            jB = sc.f14789a.b(composerD, 6);
                            i11 &= -29360129;
                        } else {
                            jB = j9;
                        }
                        if ((i7 & 256) != 0) {
                            i11 &= -234881025;
                            jE = sc.f14789a.e(composerD, 6);
                        } else {
                            jE = j10;
                        }
                        z11 = z10;
                    } else {
                        composerD.r();
                        if ((i7 & 8) != 0) {
                            i11 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i11 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            i11 &= -458753;
                        }
                        if ((i7 & 64) != 0) {
                            i11 &= -3670017;
                        }
                        if ((i7 & 128) != 0) {
                            i11 &= -29360129;
                        }
                        if ((i7 & 256) != 0) {
                            i11 &= -234881025;
                        }
                        jB = j9;
                        jE = j10;
                        modifier3 = modifier2;
                        z11 = z7;
                        x1VarF = x1Var2;
                        jC = j11;
                        jD = j12;
                        jA = j8;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
                    }
                    actionLabel = rcVar.getVisuals().getActionLabel();
                    bVarE = null;
                    if (actionLabel != null) {
                        composerD.v(-663815981);
                        s1.b bVarE2 = s1.v.e(-1378313599, true, new d(jA, rcVar, actionLabel), composerD, 54);
                        composerD.t();
                        bVar = bVarE2;
                    } else {
                        composerD.v(-663517017);
                        composerD.t();
                        bVar = null;
                    }
                    if (rcVar.getVisuals().getWithDismissAction()) {
                        composerD.v(-663364652);
                        bVarE = s1.v.e(-1812633777, true, new e(rcVar), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(-662974393);
                        composerD.t();
                    }
                    int i21 = i11 << 3;
                    composer2 = composerD;
                    i(o2.n(modifier3, h.h(12)), bVar, bVarE, z11, x1VarF, jC, jD, jB, jE, s1.v.e(-1266389126, true, new c(rcVar), composerD, 54), composer2, (i21 & 3670016) | (i21 & 7168) | 805306368 | (57344 & i21) | (458752 & i21) | (29360128 & i11) | (234881024 & i11), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j15 = jA;
                    z9 = z11;
                    x1Var3 = x1VarF;
                    j13 = jC;
                    j14 = jD;
                    j16 = jB;
                    j17 = jE;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j13 = j11;
                    j14 = j12;
                    j15 = j8;
                    j16 = j9;
                    j17 = j10;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.dd
                        public final Object invoke(Object obj, Object obj2) {
                            return id.l(rcVar, modifier3, z9, x1Var3, j13, j14, j15, j16, j17, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z7 = z6;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                    }
                    i8 |= i17;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i17;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    j11 = j6;
                    if (composerD.A(j11)) {
                    }
                    i8 |= i18;
                } else {
                    j11 = j6;
                }
                i8 |= i18;
            } else {
                j11 = j6;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j12 = j7;
                    if (composerD.A(j12)) {
                    }
                    i8 |= i19;
                } else {
                    j12 = j7;
                }
                i8 |= i19;
            } else {
                j12 = j7;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i15 = i8;
                    i12 = i16;
                    if (composerD.A(j8)) {
                    }
                    i11 = i15 | i20;
                } else {
                    i15 = i8;
                    i12 = i16;
                }
                i11 = i15 | i20;
            } else {
                i11 = i8;
                i12 = i16;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i11 |= i14;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i13 = 33554432;
                } else {
                    i13 = 33554432;
                }
                i11 |= i13;
            }
            if ((38347923 & i11) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i11 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = sc.f14789a.a(composerD, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = sc.f14789a.e(composerD, 6);
                    } else {
                        jE = j10;
                    }
                    z11 = z10;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = sc.f14789a.a(composerD, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = sc.f14789a.e(composerD, 6);
                    } else {
                        jE = j10;
                    }
                    z11 = z10;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
                }
                actionLabel = rcVar.getVisuals().getActionLabel();
                bVarE = null;
                if (actionLabel != null) {
                    composerD.v(-663815981);
                    s1.b bVarE3 = s1.v.e(-1378313599, true, new d(jA, rcVar, actionLabel), composerD, 54);
                    composerD.t();
                    bVar = bVarE3;
                } else {
                    composerD.v(-663517017);
                    composerD.t();
                    bVar = null;
                }
                if (rcVar.getVisuals().getWithDismissAction()) {
                    composerD.v(-663364652);
                    bVarE = s1.v.e(-1812633777, true, new e(rcVar), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(-662974393);
                    composerD.t();
                }
                int i22 = i11 << 3;
                composer2 = composerD;
                i(o2.n(modifier3, h.h(12)), bVar, bVarE, z11, x1VarF, jC, jD, jB, jE, s1.v.e(-1266389126, true, new c(rcVar), composerD, 54), composer2, (i22 & 3670016) | (i22 & 7168) | 805306368 | (57344 & i22) | (458752 & i22) | (29360128 & i11) | (234881024 & i11), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j15 = jA;
                z9 = z11;
                x1Var3 = x1VarF;
                j13 = jC;
                j14 = jD;
                j16 = jB;
                j17 = jE;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var3 = x1Var2;
                j13 = j11;
                j14 = j12;
                j15 = j8;
                j16 = j9;
                j17 = j10;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.dd
                    public final Object invoke(Object obj, Object obj2) {
                        return id.l(rcVar, modifier3, z9, x1Var3, j13, j14, j15, j16, j17, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                    }
                    i8 |= i17;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i17;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    j11 = j6;
                    if (composerD.A(j11)) {
                    }
                    i8 |= i18;
                } else {
                    j11 = j6;
                }
                i8 |= i18;
            } else {
                j11 = j6;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j12 = j7;
                    if (composerD.A(j12)) {
                    }
                    i8 |= i19;
                } else {
                    j12 = j7;
                }
                i8 |= i19;
            } else {
                j12 = j7;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i15 = i8;
                    i12 = i16;
                    if (composerD.A(j8)) {
                    }
                    i11 = i15 | i20;
                } else {
                    i15 = i8;
                    i12 = i16;
                }
                i11 = i15 | i20;
            } else {
                i11 = i8;
                i12 = i16;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i11 |= i14;
            }
            if ((100663296 & i6) != 0) {
                if ((i7 & 256) == 0) {
                    i13 = 33554432;
                } else {
                    i13 = 33554432;
                }
                i11 |= i13;
            }
            if ((38347923 & i11) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i11 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = sc.f14789a.a(composerD, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = sc.f14789a.e(composerD, 6);
                    } else {
                        jE = j10;
                    }
                    z11 = z10;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        z10 = false;
                    } else {
                        z10 = z7;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = sc.f14789a.f(composerD, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = sc.f14789a.c(composerD, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = sc.f14789a.d(composerD, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = sc.f14789a.a(composerD, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = sc.f14789a.b(composerD, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = sc.f14789a.e(composerD, 6);
                    } else {
                        jE = j10;
                    }
                    z11 = z10;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
                }
                actionLabel = rcVar.getVisuals().getActionLabel();
                bVarE = null;
                if (actionLabel != null) {
                    composerD.v(-663815981);
                    s1.b bVarE4 = s1.v.e(-1378313599, true, new d(jA, rcVar, actionLabel), composerD, 54);
                    composerD.t();
                    bVar = bVarE4;
                } else {
                    composerD.v(-663517017);
                    composerD.t();
                    bVar = null;
                }
                if (rcVar.getVisuals().getWithDismissAction()) {
                    composerD.v(-663364652);
                    bVarE = s1.v.e(-1812633777, true, new e(rcVar), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(-662974393);
                    composerD.t();
                }
                int i23 = i11 << 3;
                composer2 = composerD;
                i(o2.n(modifier3, h.h(12)), bVar, bVarE, z11, x1VarF, jC, jD, jB, jE, s1.v.e(-1266389126, true, new c(rcVar), composerD, 54), composer2, (i23 & 3670016) | (i23 & 7168) | 805306368 | (57344 & i23) | (458752 & i23) | (29360128 & i11) | (234881024 & i11), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j15 = jA;
                z9 = z11;
                x1Var3 = x1VarF;
                j13 = jC;
                j14 = jD;
                j16 = jB;
                j17 = jE;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z9 = z7;
                x1Var3 = x1Var2;
                j13 = j11;
                j14 = j12;
                j15 = j8;
                j16 = j9;
                j17 = j10;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.dd
                    public final Object invoke(Object obj, Object obj2) {
                        return id.l(rcVar, modifier3, z9, x1Var3, j13, j14, j15, j16, j17, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z7 = z6;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
                }
                i8 |= i17;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i17;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                j11 = j6;
                if (composerD.A(j11)) {
                }
                i8 |= i18;
            } else {
                j11 = j6;
            }
            i8 |= i18;
        } else {
            j11 = j6;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                j12 = j7;
                if (composerD.A(j12)) {
                }
                i8 |= i19;
            } else {
                j12 = j7;
            }
            i8 |= i19;
        } else {
            j12 = j7;
        }
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                i15 = i8;
                i12 = i16;
                if (composerD.A(j8)) {
                }
                i11 = i15 | i20;
            } else {
                i15 = i8;
                i12 = i16;
            }
            i11 = i15 | i20;
        } else {
            i11 = i8;
            i12 = i16;
        }
        if ((i6 & 12582912) != 0) {
            if ((i7 & 128) == 0) {
                i14 = 4194304;
            } else {
                i14 = 4194304;
            }
            i11 |= i14;
        }
        if ((100663296 & i6) != 0) {
            if ((i7 & 256) == 0) {
                i13 = 33554432;
            } else {
                i13 = 33554432;
            }
            i11 |= i13;
        }
        if ((38347923 & i11) != 38347922) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i11 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    z10 = false;
                } else {
                    z10 = z7;
                }
                if ((i7 & 8) != 0) {
                    x1VarF = sc.f14789a.f(composerD, 6);
                    i11 &= -7169;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jC = sc.f14789a.c(composerD, 6);
                    i11 &= -57345;
                } else {
                    jC = j11;
                }
                if ((i7 & 32) != 0) {
                    jD = sc.f14789a.d(composerD, 6);
                    i11 &= -458753;
                } else {
                    jD = j12;
                }
                if ((i7 & 64) != 0) {
                    jA = sc.f14789a.a(composerD, 6);
                    i11 &= -3670017;
                } else {
                    jA = j8;
                }
                if ((i7 & 128) != 0) {
                    jB = sc.f14789a.b(composerD, 6);
                    i11 &= -29360129;
                } else {
                    jB = j9;
                }
                if ((i7 & 256) != 0) {
                    i11 &= -234881025;
                    jE = sc.f14789a.e(composerD, 6);
                } else {
                    jE = j10;
                }
                z11 = z10;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    z10 = false;
                } else {
                    z10 = z7;
                }
                if ((i7 & 8) != 0) {
                    x1VarF = sc.f14789a.f(composerD, 6);
                    i11 &= -7169;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jC = sc.f14789a.c(composerD, 6);
                    i11 &= -57345;
                } else {
                    jC = j11;
                }
                if ((i7 & 32) != 0) {
                    jD = sc.f14789a.d(composerD, 6);
                    i11 &= -458753;
                } else {
                    jD = j12;
                }
                if ((i7 & 64) != 0) {
                    jA = sc.f14789a.a(composerD, 6);
                    i11 &= -3670017;
                } else {
                    jA = j8;
                }
                if ((i7 & 128) != 0) {
                    jB = sc.f14789a.b(composerD, 6);
                    i11 &= -29360129;
                } else {
                    jB = j9;
                }
                if ((i7 & 256) != 0) {
                    i11 &= -234881025;
                    jE = sc.f14789a.e(composerD, 6);
                } else {
                    jE = j10;
                }
                z11 = z10;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
            }
            actionLabel = rcVar.getVisuals().getActionLabel();
            bVarE = null;
            if (actionLabel != null) {
                composerD.v(-663815981);
                s1.b bVarE5 = s1.v.e(-1378313599, true, new d(jA, rcVar, actionLabel), composerD, 54);
                composerD.t();
                bVar = bVarE5;
            } else {
                composerD.v(-663517017);
                composerD.t();
                bVar = null;
            }
            if (rcVar.getVisuals().getWithDismissAction()) {
                composerD.v(-663364652);
                bVarE = s1.v.e(-1812633777, true, new e(rcVar), composerD, 54);
                composerD.t();
            } else {
                composerD.v(-662974393);
                composerD.t();
            }
            int i24 = i11 << 3;
            composer2 = composerD;
            i(o2.n(modifier3, h.h(12)), bVar, bVarE, z11, x1VarF, jC, jD, jB, jE, s1.v.e(-1266389126, true, new c(rcVar), composerD, 54), composer2, (i24 & 3670016) | (i24 & 7168) | 805306368 | (57344 & i24) | (458752 & i24) | (29360128 & i11) | (234881024 & i11), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j15 = jA;
            z9 = z11;
            x1Var3 = x1VarF;
            j13 = jC;
            j14 = jD;
            j16 = jB;
            j17 = jE;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z9 = z7;
            x1Var3 = x1Var2;
            j13 = j11;
            j14 = j12;
            j15 = j8;
            j16 = j9;
            j17 = j10;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.dd
                public final Object invoke(Object obj, Object obj2) {
                    return id.l(rcVar, modifier3, z9, x1Var3, j13, j14, j15, j16, j17, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Modifier modifier, Function2 function2, Function2 function3, boolean z6, x1 x1Var, long j6, long j7, long j8, long j9, Function2 function4, int i6, int i7, Composer composer, int i8) {
        i(modifier, function2, function3, z6, x1Var, j6, j7, j8, j9, function4, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(rc rcVar, Modifier modifier, boolean z6, x1 x1Var, long j6, long j7, long j8, long j9, long j10, int i6, int i7, Composer composer, int i8) {
        j(rcVar, modifier, z6, x1Var, j6, j7, j8, j9, j10, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
