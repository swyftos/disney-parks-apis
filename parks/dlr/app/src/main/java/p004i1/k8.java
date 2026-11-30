package p004i1;

import a0.a1;
import a0.h0;
import a0.i2;
import a0.o;
import a0.q3;
import a0.t2;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.foundation.w2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import m1.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.d0;
import x3.h;
import x3.p;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a~\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001au\u0010&\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0001¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010+\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0000¢\u0006\u0004\b+\u0010,\"\u001a\u00101\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.\"\u0014\u00105\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.\"\u001a\u00107\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b6\u00100\"\u0014\u00109\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010.\"\u0014\u0010;\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010.¨\u0006?²\u0006\f\u0010=\u001a\u00020<8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020<8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "La0/a1;", "", "expandedState", "Ln1/b2;", "Landroidx/compose/ui/graphics/f2;", "transformOriginState", "Landroidx/compose/foundation/w2;", "scrollState", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "Lx3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Landroidx/compose/ui/e;La0/a1;Ln1/b2;Landroidx/compose/foundation/w2;Landroidx/compose/ui/graphics/x1;JFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Lkotlin/Function0;", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Li1/g8;", "colors", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lf0/m;", "interactionSource", "i", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLi1/g8;Landroidx/compose/foundation/layout/s2;Lf0/m;Ln1/m;I)V", "Lx3/p;", "anchorBounds", "menuBounds", "l", "(Lx3/p;Lx3/p;)J", "a", "F", "n", "()F", "MenuVerticalMargin", "b", "MenuListItemContainerHeight", "c", "DropdownMenuItemHorizontalPadding", "m", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1925#2:536\n1923#2:537\n1832#2,7:538\n1925#2:545\n1923#2:546\n1832#2,7:547\n75#3:554\n1282#4,6:555\n99#5:561\n96#5,9:562\n106#5:601\n79#6,6:571\n86#6,3:586\n89#6,2:595\n93#6:600\n347#7,9:577\n356#7,3:597\n4206#8,6:589\n85#9:602\n85#9:603\n113#10:604\n113#10:605\n113#10:606\n113#10:607\n113#10:608\n113#10:609\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n*L\n377#1:536\n377#1:537\n377#1:538,7\n382#1:545\n382#1:546\n382#1:547,7\n386#1:554\n389#1:555,6\n430#1:561\n430#1:562,9\n430#1:601\n430#1:571,6\n430#1:586,3\n430#1:595,2\n430#1:600\n430#1:577,9\n430#1:597,3\n430#1:589,6\n377#1:602\n382#1:603\n523#1:604\n524#1:605\n525#1:606\n526#1:607\n527#1:608\n528#1:609\n*E\n"})
public final class k8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14022c = h.h(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f14023d = h.h(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f14024e = h.h(112);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f14025f = h.h(280);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n87#2:536\n84#2,9:537\n94#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuContent$2\n*L\n407#1:536\n407#1:537,9\n407#1:576\n407#1:546,6\n407#1:561,3\n407#1:570,2\n407#1:575\n407#1:552,9\n407#1:572,3\n407#1:564,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f14026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w2 f14027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<f0, m, Integer, Unit> f14028c;

        /* JADX WARN: Multi-variable type inference failed */
        a(e eVar, w2 w2Var, Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            this.f14026a = eVar;
            this.f14027b = w2Var;
            this.f14028c = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1463404422, i6, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:406)");
            }
            e eVarI = l2.i(u1.b(p2.p(this.f14026a, 0.0f, k8.m(), 1, null), w1.Max), this.f14027b, false, null, false, 14, null);
            Function3<f0, m, Integer, Unit> function3 = this.f14028c;
            d0 d0VarA = c0.a(j.f3637a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, eVarI);
            g.Companion aVar = g.INSTANCE;
            Function0<g> function0A = aVar.a();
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
            z4.b(mVarA, d0VarA, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2<g, Integer, Unit> function2B = aVar.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            function3.invoke(g0.f3571a, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<i2.b<Boolean>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f14029a;

        b(h0<Float> h0Var) {
            this.f14029a = h0Var;
        }

        public final h0<Float> a(i2.b<Boolean> bVar, m mVar, int i6) {
            mVar.s(2839488);
            if (w.P()) {
                w.Y(2839488, i6, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:381)");
            }
            h0<Float> h0Var = this.f14029a;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return h0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<i2.b<Boolean>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f14030a;

        c(h0<Float> h0Var) {
            this.f14030a = h0Var;
        }

        public final h0<Float> a(i2.b<Boolean> bVar, m mVar, int i6) {
            mVar.s(-745957716);
            if (w.P()) {
                w.Y(-745957716, i6, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:376)");
            }
            h0<Float> h0Var = this.f14030a;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return h0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g8 f14032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f3 f14035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14036f;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n70#2:536\n67#2,9:537\n77#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$1\n*L\n455#1:536\n455#1:537,9\n455#1:576\n455#1:546,6\n455#1:561,3\n455#1:570,2\n455#1:575\n455#1:552,9\n455#1:572,3\n455#1:564,6\n*E\n"})
        static final class a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f14037a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super m, ? super Integer, Unit> function2) {
                this.f14037a = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(1241781204, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:454)");
                }
                e eVarB = i3.b(e.INSTANCE, z.f19084a.i(), 0.0f, 2, null);
                Function2<m, Integer, Unit> function2 = this.f14037a;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarB);
                g.Companion aVar = g.INSTANCE;
                Function0<g> function0A = aVar.a();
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
                z4.b(mVarA, d0VarI, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                Function2<g, Integer, Unit> function2B = aVar.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVar, 0);
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n113#2:536\n113#2:537\n70#3:538\n67#3,9:539\n77#3:578\n79#4,6:548\n86#4,3:563\n89#4,2:572\n93#4:577\n347#5,9:554\n356#5,3:574\n4206#6,6:566\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$2\n*L\n468#1:536\n474#1:537\n461#1:538\n461#1:539,9\n461#1:578\n461#1:548,6\n461#1:563,3\n461#1:572,2\n461#1:577\n461#1:554,9\n461#1:574,3\n461#1:566,6\n*E\n"})
        static final class b implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f3 f14038a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f14039b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f14040c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f14041d;

            /* JADX WARN: Multi-variable type inference failed */
            b(f3 f3Var, Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, Function2<? super m, ? super Integer, Unit> function4) {
                this.f14038a = f3Var;
                this.f14039b = function2;
                this.f14040c = function3;
                this.f14041d = function4;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-893579015, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:460)");
                }
                e eVarR = p2.r(f3.d(this.f14038a, e.INSTANCE, 1.0f, false, 2, null), this.f14039b != null ? k8.f14022c : h.h(0), 0.0f, this.f14040c != null ? k8.f14022c : h.h(0), 0.0f, 10, null);
                Function2<m, Integer, Unit> function2 = this.f14041d;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
                g.Companion aVar = g.INSTANCE;
                Function0<g> function0A = aVar.a();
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
                z4.b(mVarA, d0VarI, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                Function2<g, Integer, Unit> function2B = aVar.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVar, 0);
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,535:1\n70#2:536\n67#2,9:537\n77#2:576\n79#3,6:546\n86#3,3:561\n89#3,2:570\n93#3:575\n347#4,9:552\n356#4,3:572\n4206#5,6:564\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt$DropdownMenuItemContent$1$1$3\n*L\n485#1:536\n485#1:537,9\n485#1:576\n485#1:546,6\n485#1:561,3\n485#1:570,2\n485#1:575\n485#1:552,9\n485#1:572,3\n485#1:564,6\n*E\n"})
        static final class c implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f14042a;

            /* JADX WARN: Multi-variable type inference failed */
            c(Function2<? super m, ? super Integer, Unit> function2) {
                this.f14042a = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-782441013, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:484)");
                }
                e eVarB = i3.b(e.INSTANCE, z.f19084a.k(), 0.0f, 2, null);
                Function2<m, Integer, Unit> function2 = this.f14042a;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarB);
                g.Companion aVar = g.INSTANCE;
                Function0<g> function0A = aVar.a();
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
                z4.b(mVarA, d0VarI, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                Function2<g, Integer, Unit> function2B = aVar.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVar, 0);
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super m, ? super Integer, Unit> function2, g8 g8Var, boolean z5, Function2<? super m, ? super Integer, Unit> function3, f3 f3Var, Function2<? super m, ? super Integer, Unit> function4) {
            this.f14031a = function2;
            this.f14032b = g8Var;
            this.f14033c = z5;
            this.f14034d = function3;
            this.f14035e = f3Var;
            this.f14036f = function4;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(865999929, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:450)");
            }
            if (this.f14031a != null) {
                mVar.s(-864613220);
                p008n1.h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(this.f14032b.a(this.f14033c))), v.e(1241781204, true, new a(this.f14031a), mVar, 54), mVar, x2.f19849i | 48);
                mVar.q();
            } else {
                mVar.s(-864293207);
                mVar.q();
            }
            x2<androidx.compose.ui.graphics.i0> x2VarD = r2.a().d(androidx.compose.ui.graphics.i0.m(this.f14032b.b(this.f14033c)));
            v1.b bVarE = v.e(-893579015, true, new b(this.f14035e, this.f14031a, this.f14034d, this.f14036f), mVar, 54);
            int i7 = x2.f19849i;
            p008n1.h0.c(x2VarD, bVarE, mVar, i7 | 48);
            if (this.f14034d != null) {
                mVar.s(-863394951);
                p008n1.h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(this.f14032b.c(this.f14033c))), v.e(-782441013, true, new c(this.f14034d), mVar, 54), mVar, i7 | 48);
                mVar.q();
            } else {
                mVar.s(-863072055);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f6 = 48;
        f14020a = h.h(f6);
        f14021b = h.h(f6);
    }

    public static final void d(@NotNull final e eVar, @NotNull final a1<Boolean> a1Var, @NotNull final b2<f2> b2Var, @NotNull final w2 w2Var, @NotNull final x1 x1Var, final long j6, final float f6, final float f7, @Nullable final BorderStroke borderStroke, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6) {
        int i7;
        m mVar2;
        boolean z5;
        Object obj;
        int i8;
        m mVarA = mVar.A(848986741);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? mVarA.changed(a1Var) : mVarA.P(a1Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(b2Var) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(w2Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.changed(x1Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.x(j6) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i7 |= mVarA.u(f6) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i7 |= mVarA.u(f7) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i7 |= mVarA.changed(borderStroke) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i7 |= mVarA.P(function3) ? 536870912 : 268435456;
        }
        if (mVarA.e((i7 & 306783379) != 306783378, i7 & 1)) {
            if (w.P()) {
                w.Y(848986741, i7, -1, "androidx.compose.material3.DropdownMenuContent (Menu.kt:369)");
            }
            i2 i2VarY = t2.y(a1Var, "DropDownMenu", mVarA, a1.f10d | 48 | ((i7 >> 3) & 14), 0);
            h0 h0VarB = s9.b(b0.FastSpatial, mVarA, 6);
            h0 h0VarB2 = s9.b(b0.FastEffects, mVarA, 6);
            c cVar = new c(h0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            a0.w2<Float, o> w2VarO = q3.O(floatCompanionObject);
            boolean zBooleanValue = ((Boolean) i2VarY.p()).booleanValue();
            mVarA.s(143964305);
            if (w.P()) {
                w.Y(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f8 = zBooleanValue ? 1.0f : 0.8f;
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf = Float.valueOf(f8);
            boolean zBooleanValue2 = ((Boolean) i2VarY.w()).booleanValue();
            mVarA.s(143964305);
            if (w.P()) {
                w.Y(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f9 = zBooleanValue2 ? 1.0f : 0.8f;
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            final v4 v4VarT = t2.t(i2VarY, fValueOf, Float.valueOf(f9), (h0) cVar.invoke(i2VarY.u(), mVarA, 0), w2VarO, "FloatAnimation", mVarA, 0);
            b bVar = new b(h0VarB2);
            a0.w2<Float, o> w2VarO2 = q3.O(floatCompanionObject);
            boolean zBooleanValue3 = ((Boolean) i2VarY.p()).booleanValue();
            mVarA.s(892761509);
            if (w.P()) {
                w.Y(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            }
            float f10 = zBooleanValue3 ? 1.0f : 0.0f;
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf2 = Float.valueOf(f10);
            boolean zBooleanValue4 = ((Boolean) i2VarY.w()).booleanValue();
            mVarA.s(892761509);
            if (w.P()) {
                z5 = false;
                w.Y(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            } else {
                z5 = false;
            }
            float f11 = zBooleanValue4 ? 1.0f : 0.0f;
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            boolean z6 = z5;
            final v4 v4VarT2 = t2.t(i2VarY, fValueOf2, Float.valueOf(f11), (h0) bVar.invoke(i2VarY.u(), mVarA, 0), w2VarO2, "FloatAnimation", mVarA, 0);
            final boolean zBooleanValue5 = ((Boolean) mVarA.l(androidx.compose.ui.platform.x1.a())).booleanValue();
            e.Companion companion = e.INSTANCE;
            boolean zT = mVarA.t(zBooleanValue5) | mVarA.changed(v4VarT) | (((i7 & 112) == 32 || ((i7 & 64) != 0 && mVarA.P(a1Var))) ? true : z6) | mVarA.changed(v4VarT2);
            if ((i7 & 896) == 256) {
                z6 = true;
            }
            boolean z7 = zT | z6;
            Object objN = mVarA.N();
            if (z7 || objN == m.INSTANCE.a()) {
                i8 = i7;
                obj = new Function1() { // from class: i1.i8
                    public final Object invoke(Object obj2) {
                        return k8.g(zBooleanValue5, a1Var, b2Var, v4VarT, v4VarT2, (x0) obj2);
                    }
                };
                mVarA.G(obj);
            } else {
                obj = objN;
                i8 = i7;
            }
            int i9 = i8 >> 9;
            int i10 = i8 >> 6;
            gf.c(w0.a(companion, (Function1) obj), x1Var, j6, 0L, f6, f7, borderStroke, v.e(-1463404422, true, new a(eVar, w2Var, function3), mVarA, 54), mVarA, (i9 & 896) | (i9 & 112) | 12582912 | (57344 & i10) | (458752 & i10) | (i10 & 3670016), 8);
            mVar2 = mVarA;
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.j8
                public final Object invoke(Object obj2, Object obj3) {
                    return k8.h(eVar, a1Var, b2Var, w2Var, x1Var, j6, f6, f7, borderStroke, function3, i6, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final float e(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    private static final float f(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z5, a1 a1Var, b2 b2Var, v4 v4Var, v4 v4Var2, x0 x0Var) {
        float fE;
        float fE2 = 0.8f;
        float f6 = 1.0f;
        if (z5) {
            fE = ((Boolean) a1Var.b()).booleanValue() ? 1.0f : 0.8f;
        } else {
            fE = e(v4Var);
        }
        x0Var.z(fE);
        if (!z5) {
            fE2 = e(v4Var);
        } else if (((Boolean) a1Var.b()).booleanValue()) {
            fE2 = 1.0f;
        }
        x0Var.D(fE2);
        if (!z5) {
            f6 = f(v4Var2);
        } else if (!((Boolean) a1Var.b()).booleanValue()) {
            f6 = 0.0f;
        }
        x0Var.c(f6);
        x0Var.e0(((f2) b2Var.getValue()).getPackedValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(e eVar, a1 a1Var, b2 b2Var, w2 w2Var, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3 function3, int i6, m mVar, int i7) {
        d(eVar, a1Var, b2Var, w2Var, x1Var, j6, f6, f7, borderStroke, function3, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void i(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @NotNull final Function0<Unit> function0, @NotNull final e eVar, @Nullable final Function2<? super m, ? super Integer, Unit> function3, @Nullable final Function2<? super m, ? super Integer, Unit> function4, final boolean z5, @NotNull final g8 g8Var, @NotNull final s2 s2Var, @Nullable final f0.m mVar, @Nullable m mVar2, final int i6) {
        Function2<? super m, ? super Integer, Unit> function5;
        int i7;
        Function0<Unit> function1;
        Function2<? super m, ? super Integer, Unit> function6;
        Function2<? super m, ? super Integer, Unit> function7;
        g8 g8Var2;
        f0.m mVar3;
        m mVarA = mVar2.A(-1325192924);
        if ((i6 & 6) == 0) {
            function5 = function2;
            i7 = (mVarA.P(function5) ? 4 : 2) | i6;
        } else {
            function5 = function2;
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            function1 = function0;
            i7 |= mVarA.P(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            function6 = function3;
            i7 |= mVarA.P(function6) ? 2048 : 1024;
        } else {
            function6 = function3;
        }
        if ((i6 & 24576) == 0) {
            function7 = function4;
            i7 |= mVarA.P(function7) ? 16384 : 8192;
        } else {
            function7 = function4;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.t(z5) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            g8Var2 = g8Var;
            i7 |= mVarA.changed(g8Var2) ? 1048576 : 524288;
        } else {
            g8Var2 = g8Var;
        }
        if ((12582912 & i6) == 0) {
            i7 |= mVarA.changed(s2Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            mVar3 = mVar;
            i7 |= mVarA.changed(mVar3) ? 67108864 : 33554432;
        } else {
            mVar3 = mVar;
        }
        if (mVarA.e((38347923 & i7) != 38347922, i7 & 1)) {
            if (w.P()) {
                w.Y(-1325192924, i7, -1, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:428)");
            }
            e eVarL = p2.l(i3.v(i3.h(androidx.compose.foundation.z.f(eVar, mVar3, bb.e(true, 0.0f, 0L, 6, null), z5, null, null, function1, 24, null), 0.0f, 1, null), f14024e, f14021b, f14025f, 0.0f, 8, null), s2Var);
            d0 d0VarB = c3.b(j.f3637a.j(), b2.e.INSTANCE.i(), mVarA, 48);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, eVarL);
            g.Companion aVar = g.INSTANCE;
            Function0<g> function0A = aVar.a();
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
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2<g, Integer, Unit> function2B = aVar.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g8 g8Var3 = g8Var2;
            Function2<? super m, ? super Integer, Unit> function8 = function6;
            jg.h(z7.f15925a.e(mVarA, 6).getLabelLarge(), v.e(865999929, true, new d(function8, g8Var3, z5, function7, g3.f3574a, function5), mVarA, 54), mVarA, 48);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.h8
                public final Object invoke(Object obj, Object obj2) {
                    return k8.j(function2, function0, eVar, function3, function4, z5, g8Var, s2Var, mVar, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, Function0 function0, e eVar, Function2 function3, Function2 function4, boolean z5, g8 g8Var, s2 s2Var, f0.m mVar, int i6, m mVar2, int i7) {
        i(function2, function0, eVar, function3, function4, z5, g8Var, s2Var, mVar, mVar2, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static final long l(@NotNull p pVar, @NotNull p pVar2) {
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
        return f14023d;
    }

    public static final float n() {
        return f14020a;
    }
}
