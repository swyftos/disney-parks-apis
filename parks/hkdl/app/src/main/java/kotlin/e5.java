package kotlin;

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
import java.util.List;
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
import z.g0;
import z.h0;
import z.h2;
import z.l;
import z.s2;
import z.u2;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a}\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ar\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001b\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\"\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001aK\u0010+\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010,\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00104\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/\"\u0014\u00106\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/\"\u0014\u00107\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/\"\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00109\"\u0014\u0010;\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/¨\u0006=²\u0006\f\u0010<\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "text", "icon", "Le0/m;", "interactionSource", "Landroidx/compose/ui/graphics/i0;", "selectedContentColor", "unselectedContentColor", "e", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Le0/m;JJLandroidx/compose/runtime/Composer;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "Lkotlin/ExtensionFunctionType;", "content", "f", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLe0/m;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "activeColor", "inactiveColor", "i", "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/layout/v$a;", "Landroidx/compose/ui/layout/v;", "textOrIconPlaceable", "", "tabHeight", "t", "(Landroidx/compose/ui/layout/v$a;Landroidx/compose/ui/layout/v;I)V", "Lu3/d;", "density", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "s", "(Landroidx/compose/ui/layout/v$a;Lu3/d;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;IIII)V", "Lu3/h;", "a", "F", "SmallTabHeight", "b", "LargeTabHeight", "c", "HorizontalTextPadding", "d", "SingleLineTextBaselineWithIcon", "DoubleLineTextBaselineWithIcon", "Lu3/v;", "J", "IconDistanceFromBaseline", "TextDistanceFromLeadingIcon", "color", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,427:1\n75#2:428\n75#2:429\n75#2:430\n67#3:431\n65#3,5:432\n71#3:443\n1247#4,6:437\n1282#4,6:451\n1832#5,7:444\n79#6:457\n77#6,8:458\n86#6,3:475\n89#6,2:484\n79#6,6:497\n86#6,3:512\n89#6,2:521\n93#6:526\n79#6,6:538\n86#6,3:553\n89#6,2:562\n93#6:567\n93#6:571\n347#7,9:466\n356#7:486\n347#7,9:503\n356#7,3:523\n347#7,9:544\n356#7,3:564\n357#7,2:569\n4206#8,6:478\n4206#8,6:515\n4206#8,6:556\n70#9:487\n67#9,9:488\n77#9:527\n70#9:528\n67#9,9:529\n77#9:568\n1#10:572\n85#11:573\n113#12:574\n113#12:575\n113#12:576\n113#12:577\n113#12:578\n113#12:579\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt\n*L\n96#1:428\n158#1:429\n227#1:430\n270#1:431\n270#1:432,5\n270#1:443\n270#1:437,6\n306#1:451,6\n270#1:444,7\n299#1:457\n299#1:458,8\n299#1:475,3\n299#1:484,2\n301#1:497,6\n301#1:512,3\n301#1:521,2\n301#1:526\n304#1:538,6\n304#1:553,3\n304#1:562,2\n304#1:567\n299#1:571\n299#1:466,9\n299#1:486\n301#1:503,9\n301#1:523,3\n304#1:544,9\n304#1:564,3\n299#1:569,2\n299#1:478,6\n301#1:515,6\n304#1:556,6\n301#1:487\n301#1:488,9\n301#1:527\n304#1:528\n304#1:529,9\n304#1:568\n270#1:573\n406#1:574\n407#1:575\n415#1:576\n419#1:577\n422#1:578\n426#1:579\n*E\n"})
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9129a = h.h(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9130b = h.h(72);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9131c = h.h(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f9132d = h.h(14);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f9133e = h.h(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f9134f = w.f(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f9135g = h.h(8);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<e0, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9137b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
            this.f9136a = function2;
            this.f9137b = function3;
        }

        public final void a(e0 e0Var, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1088373601, i6, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:114)");
            }
            e5.g(this.f9136a, this.f9137b, composer, 0);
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
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$Tab$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,427:1\n87#2,6:428\n94#2:464\n79#3,6:434\n86#3,3:449\n89#3,2:458\n93#3:463\n347#4,9:440\n356#4,3:460\n4206#5,6:452\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$Tab$3\n*L\n237#1:428,6\n237#1:464\n237#1:434,6\n237#1:449,3\n237#1:458,2\n237#1:463\n237#1:440,9\n237#1:460,3\n237#1:452,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f9138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f9140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k1 f9141d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f9142e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9143f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f9144g;

        /* JADX WARN: Multi-variable type inference failed */
        b(Modifier modifier, boolean z6, m mVar, k1 k1Var, boolean z7, Function0<Unit> function0, Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f9138a = modifier;
            this.f9139b = z6;
            this.f9140c = mVar;
            this.f9141d = k1Var;
            this.f9142e = z7;
            this.f9143f = function0;
            this.f9144g = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-652402312, i6, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:236)");
            }
            Modifier modifierH = g3.h(androidx.compose.foundation.selection.a.a(this.f9138a, this.f9139b, this.f9140c, this.f9141d, this.f9142e, j.j(j.INSTANCE.h()), this.f9143f), 0.0f, 1, null);
            y1.e.b bVarG = y1.e.INSTANCE.g();
            i.f fVarE = i.f3440a.e();
            Function3<e0, Composer, Integer, Unit> function3 = this.f9144g;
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
        final /* synthetic */ Function2<Composer, Integer, Unit> f9145a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f9145a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1101313667, i6, -1, "androidx.compose.material.Tab.<anonymous>.<anonymous> (Tab.kt:101)");
            }
            y5.j(TextStyle.c(s2.f9692a.c(composer, 6).getButton(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, r3.j.INSTANCE.a(), 0, 0L, null, null, null, 0, 0, null, 16744447, null), this.f9145a, composer, 0);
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
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n563#2,2:428\n34#2,6:430\n565#2:436\n563#2,2:438\n34#2,6:440\n565#2:446\n1#3:437\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n*L\n310#1:428,2\n310#1:430,6\n310#1:436\n320#1:438,2\n320#1:440,6\n320#1:446\n*E\n"})
    static final class d implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f9147b;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
            this.f9146a = function2;
            this.f9147b = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v vVar, v vVar2, androidx.compose.ui.layout.m mVar, int i6, int i7, Integer num, Integer num2, v.a aVar) {
            if (vVar != null && vVar2 != null) {
                Intrinsics.checkNotNull(num);
                int iIntValue = num.intValue();
                Intrinsics.checkNotNull(num2);
                e5.s(aVar, mVar, vVar, vVar2, i6, i7, iIntValue, num2.intValue());
            } else if (vVar != null) {
                e5.t(aVar, vVar, i7);
            } else if (vVar2 != null) {
                e5.t(aVar, vVar2, i7);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // u2.d0
        public final u2.e0 e(final androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) throws KotlinNothingValueException {
            final v vVarN0;
            final v vVarN1;
            if (this.f9146a != null) {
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
            if (this.f9147b != null) {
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
            final int iO1 = mVar.o1((vVarN0 == null || vVarN1 == null) ? e5.f9129a : e5.f9130b);
            final Integer numValueOf = vVarN0 != null ? Integer.valueOf(vVarN0.o0(u2.b.a())) : null;
            final Integer numValueOf2 = vVarN0 != null ? Integer.valueOf(vVarN0.o0(u2.b.b())) : null;
            return androidx.compose.ui.layout.m.q1(mVar, iMax, iO1, null, new Function1() { // from class: b1.f5
                public final Object invoke(Object obj) {
                    return e5.d.d(vVarN0, vVarN1, mVar, iMax, iO1, numValueOf, numValueOf2, (v.a) obj);
                }
            }, 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function3<h2.b<Boolean>, Composer, Integer, h0<i0>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f9148a = new e();

        e() {
        }

        public final h0<i0> a(h2.b<Boolean> bVar, Composer composer, int i6) {
            composer.v(297582231);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(297582231, i6, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:271)");
            }
            u2 u2VarK = bVar.b(Boolean.FALSE, Boolean.TRUE) ? l.k(150, 100, g0.e()) : l.l(100, 0, g0.e(), 2, null);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return u2VarK;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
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
    public static final void e(final boolean z6, final Function0<Unit> function0, Modifier modifier, boolean z7, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, m mVar, long j6, long j7, Composer composer, final int i6, final int i7) {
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
        int i19;
        int i20;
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
        s1.b bVarE;
        m mVar3;
        long value;
        long j10;
        long jP;
        int i21;
        boolean z12;
        long j11;
        int i22;
        int i23;
        Composer composerD = composer.D(-610760526);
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
        int i24 = i7 & 4;
        if (i24 == 0) {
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
                        i15 = i7 & 64;
                        if (i15 != 0) {
                            i8 |= 1572864;
                        } else if ((i6 & 1572864) == 0) {
                            if (composerD.changed(mVar)) {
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
                                int i25 = composerD.A(j6) ? 8388608 : 4194304;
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
                            if ((i7 & 256) == 0 || !composerD.A(j7)) {
                                i22 = 33554432;
                            } else {
                                i22 = 67108864;
                            }
                            i18 = i26 | i22;
                        }
                        i20 = i18;
                        if ((i20 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i20 & 1)) {
                            composerD.S();
                            bVarE = null;
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i19 != 0) {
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
                                if (i15 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                if ((i7 & 128) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i20 &= -29360129;
                                } else {
                                    value = j6;
                                }
                                if ((i7 & 256) != 0) {
                                    long j12 = value;
                                    j10 = j12;
                                    i21 = i20 & (-234881025);
                                    jP = i0.p(j12, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    j10 = value;
                                    jP = j7;
                                    i21 = i20;
                                }
                                z12 = z9;
                                j11 = j10;
                            } else {
                                composerD.r();
                                i21 = (i7 & 128) != 0 ? i20 & (-29360129) : i20;
                                if ((i7 & 256) != 0) {
                                    i21 &= -234881025;
                                }
                                mVar3 = mVar;
                                jP = j7;
                                i17 = 12582912;
                                z12 = z9;
                                j11 = j6;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                            }
                            if (function4 == null) {
                                composerD.v(-1684864799);
                            } else {
                                composerD.v(-1684864798);
                                bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                            }
                            composerD.t();
                            s1.b bVarE2 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                            int i27 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                            int i28 = i21 >> 6;
                            composer2 = composerD;
                            Modifier modifier4 = modifier2;
                            f(z8, function1, modifier4, z12, mVar3, j11, jP, bVarE2, composer2, (57344 & i28) | i27 | (458752 & i28) | (i28 & 3670016), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function6 = function4;
                            function7 = function5;
                            modifier3 = modifier4;
                            z11 = z12;
                            mVar2 = mVar3;
                            j8 = j11;
                            j9 = jP;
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
                            d3VarF.a(new Function2() { // from class: b1.b5
                                public final Object invoke(Object obj, Object obj2) {
                                    return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                        if (composerD.changed(mVar)) {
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
                            if (composerD.A(j6)) {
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
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i20 & 1)) {
                        composerD.S();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j13 = value;
                                j10 = j13;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j13, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j14 = value;
                                j10 = j14;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j14, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            composerD.v(-1684864799);
                        } else {
                            composerD.v(-1684864798);
                            bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        s1.b bVarE3 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                        int i210 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                        int i211 = i21 >> 6;
                        composer2 = composerD;
                        Modifier modifier5 = modifier2;
                        f(z8, function1, modifier5, z12, mVar3, j11, jP, bVarE3, composer2, (57344 & i211) | i210 | (458752 & i211) | (i211 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        modifier3 = modifier5;
                        z11 = z12;
                        mVar2 = mVar3;
                        j8 = j11;
                        j9 = jP;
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
                        d3VarF.a(new Function2() { // from class: b1.b5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.changed(mVar)) {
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
                            if (composerD.A(j6)) {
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
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i20 & 1)) {
                        composerD.S();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j15 = value;
                                j10 = j15;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j15, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j16 = value;
                                j10 = j16;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j16, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            composerD.v(-1684864799);
                        } else {
                            composerD.v(-1684864798);
                            bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        s1.b bVarE4 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                        int i213 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                        int i214 = i21 >> 6;
                        composer2 = composerD;
                        Modifier modifier6 = modifier2;
                        f(z8, function1, modifier6, z12, mVar3, j11, jP, bVarE4, composer2, (57344 & i214) | i213 | (458752 & i214) | (i214 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        modifier3 = modifier6;
                        z11 = z12;
                        mVar2 = mVar3;
                        j8 = j11;
                        j9 = jP;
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
                        d3VarF.a(new Function2() { // from class: b1.b5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.changed(mVar)) {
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
                        if (composerD.A(j6)) {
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
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i20 & 1)) {
                    composerD.S();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j17 = value;
                            j10 = j17;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j17, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j18 = value;
                            j10 = j18;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j18, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        composerD.v(-1684864799);
                    } else {
                        composerD.v(-1684864798);
                        bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    s1.b bVarE5 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                    int i216 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                    int i217 = i21 >> 6;
                    composer2 = composerD;
                    Modifier modifier7 = modifier2;
                    f(z8, function1, modifier7, z12, mVar3, j11, jP, bVarE5, composer2, (57344 & i217) | i216 | (458752 & i217) | (i217 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    modifier3 = modifier7;
                    z11 = z12;
                    mVar2 = mVar3;
                    j8 = j11;
                    j9 = jP;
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
                    d3VarF.a(new Function2() { // from class: b1.b5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.changed(mVar)) {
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
                            if (composerD.A(j6)) {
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
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i20 & 1)) {
                        composerD.S();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j19 = value;
                                j10 = j19;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j19, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j110 = value;
                                j10 = j110;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j110, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            composerD.v(-1684864799);
                        } else {
                            composerD.v(-1684864798);
                            bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        s1.b bVarE6 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                        int i219 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                        int i2110 = i21 >> 6;
                        composer2 = composerD;
                        Modifier modifier8 = modifier2;
                        f(z8, function1, modifier8, z12, mVar3, j11, jP, bVarE6, composer2, (57344 & i2110) | i219 | (458752 & i2110) | (i2110 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        modifier3 = modifier8;
                        z11 = z12;
                        mVar2 = mVar3;
                        j8 = j11;
                        j9 = jP;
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
                        d3VarF.a(new Function2() { // from class: b1.b5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.changed(mVar)) {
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
                        if (composerD.A(j6)) {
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
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i20 & 1)) {
                    composerD.S();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j111 = value;
                            j10 = j111;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j111, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j112 = value;
                            j10 = j112;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j112, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        composerD.v(-1684864799);
                    } else {
                        composerD.v(-1684864798);
                        bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    s1.b bVarE7 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                    int i2112 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                    int i2113 = i21 >> 6;
                    composer2 = composerD;
                    Modifier modifier9 = modifier2;
                    f(z8, function1, modifier9, z12, mVar3, j11, jP, bVarE7, composer2, (57344 & i2113) | i2112 | (458752 & i2113) | (i2113 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    modifier3 = modifier9;
                    z11 = z12;
                    mVar2 = mVar3;
                    j8 = j11;
                    j9 = jP;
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
                    d3VarF.a(new Function2() { // from class: b1.b5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(mVar)) {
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
                        if (composerD.A(j6)) {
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
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i20 & 1)) {
                    composerD.S();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j113 = value;
                            j10 = j113;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j113, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j114 = value;
                            j10 = j114;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j114, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        composerD.v(-1684864799);
                    } else {
                        composerD.v(-1684864798);
                        bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    s1.b bVarE8 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                    int i2115 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                    int i2116 = i21 >> 6;
                    composer2 = composerD;
                    Modifier modifier10 = modifier2;
                    f(z8, function1, modifier10, z12, mVar3, j11, jP, bVarE8, composer2, (57344 & i2116) | i2115 | (458752 & i2116) | (i2116 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    modifier3 = modifier10;
                    z11 = z12;
                    mVar2 = mVar3;
                    j8 = j11;
                    j9 = jP;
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
                    d3VarF.a(new Function2() { // from class: b1.b5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.changed(mVar)) {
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
                    if (composerD.A(j6)) {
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
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i20 & 1)) {
                composerD.S();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j115 = value;
                        j10 = j115;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j115, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j116 = value;
                        j10 = j116;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j116, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    composerD.v(-1684864799);
                } else {
                    composerD.v(-1684864798);
                    bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                }
                composerD.t();
                s1.b bVarE9 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                int i2118 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                int i2119 = i21 >> 6;
                composer2 = composerD;
                Modifier modifier11 = modifier2;
                f(z8, function1, modifier11, z12, mVar3, j11, jP, bVarE9, composer2, (57344 & i2119) | i2118 | (458752 & i2119) | (i2119 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function4;
                function7 = function5;
                modifier3 = modifier11;
                z11 = z12;
                mVar2 = mVar3;
                j8 = j11;
                j9 = jP;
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
                d3VarF.a(new Function2() { // from class: b1.b5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    i15 = i7 & 64;
                    if (i15 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.changed(mVar)) {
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
                            if (composerD.A(j6)) {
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
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i20 & 1)) {
                        composerD.S();
                        bVarE = null;
                        if ((i6 & 1) != 0) {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j117 = value;
                                j10 = j117;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j117, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        } else {
                            if (i19 != 0) {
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
                            if (i15 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i7 & 128) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i20 &= -29360129;
                            } else {
                                value = j6;
                            }
                            if ((i7 & 256) != 0) {
                                long j118 = value;
                                j10 = j118;
                                i21 = i20 & (-234881025);
                                jP = i0.p(j118, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                j10 = value;
                                jP = j7;
                                i21 = i20;
                            }
                            z12 = z9;
                            j11 = j10;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                        }
                        if (function4 == null) {
                            composerD.v(-1684864799);
                        } else {
                            composerD.v(-1684864798);
                            bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                        }
                        composerD.t();
                        s1.b bVarE10 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                        int i21111 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                        int i21112 = i21 >> 6;
                        composer2 = composerD;
                        Modifier modifier12 = modifier2;
                        f(z8, function1, modifier12, z12, mVar3, j11, jP, bVarE10, composer2, (57344 & i21112) | i21111 | (458752 & i21112) | (i21112 & 3670016), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function6 = function4;
                        function7 = function5;
                        modifier3 = modifier12;
                        z11 = z12;
                        mVar2 = mVar3;
                        j8 = j11;
                        j9 = jP;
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
                        d3VarF.a(new Function2() { // from class: b1.b5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.changed(mVar)) {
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
                        if (composerD.A(j6)) {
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
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i20 & 1)) {
                    composerD.S();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j119 = value;
                            j10 = j119;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j119, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1110 = value;
                            j10 = j1110;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j1110, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        composerD.v(-1684864799);
                    } else {
                        composerD.v(-1684864798);
                        bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    s1.b bVarE11 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                    int i21114 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                    int i21115 = i21 >> 6;
                    composer2 = composerD;
                    Modifier modifier13 = modifier2;
                    f(z8, function1, modifier13, z12, mVar3, j11, jP, bVarE11, composer2, (57344 & i21115) | i21114 | (458752 & i21115) | (i21115 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    modifier3 = modifier13;
                    z11 = z12;
                    mVar2 = mVar3;
                    j8 = j11;
                    j9 = jP;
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
                    d3VarF.a(new Function2() { // from class: b1.b5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(mVar)) {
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
                        if (composerD.A(j6)) {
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
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i20 & 1)) {
                    composerD.S();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1111 = value;
                            j10 = j1111;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j1111, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1112 = value;
                            j10 = j1112;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j1112, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        composerD.v(-1684864799);
                    } else {
                        composerD.v(-1684864798);
                        bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    s1.b bVarE12 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                    int i21117 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                    int i21118 = i21 >> 6;
                    composer2 = composerD;
                    Modifier modifier14 = modifier2;
                    f(z8, function1, modifier14, z12, mVar3, j11, jP, bVarE12, composer2, (57344 & i21118) | i21117 | (458752 & i21118) | (i21118 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    modifier3 = modifier14;
                    z11 = z12;
                    mVar2 = mVar3;
                    j8 = j11;
                    j9 = jP;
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
                    d3VarF.a(new Function2() { // from class: b1.b5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.changed(mVar)) {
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
                    if (composerD.A(j6)) {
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
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i20 & 1)) {
                composerD.S();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1113 = value;
                        j10 = j1113;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j1113, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1114 = value;
                        j10 = j1114;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j1114, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    composerD.v(-1684864799);
                } else {
                    composerD.v(-1684864798);
                    bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                }
                composerD.t();
                s1.b bVarE13 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                int i211110 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                int i211111 = i21 >> 6;
                composer2 = composerD;
                Modifier modifier15 = modifier2;
                f(z8, function1, modifier15, z12, mVar3, j11, jP, bVarE13, composer2, (57344 & i211111) | i211110 | (458752 & i211111) | (i211111 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function4;
                function7 = function5;
                modifier3 = modifier15;
                z11 = z12;
                mVar2 = mVar3;
                j8 = j11;
                j9 = jP;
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
                d3VarF.a(new Function2() { // from class: b1.b5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                i15 = i7 & 64;
                if (i15 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.changed(mVar)) {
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
                        if (composerD.A(j6)) {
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
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i20 & 1)) {
                    composerD.S();
                    bVarE = null;
                    if ((i6 & 1) != 0) {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1115 = value;
                            j10 = j1115;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j1115, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    } else {
                        if (i19 != 0) {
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
                        if (i15 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i7 & 128) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i20 &= -29360129;
                        } else {
                            value = j6;
                        }
                        if ((i7 & 256) != 0) {
                            long j1116 = value;
                            j10 = j1116;
                            i21 = i20 & (-234881025);
                            jP = i0.p(j1116, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            j10 = value;
                            jP = j7;
                            i21 = i20;
                        }
                        z12 = z9;
                        j11 = j10;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                    }
                    if (function4 == null) {
                        composerD.v(-1684864799);
                    } else {
                        composerD.v(-1684864798);
                        bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                    }
                    composerD.t();
                    s1.b bVarE14 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                    int i211113 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                    int i211114 = i21 >> 6;
                    composer2 = composerD;
                    Modifier modifier16 = modifier2;
                    f(z8, function1, modifier16, z12, mVar3, j11, jP, bVarE14, composer2, (57344 & i211114) | i211113 | (458752 & i211114) | (i211114 & 3670016), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function4;
                    function7 = function5;
                    modifier3 = modifier16;
                    z11 = z12;
                    mVar2 = mVar3;
                    j8 = j11;
                    j9 = jP;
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
                    d3VarF.a(new Function2() { // from class: b1.b5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.changed(mVar)) {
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
                    if (composerD.A(j6)) {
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
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i20 & 1)) {
                composerD.S();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1117 = value;
                        j10 = j1117;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j1117, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1118 = value;
                        j10 = j1118;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j1118, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    composerD.v(-1684864799);
                } else {
                    composerD.v(-1684864798);
                    bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                }
                composerD.t();
                s1.b bVarE15 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                int i211116 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                int i211117 = i21 >> 6;
                composer2 = composerD;
                Modifier modifier17 = modifier2;
                f(z8, function1, modifier17, z12, mVar3, j11, jP, bVarE15, composer2, (57344 & i211117) | i211116 | (458752 & i211117) | (i211117 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function4;
                function7 = function5;
                modifier3 = modifier17;
                z11 = z12;
                mVar2 = mVar3;
                j8 = j11;
                j9 = jP;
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
                d3VarF.a(new Function2() { // from class: b1.b5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
            i15 = i7 & 64;
            if (i15 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.changed(mVar)) {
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
                    if (composerD.A(j6)) {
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
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i20 & 1)) {
                composerD.S();
                bVarE = null;
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j1119 = value;
                        j10 = j1119;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j1119, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                } else {
                    if (i19 != 0) {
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
                    if (i15 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i7 & 128) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i20 &= -29360129;
                    } else {
                        value = j6;
                    }
                    if ((i7 & 256) != 0) {
                        long j11110 = value;
                        j10 = j11110;
                        i21 = i20 & (-234881025);
                        jP = i0.p(j11110, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        j10 = value;
                        jP = j7;
                        i21 = i20;
                    }
                    z12 = z9;
                    j11 = j10;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                }
                if (function4 == null) {
                    composerD.v(-1684864799);
                } else {
                    composerD.v(-1684864798);
                    bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
                }
                composerD.t();
                s1.b bVarE16 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
                int i211119 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
                int i2111110 = i21 >> 6;
                composer2 = composerD;
                Modifier modifier18 = modifier2;
                f(z8, function1, modifier18, z12, mVar3, j11, jP, bVarE16, composer2, (57344 & i2111110) | i211119 | (458752 & i2111110) | (i2111110 & 3670016), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function4;
                function7 = function5;
                modifier3 = modifier18;
                z11 = z12;
                mVar2 = mVar3;
                j8 = j11;
                j9 = jP;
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
                d3VarF.a(new Function2() { // from class: b1.b5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.changed(mVar)) {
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
                if (composerD.A(j6)) {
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
            z10 = true;
        } else {
            z10 = false;
        }
        if (composerD.g(z10, i20 & 1)) {
            composerD.S();
            bVarE = null;
            if ((i6 & 1) != 0) {
                if (i19 != 0) {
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
                if (i15 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if ((i7 & 128) != 0) {
                    value = ((i0) composerD.p(m0.a())).getValue();
                    i20 &= -29360129;
                } else {
                    value = j6;
                }
                if ((i7 & 256) != 0) {
                    long j11111 = value;
                    j10 = j11111;
                    i21 = i20 & (-234881025);
                    jP = i0.p(j11111, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    j10 = value;
                    jP = j7;
                    i21 = i20;
                }
                z12 = z9;
                j11 = j10;
            } else {
                if (i19 != 0) {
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
                if (i15 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                if ((i7 & 128) != 0) {
                    value = ((i0) composerD.p(m0.a())).getValue();
                    i20 &= -29360129;
                } else {
                    value = j6;
                }
                if ((i7 & 256) != 0) {
                    long j11112 = value;
                    j10 = j11112;
                    i21 = i20 & (-234881025);
                    jP = i0.p(j11112, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    j10 = value;
                    jP = j7;
                    i21 = i20;
                }
                z12 = z9;
                j11 = j10;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
            }
            if (function4 == null) {
                composerD.v(-1684864799);
            } else {
                composerD.v(-1684864798);
                bVarE = s1.v.e(1101313667, true, new c(function4), composerD, 54);
            }
            composerD.t();
            s1.b bVarE17 = s1.v.e(-1088373601, true, new a(bVarE, function5), composerD, 54);
            int i2111112 = (i21 & 14) | i17 | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168);
            int i2111113 = i21 >> 6;
            composer2 = composerD;
            Modifier modifier19 = modifier2;
            f(z8, function1, modifier19, z12, mVar3, j11, jP, bVarE17, composer2, (57344 & i2111113) | i2111112 | (458752 & i2111113) | (i2111113 & 3670016), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function4;
            function7 = function5;
            modifier3 = modifier19;
            z11 = z12;
            mVar2 = mVar3;
            j8 = j11;
            j9 = jP;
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
            d3VarF.a(new Function2() { // from class: b1.b5
                public final Object invoke(Object obj, Object obj2) {
                    return e5.l(z6, function0, modifier3, z11, function6, function7, mVar2, j8, j9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final void f(final boolean z6, final Function0<Unit> function0, Modifier modifier, boolean z7, m mVar, long j6, long j7, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        boolean z8;
        int i8;
        int i9;
        Modifier modifier2;
        int i10;
        int i11;
        boolean z9;
        int i12;
        int i13;
        m mVar2;
        int i14;
        long value;
        int i15;
        Function3<? super e0, ? super Composer, ? super Integer, Unit> function4;
        int i16;
        boolean z10;
        final Modifier modifier3;
        final boolean z11;
        final m mVar3;
        final long j8;
        final long j9;
        d3 d3VarF;
        long j10;
        int i17;
        long jP;
        m mVar4;
        int i18;
        Composer composerD = composer.D(-1847932236);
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
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            mVar2 = mVar;
                            if (composerD.changed(mVar2)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((196608 & i6) == 0) {
                            if ((i7 & 32) == 0) {
                                value = j6;
                                int i19 = composerD.A(value) ? 131072 : 65536;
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
                            if ((i7 & 64) == 0 || !composerD.A(j7)) {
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
                                if (composerD.R(function4)) {
                                    i16 = 8388608;
                                } else {
                                    i16 = 4194304;
                                }
                                i15 |= i16;
                            }
                            if ((i15 & 4793491) != 4793490) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (composerD.g(z10, i15 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0 || composerD.s()) {
                                    if (i9 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i11 != 0) {
                                        z9 = true;
                                    }
                                    if (i13 != 0) {
                                        mVar2 = null;
                                    }
                                    if ((i7 & 32) != 0) {
                                        value = ((i0) composerD.p(m0.a())).getValue();
                                        i15 &= -458753;
                                    }
                                    j10 = value;
                                    if ((i7 & 64) != 0) {
                                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                        i17 = i15 & (-3670017);
                                    } else {
                                        i17 = i15;
                                        jP = j7;
                                    }
                                    mVar4 = mVar2;
                                } else {
                                    composerD.r();
                                    if ((i7 & 32) != 0) {
                                        i15 &= -458753;
                                    }
                                    if ((i7 & 64) != 0) {
                                        i15 &= -3670017;
                                    }
                                    z9 = z9;
                                    j10 = value;
                                    i17 = i15;
                                    modifier2 = modifier2;
                                    mVar4 = mVar2;
                                    jP = j7;
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                                }
                                long j11 = j10;
                                int i21 = i17 >> 15;
                                i(j11, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j11, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 14) | 3072);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                j8 = j11;
                                mVar3 = mVar4;
                                j9 = jP;
                                modifier3 = modifier2;
                                z11 = z9;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                                z11 = z9;
                                mVar3 = mVar2;
                                j8 = value;
                                j9 = j7;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: b1.d5
                                    public final Object invoke(Object obj, Object obj2) {
                                        return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i15 |= 12582912;
                        function4 = function3;
                        if ((i15 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            } else {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j12 = j10;
                            int i22 = i17 >> 15;
                            i(j12, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j12, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i22 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i22 & 14) | 3072);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            j8 = j12;
                            mVar3 = mVar4;
                            j9 = jP;
                            modifier3 = modifier2;
                            z11 = z9;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z11 = z9;
                            mVar3 = mVar2;
                            j8 = value;
                            j9 = j7;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.d5
                                public final Object invoke(Object obj, Object obj2) {
                                    return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    mVar2 = mVar;
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (composerD.A(value)) {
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
                            if (composerD.R(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            } else {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j13 = j10;
                            int i24 = i17 >> 15;
                            i(j13, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j13, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i24 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i24 & 14) | 3072);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            j8 = j13;
                            mVar3 = mVar4;
                            j9 = jP;
                            modifier3 = modifier2;
                            z11 = z9;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z11 = z9;
                            mVar3 = mVar2;
                            j8 = value;
                            j9 = j7;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.d5
                                public final Object invoke(Object obj, Object obj2) {
                                    return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j14 = j10;
                        int i25 = i17 >> 15;
                        i(j14, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j14, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i25 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i25 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j14;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                z9 = z7;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (composerD.A(value)) {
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
                            if (composerD.R(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            } else {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j15 = j10;
                            int i27 = i17 >> 15;
                            i(j15, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j15, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i27 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i27 & 14) | 3072);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            j8 = j15;
                            mVar3 = mVar4;
                            j9 = jP;
                            modifier3 = modifier2;
                            z11 = z9;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z11 = z9;
                            mVar3 = mVar2;
                            j8 = value;
                            j9 = j7;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.d5
                                public final Object invoke(Object obj, Object obj2) {
                                    return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j16 = j10;
                        int i28 = i17 >> 15;
                        i(j16, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j16, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i28 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i28 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j16;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar2 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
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
                        if (composerD.R(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j17 = j10;
                        int i210 = i17 >> 15;
                        i(j17, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j17, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i210 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i210 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j17;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j18 = j10;
                    int i211 = i17 >> 15;
                    i(j18, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j18, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i211 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j18;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (composerD.A(value)) {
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
                            if (composerD.R(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            } else {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j19 = j10;
                            int i213 = i17 >> 15;
                            i(j19, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j19, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i213 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i213 & 14) | 3072);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            j8 = j19;
                            mVar3 = mVar4;
                            j9 = jP;
                            modifier3 = modifier2;
                            z11 = z9;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z11 = z9;
                            mVar3 = mVar2;
                            j8 = value;
                            j9 = j7;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.d5
                                public final Object invoke(Object obj, Object obj2) {
                                    return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j110 = j10;
                        int i214 = i17 >> 15;
                        i(j110, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j110, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i214 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i214 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j110;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar2 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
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
                        if (composerD.R(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j111 = j10;
                        int i216 = i17 >> 15;
                        i(j111, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j111, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i216 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i216 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j111;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j112 = j10;
                    int i217 = i17 >> 15;
                    i(j112, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j112, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i217 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i217 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j112;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z9 = z7;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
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
                        if (composerD.R(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j113 = j10;
                        int i219 = i17 >> 15;
                        i(j113, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j113, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i219 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i219 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j113;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j114 = j10;
                    int i2110 = i17 >> 15;
                    i(j114, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j114, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i2110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2110 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j114;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar2 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (composerD.A(value)) {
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
                    if (composerD.R(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j115 = j10;
                    int i2112 = i17 >> 15;
                    i(j115, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j115, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i2112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2112 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j115;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j116 = j10;
                int i2113 = i17 >> 15;
                i(j116, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j116, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i2113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2113 & 14) | 3072);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j8 = j116;
                mVar3 = mVar4;
                j9 = jP;
                modifier3 = modifier2;
                z11 = z9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                mVar3 = mVar2;
                j8 = value;
                j9 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.d5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar2 = mVar;
                        if (composerD.changed(mVar2)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            value = j6;
                            if (composerD.A(value)) {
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
                            if (composerD.R(function4)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i15 |= i16;
                        }
                        if ((i15 & 4793491) != 4793490) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i15 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            } else {
                                if (i9 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i13 != 0) {
                                    mVar2 = null;
                                }
                                if ((i7 & 32) != 0) {
                                    value = ((i0) composerD.p(m0.a())).getValue();
                                    i15 &= -458753;
                                }
                                j10 = value;
                                if ((i7 & 64) != 0) {
                                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    i17 = i15 & (-3670017);
                                } else {
                                    i17 = i15;
                                    jP = j7;
                                }
                                mVar4 = mVar2;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                            }
                            long j117 = j10;
                            int i2115 = i17 >> 15;
                            i(j117, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j117, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i2115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2115 & 14) | 3072);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            j8 = j117;
                            mVar3 = mVar4;
                            j9 = jP;
                            modifier3 = modifier2;
                            z11 = z9;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z11 = z9;
                            mVar3 = mVar2;
                            j8 = value;
                            j9 = j7;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: b1.d5
                                public final Object invoke(Object obj, Object obj2) {
                                    return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i15 |= 12582912;
                    function4 = function3;
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j118 = j10;
                        int i2116 = i17 >> 15;
                        i(j118, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j118, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i2116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2116 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j118;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar2 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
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
                        if (composerD.R(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j119 = j10;
                        int i2118 = i17 >> 15;
                        i(j119, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j119, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i2118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2118 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j119;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1110 = j10;
                    int i2119 = i17 >> 15;
                    i(j1110, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1110, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i2119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2119 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j1110;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z9 = z7;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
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
                        if (composerD.R(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j1111 = j10;
                        int i21111 = i17 >> 15;
                        i(j1111, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1111, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i21111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j1111;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1112 = j10;
                    int i21112 = i17 >> 15;
                    i(j1112, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1112, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i21112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21112 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j1112;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar2 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (composerD.A(value)) {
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
                    if (composerD.R(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1113 = j10;
                    int i21114 = i17 >> 15;
                    i(j1113, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1113, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i21114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21114 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j1113;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j1114 = j10;
                int i21115 = i17 >> 15;
                i(j1114, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1114, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i21115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21115 & 14) | 3072);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j8 = j1114;
                mVar3 = mVar4;
                j9 = jP;
                modifier3 = modifier2;
                z11 = z9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                mVar3 = mVar2;
                j8 = value;
                j9 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.d5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar2 = mVar;
                    if (composerD.changed(mVar2)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        value = j6;
                        if (composerD.A(value)) {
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
                        if (composerD.R(function4)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i15 |= i16;
                    }
                    if ((i15 & 4793491) != 4793490) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i15 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        } else {
                            if (i9 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                z9 = true;
                            }
                            if (i13 != 0) {
                                mVar2 = null;
                            }
                            if ((i7 & 32) != 0) {
                                value = ((i0) composerD.p(m0.a())).getValue();
                                i15 &= -458753;
                            }
                            j10 = value;
                            if ((i7 & 64) != 0) {
                                jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                i17 = i15 & (-3670017);
                            } else {
                                i17 = i15;
                                jP = j7;
                            }
                            mVar4 = mVar2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                        }
                        long j1115 = j10;
                        int i21117 = i17 >> 15;
                        i(j1115, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1115, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i21117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21117 & 14) | 3072);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        j8 = j1115;
                        mVar3 = mVar4;
                        j9 = jP;
                        modifier3 = modifier2;
                        z11 = z9;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z11 = z9;
                        mVar3 = mVar2;
                        j8 = value;
                        j9 = j7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: b1.d5
                            public final Object invoke(Object obj, Object obj2) {
                                return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= 12582912;
                function4 = function3;
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1116 = j10;
                    int i21118 = i17 >> 15;
                    i(j1116, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1116, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i21118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21118 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j1116;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar2 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (composerD.A(value)) {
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
                    if (composerD.R(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1117 = j10;
                    int i211110 = i17 >> 15;
                    i(j1117, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1117, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i211110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211110 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j1117;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j1118 = j10;
                int i211111 = i17 >> 15;
                i(j1118, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1118, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i211111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211111 & 14) | 3072);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j8 = j1118;
                mVar3 = mVar4;
                j9 = jP;
                modifier3 = modifier2;
                z11 = z9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                mVar3 = mVar2;
                j8 = value;
                j9 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.d5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z9 = z7;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                mVar2 = mVar;
                if (composerD.changed(mVar2)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    value = j6;
                    if (composerD.A(value)) {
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
                    if (composerD.R(function4)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i15 |= i16;
                }
                if ((i15 & 4793491) != 4793490) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i15 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    } else {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            z9 = true;
                        }
                        if (i13 != 0) {
                            mVar2 = null;
                        }
                        if ((i7 & 32) != 0) {
                            value = ((i0) composerD.p(m0.a())).getValue();
                            i15 &= -458753;
                        }
                        j10 = value;
                        if ((i7 & 64) != 0) {
                            jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i17 = i15 & (-3670017);
                        } else {
                            i17 = i15;
                            jP = j7;
                        }
                        mVar4 = mVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                    }
                    long j1119 = j10;
                    int i211113 = i17 >> 15;
                    i(j1119, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j1119, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i211113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211113 & 14) | 3072);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = j1119;
                    mVar3 = mVar4;
                    j9 = jP;
                    modifier3 = modifier2;
                    z11 = z9;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z11 = z9;
                    mVar3 = mVar2;
                    j8 = value;
                    j9 = j7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b1.d5
                        public final Object invoke(Object obj, Object obj2) {
                            return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 12582912;
            function4 = function3;
            if ((i15 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j11110 = j10;
                int i211114 = i17 >> 15;
                i(j11110, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j11110, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i211114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211114 & 14) | 3072);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j8 = j11110;
                mVar3 = mVar4;
                j9 = jP;
                modifier3 = modifier2;
                z11 = z9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                mVar3 = mVar2;
                j8 = value;
                j9 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.d5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar2 = mVar;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                value = j6;
                if (composerD.A(value)) {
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
                if (composerD.R(function4)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i15 |= i16;
            }
            if ((i15 & 4793491) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i15 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        z9 = true;
                    }
                    if (i13 != 0) {
                        mVar2 = null;
                    }
                    if ((i7 & 32) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i15 &= -458753;
                    }
                    j10 = value;
                    if ((i7 & 64) != 0) {
                        jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i17 = i15 & (-3670017);
                    } else {
                        i17 = i15;
                        jP = j7;
                    }
                    mVar4 = mVar2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                }
                long j11111 = j10;
                int i211116 = i17 >> 15;
                i(j11111, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j11111, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i211116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211116 & 14) | 3072);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j8 = j11111;
                mVar3 = mVar4;
                j9 = jP;
                modifier3 = modifier2;
                z11 = z9;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z11 = z9;
                mVar3 = mVar2;
                j8 = value;
                j9 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.d5
                    public final Object invoke(Object obj, Object obj2) {
                        return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 12582912;
        function4 = function3;
        if ((i15 & 4793491) != 4793490) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (composerD.g(z10, i15 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    z9 = true;
                }
                if (i13 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 32) != 0) {
                    value = ((i0) composerD.p(m0.a())).getValue();
                    i15 &= -458753;
                }
                j10 = value;
                if ((i7 & 64) != 0) {
                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i17 = i15 & (-3670017);
                } else {
                    i17 = i15;
                    jP = j7;
                }
                mVar4 = mVar2;
            } else {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    z9 = true;
                }
                if (i13 != 0) {
                    mVar2 = null;
                }
                if ((i7 & 32) != 0) {
                    value = ((i0) composerD.p(m0.a())).getValue();
                    i15 &= -458753;
                }
                j10 = value;
                if ((i7 & 64) != 0) {
                    jP = i0.p(j10, j0.f9263a.d(composerD, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i17 = i15 & (-3670017);
                } else {
                    i17 = i15;
                    jP = j7;
                }
                mVar4 = mVar2;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1847932236, i17, -1, "androidx.compose.material.Tab (Tab.kt:229)");
            }
            long j11112 = j10;
            int i211117 = i17 >> 15;
            i(j11112, jP, z6, s1.v.e(-652402312, true, new b(modifier2, z8, mVar4, k3.h(true, 0.0f, j11112, 2, null), z9, function0, function4), composerD, 54), composerD, ((i17 << 6) & 896) | (i211117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211117 & 14) | 3072);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j8 = j11112;
            mVar3 = mVar4;
            j9 = jP;
            modifier3 = modifier2;
            z11 = z9;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z11 = z9;
            mVar3 = mVar2;
            j8 = value;
            j9 = j7;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.d5
                public final Object invoke(Object obj, Object obj2) {
                    return e5.m(z6, function0, modifier3, z11, mVar3, j8, j9, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(1466813041);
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
                androidx.compose.runtime.d.Y(1466813041, i7, -1, "androidx.compose.material.TabBaselineLayout (Tab.kt:297)");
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
                composerD.v(-1044948645);
                Modifier modifierP = o2.p(androidx.compose.ui.layout.i.b(companion, "text"), f9131c, 0.0f, 2, null);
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
                composerD.v(-1044843896);
                composerD.t();
            }
            if (function3 != null) {
                composerD.v(-1044815097);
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
                composerD.v(-1044752632);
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
            d3VarF.a(new Function2() { // from class: b1.c5
                public final Object invoke(Object obj, Object obj2) {
                    return e5.h(function2, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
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
        Composer composerD = composer.D(-1841653376);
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
                androidx.compose.runtime.d.Y(-1841653376, i7, -1, "androidx.compose.material.TabTransition (Tab.kt:266)");
            }
            int i8 = i7 >> 6;
            h2 h2VarY = s2.y(Boolean.valueOf(z7), null, composerD, i8 & 14, 2);
            e eVar = e.f9148a;
            boolean zBooleanValue = ((Boolean) h2VarY.w()).booleanValue();
            composerD.v(90393475);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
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
            composerD.v(90393475);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            }
            long j9 = zBooleanValue2 ? j6 : j7;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            i0 i0VarL = i0.l(j9);
            boolean zBooleanValue3 = ((Boolean) h2VarY.w()).booleanValue();
            composerD.v(90393475);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            }
            long j10 = zBooleanValue3 ? j6 : j7;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            n3 n3VarT = s2.t(h2VarY, i0VarL, i0.l(j10), (h0) eVar.invoke(h2VarY.u(), composerD, 0), v2Var, "ColorAnimation", composerD, 0);
            p008k1.b0.d(new p008k1.h2[]{m0.a().d(i0.l(i0.p(j(n3VarT), 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), l0.c().d(Float.valueOf(i0.s(j(n3VarT))))}, function2, composerD, p008k1.h2.f19058i | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.a5
                public final Object invoke(Object obj, Object obj2) {
                    return e5.k(j6, j7, z7, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit l(boolean z6, Function0 function0, Modifier modifier, boolean z7, Function2 function2, Function2 function3, m mVar, long j6, long j7, int i6, int i7, Composer composer, int i8) {
        e(z6, function0, modifier, z7, function2, function3, mVar, j6, j7, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z6, Function0 function0, Modifier modifier, boolean z7, m mVar, long j6, long j7, Function3 function3, int i6, int i7, Composer composer, int i8) {
        f(z6, function0, modifier, z7, mVar, j6, j7, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(v.a aVar, u3.d dVar, v vVar, v vVar2, int i6, int i7, int i8, int i9) {
        int iO1 = dVar.o1(i8 == i9 ? f9132d : f9133e) + dVar.o1(j5.f9288a.g());
        int height = (vVar2.getHeight() + dVar.Z1(f9134f)) - i8;
        int i10 = (i7 - i9) - iO1;
        v.a.R(aVar, vVar, (i6 - vVar.getWidth()) / 2, i10, 0.0f, 4, null);
        v.a.R(aVar, vVar2, (i6 - vVar2.getWidth()) / 2, i10 - height, 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(v.a aVar, v vVar, int i6) {
        v.a.R(aVar, vVar, 0, (i6 - vVar.getHeight()) / 2, 0.0f, 4, null);
    }
}
