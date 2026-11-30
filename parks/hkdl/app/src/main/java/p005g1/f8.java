package p005g1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v1;
import androidx.compose.foundation.v2;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import com.baidu.location.LocationConst;
import e0.m;
import j1.a0;
import j1.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.n3;
import p008k1.o1;
import p008k1.q3;
import u2.d0;
import u3.h;
import y1.e;
import z.a1;
import z.h0;
import z.h2;
import z.o;
import z.p3;
import z.s2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a~\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001au\u0010&\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0001¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010+\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0000¢\u0006\u0004\b+\u0010,\"\u001a\u00101\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.\"\u0014\u00105\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.\"\u001a\u00107\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b6\u00100\"\u0014\u00109\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010.\"\u0014\u0010;\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010.¨\u0006?²\u0006\f\u0010=\u001a\u00020<8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020<8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lz/a1;", "", "expandedState", "Lk1/o1;", "Landroidx/compose/ui/graphics/f2;", "transformOriginState", "Landroidx/compose/foundation/v2;", "scrollState", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "Lu3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Landroidx/compose/ui/Modifier;Lz/a1;Lk1/o1;Landroidx/compose/foundation/v2;Landroidx/compose/ui/graphics/x1;JFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Lg1/b8;", "colors", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "Le0/m;", "interactionSource", "i", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLg1/b8;Landroidx/compose/foundation/layout/r2;Le0/m;Landroidx/compose/runtime/Composer;I)V", "Lu3/p;", "anchorBounds", "menuBounds", "l", "(Lu3/p;Lu3/p;)J", "a", "F", "n", "()F", "MenuVerticalMargin", "b", "MenuListItemContainerHeight", "c", "DropdownMenuItemHorizontalPadding", "m", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1925#2:536\n1923#2:537\n1832#2,7:538\n1925#2:545\n1923#2:546\n1832#2,7:547\n75#3:554\n1282#4,6:555\n99#5:561\n96#5,9:562\n106#5:601\n79#6,6:571\n86#6,3:586\n89#6,2:595\n93#6:600\n347#7,9:577\n356#7,3:597\n4206#8,6:589\n85#9:602\n85#9:603\n113#10:604\n113#10:605\n113#10:606\n113#10:607\n113#10:608\n113#10:609\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n*L\n377#1:536\n377#1:537\n377#1:538,7\n382#1:545\n382#1:546\n382#1:547,7\n386#1:554\n389#1:555,6\n430#1:561\n430#1:562,9\n430#1:601\n430#1:571,6\n430#1:586,3\n430#1:595,2\n430#1:600\n430#1:577,9\n430#1:597,3\n430#1:589,6\n377#1:602\n382#1:603\n523#1:604\n524#1:605\n525#1:606\n526#1:607\n527#1:608\n528#1:609\n*E\n"})
public final class f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13246c = h.h(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13247d = h.h(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f13248e = h.h(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f13249f = h.h(280);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n87#2:536\n84#2,9:537\n94#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n*L\n407#1:536\n407#1:537,9\n407#1:576\n407#1:546,6\n407#1:561,3\n407#1:570,2\n407#1:575\n407#1:552,9\n407#1:572,3\n407#1:564,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f13250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v2 f13251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f13252c;

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, v2 v2Var, Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f13250a = modifier;
            this.f13251b = v2Var;
            this.f13252c = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1463404422, i6, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:406)");
            }
            Modifier modifierI = k2.i(t1.b(o2.p(this.f13250a, 0.0f, f8.m(), 1, null), v1.Max), this.f13251b, false, null, false, 14, null);
            Function3<e0, Composer, Integer, Unit> function3 = this.f13252c;
            d0 d0VarA = b0.a(i.f3440a.k(), e.INSTANCE.k(), composer, 0);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierI);
            w2.g.Companion aVar = w2.g.INSTANCE;
            Function0<w2.g> function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2<w2.g, Integer, Unit> function2B = aVar.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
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
    static final class b implements Function3<h2.b<Boolean>, Composer, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f13253a;

        b(h0<Float> h0Var) {
            this.f13253a = h0Var;
        }

        public final h0<Float> a(h2.b<Boolean> bVar, Composer composer, int i6) {
            composer.v(2839488);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2839488, i6, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:381)");
            }
            h0<Float> h0Var = this.f13253a;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return h0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<h2.b<Boolean>, Composer, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f13254a;

        c(h0<Float> h0Var) {
            this.f13254a = h0Var;
        }

        public final h0<Float> a(h2.b<Boolean> bVar, Composer composer, int i6) {
            composer.v(-745957716);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-745957716, i6, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:376)");
            }
            h0<Float> h0Var = this.f13254a;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return h0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b8 f13256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f13257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e3 f13259e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13260f;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n70#2:536\n67#2,9:537\n77#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$1\n*L\n455#1:536\n455#1:537,9\n455#1:576\n455#1:546,6\n455#1:561,3\n455#1:570,2\n455#1:575\n455#1:552,9\n455#1:572,3\n455#1:564,6\n*E\n"})
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13261a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f13261a = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1241781204, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:454)");
                }
                Modifier modifierB = g3.b(Modifier.INSTANCE, y.f18383a.i(), 0.0f, 2, null);
                Function2<Composer, Integer, Unit> function2 = this.f13261a;
                d0 d0VarI = p.i(e.INSTANCE.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierB);
                w2.g.Companion aVar = w2.g.INSTANCE;
                Function0<w2.g> function0A = aVar.a();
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
                q3.b(composerA, d0VarI, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                Function2<w2.g, Integer, Unit> function2B = aVar.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                v vVar = v.f3649a;
                function2.invoke(composer, 0);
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
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n113#2:536\n113#2:537\n70#3:538\n67#3,9:539\n77#3:578\n79#4,6:548\n86#4,3:563\n89#4,2:572\n93#4:577\n347#5,9:554\n356#5,3:574\n4206#6,6:566\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$2\n*L\n468#1:536\n474#1:537\n461#1:538\n461#1:539,9\n461#1:578\n461#1:548,6\n461#1:563,3\n461#1:572,2\n461#1:577\n461#1:554,9\n461#1:574,3\n461#1:566,6\n*E\n"})
        static final class b implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e3 f13262a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13263b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13264c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13265d;

            /* JADX WARN: Multi-variable type inference failed */
            b(e3 e3Var, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4) {
                this.f13262a = e3Var;
                this.f13263b = function2;
                this.f13264c = function3;
                this.f13265d = function4;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-893579015, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:460)");
                }
                Modifier modifierR = o2.r(e3.c(this.f13262a, Modifier.INSTANCE, 1.0f, false, 2, null), this.f13263b != null ? f8.f13246c : h.h(0), 0.0f, this.f13264c != null ? f8.f13246c : h.h(0), 0.0f, 10, null);
                Function2<Composer, Integer, Unit> function2 = this.f13265d;
                d0 d0VarI = p.i(e.INSTANCE.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierR);
                w2.g.Companion aVar = w2.g.INSTANCE;
                Function0<w2.g> function0A = aVar.a();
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
                q3.b(composerA, d0VarI, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                Function2<w2.g, Integer, Unit> function2B = aVar.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                v vVar = v.f3649a;
                function2.invoke(composer, 0);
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
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n70#2:536\n67#2,9:537\n77#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$3\n*L\n485#1:536\n485#1:537,9\n485#1:576\n485#1:546,6\n485#1:561,3\n485#1:570,2\n485#1:575\n485#1:552,9\n485#1:572,3\n485#1:564,6\n*E\n"})
        static final class c implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13266a;

            /* JADX WARN: Multi-variable type inference failed */
            c(Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f13266a = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-782441013, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:484)");
                }
                Modifier modifierB = g3.b(Modifier.INSTANCE, y.f18383a.k(), 0.0f, 2, null);
                Function2<Composer, Integer, Unit> function2 = this.f13266a;
                d0 d0VarI = p.i(e.INSTANCE.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierB);
                w2.g.Companion aVar = w2.g.INSTANCE;
                Function0<w2.g> function0A = aVar.a();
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
                q3.b(composerA, d0VarI, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                Function2<w2.g, Integer, Unit> function2B = aVar.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                v vVar = v.f3649a;
                function2.invoke(composer, 0);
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

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Composer, ? super Integer, Unit> function2, b8 b8Var, boolean z6, Function2<? super Composer, ? super Integer, Unit> function3, e3 e3Var, Function2<? super Composer, ? super Integer, Unit> function4) {
            this.f13255a = function2;
            this.f13256b = b8Var;
            this.f13257c = z6;
            this.f13258d = function3;
            this.f13259e = e3Var;
            this.f13260f = function4;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(865999929, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:450)");
            }
            if (this.f13255a != null) {
                composer.v(-864613220);
                p008k1.b0.c(n2.a().d(i0.l(this.f13256b.a(this.f13257c))), s1.v.e(1241781204, true, new a(this.f13255a), composer, 54), composer, p008k1.h2.f19058i | 48);
                composer.t();
            } else {
                composer.v(-864293207);
                composer.t();
            }
            p008k1.h2<i0> h2VarD = n2.a().d(i0.l(this.f13256b.b(this.f13257c)));
            s1.b bVarE = s1.v.e(-893579015, true, new b(this.f13259e, this.f13255a, this.f13258d, this.f13260f), composer, 54);
            int i7 = p008k1.h2.f19058i;
            p008k1.b0.c(h2VarD, bVarE, composer, i7 | 48);
            if (this.f13258d != null) {
                composer.v(-863394951);
                p008k1.b0.c(n2.a().d(i0.l(this.f13256b.c(this.f13257c))), s1.v.e(-782441013, true, new c(this.f13258d), composer, 54), composer, i7 | 48);
                composer.t();
            } else {
                composer.v(-863072055);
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

    static {
        float f6 = 48;
        f13244a = h.h(f6);
        f13245b = h.h(f6);
    }

    public static final void d(final Modifier modifier, final a1<Boolean> a1Var, final o1<f2> o1Var, final v2 v2Var, final x1 x1Var, final long j6, final float f6, final float f7, final BorderStroke borderStroke, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composer2;
        boolean z6;
        Object obj;
        int i8;
        Composer composerD = composer.D(848986741);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? composerD.changed(a1Var) : composerD.R(a1Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(o1Var) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(v2Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.changed(x1Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.A(j6) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i7 |= composerD.x(f6) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i7 |= composerD.x(f7) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i7 |= composerD.changed(borderStroke) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i7 |= composerD.R(function3) ? 536870912 : 268435456;
        }
        if (composerD.g((i7 & 306783379) != 306783378, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(848986741, i7, -1, "androidx.compose.material3.DropdownMenuContent (Menu.kt:369)");
            }
            h2 h2VarZ = s2.z(a1Var, "DropDownMenu", composerD, a1.f24045d | 48 | ((i7 >> 3) & 14), 0);
            h0 h0VarB = n9.b(a0.FastSpatial, composerD, 6);
            h0 h0VarB2 = n9.b(a0.FastEffects, composerD, 6);
            c cVar = new c(h0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            z.v2<Float, o> v2VarO = p3.O(floatCompanionObject);
            boolean zBooleanValue = ((Boolean) h2VarZ.p()).booleanValue();
            composerD.v(143964305);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f8 = zBooleanValue ? 1.0f : 0.8f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            Float fValueOf = Float.valueOf(f8);
            boolean zBooleanValue2 = ((Boolean) h2VarZ.w()).booleanValue();
            composerD.v(143964305);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f9 = zBooleanValue2 ? 1.0f : 0.8f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            final n3 n3VarT = s2.t(h2VarZ, fValueOf, Float.valueOf(f9), (h0) cVar.invoke(h2VarZ.u(), composerD, 0), v2VarO, "FloatAnimation", composerD, 0);
            b bVar = new b(h0VarB2);
            z.v2<Float, o> v2VarO2 = p3.O(floatCompanionObject);
            boolean zBooleanValue3 = ((Boolean) h2VarZ.p()).booleanValue();
            composerD.v(892761509);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            }
            float f10 = zBooleanValue3 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            Float fValueOf2 = Float.valueOf(f10);
            boolean zBooleanValue4 = ((Boolean) h2VarZ.w()).booleanValue();
            composerD.v(892761509);
            if (androidx.compose.runtime.d.P()) {
                z6 = false;
                androidx.compose.runtime.d.Y(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            } else {
                z6 = false;
            }
            float f11 = zBooleanValue4 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composerD.t();
            boolean z7 = z6;
            final n3 n3VarT2 = s2.t(h2VarZ, fValueOf2, Float.valueOf(f11), (h0) bVar.invoke(h2VarZ.u(), composerD, 0), v2VarO2, "FloatAnimation", composerD, 0);
            final boolean zBooleanValue5 = ((Boolean) composerD.p(androidx.compose.ui.platform.x1.a())).booleanValue();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zW = composerD.w(zBooleanValue5) | composerD.changed(n3VarT) | (((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32 || ((i7 & 64) != 0 && composerD.R(a1Var))) ? true : z7) | composerD.changed(n3VarT2);
            if ((i7 & 896) == 256) {
                z7 = true;
            }
            boolean z8 = zW | z7;
            Object objO = composerD.O();
            if (z8 || objO == Composer.INSTANCE.a()) {
                i8 = i7;
                obj = new Function1() { // from class: g1.c8
                    public final Object invoke(Object obj2) {
                        return f8.g(zBooleanValue5, a1Var, o1Var, n3VarT, n3VarT2, (x0) obj2);
                    }
                };
                composerD.I(obj);
            } else {
                obj = objO;
                i8 = i7;
            }
            int i9 = i8 >> 9;
            int i10 = i8 >> 6;
            pd.c(w0.a(companion, (Function1) obj), x1Var, j6, 0L, f6, f7, borderStroke, s1.v.e(-1463404422, true, new a(modifier, v2Var, function3), composerD, 54), composerD, (i9 & 896) | (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 12582912 | (57344 & i10) | (458752 & i10) | (i10 & 3670016), 8);
            composer2 = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.d8
                public final Object invoke(Object obj2, Object obj3) {
                    return f8.h(modifier, a1Var, o1Var, v2Var, x1Var, j6, f6, f7, borderStroke, function3, i6, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final float e(n3<Float> n3Var) {
        return n3Var.getValue().floatValue();
    }

    private static final float f(n3<Float> n3Var) {
        return n3Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z6, a1 a1Var, o1 o1Var, n3 n3Var, n3 n3Var2, x0 x0Var) {
        float fE;
        float fE2 = 0.8f;
        float f6 = 1.0f;
        if (z6) {
            fE = ((Boolean) a1Var.b()).booleanValue() ? 1.0f : 0.8f;
        } else {
            fE = e(n3Var);
        }
        x0Var.z(fE);
        if (!z6) {
            fE2 = e(n3Var);
        } else if (((Boolean) a1Var.b()).booleanValue()) {
            fE2 = 1.0f;
        }
        x0Var.E(fE2);
        if (!z6) {
            f6 = f(n3Var2);
        } else if (!((Boolean) a1Var.b()).booleanValue()) {
            f6 = 0.0f;
        }
        x0Var.c(f6);
        x0Var.c0(((f2) o1Var.getValue()).getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Modifier modifier, a1 a1Var, o1 o1Var, v2 v2Var, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3 function3, int i6, Composer composer, int i7) {
        d(modifier, a1Var, o1Var, v2Var, x1Var, j6, f6, f7, borderStroke, function3, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void i(final Function2<? super Composer, ? super Integer, Unit> function2, final Function0<Unit> function0, final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final boolean z6, final b8 b8Var, final r2 r2Var, final m mVar, Composer composer, final int i6) {
        Function2<? super Composer, ? super Integer, Unit> function5;
        int i7;
        Function0<Unit> function1;
        Function2<? super Composer, ? super Integer, Unit> function6;
        Function2<? super Composer, ? super Integer, Unit> function7;
        b8 b8Var2;
        m mVar2;
        Composer composerD = composer.D(-1325192924);
        if ((i6 & 6) == 0) {
            function5 = function2;
            i7 = (composerD.R(function5) ? 4 : 2) | i6;
        } else {
            function5 = function2;
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            function1 = function0;
            i7 |= composerD.R(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            function6 = function3;
            i7 |= composerD.R(function6) ? 2048 : 1024;
        } else {
            function6 = function3;
        }
        if ((i6 & 24576) == 0) {
            function7 = function4;
            i7 |= composerD.R(function7) ? 16384 : 8192;
        } else {
            function7 = function4;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.w(z6) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            b8Var2 = b8Var;
            i7 |= composerD.changed(b8Var2) ? 1048576 : 524288;
        } else {
            b8Var2 = b8Var;
        }
        if ((12582912 & i6) == 0) {
            i7 |= composerD.changed(r2Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            mVar2 = mVar;
            i7 |= composerD.changed(mVar2) ? 67108864 : 33554432;
        } else {
            mVar2 = mVar;
        }
        if (composerD.g((38347923 & i7) != 38347922, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1325192924, i7, -1, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:428)");
            }
            Modifier modifierL = o2.l(g3.v(g3.h(z.f(modifier, mVar2, wa.e(true, 0.0f, 0L, 6, null), z6, null, null, function1, 24, null), 0.0f, 1, null), f13248e, f13245b, f13249f, 0.0f, 8, null), r2Var);
            d0 d0VarB = b3.b(i.f3440a.j(), e.INSTANCE.i(), composerD, 48);
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierL);
            w2.g.Companion aVar = w2.g.INSTANCE;
            Function0<w2.g> function0A = aVar.a();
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
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2<w2.g, Integer, Unit> function2B = aVar.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            b8 b8Var3 = b8Var2;
            Function2<? super Composer, ? super Integer, Unit> function8 = function6;
            af.e(u7.f14993a.e(composerD, 6).getLabelLarge(), s1.v.e(865999929, true, new d(function8, b8Var3, z6, function7, f3.f3382a, function5), composerD, 54), composerD, 48);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.e8
                public final Object invoke(Object obj, Object obj2) {
                    return f8.j(function2, function0, modifier, function3, function4, z6, b8Var, r2Var, mVar, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, Function0 function0, Modifier modifier, Function2 function3, Function2 function4, boolean z6, b8 b8Var, r2 r2Var, m mVar, int i6, Composer composer, int i7) {
        i(function2, function0, modifier, function3, function4, z6, b8Var, r2Var, mVar, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static final long l(u3.p pVar, u3.p pVar2) {
        float fMax;
        float fMax2 = 1.0f;
        if (pVar2.getLeft() >= pVar.getRight()) {
            fMax = 0.0f;
        } else if (pVar2.getRight() <= pVar.getLeft()) {
            fMax = 1.0f;
        } else if (pVar2.k() == 0) {
            fMax = 0.0f;
        } else {
            fMax = (((Math.max(pVar.getLeft(), pVar2.getLeft()) + Math.min(pVar.getRight(), pVar2.getRight())) / 2) - pVar2.getLeft()) / pVar2.k();
        }
        if (pVar2.getTop() >= pVar.getBottom()) {
            fMax2 = 0.0f;
        } else if (pVar2.getBottom() > pVar.getTop()) {
            if (pVar2.f() == 0) {
                fMax2 = 0.0f;
            } else {
                fMax2 = (((Math.max(pVar.getTop(), pVar2.getTop()) + Math.min(pVar.getBottom(), pVar2.getBottom())) / 2) - pVar2.getTop()) / pVar2.f();
            }
        }
        return g2.a(fMax, fMax2);
    }

    public static final float m() {
        return f13247d;
    }

    public static final float n() {
        return f13244a;
    }
}
