package kotlin;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.List;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\u001ak\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a]\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0016\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0019\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001b\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001a\"\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d\"\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001d\"\u0014\u0010$\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001d\"\u0014\u0010&\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001d\"\u0014\u0010'\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001d\"\u0014\u0010)\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001d\"\u0014\u0010*\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d\"\u0014\u0010,\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001d¨\u0006-"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "action", "", "actionOnNewLine", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "Lu3/h;", "elevation", "content", "j", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/x1;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lb1/z3;", "snackbarData", "actionColor", "k", "(Lb1/z3;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/runtime/Composer;II)V", "n", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "text", "f", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "h", "a", "F", "HeightToFirstLine", "b", "HorizontalSpacing", "c", "HorizontalSpacingButtonSide", "d", "SeparateButtonExtraY", "e", "SnackbarVerticalPadding", "TextEndExtraSpacing", "g", "LongButtonVerticalOffset", "SnackbarMinHeightOneLine", "i", "SnackbarMinHeightTwoLines", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,381:1\n113#2:382\n113#2:383\n113#2:384\n113#2:706\n113#2:707\n113#2:708\n113#2:709\n113#2:710\n113#2:711\n113#2:712\n113#2:713\n113#2:714\n1282#3,6:385\n1282#3,6:588\n79#4:391\n77#4,8:392\n86#4,3:409\n89#4,2:418\n79#4,6:431\n86#4,3:446\n89#4,2:455\n93#4:460\n93#4:464\n79#4,6:475\n86#4,3:490\n89#4,2:499\n79#4,6:512\n86#4,3:527\n89#4,2:536\n93#4:541\n79#4,6:553\n86#4,3:568\n89#4,2:577\n93#4:582\n93#4:586\n79#4,6:594\n86#4,3:609\n89#4,2:618\n79#4,6:631\n86#4,3:646\n89#4,2:655\n93#4:660\n79#4,6:672\n86#4,3:687\n89#4,2:696\n93#4:701\n93#4:705\n347#5,9:400\n356#5:420\n347#5,9:437\n356#5,3:457\n357#5,2:462\n347#5,9:481\n356#5:501\n347#5,9:518\n356#5,3:538\n347#5,9:559\n356#5,3:579\n357#5,2:584\n347#5,9:600\n356#5:620\n347#5,9:637\n356#5,3:657\n347#5,9:678\n356#5,3:698\n357#5,2:703\n4206#6,6:412\n4206#6,6:449\n4206#6,6:493\n4206#6,6:530\n4206#6,6:571\n4206#6,6:612\n4206#6,6:649\n4206#6,6:690\n70#7:421\n67#7,9:422\n77#7:461\n70#7:502\n67#7,9:503\n77#7:542\n70#7:543\n67#7,9:544\n77#7:583\n70#7:621\n67#7,9:622\n77#7:661\n70#7:662\n67#7,9:663\n77#7:702\n87#8:465\n84#8,9:466\n94#8:587\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt\n*L\n92#1:382\n165#1:383\n181#1:384\n372#1:706\n373#1:707\n374#1:708\n375#1:709\n376#1:710\n377#1:711\n378#1:712\n379#1:713\n380#1:714\n244#1:385,6\n320#1:588,6\n237#1:391\n237#1:392,8\n237#1:409,3\n237#1:418,2\n238#1:431,6\n238#1:446,3\n238#1:455,2\n238#1:460\n237#1:464\n291#1:475,6\n291#1:490,3\n291#1:499,2\n300#1:512,6\n300#1:527,3\n300#1:536,2\n300#1:541\n306#1:553,6\n306#1:568,3\n306#1:577,2\n306#1:582\n291#1:586\n314#1:594,6\n314#1:609,3\n314#1:618,2\n316#1:631,6\n316#1:646,3\n316#1:655,2\n316#1:660\n317#1:672,6\n317#1:687,3\n317#1:696,2\n317#1:701\n314#1:705\n237#1:400,9\n237#1:420\n238#1:437,9\n238#1:457,3\n237#1:462,2\n291#1:481,9\n291#1:501\n300#1:518,9\n300#1:538,3\n306#1:559,9\n306#1:579,3\n291#1:584,2\n314#1:600,9\n314#1:620\n316#1:637,9\n316#1:657,3\n317#1:678,9\n317#1:698,3\n314#1:703,2\n237#1:412,6\n238#1:449,6\n291#1:493,6\n300#1:530,6\n306#1:571,6\n314#1:612,6\n316#1:649,6\n317#1:690,6\n238#1:421\n238#1:422,9\n238#1:461\n300#1:502\n300#1:503,9\n300#1:542\n306#1:543\n306#1:544,9\n306#1:583\n316#1:621\n316#1:622,9\n316#1:661\n317#1:662\n317#1:663,9\n317#1:702\n291#1:465\n291#1:466,9\n291#1:587\n*E\n"})
public final class r4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9646c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f9649f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9644a = h.h(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9645b = h.h(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f9647d = h.h(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f9648e = h.h(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f9650g = h.h(12);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f9651h = h.h(48);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f9652i = h.h(68);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n563#2,2:382\n34#2,6:384\n565#2:390\n563#2,2:391\n34#2,6:393\n565#2:399\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n*L\n322#1:382,2\n322#1:384,6\n322#1:390\n328#1:391,2\n328#1:393,6\n328#1:399\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f9654b;

        a(String str, String str2) {
            this.f9653a = str;
            this.f9654b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v vVar, int i6, v vVar2, int i7, int i8, v.a aVar) {
            v.a.R(aVar, vVar, 0, i6, 0.0f, 4, null);
            v.a.R(aVar, vVar2, i7, i8, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // u2.d0
        public final e0 e(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int iO1;
            int iMax;
            String str = this.f9653a;
            int size = list.size();
            int height = 0;
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (Intrinsics.areEqual(i.a(c0Var), str)) {
                    long j7 = j6;
                    final v vVarN0 = c0Var.n0(j7);
                    int iCoerceAtLeast = RangesKt.coerceAtLeast((u3.b.l(j7) - vVarN0.getWidth()) - mVar.o1(r4.f9649f), u3.b.n(j7));
                    String str2 = this.f9654b;
                    int size2 = list.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        c0 c0Var2 = list.get(i7);
                        if (Intrinsics.areEqual(i.a(c0Var2), str2)) {
                            final v vVarN1 = c0Var2.n0(u3.b.d(j7, 0, iCoerceAtLeast, 0, 0, 9, null));
                            int iO0 = vVarN1.o0(u2.b.a());
                            int iO2 = vVarN1.o0(u2.b.b());
                            boolean z6 = true;
                            boolean z7 = (iO0 == Integer.MIN_VALUE || iO2 == Integer.MIN_VALUE) ? false : true;
                            if (iO0 != iO2 && z7) {
                                z6 = false;
                            }
                            final int iL = u3.b.l(j6) - vVarN0.getWidth();
                            if (z6) {
                                iMax = Math.max(mVar.o1(r4.f9651h), vVarN0.getHeight());
                                iO1 = (iMax - vVarN1.getHeight()) / 2;
                                int iO3 = vVarN0.o0(u2.b.a());
                                if (iO3 != Integer.MIN_VALUE) {
                                    height = (iO0 + iO1) - iO3;
                                }
                            } else {
                                iO1 = mVar.o1(r4.f9644a) - iO0;
                                iMax = Math.max(mVar.o1(r4.f9652i), vVarN1.getHeight() + iO1);
                                height = (iMax - vVarN0.getHeight()) / 2;
                            }
                            final int i8 = height;
                            final int i9 = iO1;
                            return m.q1(mVar, u3.b.l(j6), iMax, null, new Function1() { // from class: b1.q4
                                public final Object invoke(Object obj) {
                                    return r4.a.d(vVarN1, i9, vVarN0, iL, i8, (v.a) obj);
                                }
                            }, 4, null);
                        }
                        i7++;
                        mVar = mVar;
                        j7 = j6;
                    }
                    w3.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
            }
            w3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f9657c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f9658a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f9659b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f9660c;

            /* JADX INFO: renamed from: b1.r4$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0137a implements Function2<Composer, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<Composer, Integer, Unit> f9661a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<Composer, Integer, Unit> f9662b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ boolean f9663c;

                /* JADX WARN: Multi-variable type inference failed */
                C0137a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z6) {
                    this.f9661a = function2;
                    this.f9662b = function3;
                    this.f9663c = z6;
                }

                public final void a(Composer composer, int i6) {
                    if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                        composer.r();
                        return;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1789628237, i6, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:104)");
                    }
                    if (this.f9661a == null) {
                        composer.v(1845819398);
                        r4.n(this.f9662b, composer, 0);
                        composer.t();
                    } else if (this.f9663c) {
                        composer.v(1845821491);
                        r4.f(this.f9662b, this.f9661a, composer, 0);
                        composer.t();
                    } else {
                        composer.v(1845823628);
                        r4.h(this.f9662b, this.f9661a, composer, 0);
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
            a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z6) {
                this.f9658a = function2;
                this.f9659b = function3;
                this.f9660c = z6;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1236486620, i6, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:102)");
                }
                y5.j(s2.f9692a.c(composer, 6).getBody2(), s1.v.e(1789628237, true, new C0137a(this.f9658a, this.f9659b, this.f9660c), composer, 54), composer, 48);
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
        b(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z6) {
            this.f9655a = function2;
            this.f9656b = function3;
            this.f9657c = z6;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1429068516, i6, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:101)");
            }
            b0.c(l0.c().d(Float.valueOf(j0.f9263a.c(composer, 6))), s1.v.e(1236486620, true, new a(this.f9655a, this.f9656b, this.f9657c), composer, 54), composer, h2.f19058i | 48);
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
        final /* synthetic */ z3 f9664a;

        c(z3 z3Var) {
            this.f9664a = z3Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-261845785, i6, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:181)");
            }
            y5.l(this.f9664a.a(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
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
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$Snackbar$actionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,381:1\n1282#2,6:382\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$Snackbar$actionComposable$1\n*L\n173#1:382,6\n*E\n"})
    static final class d implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f9665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z3 f9666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9667c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<e3, Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f9668a;

            a(String str) {
                this.f9668a = str;
            }

            public final void a(e3 e3Var, Composer composer, int i6) {
                if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-929149933, i6, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:173)");
                }
                y5.l(this.f9668a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131070);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((e3) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        d(long j6, z3 z3Var, String str) {
            this.f9665a = j6;
            this.f9666b = z3Var;
            this.f9667c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(z3 z3Var) {
            z3Var.b();
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1843479216, i6, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:170)");
            }
            w wVarI = x.f9848a.i(0L, this.f9665a, 0L, composer, 3072, 5);
            boolean zR = composer.R(this.f9666b);
            final z3 z3Var = this.f9666b;
            Object objO = composer.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: b1.s4
                    public final Object invoke() {
                        return r4.d.c(z3Var);
                    }
                };
                composer.I(objO);
            }
            Function0.h((Function0) objO, null, false, null, null, null, null, wVarI, null, s1.v.e(-929149933, true, new a(this.f9667c), composer, 54), composer, 805306368, 382);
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
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n34#2,6:382\n34#2,6:388\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n*L\n250#1:382,6\n281#1:388,6\n*E\n"})
    static final class e implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f9669a = new e();

        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(ArrayList arrayList, int i6, v.a aVar) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                v vVar = (v) arrayList.get(i7);
                v.a.R(aVar, vVar, 0, (i6 - vVar.getHeight()) / 2, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // u2.d0
        public final e0 e(m mVar, List<? extends c0> list, long j6) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            boolean z6 = false;
            int iO0 = Integer.MIN_VALUE;
            int iO1 = Integer.MIN_VALUE;
            int iMax = 0;
            for (int i6 = 0; i6 < size; i6++) {
                v vVarN0 = list.get(i6).n0(j6);
                arrayList.add(vVarN0);
                if (vVarN0.o0(u2.b.a()) != Integer.MIN_VALUE && (iO0 == Integer.MIN_VALUE || vVarN0.o0(u2.b.a()) < iO0)) {
                    iO0 = vVarN0.o0(u2.b.a());
                }
                if (vVarN0.o0(u2.b.b()) != Integer.MIN_VALUE && (iO1 == Integer.MIN_VALUE || vVarN0.o0(u2.b.b()) > iO1)) {
                    iO1 = vVarN0.o0(u2.b.b());
                }
                iMax = Math.max(iMax, vVarN0.getHeight());
            }
            if (iO0 != Integer.MIN_VALUE && iO1 != Integer.MIN_VALUE) {
                z6 = true;
            }
            final int iMax2 = Math.max(mVar.o1((iO0 == iO1 || !z6) ? r4.f9651h : r4.f9652i), iMax);
            return m.q1(mVar, u3.b.l(j6), iMax2, null, new Function1() { // from class: b1.t4
                public final Object invoke(Object obj) {
                    return r4.e.d(arrayList, iMax2, (v.a) obj);
                }
            }, 4, null);
        }
    }

    static {
        float f6 = 8;
        f9646c = h.h(f6);
        f9649f = h.h(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1534293206);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function3) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1534293206, i7, -1, "androidx.compose.material.NewLineButtonSnackbar (Snackbar.kt:289)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierH = g3.h(companion, 0.0f, 1, null);
            float f6 = f9645b;
            float f7 = f9646c;
            Modifier modifierR = o2.r(modifierH, f6, 0.0f, f7, f9647d, 2, null);
            androidx.compose.foundation.layout.i.m mVarK = androidx.compose.foundation.layout.i.f3440a.k();
            y1.e.Companion companion2 = y1.e.INSTANCE;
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
            Modifier modifierR2 = o2.r(androidx.compose.foundation.layout.c.h(companion, f9644a, f9650g), 0.0f, 0.0f, f7, 0.0f, 11, null);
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
            function2.invoke(composerD, Integer.valueOf(i7 & 14));
            composerD.l();
            Modifier modifierB = f0Var.b(companion, companion2.j());
            d0 d0VarI2 = p.i(companion2.o(), false);
            int iA3 = g.a(composerD, 0);
            p008k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierB);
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
            function3.invoke(composerD, Integer.valueOf((i7 >> 3) & 14));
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
            d3VarF.a(new Function2() { // from class: b1.p4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.g(function2, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, Function2 function3, int i6, Composer composer, int i7) {
        f(function2, function3, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(1302703572);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function3) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1302703572, i7, -1, "androidx.compose.material.OneRowSnackbar (Snackbar.kt:310)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierR = o2.r(companion, f9645b, 0.0f, f9646c, 0.0f, 10, null);
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new a("action", "text");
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
            Modifier modifierP = o2.p(i.b(companion, "text"), 0.0f, f9648e, 1, null);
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
            function2.invoke(composerD, Integer.valueOf(i7 & 14));
            composerD.l();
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
            function3.invoke(composerD, Integer.valueOf((i7 >> 3) & 14));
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
            d3VarF.a(new Function2() { // from class: b1.o4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.i(function2, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function2 function2, Function2 function3, int i6, Composer composer, int i7) {
        h(function2, function3, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:112:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x0146  */
    /* JADX WARN: Code duplicated, block: B:115:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x014f  */
    /* JADX WARN: Code duplicated, block: B:119:0x015c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0161  */
    /* JADX WARN: Code duplicated, block: B:125:0x016d  */
    /* JADX WARN: Code duplicated, block: B:126:0x017a  */
    /* JADX WARN: Code duplicated, block: B:128:0x017e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0193  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01de  */
    /* JADX WARN: Code duplicated, block: B:138:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:141:0x0200  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0103  */
    /* JADX WARN: Code duplicated, block: B:95:0x0110  */
    public static final void j(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, boolean z6, x1 x1Var, long j6, long j7, float f6, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i9;
        boolean z7;
        int i10;
        x1 x1Var2;
        long jA;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        Composer composer2;
        final Modifier modifier2;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        final boolean z9;
        final x1 x1Var3;
        final long j8;
        final long j9;
        final float f7;
        d3 d3VarF;
        Modifier modifier3;
        Function2<? super Composer, ? super Integer, Unit> function6;
        x1 small;
        long jN;
        long j10;
        float fH;
        x1 x1Var4;
        long j11;
        int i15;
        int i16;
        Composer composerD = composer.D(-662779944);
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
                function4 = function2;
                i8 |= composerD.R(function4) ? 32 : 16;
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
                        int i19 = composerD.changed(x1Var2) ? 2048 : 1024;
                        i8 |= i19;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jA = j6;
                        int i20 = composerD.A(jA) ? 16384 : 8192;
                        i8 |= i20;
                    } else {
                        jA = j6;
                    }
                    i8 |= i20;
                } else {
                    jA = j6;
                }
                if ((196608 & i6) != 0) {
                    if ((i7 & 32) == 0 || !composerD.A(j7)) {
                        i16 = 65536;
                    } else {
                        i16 = 131072;
                    }
                    i8 |= i16;
                }
                i11 = i7 & 64;
                i12 = 1572864;
                if (i11 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.x(f6)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((4793491 & i8) != 4793490) {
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
                            function6 = null;
                        } else {
                            function6 = function4;
                        }
                        if (i9 != 0) {
                            z7 = false;
                        }
                        if ((i7 & 8) != 0) {
                            small = s2.f9692a.b(composerD, 6).getSmall();
                            i8 &= -7169;
                        } else {
                            small = x1Var2;
                        }
                        if ((i7 & 16) != 0) {
                            jA = a4.f8989a.a(composerD, 6);
                            i8 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 = (-458753) & i8;
                        } else {
                            jN = j7;
                        }
                        if (i11 != 0) {
                            j10 = jA;
                            fH = h.h(6);
                        } else {
                            j10 = jA;
                            fH = f6;
                        }
                        x1Var4 = small;
                        j11 = jN;
                        i15 = -662779944;
                    } else {
                        composerD.r();
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                        }
                        j11 = j7;
                        fH = f6;
                        function6 = function4;
                        i12 = 1572864;
                        i15 = -662779944;
                        j10 = jA;
                        modifier3 = modifier;
                        x1Var4 = x1Var2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i15, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:93)");
                    }
                    int i21 = i8 >> 6;
                    composer2 = composerD;
                    z4.c(modifier3, x1Var4, j10, j11, null, fH, s1.v.e(-1429068516, true, new b(function6, function3, z7), composerD, 54), composer2, i12 | (i8 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | ((i8 >> 3) & 458752), 16);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function5 = function6;
                    z9 = z7;
                    modifier2 = modifier3;
                    x1Var3 = x1Var4;
                    j8 = j10;
                    j9 = j11;
                    f7 = fH;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function5 = function4;
                    z9 = z7;
                    x1Var3 = x1Var2;
                    j8 = jA;
                    j9 = j7;
                    f7 = f6;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.m4
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.l(modifier2, function5, z9, x1Var3, j8, j9, f7, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i19;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jA = j6;
                    if (composerD.A(jA)) {
                    }
                    i8 |= i20;
                } else {
                    jA = j6;
                }
                i8 |= i20;
            } else {
                jA = j6;
            }
            if ((196608 & i6) != 0) {
                if ((i7 & 32) == 0) {
                    i16 = 65536;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            i11 = i7 & 64;
            i12 = 1572864;
            if (i11 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.x(f6)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.R(function3)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((4793491 & i8) != 4793490) {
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
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
                        i8 &= -7169;
                    } else {
                        small = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 = (-458753) & i8;
                    } else {
                        jN = j7;
                    }
                    if (i11 != 0) {
                        j10 = jA;
                        fH = h.h(6);
                    } else {
                        j10 = jA;
                        fH = f6;
                    }
                    x1Var4 = small;
                    j11 = jN;
                    i15 = -662779944;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
                        i8 &= -7169;
                    } else {
                        small = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 = (-458753) & i8;
                    } else {
                        jN = j7;
                    }
                    if (i11 != 0) {
                        j10 = jA;
                        fH = h.h(6);
                    } else {
                        j10 = jA;
                        fH = f6;
                    }
                    x1Var4 = small;
                    j11 = jN;
                    i15 = -662779944;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i15, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:93)");
                }
                int i22 = i8 >> 6;
                composer2 = composerD;
                z4.c(modifier3, x1Var4, j10, j11, null, fH, s1.v.e(-1429068516, true, new b(function6, function3, z7), composerD, 54), composer2, i12 | (i8 & 14) | (i22 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i22 & 896) | (i22 & 7168) | ((i8 >> 3) & 458752), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function5 = function6;
                z9 = z7;
                modifier2 = modifier3;
                x1Var3 = x1Var4;
                j8 = j10;
                j9 = j11;
                f7 = fH;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function5 = function4;
                z9 = z7;
                x1Var3 = x1Var2;
                j8 = jA;
                j9 = j7;
                f7 = f6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.m4
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.l(modifier2, function5, z9, x1Var3, j8, j9, f7, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        function4 = function2;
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
                    i8 |= i19;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i19;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jA = j6;
                    if (composerD.A(jA)) {
                    }
                    i8 |= i20;
                } else {
                    jA = j6;
                }
                i8 |= i20;
            } else {
                jA = j6;
            }
            if ((196608 & i6) != 0) {
                if ((i7 & 32) == 0) {
                    i16 = 65536;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
            i11 = i7 & 64;
            i12 = 1572864;
            if (i11 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.x(f6)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.R(function3)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((4793491 & i8) != 4793490) {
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
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
                        i8 &= -7169;
                    } else {
                        small = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 = (-458753) & i8;
                    } else {
                        jN = j7;
                    }
                    if (i11 != 0) {
                        j10 = jA;
                        fH = h.h(6);
                    } else {
                        j10 = jA;
                        fH = f6;
                    }
                    x1Var4 = small;
                    j11 = jN;
                    i15 = -662779944;
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i18 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        small = s2.f9692a.b(composerD, 6).getSmall();
                        i8 &= -7169;
                    } else {
                        small = x1Var2;
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 = (-458753) & i8;
                    } else {
                        jN = j7;
                    }
                    if (i11 != 0) {
                        j10 = jA;
                        fH = h.h(6);
                    } else {
                        j10 = jA;
                        fH = f6;
                    }
                    x1Var4 = small;
                    j11 = jN;
                    i15 = -662779944;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i15, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:93)");
                }
                int i23 = i8 >> 6;
                composer2 = composerD;
                z4.c(modifier3, x1Var4, j10, j11, null, fH, s1.v.e(-1429068516, true, new b(function6, function3, z7), composerD, 54), composer2, i12 | (i8 & 14) | (i23 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i23 & 896) | (i23 & 7168) | ((i8 >> 3) & 458752), 16);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function5 = function6;
                z9 = z7;
                modifier2 = modifier3;
                x1Var3 = x1Var4;
                j8 = j10;
                j9 = j11;
                f7 = fH;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function5 = function4;
                z9 = z7;
                x1Var3 = x1Var2;
                j8 = jA;
                j9 = j7;
                f7 = f6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.m4
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.l(modifier2, function5, z9, x1Var3, j8, j9, f7, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                i8 |= i19;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i19;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                jA = j6;
                if (composerD.A(jA)) {
                }
                i8 |= i20;
            } else {
                jA = j6;
            }
            i8 |= i20;
        } else {
            jA = j6;
        }
        if ((196608 & i6) != 0) {
            if ((i7 & 32) == 0) {
                i16 = 65536;
            } else {
                i16 = 65536;
            }
            i8 |= i16;
        }
        i11 = i7 & 64;
        i12 = 1572864;
        if (i11 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.x(f6)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i8 |= i13;
        }
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.R(function3)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i8 |= i14;
        }
        if ((4793491 & i8) != 4793490) {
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
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (i9 != 0) {
                    z7 = false;
                }
                if ((i7 & 8) != 0) {
                    small = s2.f9692a.b(composerD, 6).getSmall();
                    i8 &= -7169;
                } else {
                    small = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jA = a4.f8989a.a(composerD, 6);
                    i8 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i8 = (-458753) & i8;
                } else {
                    jN = j7;
                }
                if (i11 != 0) {
                    j10 = jA;
                    fH = h.h(6);
                } else {
                    j10 = jA;
                    fH = f6;
                }
                x1Var4 = small;
                j11 = jN;
                i15 = -662779944;
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i18 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (i9 != 0) {
                    z7 = false;
                }
                if ((i7 & 8) != 0) {
                    small = s2.f9692a.b(composerD, 6).getSmall();
                    i8 &= -7169;
                } else {
                    small = x1Var2;
                }
                if ((i7 & 16) != 0) {
                    jA = a4.f8989a.a(composerD, 6);
                    i8 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i8 = (-458753) & i8;
                } else {
                    jN = j7;
                }
                if (i11 != 0) {
                    j10 = jA;
                    fH = h.h(6);
                } else {
                    j10 = jA;
                    fH = f6;
                }
                x1Var4 = small;
                j11 = jN;
                i15 = -662779944;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(i15, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:93)");
            }
            int i24 = i8 >> 6;
            composer2 = composerD;
            z4.c(modifier3, x1Var4, j10, j11, null, fH, s1.v.e(-1429068516, true, new b(function6, function3, z7), composerD, 54), composer2, i12 | (i8 & 14) | (i24 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i24 & 896) | (i24 & 7168) | ((i8 >> 3) & 458752), 16);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function5 = function6;
            z9 = z7;
            modifier2 = modifier3;
            x1Var3 = x1Var4;
            j8 = j10;
            j9 = j11;
            f7 = fH;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            function5 = function4;
            z9 = z7;
            x1Var3 = x1Var2;
            j8 = jA;
            j9 = j7;
            f7 = f6;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.m4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.l(modifier2, function5, z9, x1Var3, j8, j9, f7, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x014a  */
    /* JADX WARN: Code duplicated, block: B:117:0x014f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0156  */
    /* JADX WARN: Code duplicated, block: B:123:0x0167  */
    /* JADX WARN: Code duplicated, block: B:126:0x0173  */
    /* JADX WARN: Code duplicated, block: B:129:0x0183  */
    /* JADX WARN: Code duplicated, block: B:130:0x018d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0191  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01db  */
    /* JADX WARN: Code duplicated, block: B:145:0x0222  */
    /* JADX WARN: Code duplicated, block: B:147:0x0232  */
    /* JADX WARN: Code duplicated, block: B:150:0x0248  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00db  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0107  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    public static final void k(final z3 z3Var, Modifier modifier, boolean z6, x1 x1Var, long j6, long j7, long j8, float f6, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        int i10;
        x1 small;
        long jA;
        long jN;
        int i11;
        int i12;
        boolean z8;
        Composer composer2;
        final float f7;
        final Modifier modifier3;
        final boolean z9;
        final x1 x1Var2;
        final long j9;
        final long j10;
        final long j11;
        d3 d3VarF;
        long jB;
        float fH;
        long j12;
        long j13;
        boolean z10;
        x1 x1Var3;
        long j14;
        String strC;
        z3 z3Var2;
        s1.b bVarE;
        int i13;
        int i14;
        Composer composerD = composer.D(258660814);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(z3Var) : composerD.R(z3Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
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
                        small = x1Var;
                        int i16 = composerD.changed(small) ? 2048 : 1024;
                        i8 |= i16;
                    } else {
                        small = x1Var;
                    }
                    i8 |= i16;
                } else {
                    small = x1Var;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        jA = j6;
                        int i17 = composerD.A(jA) ? 16384 : 8192;
                        i8 |= i17;
                    } else {
                        jA = j6;
                    }
                    i8 |= i17;
                } else {
                    jA = j6;
                }
                if ((196608 & i6) == 0) {
                    jN = j7;
                    if ((i7 & 32) == 0 || !composerD.A(jN)) {
                        i14 = 65536;
                    } else {
                        i14 = 131072;
                    }
                    i8 |= i14;
                } else {
                    jN = j7;
                }
                if ((1572864 & i6) != 0) {
                    if ((i7 & 64) == 0 || !composerD.A(j8)) {
                        i13 = 524288;
                    } else {
                        i13 = 1048576;
                    }
                    i8 |= i13;
                }
                i11 = i7 & 128;
                if (i11 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
                if ((4793491 & i8) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0 || composerD.s()) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = false;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            small = s2.f9692a.b(composerD, 6).getSmall();
                        }
                        if ((i7 & 16) != 0) {
                            jA = a4.f8989a.a(composerD, 6);
                            i8 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            jN = s2.f9692a.a(composerD, 6).n();
                            i8 &= -458753;
                        }
                        if ((i7 & 64) != 0) {
                            jB = a4.f8989a.b(composerD, 6);
                            i8 &= -3670017;
                        } else {
                            jB = j8;
                        }
                        if (i11 != 0) {
                            fH = h.h(6);
                        } else {
                            fH = f6;
                        }
                        j12 = jN;
                        j13 = jB;
                        z10 = z7;
                        x1Var3 = small;
                        j14 = jA;
                    } else {
                        composerD.r();
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                        }
                        if ((i7 & 32) != 0) {
                            i8 &= -458753;
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                        }
                        j13 = j8;
                        fH = f6;
                        x1Var3 = small;
                        j14 = jA;
                        j12 = jN;
                        z10 = z7;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(258660814, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:165)");
                    }
                    strC = z3Var.c();
                    if (strC != null) {
                        composerD.v(593509092);
                        z3Var2 = z3Var;
                        bVarE = s1.v.e(1843479216, true, new d(j13, z3Var2, strC), composerD, 54);
                        composerD.t();
                    } else {
                        z3Var2 = z3Var;
                        composerD.v(593808056);
                        composerD.t();
                        bVarE = null;
                    }
                    composer2 = composerD;
                    j(o2.n(modifier2, h.h(12)), bVarE, z10, x1Var3, j14, j12, fH, s1.v.e(-261845785, true, new c(z3Var2), composerD, 54), composer2, (i8 & 896) | 12582912 | (i8 & 7168) | (57344 & i8) | (458752 & i8) | ((i8 >> 3) & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j11 = j13;
                    modifier3 = modifier2;
                    z9 = z10;
                    x1Var2 = x1Var3;
                    j9 = j14;
                    j10 = j12;
                    f7 = fH;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    modifier3 = modifier2;
                    z9 = z7;
                    x1Var2 = small;
                    j9 = jA;
                    j10 = jN;
                    j11 = j8;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.l4
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.m(z3Var, modifier3, z9, x1Var2, j9, j10, j11, f7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z7 = z6;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    small = x1Var;
                    if (composerD.changed(small)) {
                    }
                    i8 |= i16;
                } else {
                    small = x1Var;
                }
                i8 |= i16;
            } else {
                small = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jA = j6;
                    if (composerD.A(jA)) {
                    }
                    i8 |= i17;
                } else {
                    jA = j6;
                }
                i8 |= i17;
            } else {
                jA = j6;
            }
            if ((196608 & i6) == 0) {
                jN = j7;
                if ((i7 & 32) == 0) {
                    i14 = 65536;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            } else {
                jN = j7;
            }
            if ((1572864 & i6) != 0) {
                if ((i7 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            i11 = i7 & 128;
            if (i11 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.x(f6)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((4793491 & i8) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        small = s2.f9692a.b(composerD, 6).getSmall();
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        jB = a4.f8989a.b(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jB = j8;
                    }
                    if (i11 != 0) {
                        fH = h.h(6);
                    } else {
                        fH = f6;
                    }
                    j12 = jN;
                    j13 = jB;
                    z10 = z7;
                    x1Var3 = small;
                    j14 = jA;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        small = s2.f9692a.b(composerD, 6).getSmall();
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        jB = a4.f8989a.b(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jB = j8;
                    }
                    if (i11 != 0) {
                        fH = h.h(6);
                    } else {
                        fH = f6;
                    }
                    j12 = jN;
                    j13 = jB;
                    z10 = z7;
                    x1Var3 = small;
                    j14 = jA;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(258660814, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:165)");
                }
                strC = z3Var.c();
                if (strC != null) {
                    composerD.v(593509092);
                    z3Var2 = z3Var;
                    bVarE = s1.v.e(1843479216, true, new d(j13, z3Var2, strC), composerD, 54);
                    composerD.t();
                } else {
                    z3Var2 = z3Var;
                    composerD.v(593808056);
                    composerD.t();
                    bVarE = null;
                }
                composer2 = composerD;
                j(o2.n(modifier2, h.h(12)), bVarE, z10, x1Var3, j14, j12, fH, s1.v.e(-261845785, true, new c(z3Var2), composerD, 54), composer2, (i8 & 896) | 12582912 | (i8 & 7168) | (57344 & i8) | (458752 & i8) | ((i8 >> 3) & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j11 = j13;
                modifier3 = modifier2;
                z9 = z10;
                x1Var2 = x1Var3;
                j9 = j14;
                j10 = j12;
                f7 = fH;
            } else {
                composer2 = composerD;
                composer2.r();
                f7 = f6;
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = small;
                j9 = jA;
                j10 = jN;
                j11 = j8;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l4
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.m(z3Var, modifier3, z9, x1Var2, j9, j10, j11, f7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    small = x1Var;
                    if (composerD.changed(small)) {
                    }
                    i8 |= i16;
                } else {
                    small = x1Var;
                }
                i8 |= i16;
            } else {
                small = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    jA = j6;
                    if (composerD.A(jA)) {
                    }
                    i8 |= i17;
                } else {
                    jA = j6;
                }
                i8 |= i17;
            } else {
                jA = j6;
            }
            if ((196608 & i6) == 0) {
                jN = j7;
                if ((i7 & 32) == 0) {
                    i14 = 65536;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            } else {
                jN = j7;
            }
            if ((1572864 & i6) != 0) {
                if ((i7 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            i11 = i7 & 128;
            if (i11 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.x(f6)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((4793491 & i8) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        small = s2.f9692a.b(composerD, 6).getSmall();
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        jB = a4.f8989a.b(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jB = j8;
                    }
                    if (i11 != 0) {
                        fH = h.h(6);
                    } else {
                        fH = f6;
                    }
                    j12 = jN;
                    j13 = jB;
                    z10 = z7;
                    x1Var3 = small;
                    j14 = jA;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        small = s2.f9692a.b(composerD, 6).getSmall();
                    }
                    if ((i7 & 16) != 0) {
                        jA = a4.f8989a.a(composerD, 6);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        jN = s2.f9692a.a(composerD, 6).n();
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        jB = a4.f8989a.b(composerD, 6);
                        i8 &= -3670017;
                    } else {
                        jB = j8;
                    }
                    if (i11 != 0) {
                        fH = h.h(6);
                    } else {
                        fH = f6;
                    }
                    j12 = jN;
                    j13 = jB;
                    z10 = z7;
                    x1Var3 = small;
                    j14 = jA;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(258660814, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:165)");
                }
                strC = z3Var.c();
                if (strC != null) {
                    composerD.v(593509092);
                    z3Var2 = z3Var;
                    bVarE = s1.v.e(1843479216, true, new d(j13, z3Var2, strC), composerD, 54);
                    composerD.t();
                } else {
                    z3Var2 = z3Var;
                    composerD.v(593808056);
                    composerD.t();
                    bVarE = null;
                }
                composer2 = composerD;
                j(o2.n(modifier2, h.h(12)), bVarE, z10, x1Var3, j14, j12, fH, s1.v.e(-261845785, true, new c(z3Var2), composerD, 54), composer2, (i8 & 896) | 12582912 | (i8 & 7168) | (57344 & i8) | (458752 & i8) | ((i8 >> 3) & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j11 = j13;
                modifier3 = modifier2;
                z9 = z10;
                x1Var2 = x1Var3;
                j9 = j14;
                j10 = j12;
                f7 = fH;
            } else {
                composer2 = composerD;
                composer2.r();
                f7 = f6;
                modifier3 = modifier2;
                z9 = z7;
                x1Var2 = small;
                j9 = jA;
                j10 = jN;
                j11 = j8;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.l4
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.m(z3Var, modifier3, z9, x1Var2, j9, j10, j11, f7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z7 = z6;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                small = x1Var;
                if (composerD.changed(small)) {
                }
                i8 |= i16;
            } else {
                small = x1Var;
            }
            i8 |= i16;
        } else {
            small = x1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                jA = j6;
                if (composerD.A(jA)) {
                }
                i8 |= i17;
            } else {
                jA = j6;
            }
            i8 |= i17;
        } else {
            jA = j6;
        }
        if ((196608 & i6) == 0) {
            jN = j7;
            if ((i7 & 32) == 0) {
                i14 = 65536;
            } else {
                i14 = 65536;
            }
            i8 |= i14;
        } else {
            jN = j7;
        }
        if ((1572864 & i6) != 0) {
            if ((i7 & 64) == 0) {
                i13 = 524288;
            } else {
                i13 = 524288;
            }
            i8 |= i13;
        }
        i11 = i7 & 128;
        if (i11 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.x(f6)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i8 |= i12;
        }
        if ((4793491 & i8) != 4793490) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = false;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    small = s2.f9692a.b(composerD, 6).getSmall();
                }
                if ((i7 & 16) != 0) {
                    jA = a4.f8989a.a(composerD, 6);
                    i8 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i8 &= -458753;
                }
                if ((i7 & 64) != 0) {
                    jB = a4.f8989a.b(composerD, 6);
                    i8 &= -3670017;
                } else {
                    jB = j8;
                }
                if (i11 != 0) {
                    fH = h.h(6);
                } else {
                    fH = f6;
                }
                j12 = jN;
                j13 = jB;
                z10 = z7;
                x1Var3 = small;
                j14 = jA;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = false;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    small = s2.f9692a.b(composerD, 6).getSmall();
                }
                if ((i7 & 16) != 0) {
                    jA = a4.f8989a.a(composerD, 6);
                    i8 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    jN = s2.f9692a.a(composerD, 6).n();
                    i8 &= -458753;
                }
                if ((i7 & 64) != 0) {
                    jB = a4.f8989a.b(composerD, 6);
                    i8 &= -3670017;
                } else {
                    jB = j8;
                }
                if (i11 != 0) {
                    fH = h.h(6);
                } else {
                    fH = f6;
                }
                j12 = jN;
                j13 = jB;
                z10 = z7;
                x1Var3 = small;
                j14 = jA;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(258660814, i8, -1, "androidx.compose.material.Snackbar (Snackbar.kt:165)");
            }
            strC = z3Var.c();
            if (strC != null) {
                composerD.v(593509092);
                z3Var2 = z3Var;
                bVarE = s1.v.e(1843479216, true, new d(j13, z3Var2, strC), composerD, 54);
                composerD.t();
            } else {
                z3Var2 = z3Var;
                composerD.v(593808056);
                composerD.t();
                bVarE = null;
            }
            composer2 = composerD;
            j(o2.n(modifier2, h.h(12)), bVarE, z10, x1Var3, j14, j12, fH, s1.v.e(-261845785, true, new c(z3Var2), composerD, 54), composer2, (i8 & 896) | 12582912 | (i8 & 7168) | (57344 & i8) | (458752 & i8) | ((i8 >> 3) & 3670016), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j11 = j13;
            modifier3 = modifier2;
            z9 = z10;
            x1Var2 = x1Var3;
            j9 = j14;
            j10 = j12;
            f7 = fH;
        } else {
            composer2 = composerD;
            composer2.r();
            f7 = f6;
            modifier3 = modifier2;
            z9 = z7;
            x1Var2 = small;
            j9 = jA;
            j10 = jN;
            j11 = j8;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.l4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.m(z3Var, modifier3, z9, x1Var2, j9, j10, j11, f7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Modifier modifier, Function2 function2, boolean z6, x1 x1Var, long j6, long j7, float f6, Function2 function3, int i6, int i7, Composer composer, int i8) {
        j(modifier, function2, z6, x1Var, j6, j7, f6, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(z3 z3Var, Modifier modifier, boolean z6, x1 x1Var, long j6, long j7, long j8, float f6, int i6, int i7, Composer composer, int i8) {
        k(z3Var, modifier, z6, x1Var, j6, j7, j8, f6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(343813818);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(343813818, i7, -1, "androidx.compose.material.TextOnlySnackbar (Snackbar.kt:235)");
            }
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = e.f9669a;
                composerD.I(objO);
            }
            d0 d0Var = (d0) objO;
            Modifier.Companion companion = Modifier.INSTANCE;
            int iA = g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, companion);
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
            Modifier modifierO = o2.o(companion, f9645b, f9648e);
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA2 = g.a(composerD, 0);
            p008k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO);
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
            function2.invoke(composerD, Integer.valueOf(i7 & 14));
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
            d3VarF.a(new Function2() { // from class: b1.n4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.o(function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function2 function2, int i6, Composer composer, int i7) {
        n(function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
