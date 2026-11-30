package p005g1;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import u2.c0;
import u2.e0;
import u2.w0;
import u3.b;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001al\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022'\u0010\f\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a~\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022)\b\u0002\u0010\f\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Lkotlin/Function1;", "", "Lg1/wd;", "Lkotlin/ParameterName;", "name", "tabPositions", "", "indicator", "Lkotlin/Function0;", "divider", "tabs", "d", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "", "selectedTabIndex", "c", "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ce {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<List<? extends TabPosition>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12892a;

        a(int i6) {
            this.f12892a = i6;
        }

        public final void a(List<TabPosition> list, Composer composer, int i6) {
            if (d.P()) {
                d.Y(906699528, i6, -1, "androidx.compose.material3.TabRow.<anonymous> (TabRow.kt:1340)");
            }
            if (this.f12892a < list.size()) {
                composer.v(436390614);
                yd ydVar = yd.f15487a;
                ydVar.b(ydVar.f(Modifier.INSTANCE, list.get(this.f12892a)), 0.0f, 0L, composer, 3072, 6);
                composer.t();
            } else {
                composer.v(436548218);
                composer.t();
            }
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((List) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowWithSubcomposeImpl$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1427:1\n1282#2,6:1428\n70#3,6:1434\n34#3,6:1440\n34#3,6:1446\n269#3,3:1452\n34#3,6:1455\n272#3:1461\n150#3,3:1462\n34#3,6:1465\n153#3:1471\n68#4:1472\n52#4:1473\n68#4:1475\n113#5:1474\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowWithSubcomposeImpl$1\n*L\n769#1:1428,6\n806#1:1434,6\n810#1:1440,6\n816#1:1446,6\n778#1:1452,3\n778#1:1455,6\n778#1:1461\n783#1:1462,3\n783#1:1465,6\n783#1:1471\n799#1:1472\n799#1:1473\n802#1:1475\n801#1:1474\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f12893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f12894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<List<TabPosition>, Composer, Integer, Unit> f12895c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<List<TabPosition>, Composer, Integer, Unit> f12896a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<TabPosition> f12897b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, List<TabPosition> list) {
                this.f12896a = function3;
                this.f12897b = list;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(1918742627, i6, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:814)");
                }
                this.f12896a.invoke(this.f12897b, composer, 0);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function4) {
            this.f12893a = function2;
            this.f12894b = function3;
            this.f12895c = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 d(Function2 function2, final Function2 function3, final Function3 function4, final w0 w0Var, final u3.b bVar) {
            final int iL = u3.b.l(bVar.getValue());
            List<c0> listU0 = w0Var.U0(fe.Tabs, function2);
            int size = listU0.size();
            final Ref.IntRef intRef = new Ref.IntRef();
            if (size > 0) {
                intRef.element = iL / size;
            }
            Integer numValueOf = 0;
            List<c0> list = listU0;
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                numValueOf = Integer.valueOf(Math.max(listU0.get(i6).S(intRef.element), numValueOf.intValue()));
            }
            final int iIntValue = numValueOf.intValue();
            final ArrayList arrayList = new ArrayList(listU0.size());
            int size3 = list.size();
            for (int i7 = 0; i7 < size3; i7++) {
                c0 c0Var = listU0.get(i7);
                long value = bVar.getValue();
                int i8 = intRef.element;
                arrayList.add(c0Var.n0(u3.b.c(value, i8, i8, iIntValue, iIntValue)));
            }
            final ArrayList arrayList2 = new ArrayList(size);
            for (int i9 = 0; i9 < size; i9++) {
                arrayList2.add(new TabPosition(h.h(w0Var.z0(intRef.element) * i9), w0Var.z0(intRef.element), ((h) ComparisonsKt.maxOf(h.e(h.h(w0Var.z0(Math.min(listU0.get(i9).m0(iIntValue), intRef.element)) - h.h(ud.t() * 2))), h.e(h.h(24)))).getValue(), null));
            }
            return m.q1(w0Var, iL, iIntValue, null, new Function1() { // from class: g1.ee
                public final Object invoke(Object obj) {
                    return ce.b.e(arrayList, w0Var, function3, intRef, bVar, iIntValue, function4, arrayList2, iL, (v.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(List list, w0 w0Var, Function2 function2, Ref.IntRef intRef, u3.b bVar, int i6, Function3 function3, List list2, int i7, v.a aVar) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                v.a.R(aVar, (v) list.get(i8), i8 * intRef.element, 0, 0.0f, 4, null);
            }
            List<c0> listU0 = w0Var.U0(fe.Divider, function2);
            int size2 = listU0.size();
            for (int i9 = 0; i9 < size2; i9++) {
                v vVarN0 = listU0.get(i9).n0(u3.b.d(bVar.getValue(), 0, 0, 0, 0, 11, null));
                v.a.R(aVar, vVarN0, 0, i6 - vVarN0.getHeight(), 0.0f, 4, null);
            }
            List<c0> listU1 = w0Var.U0(fe.Indicator, s1.v.c(1918742627, true, new a(function3, list2)));
            int size3 = listU1.size();
            for (int i10 = 0; i10 < size3; i10++) {
                v.a.R(aVar, listU1.get(i10).n0(u3.b.INSTANCE.c(i7, i6)), 0, 0, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        public final void c(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1815327065, i6, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:768)");
            }
            Modifier modifierH = g3.h(Modifier.INSTANCE, 0.0f, 1, null);
            boolean zChanged = composer.changed(this.f12893a) | composer.changed(this.f12894b) | composer.changed(this.f12895c);
            final Function2<Composer, Integer, Unit> function2 = this.f12893a;
            final Function2<Composer, Integer, Unit> function3 = this.f12894b;
            final Function3<List<TabPosition>, Composer, Integer, Unit> function4 = this.f12895c;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function2() { // from class: g1.de
                    public final Object invoke(Object obj, Object obj2) {
                        return ce.b.d(function2, function3, function4, (w0) obj, (b) obj2);
                    }
                };
                composer.I(objO);
            }
            f0.a(modifierH, (Function2) objO, composer, 6, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0115  */
    /* JADX WARN: Code duplicated, block: B:105:0x0121  */
    /* JADX WARN: Code duplicated, block: B:106:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x013d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0140  */
    /* JADX WARN: Code duplicated, block: B:112:0x0151  */
    /* JADX WARN: Code duplicated, block: B:115:0x0164  */
    /* JADX WARN: Code duplicated, block: B:118:0x017e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0189  */
    /* JADX WARN: Code duplicated, block: B:123:0x019a  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009a  */
    /* JADX WARN: Code duplicated, block: B:63:0x009d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x010b  */
    /* JADX WARN: Code duplicated, block: B:99:0x010e  */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Replaced with PrimaryTabRow and SecondaryTabRow.", replaceWith = @ReplaceWith(expression = "SecondaryTabRow(selectedTabIndex, modifier, containerColor, contentColor, indicator, divider, tabs)", imports = {}))
    public static final void c(final int i6, Modifier modifier, long j6, long j7, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function4, Composer composer, final int i7, final int i8) {
        int i9;
        long jD;
        long j8;
        int i10;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function5;
        int i11;
        int i12;
        Function2<? super Composer, ? super Integer, Unit> function6;
        int i13;
        int i14;
        boolean z6;
        Composer composer2;
        final Modifier modifier2;
        final long j9;
        final long j10;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function7;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        d3 d3VarF;
        Modifier modifier3;
        long jE;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3E;
        Modifier modifier4;
        long j11;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function9;
        Function2<? super Composer, ? super Integer, Unit> function2A;
        int i15;
        long j12;
        Composer composerD = composer.D(1445190381);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (composerD.z(i6) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i16 = i8 & 2;
        if (i16 == 0) {
            if ((i7 & 48) == 0) {
                i9 |= composerD.changed(modifier) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    jD = j6;
                    int i17 = composerD.A(jD) ? 256 : 128;
                    i9 |= i17;
                } else {
                    jD = j6;
                }
                i9 |= i17;
            } else {
                jD = j6;
            }
            if ((i7 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    j8 = j7;
                    int i18 = composerD.A(j8) ? 2048 : 1024;
                    i9 |= i18;
                } else {
                    j8 = j7;
                }
                i9 |= i18;
            } else {
                j8 = j7;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i7 & 24576) == 0) {
                    function5 = function3;
                    if (composerD.R(function5)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 32;
                if (i12 != 0) {
                    if ((196608 & i7) == 0) {
                        function6 = function2;
                        if (composerD.R(function6)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i9 |= i13;
                    }
                    if ((i8 & 64) != 0) {
                        if ((i7 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                        if ((i9 & 599187) != 599186) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i7 & 1) != 0 || composerD.s()) {
                                if (i16 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if ((i8 & 4) != 0) {
                                    jD = yd.f15487a.d(composerD, 6);
                                    i9 &= -897;
                                }
                                if ((i8 & 8) != 0) {
                                    jE = yd.f15487a.e(composerD, 6);
                                    i9 &= -7169;
                                } else {
                                    jE = j8;
                                }
                                if (i10 != 0) {
                                    function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                                } else {
                                    function3E = function5;
                                }
                                if (i12 != 0) {
                                    modifier4 = modifier3;
                                    j12 = jE;
                                    j11 = jD;
                                    function9 = function3E;
                                    function2A = l2.f13848a.a();
                                    i15 = 1445190381;
                                } else {
                                    modifier4 = modifier3;
                                    j11 = jD;
                                    function9 = function3E;
                                    function2A = function6;
                                    i15 = 1445190381;
                                    j12 = jE;
                                }
                            } else {
                                composerD.r();
                                if ((i8 & 4) != 0) {
                                    i9 &= -897;
                                }
                                if ((i8 & 8) != 0) {
                                    i9 &= -7169;
                                }
                                modifier4 = modifier;
                                function9 = function5;
                                function2A = function6;
                                i15 = 1445190381;
                                j11 = jD;
                                j12 = j8;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                            }
                            composer2 = composerD;
                            d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                            if (d.P()) {
                                d.X();
                            }
                            modifier2 = modifier4;
                            j9 = j11;
                            j10 = j12;
                            function7 = function9;
                            function8 = function2A;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            j9 = jD;
                            j10 = j8;
                            function7 = function5;
                            function8 = function6;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ae
                                public final Object invoke(Object obj, Object obj2) {
                                    return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 1572864;
                    if ((i9 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                        }
                        composer2 = composerD;
                        d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                        if (d.P()) {
                            d.X();
                        }
                        modifier2 = modifier4;
                        j9 = j11;
                        j10 = j12;
                        function7 = function9;
                        function8 = function2A;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        j9 = jD;
                        j10 = j8;
                        function7 = function5;
                        function8 = function6;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ae
                            public final Object invoke(Object obj, Object obj2) {
                                return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                function6 = function2;
                if ((i8 & 64) != 0) {
                    if ((i7 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                    if ((i9 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                        }
                        composer2 = composerD;
                        d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                        if (d.P()) {
                            d.X();
                        }
                        modifier2 = modifier4;
                        j9 = j11;
                        j10 = j12;
                        function7 = function9;
                        function8 = function2A;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        j9 = jD;
                        j10 = j8;
                        function7 = function5;
                        function8 = function6;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ae
                            public final Object invoke(Object obj, Object obj2) {
                                return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 1572864;
                if ((i9 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                    }
                    composer2 = composerD;
                    d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier4;
                    j9 = j11;
                    j10 = j12;
                    function7 = function9;
                    function8 = function2A;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j9 = jD;
                    j10 = j8;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ae
                        public final Object invoke(Object obj, Object obj2) {
                            return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function5 = function3;
            i12 = i8 & 32;
            if (i12 != 0) {
                if ((196608 & i7) == 0) {
                    function6 = function2;
                    if (composerD.R(function6)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
                if ((i8 & 64) != 0) {
                    if ((i7 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                    if ((i9 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                        }
                        composer2 = composerD;
                        d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                        if (d.P()) {
                            d.X();
                        }
                        modifier2 = modifier4;
                        j9 = j11;
                        j10 = j12;
                        function7 = function9;
                        function8 = function2A;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        j9 = jD;
                        j10 = j8;
                        function7 = function5;
                        function8 = function6;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ae
                            public final Object invoke(Object obj, Object obj2) {
                                return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 1572864;
                if ((i9 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                    }
                    composer2 = composerD;
                    d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier4;
                    j9 = j11;
                    j10 = j12;
                    function7 = function9;
                    function8 = function2A;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j9 = jD;
                    j10 = j8;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ae
                        public final Object invoke(Object obj, Object obj2) {
                            return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            function6 = function2;
            if ((i8 & 64) != 0) {
                if ((i7 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
                if ((i9 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                    }
                    composer2 = composerD;
                    d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier4;
                    j9 = j11;
                    j10 = j12;
                    function7 = function9;
                    function8 = function2A;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j9 = jD;
                    j10 = j8;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ae
                        public final Object invoke(Object obj, Object obj2) {
                            return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 1572864;
            if ((i9 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                }
                composer2 = composerD;
                d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier4;
                j9 = j11;
                j10 = j12;
                function7 = function9;
                function8 = function2A;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                j9 = jD;
                j10 = j8;
                function7 = function5;
                function8 = function6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ae
                    public final Object invoke(Object obj, Object obj2) {
                        return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        if ((i7 & 384) == 0) {
            if ((i8 & 4) == 0) {
                jD = j6;
                if (composerD.A(jD)) {
                }
                i9 |= i17;
            } else {
                jD = j6;
            }
            i9 |= i17;
        } else {
            jD = j6;
        }
        if ((i7 & 3072) == 0) {
            if ((i8 & 8) == 0) {
                j8 = j7;
                if (composerD.A(j8)) {
                }
                i9 |= i18;
            } else {
                j8 = j7;
            }
            i9 |= i18;
        } else {
            j8 = j7;
        }
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i7 & 24576) == 0) {
                function5 = function3;
                if (composerD.R(function5)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            i12 = i8 & 32;
            if (i12 != 0) {
                if ((196608 & i7) == 0) {
                    function6 = function2;
                    if (composerD.R(function6)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
                if ((i8 & 64) != 0) {
                    if ((i7 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                    if ((i9 & 599187) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i7 & 1) != 0) {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jD = yd.f15487a.d(composerD, 6);
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jE = yd.f15487a.e(composerD, 6);
                                i9 &= -7169;
                            } else {
                                jE = j8;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                modifier4 = modifier3;
                                j12 = jE;
                                j11 = jD;
                                function9 = function3E;
                                function2A = l2.f13848a.a();
                                i15 = 1445190381;
                            } else {
                                modifier4 = modifier3;
                                j11 = jD;
                                function9 = function3E;
                                function2A = function6;
                                i15 = 1445190381;
                                j12 = jE;
                            }
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                        }
                        composer2 = composerD;
                        d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                        if (d.P()) {
                            d.X();
                        }
                        modifier2 = modifier4;
                        j9 = j11;
                        j10 = j12;
                        function7 = function9;
                        function8 = function2A;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        j9 = jD;
                        j10 = j8;
                        function7 = function5;
                        function8 = function6;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ae
                            public final Object invoke(Object obj, Object obj2) {
                                return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 1572864;
                if ((i9 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                    }
                    composer2 = composerD;
                    d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier4;
                    j9 = j11;
                    j10 = j12;
                    function7 = function9;
                    function8 = function2A;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j9 = jD;
                    j10 = j8;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ae
                        public final Object invoke(Object obj, Object obj2) {
                            return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            function6 = function2;
            if ((i8 & 64) != 0) {
                if ((i7 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
                if ((i9 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                    }
                    composer2 = composerD;
                    d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier4;
                    j9 = j11;
                    j10 = j12;
                    function7 = function9;
                    function8 = function2A;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j9 = jD;
                    j10 = j8;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ae
                        public final Object invoke(Object obj, Object obj2) {
                            return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 1572864;
            if ((i9 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                }
                composer2 = composerD;
                d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier4;
                j9 = j11;
                j10 = j12;
                function7 = function9;
                function8 = function2A;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                j9 = jD;
                j10 = j8;
                function7 = function5;
                function8 = function6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ae
                    public final Object invoke(Object obj, Object obj2) {
                        return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        function5 = function3;
        i12 = i8 & 32;
        if (i12 != 0) {
            if ((196608 & i7) == 0) {
                function6 = function2;
                if (composerD.R(function6)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i9 |= i13;
            }
            if ((i8 & 64) != 0) {
                if ((i7 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
                if ((i9 & 599187) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i7 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jD = yd.f15487a.d(composerD, 6);
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jE = yd.f15487a.e(composerD, 6);
                            i9 &= -7169;
                        } else {
                            jE = j8;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            modifier4 = modifier3;
                            j12 = jE;
                            j11 = jD;
                            function9 = function3E;
                            function2A = l2.f13848a.a();
                            i15 = 1445190381;
                        } else {
                            modifier4 = modifier3;
                            j11 = jD;
                            function9 = function3E;
                            function2A = function6;
                            i15 = 1445190381;
                            j12 = jE;
                        }
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                    }
                    composer2 = composerD;
                    d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier4;
                    j9 = j11;
                    j10 = j12;
                    function7 = function9;
                    function8 = function2A;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j9 = jD;
                    j10 = j8;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ae
                        public final Object invoke(Object obj, Object obj2) {
                            return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 1572864;
            if ((i9 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                }
                composer2 = composerD;
                d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier4;
                j9 = j11;
                j10 = j12;
                function7 = function9;
                function8 = function2A;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                j9 = jD;
                j10 = j8;
                function7 = function5;
                function8 = function6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ae
                    public final Object invoke(Object obj, Object obj2) {
                        return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 196608;
        function6 = function2;
        if ((i8 & 64) != 0) {
            if ((i7 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i9 |= i14;
            }
            if ((i9 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jD = yd.f15487a.d(composerD, 6);
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jE = yd.f15487a.e(composerD, 6);
                        i9 &= -7169;
                    } else {
                        jE = j8;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        modifier4 = modifier3;
                        j12 = jE;
                        j11 = jD;
                        function9 = function3E;
                        function2A = l2.f13848a.a();
                        i15 = 1445190381;
                    } else {
                        modifier4 = modifier3;
                        j11 = jD;
                        function9 = function3E;
                        function2A = function6;
                        i15 = 1445190381;
                        j12 = jE;
                    }
                }
                composerD.J();
                if (d.P()) {
                    d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
                }
                composer2 = composerD;
                d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier4;
                j9 = j11;
                j10 = j12;
                function7 = function9;
                function8 = function2A;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                j9 = jD;
                j10 = j8;
                function7 = function5;
                function8 = function6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ae
                    public final Object invoke(Object obj, Object obj2) {
                        return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 1572864;
        if ((i9 & 599187) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if ((i8 & 4) != 0) {
                    jD = yd.f15487a.d(composerD, 6);
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jE = yd.f15487a.e(composerD, 6);
                    i9 &= -7169;
                } else {
                    jE = j8;
                }
                if (i10 != 0) {
                    function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                } else {
                    function3E = function5;
                }
                if (i12 != 0) {
                    modifier4 = modifier3;
                    j12 = jE;
                    j11 = jD;
                    function9 = function3E;
                    function2A = l2.f13848a.a();
                    i15 = 1445190381;
                } else {
                    modifier4 = modifier3;
                    j11 = jD;
                    function9 = function3E;
                    function2A = function6;
                    i15 = 1445190381;
                    j12 = jE;
                }
            } else {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if ((i8 & 4) != 0) {
                    jD = yd.f15487a.d(composerD, 6);
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jE = yd.f15487a.e(composerD, 6);
                    i9 &= -7169;
                } else {
                    jE = j8;
                }
                if (i10 != 0) {
                    function3E = s1.v.e(906699528, true, new a(i6), composerD, 54);
                } else {
                    function3E = function5;
                }
                if (i12 != 0) {
                    modifier4 = modifier3;
                    j12 = jE;
                    j11 = jD;
                    function9 = function3E;
                    function2A = l2.f13848a.a();
                    i15 = 1445190381;
                } else {
                    modifier4 = modifier3;
                    j11 = jD;
                    function9 = function3E;
                    function2A = function6;
                    i15 = 1445190381;
                    j12 = jE;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(i15, i9, -1, "androidx.compose.material3.TabRow (TabRow.kt:1348)");
            }
            composer2 = composerD;
            d(modifier4, j11, j12, function9, function2A, function4, composer2, (i9 >> 3) & 524286);
            if (d.P()) {
                d.X();
            }
            modifier2 = modifier4;
            j9 = j11;
            j10 = j12;
            function7 = function9;
            function8 = function2A;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            j9 = jD;
            j10 = j8;
            function7 = function5;
            function8 = function6;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ae
                public final Object invoke(Object obj, Object obj2) {
                    return ce.f(i6, modifier2, j9, j10, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void d(Modifier modifier, final long j6, final long j7, final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function4, Composer composer, final int i6) {
        Modifier modifier2;
        int i7;
        Composer composer2;
        Composer composerD = composer.D(148841506);
        if ((i6 & 6) == 0) {
            modifier2 = modifier;
            i7 = (composerD.changed(modifier2) ? 4 : 2) | i6;
        } else {
            modifier2 = modifier;
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.A(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.A(j7) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.R(function3) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.R(function4) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i7) != 74898, i7 & 1)) {
            if (d.P()) {
                d.Y(148841506, i7, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl (TabRow.kt:762)");
            }
            int i8 = i7 << 3;
            composer2 = composerD;
            pd.c(m0.b.b(modifier2), null, j6, j7, 0.0f, 0.0f, null, s1.v.e(-1815327065, true, new b(function4, function2, function3), composerD, 54), composer2, (i8 & 896) | 12582912 | (i8 & 7168), 114);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            final Modifier modifier3 = modifier2;
            d3VarF.a(new Function2() { // from class: g1.be
                public final Object invoke(Object obj, Object obj2) {
                    return ce.e(modifier3, j6, j7, function3, function2, function4, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, long j6, long j7, Function3 function3, Function2 function2, Function2 function4, int i6, Composer composer, int i7) {
        d(modifier, j6, j7, function3, function2, function4, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(int i6, Modifier modifier, long j6, long j7, Function3 function3, Function2 function2, Function2 function4, int i7, int i8, Composer composer, int i9) {
        c(i6, modifier, j6, j7, function3, function2, function4, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }
}
