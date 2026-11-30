package p005g1;

import androidx.compose.foundation.k1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.v;
import com.baidu.location.LocationConst;
import e0.m;
import g3.TextStyle;
import j1.a0;
import j1.h0;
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
import p004d3.j;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.n3;
import p008k1.q3;
import u2.d0;
import u3.h;
import u3.w;
import z.h2;
import z.s2;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a}\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ar\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001b\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\"\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001aK\u0010+\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010,\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u001a\u00106\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00105\"\u0014\u00108\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010/\"\u0014\u00109\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/\"\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010;\"\u0014\u0010=\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/¨\u0006?²\u0006\f\u0010>\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "text", "icon", "Landroidx/compose/ui/graphics/i0;", "selectedContentColor", "unselectedContentColor", "Le0/m;", "interactionSource", "f", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLe0/m;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "Lkotlin/ExtensionFunctionType;", "content", "e", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZJJLe0/m;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "activeColor", "inactiveColor", "i", "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/layout/v$a;", "Landroidx/compose/ui/layout/v;", "textOrIconPlaceable", "", "tabHeight", "v", "(Landroidx/compose/ui/layout/v$a;Landroidx/compose/ui/layout/v;I)V", "Lu3/d;", "density", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "u", "(Landroidx/compose/ui/layout/v$a;Lu3/d;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;IIII)V", "Lu3/h;", "a", "F", "SmallTabHeight", "b", "LargeTabHeight", "c", "t", "()F", "HorizontalTextPadding", "d", "SingleLineTextBaselineWithIcon", "DoubleLineTextBaselineWithIcon", "Lu3/v;", "J", "IconDistanceFromBaseline", "TextDistanceFromLeadingIcon", "color", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,439:1\n75#2:440\n75#2:441\n75#2:442\n67#3:443\n65#3,5:444\n71#3:455\n1247#4,6:449\n1282#4,6:463\n1832#5,7:456\n79#6:469\n77#6,8:470\n86#6,3:487\n89#6,2:496\n79#6,6:509\n86#6,3:524\n89#6,2:533\n93#6:538\n79#6,6:550\n86#6,3:565\n89#6,2:574\n93#6:579\n93#6:583\n347#7,9:478\n356#7:498\n347#7,9:515\n356#7,3:535\n347#7,9:556\n356#7,3:576\n357#7,2:581\n4206#8,6:490\n4206#8,6:527\n4206#8,6:568\n70#9:499\n67#9,9:500\n77#9:539\n70#9:540\n67#9,9:541\n77#9:580\n85#10:584\n113#11:585\n113#11:586\n113#11:587\n113#11:588\n113#11:589\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n*L\n98#1:440\n162#1:441\n234#1:442\n279#1:443\n279#1:444,5\n279#1:455\n279#1:449,6\n309#1:463,6\n279#1:456,7\n302#1:469\n302#1:470,8\n302#1:487,3\n302#1:496,2\n304#1:509,6\n304#1:524,3\n304#1:533,2\n304#1:538\n307#1:550,6\n307#1:565,3\n307#1:574,2\n307#1:579\n302#1:583\n302#1:478,9\n302#1:498\n304#1:515,9\n304#1:535,3\n307#1:556,9\n307#1:576,3\n302#1:581,2\n302#1:490,6\n304#1:527,6\n307#1:568,6\n304#1:499\n304#1:500,9\n304#1:539\n307#1:540\n307#1:541,9\n307#1:580\n279#1:584\n421#1:585\n424#1:586\n428#1:587\n432#1:588\n438#1:589\n*E\n"})
public final class ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f15024a = h0.f17788a.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15025b = h.h(72);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f15026c = h.h(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f15027d = h.h(14);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f15028e = h.h(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f15029f = w.f(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f15030g = h.h(8);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<e0, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f15031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f15032b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
            this.f15031a = function2;
            this.f15032b = function3;
        }

        public final void a(e0 e0Var, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-906085472, i6, -1, "androidx.compose.material3.Tab.<anonymous> (Tab.kt:120)");
            }
            ud.g(this.f15031a, this.f15032b, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e0) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$Tab$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,439:1\n87#2,6:440\n94#2:476\n79#3,6:446\n86#3,3:461\n89#3,2:470\n93#3:475\n347#4,9:452\n356#4,3:472\n4206#5,6:464\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$Tab$3\n*L\n245#1:440,6\n245#1:476\n245#1:446,6\n245#1:461,3\n245#1:470,2\n245#1:475\n245#1:452,9\n245#1:472,3\n245#1:464,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f15033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f15035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k1 f15036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f15037e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f15038f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f15039g;

        /* JADX WARN: Multi-variable type inference failed */
        b(Modifier modifier, boolean z6, m mVar, k1 k1Var, boolean z7, Function0<Unit> function0, Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f15033a = modifier;
            this.f15034b = z6;
            this.f15035c = mVar;
            this.f15036d = k1Var;
            this.f15037e = z7;
            this.f15038f = function0;
            this.f15039g = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1128552423, i6, -1, "androidx.compose.material3.Tab.<anonymous> (Tab.kt:244)");
            }
            Modifier modifierH = g3.h(androidx.compose.foundation.selection.a.a(this.f15033a, this.f15034b, this.f15035c, this.f15036d, this.f15037e, j.j(j.INSTANCE.h()), this.f15038f), 0.0f, 1, null);
            y1.e.b bVarG = y1.e.INSTANCE.g();
            i.f fVarE = i.f3440a.e();
            Function3<e0, Composer, Integer, Unit> function3 = this.f15039g;
            d0 d0VarA = b0.a(fVarE, bVarG, composer, 54);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierH);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            function3.invoke(f0.f3379a, composer, 6);
            composer.l();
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
        final /* synthetic */ Function2<Composer, Integer, Unit> f15040a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f15040a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1745256900, i6, -1, "androidx.compose.material3.Tab.<anonymous>.<anonymous> (Tab.kt:104)");
            }
            af.e(TextStyle.c(zh.e(h0.f17788a.f(), composer, 6), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, r3.j.INSTANCE.a(), 0, 0L, null, null, null, 0, 0, null, 16744447, null), this.f15040a, composer, 0);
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
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$TabBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,439:1\n563#2,2:440\n34#2,6:442\n565#2:448\n563#2,2:450\n34#2,6:452\n565#2:458\n1#3:449\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt$TabBaselineLayout$2$1\n*L\n313#1:440,2\n313#1:442,6\n313#1:448\n323#1:450,2\n323#1:452,6\n323#1:458\n*E\n"})
    static final class d implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f15041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f15042b;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
            this.f15041a = function2;
            this.f15042b = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v vVar, v vVar2, androidx.compose.ui.layout.m mVar, int i6, int i7, Integer num, Integer num2, v.a aVar) {
            if (vVar != null && vVar2 != null) {
                Intrinsics.checkNotNull(num);
                int iIntValue = num.intValue();
                Intrinsics.checkNotNull(num2);
                ud.u(aVar, mVar, vVar, vVar2, i6, i7, iIntValue, num2.intValue());
            } else if (vVar != null) {
                ud.v(aVar, vVar, i7);
            } else if (vVar2 != null) {
                ud.v(aVar, vVar2, i7);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // u2.d0
        public final u2.e0 e(final androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) throws KotlinNothingValueException {
            v vVarN0;
            v vVarN1;
            if (this.f15041a != null) {
                int size = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        w3.b.f("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                    u2.c0 c0Var = list.get(i6);
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var), "text")) {
                        vVarN0 = c0Var.n0(u3.b.d(j6, 0, 0, 0, 0, 11, null));
                        break;
                    }
                    i6++;
                }
            } else {
                vVarN0 = null;
            }
            if (this.f15042b != null) {
                int size2 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        w3.b.f("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                    u2.c0 c0Var2 = list.get(i7);
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var2), "icon")) {
                        vVarN1 = c0Var2.n0(j6);
                        break;
                    }
                    i7++;
                }
            } else {
                vVarN1 = null;
            }
            final int iMax = Math.max(vVarN0 != null ? vVarN0.getWidth() : 0, vVarN1 != null ? vVarN1.getWidth() : 0);
            final int iMax2 = Math.max(mVar.o1((vVarN0 == null || vVarN1 == null) ? ud.f15024a : ud.f15025b), (vVarN1 != null ? vVarN1.getHeight() : 0) + (vVarN0 != null ? vVarN0.getHeight() : 0) + mVar.Z1(ud.f15029f));
            final Integer numValueOf = vVarN0 != null ? Integer.valueOf(vVarN0.o0(u2.b.a())) : null;
            final Integer numValueOf2 = vVarN0 != null ? Integer.valueOf(vVarN0.o0(u2.b.b())) : null;
            final v vVar = vVarN0;
            final v vVar2 = vVarN1;
            return androidx.compose.ui.layout.m.q1(mVar, iMax, iMax2, null, new Function1() { // from class: g1.vd
                public final Object invoke(Object obj) {
                    return ud.d.d(vVar, vVar2, mVar, iMax, iMax2, numValueOf, numValueOf2, (v.a) obj);
                }
            }, 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function3<h2.b<Boolean>, Composer, Integer, z.h0<i0>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f15043a = new e();

        e() {
        }

        public final z.h0<i0> a(h2.b<Boolean> bVar, Composer composer, int i6) {
            z.h0<i0> h0VarB;
            composer.v(1058649156);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1058649156, i6, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:280)");
            }
            if (bVar.b(Boolean.FALSE, Boolean.TRUE)) {
                composer.v(272207019);
                h0VarB = n9.b(a0.DefaultEffects, composer, 6);
                composer.t();
            } else {
                composer.v(272326989);
                h0VarB = n9.b(a0.FastEffects, composer, 6);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return h0VarB;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0129 A[PHI: r0 r4 r8 r9 r13
  0x0129: PHI (r0v28 int) = (r0v16 int), (r0v32 int), (r0v33 int) binds: [B:120:0x015b, B:105:0x0126, B:106:0x0128] A[DONT_GENERATE, DONT_INLINE]
  0x0129: PHI (r4v8 androidx.compose.ui.Modifier) = (r4v5 androidx.compose.ui.Modifier), (r4v2 androidx.compose.ui.Modifier), (r4v2 androidx.compose.ui.Modifier) binds: [B:120:0x015b, B:105:0x0126, B:106:0x0128] A[DONT_GENERATE, DONT_INLINE]
  0x0129: PHI (r8v9 boolean) = (r8v3 boolean), (r8v2 boolean), (r8v2 boolean) binds: [B:120:0x015b, B:105:0x0126, B:106:0x0128] A[DONT_GENERATE, DONT_INLINE]
  0x0129: PHI (r9v13 long) = (r9v9 long), (r9v6 long), (r9v6 long) binds: [B:120:0x015b, B:105:0x0126, B:106:0x0128] A[DONT_GENERATE, DONT_INLINE]
  0x0129: PHI (r13v9 long) = (r13v5 long), (r13v3 long), (r13v3 long) binds: [B:120:0x015b, B:105:0x0126, B:106:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:109:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0138  */
    /* JADX WARN: Code duplicated, block: B:112:0x013d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0142  */
    /* JADX WARN: Code duplicated, block: B:116:0x0153  */
    /* JADX WARN: Code duplicated, block: B:119:0x0159  */
    /* JADX WARN: Code duplicated, block: B:121:0x015d  */
    /* JADX WARN: Code duplicated, block: B:124:0x016f  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    public static final void e(final boolean z6, final Function0<Unit> function0, Modifier modifier, boolean z7, long j6, long j7, m mVar, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        boolean z8;
        int i8;
        int i9;
        Modifier modifier2;
        int i10;
        int i11;
        boolean z9;
        int i12;
        long value;
        long j8;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        final Modifier modifier3;
        final boolean z11;
        final long j9;
        final long j10;
        final m mVar2;
        d3 d3VarF;
        int i17;
        Modifier modifier4;
        long j11;
        m mVar3;
        Composer composerD = composer.D(-1573136853);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z8 = z6;
        } else {
            z8 = z6;
            if ((i6 & 6) == 0) {
                i8 = (composerD.w(z8) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i8 |= composerD.R(function0) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        z9 = z7;
                        if (composerD.w(z9)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            value = j6;
                            int i18 = composerD.A(value) ? 16384 : 8192;
                            i8 |= i18;
                        } else {
                            value = j6;
                        }
                        i8 |= i18;
                    } else {
                        value = j6;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            j8 = j7;
                            int i19 = composerD.A(j8) ? 131072 : 65536;
                            i8 |= i19;
                        } else {
                            j8 = j7;
                        }
                        i8 |= i19;
                    } else {
                        j8 = j7;
                    }
                    i13 = i7 & 64;
                    if (i13 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.changed(mVar)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.R(function3)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i8 |= i15;
                        }
                        i16 = i8;
                        if ((i8 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i16 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if ((i7 & 16) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i17 = i16 & (-57345);
                                } else {
                                    i17 = i16;
                                }
                                if ((i7 & 32) != 0) {
                                    i17 &= -458753;
                                    j8 = value;
                                }
                                if (i13 != 0) {
                                    modifier4 = modifier2;
                                    j11 = j8;
                                    mVar3 = null;
                                }
                                boolean z12 = z9;
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                                }
                                int i20 = i17 >> 12;
                                i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z12, function0, function3), composerD, 54), composerD, (i20 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i20 & 14) | 3072 | ((i17 << 6) & 896));
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                j9 = value;
                                mVar2 = mVar3;
                                j10 = j11;
                                modifier3 = modifier4;
                                z11 = z12;
                            } else {
                                composerD.r();
                                i17 = (i7 & 16) != 0 ? i16 & (-57345) : i16;
                                if ((i7 & 32) != 0) {
                                    i17 &= -458753;
                                }
                            }
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                            boolean z13 = z9;
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                            }
                            int i21 = i17 >> 12;
                            i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z13, function0, function3), composerD, 54), composerD, (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 14) | 3072 | ((i17 << 6) & 896));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            j9 = value;
                            mVar2 = mVar3;
                            j10 = j11;
                            modifier3 = modifier4;
                            z11 = z13;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z11 = z9;
                            j9 = value;
                            j10 = j8;
                            mVar2 = mVar;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.rd
                                public final Object invoke(Object obj, Object obj2) {
                                    return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    i16 = i8;
                    if ((i8 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i16 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        }
                        boolean z14 = z9;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                        }
                        int i22 = i17 >> 12;
                        i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z14, function0, function3), composerD, 54), composerD, (i22 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i22 & 14) | 3072 | ((i17 << 6) & 896));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j9 = value;
                        mVar2 = mVar3;
                        j10 = j11;
                        modifier3 = modifier4;
                        z11 = z14;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        j9 = value;
                        j10 = j8;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.rd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                z9 = z7;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
                        }
                        i8 |= i18;
                    } else {
                        value = j6;
                    }
                    i8 |= i18;
                } else {
                    value = j6;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j8 = j7;
                        if (composerD.A(j8)) {
                        }
                        i8 |= i19;
                    } else {
                        j8 = j7;
                    }
                    i8 |= i19;
                } else {
                    j8 = j7;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(mVar)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function3)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i8 |= i15;
                    }
                    i16 = i8;
                    if ((i8 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i16 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        }
                        boolean z15 = z9;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                        }
                        int i23 = i17 >> 12;
                        i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z15, function0, function3), composerD, 54), composerD, (i23 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i23 & 14) | 3072 | ((i17 << 6) & 896));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j9 = value;
                        mVar2 = mVar3;
                        j10 = j11;
                        modifier3 = modifier4;
                        z11 = z15;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        j9 = value;
                        j10 = j8;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.rd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i16 = i8;
                if ((i8 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i16 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    }
                    boolean z16 = z9;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                    }
                    int i24 = i17 >> 12;
                    i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z16, function0, function3), composerD, 54), composerD, (i24 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i24 & 14) | 3072 | ((i17 << 6) & 896));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j9 = value;
                    mVar2 = mVar3;
                    j10 = j11;
                    modifier3 = modifier4;
                    z11 = z16;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    j9 = value;
                    j10 = j8;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            modifier2 = modifier;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z9 = z7;
                    if (composerD.w(z9)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
                        }
                        i8 |= i18;
                    } else {
                        value = j6;
                    }
                    i8 |= i18;
                } else {
                    value = j6;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j8 = j7;
                        if (composerD.A(j8)) {
                        }
                        i8 |= i19;
                    } else {
                        j8 = j7;
                    }
                    i8 |= i19;
                } else {
                    j8 = j7;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(mVar)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function3)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i8 |= i15;
                    }
                    i16 = i8;
                    if ((i8 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i16 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        }
                        boolean z17 = z9;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                        }
                        int i25 = i17 >> 12;
                        i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z17, function0, function3), composerD, 54), composerD, (i25 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i25 & 14) | 3072 | ((i17 << 6) & 896));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j9 = value;
                        mVar2 = mVar3;
                        j10 = j11;
                        modifier3 = modifier4;
                        z11 = z17;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        j9 = value;
                        j10 = j8;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.rd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i16 = i8;
                if ((i8 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i16 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    }
                    boolean z18 = z9;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                    }
                    int i26 = i17 >> 12;
                    i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z18, function0, function3), composerD, 54), composerD, (i26 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i26 & 14) | 3072 | ((i17 << 6) & 896));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j9 = value;
                    mVar2 = mVar3;
                    j10 = j11;
                    modifier3 = modifier4;
                    z11 = z18;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    j9 = value;
                    j10 = j8;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z9 = z7;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    value = j6;
                    if (composerD.A(value)) {
                    }
                    i8 |= i18;
                } else {
                    value = j6;
                }
                i8 |= i18;
            } else {
                value = j6;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j8 = j7;
                    if (composerD.A(j8)) {
                    }
                    i8 |= i19;
                } else {
                    j8 = j7;
                }
                i8 |= i19;
            } else {
                j8 = j7;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(mVar)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i8;
                if ((i8 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i16 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    }
                    boolean z19 = z9;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                    }
                    int i27 = i17 >> 12;
                    i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z19, function0, function3), composerD, 54), composerD, (i27 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i27 & 14) | 3072 | ((i17 << 6) & 896));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j9 = value;
                    mVar2 = mVar3;
                    j10 = j11;
                    modifier3 = modifier4;
                    z11 = z19;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    j9 = value;
                    j10 = j8;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i16 = i8;
            if ((i8 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i16 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                }
                boolean z110 = z9;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                }
                int i28 = i17 >> 12;
                i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z110, function0, function3), composerD, 54), composerD, (i28 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i28 & 14) | 3072 | ((i17 << 6) & 896));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j9 = value;
                mVar2 = mVar3;
                j10 = j11;
                modifier3 = modifier4;
                z11 = z110;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                j9 = value;
                j10 = j8;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.rd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    z9 = z7;
                    if (composerD.w(z9)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
                        }
                        i8 |= i18;
                    } else {
                        value = j6;
                    }
                    i8 |= i18;
                } else {
                    value = j6;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j8 = j7;
                        if (composerD.A(j8)) {
                        }
                        i8 |= i19;
                    } else {
                        j8 = j7;
                    }
                    i8 |= i19;
                } else {
                    j8 = j7;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(mVar)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function3)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i8 |= i15;
                    }
                    i16 = i8;
                    if ((i8 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i16 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if ((i7 & 16) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i7 & 32) != 0) {
                                i17 &= -458753;
                                j8 = value;
                            }
                            if (i13 != 0) {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = null;
                            } else {
                                modifier4 = modifier2;
                                j11 = j8;
                                mVar3 = mVar;
                            }
                        }
                        boolean z111 = z9;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                        }
                        int i29 = i17 >> 12;
                        i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z111, function0, function3), composerD, 54), composerD, (i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 14) | 3072 | ((i17 << 6) & 896));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j9 = value;
                        mVar2 = mVar3;
                        j10 = j11;
                        modifier3 = modifier4;
                        z11 = z111;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        j9 = value;
                        j10 = j8;
                        mVar2 = mVar;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.rd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                i16 = i8;
                if ((i8 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i16 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    }
                    boolean z112 = z9;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                    }
                    int i210 = i17 >> 12;
                    i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z112, function0, function3), composerD, 54), composerD, (i210 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i210 & 14) | 3072 | ((i17 << 6) & 896));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j9 = value;
                    mVar2 = mVar3;
                    j10 = j11;
                    modifier3 = modifier4;
                    z11 = z112;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    j9 = value;
                    j10 = j8;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z9 = z7;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    value = j6;
                    if (composerD.A(value)) {
                    }
                    i8 |= i18;
                } else {
                    value = j6;
                }
                i8 |= i18;
            } else {
                value = j6;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j8 = j7;
                    if (composerD.A(j8)) {
                    }
                    i8 |= i19;
                } else {
                    j8 = j7;
                }
                i8 |= i19;
            } else {
                j8 = j7;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(mVar)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i8;
                if ((i8 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i16 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    }
                    boolean z113 = z9;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                    }
                    int i211 = i17 >> 12;
                    i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z113, function0, function3), composerD, 54), composerD, (i211 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211 & 14) | 3072 | ((i17 << 6) & 896));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j9 = value;
                    mVar2 = mVar3;
                    j10 = j11;
                    modifier3 = modifier4;
                    z11 = z113;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    j9 = value;
                    j10 = j8;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i16 = i8;
            if ((i8 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i16 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                }
                boolean z114 = z9;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                }
                int i212 = i17 >> 12;
                i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z114, function0, function3), composerD, 54), composerD, (i212 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i212 & 14) | 3072 | ((i17 << 6) & 896));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j9 = value;
                mVar2 = mVar3;
                j10 = j11;
                modifier3 = modifier4;
                z11 = z114;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                j9 = value;
                j10 = j8;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.rd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                z9 = z7;
                if (composerD.w(z9)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    value = j6;
                    if (composerD.A(value)) {
                    }
                    i8 |= i18;
                } else {
                    value = j6;
                }
                i8 |= i18;
            } else {
                value = j6;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j8 = j7;
                    if (composerD.A(j8)) {
                    }
                    i8 |= i19;
                } else {
                    j8 = j7;
                }
                i8 |= i19;
            } else {
                j8 = j7;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(mVar)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function3)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i8;
                if ((i8 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i16 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if ((i7 & 16) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i17 = i16 & (-57345);
                        } else {
                            i17 = i16;
                        }
                        if ((i7 & 32) != 0) {
                            i17 &= -458753;
                            j8 = value;
                        }
                        if (i13 != 0) {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = null;
                        } else {
                            modifier4 = modifier2;
                            j11 = j8;
                            mVar3 = mVar;
                        }
                    }
                    boolean z115 = z9;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                    }
                    int i213 = i17 >> 12;
                    i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z115, function0, function3), composerD, 54), composerD, (i213 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i213 & 14) | 3072 | ((i17 << 6) & 896));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j9 = value;
                    mVar2 = mVar3;
                    j10 = j11;
                    modifier3 = modifier4;
                    z11 = z115;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    j9 = value;
                    j10 = j8;
                    mVar2 = mVar;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            i16 = i8;
            if ((i8 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i16 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                }
                boolean z116 = z9;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                }
                int i214 = i17 >> 12;
                i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z116, function0, function3), composerD, 54), composerD, (i214 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i214 & 14) | 3072 | ((i17 << 6) & 896));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j9 = value;
                mVar2 = mVar3;
                j10 = j11;
                modifier3 = modifier4;
                z11 = z116;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                j9 = value;
                j10 = j8;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.rd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z9 = z7;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                value = j6;
                if (composerD.A(value)) {
                }
                i8 |= i18;
            } else {
                value = j6;
            }
            i8 |= i18;
        } else {
            value = j6;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                j8 = j7;
                if (composerD.A(j8)) {
                }
                i8 |= i19;
            } else {
                j8 = j7;
            }
            i8 |= i19;
        } else {
            j8 = j7;
        }
        i13 = i7 & 64;
        if (i13 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.changed(mVar)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i8 |= i14;
        }
        if ((i7 & 128) != 0) {
            if ((i6 & 12582912) == 0) {
                if (composerD.R(function3)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i8;
            if ((i8 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i16 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if ((i7 & 16) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i17 = i16 & (-57345);
                    } else {
                        i17 = i16;
                    }
                    if ((i7 & 32) != 0) {
                        i17 &= -458753;
                        j8 = value;
                    }
                    if (i13 != 0) {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = null;
                    } else {
                        modifier4 = modifier2;
                        j11 = j8;
                        mVar3 = mVar;
                    }
                }
                boolean z117 = z9;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
                }
                int i215 = i17 >> 12;
                i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z117, function0, function3), composerD, 54), composerD, (i215 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i215 & 14) | 3072 | ((i17 << 6) & 896));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j9 = value;
                mVar2 = mVar3;
                j10 = j11;
                modifier3 = modifier4;
                z11 = z117;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                j9 = value;
                j10 = j8;
                mVar2 = mVar;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.rd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        i16 = i8;
        if ((i8 & 4793491) != 4793490) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (composerD.g(z10, i16 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    z9 = true;
                }
                if ((i7 & 16) != 0) {
                    value = ((i0) composerD.p(n2.a())).getValue();
                    i17 = i16 & (-57345);
                } else {
                    i17 = i16;
                }
                if ((i7 & 32) != 0) {
                    i17 &= -458753;
                    j8 = value;
                }
                if (i13 != 0) {
                    modifier4 = modifier2;
                    j11 = j8;
                    mVar3 = null;
                } else {
                    modifier4 = modifier2;
                    j11 = j8;
                    mVar3 = mVar;
                }
            } else {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    z9 = true;
                }
                if ((i7 & 16) != 0) {
                    value = ((i0) composerD.p(n2.a())).getValue();
                    i17 = i16 & (-57345);
                } else {
                    i17 = i16;
                }
                if ((i7 & 32) != 0) {
                    i17 &= -458753;
                    j8 = value;
                }
                if (i13 != 0) {
                    modifier4 = modifier2;
                    j11 = j8;
                    mVar3 = null;
                } else {
                    modifier4 = modifier2;
                    j11 = j8;
                    mVar3 = mVar;
                }
            }
            boolean z118 = z9;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1573136853, i17, -1, "androidx.compose.material3.Tab (Tab.kt:237)");
            }
            int i216 = i17 >> 12;
            i(value, j11, z6, s1.v.e(1128552423, true, new b(modifier4, z8, mVar3, wa.e(true, 0.0f, value, 2, null), z118, function0, function3), composerD, 54), composerD, (i216 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i216 & 14) | 3072 | ((i17 << 6) & 896));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j9 = value;
            mVar2 = mVar3;
            j10 = j11;
            modifier3 = modifier4;
            z11 = z118;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z11 = z9;
            j9 = value;
            j10 = j8;
            mVar2 = mVar;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.rd
                public final Object invoke(Object obj, Object obj2) {
                    return ud.l(z6, function0, modifier3, z11, j9, j10, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011d  */
    /* JADX WARN: Code duplicated, block: B:102:0x011f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0128  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:117:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x015c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0161  */
    /* JADX WARN: Code duplicated, block: B:122:0x0164  */
    /* JADX WARN: Code duplicated, block: B:124:0x0168  */
    /* JADX WARN: Code duplicated, block: B:127:0x016e  */
    /* JADX WARN: Code duplicated, block: B:128:0x017f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0185  */
    /* JADX WARN: Code duplicated, block: B:132:0x018b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0193  */
    /* JADX WARN: Code duplicated, block: B:136:0x019d  */
    /* JADX WARN: Code duplicated, block: B:139:0x01af  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:147:0x020e  */
    /* JADX WARN: Code duplicated, block: B:149:0x021d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0232  */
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
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b  */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    public static final void f(final boolean z6, final Function0<Unit> function0, Modifier modifier, boolean z7, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, long j6, long j7, m mVar, Composer composer, final int i6, final int i7) {
        boolean z8;
        int i8;
        Function0<Unit> function1;
        Modifier modifier2;
        int i9;
        boolean z9;
        int i10;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i12;
        int i13;
        Function2<? super Composer, ? super Integer, Unit> function5;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z10;
        Composer composer2;
        final m mVar2;
        final Modifier modifier3;
        final boolean z11;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        final Function2<? super Composer, ? super Integer, Unit> function7;
        final long j8;
        final long j9;
        d3 d3VarF;
        long value;
        long j10;
        boolean z12;
        s1.b bVarE;
        long j11;
        long j12;
        int i19;
        m mVar3;
        int i20;
        int i21;
        Composer composerD = composer.D(1015017965);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z8 = z6;
        } else {
            z8 = z6;
            if ((i6 & 6) == 0) {
                i8 = (composerD.w(z8) ? 4 : 2) | i6;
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
                i8 |= composerD.R(function1) ? 32 : 16;
            }
        }
        int i22 = i7 & 4;
        if (i22 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    z9 = z7;
                    if (composerD.w(z9)) {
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
                        if (composerD.R(function4)) {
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
                            if (composerD.R(function5)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i8 |= i14;
                        }
                        if ((1572864 & i6) == 0) {
                            if ((i7 & 64) == 0) {
                                i21 = i8;
                                i16 = i22;
                                int i23 = composerD.A(j6) ? 1048576 : 524288;
                                i15 = i21 | i23;
                            } else {
                                i21 = i8;
                                i16 = i22;
                            }
                            i15 = i21 | i23;
                        } else {
                            i15 = i8;
                            i16 = i22;
                        }
                        if ((i6 & 12582912) != 0) {
                            if ((i7 & 128) == 0 || !composerD.A(j7)) {
                                i20 = 4194304;
                            } else {
                                i20 = 8388608;
                            }
                            i15 |= i20;
                        }
                        i17 = i7 & 256;
                        if (i17 != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerD.changed(mVar)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i15 |= i18;
                            }
                            if ((i15 & 38347923) != 38347922) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (composerD.g(z10, i15 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0 || composerD.s()) {
                                    if (i16 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i9 != 0) {
                                        z9 = true;
                                    }
                                    if (i11 != 0) {
                                        function4 = null;
                                    }
                                    if (i13 != 0) {
                                        function5 = null;
                                    }
                                    if ((i7 & 64) != 0) {
                                        value = ((i0) composerD.p(n2.a())).getValue();
                                        i15 &= -3670017;
                                    } else {
                                        value = j6;
                                    }
                                    if ((i7 & 128) != 0) {
                                        i15 &= -29360129;
                                        j10 = value;
                                    } else {
                                        j10 = j7;
                                    }
                                    z12 = z9;
                                    bVarE = null;
                                    if (i17 != 0) {
                                        j11 = value;
                                        i19 = 1015017965;
                                        mVar3 = null;
                                        j12 = j10;
                                    } else {
                                        j11 = value;
                                        j12 = j10;
                                        i19 = 1015017965;
                                        mVar3 = mVar;
                                    }
                                } else {
                                    composerD.r();
                                    if ((i7 & 64) != 0) {
                                        i15 &= -3670017;
                                    }
                                    if ((i7 & 128) != 0) {
                                        i15 &= -29360129;
                                    }
                                    j11 = j6;
                                    mVar3 = mVar;
                                    z12 = z9;
                                    bVarE = null;
                                    i19 = 1015017965;
                                    j12 = j7;
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                                }
                                if (function4 == null) {
                                    composerD.v(1830899669);
                                } else {
                                    composerD.v(1830899670);
                                    bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                                }
                                composerD.t();
                                int i24 = i15 >> 6;
                                composer2 = composerD;
                                e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i24) | (458752 & i24) | (i24 & 3670016), 0);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier2;
                                function6 = function4;
                                function7 = function5;
                                z11 = z12;
                                j8 = j11;
                                j9 = j12;
                                mVar2 = mVar3;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                mVar2 = mVar;
                                modifier3 = modifier2;
                                z11 = z9;
                                function6 = function4;
                                function7 = function5;
                                j8 = j6;
                                j9 = j7;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.qd
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i15 |= 100663296;
                        if ((i15 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            } else {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                            }
                            if (function4 == null) {
                                composerD.v(1830899669);
                            } else {
                                composerD.v(1830899670);
                                bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                            }
                            composerD.t();
                            int i25 = i15 >> 6;
                            composer2 = composerD;
                            e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i25) | (458752 & i25) | (i25 & 3670016), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier2;
                            function6 = function4;
                            function7 = function5;
                            z11 = z12;
                            j8 = j11;
                            j9 = j12;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            z11 = z9;
                            function6 = function4;
                            function7 = function5;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.qd
                                public final Object invoke(Object obj, Object obj2) {
                                    return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 196608;
                    function5 = function3;
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            i21 = i8;
                            i16 = i22;
                            if (composerD.A(j6)) {
                            }
                            i15 = i21 | i23;
                        } else {
                            i21 = i8;
                            i16 = i22;
                        }
                        i15 = i21 | i23;
                    } else {
                        i15 = i8;
                        i16 = i22;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i15 |= i20;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        if ((i15 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            } else {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                            }
                            if (function4 == null) {
                                composerD.v(1830899669);
                            } else {
                                composerD.v(1830899670);
                                bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                            }
                            composerD.t();
                            int i26 = i15 >> 6;
                            composer2 = composerD;
                            e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i26) | (458752 & i26) | (i26 & 3670016), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier2;
                            function6 = function4;
                            function7 = function5;
                            z11 = z12;
                            j8 = j11;
                            j9 = j12;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            z11 = z9;
                            function6 = function4;
                            function7 = function5;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.qd
                                public final Object invoke(Object obj, Object obj2) {
                                    return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 100663296;
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i27 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i27) | (458752 & i27) | (i27 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                        if (composerD.R(function5)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            i21 = i8;
                            i16 = i22;
                            if (composerD.A(j6)) {
                            }
                            i15 = i21 | i23;
                        } else {
                            i21 = i8;
                            i16 = i22;
                        }
                        i15 = i21 | i23;
                    } else {
                        i15 = i8;
                        i16 = i22;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i15 |= i20;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        if ((i15 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            } else {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                            }
                            if (function4 == null) {
                                composerD.v(1830899669);
                            } else {
                                composerD.v(1830899670);
                                bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                            }
                            composerD.t();
                            int i28 = i15 >> 6;
                            composer2 = composerD;
                            e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i28) | (458752 & i28) | (i28 & 3670016), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier2;
                            function6 = function4;
                            function7 = function5;
                            z11 = z12;
                            j8 = j11;
                            j9 = j12;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            z11 = z9;
                            function6 = function4;
                            function7 = function5;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.qd
                                public final Object invoke(Object obj, Object obj2) {
                                    return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 100663296;
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i29 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i29) | (458752 & i29) | (i29 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function3;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i21 = i8;
                        i16 = i22;
                        if (composerD.A(j6)) {
                        }
                        i15 = i21 | i23;
                    } else {
                        i21 = i8;
                        i16 = i22;
                    }
                    i15 = i21 | i23;
                } else {
                    i15 = i8;
                    i16 = i22;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i15 |= i20;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i210 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i210) | (458752 & i210) | (i210 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 100663296;
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i211 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i211) | (458752 & i211) | (i211 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z9 = z7;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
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
                        if (composerD.R(function5)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            i21 = i8;
                            i16 = i22;
                            if (composerD.A(j6)) {
                            }
                            i15 = i21 | i23;
                        } else {
                            i21 = i8;
                            i16 = i22;
                        }
                        i15 = i21 | i23;
                    } else {
                        i15 = i8;
                        i16 = i22;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i15 |= i20;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        if ((i15 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            } else {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                            }
                            if (function4 == null) {
                                composerD.v(1830899669);
                            } else {
                                composerD.v(1830899670);
                                bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                            }
                            composerD.t();
                            int i212 = i15 >> 6;
                            composer2 = composerD;
                            e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i212) | (458752 & i212) | (i212 & 3670016), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier2;
                            function6 = function4;
                            function7 = function5;
                            z11 = z12;
                            j8 = j11;
                            j9 = j12;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            z11 = z9;
                            function6 = function4;
                            function7 = function5;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.qd
                                public final Object invoke(Object obj, Object obj2) {
                                    return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 100663296;
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i213 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i213) | (458752 & i213) | (i213 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function3;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i21 = i8;
                        i16 = i22;
                        if (composerD.A(j6)) {
                        }
                        i15 = i21 | i23;
                    } else {
                        i21 = i8;
                        i16 = i22;
                    }
                    i15 = i21 | i23;
                } else {
                    i15 = i8;
                    i16 = i22;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i15 |= i20;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i214 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i214) | (458752 & i214) | (i214 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 100663296;
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i215 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i215) | (458752 & i215) | (i215 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.R(function5)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i21 = i8;
                        i16 = i22;
                        if (composerD.A(j6)) {
                        }
                        i15 = i21 | i23;
                    } else {
                        i21 = i8;
                        i16 = i22;
                    }
                    i15 = i21 | i23;
                } else {
                    i15 = i8;
                    i16 = i22;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i15 |= i20;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i216 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i216) | (458752 & i216) | (i216 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 100663296;
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i217 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i217) | (458752 & i217) | (i217 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function3;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i21 = i8;
                    i16 = i22;
                    if (composerD.A(j6)) {
                    }
                    i15 = i21 | i23;
                } else {
                    i21 = i8;
                    i16 = i22;
                }
                i15 = i21 | i23;
            } else {
                i15 = i8;
                i16 = i22;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i15 |= i20;
            }
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i218 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i218) | (458752 & i218) | (i218 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 100663296;
            if ((i15 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                }
                if (function4 == null) {
                    composerD.v(1830899669);
                } else {
                    composerD.v(1830899670);
                    bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                }
                composerD.t();
                int i219 = i15 >> 6;
                composer2 = composerD;
                e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i219) | (458752 & i219) | (i219 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z11 = z12;
                j8 = j11;
                j9 = j12;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                z11 = z9;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                z9 = z7;
                if (composerD.w(z9)) {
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
                    if (composerD.R(function4)) {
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
                        if (composerD.R(function5)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i8 |= i14;
                    }
                    if ((1572864 & i6) == 0) {
                        if ((i7 & 64) == 0) {
                            i21 = i8;
                            i16 = i22;
                            if (composerD.A(j6)) {
                            }
                            i15 = i21 | i23;
                        } else {
                            i21 = i8;
                            i16 = i22;
                        }
                        i15 = i21 | i23;
                    } else {
                        i15 = i8;
                        i16 = i22;
                    }
                    if ((i6 & 12582912) != 0) {
                        if ((i7 & 128) == 0) {
                            i20 = 4194304;
                        } else {
                            i20 = 4194304;
                        }
                        i15 |= i20;
                    }
                    i17 = i7 & 256;
                    if (i17 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.changed(mVar)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        if ((i15 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            } else {
                                if (i16 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                }
                                if (i11 != 0) {
                                    function4 = null;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                if ((i7 & 64) != 0) {
                                    value = ((i0) composerD.p(n2.a())).getValue();
                                    i15 &= -3670017;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 128) != 0) {
                                    i15 &= -29360129;
                                    j10 = value;
                                } else {
                                    j10 = j7;
                                }
                                z12 = z9;
                                bVarE = null;
                                if (i17 != 0) {
                                    j11 = value;
                                    i19 = 1015017965;
                                    mVar3 = null;
                                    j12 = j10;
                                } else {
                                    j11 = value;
                                    j12 = j10;
                                    i19 = 1015017965;
                                    mVar3 = mVar;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                            }
                            if (function4 == null) {
                                composerD.v(1830899669);
                            } else {
                                composerD.v(1830899670);
                                bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                            }
                            composerD.t();
                            int i2110 = i15 >> 6;
                            composer2 = composerD;
                            e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2110) | (458752 & i2110) | (i2110 & 3670016), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier2;
                            function6 = function4;
                            function7 = function5;
                            z11 = z12;
                            j8 = j11;
                            j9 = j12;
                            mVar2 = mVar3;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            mVar2 = mVar;
                            modifier3 = modifier2;
                            z11 = z9;
                            function6 = function4;
                            function7 = function5;
                            j8 = j6;
                            j9 = j7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.qd
                                public final Object invoke(Object obj, Object obj2) {
                                    return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 100663296;
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i2111 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2111) | (458752 & i2111) | (i2111 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function5 = function3;
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i21 = i8;
                        i16 = i22;
                        if (composerD.A(j6)) {
                        }
                        i15 = i21 | i23;
                    } else {
                        i21 = i8;
                        i16 = i22;
                    }
                    i15 = i21 | i23;
                } else {
                    i15 = i8;
                    i16 = i22;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i15 |= i20;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i2112 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2112) | (458752 & i2112) | (i2112 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 100663296;
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i2113 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2113) | (458752 & i2113) | (i2113 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.R(function5)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i21 = i8;
                        i16 = i22;
                        if (composerD.A(j6)) {
                        }
                        i15 = i21 | i23;
                    } else {
                        i21 = i8;
                        i16 = i22;
                    }
                    i15 = i21 | i23;
                } else {
                    i15 = i8;
                    i16 = i22;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i15 |= i20;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i2114 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2114) | (458752 & i2114) | (i2114 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 100663296;
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i2115 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2115) | (458752 & i2115) | (i2115 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function3;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i21 = i8;
                    i16 = i22;
                    if (composerD.A(j6)) {
                    }
                    i15 = i21 | i23;
                } else {
                    i21 = i8;
                    i16 = i22;
                }
                i15 = i21 | i23;
            } else {
                i15 = i8;
                i16 = i22;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i15 |= i20;
            }
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i2116 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2116) | (458752 & i2116) | (i2116 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 100663296;
            if ((i15 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                }
                if (function4 == null) {
                    composerD.v(1830899669);
                } else {
                    composerD.v(1830899670);
                    bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                }
                composerD.t();
                int i2117 = i15 >> 6;
                composer2 = composerD;
                e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2117) | (458752 & i2117) | (i2117 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z11 = z12;
                j8 = j11;
                j9 = j12;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                z11 = z9;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z9 = z7;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                function4 = function2;
                if (composerD.R(function4)) {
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
                    if (composerD.R(function5)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i8 |= i14;
                }
                if ((1572864 & i6) == 0) {
                    if ((i7 & 64) == 0) {
                        i21 = i8;
                        i16 = i22;
                        if (composerD.A(j6)) {
                        }
                        i15 = i21 | i23;
                    } else {
                        i21 = i8;
                        i16 = i22;
                    }
                    i15 = i21 | i23;
                } else {
                    i15 = i8;
                    i16 = i22;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i15 |= i20;
                }
                i17 = i7 & 256;
                if (i17 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.changed(mVar)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    if ((i15 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        } else {
                            if (i16 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z9 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if ((i7 & 64) != 0) {
                                value = ((i0) composerD.p(n2.a())).getValue();
                                i15 &= -3670017;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 128) != 0) {
                                i15 &= -29360129;
                                j10 = value;
                            } else {
                                j10 = j7;
                            }
                            z12 = z9;
                            bVarE = null;
                            if (i17 != 0) {
                                j11 = value;
                                i19 = 1015017965;
                                mVar3 = null;
                                j12 = j10;
                            } else {
                                j11 = value;
                                j12 = j10;
                                i19 = 1015017965;
                                mVar3 = mVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                        }
                        if (function4 == null) {
                            composerD.v(1830899669);
                        } else {
                            composerD.v(1830899670);
                            bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        int i2118 = i15 >> 6;
                        composer2 = composerD;
                        e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2118) | (458752 & i2118) | (i2118 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        function6 = function4;
                        function7 = function5;
                        z11 = z12;
                        j8 = j11;
                        j9 = j12;
                        mVar2 = mVar3;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        mVar2 = mVar;
                        modifier3 = modifier2;
                        z11 = z9;
                        function6 = function4;
                        function7 = function5;
                        j8 = j6;
                        j9 = j7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qd
                            public final Object invoke(Object obj, Object obj2) {
                                return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 100663296;
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i2119 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i2119) | (458752 & i2119) | (i2119 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function5 = function3;
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i21 = i8;
                    i16 = i22;
                    if (composerD.A(j6)) {
                    }
                    i15 = i21 | i23;
                } else {
                    i21 = i8;
                    i16 = i22;
                }
                i15 = i21 | i23;
            } else {
                i15 = i8;
                i16 = i22;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i15 |= i20;
            }
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i21110 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i21110) | (458752 & i21110) | (i21110 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 100663296;
            if ((i15 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                }
                if (function4 == null) {
                    composerD.v(1830899669);
                } else {
                    composerD.v(1830899670);
                    bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                }
                composerD.t();
                int i21111 = i15 >> 6;
                composer2 = composerD;
                e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i21111) | (458752 & i21111) | (i21111 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z11 = z12;
                j8 = j11;
                j9 = j12;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                z11 = z9;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.R(function5)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i8 |= i14;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    i21 = i8;
                    i16 = i22;
                    if (composerD.A(j6)) {
                    }
                    i15 = i21 | i23;
                } else {
                    i21 = i8;
                    i16 = i22;
                }
                i15 = i21 | i23;
            } else {
                i15 = i8;
                i16 = i22;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i15 |= i20;
            }
            i17 = i7 & 256;
            if (i17 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.changed(mVar)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                if ((i15 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if ((i7 & 64) != 0) {
                            value = ((i0) composerD.p(n2.a())).getValue();
                            i15 &= -3670017;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 128) != 0) {
                            i15 &= -29360129;
                            j10 = value;
                        } else {
                            j10 = j7;
                        }
                        z12 = z9;
                        bVarE = null;
                        if (i17 != 0) {
                            j11 = value;
                            i19 = 1015017965;
                            mVar3 = null;
                            j12 = j10;
                        } else {
                            j11 = value;
                            j12 = j10;
                            i19 = 1015017965;
                            mVar3 = mVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                    }
                    if (function4 == null) {
                        composerD.v(1830899669);
                    } else {
                        composerD.v(1830899670);
                        bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    int i21112 = i15 >> 6;
                    composer2 = composerD;
                    e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i21112) | (458752 & i21112) | (i21112 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    function6 = function4;
                    function7 = function5;
                    z11 = z12;
                    j8 = j11;
                    j9 = j12;
                    mVar2 = mVar3;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    mVar2 = mVar;
                    modifier3 = modifier2;
                    z11 = z9;
                    function6 = function4;
                    function7 = function5;
                    j8 = j6;
                    j9 = j7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 100663296;
            if ((i15 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                }
                if (function4 == null) {
                    composerD.v(1830899669);
                } else {
                    composerD.v(1830899670);
                    bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                }
                composerD.t();
                int i21113 = i15 >> 6;
                composer2 = composerD;
                e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i21113) | (458752 & i21113) | (i21113 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z11 = z12;
                j8 = j11;
                j9 = j12;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                z11 = z9;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function5 = function3;
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                i21 = i8;
                i16 = i22;
                if (composerD.A(j6)) {
                }
                i15 = i21 | i23;
            } else {
                i21 = i8;
                i16 = i22;
            }
            i15 = i21 | i23;
        } else {
            i15 = i8;
            i16 = i22;
        }
        if ((i6 & 12582912) != 0) {
            if ((i7 & 128) == 0) {
                i20 = 4194304;
            } else {
                i20 = 4194304;
            }
            i15 |= i20;
        }
        i17 = i7 & 256;
        if (i17 != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.changed(mVar)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i15 |= i18;
            }
            if ((i15 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                } else {
                    if (i16 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if ((i7 & 64) != 0) {
                        value = ((i0) composerD.p(n2.a())).getValue();
                        i15 &= -3670017;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 128) != 0) {
                        i15 &= -29360129;
                        j10 = value;
                    } else {
                        j10 = j7;
                    }
                    z12 = z9;
                    bVarE = null;
                    if (i17 != 0) {
                        j11 = value;
                        i19 = 1015017965;
                        mVar3 = null;
                        j12 = j10;
                    } else {
                        j11 = value;
                        j12 = j10;
                        i19 = 1015017965;
                        mVar3 = mVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
                }
                if (function4 == null) {
                    composerD.v(1830899669);
                } else {
                    composerD.v(1830899670);
                    bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
                }
                composerD.t();
                int i21114 = i15 >> 6;
                composer2 = composerD;
                e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i21114) | (458752 & i21114) | (i21114 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                function6 = function4;
                function7 = function5;
                z11 = z12;
                j8 = j11;
                j9 = j12;
                mVar2 = mVar3;
            } else {
                composer2 = composerD;
                composer2.r();
                mVar2 = mVar;
                modifier3 = modifier2;
                z11 = z9;
                function6 = function4;
                function7 = function5;
                j8 = j6;
                j9 = j7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qd
                    public final Object invoke(Object obj, Object obj2) {
                        return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 100663296;
        if ((i15 & 38347923) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (composerD.g(z10, i15 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z9 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if ((i7 & 64) != 0) {
                    value = ((i0) composerD.p(n2.a())).getValue();
                    i15 &= -3670017;
                } else {
                    value = j6;
                }
                if ((i7 & 128) != 0) {
                    i15 &= -29360129;
                    j10 = value;
                } else {
                    j10 = j7;
                }
                z12 = z9;
                bVarE = null;
                if (i17 != 0) {
                    j11 = value;
                    i19 = 1015017965;
                    mVar3 = null;
                    j12 = j10;
                } else {
                    j11 = value;
                    j12 = j10;
                    i19 = 1015017965;
                    mVar3 = mVar;
                }
            } else {
                if (i16 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z9 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if ((i7 & 64) != 0) {
                    value = ((i0) composerD.p(n2.a())).getValue();
                    i15 &= -3670017;
                } else {
                    value = j6;
                }
                if ((i7 & 128) != 0) {
                    i15 &= -29360129;
                    j10 = value;
                } else {
                    j10 = j7;
                }
                z12 = z9;
                bVarE = null;
                if (i17 != 0) {
                    j11 = value;
                    i19 = 1015017965;
                    mVar3 = null;
                    j12 = j10;
                } else {
                    j11 = value;
                    j12 = j10;
                    i19 = 1015017965;
                    mVar3 = mVar;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(i19, i15, -1, "androidx.compose.material3.Tab (Tab.kt:100)");
            }
            if (function4 == null) {
                composerD.v(1830899669);
            } else {
                composerD.v(1830899670);
                bVarE = s1.v.e(-1745256900, true, new c(function4), composerD, 54);
            }
            composerD.t();
            int i21115 = i15 >> 6;
            composer2 = composerD;
            e(z8, function1, Function1.j(modifier2), z12, j11, j12, mVar3, s1.v.e(-906085472, true, new a(bVarE, function5), composerD, 54), composer2, (i15 & 14) | 12582912 | (i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i15 & 7168) | (57344 & i21115) | (458752 & i21115) | (i21115 & 3670016), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier2;
            function6 = function4;
            function7 = function5;
            z11 = z12;
            j8 = j11;
            j9 = j12;
            mVar2 = mVar3;
        } else {
            composer2 = composerD;
            composer2.r();
            mVar2 = mVar;
            modifier3 = modifier2;
            z11 = z9;
            function6 = function4;
            function7 = function5;
            j8 = j6;
            j9 = j7;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.qd
                public final Object invoke(Object obj, Object obj2) {
                    return ud.m(z6, function0, modifier3, z11, function6, function7, j8, j9, mVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1349901398);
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
                androidx.compose.runtime.d.Y(-1349901398, i7, -1, "androidx.compose.material3.TabBaselineLayout (Tab.kt:300)");
            }
            int i8 = i7 & 14;
            boolean z6 = (i8 == 4) | ((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
            Object objO = composerD.O();
            if (z6 || objO == Composer.INSTANCE.a()) {
                objO = new d(function2, function3);
                composerD.I(objO);
            }
            d0 d0Var = (d0) objO;
            Modifier.Companion companion = Modifier.INSTANCE;
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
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
            if (function2 != null) {
                composerD.v(870361332);
                Modifier modifierP = o2.p(androidx.compose.ui.layout.i.b(companion, "text"), f15026c, 0.0f, 2, null);
                d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
                int iA2 = g.a(composerD, 0);
                c0 c0VarI2 = composerD.i();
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
                function2.invoke(composerD, Integer.valueOf(i8));
                composerD.l();
                composerD.t();
            } else {
                composerD.v(870466081);
                composerD.t();
            }
            if (function3 != null) {
                composerD.v(870494880);
                Modifier modifierB = androidx.compose.ui.layout.i.b(companion, "icon");
                d0 d0VarI2 = p.i(y1.e.INSTANCE.o(), false);
                int iA3 = g.a(composerD, 0);
                c0 c0VarI3 = composerD.i();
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
                androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.f3649a;
                function3.invoke(composerD, Integer.valueOf((i7 >> 3) & 14));
                composerD.l();
                composerD.t();
            } else {
                composerD.v(870557345);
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
            d3VarF.a(new Function2() { // from class: g1.sd
                public final Object invoke(Object obj, Object obj2) {
                    return ud.h(function2, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Function2 function3, int i6, Composer composer, int i7) {
        g(function2, function3, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void i(final long j6, final long j7, boolean z6, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        final boolean z7;
        Composer composerD = composer.D(-833145221);
        if ((i6 & 6) == 0) {
            i7 = (composerD.A(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.A(j7) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            z7 = z6;
            i7 |= composerD.w(z7) ? 256 : 128;
        } else {
            z7 = z6;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.R(function2) ? 2048 : 1024;
        }
        if (composerD.g((i7 & 1171) != 1170, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-833145221, i7, -1, "androidx.compose.material3.TabTransition (Tab.kt:274)");
            }
            int i8 = i7 >> 6;
            h2 h2VarY = s2.y(Boolean.valueOf(z7), null, composerD, i8 & 14, 2);
            e eVar = e.f15043a;
            boolean zBooleanValue = ((Boolean) h2VarY.w()).booleanValue();
            composerD.v(-1069234984);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            }
            long j8 = zBooleanValue ? j6 : j7;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            f2.c cVarU = i0.u(j8);
            boolean zChanged = composerD.changed(cVarU);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = (v2) p010y.Function1.a(i0.INSTANCE).invoke(cVarU);
                composerD.I(objO);
            }
            v2 v2Var = (v2) objO;
            boolean zBooleanValue2 = ((Boolean) h2VarY.p()).booleanValue();
            composerD.v(-1069234984);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            }
            long j9 = zBooleanValue2 ? j6 : j7;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            i0 i0VarL = i0.l(j9);
            boolean zBooleanValue3 = ((Boolean) h2VarY.w()).booleanValue();
            composerD.v(-1069234984);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            }
            long j10 = zBooleanValue3 ? j6 : j7;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            p008k1.b0.c(n2.a().d(i0.l(j(s2.t(h2VarY, i0VarL, i0.l(j10), (z.h0) eVar.invoke(h2VarY.u(), composerD, 0), v2Var, "ColorAnimation", composerD, 0)))), function2, composerD, p008k1.h2.f19058i | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.td
                public final Object invoke(Object obj, Object obj2) {
                    return ud.k(j6, j7, z7, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long j(n3<i0> n3Var) {
        return n3Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(long j6, long j7, boolean z6, Function2 function2, int i6, Composer composer, int i7) {
        i(j6, j7, z6, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z6, Function0 function0, Modifier modifier, boolean z7, long j6, long j7, m mVar, Function3 function3, int i6, int i7, Composer composer, int i8) {
        e(z6, function0, modifier, z7, j6, j7, mVar, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z6, Function0 function0, Modifier modifier, boolean z7, Function2 function2, Function2 function3, long j6, long j7, m mVar, int i6, int i7, Composer composer, int i8) {
        f(z6, function0, modifier, z7, function2, function3, j6, j7, mVar, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final float t() {
        return f15026c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(v.a aVar, u3.d dVar, v vVar, v vVar2, int i6, int i7, int i8, int i9) {
        int iO1 = dVar.o1(i8 == i9 ? f15027d : f15028e) + dVar.o1(h0.f17788a.b());
        int height = (vVar2.getHeight() + dVar.Z1(f15029f)) - i8;
        int i10 = (i7 - i9) - iO1;
        v.a.R(aVar, vVar, (i6 - vVar.getWidth()) / 2, i10, 0.0f, 4, null);
        v.a.R(aVar, vVar2, (i6 - vVar2.getWidth()) / 2, i10 - height, 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(v.a aVar, v vVar, int i6) {
        v.a.R(aVar, vVar, 0, (i6 - vVar.getHeight()) / 2, 0.0f, 4, null);
    }
}
