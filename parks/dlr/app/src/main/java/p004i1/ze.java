package p004i1;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import j3.TextStyle;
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
import m1.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import x2.c0;
import x2.d0;
import x2.e0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0087\u0001\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ag\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aS\u0010\u001a\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aU\u0010\u001e\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001e\u0010\u001b\"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!\"\u0014\u0010&\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!\"\u0014\u0010(\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!\"\u0014\u0010)\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!\"\u0014\u0010+\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!\"\u0014\u0010,\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!\"\u0014\u0010.\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010!¨\u0006/"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "action", "dismissAction", "", "actionOnNewLine", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "actionContentColor", "dismissActionContentColor", "content", "i", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/x1;JJJJLkotlin/jvm/functions/Function2;Ln1/m;II)V", "Li1/ie;", "snackbarData", "actionColor", "j", "(Li1/ie;Landroidx/compose/ui/e;ZLandroidx/compose/ui/graphics/x1;JJJJJLn1/m;II)V", "text", "Lj3/g3;", "actionTextStyle", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lj3/g3;JJLn1/m;I)V", "actionTextColor", "dismissActionColor", "g", "Lx3/h;", "a", "F", "ContainerMaxWidth", "b", "HeightToFirstLine", "c", "HorizontalSpacing", "d", "HorizontalSpacingButtonSide", "SeparateButtonExtraY", "f", "SnackbarVerticalPadding", "TextEndExtraSpacing", "h", "LongButtonVerticalOffset", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n113#2:446\n113#2:525\n113#2:613\n113#2:773\n113#2:774\n113#2:775\n113#2:776\n113#2:777\n113#2:778\n113#2:779\n113#2:780\n87#3:447\n84#3,9:448\n94#3:612\n79#4,6:457\n86#4,3:472\n89#4,2:481\n79#4,6:494\n86#4,3:509\n89#4,2:518\n93#4:523\n79#4,6:536\n86#4,3:551\n89#4,2:560\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n93#4:607\n93#4:611\n79#4,6:620\n86#4,3:635\n89#4,2:644\n79#4,6:657\n86#4,3:672\n89#4,2:681\n93#4:686\n79#4,6:698\n86#4,3:713\n89#4,2:722\n93#4:727\n79#4,6:739\n86#4,3:754\n89#4,2:763\n93#4:768\n93#4:772\n347#5,9:463\n356#5:483\n347#5,9:500\n356#5,3:520\n347#5,9:542\n356#5:562\n347#5,9:580\n356#5,3:600\n357#5,2:605\n357#5,2:609\n347#5,9:626\n356#5:646\n347#5,9:663\n356#5,3:683\n347#5,9:704\n356#5,3:724\n347#5,9:745\n356#5,3:765\n357#5,2:770\n4206#6,6:475\n4206#6,6:512\n4206#6,6:554\n4206#6,6:592\n4206#6,6:638\n4206#6,6:675\n4206#6,6:716\n4206#6,6:757\n70#7:484\n67#7,9:485\n77#7:524\n70#7:526\n67#7,9:527\n77#7:608\n70#7:647\n67#7,9:648\n77#7:687\n70#7:688\n67#7,9:689\n77#7:728\n70#7:729\n67#7,9:730\n77#7:769\n99#8:563\n95#8,10:564\n106#8:604\n1282#9,6:614\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt\n*L\n238#1:446\n277#1:525\n332#1:613\n437#1:773\n438#1:774\n439#1:775\n440#1:776\n441#1:777\n442#1:778\n443#1:779\n444#1:780\n260#1:447\n260#1:448,9\n260#1:612\n260#1:457,6\n260#1:472,3\n260#1:481,2\n268#1:494,6\n268#1:509,3\n268#1:518,2\n268#1:523\n275#1:536,6\n275#1:551,3\n275#1:560,2\n279#1:574,6\n279#1:589,3\n279#1:598,2\n279#1:603\n275#1:607\n260#1:611\n308#1:620,6\n308#1:635,3\n308#1:644,2\n310#1:657,6\n310#1:672,3\n310#1:681,2\n310#1:686\n312#1:698,6\n312#1:713,3\n312#1:722,2\n312#1:727\n321#1:739,6\n321#1:754,3\n321#1:763,2\n321#1:768\n308#1:772\n260#1:463,9\n260#1:483\n268#1:500,9\n268#1:520,3\n275#1:542,9\n275#1:562\n279#1:580,9\n279#1:600,3\n275#1:605,2\n260#1:609,2\n308#1:626,9\n308#1:646\n310#1:663,9\n310#1:683,3\n312#1:704,9\n312#1:724,3\n321#1:745,9\n321#1:765,3\n308#1:770,2\n260#1:475,6\n268#1:512,6\n275#1:554,6\n279#1:592,6\n308#1:638,6\n310#1:675,6\n312#1:716,6\n321#1:757,6\n268#1:484\n268#1:485,9\n268#1:524\n275#1:526\n275#1:527,9\n275#1:608\n310#1:647\n310#1:648,9\n310#1:687\n312#1:688\n312#1:689,9\n312#1:728\n321#1:729\n321#1:730,9\n321#1:769\n279#1:563\n279#1:564,10\n279#1:604\n334#1:614,6\n*E\n"})
public final class ze {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f15945d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f15948g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f15942a = h.h(600);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15943b = h.h(30);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f15944c = h.h(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f15946e = h.h(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f15947f = h.h(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f15949h = h.h(12);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n117#2,2:446\n34#2,6:448\n119#2:454\n117#2,2:455\n34#2,6:457\n119#2:463\n563#2,2:464\n34#2,6:466\n565#2:472\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n*L\n337#1:446,2\n337#1:448,6\n337#1:454\n339#1:455,2\n339#1:457,6\n339#1:463\n350#1:464,2\n350#1:466,6\n350#1:472\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f15951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f15952c;

        a(String str, String str2, String str3) {
            this.f15950a = str;
            this.f15951b = str2;
            this.f15952c = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(v vVar, int i6, v vVar2, int i7, int i8, v vVar3, int i9, int i10, v.a aVar) {
            v.a.Q(aVar, vVar, 0, i6, 0.0f, 4, null);
            if (vVar2 != null) {
                v.a.Q(aVar, vVar2, i7, i8, 0.0f, 4, null);
            }
            if (vVar3 != null) {
                v.a.Q(aVar, vVar3, i9, i10, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Code duplicated, block: B:60:0x0127 A[PHI: r3 r5
  0x0127: PHI (r3v8 int) = (r3v7 int), (r3v16 int), (r3v16 int) binds: [B:63:0x014a, B:56:0x0118, B:58:0x0122] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r5v10 int) = (r5v9 int), (r5v16 int), (r5v16 int) binds: [B:63:0x014a, B:56:0x0118, B:58:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // x2.d0
        public final e0 c(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            c0 c0Var;
            c0 c0Var2;
            int iR1;
            int iMax;
            int height;
            int iH;
            m mVar2 = mVar;
            int iMin = Math.min(x3.b.l(j6), mVar2.r1(ze.f15942a));
            String str = this.f15950a;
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
            v vVarU0 = c0Var3 != null ? c0Var3.u0(j6) : null;
            String str2 = this.f15951b;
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
            final v vVarU1 = c0Var4 != null ? c0Var4.u0(j6) : null;
            int width = vVarU0 != null ? vVarU0.getWidth() : 0;
            int height2 = vVarU0 != null ? vVarU0.getHeight() : 0;
            int width2 = vVarU1 != null ? vVarU1.getWidth() : 0;
            int height3 = vVarU1 != null ? vVarU1.getHeight() : 0;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(((iMin - width) - width2) - (width2 == 0 ? mVar2.r1(ze.f15948g) : 0), x3.b.n(j6));
            String str3 = this.f15952c;
            int size3 = list2.size();
            int i8 = 0;
            while (i8 < size3) {
                c0 c0Var5 = list.get(i8);
                if (Intrinsics.areEqual(i.a(c0Var5), str3)) {
                    int i9 = height3;
                    final v vVarU2 = c0Var5.u0(x3.b.d(j6, 0, iCoerceAtLeast, 0, 0, 9, null));
                    int iH2 = vVarU2.H(x2.b.a());
                    int iH3 = vVarU2.H(x2.b.b());
                    boolean z5 = true;
                    boolean z6 = (iH2 == Integer.MIN_VALUE || iH3 == Integer.MIN_VALUE) ? false : true;
                    if (iH2 != iH3 && z6) {
                        z5 = false;
                    }
                    final int i10 = iMin - width2;
                    final int i11 = i10 - width;
                    if (z5) {
                        iMax = Math.max(mVar2.r1(r0.f18703a.g()), Math.max(height2, i9));
                        iR1 = (iMax - vVarU2.getHeight()) / 2;
                        if (vVarU0 == null || (iH = vVarU0.H(x2.b.a())) == Integer.MIN_VALUE) {
                            height = 0;
                        } else {
                            height = (iH2 + iR1) - iH;
                        }
                    } else {
                        iR1 = mVar2.r1(ze.f15943b) - iH2;
                        iMax = Math.max(mVar2.r1(r0.f18703a.j()), vVarU2.getHeight() + iR1);
                        if (vVarU0 != null) {
                            height = (iMax - vVarU0.getHeight()) / 2;
                        } else {
                            height = 0;
                        }
                    }
                    final int i12 = height;
                    int i13 = iMax;
                    final int i14 = iR1;
                    final int height4 = vVarU1 != null ? (i13 - vVarU1.getHeight()) / 2 : 0;
                    final v vVar = vVarU0;
                    return m.s1(mVar2, iMin, i13, null, new Function1() { // from class: i1.ye
                        public final Object invoke(Object obj) {
                            return ze.a.b(vVarU2, i14, vVarU1, i10, height4, vVar, i11, i12, (v.a) obj);
                        }
                    }, 4, null);
                }
                i8++;
                height3 = height3;
                mVar2 = mVar;
            }
            z3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f15954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f15955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f15956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f15957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f15958f;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f15959a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f15960b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f15961c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f15962d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ TextStyle f15963e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f15964f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f15965g;

            /* JADX WARN: Multi-variable type inference failed */
            a(boolean z5, Function2<? super p008n1.m, ? super Integer, Unit> function2, Function2<? super p008n1.m, ? super Integer, Unit> function3, Function2<? super p008n1.m, ? super Integer, Unit> function4, TextStyle textStyle, long j6, long j7) {
                this.f15959a = z5;
                this.f15960b = function2;
                this.f15961c = function3;
                this.f15962d = function4;
                this.f15963e = textStyle;
                this.f15964f = j6;
                this.f15965g = j7;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(969655473, i6, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:121)");
                }
                if (!this.f15959a || this.f15960b == null) {
                    mVar.s(-168976609);
                    ze.g(this.f15961c, this.f15960b, this.f15962d, this.f15963e, this.f15964f, this.f15965g, mVar, 0);
                    mVar.q();
                } else {
                    mVar.s(-168990288);
                    ze.e(this.f15961c, this.f15960b, this.f15962d, this.f15963e, this.f15964f, this.f15965g, mVar, 0);
                    mVar.q();
                }
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(boolean z5, Function2<? super p008n1.m, ? super Integer, Unit> function2, Function2<? super p008n1.m, ? super Integer, Unit> function3, Function2<? super p008n1.m, ? super Integer, Unit> function4, long j6, long j7) {
            this.f15953a = z5;
            this.f15954b = function2;
            this.f15955c = function3;
            this.f15956d = function4;
            this.f15957e = j6;
            this.f15958f = j7;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1343524879, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:118)");
            }
            r0 r0Var = r0.f18703a;
            h0.c(jg.q().d(hj.e(r0Var.i(), mVar, 6)), v1.v.e(969655473, true, new a(this.f15953a, this.f15954b, this.f15955c, this.f15956d, hj.e(r0Var.b(), mVar, 6), this.f15957e, this.f15958f), mVar, 54), mVar, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ie f15966a;

        c(ie ieVar) {
            this.f15966a = ieVar;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1266389126, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:246)");
            }
            jg.j(this.f15966a.getVisuals().getMessage(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262142);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n*L\n214#1:446,6\n*E\n"})
    static final class d implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f15967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ie f15968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f15969c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<f3, p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f15970a;

            a(String str) {
                this.f15970a = str;
            }

            public final void a(f3 f3Var, p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(521110564, i6, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:214)");
                }
                jg.j(this.f15970a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262142);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((f3) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        d(long j6, ie ieVar, String str) {
            this.f15967a = j6;
            this.f15968b = ieVar;
            this.f15969c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(ie ieVar) {
            ieVar.a();
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1378313599, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:211)");
            }
            q0 q0VarW = r0.f14685a.w(0L, this.f15967a, 0L, 0L, mVar, 24576, 13);
            boolean zChanged = mVar.changed(this.f15968b);
            final ie ieVar = this.f15968b;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function0() { // from class: i1.af
                    public final Object invoke() {
                        return ze.d.c(ieVar);
                    }
                };
                mVar.G(objN);
            }
            C0311y0.m((Function0) objN, null, false, null, q0VarW, null, null, null, null, v1.v.e(521110564, true, new a(this.f15969c), mVar, 54), mVar, 805306368, 494);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n*L\n225#1:446,6\n*E\n"})
    static final class e implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ie f15971a;

        e(ie ieVar) {
            this.f15971a = ieVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(ie ieVar) {
            ieVar.dismiss();
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1812633777, i6, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:223)");
            }
            boolean zChanged = mVar.changed(this.f15971a);
            final ie ieVar = this.f15971a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function0() { // from class: i1.bf
                    public final Object invoke() {
                        return ze.e.c(ieVar);
                    }
                };
                mVar.G(objN);
            }
            C0309l7.c((Function0) objN, null, false, null, null, null, p2.f14501a.a(), mVar, 1572864, 62);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f6 = 8;
        f15945d = h.h(f6);
        f15948g = h.h(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v31 */
    public static final void e(final Function2<? super p008n1.m, ? super Integer, Unit> function2, final Function2<? super p008n1.m, ? super Integer, Unit> function3, final Function2<? super p008n1.m, ? super Integer, Unit> function4, final TextStyle textStyle, final long j6, final long j7, p008n1.m mVar, final int i6) {
        int i7;
        ?? r7;
        p008n1.m mVarA = mVar.A(-264666338);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function3) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function4) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(textStyle) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.x(j6) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.x(j7) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (w.P()) {
                w.Y(-264666338, i7, -1, "androidx.compose.material3.NewLineButtonSnackbar (Snackbar.kt:258)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarR = p2.r(i3.h(i3.y(companion, 0.0f, f15942a, 1, null), 0.0f, 1, null), f15944c, 0.0f, 0.0f, f15946e, 6, null);
            j jVar = j.f3637a;
            j.m mVarK = jVar.k();
            b2.e.Companion companion2 = b2.e.INSTANCE;
            int i8 = i7;
            d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, companion2.k(), mVarA, 0);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
            g.Companion companion3 = g.INSTANCE;
            Function0<g> function0A = companion3.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, companion3.e());
            z4.b(mVarA2, i0VarF, companion3.g());
            Function2<g, Integer, Unit> function2B = companion3.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion3.f());
            g0 g0Var = g0.f3571a;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.c.h(companion, f15943b, f15949h);
            float fH = f15945d;
            androidx.compose.ui.e eVarR2 = p2.r(eVarH, 0.0f, 0.0f, fH, 0.0f, 11, null);
            d0 d0VarI = q.i(companion2.o(), false);
            int iA2 = p008n1.h.a(mVarA, 0);
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR2);
            Function0<g> function0A2 = companion3.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI, companion3.e());
            z4.b(mVarA3, i0VarF2, companion3.g());
            Function2<g, Integer, Unit> function2B2 = companion3.b();
            if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                mVarA3.G(Integer.valueOf(iA2));
                mVarA3.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA3, eVarE2, companion3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVarA, Integer.valueOf(i8 & 14));
            mVarA.i();
            androidx.compose.ui.e eVarB = g0Var.b(companion, companion2.j());
            if (function4 == null) {
                r7 = 0;
            } else {
                r7 = 0;
                fH = h.h(0);
            }
            androidx.compose.ui.e eVarR3 = p2.r(eVarB, 0.0f, 0.0f, fH, 0.0f, 11, null);
            d0 d0VarI2 = q.i(companion2.o(), r7);
            int iA3 = p008n1.h.a(mVarA, r7);
            i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarR3);
            Function0<g> function0A3 = companion3.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarI2, companion3.e());
            z4.b(mVarA4, i0VarF3, companion3.g());
            Function2<g, Integer, Unit> function2B3 = companion3.b();
            if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                mVarA4.G(Integer.valueOf(iA3));
                mVarA4.c(Integer.valueOf(iA3), function2B3);
            }
            z4.b(mVarA4, eVarE3, companion3.f());
            d0 d0VarB = c3.b(jVar.j(), companion2.l(), mVarA, 0);
            int iA4 = p008n1.h.a(mVarA, 0);
            i0 i0VarF4 = mVarA.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, companion);
            Function0<g> function0A4 = companion3.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A4);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA5 = z4.a(mVarA);
            z4.b(mVarA5, d0VarB, companion3.e());
            z4.b(mVarA5, i0VarF4, companion3.g());
            Function2<g, Integer, Unit> function2B4 = companion3.b();
            if (mVarA5.getInserting() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iA4))) {
                mVarA5.G(Integer.valueOf(iA4));
                mVarA5.c(Integer.valueOf(iA4), function2B4);
            }
            z4.b(mVarA5, eVarE4, companion3.f());
            g3 g3Var = g3.f3574a;
            x2[] x2VarArr = {r2.a().d(androidx.compose.ui.graphics.i0.m(j6)), jg.q().d(textStyle)};
            int i9 = x2.f19849i;
            h0.d(x2VarArr, function3, mVarA, (i8 & 112) | i9);
            if (function4 != null) {
                mVarA.s(916269829);
                h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(j7)), function4, mVarA, i9 | ((i8 >> 3) & 112));
                mVarA.q();
            } else {
                mVarA.s(916475483);
                mVarA.q();
            }
            mVarA.i();
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.xe
                public final Object invoke(Object obj, Object obj2) {
                    return ze.f(function2, function3, function4, textStyle, j6, j7, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function2 function2, Function2 function3, Function2 function4, TextStyle textStyle, long j6, long j7, int i6, p008n1.m mVar, int i7) {
        e(function2, function3, function4, textStyle, j6, j7, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final Function2<? super p008n1.m, ? super Integer, Unit> function2, final Function2<? super p008n1.m, ? super Integer, Unit> function3, final Function2<? super p008n1.m, ? super Integer, Unit> function4, final TextStyle textStyle, final long j6, final long j7, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-931325388);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function3) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function4) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(textStyle) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.x(j6) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.x(j7) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (w.P()) {
                w.Y(-931325388, i7, -1, "androidx.compose.material3.OneRowSnackbar (Snackbar.kt:303)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarR = p2.r(companion, f15944c, 0.0f, function4 == null ? f15945d : h.h(0), 0.0f, 10, null);
            Object objN = mVarA.N();
            int i8 = i7;
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new a("action", "dismissAction", "text");
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            androidx.compose.ui.e eVarP = p2.p(i.b(companion, "text"), 0.0f, f15947f, 1, null);
            b2.e.Companion companion3 = b2.e.INSTANCE;
            d0 d0VarI = q.i(companion3.o(), false);
            int iA2 = p008n1.h.a(mVarA, 0);
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarP);
            Function0<g> function0A2 = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI, companion2.e());
            z4.b(mVarA3, i0VarF2, companion2.g());
            Function2<g, Integer, Unit> function2B2 = companion2.b();
            if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                mVarA3.G(Integer.valueOf(iA2));
                mVarA3.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA3, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVarA, Integer.valueOf(i8 & 14));
            mVarA.i();
            if (function3 != null) {
                mVarA.s(-1014168049);
                androidx.compose.ui.e eVarB = i.b(companion, "action");
                d0 d0VarI2 = q.i(companion3.o(), false);
                int iA3 = p008n1.h.a(mVarA, 0);
                i0 i0VarF3 = mVarA.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarB);
                Function0<g> function0A3 = companion2.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A3);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA4 = z4.a(mVarA);
                z4.b(mVarA4, d0VarI2, companion2.e());
                z4.b(mVarA4, i0VarF3, companion2.g());
                Function2<g, Integer, Unit> function2B3 = companion2.b();
                if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                    mVarA4.G(Integer.valueOf(iA3));
                    mVarA4.c(Integer.valueOf(iA3), function2B3);
                }
                z4.b(mVarA4, eVarE3, companion2.f());
                h0.d(new x2[]{r2.a().d(androidx.compose.ui.graphics.i0.m(j6)), jg.q().d(textStyle)}, function3, mVarA, x2.f19849i | (i8 & 112));
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(-1013852841);
                mVarA.q();
            }
            if (function4 != null) {
                mVarA.s(-1013804481);
                androidx.compose.ui.e eVarB2 = i.b(companion, "dismissAction");
                d0 d0VarI3 = q.i(companion3.o(), false);
                int iA4 = p008n1.h.a(mVarA, 0);
                i0 i0VarF4 = mVarA.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarB2);
                Function0<g> function0A4 = companion2.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A4);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA5 = z4.a(mVarA);
                z4.b(mVarA5, d0VarI3, companion2.e());
                z4.b(mVarA5, i0VarF4, companion2.g());
                Function2<g, Integer, Unit> function2B4 = companion2.b();
                if (mVarA5.getInserting() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iA4))) {
                    mVarA5.G(Integer.valueOf(iA4));
                    mVarA5.c(Integer.valueOf(iA4), function2B4);
                }
                z4.b(mVarA5, eVarE4, companion2.f());
                h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(j7)), function4, mVarA, x2.f19849i | ((i8 >> 3) & 112));
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(-1013535401);
                mVarA.q();
            }
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.we
                public final Object invoke(Object obj, Object obj2) {
                    return ze.h(function2, function3, function4, textStyle, j6, j7, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Function2 function3, Function2 function4, TextStyle textStyle, long j6, long j7, int i6, p008n1.m mVar, int i7) {
        g(function2, function3, function4, textStyle, j6, j7, mVar, b3.a(i6 | 1));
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
    public static final void i(@Nullable androidx.compose.ui.e eVar, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function3, boolean z5, @Nullable x1 x1Var, long j6, long j7, long j8, long j9, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function4, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        Function2<? super p008n1.m, ? super Integer, Unit> function5;
        int i9;
        Function2<? super p008n1.m, ? super Integer, Unit> function6;
        int i10;
        int i11;
        boolean z6;
        int i12;
        x1 x1Var2;
        long j10;
        int i13;
        boolean z7;
        p008n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        final Function2<? super p008n1.m, ? super Integer, Unit> function7;
        final Function2<? super p008n1.m, ? super Integer, Unit> function8;
        final boolean z8;
        final x1 x1Var3;
        final long j11;
        final long j12;
        final long j13;
        final long j14;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        Function2<? super p008n1.m, ? super Integer, Unit> function9;
        boolean z9;
        x1 x1VarF;
        long jC;
        long jD;
        long jB;
        long jE;
        int i14;
        int i15;
        int i16;
        p008n1.m mVarA = mVar.A(-1218779924);
        int i17 = i7 & 1;
        if (i17 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i18 = i7 & 2;
        if (i18 == 0) {
            if ((i6 & 48) == 0) {
                function5 = function2;
                i8 |= mVarA.P(function5) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function6 = function3;
                    if (mVarA.P(function6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            x1Var2 = x1Var;
                            int i19 = mVarA.changed(x1Var2) ? 16384 : 8192;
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
                            int i20 = mVarA.x(j10) ? 131072 : 65536;
                            i8 |= i20;
                        } else {
                            j10 = j6;
                        }
                        i8 |= i20;
                    } else {
                        j10 = j6;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & 64) == 0 || !mVarA.x(j7)) {
                            i16 = 524288;
                        } else {
                            i16 = 1048576;
                        }
                        i8 |= i16;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0 || !mVarA.x(j8)) {
                            i15 = 4194304;
                        } else {
                            i15 = 8388608;
                        }
                        i8 |= i15;
                    }
                    if ((100663296 & i6) != 0) {
                        if ((i7 & 256) == 0 || !mVarA.x(j9)) {
                            i14 = 33554432;
                        } else {
                            i14 = 67108864;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 512) != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function4)) {
                                i13 = 536870912;
                            } else {
                                i13 = 268435456;
                            }
                            i8 |= i13;
                        }
                        if ((i8 & 306783379) != 306783378) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i17 != 0) {
                                    eVar3 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i18 != 0) {
                                    function5 = null;
                                }
                                function9 = i9 == 0 ? function6 : null;
                                if (i11 != 0) {
                                    z9 = false;
                                } else {
                                    z9 = z6;
                                }
                                if ((i7 & 16) != 0) {
                                    x1VarF = je.f13960a.f(mVarA, 6);
                                    i8 &= -57345;
                                } else {
                                    x1VarF = x1Var2;
                                }
                                if ((i7 & 32) != 0) {
                                    jC = je.f13960a.c(mVarA, 6);
                                    i8 &= -458753;
                                } else {
                                    jC = j10;
                                }
                                if ((i7 & 64) != 0) {
                                    jD = je.f13960a.d(mVarA, 6);
                                    i8 &= -3670017;
                                } else {
                                    jD = j7;
                                }
                                if ((i7 & 128) != 0) {
                                    jB = je.f13960a.b(mVarA, 6);
                                    i8 &= -29360129;
                                } else {
                                    jB = j8;
                                }
                                if ((i7 & 256) != 0) {
                                    jE = je.f13960a.e(mVarA, 6);
                                    i8 &= -234881025;
                                } else {
                                    jE = j9;
                                }
                            } else {
                                mVarA.n();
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
                                eVar3 = eVar;
                                jE = j9;
                                function9 = function6;
                                z9 = z6;
                                x1VarF = x1Var2;
                                jC = j10;
                                jD = j7;
                                jB = j8;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                            }
                            androidx.compose.ui.e eVar4 = eVar3;
                            int i21 = i8 >> 9;
                            gf.c(eVar4, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i21 & 112) | (i21 & 896) | (i21 & 7168), 80);
                            eVar2 = eVar4;
                            mVar2 = mVarA;
                            if (w.P()) {
                                w.X();
                            }
                            x1Var3 = x1VarF;
                            function7 = function5;
                            j11 = jC;
                            j12 = jD;
                            j13 = jB;
                            z8 = z9;
                            j14 = jE;
                            function8 = function9;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            eVar2 = eVar;
                            function7 = function5;
                            function8 = function6;
                            z8 = z6;
                            x1Var3 = x1Var2;
                            j11 = j10;
                            j12 = j7;
                            j13 = j8;
                            j14 = j9;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.ve
                                public final Object invoke(Object obj, Object obj2) {
                                    return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 805306368;
                    if ((i8 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        androidx.compose.ui.e eVar5 = eVar3;
                        int i22 = i8 >> 9;
                        gf.c(eVar5, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i22 & 112) | (i22 & 896) | (i22 & 7168), 80);
                        eVar2 = eVar5;
                        mVar2 = mVarA;
                        if (w.P()) {
                            w.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z8 = z9;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        function7 = function5;
                        function8 = function6;
                        z8 = z6;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.ve
                            public final Object invoke(Object obj, Object obj2) {
                                return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                z6 = z5;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (mVarA.changed(x1Var2)) {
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
                        if (mVarA.x(j10)) {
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
                        if (mVarA.P(function4)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        androidx.compose.ui.e eVar6 = eVar3;
                        int i23 = i8 >> 9;
                        gf.c(eVar6, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i23 & 112) | (i23 & 896) | (i23 & 7168), 80);
                        eVar2 = eVar6;
                        mVar2 = mVarA;
                        if (w.P()) {
                            w.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z8 = z9;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        function7 = function5;
                        function8 = function6;
                        z8 = z6;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.ve
                            public final Object invoke(Object obj, Object obj2) {
                                return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    androidx.compose.ui.e eVar7 = eVar3;
                    int i24 = i8 >> 9;
                    gf.c(eVar7, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i24 & 112) | (i24 & 896) | (i24 & 7168), 80);
                    eVar2 = eVar7;
                    mVar2 = mVarA;
                    if (w.P()) {
                        w.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z8 = z9;
                    j14 = jE;
                    function8 = function9;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    function7 = function5;
                    function8 = function6;
                    z8 = z6;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ve
                        public final Object invoke(Object obj, Object obj2) {
                            return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            function6 = function3;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (mVarA.changed(x1Var2)) {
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
                        if (mVarA.x(j10)) {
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
                        if (mVarA.P(function4)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        androidx.compose.ui.e eVar8 = eVar3;
                        int i25 = i8 >> 9;
                        gf.c(eVar8, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i25 & 112) | (i25 & 896) | (i25 & 7168), 80);
                        eVar2 = eVar8;
                        mVar2 = mVarA;
                        if (w.P()) {
                            w.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z8 = z9;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        function7 = function5;
                        function8 = function6;
                        z8 = z6;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.ve
                            public final Object invoke(Object obj, Object obj2) {
                                return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    androidx.compose.ui.e eVar9 = eVar3;
                    int i26 = i8 >> 9;
                    gf.c(eVar9, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i26 & 112) | (i26 & 896) | (i26 & 7168), 80);
                    eVar2 = eVar9;
                    mVar2 = mVarA;
                    if (w.P()) {
                        w.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z8 = z9;
                    j14 = jE;
                    function8 = function9;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    function7 = function5;
                    function8 = function6;
                    z8 = z6;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ve
                        public final Object invoke(Object obj, Object obj2) {
                            return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z6 = z5;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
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
                    if (mVarA.x(j10)) {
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
                    if (mVarA.P(function4)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    androidx.compose.ui.e eVar10 = eVar3;
                    int i27 = i8 >> 9;
                    gf.c(eVar10, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i27 & 112) | (i27 & 896) | (i27 & 7168), 80);
                    eVar2 = eVar10;
                    mVar2 = mVarA;
                    if (w.P()) {
                        w.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z8 = z9;
                    j14 = jE;
                    function8 = function9;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    function7 = function5;
                    function8 = function6;
                    z8 = z6;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ve
                        public final Object invoke(Object obj, Object obj2) {
                            return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                androidx.compose.ui.e eVar11 = eVar3;
                int i28 = i8 >> 9;
                gf.c(eVar11, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i28 & 112) | (i28 & 896) | (i28 & 7168), 80);
                eVar2 = eVar11;
                mVar2 = mVarA;
                if (w.P()) {
                    w.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z8 = z9;
                j14 = jE;
                function8 = function9;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                function7 = function5;
                function8 = function6;
                z8 = z6;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ve
                    public final Object invoke(Object obj, Object obj2) {
                        return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        x1Var2 = x1Var;
                        if (mVarA.changed(x1Var2)) {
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
                        if (mVarA.x(j10)) {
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
                        if (mVarA.P(function4)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        } else {
                            if (i17 != 0) {
                                eVar3 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i18 != 0) {
                                function5 = null;
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z6;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarF = je.f13960a.f(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarF = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                jC = je.f13960a.c(mVarA, 6);
                                i8 &= -458753;
                            } else {
                                jC = j10;
                            }
                            if ((i7 & 64) != 0) {
                                jD = je.f13960a.d(mVarA, 6);
                                i8 &= -3670017;
                            } else {
                                jD = j7;
                            }
                            if ((i7 & 128) != 0) {
                                jB = je.f13960a.b(mVarA, 6);
                                i8 &= -29360129;
                            } else {
                                jB = j8;
                            }
                            if ((i7 & 256) != 0) {
                                jE = je.f13960a.e(mVarA, 6);
                                i8 &= -234881025;
                            } else {
                                jE = j9;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                        }
                        androidx.compose.ui.e eVar12 = eVar3;
                        int i29 = i8 >> 9;
                        gf.c(eVar12, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i29 & 112) | (i29 & 896) | (i29 & 7168), 80);
                        eVar2 = eVar12;
                        mVar2 = mVarA;
                        if (w.P()) {
                            w.X();
                        }
                        x1Var3 = x1VarF;
                        function7 = function5;
                        j11 = jC;
                        j12 = jD;
                        j13 = jB;
                        z8 = z9;
                        j14 = jE;
                        function8 = function9;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar2 = eVar;
                        function7 = function5;
                        function8 = function6;
                        z8 = z6;
                        x1Var3 = x1Var2;
                        j11 = j10;
                        j12 = j7;
                        j13 = j8;
                        j14 = j9;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.ve
                            public final Object invoke(Object obj, Object obj2) {
                                return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    androidx.compose.ui.e eVar13 = eVar3;
                    int i210 = i8 >> 9;
                    gf.c(eVar13, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i210 & 112) | (i210 & 896) | (i210 & 7168), 80);
                    eVar2 = eVar13;
                    mVar2 = mVarA;
                    if (w.P()) {
                        w.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z8 = z9;
                    j14 = jE;
                    function8 = function9;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    function7 = function5;
                    function8 = function6;
                    z8 = z6;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ve
                        public final Object invoke(Object obj, Object obj2) {
                            return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z6 = z5;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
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
                    if (mVarA.x(j10)) {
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
                    if (mVarA.P(function4)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    androidx.compose.ui.e eVar14 = eVar3;
                    int i211 = i8 >> 9;
                    gf.c(eVar14, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i211 & 112) | (i211 & 896) | (i211 & 7168), 80);
                    eVar2 = eVar14;
                    mVar2 = mVarA;
                    if (w.P()) {
                        w.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z8 = z9;
                    j14 = jE;
                    function8 = function9;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    function7 = function5;
                    function8 = function6;
                    z8 = z6;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ve
                        public final Object invoke(Object obj, Object obj2) {
                            return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                androidx.compose.ui.e eVar15 = eVar3;
                int i212 = i8 >> 9;
                gf.c(eVar15, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i212 & 112) | (i212 & 896) | (i212 & 7168), 80);
                eVar2 = eVar15;
                mVar2 = mVarA;
                if (w.P()) {
                    w.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z8 = z9;
                j14 = jE;
                function8 = function9;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                function7 = function5;
                function8 = function6;
                z8 = z6;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ve
                    public final Object invoke(Object obj, Object obj2) {
                        return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        function6 = function3;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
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
                    if (mVarA.x(j10)) {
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
                    if (mVarA.P(function4)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i18 != 0) {
                            function5 = null;
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i8 &= -458753;
                        } else {
                            jC = j10;
                        }
                        if ((i7 & 64) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i8 &= -3670017;
                        } else {
                            jD = j7;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i8 &= -29360129;
                        } else {
                            jB = j8;
                        }
                        if ((i7 & 256) != 0) {
                            jE = je.f13960a.e(mVarA, 6);
                            i8 &= -234881025;
                        } else {
                            jE = j9;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                    }
                    androidx.compose.ui.e eVar16 = eVar3;
                    int i213 = i8 >> 9;
                    gf.c(eVar16, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i213 & 112) | (i213 & 896) | (i213 & 7168), 80);
                    eVar2 = eVar16;
                    mVar2 = mVarA;
                    if (w.P()) {
                        w.X();
                    }
                    x1Var3 = x1VarF;
                    function7 = function5;
                    j11 = jC;
                    j12 = jD;
                    j13 = jB;
                    z8 = z9;
                    j14 = jE;
                    function8 = function9;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar2 = eVar;
                    function7 = function5;
                    function8 = function6;
                    z8 = z6;
                    x1Var3 = x1Var2;
                    j11 = j10;
                    j12 = j7;
                    j13 = j8;
                    j14 = j9;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ve
                        public final Object invoke(Object obj, Object obj2) {
                            return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                androidx.compose.ui.e eVar17 = eVar3;
                int i214 = i8 >> 9;
                gf.c(eVar17, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i214 & 112) | (i214 & 896) | (i214 & 7168), 80);
                eVar2 = eVar17;
                mVar2 = mVarA;
                if (w.P()) {
                    w.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z8 = z9;
                j14 = jE;
                function8 = function9;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                function7 = function5;
                function8 = function6;
                z8 = z6;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ve
                    public final Object invoke(Object obj, Object obj2) {
                        return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z6 = z5;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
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
                if (mVarA.x(j10)) {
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
                if (mVarA.P(function4)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i8 |= i13;
            }
            if ((i8 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                } else {
                    if (i17 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i18 != 0) {
                        function5 = null;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i8 &= -458753;
                    } else {
                        jC = j10;
                    }
                    if ((i7 & 64) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i8 &= -3670017;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i8 &= -29360129;
                    } else {
                        jB = j8;
                    }
                    if ((i7 & 256) != 0) {
                        jE = je.f13960a.e(mVarA, 6);
                        i8 &= -234881025;
                    } else {
                        jE = j9;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                }
                androidx.compose.ui.e eVar18 = eVar3;
                int i215 = i8 >> 9;
                gf.c(eVar18, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i215 & 112) | (i215 & 896) | (i215 & 7168), 80);
                eVar2 = eVar18;
                mVar2 = mVarA;
                if (w.P()) {
                    w.X();
                }
                x1Var3 = x1VarF;
                function7 = function5;
                j11 = jC;
                j12 = jD;
                j13 = jB;
                z8 = z9;
                j14 = jE;
                function8 = function9;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar2 = eVar;
                function7 = function5;
                function8 = function6;
                z8 = z6;
                x1Var3 = x1Var2;
                j11 = j10;
                j12 = j7;
                j13 = j8;
                j14 = j9;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ve
                    public final Object invoke(Object obj, Object obj2) {
                        return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i8 & 306783379) != 306783378) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i17 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i18 != 0) {
                    function5 = null;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z6;
                }
                if ((i7 & 16) != 0) {
                    x1VarF = je.f13960a.f(mVarA, 6);
                    i8 &= -57345;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    jC = je.f13960a.c(mVarA, 6);
                    i8 &= -458753;
                } else {
                    jC = j10;
                }
                if ((i7 & 64) != 0) {
                    jD = je.f13960a.d(mVarA, 6);
                    i8 &= -3670017;
                } else {
                    jD = j7;
                }
                if ((i7 & 128) != 0) {
                    jB = je.f13960a.b(mVarA, 6);
                    i8 &= -29360129;
                } else {
                    jB = j8;
                }
                if ((i7 & 256) != 0) {
                    jE = je.f13960a.e(mVarA, 6);
                    i8 &= -234881025;
                } else {
                    jE = j9;
                }
            } else {
                if (i17 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i18 != 0) {
                    function5 = null;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z6;
                }
                if ((i7 & 16) != 0) {
                    x1VarF = je.f13960a.f(mVarA, 6);
                    i8 &= -57345;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    jC = je.f13960a.c(mVarA, 6);
                    i8 &= -458753;
                } else {
                    jC = j10;
                }
                if ((i7 & 64) != 0) {
                    jD = je.f13960a.d(mVarA, 6);
                    i8 &= -3670017;
                } else {
                    jD = j7;
                }
                if ((i7 & 128) != 0) {
                    jB = je.f13960a.b(mVarA, 6);
                    i8 &= -29360129;
                } else {
                    jB = j8;
                }
                if ((i7 & 256) != 0) {
                    jE = je.f13960a.e(mVarA, 6);
                    i8 &= -234881025;
                } else {
                    jE = j9;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1218779924, i8, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
            }
            androidx.compose.ui.e eVar19 = eVar3;
            int i216 = i8 >> 9;
            gf.c(eVar19, x1VarF, jC, jD, 0.0f, r0.f18703a.d(), null, v1.v.e(-1343524879, true, new b(z9, function5, function4, function9, jB, jE), mVarA, 54), mVarA, (i8 & 14) | 12779520 | (i216 & 112) | (i216 & 896) | (i216 & 7168), 80);
            eVar2 = eVar19;
            mVar2 = mVarA;
            if (w.P()) {
                w.X();
            }
            x1Var3 = x1VarF;
            function7 = function5;
            j11 = jC;
            j12 = jD;
            j13 = jB;
            z8 = z9;
            j14 = jE;
            function8 = function9;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
            function7 = function5;
            function8 = function6;
            z8 = z6;
            x1Var3 = x1Var2;
            j11 = j10;
            j12 = j7;
            j13 = j8;
            j14 = j9;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ve
                public final Object invoke(Object obj, Object obj2) {
                    return ze.k(eVar2, function7, function8, z8, x1Var3, j11, j12, j13, j14, function4, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
    public static final void j(@NotNull final ie ieVar, @Nullable androidx.compose.ui.e eVar, boolean z5, @Nullable x1 x1Var, long j6, long j7, long j8, long j9, long j10, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z6;
        int i10;
        x1 x1Var2;
        long j11;
        long j12;
        int i11;
        int i12;
        boolean z7;
        p008n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final boolean z8;
        final x1 x1Var3;
        final long j13;
        final long j14;
        final long j15;
        final long j16;
        final long j17;
        w3 w3VarC;
        boolean z9;
        x1 x1VarF;
        long jC;
        long jD;
        long jA;
        long jB;
        long jE;
        boolean z10;
        String actionLabel;
        v1.b bVarE;
        v1.b bVar;
        int i13;
        int i14;
        int i15;
        p008n1.m mVarA = mVar.A(274621471);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(ieVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        x1Var2 = x1Var;
                        int i17 = mVarA.changed(x1Var2) ? 2048 : 1024;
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
                        int i18 = mVarA.x(j11) ? 16384 : 8192;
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
                        int i19 = mVarA.x(j12) ? 131072 : 65536;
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
                        int i20 = mVarA.x(j8) ? 1048576 : 524288;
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
                    if ((i7 & 128) == 0 || !mVarA.x(j9)) {
                        i14 = 4194304;
                    } else {
                        i14 = 8388608;
                    }
                    i11 |= i14;
                }
                if ((100663296 & i6) != 0) {
                    if ((i7 & 256) == 0 || !mVarA.x(j10)) {
                        i13 = 33554432;
                    } else {
                        i13 = 67108864;
                    }
                    i11 |= i13;
                }
                if ((38347923 & i11) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i11 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0 || mVarA.p()) {
                        if (i12 != 0) {
                            eVar3 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i9 != 0) {
                            z9 = false;
                        } else {
                            z9 = z6;
                        }
                        if ((i7 & 8) != 0) {
                            x1VarF = je.f13960a.f(mVarA, 6);
                            i11 &= -7169;
                        } else {
                            x1VarF = x1Var2;
                        }
                        if ((i7 & 16) != 0) {
                            jC = je.f13960a.c(mVarA, 6);
                            i11 &= -57345;
                        } else {
                            jC = j11;
                        }
                        if ((i7 & 32) != 0) {
                            jD = je.f13960a.d(mVarA, 6);
                            i11 &= -458753;
                        } else {
                            jD = j12;
                        }
                        if ((i7 & 64) != 0) {
                            jA = je.f13960a.a(mVarA, 6);
                            i11 &= -3670017;
                        } else {
                            jA = j8;
                        }
                        if ((i7 & 128) != 0) {
                            jB = je.f13960a.b(mVarA, 6);
                            i11 &= -29360129;
                        } else {
                            jB = j9;
                        }
                        if ((i7 & 256) != 0) {
                            i11 &= -234881025;
                            jE = je.f13960a.e(mVarA, 6);
                        } else {
                            jE = j10;
                        }
                        z10 = z9;
                    } else {
                        mVarA.n();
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
                        eVar3 = eVar2;
                        z10 = z6;
                        x1VarF = x1Var2;
                        jC = j11;
                        jD = j12;
                        jA = j8;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
                    }
                    actionLabel = ieVar.getVisuals().getActionLabel();
                    bVarE = null;
                    if (actionLabel != null) {
                        mVarA.s(-663815981);
                        v1.b bVarE2 = v1.v.e(-1378313599, true, new d(jA, ieVar, actionLabel), mVarA, 54);
                        mVarA.q();
                        bVar = bVarE2;
                    } else {
                        mVarA.s(-663517017);
                        mVarA.q();
                        bVar = null;
                    }
                    if (ieVar.getVisuals().getWithDismissAction()) {
                        mVarA.s(-663364652);
                        bVarE = v1.v.e(-1812633777, true, new e(ieVar), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(-662974393);
                        mVarA.q();
                    }
                    int i21 = i11 << 3;
                    mVar2 = mVarA;
                    i(p2.n(eVar3, h.h(12)), bVar, bVarE, z10, x1VarF, jC, jD, jB, jE, v1.v.e(-1266389126, true, new c(ieVar), mVarA, 54), mVar2, (i21 & 3670016) | (i21 & 7168) | 805306368 | (57344 & i21) | (458752 & i21) | (29360128 & i11) | (234881024 & i11), 0);
                    if (w.P()) {
                        w.X();
                    }
                    j15 = jA;
                    z8 = z10;
                    x1Var3 = x1VarF;
                    j13 = jC;
                    j14 = jD;
                    j16 = jB;
                    j17 = jE;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    z8 = z6;
                    x1Var3 = x1Var2;
                    j13 = j11;
                    j14 = j12;
                    j15 = j8;
                    j16 = j9;
                    j17 = j10;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ue
                        public final Object invoke(Object obj, Object obj2) {
                            return ze.l(ieVar, eVar3, z8, x1Var3, j13, j14, j15, j16, j17, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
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
                    if (mVarA.x(j11)) {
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
                    if (mVarA.x(j12)) {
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
                    if (mVarA.x(j8)) {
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
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i11 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = je.f13960a.a(mVarA, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = je.f13960a.e(mVarA, 6);
                    } else {
                        jE = j10;
                    }
                    z10 = z9;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = je.f13960a.a(mVarA, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = je.f13960a.e(mVarA, 6);
                    } else {
                        jE = j10;
                    }
                    z10 = z9;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
                }
                actionLabel = ieVar.getVisuals().getActionLabel();
                bVarE = null;
                if (actionLabel != null) {
                    mVarA.s(-663815981);
                    v1.b bVarE3 = v1.v.e(-1378313599, true, new d(jA, ieVar, actionLabel), mVarA, 54);
                    mVarA.q();
                    bVar = bVarE3;
                } else {
                    mVarA.s(-663517017);
                    mVarA.q();
                    bVar = null;
                }
                if (ieVar.getVisuals().getWithDismissAction()) {
                    mVarA.s(-663364652);
                    bVarE = v1.v.e(-1812633777, true, new e(ieVar), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(-662974393);
                    mVarA.q();
                }
                int i22 = i11 << 3;
                mVar2 = mVarA;
                i(p2.n(eVar3, h.h(12)), bVar, bVarE, z10, x1VarF, jC, jD, jB, jE, v1.v.e(-1266389126, true, new c(ieVar), mVarA, 54), mVar2, (i22 & 3670016) | (i22 & 7168) | 805306368 | (57344 & i22) | (458752 & i22) | (29360128 & i11) | (234881024 & i11), 0);
                if (w.P()) {
                    w.X();
                }
                j15 = jA;
                z8 = z10;
                x1Var3 = x1VarF;
                j13 = jC;
                j14 = jD;
                j16 = jB;
                j17 = jE;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var3 = x1Var2;
                j13 = j11;
                j14 = j12;
                j15 = j8;
                j16 = j9;
                j17 = j10;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ue
                    public final Object invoke(Object obj, Object obj2) {
                        return ze.l(ieVar, eVar3, z8, x1Var3, j13, j14, j15, j16, j17, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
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
                    if (mVarA.x(j11)) {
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
                    if (mVarA.x(j12)) {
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
                    if (mVarA.x(j8)) {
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
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i11 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = je.f13960a.a(mVarA, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = je.f13960a.e(mVarA, 6);
                    } else {
                        jE = j10;
                    }
                    z10 = z9;
                } else {
                    if (i12 != 0) {
                        eVar3 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        z9 = false;
                    } else {
                        z9 = z6;
                    }
                    if ((i7 & 8) != 0) {
                        x1VarF = je.f13960a.f(mVarA, 6);
                        i11 &= -7169;
                    } else {
                        x1VarF = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jC = je.f13960a.c(mVarA, 6);
                        i11 &= -57345;
                    } else {
                        jC = j11;
                    }
                    if ((i7 & 32) != 0) {
                        jD = je.f13960a.d(mVarA, 6);
                        i11 &= -458753;
                    } else {
                        jD = j12;
                    }
                    if ((i7 & 64) != 0) {
                        jA = je.f13960a.a(mVarA, 6);
                        i11 &= -3670017;
                    } else {
                        jA = j8;
                    }
                    if ((i7 & 128) != 0) {
                        jB = je.f13960a.b(mVarA, 6);
                        i11 &= -29360129;
                    } else {
                        jB = j9;
                    }
                    if ((i7 & 256) != 0) {
                        i11 &= -234881025;
                        jE = je.f13960a.e(mVarA, 6);
                    } else {
                        jE = j10;
                    }
                    z10 = z9;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
                }
                actionLabel = ieVar.getVisuals().getActionLabel();
                bVarE = null;
                if (actionLabel != null) {
                    mVarA.s(-663815981);
                    v1.b bVarE4 = v1.v.e(-1378313599, true, new d(jA, ieVar, actionLabel), mVarA, 54);
                    mVarA.q();
                    bVar = bVarE4;
                } else {
                    mVarA.s(-663517017);
                    mVarA.q();
                    bVar = null;
                }
                if (ieVar.getVisuals().getWithDismissAction()) {
                    mVarA.s(-663364652);
                    bVarE = v1.v.e(-1812633777, true, new e(ieVar), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(-662974393);
                    mVarA.q();
                }
                int i23 = i11 << 3;
                mVar2 = mVarA;
                i(p2.n(eVar3, h.h(12)), bVar, bVarE, z10, x1VarF, jC, jD, jB, jE, v1.v.e(-1266389126, true, new c(ieVar), mVarA, 54), mVar2, (i23 & 3670016) | (i23 & 7168) | 805306368 | (57344 & i23) | (458752 & i23) | (29360128 & i11) | (234881024 & i11), 0);
                if (w.P()) {
                    w.X();
                }
                j15 = jA;
                z8 = z10;
                x1Var3 = x1VarF;
                j13 = jC;
                j14 = jD;
                j16 = jB;
                j17 = jE;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                z8 = z6;
                x1Var3 = x1Var2;
                j13 = j11;
                j14 = j12;
                j15 = j8;
                j16 = j9;
                j17 = j10;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ue
                    public final Object invoke(Object obj, Object obj2) {
                        return ze.l(ieVar, eVar3, z8, x1Var3, j13, j14, j15, j16, j17, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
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
                if (mVarA.x(j11)) {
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
                if (mVarA.x(j12)) {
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
                if (mVarA.x(j8)) {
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
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i11 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    z9 = false;
                } else {
                    z9 = z6;
                }
                if ((i7 & 8) != 0) {
                    x1VarF = je.f13960a.f(mVarA, 6);
                    i11 &= -7169;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jC = je.f13960a.c(mVarA, 6);
                    i11 &= -57345;
                } else {
                    jC = j11;
                }
                if ((i7 & 32) != 0) {
                    jD = je.f13960a.d(mVarA, 6);
                    i11 &= -458753;
                } else {
                    jD = j12;
                }
                if ((i7 & 64) != 0) {
                    jA = je.f13960a.a(mVarA, 6);
                    i11 &= -3670017;
                } else {
                    jA = j8;
                }
                if ((i7 & 128) != 0) {
                    jB = je.f13960a.b(mVarA, 6);
                    i11 &= -29360129;
                } else {
                    jB = j9;
                }
                if ((i7 & 256) != 0) {
                    i11 &= -234881025;
                    jE = je.f13960a.e(mVarA, 6);
                } else {
                    jE = j10;
                }
                z10 = z9;
            } else {
                if (i12 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    z9 = false;
                } else {
                    z9 = z6;
                }
                if ((i7 & 8) != 0) {
                    x1VarF = je.f13960a.f(mVarA, 6);
                    i11 &= -7169;
                } else {
                    x1VarF = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jC = je.f13960a.c(mVarA, 6);
                    i11 &= -57345;
                } else {
                    jC = j11;
                }
                if ((i7 & 32) != 0) {
                    jD = je.f13960a.d(mVarA, 6);
                    i11 &= -458753;
                } else {
                    jD = j12;
                }
                if ((i7 & 64) != 0) {
                    jA = je.f13960a.a(mVarA, 6);
                    i11 &= -3670017;
                } else {
                    jA = j8;
                }
                if ((i7 & 128) != 0) {
                    jB = je.f13960a.b(mVarA, 6);
                    i11 &= -29360129;
                } else {
                    jB = j9;
                }
                if ((i7 & 256) != 0) {
                    i11 &= -234881025;
                    jE = je.f13960a.e(mVarA, 6);
                } else {
                    jE = j10;
                }
                z10 = z9;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(274621471, i11, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
            }
            actionLabel = ieVar.getVisuals().getActionLabel();
            bVarE = null;
            if (actionLabel != null) {
                mVarA.s(-663815981);
                v1.b bVarE5 = v1.v.e(-1378313599, true, new d(jA, ieVar, actionLabel), mVarA, 54);
                mVarA.q();
                bVar = bVarE5;
            } else {
                mVarA.s(-663517017);
                mVarA.q();
                bVar = null;
            }
            if (ieVar.getVisuals().getWithDismissAction()) {
                mVarA.s(-663364652);
                bVarE = v1.v.e(-1812633777, true, new e(ieVar), mVarA, 54);
                mVarA.q();
            } else {
                mVarA.s(-662974393);
                mVarA.q();
            }
            int i24 = i11 << 3;
            mVar2 = mVarA;
            i(p2.n(eVar3, h.h(12)), bVar, bVarE, z10, x1VarF, jC, jD, jB, jE, v1.v.e(-1266389126, true, new c(ieVar), mVarA, 54), mVar2, (i24 & 3670016) | (i24 & 7168) | 805306368 | (57344 & i24) | (458752 & i24) | (29360128 & i11) | (234881024 & i11), 0);
            if (w.P()) {
                w.X();
            }
            j15 = jA;
            z8 = z10;
            x1Var3 = x1VarF;
            j13 = jC;
            j14 = jD;
            j16 = jB;
            j17 = jE;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            z8 = z6;
            x1Var3 = x1Var2;
            j13 = j11;
            j14 = j12;
            j15 = j8;
            j16 = j9;
            j17 = j10;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ue
                public final Object invoke(Object obj, Object obj2) {
                    return ze.l(ieVar, eVar3, z8, x1Var3, j13, j14, j15, j16, j17, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.e eVar, Function2 function2, Function2 function3, boolean z5, x1 x1Var, long j6, long j7, long j8, long j9, Function2 function4, int i6, int i7, p008n1.m mVar, int i8) {
        i(eVar, function2, function3, z5, x1Var, j6, j7, j8, j9, function4, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ie ieVar, androidx.compose.ui.e eVar, boolean z5, x1 x1Var, long j6, long j7, long j8, long j9, long j10, int i6, int i7, p008n1.m mVar, int i8) {
        j(ieVar, eVar, z5, x1Var, j6, j7, j8, j9, j10, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
