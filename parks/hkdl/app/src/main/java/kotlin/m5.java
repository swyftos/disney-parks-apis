package kotlin;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import u2.c0;
import u2.e0;
import u2.w0;
import u3.b;
import u3.h;
import z.g0;
import z.k;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a~\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042)\b\u0002\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001c"}, d2 = {"", "selectedTabIndex", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "Lkotlin/Function1;", "", "Lb1/g5;", "Lkotlin/ParameterName;", "name", "tabPositions", "", "indicator", "Lkotlin/Function0;", "divider", "tabs", "b", "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lu3/h;", "a", "F", "ScrollableTabRowMinimumTabWidth", "Lz/k;", "", "Lz/k;", "ScrollableTabRowScrollSpec", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,489:1\n113#2:490\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n*L\n484#1:490\n*E\n"})
public final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9411a = h.h(90);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k<Float> f9412b = l.l(250, 0, g0.d(), 2, null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<List<? extends TabPosition>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9413a;

        a(int i6) {
            this.f9413a = i6;
        }

        public final void a(List<TabPosition> list, Composer composer, int i6) {
            if (d.P()) {
                d.Y(1896966245, i6, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:140)");
            }
            j5 j5Var = j5.f9288a;
            j5Var.e(j5Var.h(Modifier.INSTANCE, list.get(this.f9413a)), 0.0f, 0L, composer, 3072, 6);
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
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt$TabRow$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,489:1\n1282#2,6:490\n70#3,6:496\n34#3,6:502\n34#3,6:508\n150#3,3:514\n34#3,6:517\n153#3:523\n168#3,13:524\n1#4:537\n68#5:538\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt$TabRow$2\n*L\n151#1:490,6\n167#1:496,6\n171#1:502,6\n177#1:508,6\n157#1:514,3\n157#1:517,6\n157#1:523\n161#1:524,13\n164#1:538\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<List<TabPosition>, Composer, Integer, Unit> f9416c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<List<TabPosition>, Composer, Integer, Unit> f9417a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<TabPosition> f9418b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, List<TabPosition> list) {
                this.f9417a = function3;
                this.f9418b = list;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-220665376, i6, -1, "androidx.compose.material.TabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:175)");
                }
                this.f9417a.invoke(this.f9418b, composer, 0);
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
            this.f9414a = function2;
            this.f9415b = function3;
            this.f9416c = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e0 d(Function2 function2, final Function2 function3, final Function3 function4, final w0 w0Var, final u3.b bVar) {
            int i6;
            Object obj;
            final int iL = u3.b.l(bVar.getValue());
            List<c0> listU0 = w0Var.U0(p5.Tabs, function2);
            int size = listU0.size();
            int i7 = iL / size;
            final ArrayList arrayList = new ArrayList(listU0.size());
            int size2 = listU0.size();
            int i8 = 0;
            while (i8 < size2) {
                int i9 = i7;
                arrayList.add(listU0.get(i8).n0(u3.b.d(bVar.getValue(), i9, i9, 0, 0, 12, null)));
                i8++;
                i7 = i9;
            }
            final int i10 = i7;
            if (!arrayList.isEmpty()) {
                i6 = 0;
                obj = arrayList.get(0);
                int height = ((v) obj).getHeight();
                int lastIndex = CollectionsKt.getLastIndex(arrayList);
                int i11 = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        Object obj2 = arrayList.get(i11);
                        int height2 = ((v) obj2).getHeight();
                        if (height < height2) {
                            obj = obj2;
                            height = height2;
                        }
                        if (i11 == lastIndex) {
                            break;
                        }
                        i11++;
                    }
                }
            } else {
                obj = null;
                i6 = 0;
            }
            v vVar = (v) obj;
            int height3 = vVar != null ? vVar.getHeight() : i6;
            final ArrayList arrayList2 = new ArrayList(size);
            for (int i12 = i6; i12 < size; i12++) {
                arrayList2.add(new TabPosition(h.h(w0Var.z0(i10) * i12), w0Var.z0(i10), null));
            }
            final int i13 = height3;
            return m.q1(w0Var, iL, i13, null, new Function1() { // from class: b1.o5
                public final Object invoke(Object obj3) {
                    return m5.b.e(arrayList, w0Var, function3, i10, bVar, i13, function4, arrayList2, iL, (v.a) obj3);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(List list, w0 w0Var, Function2 function2, int i6, u3.b bVar, int i7, Function3 function3, List list2, int i8, v.a aVar) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                v.a.R(aVar, (v) list.get(i9), i9 * i6, 0, 0.0f, 4, null);
            }
            List<c0> listU0 = w0Var.U0(p5.Divider, function2);
            int size2 = listU0.size();
            for (int i10 = 0; i10 < size2; i10++) {
                v vVarN0 = listU0.get(i10).n0(u3.b.d(bVar.getValue(), 0, 0, 0, 0, 11, null));
                v.a.R(aVar, vVarN0, 0, i7 - vVarN0.getHeight(), 0.0f, 4, null);
            }
            List<c0> listU1 = w0Var.U0(p5.Indicator, s1.v.c(-220665376, true, new a(function3, list2)));
            int size3 = listU1.size();
            for (int i11 = 0; i11 < size3; i11++) {
                v.a.R(aVar, listU1.get(i11).n0(u3.b.INSTANCE.c(i8, i7)), 0, 0, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        public final void c(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-638448612, i6, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:150)");
            }
            Modifier modifierH = g3.h(Modifier.INSTANCE, 0.0f, 1, null);
            boolean zChanged = composer.changed(this.f9414a) | composer.changed(this.f9415b) | composer.changed(this.f9416c);
            final Function2<Composer, Integer, Unit> function2 = this.f9414a;
            final Function2<Composer, Integer, Unit> function3 = this.f9415b;
            final Function3<List<TabPosition>, Composer, Integer, Unit> function4 = this.f9416c;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function2() { // from class: b1.n5
                    public final Object invoke(Object obj, Object obj2) {
                        return m5.b.d(function2, function3, function4, (w0) obj, (b) obj2);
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

    /* JADX WARN: Code duplicated, block: B:102:0x0110  */
    /* JADX WARN: Code duplicated, block: B:105:0x0121  */
    /* JADX WARN: Code duplicated, block: B:107:0x012d  */
    /* JADX WARN: Code duplicated, block: B:108:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x013d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0151  */
    /* JADX WARN: Code duplicated, block: B:116:0x0184  */
    /* JADX WARN: Code duplicated, block: B:118:0x018d  */
    /* JADX WARN: Code duplicated, block: B:121:0x019e  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:95:0x0100 A[PHI: r0 r3 r6 r8 r11
  0x0100: PHI (r0v11 androidx.compose.ui.Modifier) = (r0v8 androidx.compose.ui.Modifier), (r0v15 androidx.compose.ui.Modifier) binds: [B:109:0x013b, B:94:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r3v28 int) = (r3v22 int), (r3v31 int) binds: [B:109:0x013b, B:94:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r6v13 long) = (r6v7 long), (r6v6 long) binds: [B:109:0x013b, B:94:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r8v10 kotlin.jvm.functions.Function3<? super java.util.List<b1.g5>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) = 
  (r8v5 kotlin.jvm.functions.Function3<? super java.util.List<b1.g5>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
  (r8v11 kotlin.jvm.functions.Function3<? super java.util.List<b1.g5>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
 binds: [B:109:0x013b, B:94:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r11v10 long) = (r11v3 long), (r11v1 long) binds: [B:109:0x013b, B:94:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    /* JADX WARN: Code duplicated, block: B:99:0x010a  */
    public static final void b(final int i6, Modifier modifier, long j6, long j7, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function4, Composer composer, final int i7, final int i8) {
        int i9;
        long jH;
        long jD;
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
        final long j8;
        final long j9;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function7;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        d3 d3VarF;
        Modifier modifier3;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> function3E;
        int i15;
        Function2<? super Composer, ? super Integer, Unit> function2A;
        long j10;
        int i16;
        Composer composerD = composer.D(113221600);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = (composerD.z(i6) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i17 = i8 & 2;
        if (i17 == 0) {
            if ((i7 & 48) == 0) {
                i9 |= composerD.changed(modifier) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    jH = j6;
                    int i18 = composerD.A(jH) ? 256 : 128;
                    i9 |= i18;
                } else {
                    jH = j6;
                }
                i9 |= i18;
            } else {
                jH = j6;
            }
            if ((i7 & 3072) == 0) {
                jD = j7;
                if ((i8 & 8) == 0 || !composerD.A(jD)) {
                    i16 = 1024;
                } else {
                    i16 = 2048;
                }
                i9 |= i16;
            } else {
                jD = j7;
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
                        i9 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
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
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if ((i8 & 4) != 0) {
                                jH = f0.h(s2.f9692a.a(composerD, 6));
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                                i9 &= -7169;
                            }
                            if (i10 != 0) {
                                function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                            } else {
                                function3E = function5;
                            }
                            if (i12 != 0) {
                                long j11 = jH;
                                i15 = i9;
                                function2A = i0.f9233a.a();
                                j10 = j11;
                            }
                            long j12 = jD;
                            composerD.J();
                            if (d.P()) {
                                d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                            }
                            composer2 = composerD;
                            z4.c(m0.b.b(modifier3), null, j10, j12, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                            if (d.P()) {
                                d.X();
                            }
                            modifier2 = modifier3;
                            function7 = function3E;
                            j9 = j12;
                            function8 = function2A;
                            j8 = j10;
                        } else {
                            composerD.r();
                            if ((i8 & 4) != 0) {
                                i9 &= -897;
                            }
                            if ((i8 & 8) != 0) {
                                i9 &= -7169;
                            }
                            modifier3 = modifier;
                            function3E = function5;
                        }
                        j10 = jH;
                        i15 = i9;
                        function2A = function6;
                        long j13 = jD;
                        composerD.J();
                        if (d.P()) {
                            d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                        }
                        composer2 = composerD;
                        z4.c(m0.b.b(modifier3), null, j10, j13, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                        if (d.P()) {
                            d.X();
                        }
                        modifier2 = modifier3;
                        function7 = function3E;
                        j9 = j13;
                        function8 = function2A;
                        j8 = j10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        j8 = jH;
                        j9 = jD;
                        function7 = function5;
                        function8 = function6;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.l5
                            public final Object invoke(Object obj, Object obj2) {
                                return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                function6 = function2;
                if ((i8 & 64) != 0) {
                    i9 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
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
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jH = f0.h(s2.f9692a.a(composerD, 6));
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            long j14 = jH;
                            i15 = i9;
                            function2A = i0.f9233a.a();
                            j10 = j14;
                        } else {
                            j10 = jH;
                            i15 = i9;
                            function2A = function6;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jH = f0.h(s2.f9692a.a(composerD, 6));
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            long j15 = jH;
                            i15 = i9;
                            function2A = i0.f9233a.a();
                            j10 = j15;
                        } else {
                            j10 = jH;
                            i15 = i9;
                            function2A = function6;
                        }
                    }
                    long j16 = jD;
                    composerD.J();
                    if (d.P()) {
                        d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                    }
                    composer2 = composerD;
                    z4.c(m0.b.b(modifier3), null, j10, j16, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier3;
                    function7 = function3E;
                    j9 = j16;
                    function8 = function2A;
                    j8 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j8 = jH;
                    j9 = jD;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.l5
                        public final Object invoke(Object obj, Object obj2) {
                            return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                    i9 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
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
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jH = f0.h(s2.f9692a.a(composerD, 6));
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            long j17 = jH;
                            i15 = i9;
                            function2A = i0.f9233a.a();
                            j10 = j17;
                        } else {
                            j10 = jH;
                            i15 = i9;
                            function2A = function6;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jH = f0.h(s2.f9692a.a(composerD, 6));
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            long j18 = jH;
                            i15 = i9;
                            function2A = i0.f9233a.a();
                            j10 = j18;
                        } else {
                            j10 = jH;
                            i15 = i9;
                            function2A = function6;
                        }
                    }
                    long j19 = jD;
                    composerD.J();
                    if (d.P()) {
                        d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                    }
                    composer2 = composerD;
                    z4.c(m0.b.b(modifier3), null, j10, j19, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier3;
                    function7 = function3E;
                    j9 = j19;
                    function8 = function2A;
                    j8 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j8 = jH;
                    j9 = jD;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.l5
                        public final Object invoke(Object obj, Object obj2) {
                            return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            function6 = function2;
            if ((i8 & 64) != 0) {
                i9 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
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
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jH = f0.h(s2.f9692a.a(composerD, 6));
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        long j110 = jH;
                        i15 = i9;
                        function2A = i0.f9233a.a();
                        j10 = j110;
                    } else {
                        j10 = jH;
                        i15 = i9;
                        function2A = function6;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jH = f0.h(s2.f9692a.a(composerD, 6));
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        long j111 = jH;
                        i15 = i9;
                        function2A = i0.f9233a.a();
                        j10 = j111;
                    } else {
                        j10 = jH;
                        i15 = i9;
                        function2A = function6;
                    }
                }
                long j112 = jD;
                composerD.J();
                if (d.P()) {
                    d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                }
                composer2 = composerD;
                z4.c(m0.b.b(modifier3), null, j10, j112, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier3;
                function7 = function3E;
                j9 = j112;
                function8 = function2A;
                j8 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                j8 = jH;
                j9 = jD;
                function7 = function5;
                function8 = function6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l5
                    public final Object invoke(Object obj, Object obj2) {
                        return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        if ((i7 & 384) == 0) {
            if ((i8 & 4) == 0) {
                jH = j6;
                if (composerD.A(jH)) {
                }
                i9 |= i18;
            } else {
                jH = j6;
            }
            i9 |= i18;
        } else {
            jH = j6;
        }
        if ((i7 & 3072) == 0) {
            jD = j7;
            if ((i8 & 8) == 0) {
                i16 = 1024;
            } else {
                i16 = 1024;
            }
            i9 |= i16;
        } else {
            jD = j7;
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
                    i9 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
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
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jH = f0.h(s2.f9692a.a(composerD, 6));
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            long j113 = jH;
                            i15 = i9;
                            function2A = i0.f9233a.a();
                            j10 = j113;
                        } else {
                            j10 = jH;
                            i15 = i9;
                            function2A = function6;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if ((i8 & 4) != 0) {
                            jH = f0.h(s2.f9692a.a(composerD, 6));
                            i9 &= -897;
                        }
                        if ((i8 & 8) != 0) {
                            jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                            i9 &= -7169;
                        }
                        if (i10 != 0) {
                            function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                        } else {
                            function3E = function5;
                        }
                        if (i12 != 0) {
                            long j114 = jH;
                            i15 = i9;
                            function2A = i0.f9233a.a();
                            j10 = j114;
                        } else {
                            j10 = jH;
                            i15 = i9;
                            function2A = function6;
                        }
                    }
                    long j115 = jD;
                    composerD.J();
                    if (d.P()) {
                        d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                    }
                    composer2 = composerD;
                    z4.c(m0.b.b(modifier3), null, j10, j115, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                    if (d.P()) {
                        d.X();
                    }
                    modifier2 = modifier3;
                    function7 = function3E;
                    j9 = j115;
                    function8 = function2A;
                    j8 = j10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    j8 = jH;
                    j9 = jD;
                    function7 = function5;
                    function8 = function6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.l5
                        public final Object invoke(Object obj, Object obj2) {
                            return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            function6 = function2;
            if ((i8 & 64) != 0) {
                i9 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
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
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jH = f0.h(s2.f9692a.a(composerD, 6));
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        long j116 = jH;
                        i15 = i9;
                        function2A = i0.f9233a.a();
                        j10 = j116;
                    } else {
                        j10 = jH;
                        i15 = i9;
                        function2A = function6;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jH = f0.h(s2.f9692a.a(composerD, 6));
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        long j117 = jH;
                        i15 = i9;
                        function2A = i0.f9233a.a();
                        j10 = j117;
                    } else {
                        j10 = jH;
                        i15 = i9;
                        function2A = function6;
                    }
                }
                long j118 = jD;
                composerD.J();
                if (d.P()) {
                    d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                }
                composer2 = composerD;
                z4.c(m0.b.b(modifier3), null, j10, j118, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier3;
                function7 = function3E;
                j9 = j118;
                function8 = function2A;
                j8 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                j8 = jH;
                j9 = jD;
                function7 = function5;
                function8 = function6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l5
                    public final Object invoke(Object obj, Object obj2) {
                        return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                i9 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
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
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jH = f0.h(s2.f9692a.a(composerD, 6));
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        long j119 = jH;
                        i15 = i9;
                        function2A = i0.f9233a.a();
                        j10 = j119;
                    } else {
                        j10 = jH;
                        i15 = i9;
                        function2A = function6;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if ((i8 & 4) != 0) {
                        jH = f0.h(s2.f9692a.a(composerD, 6));
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                        i9 &= -7169;
                    }
                    if (i10 != 0) {
                        function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                    } else {
                        function3E = function5;
                    }
                    if (i12 != 0) {
                        long j1110 = jH;
                        i15 = i9;
                        function2A = i0.f9233a.a();
                        j10 = j1110;
                    } else {
                        j10 = jH;
                        i15 = i9;
                        function2A = function6;
                    }
                }
                long j1111 = jD;
                composerD.J();
                if (d.P()) {
                    d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
                }
                composer2 = composerD;
                z4.c(m0.b.b(modifier3), null, j10, j1111, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
                if (d.P()) {
                    d.X();
                }
                modifier2 = modifier3;
                function7 = function3E;
                j9 = j1111;
                function8 = function2A;
                j8 = j10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                j8 = jH;
                j9 = jD;
                function7 = function5;
                function8 = function6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l5
                    public final Object invoke(Object obj, Object obj2) {
                        return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 196608;
        function6 = function2;
        if ((i8 & 64) != 0) {
            i9 |= 1572864;
        } else if ((i7 & 1572864) == 0) {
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
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if ((i8 & 4) != 0) {
                    jH = f0.h(s2.f9692a.a(composerD, 6));
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                } else {
                    function3E = function5;
                }
                if (i12 != 0) {
                    long j1112 = jH;
                    i15 = i9;
                    function2A = i0.f9233a.a();
                    j10 = j1112;
                } else {
                    j10 = jH;
                    i15 = i9;
                    function2A = function6;
                }
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if ((i8 & 4) != 0) {
                    jH = f0.h(s2.f9692a.a(composerD, 6));
                    i9 &= -897;
                }
                if ((i8 & 8) != 0) {
                    jD = f0.d(jH, composerD, (i9 >> 6) & 14);
                    i9 &= -7169;
                }
                if (i10 != 0) {
                    function3E = s1.v.e(1896966245, true, new a(i6), composerD, 54);
                } else {
                    function3E = function5;
                }
                if (i12 != 0) {
                    long j1113 = jH;
                    i15 = i9;
                    function2A = i0.f9233a.a();
                    j10 = j1113;
                } else {
                    j10 = jH;
                    i15 = i9;
                    function2A = function6;
                }
            }
            long j1114 = jD;
            composerD.J();
            if (d.P()) {
                d.Y(113221600, i15, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
            }
            composer2 = composerD;
            z4.c(m0.b.b(modifier3), null, j10, j1114, null, 0.0f, s1.v.e(-638448612, true, new b(function4, function2A, function3E), composerD, 54), composer2, (i15 & 896) | 1572864 | (i15 & 7168), 50);
            if (d.P()) {
                d.X();
            }
            modifier2 = modifier3;
            function7 = function3E;
            j9 = j1114;
            function8 = function2A;
            j8 = j10;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            j8 = jH;
            j9 = jD;
            function7 = function5;
            function8 = function6;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.l5
                public final Object invoke(Object obj, Object obj2) {
                    return m5.c(i6, modifier2, j8, j9, function7, function8, function4, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(int i6, Modifier modifier, long j6, long j7, Function3 function3, Function2 function2, Function2 function4, int i7, int i8, Composer composer, int i9) {
        b(i6, modifier, j6, j7, function3, function2, function4, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }
}
