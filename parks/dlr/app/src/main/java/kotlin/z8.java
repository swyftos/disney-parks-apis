package kotlin;

import a0.h0;
import a0.i2;
import a0.l;
import a0.t2;
import a0.v2;
import a0.w2;
import androidx.compose.foundation.k1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.v;
import j3.TextStyle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.j;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.v4;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import x2.d0;
import x2.e0;
import x3.h;
import x3.w;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a}\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ar\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001b\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\"\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001aK\u0010+\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010,\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00104\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/\"\u0014\u00106\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/\"\u0014\u00107\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/\"\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00109\"\u0014\u0010;\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/¨\u0006=²\u0006\f\u0010<\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/e;", "modifier", "enabled", "text", "icon", "Lf0/m;", "interactionSource", "Landroidx/compose/ui/graphics/i0;", "selectedContentColor", "unselectedContentColor", "e", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lf0/m;JJLn1/m;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ExtensionFunctionType;", "content", "f", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLf0/m;JJLkotlin/jvm/functions/Function3;Ln1/m;II)V", "activeColor", "inactiveColor", "i", "(JJZLkotlin/jvm/functions/Function2;Ln1/m;I)V", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Landroidx/compose/ui/layout/v$a;", "Landroidx/compose/ui/layout/v;", "textOrIconPlaceable", "", "tabHeight", "t", "(Landroidx/compose/ui/layout/v$a;Landroidx/compose/ui/layout/v;I)V", "Lx3/d;", "density", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "s", "(Landroidx/compose/ui/layout/v$a;Lx3/d;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;IIII)V", "Lx3/h;", "a", "F", "SmallTabHeight", "b", "LargeTabHeight", "c", "HorizontalTextPadding", "d", "SingleLineTextBaselineWithIcon", "DoubleLineTextBaselineWithIcon", "Lx3/v;", "J", "IconDistanceFromBaseline", "TextDistanceFromLeadingIcon", "color", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,427:1\n75#2:428\n75#2:429\n75#2:430\n67#3:431\n65#3,5:432\n71#3:443\n1247#4,6:437\n1282#4,6:451\n1832#5,7:444\n79#6:457\n77#6,8:458\n86#6,3:475\n89#6,2:484\n79#6,6:497\n86#6,3:512\n89#6,2:521\n93#6:526\n79#6,6:538\n86#6,3:553\n89#6,2:562\n93#6:567\n93#6:571\n347#7,9:466\n356#7:486\n347#7,9:503\n356#7,3:523\n347#7,9:544\n356#7,3:564\n357#7,2:569\n4206#8,6:478\n4206#8,6:515\n4206#8,6:556\n70#9:487\n67#9,9:488\n77#9:527\n70#9:528\n67#9,9:529\n77#9:568\n1#10:572\n85#11:573\n113#12:574\n113#12:575\n113#12:576\n113#12:577\n113#12:578\n113#12:579\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt\n*L\n96#1:428\n158#1:429\n227#1:430\n270#1:431\n270#1:432,5\n270#1:443\n270#1:437,6\n306#1:451,6\n270#1:444,7\n299#1:457\n299#1:458,8\n299#1:475,3\n299#1:484,2\n301#1:497,6\n301#1:512,3\n301#1:521,2\n301#1:526\n304#1:538,6\n304#1:553,3\n304#1:562,2\n304#1:567\n299#1:571\n299#1:466,9\n299#1:486\n301#1:503,9\n301#1:523,3\n304#1:544,9\n304#1:564,3\n299#1:569,2\n299#1:478,6\n301#1:515,6\n304#1:556,6\n301#1:487\n301#1:488,9\n301#1:527\n304#1:528\n304#1:529,9\n304#1:568\n270#1:573\n406#1:574\n407#1:575\n415#1:576\n419#1:577\n422#1:578\n426#1:579\n*E\n"})
public final class z8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f10220a = h.h(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f10221b = h.h(72);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f10222c = h.h(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f10223d = h.h(14);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f10224e = h.h(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f10225f = w.i(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f10226g = h.h(8);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<f0, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f10227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f10228b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3) {
            this.f10227a = function2;
            this.f10228b = function3;
        }

        public final void a(f0 f0Var, m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1088373601, i6, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:114)");
            }
            z8.g(this.f10227a, this.f10228b, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f0) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$Tab$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,427:1\n87#2,6:428\n94#2:464\n79#3,6:434\n86#3,3:449\n89#3,2:458\n93#3:463\n347#4,9:440\n356#4,3:460\n4206#5,6:452\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$Tab$3\n*L\n237#1:428,6\n237#1:464\n237#1:434,6\n237#1:449,3\n237#1:458,2\n237#1:463\n237#1:440,9\n237#1:460,3\n237#1:452,6\n*E\n"})
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f10229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f10230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f0.m f10231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k1 f10232d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f10233e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f10234f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<f0, m, Integer, Unit> f10235g;

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.e eVar, boolean z5, f0.m mVar, k1 k1Var, boolean z6, Function0<Unit> function0, Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            this.f10229a = eVar;
            this.f10230b = z5;
            this.f10231c = mVar;
            this.f10232d = k1Var;
            this.f10233e = z6;
            this.f10234f = function0;
            this.f10235g = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-652402312, i6, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:236)");
            }
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.foundation.selection.a.a(this.f10229a, this.f10230b, this.f10231c, this.f10232d, this.f10233e, j.j(j.INSTANCE.h()), this.f10234f), 0.0f, 1, null);
            b2.e.b bVarG = b2.e.INSTANCE.g();
            androidx.compose.foundation.layout.j.f fVarE = androidx.compose.foundation.layout.j.f3637a.e();
            Function3<f0, m, Integer, Unit> function3 = this.f10235g;
            d0 d0VarA = c0.a(fVarE, bVarG, mVar, 54);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarH);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            function3.invoke(g0.f3571a, mVar, 6);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f10236a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super m, ? super Integer, Unit> function2) {
            this.f10236a = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1101313667, i6, -1, "androidx.compose.material.Tab.<anonymous>.<anonymous> (Tab.kt:101)");
            }
            oa.j(TextStyle.c(z3.f10204a.c(mVar, 6).getButton(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, u3.j.INSTANCE.a(), 0, 0L, null, null, null, 0, 0, null, 16744447, null), this.f10236a, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n563#2,2:428\n34#2,6:430\n565#2:436\n563#2,2:438\n34#2,6:440\n565#2:446\n1#3:437\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n*L\n310#1:428,2\n310#1:430,6\n310#1:436\n320#1:438,2\n320#1:440,6\n320#1:446\n*E\n"})
    static final class d implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f10237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f10238b;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3) {
            this.f10237a = function2;
            this.f10238b = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(v vVar, v vVar2, androidx.compose.ui.layout.m mVar, int i6, int i7, Integer num, Integer num2, v.a aVar) {
            if (vVar != null && vVar2 != null) {
                Intrinsics.checkNotNull(num);
                int iIntValue = num.intValue();
                Intrinsics.checkNotNull(num2);
                z8.s(aVar, mVar, vVar, vVar2, i6, i7, iIntValue, num2.intValue());
            } else if (vVar != null) {
                z8.t(aVar, vVar, i7);
            } else if (vVar2 != null) {
                z8.t(aVar, vVar2, i7);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // x2.d0
        public final e0 c(final androidx.compose.ui.layout.m mVar, List<? extends x2.c0> list, long j6) throws KotlinNothingValueException {
            final v vVarU0;
            final v vVarU1;
            if (this.f10237a != null) {
                int size = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        z3.b.f("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                    x2.c0 c0Var = list.get(i6);
                    if (Intrinsics.areEqual(i.a(c0Var), "text")) {
                        vVarU0 = c0Var.u0(x3.b.d(j6, 0, 0, 0, 0, 11, null));
                        break;
                    }
                    i6++;
                }
            } else {
                vVarU0 = null;
            }
            if (this.f10238b != null) {
                int size2 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        z3.b.f("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                    x2.c0 c0Var2 = list.get(i7);
                    if (Intrinsics.areEqual(i.a(c0Var2), "icon")) {
                        vVarU1 = c0Var2.u0(j6);
                        break;
                    }
                    i7++;
                }
            } else {
                vVarU1 = null;
            }
            final int iMax = Math.max(vVarU0 != null ? vVarU0.getWidth() : 0, vVarU1 != null ? vVarU1.getWidth() : 0);
            final int iR1 = mVar.r1((vVarU0 == null || vVarU1 == null) ? z8.f10220a : z8.f10221b);
            final Integer numValueOf = vVarU0 != null ? Integer.valueOf(vVarU0.H(x2.b.a())) : null;
            final Integer numValueOf2 = vVarU0 != null ? Integer.valueOf(vVarU0.H(x2.b.b())) : null;
            return androidx.compose.ui.layout.m.s1(mVar, iMax, iR1, null, new Function1() { // from class: c1.a9
                public final Object invoke(Object obj) {
                    return z8.d.b(vVarU0, vVarU1, mVar, iMax, iR1, numValueOf, numValueOf2, (v.a) obj);
                }
            }, 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function3<i2.b<Boolean>, m, Integer, h0<androidx.compose.ui.graphics.i0>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10239a = new e();

        e() {
        }

        public final h0<androidx.compose.ui.graphics.i0> a(i2.b<Boolean> bVar, m mVar, int i6) {
            mVar.s(297582231);
            if (p008n1.w.P()) {
                p008n1.w.Y(297582231, i6, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:271)");
            }
            v2 v2VarK = bVar.b(Boolean.FALSE, Boolean.TRUE) ? l.k(150, 100, a0.g0.e()) : l.l(100, 0, a0.g0.e(), 2, null);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return v2VarK;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:101:0x0123  */
    /* JADX WARN: Code duplicated, block: B:104:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x013c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0165  */
    /* JADX WARN: Code duplicated, block: B:120:0x016a  */
    /* JADX WARN: Code duplicated, block: B:122:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0171  */
    /* JADX WARN: Code duplicated, block: B:126:0x0175  */
    /* JADX WARN: Code duplicated, block: B:127:0x0178  */
    /* JADX WARN: Code duplicated, block: B:130:0x017e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0191  */
    /* JADX WARN: Code duplicated, block: B:134:0x0197  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:147:0x023d  */
    /* JADX WARN: Code duplicated, block: B:149:0x024d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0262  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x010b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    public static final void e(final boolean z5, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, boolean z6, @Nullable Function2<? super m, ? super Integer, Unit> function2, @Nullable Function2<? super m, ? super Integer, Unit> function3, @Nullable f0.m mVar, long j6, long j7, @Nullable m mVar2, final int i6, final int i7) {
        boolean z7;
        int i8;
        Function0<Unit> function1;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z8;
        int i10;
        int i11;
        Function2<? super m, ? super Integer, Unit> function4;
        int i12;
        int i13;
        Function2<? super m, ? super Integer, Unit> function5;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z9;
        m mVar3;
        final f0.m mVar4;
        final androidx.compose.ui.e eVar3;
        final boolean z10;
        final Function2<? super m, ? super Integer, Unit> function6;
        final Function2<? super m, ? super Integer, Unit> function7;
        final long j8;
        final long j9;
        w3 w3VarC;
        v1.b bVarE;
        f0.m mVar5;
        long value;
        long j10;
        long jQ;
        int i21;
        boolean z11;
        long j11;
        int i22;
        int i23;
        m mVarA = mVar2.A(-610760526);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z7 = z5;
        } else {
            z7 = z5;
            if ((i6 & 6) == 0) {
                i8 = (mVarA.t(z7) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 48) == 0) {
                i8 |= mVarA.P(function1) ? 32 : 16;
            }
        }
        int i24 = i7 & 4;
        if (i24 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    z8 = z6;
                    if (mVarA.t(z8)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        function4 = function2;
                        if (mVarA.P(function4)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 32;
                    if (i13 != 0) {
                        if ((196608 & i6) == 0) {
                            function5 = function3;
                            if (mVarA.P(function5)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        i15 = i7 & 64;
                        if (i15 != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (mVarA.changed(mVar)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i8 |= i16;
                        }
                        i17 = 12582912;
                        if ((i6 & 12582912) == 0) {
                            if ((i7 & 128) == 0) {
                                i23 = i8;
                                i19 = i24;
                                int i25 = mVarA.x(j6) ? 8388608 : 4194304;
                                i18 = i23 | i25;
                            } else {
                                i23 = i8;
                                i19 = i24;
                            }
                            i18 = i23 | i25;
                        } else {
                            i18 = i8;
                            i19 = i24;
                        }
                        if ((i6 & 100663296) == 0) {
                            int i26 = i18;
                            if ((i7 & 256) == 0 || !mVarA.x(j7)) {
                                i22 = 33554432;
                            } else {
                                i22 = 67108864;
                            }
                            i18 = i26 | i22;
                        }
                        i20 = i18;
                        if ((i20 & 38347923) != 38347922) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i20 & 1)) {
                            mVarA.Q();
                            bVarE = null;
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i19 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z8 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if (i15 != 0) {
                                    mVar5 = null;
                                } else {
                                    mVar5 = mVar;
                                }
                                if ((i7 & 128) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i20 &= -29360129;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 256) != 0) {
                                    long j12 = value;
                                    j10 = j12;
                                    i21 = i20 & (-234881025);
                                    jQ = androidx.compose.ui.graphics.i0.q(j12, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    j10 = value;
                                    jQ = j7;
                                    i21 = i20;
                                }
                                z11 = z8;
                                j11 = j10;
                            } else {
                                mVarA.n();
                                i21 = (i7 & 128) != 0 ? i20 & (-29360129) : i20;
                                if ((i7 & 256) != 0) {
                                    i21 &= -234881025;
                                }
                                mVar5 = mVar;
                                jQ = j7;
                                i17 = 12582912;
                                z11 = z8;
                                j11 = j6;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                            }
                            if (function4 == null) {
                                mVarA.s(-1684864799);
                            } else {
                                mVarA.s(-1684864798);
                                bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                            }
                            mVarA.q();
                            int i27 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                            int i28 = i21 >> 6;
                            mVar3 = mVarA;
                            androidx.compose.ui.e eVar4 = eVar2;
                            f(z7, function1, eVar4, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i28) | i27 | (458752 & i28) | (i28 & 3670016), 0);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            function6 = function4;
                            function7 = function5;
                            eVar3 = eVar4;
                            z10 = z11;
                            mVar4 = mVar5;
                            j8 = j11;
                            j9 = jQ;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            mVar4 = mVar;
                            eVar3 = eVar2;
                            z10 = z8;
                            function6 = function4;
                            function7 = function5;
                            j8 = j6;
                            j9 = j7;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.v8
                                public final Object invoke(Object obj, Object obj2) {
                                    return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function3;
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.changed(mVar)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    i17 = 12582912;
                    if ((i6 & 12582912) == 0) {
                        if ((i7 & 128) == 0) {
                            i23 = i8;
                            i19 = i24;
                            if (mVarA.x(j6)) {
                            }
                            i18 = i23 | i25;
                        } else {
                            i23 = i8;
                            i19 = i24;
                        }
                        i18 = i23 | i25;
                    } else {
                        i18 = i8;
                        i19 = i24;
                    }
                    if ((i6 & 100663296) == 0) {
                        int i29 = i18;
                        if ((i7 & 256) == 0) {
                            i22 = 33554432;
                        } else {
                            i22 = 33554432;
                        }
                        i18 = i29 | i22;
                    }
                    i20 = i18;
                    if ((i20 & 38347923) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i20 & 1)) {
                        mVarA.Q();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j13 = value;
                                j10 = j13;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j13, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j14 = value;
                                j10 = j14;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j14, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            mVarA.s(-1684864799);
                        } else {
                            mVarA.s(-1684864798);
                            bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                        }
                        mVarA.q();
                        int i210 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                        int i211 = i21 >> 6;
                        mVar3 = mVarA;
                        androidx.compose.ui.e eVar5 = eVar2;
                        f(z7, function1, eVar5, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i211) | i210 | (458752 & i211) | (i211 & 3670016), 0);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        eVar3 = eVar5;
                        z10 = z11;
                        mVar4 = mVar5;
                        j8 = j11;
                        j9 = jQ;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        z10 = z8;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                function4 = function2;
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function3;
                        if (mVarA.P(function5)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.changed(mVar)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    i17 = 12582912;
                    if ((i6 & 12582912) == 0) {
                        if ((i7 & 128) == 0) {
                            i23 = i8;
                            i19 = i24;
                            if (mVarA.x(j6)) {
                            }
                            i18 = i23 | i25;
                        } else {
                            i23 = i8;
                            i19 = i24;
                        }
                        i18 = i23 | i25;
                    } else {
                        i18 = i8;
                        i19 = i24;
                    }
                    if ((i6 & 100663296) == 0) {
                        int i212 = i18;
                        if ((i7 & 256) == 0) {
                            i22 = 33554432;
                        } else {
                            i22 = 33554432;
                        }
                        i18 = i212 | i22;
                    }
                    i20 = i18;
                    if ((i20 & 38347923) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i20 & 1)) {
                        mVarA.Q();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j15 = value;
                                j10 = j15;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j15, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j16 = value;
                                j10 = j16;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j16, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            mVarA.s(-1684864799);
                        } else {
                            mVarA.s(-1684864798);
                            bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                        }
                        mVarA.q();
                        int i213 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                        int i214 = i21 >> 6;
                        mVar3 = mVarA;
                        androidx.compose.ui.e eVar6 = eVar2;
                        f(z7, function1, eVar6, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i214) | i213 | (458752 & i214) | (i214 & 3670016), 0);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        eVar3 = eVar6;
                        z10 = z11;
                        mVar4 = mVar5;
                        j8 = j11;
                        j9 = jQ;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        z10 = z8;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function3;
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(mVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                i17 = 12582912;
                if ((i6 & 12582912) == 0) {
                    if ((i7 & 128) == 0) {
                        i23 = i8;
                        i19 = i24;
                        if (mVarA.x(j6)) {
                        }
                        i18 = i23 | i25;
                    } else {
                        i23 = i8;
                        i19 = i24;
                    }
                    i18 = i23 | i25;
                } else {
                    i18 = i8;
                    i19 = i24;
                }
                if ((i6 & 100663296) == 0) {
                    int i215 = i18;
                    if ((i7 & 256) == 0) {
                        i22 = 33554432;
                    } else {
                        i22 = 33554432;
                    }
                    i18 = i215 | i22;
                }
                i20 = i18;
                if ((i20 & 38347923) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i20 & 1)) {
                    mVarA.Q();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j17 = value;
                            j10 = j17;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j17, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j18 = value;
                            j10 = j18;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j18, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        mVarA.s(-1684864799);
                    } else {
                        mVarA.s(-1684864798);
                        bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                    }
                    mVarA.q();
                    int i216 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                    int i217 = i21 >> 6;
                    mVar3 = mVarA;
                    androidx.compose.ui.e eVar7 = eVar2;
                    f(z7, function1, eVar7, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i217) | i216 | (458752 & i217) | (i217 & 3670016), 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    eVar3 = eVar7;
                    z10 = z11;
                    mVar4 = mVar5;
                    j8 = j11;
                    j9 = jQ;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    z10 = z8;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z8 = z6;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    function4 = function2;
                    if (mVarA.P(function4)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function3;
                        if (mVarA.P(function5)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.changed(mVar)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    i17 = 12582912;
                    if ((i6 & 12582912) == 0) {
                        if ((i7 & 128) == 0) {
                            i23 = i8;
                            i19 = i24;
                            if (mVarA.x(j6)) {
                            }
                            i18 = i23 | i25;
                        } else {
                            i23 = i8;
                            i19 = i24;
                        }
                        i18 = i23 | i25;
                    } else {
                        i18 = i8;
                        i19 = i24;
                    }
                    if ((i6 & 100663296) == 0) {
                        int i218 = i18;
                        if ((i7 & 256) == 0) {
                            i22 = 33554432;
                        } else {
                            i22 = 33554432;
                        }
                        i18 = i218 | i22;
                    }
                    i20 = i18;
                    if ((i20 & 38347923) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i20 & 1)) {
                        mVarA.Q();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j19 = value;
                                j10 = j19;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j19, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j110 = value;
                                j10 = j110;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j110, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            mVarA.s(-1684864799);
                        } else {
                            mVarA.s(-1684864798);
                            bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                        }
                        mVarA.q();
                        int i219 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                        int i2110 = i21 >> 6;
                        mVar3 = mVarA;
                        androidx.compose.ui.e eVar8 = eVar2;
                        f(z7, function1, eVar8, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i2110) | i219 | (458752 & i2110) | (i2110 & 3670016), 0);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        eVar3 = eVar8;
                        z10 = z11;
                        mVar4 = mVar5;
                        j8 = j11;
                        j9 = jQ;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        z10 = z8;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function3;
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(mVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                i17 = 12582912;
                if ((i6 & 12582912) == 0) {
                    if ((i7 & 128) == 0) {
                        i23 = i8;
                        i19 = i24;
                        if (mVarA.x(j6)) {
                        }
                        i18 = i23 | i25;
                    } else {
                        i23 = i8;
                        i19 = i24;
                    }
                    i18 = i23 | i25;
                } else {
                    i18 = i8;
                    i19 = i24;
                }
                if ((i6 & 100663296) == 0) {
                    int i2111 = i18;
                    if ((i7 & 256) == 0) {
                        i22 = 33554432;
                    } else {
                        i22 = 33554432;
                    }
                    i18 = i2111 | i22;
                }
                i20 = i18;
                if ((i20 & 38347923) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i20 & 1)) {
                    mVarA.Q();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j111 = value;
                            j10 = j111;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j111, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j112 = value;
                            j10 = j112;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j112, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        mVarA.s(-1684864799);
                    } else {
                        mVarA.s(-1684864798);
                        bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                    }
                    mVarA.q();
                    int i2112 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                    int i2113 = i21 >> 6;
                    mVar3 = mVarA;
                    androidx.compose.ui.e eVar9 = eVar2;
                    f(z7, function1, eVar9, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i2113) | i2112 | (458752 & i2113) | (i2113 & 3670016), 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    eVar3 = eVar9;
                    z10 = z11;
                    mVar4 = mVar5;
                    j8 = j11;
                    j9 = jQ;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    z10 = z8;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function4 = function2;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function3;
                    if (mVarA.P(function5)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(mVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                i17 = 12582912;
                if ((i6 & 12582912) == 0) {
                    if ((i7 & 128) == 0) {
                        i23 = i8;
                        i19 = i24;
                        if (mVarA.x(j6)) {
                        }
                        i18 = i23 | i25;
                    } else {
                        i23 = i8;
                        i19 = i24;
                    }
                    i18 = i23 | i25;
                } else {
                    i18 = i8;
                    i19 = i24;
                }
                if ((i6 & 100663296) == 0) {
                    int i2114 = i18;
                    if ((i7 & 256) == 0) {
                        i22 = 33554432;
                    } else {
                        i22 = 33554432;
                    }
                    i18 = i2114 | i22;
                }
                i20 = i18;
                if ((i20 & 38347923) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i20 & 1)) {
                    mVarA.Q();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j113 = value;
                            j10 = j113;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j113, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j114 = value;
                            j10 = j114;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j114, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        mVarA.s(-1684864799);
                    } else {
                        mVarA.s(-1684864798);
                        bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                    }
                    mVarA.q();
                    int i2115 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                    int i2116 = i21 >> 6;
                    mVar3 = mVarA;
                    androidx.compose.ui.e eVar10 = eVar2;
                    f(z7, function1, eVar10, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i2116) | i2115 | (458752 & i2116) | (i2116 & 3670016), 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    eVar3 = eVar10;
                    z10 = z11;
                    mVar4 = mVar5;
                    j8 = j11;
                    j9 = jQ;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    z10 = z8;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function3;
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(mVar)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            i17 = 12582912;
            if ((i6 & 12582912) == 0) {
                if ((i7 & 128) == 0) {
                    i23 = i8;
                    i19 = i24;
                    if (mVarA.x(j6)) {
                    }
                    i18 = i23 | i25;
                } else {
                    i23 = i8;
                    i19 = i24;
                }
                i18 = i23 | i25;
            } else {
                i18 = i8;
                i19 = i24;
            }
            if ((i6 & 100663296) == 0) {
                int i2117 = i18;
                if ((i7 & 256) == 0) {
                    i22 = 33554432;
                } else {
                    i22 = 33554432;
                }
                i18 = i2117 | i22;
            }
            i20 = i18;
            if ((i20 & 38347923) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i20 & 1)) {
                mVarA.Q();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j115 = value;
                        j10 = j115;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j115, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j116 = value;
                        j10 = j116;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j116, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    mVarA.s(-1684864799);
                } else {
                    mVarA.s(-1684864798);
                    bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                }
                mVarA.q();
                int i2118 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                int i2119 = i21 >> 6;
                mVar3 = mVarA;
                androidx.compose.ui.e eVar11 = eVar2;
                f(z7, function1, eVar11, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i2119) | i2118 | (458752 & i2119) | (i2119 & 3670016), 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                function6 = function4;
                function7 = function5;
                eVar3 = eVar11;
                z10 = z11;
                mVar4 = mVar5;
                j8 = j11;
                j9 = jQ;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                z10 = z8;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                z8 = z6;
                if (mVarA.t(z8)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    function4 = function2;
                    if (mVarA.P(function4)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 32;
                if (i13 != 0) {
                    if ((196608 & i6) == 0) {
                        function5 = function3;
                        if (mVarA.P(function5)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.changed(mVar)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i8 |= i16;
                    }
                    i17 = 12582912;
                    if ((i6 & 12582912) == 0) {
                        if ((i7 & 128) == 0) {
                            i23 = i8;
                            i19 = i24;
                            if (mVarA.x(j6)) {
                            }
                            i18 = i23 | i25;
                        } else {
                            i23 = i8;
                            i19 = i24;
                        }
                        i18 = i23 | i25;
                    } else {
                        i18 = i8;
                        i19 = i24;
                    }
                    if ((i6 & 100663296) == 0) {
                        int i21110 = i18;
                        if ((i7 & 256) == 0) {
                            i22 = 33554432;
                        } else {
                            i22 = 33554432;
                        }
                        i18 = i21110 | i22;
                    }
                    i20 = i18;
                    if ((i20 & 38347923) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i20 & 1)) {
                        mVarA.Q();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j117 = value;
                                j10 = j117;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j117, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i15 != 0) {
                                mVar5 = null;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j118 = value;
                                j10 = j118;
                                i21 = i20 & (-234881025);
                                jQ = androidx.compose.ui.graphics.i0.q(j118, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jQ = j7;
                                i21 = i20;
                            }
                            z11 = z8;
                            j11 = j10;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            mVarA.s(-1684864799);
                        } else {
                            mVarA.s(-1684864798);
                            bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                        }
                        mVarA.q();
                        int i21111 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                        int i21112 = i21 >> 6;
                        mVar3 = mVarA;
                        androidx.compose.ui.e eVar12 = eVar2;
                        f(z7, function1, eVar12, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i21112) | i21111 | (458752 & i21112) | (i21112 & 3670016), 0);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        eVar3 = eVar12;
                        z10 = z11;
                        mVar4 = mVar5;
                        j8 = j11;
                        j9 = jQ;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        mVar4 = mVar;
                        eVar3 = eVar2;
                        z10 = z8;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.v8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function3;
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(mVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                i17 = 12582912;
                if ((i6 & 12582912) == 0) {
                    if ((i7 & 128) == 0) {
                        i23 = i8;
                        i19 = i24;
                        if (mVarA.x(j6)) {
                        }
                        i18 = i23 | i25;
                    } else {
                        i23 = i8;
                        i19 = i24;
                    }
                    i18 = i23 | i25;
                } else {
                    i18 = i8;
                    i19 = i24;
                }
                if ((i6 & 100663296) == 0) {
                    int i21113 = i18;
                    if ((i7 & 256) == 0) {
                        i22 = 33554432;
                    } else {
                        i22 = 33554432;
                    }
                    i18 = i21113 | i22;
                }
                i20 = i18;
                if ((i20 & 38347923) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i20 & 1)) {
                    mVarA.Q();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j119 = value;
                            j10 = j119;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j119, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1110 = value;
                            j10 = j1110;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j1110, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        mVarA.s(-1684864799);
                    } else {
                        mVarA.s(-1684864798);
                        bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                    }
                    mVarA.q();
                    int i21114 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                    int i21115 = i21 >> 6;
                    mVar3 = mVarA;
                    androidx.compose.ui.e eVar13 = eVar2;
                    f(z7, function1, eVar13, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i21115) | i21114 | (458752 & i21115) | (i21115 & 3670016), 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    eVar3 = eVar13;
                    z10 = z11;
                    mVar4 = mVar5;
                    j8 = j11;
                    j9 = jQ;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    z10 = z8;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function4 = function2;
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function3;
                    if (mVarA.P(function5)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(mVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                i17 = 12582912;
                if ((i6 & 12582912) == 0) {
                    if ((i7 & 128) == 0) {
                        i23 = i8;
                        i19 = i24;
                        if (mVarA.x(j6)) {
                        }
                        i18 = i23 | i25;
                    } else {
                        i23 = i8;
                        i19 = i24;
                    }
                    i18 = i23 | i25;
                } else {
                    i18 = i8;
                    i19 = i24;
                }
                if ((i6 & 100663296) == 0) {
                    int i21116 = i18;
                    if ((i7 & 256) == 0) {
                        i22 = 33554432;
                    } else {
                        i22 = 33554432;
                    }
                    i18 = i21116 | i22;
                }
                i20 = i18;
                if ((i20 & 38347923) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i20 & 1)) {
                    mVarA.Q();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1111 = value;
                            j10 = j1111;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j1111, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1112 = value;
                            j10 = j1112;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j1112, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        mVarA.s(-1684864799);
                    } else {
                        mVarA.s(-1684864798);
                        bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                    }
                    mVarA.q();
                    int i21117 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                    int i21118 = i21 >> 6;
                    mVar3 = mVarA;
                    androidx.compose.ui.e eVar14 = eVar2;
                    f(z7, function1, eVar14, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i21118) | i21117 | (458752 & i21118) | (i21118 & 3670016), 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    eVar3 = eVar14;
                    z10 = z11;
                    mVar4 = mVar5;
                    j8 = j11;
                    j9 = jQ;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    z10 = z8;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function3;
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(mVar)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            i17 = 12582912;
            if ((i6 & 12582912) == 0) {
                if ((i7 & 128) == 0) {
                    i23 = i8;
                    i19 = i24;
                    if (mVarA.x(j6)) {
                    }
                    i18 = i23 | i25;
                } else {
                    i23 = i8;
                    i19 = i24;
                }
                i18 = i23 | i25;
            } else {
                i18 = i8;
                i19 = i24;
            }
            if ((i6 & 100663296) == 0) {
                int i21119 = i18;
                if ((i7 & 256) == 0) {
                    i22 = 33554432;
                } else {
                    i22 = 33554432;
                }
                i18 = i21119 | i22;
            }
            i20 = i18;
            if ((i20 & 38347923) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i20 & 1)) {
                mVarA.Q();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1113 = value;
                        j10 = j1113;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j1113, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1114 = value;
                        j10 = j1114;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j1114, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    mVarA.s(-1684864799);
                } else {
                    mVarA.s(-1684864798);
                    bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                }
                mVarA.q();
                int i211110 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                int i211111 = i21 >> 6;
                mVar3 = mVarA;
                androidx.compose.ui.e eVar15 = eVar2;
                f(z7, function1, eVar15, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i211111) | i211110 | (458752 & i211111) | (i211111 & 3670016), 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                function6 = function4;
                function7 = function5;
                eVar3 = eVar15;
                z10 = z11;
                mVar4 = mVar5;
                j8 = j11;
                j9 = jQ;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                z10 = z8;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z8 = z6;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                function4 = function2;
                if (mVarA.P(function4)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            i13 = i7 & 32;
            if (i13 != 0) {
                if ((196608 & i6) == 0) {
                    function5 = function3;
                    if (mVarA.P(function5)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.changed(mVar)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i8 |= i16;
                }
                i17 = 12582912;
                if ((i6 & 12582912) == 0) {
                    if ((i7 & 128) == 0) {
                        i23 = i8;
                        i19 = i24;
                        if (mVarA.x(j6)) {
                        }
                        i18 = i23 | i25;
                    } else {
                        i23 = i8;
                        i19 = i24;
                    }
                    i18 = i23 | i25;
                } else {
                    i18 = i8;
                    i19 = i24;
                }
                if ((i6 & 100663296) == 0) {
                    int i211112 = i18;
                    if ((i7 & 256) == 0) {
                        i22 = 33554432;
                    } else {
                        i22 = 33554432;
                    }
                    i18 = i211112 | i22;
                }
                i20 = i18;
                if ((i20 & 38347923) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i20 & 1)) {
                    mVarA.Q();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1115 = value;
                            j10 = j1115;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j1115, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i15 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1116 = value;
                            j10 = j1116;
                            i21 = i20 & (-234881025);
                            jQ = androidx.compose.ui.graphics.i0.q(j1116, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jQ = j7;
                            i21 = i20;
                        }
                        z11 = z8;
                        j11 = j10;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        mVarA.s(-1684864799);
                    } else {
                        mVarA.s(-1684864798);
                        bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                    }
                    mVarA.q();
                    int i211113 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                    int i211114 = i21 >> 6;
                    mVar3 = mVarA;
                    androidx.compose.ui.e eVar16 = eVar2;
                    f(z7, function1, eVar16, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i211114) | i211113 | (458752 & i211114) | (i211114 & 3670016), 0);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    eVar3 = eVar16;
                    z10 = z11;
                    mVar4 = mVar5;
                    j8 = j11;
                    j9 = jQ;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    mVar4 = mVar;
                    eVar3 = eVar2;
                    z10 = z8;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.v8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function3;
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(mVar)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            i17 = 12582912;
            if ((i6 & 12582912) == 0) {
                if ((i7 & 128) == 0) {
                    i23 = i8;
                    i19 = i24;
                    if (mVarA.x(j6)) {
                    }
                    i18 = i23 | i25;
                } else {
                    i23 = i8;
                    i19 = i24;
                }
                i18 = i23 | i25;
            } else {
                i18 = i8;
                i19 = i24;
            }
            if ((i6 & 100663296) == 0) {
                int i211115 = i18;
                if ((i7 & 256) == 0) {
                    i22 = 33554432;
                } else {
                    i22 = 33554432;
                }
                i18 = i211115 | i22;
            }
            i20 = i18;
            if ((i20 & 38347923) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i20 & 1)) {
                mVarA.Q();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1117 = value;
                        j10 = j1117;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j1117, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1118 = value;
                        j10 = j1118;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j1118, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    mVarA.s(-1684864799);
                } else {
                    mVarA.s(-1684864798);
                    bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                }
                mVarA.q();
                int i211116 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                int i211117 = i21 >> 6;
                mVar3 = mVarA;
                androidx.compose.ui.e eVar17 = eVar2;
                f(z7, function1, eVar17, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i211117) | i211116 | (458752 & i211117) | (i211117 & 3670016), 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                function6 = function4;
                function7 = function5;
                eVar3 = eVar17;
                z10 = z11;
                mVar4 = mVar5;
                j8 = j11;
                j9 = jQ;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                z10 = z8;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function4 = function2;
        i13 = i7 & 32;
        if (i13 != 0) {
            if ((196608 & i6) == 0) {
                function5 = function3;
                if (mVarA.P(function5)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(mVar)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i8 |= i16;
            }
            i17 = 12582912;
            if ((i6 & 12582912) == 0) {
                if ((i7 & 128) == 0) {
                    i23 = i8;
                    i19 = i24;
                    if (mVarA.x(j6)) {
                    }
                    i18 = i23 | i25;
                } else {
                    i23 = i8;
                    i19 = i24;
                }
                i18 = i23 | i25;
            } else {
                i18 = i8;
                i19 = i24;
            }
            if ((i6 & 100663296) == 0) {
                int i211118 = i18;
                if ((i7 & 256) == 0) {
                    i22 = 33554432;
                } else {
                    i22 = 33554432;
                }
                i18 = i211118 | i22;
            }
            i20 = i18;
            if ((i20 & 38347923) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i20 & 1)) {
                mVarA.Q();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1119 = value;
                        j10 = j1119;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j1119, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i15 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j11110 = value;
                        j10 = j11110;
                        i21 = i20 & (-234881025);
                        jQ = androidx.compose.ui.graphics.i0.q(j11110, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jQ = j7;
                        i21 = i20;
                    }
                    z11 = z8;
                    j11 = j10;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    mVarA.s(-1684864799);
                } else {
                    mVarA.s(-1684864798);
                    bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
                }
                mVarA.q();
                int i211119 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
                int i2111110 = i21 >> 6;
                mVar3 = mVarA;
                androidx.compose.ui.e eVar18 = eVar2;
                f(z7, function1, eVar18, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i2111110) | i211119 | (458752 & i2111110) | (i2111110 & 3670016), 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                function6 = function4;
                function7 = function5;
                eVar3 = eVar18;
                z10 = z11;
                mVar4 = mVar5;
                j8 = j11;
                j9 = jQ;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                mVar4 = mVar;
                eVar3 = eVar2;
                z10 = z8;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.v8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function5 = function3;
        i15 = i7 & 64;
        if (i15 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.changed(mVar)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i8 |= i16;
        }
        i17 = 12582912;
        if ((i6 & 12582912) == 0) {
            if ((i7 & 128) == 0) {
                i23 = i8;
                i19 = i24;
                if (mVarA.x(j6)) {
                }
                i18 = i23 | i25;
            } else {
                i23 = i8;
                i19 = i24;
            }
            i18 = i23 | i25;
        } else {
            i18 = i8;
            i19 = i24;
        }
        if ((i6 & 100663296) == 0) {
            int i2111111 = i18;
            if ((i7 & 256) == 0) {
                i22 = 33554432;
            } else {
                i22 = 33554432;
            }
            i18 = i2111111 | i22;
        }
        i20 = i18;
        if ((i20 & 38347923) != 38347922) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (mVarA.e(z9, i20 & 1)) {
            mVarA.Q();
            bVarE = null;
            if ((i6 & 1) != 0) {
                if (i19 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    z8 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i15 != 0) {
                    mVar5 = null;
                } else {
                    mVar5 = mVar;
                }
                if ((i7 & 128) != 0) {
                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                    i20 &= -29360129;
                } else {
                    value = j6;
                }
                if ((i7 & 256) != 0) {
                    long j11111 = value;
                    j10 = j11111;
                    i21 = i20 & (-234881025);
                    jQ = androidx.compose.ui.graphics.i0.q(j11111, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    j10 = value;
                    jQ = j7;
                    i21 = i20;
                }
                z11 = z8;
                j11 = j10;
            } else {
                if (i19 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    z8 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i15 != 0) {
                    mVar5 = null;
                } else {
                    mVar5 = mVar;
                }
                if ((i7 & 128) != 0) {
                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                    i20 &= -29360129;
                } else {
                    value = j6;
                }
                if ((i7 & 256) != 0) {
                    long j11112 = value;
                    j10 = j11112;
                    i21 = i20 & (-234881025);
                    jQ = androidx.compose.ui.graphics.i0.q(j11112, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    j10 = value;
                    jQ = j7;
                    i21 = i20;
                }
                z11 = z8;
                j11 = j10;
            }
            mVarA.H();
            if (p008n1.w.P()) {
                p008n1.w.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
            }
            if (function4 == null) {
                mVarA.s(-1684864799);
            } else {
                mVarA.s(-1684864798);
                bVarE = v1.v.e(1101313667, true, new c(function4), mVarA, 54);
            }
            mVarA.q();
            int i2111112 = (i21 & 14) | i17 | (i21 & 112) | (i21 & 896) | (i21 & 7168);
            int i2111113 = i21 >> 6;
            mVar3 = mVarA;
            androidx.compose.ui.e eVar19 = eVar2;
            f(z7, function1, eVar19, z11, mVar5, j11, jQ, v1.v.e(-1088373601, true, new a(bVarE, function5), mVarA, 54), mVar3, (57344 & i2111113) | i2111112 | (458752 & i2111113) | (i2111113 & 3670016), 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            function6 = function4;
            function7 = function5;
            eVar3 = eVar19;
            z10 = z11;
            mVar4 = mVar5;
            j8 = j11;
            j9 = jQ;
        } else {
            mVar3 = mVarA;
            mVar3.n();
            mVar4 = mVar;
            eVar3 = eVar2;
            z10 = z8;
            function6 = function4;
            function7 = function5;
            j8 = j6;
            j9 = j7;
        }
        w3VarC = mVar3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.v8
                public final Object invoke(Object obj, Object obj2) {
                    return z8.l(z5, function0, eVar3, z10, function6, function7, mVar4, j8, j9, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0137  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:112:0x013f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0145  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:120:0x017d  */
    /* JADX WARN: Code duplicated, block: B:123:0x018e  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0105  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    public static final void f(final boolean z5, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, boolean z6, @Nullable f0.m mVar, long j6, long j7, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar2, final int i6, final int i7) {
        boolean z7;
        int i8;
        int i9;
        androidx.compose.ui.e eVar2;
        int i10;
        int i11;
        boolean z8;
        int i12;
        int i13;
        f0.m mVar3;
        int i14;
        long value;
        int i15;
        Function3<? super f0, ? super m, ? super Integer, Unit> function4;
        int i16;
        boolean z9;
        final androidx.compose.ui.e eVar3;
        final boolean z10;
        final f0.m mVar4;
        final long j8;
        final long j9;
        w3 w3VarC;
        long j10;
        int i17;
        long jQ;
        f0.m mVar5;
        int i18;
        m mVarA = mVar2.A(-1847932236);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z7 = z5;
        } else {
            z7 = z5;
            if ((i6 & 6) == 0) {
                i8 = (mVarA.t(z7) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i8 |= mVarA.P(function0) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        z8 = z6;
                        if (mVarA.t(z8)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            mVar3 = mVar;
                            if (mVarA.changed(mVar3)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((196608 & i6) == 0) {
                            if ((i7 & 32) == 0) {
                                value = j6;
                                int i19 = mVarA.x(value) ? 131072 : 65536;
                                i8 |= i19;
                            } else {
                                value = j6;
                            }
                            i8 |= i19;
                        } else {
                            value = j6;
                        }
                        if ((1572864 & i6) == 0) {
                            int i20 = i8;
                            if ((i7 & 64) == 0 || !mVarA.x(j7)) {
                                i18 = 524288;
                            } else {
                                i18 = 1048576;
                            }
                            i15 = i20 | i18;
                        } else {
                            i15 = i8;
                        }
                        if ((i7 & 128) != 0) {
                            if ((i6 & 12582912) == 0) {
                                function4 = function3;
                                if (mVarA.P(function4)) {
                                    i16 = 8388608;
                                } else {
                                    i16 = 4194304;
                                }
                                i15 |= i16;
                            }
                            if ((i15 & 4793491) != 4793490) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (mVarA.e(z9, i15 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0 || mVarA.p()) {
                                    if (i9 != 0) {
                                        eVar2 = androidx.compose.ui.e.INSTANCE;
                                    }
                                    if (i11 != 0) {
                                        z8 = true;
                                    }
                                    if (i13 != 0) {
                                        mVar3 = null;
                                    }
                                    if ((i7 & 32) != 0) {
                                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                        i15 &= -458753;
                                    }
                                    j10 = value;
                                    if ((i7 & 64) != 0) {
                                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                        i17 = i15 & (-3670017);
                                    } else {
                                        i17 = i15;
                                        jQ = j7;
                                    }
                                    mVar5 = mVar3;
                                } else {
                                    mVarA.n();
                                    if ((i7 & 32) != 0) {
                                        i15 &= -458753;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i15 &= -3670017;
                                    }
                                    z8 = z8;
                                    j10 = value;
                                    i17 = i15;
                                    eVar2 = eVar2;
                                    mVar5 = mVar3;
                                    jQ = j7;
                                }
                                mVarA.H();
                                if (p008n1.w.P()) {
                                    p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                                }
                                long j11 = j10;
                                int i21 = i17 >> 15;
                                i(j11, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j11, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i21 & 112) | (i21 & 14) | 3072);
                                if (p008n1.w.P()) {
                                    p008n1.w.X();
                                }
                                j8 = j11;
                                mVar4 = mVar5;
                                j9 = jQ;
                                eVar3 = eVar2;
                                z10 = z8;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                                z10 = z8;
                                mVar4 = mVar3;
                                j8 = value;
                                j9 = j7;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: c1.x8
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i15 |= 12582912;
                        function4 = function3;
                        if ((i15 & 4793491) != 4793490) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i15 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            } else {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j12 = j10;
                            int i22 = i17 >> 15;
                            i(j12, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j12, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i22 & 112) | (i22 & 14) | 3072);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            j8 = j12;
                            mVar4 = mVar5;
                            j9 = jQ;
                            eVar3 = eVar2;
                            z10 = z8;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z10 = z8;
                            mVar4 = mVar3;
                            j8 = value;
                            j9 = j7;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.x8
                                public final Object invoke(Object obj, Object obj2) {
                                    return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    mVar3 = mVar;
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (mVarA.x(value)) {
                            }
                            i8 |= i19;
                        } else {
                            value = j6;
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    if ((1572864 & i6) == 0) {
                        int i23 = i8;
                        if ((i7 & 64) == 0) {
                            i18 = 524288;
                        } else {
                            i18 = 524288;
                        }
                        i15 = i23 | i18;
                    } else {
                        i15 = i8;
                    }
                    if ((i7 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            function4 = function3;
                            if (mVarA.P(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i15 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            } else {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j13 = j10;
                            int i24 = i17 >> 15;
                            i(j13, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j13, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i24 & 112) | (i24 & 14) | 3072);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            j8 = j13;
                            mVar4 = mVar5;
                            j9 = jQ;
                            eVar3 = eVar2;
                            z10 = z8;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z10 = z8;
                            mVar4 = mVar3;
                            j8 = value;
                            j9 = j7;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.x8
                                public final Object invoke(Object obj, Object obj2) {
                                    return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j14 = j10;
                        int i25 = i17 >> 15;
                        i(j14, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j14, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i25 & 112) | (i25 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j14;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                z8 = z6;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (mVarA.x(value)) {
                            }
                            i8 |= i19;
                        } else {
                            value = j6;
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    if ((1572864 & i6) == 0) {
                        int i26 = i8;
                        if ((i7 & 64) == 0) {
                            i18 = 524288;
                        } else {
                            i18 = 524288;
                        }
                        i15 = i26 | i18;
                    } else {
                        i15 = i8;
                    }
                    if ((i7 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            function4 = function3;
                            if (mVarA.P(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i15 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            } else {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j15 = j10;
                            int i27 = i17 >> 15;
                            i(j15, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j15, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i27 & 112) | (i27 & 14) | 3072);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            j8 = j15;
                            mVar4 = mVar5;
                            j9 = jQ;
                            eVar3 = eVar2;
                            z10 = z8;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z10 = z8;
                            mVar4 = mVar3;
                            j8 = value;
                            j9 = j7;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.x8
                                public final Object invoke(Object obj, Object obj2) {
                                    return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j16 = j10;
                        int i28 = i17 >> 15;
                        i(j16, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j16, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i28 & 112) | (i28 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j16;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar3 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (mVarA.x(value)) {
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                if ((1572864 & i6) == 0) {
                    int i29 = i8;
                    if ((i7 & 64) == 0) {
                        i18 = 524288;
                    } else {
                        i18 = 524288;
                    }
                    i15 = i29 | i18;
                } else {
                    i15 = i8;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        function4 = function3;
                        if (mVarA.P(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j17 = j10;
                        int i210 = i17 >> 15;
                        i(j17, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j17, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i210 & 112) | (i210 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j17;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j18 = j10;
                    int i211 = i17 >> 15;
                    i(j18, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j18, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i211 & 112) | (i211 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j18;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            eVar2 = eVar;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z8 = z6;
                    if (mVarA.t(z8)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (mVarA.x(value)) {
                            }
                            i8 |= i19;
                        } else {
                            value = j6;
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    if ((1572864 & i6) == 0) {
                        int i212 = i8;
                        if ((i7 & 64) == 0) {
                            i18 = 524288;
                        } else {
                            i18 = 524288;
                        }
                        i15 = i212 | i18;
                    } else {
                        i15 = i8;
                    }
                    if ((i7 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            function4 = function3;
                            if (mVarA.P(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i15 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            } else {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j19 = j10;
                            int i213 = i17 >> 15;
                            i(j19, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j19, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i213 & 112) | (i213 & 14) | 3072);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            j8 = j19;
                            mVar4 = mVar5;
                            j9 = jQ;
                            eVar3 = eVar2;
                            z10 = z8;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z10 = z8;
                            mVar4 = mVar3;
                            j8 = value;
                            j9 = j7;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.x8
                                public final Object invoke(Object obj, Object obj2) {
                                    return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j110 = j10;
                        int i214 = i17 >> 15;
                        i(j110, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j110, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i214 & 112) | (i214 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j110;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar3 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (mVarA.x(value)) {
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                if ((1572864 & i6) == 0) {
                    int i215 = i8;
                    if ((i7 & 64) == 0) {
                        i18 = 524288;
                    } else {
                        i18 = 524288;
                    }
                    i15 = i215 | i18;
                } else {
                    i15 = i8;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        function4 = function3;
                        if (mVarA.P(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j111 = j10;
                        int i216 = i17 >> 15;
                        i(j111, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j111, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i216 & 112) | (i216 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j111;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j112 = j10;
                    int i217 = i17 >> 15;
                    i(j112, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j112, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i217 & 112) | (i217 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j112;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z8 = z6;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (mVarA.x(value)) {
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                if ((1572864 & i6) == 0) {
                    int i218 = i8;
                    if ((i7 & 64) == 0) {
                        i18 = 524288;
                    } else {
                        i18 = 524288;
                    }
                    i15 = i218 | i18;
                } else {
                    i15 = i8;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        function4 = function3;
                        if (mVarA.P(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j113 = j10;
                        int i219 = i17 >> 15;
                        i(j113, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j113, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i219 & 112) | (i219 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j113;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j114 = j10;
                    int i2110 = i17 >> 15;
                    i(j114, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j114, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i2110 & 112) | (i2110 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j114;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (mVarA.x(value)) {
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                i8 |= i19;
            } else {
                value = j6;
            }
            if ((1572864 & i6) == 0) {
                int i2111 = i8;
                if ((i7 & 64) == 0) {
                    i18 = 524288;
                } else {
                    i18 = 524288;
                }
                i15 = i2111 | i18;
            } else {
                i15 = i8;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    function4 = function3;
                    if (mVarA.P(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j115 = j10;
                    int i2112 = i17 >> 15;
                    i(j115, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j115, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i2112 & 112) | (i2112 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j115;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i15 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j116 = j10;
                int i2113 = i17 >> 15;
                i(j116, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j116, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i2113 & 112) | (i2113 & 14) | 3072);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                j8 = j116;
                mVar4 = mVar5;
                j9 = jQ;
                eVar3 = eVar2;
                z10 = z8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z10 = z8;
                mVar4 = mVar3;
                j8 = value;
                j9 = j7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.x8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                if (mVarA.changed(eVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z8 = z6;
                    if (mVarA.t(z8)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (mVarA.x(value)) {
                            }
                            i8 |= i19;
                        } else {
                            value = j6;
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    if ((1572864 & i6) == 0) {
                        int i2114 = i8;
                        if ((i7 & 64) == 0) {
                            i18 = 524288;
                        } else {
                            i18 = 524288;
                        }
                        i15 = i2114 | i18;
                    } else {
                        i15 = i8;
                    }
                    if ((i7 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            function4 = function3;
                            if (mVarA.P(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i15 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            } else {
                                if (i9 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z8 = true;
                                }
                                if (i13 != 0) {
                                    mVar3 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jQ = j7;
                                }
                                mVar5 = mVar3;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j117 = j10;
                            int i2115 = i17 >> 15;
                            i(j117, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j117, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i2115 & 112) | (i2115 & 14) | 3072);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            j8 = j117;
                            mVar4 = mVar5;
                            j9 = jQ;
                            eVar3 = eVar2;
                            z10 = z8;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                            z10 = z8;
                            mVar4 = mVar3;
                            j8 = value;
                            j9 = j7;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: c1.x8
                                public final Object invoke(Object obj, Object obj2) {
                                    return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j118 = j10;
                        int i2116 = i17 >> 15;
                        i(j118, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j118, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i2116 & 112) | (i2116 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j118;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar3 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (mVarA.x(value)) {
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                if ((1572864 & i6) == 0) {
                    int i2117 = i8;
                    if ((i7 & 64) == 0) {
                        i18 = 524288;
                    } else {
                        i18 = 524288;
                    }
                    i15 = i2117 | i18;
                } else {
                    i15 = i8;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        function4 = function3;
                        if (mVarA.P(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j119 = j10;
                        int i2118 = i17 >> 15;
                        i(j119, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j119, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i2118 & 112) | (i2118 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j119;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1110 = j10;
                    int i2119 = i17 >> 15;
                    i(j1110, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1110, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i2119 & 112) | (i2119 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j1110;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z8 = z6;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (mVarA.x(value)) {
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                if ((1572864 & i6) == 0) {
                    int i21110 = i8;
                    if ((i7 & 64) == 0) {
                        i18 = 524288;
                    } else {
                        i18 = 524288;
                    }
                    i15 = i21110 | i18;
                } else {
                    i15 = i8;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        function4 = function3;
                        if (mVarA.P(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j1111 = j10;
                        int i21111 = i17 >> 15;
                        i(j1111, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1111, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i21111 & 112) | (i21111 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j1111;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1112 = j10;
                    int i21112 = i17 >> 15;
                    i(j1112, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1112, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i21112 & 112) | (i21112 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j1112;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (mVarA.x(value)) {
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                i8 |= i19;
            } else {
                value = j6;
            }
            if ((1572864 & i6) == 0) {
                int i21113 = i8;
                if ((i7 & 64) == 0) {
                    i18 = 524288;
                } else {
                    i18 = 524288;
                }
                i15 = i21113 | i18;
            } else {
                i15 = i8;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    function4 = function3;
                    if (mVarA.P(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1113 = j10;
                    int i21114 = i17 >> 15;
                    i(j1113, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1113, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i21114 & 112) | (i21114 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j1113;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i15 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j1114 = j10;
                int i21115 = i17 >> 15;
                i(j1114, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1114, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i21115 & 112) | (i21115 & 14) | 3072);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                j8 = j1114;
                mVar4 = mVar5;
                j9 = jQ;
                eVar3 = eVar2;
                z10 = z8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z10 = z8;
                mVar4 = mVar3;
                j8 = value;
                j9 = j7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.x8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                z8 = z6;
                if (mVarA.t(z8)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (mVarA.x(value)) {
                        }
                        i8 |= i19;
                    } else {
                        value = j6;
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                if ((1572864 & i6) == 0) {
                    int i21116 = i8;
                    if ((i7 & 64) == 0) {
                        i18 = 524288;
                    } else {
                        i18 = 524288;
                    }
                    i15 = i21116 | i18;
                } else {
                    i15 = i8;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        function4 = function3;
                        if (mVarA.P(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i15 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        } else {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                z8 = true;
                            }
                            if (i13 != 0) {
                                mVar3 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jQ = j7;
                            }
                            mVar5 = mVar3;
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j1115 = j10;
                        int i21117 = i17 >> 15;
                        i(j1115, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1115, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i21117 & 112) | (i21117 & 14) | 3072);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        j8 = j1115;
                        mVar4 = mVar5;
                        j9 = jQ;
                        eVar3 = eVar2;
                        z10 = z8;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z10 = z8;
                        mVar4 = mVar3;
                        j8 = value;
                        j9 = j7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.x8
                            public final Object invoke(Object obj, Object obj2) {
                                return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1116 = j10;
                    int i21118 = i17 >> 15;
                    i(j1116, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1116, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i21118 & 112) | (i21118 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j1116;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (mVarA.x(value)) {
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                i8 |= i19;
            } else {
                value = j6;
            }
            if ((1572864 & i6) == 0) {
                int i21119 = i8;
                if ((i7 & 64) == 0) {
                    i18 = 524288;
                } else {
                    i18 = 524288;
                }
                i15 = i21119 | i18;
            } else {
                i15 = i8;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    function4 = function3;
                    if (mVarA.P(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1117 = j10;
                    int i211110 = i17 >> 15;
                    i(j1117, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1117, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i211110 & 112) | (i211110 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j1117;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i15 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j1118 = j10;
                int i211111 = i17 >> 15;
                i(j1118, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1118, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i211111 & 112) | (i211111 & 14) | 3072);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                j8 = j1118;
                mVar4 = mVar5;
                j9 = jQ;
                eVar3 = eVar2;
                z10 = z8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z10 = z8;
                mVar4 = mVar3;
                j8 = value;
                j9 = j7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.x8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z8 = z6;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (mVarA.x(value)) {
                    }
                    i8 |= i19;
                } else {
                    value = j6;
                }
                i8 |= i19;
            } else {
                value = j6;
            }
            if ((1572864 & i6) == 0) {
                int i211112 = i8;
                if ((i7 & 64) == 0) {
                    i18 = 524288;
                } else {
                    i18 = 524288;
                }
                i15 = i211112 | i18;
            } else {
                i15 = i8;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    function4 = function3;
                    if (mVarA.P(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i15 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            z8 = true;
                        }
                        if (i13 != 0) {
                            mVar3 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jQ = j7;
                        }
                        mVar5 = mVar3;
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1119 = j10;
                    int i211113 = i17 >> 15;
                    i(j1119, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j1119, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i211113 & 112) | (i211113 & 14) | 3072);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    j8 = j1119;
                    mVar4 = mVar5;
                    j9 = jQ;
                    eVar3 = eVar2;
                    z10 = z8;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z10 = z8;
                    mVar4 = mVar3;
                    j8 = value;
                    j9 = j7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.x8
                        public final Object invoke(Object obj, Object obj2) {
                            return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i15 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j11110 = j10;
                int i211114 = i17 >> 15;
                i(j11110, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j11110, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i211114 & 112) | (i211114 & 14) | 3072);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                j8 = j11110;
                mVar4 = mVar5;
                j9 = jQ;
                eVar3 = eVar2;
                z10 = z8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z10 = z8;
                mVar4 = mVar3;
                j8 = value;
                j9 = j7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.x8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar3 = mVar;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                value = j6;
                if (mVarA.x(value)) {
                }
                i8 |= i19;
            } else {
                value = j6;
            }
            i8 |= i19;
        } else {
            value = j6;
        }
        if ((1572864 & i6) == 0) {
            int i211115 = i8;
            if ((i7 & 64) == 0) {
                i18 = 524288;
            } else {
                i18 = 524288;
            }
            i15 = i211115 | i18;
        } else {
            i15 = i8;
        }
        if ((i7 & 128) != 0) {
            if ((i6 & 12582912) == 0) {
                function4 = function3;
                if (mVarA.P(function4)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i15 |= i16;
            }
            if ((i15 & 4793491) != 4793490) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i15 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        z8 = true;
                    }
                    if (i13 != 0) {
                        mVar3 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jQ = j7;
                    }
                    mVar5 = mVar3;
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j11111 = j10;
                int i211116 = i17 >> 15;
                i(j11111, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j11111, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i211116 & 112) | (i211116 & 14) | 3072);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                j8 = j11111;
                mVar4 = mVar5;
                j9 = jQ;
                eVar3 = eVar2;
                z10 = z8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z10 = z8;
                mVar4 = mVar3;
                j8 = value;
                j9 = j7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.x8
                    public final Object invoke(Object obj, Object obj2) {
                        return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 12582912;
        function4 = function3;
        if ((i15 & 4793491) != 4793490) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (mVarA.e(z9, i15 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    z8 = true;
                }
                if (i13 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 32) != 0) {
                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                    i15 &= -458753;
                }
                j10 = value;
                if ((i7 & 64) != 0) {
                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i17 = i15 & (-3670017);
                } else {
                    i17 = i15;
                    jQ = j7;
                }
                mVar5 = mVar3;
            } else {
                if (i9 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    z8 = true;
                }
                if (i13 != 0) {
                    mVar3 = null;
                }
                if ((i7 & 32) != 0) {
                    value = ((androidx.compose.ui.graphics.i0) mVarA.l(v0.a())).getValue();
                    i15 &= -458753;
                }
                j10 = value;
                if ((i7 & 64) != 0) {
                    jQ = androidx.compose.ui.graphics.i0.q(j10, s0.f9796a.d(mVarA, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i17 = i15 & (-3670017);
                } else {
                    i17 = i15;
                    jQ = j7;
                }
                mVar5 = mVar3;
            }
            mVarA.H();
            if (p008n1.w.P()) {
                p008n1.w.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
            }
            long j11112 = j10;
            int i211117 = i17 >> 15;
            i(j11112, jQ, z5, v1.v.e(-652402312, true, new b(eVar2, z7, mVar5, g6.h(true, 0.0f, j11112, 2, null), z8, function0, function4), mVarA, 54), mVarA, ((i17 << 6) & 896) | (i211117 & 112) | (i211117 & 14) | 3072);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            j8 = j11112;
            mVar4 = mVar5;
            j9 = jQ;
            eVar3 = eVar2;
            z10 = z8;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            z10 = z8;
            mVar4 = mVar3;
            j8 = value;
            j9 = j7;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.x8
                public final Object invoke(Object obj, Object obj2) {
                    return z8.m(z5, function0, eVar3, z10, mVar4, j8, j9, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final Function2<? super m, ? super Integer, Unit> function2, final Function2<? super m, ? super Integer, Unit> function3, m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(1466813041);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function3) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(1466813041, i7, -1, "androidx.compose.material.TabBaselineLayout (Tab.kt:297)");
            }
            int i8 = i7 & 14;
            boolean z5 = (i8 == 4) | ((i7 & 112) == 32);
            Object objN = mVarA.N();
            if (z5 || objN == m.INSTANCE.a()) {
                objN = new d(function2, function3);
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, companion);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            if (function2 != null) {
                mVarA.s(-1044948645);
                androidx.compose.ui.e eVarP = p2.p(i.b(companion, "text"), f10222c, 0.0f, 2, null);
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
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
                m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarI, companion2.e());
                z4.b(mVarA3, i0VarF2, companion2.g());
                Function2<g, Integer, Unit> function2B2 = companion2.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                    mVarA3.G(Integer.valueOf(iA2));
                    mVarA3.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA3, eVarE2, companion2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVarA, Integer.valueOf(i8));
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(-1044843896);
                mVarA.q();
            }
            if (function3 != null) {
                mVarA.s(-1044815097);
                androidx.compose.ui.e eVarB = i.b(companion, "icon");
                d0 d0VarI2 = q.i(b2.e.INSTANCE.o(), false);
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
                m mVarA4 = z4.a(mVarA);
                z4.b(mVarA4, d0VarI2, companion2.e());
                z4.b(mVarA4, i0VarF3, companion2.g());
                Function2<g, Integer, Unit> function2B3 = companion2.b();
                if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                    mVarA4.G(Integer.valueOf(iA3));
                    mVarA4.c(Integer.valueOf(iA3), function2B3);
                }
                z4.b(mVarA4, eVarE3, companion2.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA, Integer.valueOf((i7 >> 3) & 14));
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(-1044752632);
                mVarA.q();
            }
            mVarA.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.w8
                public final Object invoke(Object obj, Object obj2) {
                    return z8.h(function2, function3, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Function2 function3, int i6, m mVar, int i7) {
        g(function2, function3, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void i(final long j6, final long j7, boolean z5, final Function2<? super m, ? super Integer, Unit> function2, m mVar, final int i6) {
        int i7;
        final boolean z6;
        m mVarA = mVar.A(-1841653376);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.x(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.x(j7) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            z6 = z5;
            i7 |= mVarA.t(z6) ? 256 : 128;
        } else {
            z6 = z5;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i7 & 1171) != 1170, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1841653376, i7, -1, "androidx.compose.material.TabTransition (Tab.kt:266)");
            }
            int i8 = i7 >> 6;
            i2 i2VarZ = t2.z(Boolean.valueOf(z6), null, mVarA, i8 & 14, 2);
            e eVar = e.f10239a;
            boolean zBooleanValue = ((Boolean) i2VarZ.w()).booleanValue();
            mVarA.s(90393475);
            if (p008n1.w.P()) {
                p008n1.w.Y(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            }
            long j8 = zBooleanValue ? j6 : j7;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            i2.c cVarV = androidx.compose.ui.graphics.i0.v(j8);
            boolean zChanged = mVarA.changed(cVarV);
            Object objN = mVarA.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = (w2) p010z.Function1.a(androidx.compose.ui.graphics.i0.INSTANCE).invoke(cVarV);
                mVarA.G(objN);
            }
            w2 w2Var = (w2) objN;
            boolean zBooleanValue2 = ((Boolean) i2VarZ.p()).booleanValue();
            mVarA.s(90393475);
            if (p008n1.w.P()) {
                p008n1.w.Y(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            }
            long j9 = zBooleanValue2 ? j6 : j7;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            androidx.compose.ui.graphics.i0 i0VarM = androidx.compose.ui.graphics.i0.m(j9);
            boolean zBooleanValue3 = ((Boolean) i2VarZ.w()).booleanValue();
            mVarA.s(90393475);
            if (p008n1.w.P()) {
                p008n1.w.Y(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            }
            long j10 = zBooleanValue3 ? j6 : j7;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVarA.q();
            v4 v4VarT = t2.t(i2VarZ, i0VarM, androidx.compose.ui.graphics.i0.m(j10), (h0) eVar.invoke(i2VarZ.u(), mVarA, 0), w2Var, "ColorAnimation", mVarA, 0);
            p008n1.h0.d(new x2[]{v0.a().d(androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.i0.q(j(v4VarT), 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), u0.c().d(Float.valueOf(androidx.compose.ui.graphics.i0.t(j(v4VarT))))}, function2, mVarA, x2.f19849i | (i8 & 112));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.y8
                public final Object invoke(Object obj, Object obj2) {
                    return z8.k(j6, j7, z6, function2, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long j(v4<androidx.compose.ui.graphics.i0> v4Var) {
        return v4Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(long j6, long j7, boolean z5, Function2 function2, int i6, m mVar, int i7) {
        i(j6, j7, z5, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z5, Function0 function0, androidx.compose.ui.e eVar, boolean z6, Function2 function2, Function2 function3, f0.m mVar, long j6, long j7, int i6, int i7, m mVar2, int i8) {
        e(z5, function0, eVar, z6, function2, function3, mVar, j6, j7, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z5, Function0 function0, androidx.compose.ui.e eVar, boolean z6, f0.m mVar, long j6, long j7, Function3 function3, int i6, int i7, m mVar2, int i8) {
        f(z5, function0, eVar, z6, mVar, j6, j7, function3, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(v.a aVar, x3.d dVar, v vVar, v vVar2, int i6, int i7, int i8, int i9) {
        int iR1 = dVar.r1(i8 == i9 ? f10223d : f10224e) + dVar.r1(e9.f8930a.g());
        int height = (vVar2.getHeight() + dVar.Y1(f10225f)) - i8;
        int i10 = (i7 - i9) - iR1;
        v.a.Q(aVar, vVar, (i6 - vVar.getWidth()) / 2, i10, 0.0f, 4, null);
        v.a.Q(aVar, vVar2, (i6 - vVar2.getWidth()) / 2, i10 - height, 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(v.a aVar, v vVar, int i6) {
        v.a.Q(aVar, vVar, 0, (i6 - vVar.getHeight()) / 2, 0.0f, 4, null);
    }
}
