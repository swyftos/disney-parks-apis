package p004i1;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import j1.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w2;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.d0;
import x2.e0;
import x3.h;
import z2.g;

/* JADX INFO: renamed from: i1.g, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a?\u0010\b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a«\u0001\u0010\u0018\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u008f\u0001\u0010\u001c\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010 \u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b \u0010!\"\u001a\u0010&\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u001a\u0010)\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%\"\u0014\u0010+\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#\"\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010#\"\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00102\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100\"\u0014\u00104\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100\"\u0014\u00105\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100\" \u0010<\u001a\b\u0012\u0004\u0012\u000207068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/window/j;", "properties", "content", "l", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "confirmButton", "dismissButton", "icon", "title", "text", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "iconContentColor", "titleContentColor", "textContentColor", "Lx3/h;", "tonalElevation", "j", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;JJJJFLandroidx/compose/ui/window/j;Ln1/m;II)V", "buttons", "buttonContentColor", "f", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;JFJJJJLn1/m;III)V", "mainAxisSpacing", "crossAxisSpacing", "h", "(FFLkotlin/jvm/functions/Function2;Ln1/m;I)V", "a", "F", "v", "()F", "DialogMinWidth", "b", "u", "DialogMaxWidth", "c", "ButtonsMainAxisSpacing", "d", "ButtonsCrossAxisSpacing", "Landroidx/compose/foundation/layout/s2;", "e", "Landroidx/compose/foundation/layout/s2;", "DialogPadding", "IconPadding", "g", "TitlePadding", "TextPadding", "Ln1/w2;", "Li1/h0;", "i", "Ln1/w2;", "getLocalBasicAlertDialogOverride", "()Ln1/w2;", "LocalBasicAlertDialogOverride", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,513:1\n75#2:514\n1282#3,6:515\n79#4:521\n77#4,8:522\n86#4,3:539\n89#4,2:548\n93#4:553\n347#5,9:530\n356#5,3:550\n4206#6,6:542\n113#7:554\n113#7:555\n113#7:556\n113#7:557\n113#7:558\n113#7:559\n113#7:560\n113#7:561\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt\n*L\n145#1:514\n381#1:515,6\n381#1:521\n381#1:522,8\n381#1:539,3\n381#1:548,2\n381#1:553\n381#1:530,9\n381#1:550,3\n381#1:542,6\n468#1:554\n469#1:555\n471#1:556\n472#1:557\n475#1:558\n476#1:559\n477#1:560\n478#1:561\n*E\n"})
public final class C0307g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final s2 f13378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final s2 f13379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final s2 f13380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final s2 f13381h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13374a = h.h(280);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13375b = h.h(560);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13376c = h.h(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13377d = h.h(12);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final w2<h0> f13382i = h0.h(null, new Function0() { // from class: i1.c
        public final Object invoke() {
            return C0307g.n();
        }
    }, 1, null);

    /* JADX INFO: renamed from: i1.g$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,513:1\n87#2:514\n84#2,9:515\n94#2:595\n79#3,6:524\n86#3,3:539\n89#3,2:548\n79#3,6:561\n86#3,3:576\n89#3,2:585\n93#3:590\n93#3:594\n347#4,9:530\n356#4:550\n347#4,9:567\n356#4,3:587\n357#4,2:592\n4206#5,6:542\n4206#5,6:579\n70#6:551\n67#6,9:552\n77#6:591\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1\n*L\n316#1:514\n316#1:515,9\n316#1:595\n316#1:524,6\n316#1:539,3\n316#1:548,2\n359#1:561,6\n359#1:576,3\n359#1:585,2\n359#1:590\n316#1:594\n316#1:530,9\n316#1:550\n359#1:567,9\n359#1:587,3\n316#1:592,2\n316#1:542,6\n359#1:579,6\n359#1:551\n359#1:552,9\n359#1:591\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f13386d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f13387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f13388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f13389g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13390h;

        /* JADX INFO: renamed from: i1.g$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$1$1\n*L\n319#1:514\n319#1:515,9\n319#1:554\n319#1:524,6\n319#1:539,3\n319#1:548,2\n319#1:553\n319#1:530,9\n319#1:550,3\n319#1:542,6\n*E\n"})
        static final class C0177a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f0 f13391a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f13392b;

            /* JADX WARN: Multi-variable type inference failed */
            C0177a(f0 f0Var, Function2<? super m, ? super Integer, Unit> function2) {
                this.f13391a = f0Var;
                this.f13392b = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-1128150638, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:318)");
                }
                f0 f0Var = this.f13391a;
                e eVarL = p2.l(e.INSTANCE, C0307g.f13379f);
                b2.e.Companion companion = b2.e.INSTANCE;
                e eVarB = f0Var.b(eVarL, companion.g());
                Function2<m, Integer, Unit> function2 = this.f13392b;
                d0 d0VarI = q.i(companion.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarB);
                g.Companion companion2 = g.INSTANCE;
                Function0<g> function0A = companion2.a();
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
                z4.b(mVarA, d0VarI, companion2.e());
                z4.b(mVarA, i0VarF, companion2.g());
                Function2<g, Integer, Unit> function2B = companion2.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion2.f());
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

        /* JADX INFO: renamed from: i1.g$a$b */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$2$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$2$1\n*L\n329#1:514\n329#1:515,9\n329#1:554\n329#1:524,6\n329#1:539,3\n329#1:548,2\n329#1:553\n329#1:530,9\n329#1:550,3\n329#1:542,6\n*E\n"})
        static final class b implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f0 f13393a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f13394b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f13395c;

            /* JADX WARN: Multi-variable type inference failed */
            b(f0 f0Var, Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3) {
                this.f13393a = f0Var;
                this.f13394b = function2;
                this.f13395c = function3;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(71284337, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:328)");
                }
                e eVarB = this.f13393a.b(p2.l(e.INSTANCE, C0307g.f13380g), this.f13394b == null ? b2.e.INSTANCE.k() : b2.e.INSTANCE.g());
                Function2<m, Integer, Unit> function2 = this.f13395c;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarB);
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
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                Function2<g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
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

        /* JADX INFO: renamed from: i1.g$a$c */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n*L\n350#1:514\n350#1:515,9\n350#1:554\n350#1:524,6\n350#1:539,3\n350#1:548,2\n350#1:553\n350#1:530,9\n350#1:550,3\n350#1:542,6\n*E\n"})
        static final class c implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f0 f13396a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f13397b;

            /* JADX WARN: Multi-variable type inference failed */
            c(f0 f0Var, Function2<? super m, ? super Integer, Unit> function2) {
                this.f13396a = f0Var;
                this.f13397b = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(705583346, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:349)");
                }
                f0 f0Var = this.f13396a;
                e eVarL = p2.l(f0Var.a(e.INSTANCE, 1.0f, false), C0307g.f13381h);
                b2.e.Companion companion = b2.e.INSTANCE;
                e eVarB = f0Var.b(eVarL, companion.k());
                Function2<m, Integer, Unit> function2 = this.f13397b;
                d0 d0VarI = q.i(companion.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarB);
                g.Companion companion2 = g.INSTANCE;
                Function0<g> function0A = companion2.a();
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
                z4.b(mVarA, d0VarI, companion2.e());
                z4.b(mVarA, i0VarF, companion2.g());
                Function2<g, Integer, Unit> function2B = companion2.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion2.f());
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
        a(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, Function2<? super m, ? super Integer, Unit> function4, long j6, long j7, long j8, long j9, Function2<? super m, ? super Integer, Unit> function5) {
            this.f13383a = function2;
            this.f13384b = function3;
            this.f13385c = function4;
            this.f13386d = j6;
            this.f13387e = j7;
            this.f13388f = j8;
            this.f13389g = j9;
            this.f13390h = function5;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-652798794, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:315)");
            }
            e.Companion companion = e.INSTANCE;
            e eVarL = p2.l(companion, C0307g.f13378e);
            Function2<m, Integer, Unit> function2 = this.f13383a;
            Function2<m, Integer, Unit> function3 = this.f13384b;
            Function2<m, Integer, Unit> function4 = this.f13385c;
            long j6 = this.f13386d;
            long j7 = this.f13387e;
            long j8 = this.f13388f;
            long j9 = this.f13389g;
            Function2<m, Integer, Unit> function5 = this.f13390h;
            j.m mVarK = j.f3637a.k();
            b2.e.Companion companion2 = b2.e.INSTANCE;
            d0 d0VarA = c0.a(mVarK, companion2.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, eVarL);
            g.Companion companion3 = g.INSTANCE;
            Function0<g> function0A = companion3.a();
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
            z4.b(mVarA, d0VarA, companion3.e());
            z4.b(mVarA, i0VarF, companion3.g());
            Function2<g, Integer, Unit> function2B = companion3.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion3.f());
            g0 g0Var = g0.f3571a;
            if (function2 == null) {
                mVar.s(346092326);
            } else {
                mVar.s(346092327);
                h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(j6)), v.e(-1128150638, true, new C0177a(g0Var, function2), mVar, 54), mVar, x2.f19849i | 48);
            }
            mVar.q();
            if (function3 == null) {
                mVar.s(346396529);
                mVar.q();
            } else {
                mVar.s(346396530);
                z1.b(j7, hj.e(p.f18618a.f(), mVar, 6), v.e(71284337, true, new b(g0Var, function2, function3), mVar, 54), mVar, 384);
                mVar.q();
            }
            if (function4 == null) {
                mVar.s(347174009);
            } else {
                mVar.s(347174010);
                z1.b(j8, hj.e(p.f18618a.i(), mVar, 6), v.e(705583346, true, new c(g0Var, function4), mVar, 54), mVar, 384);
            }
            mVar.q();
            e eVarB = g0Var.b(companion, companion2.j());
            d0 d0VarI = q.i(companion2.o(), false);
            int iA2 = p008n1.h.a(mVar, 0);
            i0 i0VarF2 = mVar.f();
            e eVarE2 = androidx.compose.ui.c.e(mVar, eVarB);
            Function0<g> function0A2 = companion3.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarI, companion3.e());
            z4.b(mVarA2, i0VarF2, companion3.g());
            Function2<g, Integer, Unit> function2B2 = companion3.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA2, eVarE2, companion3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            z1.b(j9, hj.e(p.f18618a.b(), mVar, 6), function5, mVar, 0);
            mVar.i();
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

    /* JADX INFO: renamed from: i1.g$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,513:1\n34#2,6:514\n70#2,4:520\n70#2,6:524\n75#2:530\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n417#1:514,6\n444#1:520,4\n460#1:524,6\n444#1:530\n*E\n"})
    static final class b implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f13399b;

        b(float f6, float f7) {
            this.f13398a = f6;
            this.f13399b = f7;
        }

        private static final boolean b(List<androidx.compose.ui.layout.v> list, Ref.IntRef intRef, androidx.compose.ui.layout.m mVar, float f6, long j6, androidx.compose.ui.layout.v vVar) {
            return list.isEmpty() || (intRef.element + mVar.r1(f6)) + vVar.getWidth() <= x3.b.l(j6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(List list, androidx.compose.ui.layout.m mVar, float f6, int i6, List list2, androidx.compose.ui.layout.v.a aVar) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                List list3 = (List) list.get(i7);
                int size2 = list3.size();
                int[] iArr = new int[size2];
                int i8 = 0;
                while (i8 < size2) {
                    iArr[i8] = ((androidx.compose.ui.layout.v) list3.get(i8)).getWidth() + (i8 < CollectionsKt.getLastIndex(list3) ? mVar.r1(f6) : 0);
                    i8++;
                }
                int[] iArr2 = new int[size2];
                j.f3637a.f().c(mVar, i6, iArr, mVar.getLayoutDirection(), iArr2);
                int size3 = list3.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    androidx.compose.ui.layout.v.a.K(aVar, (androidx.compose.ui.layout.v) list3.get(i9), iArr2[i9], ((Number) list2.get(i7)).intValue(), 0.0f, 4, null);
                }
            }
            return Unit.INSTANCE;
        }

        private static final void f(List<List<androidx.compose.ui.layout.v>> list, Ref.IntRef intRef, androidx.compose.ui.layout.m mVar, float f6, List<androidx.compose.ui.layout.v> list2, List<Integer> list3, Ref.IntRef intRef2, List<Integer> list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
            if (!list.isEmpty()) {
                intRef.element += mVar.r1(f6);
            }
            list.add(0, CollectionsKt.toList(list2));
            list3.add(Integer.valueOf(intRef2.element));
            list4.add(Integer.valueOf(intRef.element));
            intRef.element += intRef2.element;
            intRef3.element = Math.max(intRef3.element, intRef4.element);
            list2.clear();
            intRef4.element = 0;
            intRef2.element = 0;
        }

        @Override // x2.d0
        public final e0 c(final androidx.compose.ui.layout.m mVar, List<? extends x2.c0> list, long j6) {
            List<? extends x2.c0> list2 = list;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            ArrayList arrayList4 = new ArrayList();
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.IntRef intRef4 = new Ref.IntRef();
            float f6 = this.f13398a;
            ArrayList arrayList5 = arrayList3;
            float f7 = this.f13399b;
            int size = list2.size();
            int i6 = 0;
            while (i6 < size) {
                ArrayList arrayList6 = arrayList;
                androidx.compose.ui.layout.v vVarU0 = list2.get(i6).u0(j6);
                int i7 = i6;
                if (!b(arrayList4, intRef3, mVar, f6, j6, vVarU0)) {
                    Ref.IntRef intRef5 = intRef4;
                    ArrayList arrayList7 = arrayList2;
                    ArrayList arrayList8 = arrayList4;
                    Ref.IntRef intRef6 = intRef;
                    ArrayList arrayList9 = arrayList5;
                    f(arrayList6, intRef2, mVar, f7, arrayList8, arrayList7, intRef5, arrayList9, intRef6, intRef3);
                    arrayList4 = arrayList8;
                    arrayList2 = arrayList7;
                    intRef4 = intRef5;
                    arrayList5 = arrayList9;
                    intRef = intRef6;
                    arrayList6 = arrayList6;
                }
                Ref.IntRef intRef7 = intRef2;
                if (!arrayList4.isEmpty()) {
                    intRef3.element += mVar.r1(f6);
                }
                arrayList4.add(vVarU0);
                intRef3.element += vVarU0.getWidth();
                intRef4.element = Math.max(intRef4.element, vVarU0.getHeight());
                i6 = i7 + 1;
                list2 = list;
                intRef2 = intRef7;
                size = size;
                arrayList = arrayList6;
            }
            final ArrayList arrayList10 = arrayList;
            Ref.IntRef intRef8 = intRef2;
            if (!arrayList4.isEmpty()) {
                f(arrayList10, intRef8, mVar, this.f13399b, arrayList4, arrayList2, intRef4, arrayList5, intRef, intRef3);
            }
            final int iMax = Math.max(intRef.element, x3.b.n(j6));
            int iMax2 = Math.max(intRef8.element, x3.b.m(j6));
            final float f8 = this.f13398a;
            final ArrayList arrayList11 = arrayList5;
            return androidx.compose.ui.layout.m.s1(mVar, iMax, iMax2, null, new Function1() { // from class: i1.h
                public final Object invoke(Object obj) {
                    return C0307g.b.e(arrayList10, mVar, f8, iMax, arrayList11, (androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: renamed from: i1.g$c */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ x1 f13403d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f13404e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f13405f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f13406g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f13407h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f13408i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13409j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13410k;

        /* JADX INFO: renamed from: i1.g$c$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f13411a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f13412b;

            /* JADX INFO: renamed from: i1.g$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0178a implements Function2<m, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<m, Integer, Unit> f13413a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<m, Integer, Unit> f13414b;

                /* JADX WARN: Multi-variable type inference failed */
                C0178a(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3) {
                    this.f13413a = function2;
                    this.f13414b = function3;
                }

                public final void a(m mVar, int i6) {
                    if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                        mVar.n();
                        return;
                    }
                    if (w.P()) {
                        w.Y(-459506658, i6, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:272)");
                    }
                    Function2<m, Integer, Unit> function2 = this.f13413a;
                    if (function2 == null) {
                        mVar.s(-1102039173);
                    } else {
                        mVar.s(795734342);
                        function2.invoke(mVar, 0);
                    }
                    mVar.q();
                    this.f13414b.invoke(mVar, 0);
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
            a(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3) {
                this.f13411a = function2;
                this.f13412b = function3;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(1367541877, i6, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous> (AlertDialog.kt:268)");
                }
                C0307g.h(C0307g.f13376c, C0307g.f13377d, v.e(-459506658, true, new C0178a(this.f13411a, this.f13412b), mVar, 54), mVar, 438);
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
        c(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, Function2<? super m, ? super Integer, Unit> function4, x1 x1Var, long j6, float f6, long j7, long j8, long j9, Function2<? super m, ? super Integer, Unit> function5, Function2<? super m, ? super Integer, Unit> function6) {
            this.f13400a = function2;
            this.f13401b = function3;
            this.f13402c = function4;
            this.f13403d = x1Var;
            this.f13404e = j6;
            this.f13405f = f6;
            this.f13406g = j7;
            this.f13407h = j8;
            this.f13408i = j9;
            this.f13409j = function5;
            this.f13410k = function6;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(527420759, i6, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous> (AlertDialog.kt:266)");
            }
            C0307g.f(v.e(1367541877, true, new a(this.f13409j, this.f13410k), mVar, 54), null, this.f13400a, this.f13401b, this.f13402c, this.f13403d, this.f13404e, this.f13405f, h2.n(p.f18618a.a(), mVar, 6), this.f13406g, this.f13407h, this.f13408i, mVar, 6, 0, 2);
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
        float f6 = 24;
        f13378e = p2.e(h.h(f6));
        float f7 = 16;
        f13379f = p2.i(0.0f, 0.0f, 0.0f, h.h(f7), 7, null);
        f13380g = p2.i(0.0f, 0.0f, 0.0f, h.h(f7), 7, null);
        f13381h = p2.i(0.0f, 0.0f, 0.0f, h.h(f6), 7, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0115  */
    /* JADX WARN: Code duplicated, block: B:101:0x011a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0120  */
    /* JADX WARN: Code duplicated, block: B:105:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x0129  */
    /* JADX WARN: Code duplicated, block: B:110:0x0130  */
    /* JADX WARN: Code duplicated, block: B:111:0x0135  */
    /* JADX WARN: Code duplicated, block: B:113:0x013b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0141  */
    /* JADX WARN: Code duplicated, block: B:116:0x0144  */
    /* JADX WARN: Code duplicated, block: B:118:0x0149  */
    /* JADX WARN: Code duplicated, block: B:121:0x014f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0154  */
    /* JADX WARN: Code duplicated, block: B:125:0x0158  */
    /* JADX WARN: Code duplicated, block: B:127:0x0160  */
    /* JADX WARN: Code duplicated, block: B:128:0x0163  */
    /* JADX WARN: Code duplicated, block: B:132:0x0172  */
    /* JADX WARN: Code duplicated, block: B:136:0x017b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0186  */
    /* JADX WARN: Code duplicated, block: B:141:0x018a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0191  */
    /* JADX WARN: Code duplicated, block: B:147:0x01df  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b  */
    public static final void f(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable e eVar, @Nullable final Function2<? super m, ? super Integer, Unit> function3, @Nullable final Function2<? super m, ? super Integer, Unit> function4, @Nullable final Function2<? super m, ? super Integer, Unit> function5, @NotNull final x1 x1Var, final long j6, final float f6, final long j7, final long j8, final long j9, final long j10, @Nullable m mVar, final int i6, final int i7, final int i8) {
        int i9;
        e eVar2;
        Function2<? super m, ? super Integer, Unit> function6;
        int i10;
        Function2<? super m, ? super Integer, Unit> function7;
        int i11;
        Function2<? super m, ? super Integer, Unit> function8;
        int i12;
        int i13;
        long j11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z5;
        final e eVar3;
        w3 w3VarC;
        e eVar4;
        m mVarA = mVar.A(1378716401);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        int i21 = i8 & 2;
        if (i21 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i9 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i8 & 4) != 0) {
                i9 |= 384;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i6 & 384) == 0) {
                    if (mVarA.P(function6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i9 |= i10;
                }
            }
            if ((i8 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    function7 = function4;
                    if (mVarA.P(function7)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i9 |= i11;
                }
                if ((i8 & 16) != 0) {
                    if ((i6 & 24576) == 0) {
                        function8 = function5;
                        if (mVarA.P(function8)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i9 |= i12;
                    }
                    if ((i8 & 32) != 0) {
                        if ((i6 & 196608) == 0) {
                            if (mVarA.changed(x1Var)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i9 |= i13;
                        }
                        if ((i8 & 64) != 0) {
                            i9 |= 1572864;
                            j11 = j6;
                        } else {
                            j11 = j6;
                            if ((i6 & 1572864) == 0) {
                                if (mVarA.x(j11)) {
                                    i14 = 1048576;
                                } else {
                                    i14 = 524288;
                                }
                                i9 |= i14;
                            }
                        }
                        if ((i8 & 128) != 0) {
                            if ((i6 & 12582912) == 0) {
                                if (mVarA.u(f6)) {
                                    i15 = 8388608;
                                } else {
                                    i15 = 4194304;
                                }
                                i9 |= i15;
                            }
                            if ((i8 & 256) != 0) {
                                i9 |= 100663296;
                            } else if ((i6 & 100663296) == 0) {
                                if (mVarA.x(j7)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i9 |= i16;
                            }
                            if ((i8 & 512) != 0) {
                                i9 |= 805306368;
                            } else if ((i6 & 805306368) == 0) {
                                if (mVarA.x(j8)) {
                                    i17 = 536870912;
                                } else {
                                    i17 = 268435456;
                                }
                                i9 |= i17;
                            }
                            if ((i8 & 1024) != 0) {
                                i18 = i7 | 6;
                            } else if ((i7 & 6) == 0) {
                                if (mVarA.x(j9)) {
                                    i19 = 4;
                                } else {
                                    i19 = 2;
                                }
                                i18 = i7 | i19;
                            } else {
                                i18 = i7;
                            }
                            if ((i8 & 2048) != 0) {
                                if ((i7 & 48) == 0) {
                                    if (mVarA.x(j10)) {
                                        i20 = 32;
                                    } else {
                                        i20 = 16;
                                    }
                                    i18 |= i20;
                                }
                                if ((i9 & 306783379) == 306783378 || (i18 & 19) != 18) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (mVarA.e(z5, i9 & 1)) {
                                    if (i21 != 0) {
                                        eVar4 = e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if (w.P()) {
                                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                    }
                                    int i22 = i9 >> 12;
                                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i22 & 112) | (i22 & 896) | ((i9 >> 9) & 57344), 104);
                                    if (w.P()) {
                                        w.X();
                                    }
                                    eVar3 = eVar4;
                                } else {
                                    mVarA.n();
                                    eVar3 = eVar2;
                                }
                                w3VarC = mVarA.C();
                                if (w3VarC != null) {
                                    w3VarC.a(new Function2() { // from class: i1.d
                                        public final Object invoke(Object obj, Object obj2) {
                                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i18 |= 48;
                            if ((i9 & 306783379) == 306783378) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (mVarA.e(z5, i9 & 1)) {
                                if (i21 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (w.P()) {
                                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i23 = i9 >> 12;
                                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i23 & 112) | (i23 & 896) | ((i9 >> 9) & 57344), 104);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar4;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i9 |= 12582912;
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (mVarA.x(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (mVarA.x(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.x(j9)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i7 | i19;
                        } else {
                            i18 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (mVarA.x(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (mVarA.e(z5, i9 & 1)) {
                                if (i21 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (w.P()) {
                                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i24 = i9 >> 12;
                                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i24 & 112) | (i24 & 896) | ((i9 >> 9) & 57344), 104);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar4;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i25 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i25 & 112) | (i25 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 196608;
                    if ((i8 & 64) != 0) {
                        i9 |= 1572864;
                        j11 = j6;
                    } else {
                        j11 = j6;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.x(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.u(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (mVarA.x(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (mVarA.x(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.x(j9)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i7 | i19;
                        } else {
                            i18 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (mVarA.x(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (mVarA.e(z5, i9 & 1)) {
                                if (i21 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (w.P()) {
                                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i26 = i9 >> 12;
                                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i26 & 112) | (i26 & 896) | ((i9 >> 9) & 57344), 104);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar4;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i27 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i27 & 112) | (i27 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i28 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i28 & 112) | (i28 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i29 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i29 & 112) | (i29 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function8 = function5;
                if ((i8 & 32) != 0) {
                    if ((i6 & 196608) == 0) {
                        if (mVarA.changed(x1Var)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i9 |= i13;
                    }
                    if ((i8 & 64) != 0) {
                        i9 |= 1572864;
                        j11 = j6;
                    } else {
                        j11 = j6;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.x(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.u(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (mVarA.x(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (mVarA.x(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.x(j9)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i7 | i19;
                        } else {
                            i18 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (mVarA.x(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (mVarA.e(z5, i9 & 1)) {
                                if (i21 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (w.P()) {
                                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i210 = i9 >> 12;
                                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i210 & 112) | (i210 & 896) | ((i9 >> 9) & 57344), 104);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar4;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i211 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211 & 112) | (i211 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i212 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i212 & 112) | (i212 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i213 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i213 & 112) | (i213 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                if ((i8 & 64) != 0) {
                    i9 |= 1572864;
                    j11 = j6;
                } else {
                    j11 = j6;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.x(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i214 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i214 & 112) | (i214 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i215 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i215 & 112) | (i215 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i216 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i216 & 112) | (i216 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i217 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i217 & 112) | (i217 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            function7 = function4;
            if ((i8 & 16) != 0) {
                if ((i6 & 24576) == 0) {
                    function8 = function5;
                    if (mVarA.P(function8)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                if ((i8 & 32) != 0) {
                    if ((i6 & 196608) == 0) {
                        if (mVarA.changed(x1Var)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i9 |= i13;
                    }
                    if ((i8 & 64) != 0) {
                        i9 |= 1572864;
                        j11 = j6;
                    } else {
                        j11 = j6;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.x(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.u(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (mVarA.x(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (mVarA.x(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.x(j9)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i7 | i19;
                        } else {
                            i18 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (mVarA.x(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (mVarA.e(z5, i9 & 1)) {
                                if (i21 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (w.P()) {
                                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i218 = i9 >> 12;
                                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i218 & 112) | (i218 & 896) | ((i9 >> 9) & 57344), 104);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar4;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i219 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i219 & 112) | (i219 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2110 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2110 & 112) | (i2110 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111 & 112) | (i2111 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                if ((i8 & 64) != 0) {
                    i9 |= 1572864;
                    j11 = j6;
                } else {
                    j11 = j6;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.x(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2112 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2112 & 112) | (i2112 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2113 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2113 & 112) | (i2113 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2114 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2114 & 112) | (i2114 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2115 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2115 & 112) | (i2115 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function8 = function5;
            if ((i8 & 32) != 0) {
                if ((i6 & 196608) == 0) {
                    if (mVarA.changed(x1Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
                if ((i8 & 64) != 0) {
                    i9 |= 1572864;
                    j11 = j6;
                } else {
                    j11 = j6;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.x(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2116 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2116 & 112) | (i2116 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2117 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2117 & 112) | (i2117 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2118 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2118 & 112) | (i2118 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2119 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2119 & 112) | (i2119 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            if ((i8 & 64) != 0) {
                i9 |= 1572864;
                j11 = j6;
            } else {
                j11 = j6;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.x(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i21110 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21110 & 112) | (i21110 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21111 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21111 & 112) | (i21111 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.x(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.x(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.x(j9)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (mVarA.x(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21112 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21112 & 112) | (i21112 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                if (i21 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21113 = i9 >> 12;
                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21113 & 112) | (i21113 & 896) | ((i9 >> 9) & 57344), 104);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        eVar2 = eVar;
        if ((i8 & 4) != 0) {
            i9 |= 384;
            function6 = function3;
        } else {
            function6 = function3;
            if ((i6 & 384) == 0) {
                if (mVarA.P(function6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i9 |= i10;
            }
        }
        if ((i8 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                function7 = function4;
                if (mVarA.P(function7)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            if ((i8 & 16) != 0) {
                if ((i6 & 24576) == 0) {
                    function8 = function5;
                    if (mVarA.P(function8)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                if ((i8 & 32) != 0) {
                    if ((i6 & 196608) == 0) {
                        if (mVarA.changed(x1Var)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i9 |= i13;
                    }
                    if ((i8 & 64) != 0) {
                        i9 |= 1572864;
                        j11 = j6;
                    } else {
                        j11 = j6;
                        if ((i6 & 1572864) == 0) {
                            if (mVarA.x(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.u(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (mVarA.x(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (mVarA.x(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.x(j9)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i7 | i19;
                        } else {
                            i18 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (mVarA.x(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (mVarA.e(z5, i9 & 1)) {
                                if (i21 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (w.P()) {
                                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i21114 = i9 >> 12;
                                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21114 & 112) | (i21114 & 896) | ((i9 >> 9) & 57344), 104);
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar4;
                            } else {
                                mVarA.n();
                                eVar3 = eVar2;
                            }
                            w3VarC = mVarA.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i21115 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21115 & 112) | (i21115 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i21116 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21116 & 112) | (i21116 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i21117 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21117 & 112) | (i21117 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                if ((i8 & 64) != 0) {
                    i9 |= 1572864;
                    j11 = j6;
                } else {
                    j11 = j6;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.x(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i21118 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21118 & 112) | (i21118 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i21119 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21119 & 112) | (i21119 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211110 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211110 & 112) | (i211110 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211111 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211111 & 112) | (i211111 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function8 = function5;
            if ((i8 & 32) != 0) {
                if ((i6 & 196608) == 0) {
                    if (mVarA.changed(x1Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
                if ((i8 & 64) != 0) {
                    i9 |= 1572864;
                    j11 = j6;
                } else {
                    j11 = j6;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.x(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i211112 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211112 & 112) | (i211112 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211113 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211113 & 112) | (i211113 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211114 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211114 & 112) | (i211114 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211115 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211115 & 112) | (i211115 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            if ((i8 & 64) != 0) {
                i9 |= 1572864;
                j11 = j6;
            } else {
                j11 = j6;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.x(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211116 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211116 & 112) | (i211116 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211117 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211117 & 112) | (i211117 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.x(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.x(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.x(j9)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (mVarA.x(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211118 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211118 & 112) | (i211118 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                if (i21 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i211119 = i9 >> 12;
                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i211119 & 112) | (i211119 & 896) | ((i9 >> 9) & 57344), 104);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        function7 = function4;
        if ((i8 & 16) != 0) {
            if ((i6 & 24576) == 0) {
                function8 = function5;
                if (mVarA.P(function8)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            if ((i8 & 32) != 0) {
                if ((i6 & 196608) == 0) {
                    if (mVarA.changed(x1Var)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
                if ((i8 & 64) != 0) {
                    i9 |= 1572864;
                    j11 = j6;
                } else {
                    j11 = j6;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.x(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.x(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.x(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.x(j9)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i7 | i19;
                    } else {
                        i18 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (mVarA.x(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            if (i21 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (w.P()) {
                                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2111110 = i9 >> 12;
                            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111110 & 112) | (i2111110 & 896) | ((i9 >> 9) & 57344), 104);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            eVar3 = eVar2;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111111 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111111 & 112) | (i2111111 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111112 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111112 & 112) | (i2111112 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111113 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111113 & 112) | (i2111113 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            if ((i8 & 64) != 0) {
                i9 |= 1572864;
                j11 = j6;
            } else {
                j11 = j6;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.x(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111114 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111114 & 112) | (i2111114 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111115 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111115 & 112) | (i2111115 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.x(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.x(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.x(j9)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (mVarA.x(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111116 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111116 & 112) | (i2111116 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                if (i21 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i2111117 = i9 >> 12;
                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111117 & 112) | (i2111117 & 896) | ((i9 >> 9) & 57344), 104);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        function8 = function5;
        if ((i8 & 32) != 0) {
            if ((i6 & 196608) == 0) {
                if (mVarA.changed(x1Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i9 |= i13;
            }
            if ((i8 & 64) != 0) {
                i9 |= 1572864;
                j11 = j6;
            } else {
                j11 = j6;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.x(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.x(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.x(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.x(j9)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i7 | i19;
                } else {
                    i18 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (mVarA.x(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        if (i21 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (w.P()) {
                            w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111118 = i9 >> 12;
                        gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111118 & 112) | (i2111118 & 896) | ((i9 >> 9) & 57344), 104);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111119 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i2111119 & 112) | (i2111119 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.x(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.x(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.x(j9)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (mVarA.x(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21111110 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21111110 & 112) | (i21111110 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                if (i21 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21111111 = i9 >> 12;
                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21111111 & 112) | (i21111111 & 896) | ((i9 >> 9) & 57344), 104);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 196608;
        if ((i8 & 64) != 0) {
            i9 |= 1572864;
            j11 = j6;
        } else {
            j11 = j6;
            if ((i6 & 1572864) == 0) {
                if (mVarA.x(j11)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i9 |= i14;
            }
        }
        if ((i8 & 128) != 0) {
            if ((i6 & 12582912) == 0) {
                if (mVarA.u(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.x(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.x(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.x(j9)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i7 | i19;
            } else {
                i18 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (mVarA.x(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    if (i21 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (w.P()) {
                        w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21111112 = i9 >> 12;
                    gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21111112 & 112) | (i21111112 & 896) | ((i9 >> 9) & 57344), 104);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                if (i21 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21111113 = i9 >> 12;
                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21111113 & 112) | (i21111113 & 896) | ((i9 >> 9) & 57344), 104);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 12582912;
        if ((i8 & 256) != 0) {
            i9 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (mVarA.x(j7)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i9 |= i16;
        }
        if ((i8 & 512) != 0) {
            i9 |= 805306368;
        } else if ((i6 & 805306368) == 0) {
            if (mVarA.x(j8)) {
                i17 = 536870912;
            } else {
                i17 = 268435456;
            }
            i9 |= i17;
        }
        if ((i8 & 1024) != 0) {
            i18 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (mVarA.x(j9)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i7 | i19;
        } else {
            i18 = i7;
        }
        if ((i8 & 2048) != 0) {
            if ((i7 & 48) == 0) {
                if (mVarA.x(j10)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i18 |= i20;
            }
            if ((i9 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                if (i21 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (w.P()) {
                    w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21111114 = i9 >> 12;
                gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21111114 & 112) | (i21111114 & 896) | ((i9 >> 9) & 57344), 104);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i18 |= 48;
        if ((i9 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (mVarA.e(z5, i9 & 1)) {
            if (i21 != 0) {
                eVar4 = e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (w.P()) {
                w.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
            }
            int i21111115 = i9 >> 12;
            gf.c(eVar4, x1Var, j11, 0L, f6, 0.0f, null, v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), mVarA, 54), mVarA, ((i9 >> 3) & 14) | 12582912 | (i21111115 & 112) | (i21111115 & 896) | ((i9 >> 9) & 57344), 104);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.d
                public final Object invoke(Object obj, Object obj2) {
                    return C0307g.g(function2, eVar3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, e eVar, Function2 function3, Function2 function4, Function2 function5, x1 x1Var, long j6, float f6, long j7, long j8, long j9, long j10, int i6, int i7, int i8, m mVar, int i9) {
        f(function2, eVar, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, mVar, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    public static final void h(final float f6, final float f7, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(-917637668);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.u(f6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.u(f7) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(-917637668, i7, -1, "androidx.compose.material3.AlertDialogFlowRow (AlertDialog.kt:379)");
            }
            boolean z5 = ((i7 & 14) == 4) | ((i7 & 112) == 32);
            Object objN = mVarA.N();
            if (z5 || objN == m.INSTANCE.a()) {
                objN = new b(f6, f7);
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            int i8 = (i7 >> 6) & 14;
            e.Companion companion = e.INSTANCE;
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, companion);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            int i9 = ((i8 << 6) & 896) | 6;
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
            function2.invoke(mVarA, Integer.valueOf((i9 >> 6) & 14));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.f
                public final Object invoke(Object obj, Object obj2) {
                    return C0307g.i(f6, f7, function2, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(float f6, float f7, Function2 function2, int i6, m mVar, int i7) {
        h(f6, f7, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void j(@NotNull final Function0<Unit> function0, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @NotNull final e eVar, @Nullable final Function2<? super m, ? super Integer, Unit> function3, @Nullable final Function2<? super m, ? super Integer, Unit> function4, @Nullable final Function2<? super m, ? super Integer, Unit> function5, @Nullable final Function2<? super m, ? super Integer, Unit> function6, @NotNull final x1 x1Var, final long j6, final long j7, final long j8, final long j9, final float f6, @NotNull final androidx.compose.ui.window.j jVar, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        Function2<? super m, ? super Integer, Unit> function7;
        Function2<? super m, ? super Integer, Unit> function8;
        Function2<? super m, ? super Integer, Unit> function9;
        int i9;
        float f7;
        m mVarA = mVar.A(-867616355);
        if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            function7 = function2;
            i8 |= mVarA.P(function7) ? 32 : 16;
        } else {
            function7 = function2;
        }
        if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            function8 = function3;
            i8 |= mVarA.P(function8) ? 2048 : 1024;
        } else {
            function8 = function3;
        }
        if ((i6 & 24576) == 0) {
            function9 = function4;
            i8 |= mVarA.P(function9) ? 16384 : 8192;
        } else {
            function9 = function4;
        }
        if ((i6 & 196608) == 0) {
            i8 |= mVarA.P(function5) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i8 |= mVarA.P(function6) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i8 |= mVarA.changed(x1Var) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i8 |= mVarA.x(j6) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i8 |= mVarA.x(j7) ? 536870912 : 268435456;
        }
        if ((i7 & 6) == 0) {
            i9 = i7 | (mVarA.x(j8) ? 4 : 2);
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= mVarA.x(j9) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            f7 = f6;
            i9 |= mVarA.u(f7) ? 256 : 128;
        } else {
            f7 = f6;
        }
        if ((i7 & 3072) == 0) {
            i9 |= mVarA.changed(jVar) ? 2048 : 1024;
        }
        int i10 = i9;
        if (mVarA.e(((i8 & 306783379) == 306783378 && (i10 & 1171) == 1170) ? false : true, i8 & 1)) {
            if (w.P()) {
                w.Y(-867616355, i8, i10, "androidx.compose.material3.AlertDialogImpl (AlertDialog.kt:260)");
            }
            l(function0, eVar, jVar, v.e(527420759, true, new c(function9, function5, function6, x1Var, j6, f7, j7, j8, j9, function8, function7), mVarA, 54), mVarA, (i8 & 14) | 3072 | ((i8 >> 3) & 112) | ((i10 >> 3) & 896), 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.b
                public final Object invoke(Object obj, Object obj2) {
                    return C0307g.k(function0, function2, eVar, function3, function4, function5, function6, x1Var, j6, j7, j8, j9, f6, jVar, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0, Function2 function2, e eVar, Function2 function3, Function2 function4, Function2 function5, Function2 function6, x1 x1Var, long j6, long j7, long j8, long j9, float f6, androidx.compose.ui.window.j jVar, int i6, int i7, m mVar, int i8) {
        j(function0, function2, eVar, function3, function4, function5, function6, x1Var, j6, j7, j8, j9, f6, jVar, mVar, b3.a(i6 | 1), b3.a(i7));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void l(@NotNull final Function0<Unit> function0, @Nullable e eVar, @Nullable androidx.compose.ui.window.j jVar, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        androidx.compose.ui.window.j jVar2;
        int i10;
        int i11;
        boolean z5;
        e eVar3;
        final androidx.compose.ui.window.j jVar3;
        w3 w3VarC;
        m mVarA = mVar.A(24925658);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i12 = i7 & 2;
        if (i12 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    jVar2 = jVar;
                    if (mVarA.changed(jVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 3072;
                } else if ((i6 & 3072) == 0) {
                    if (mVarA.P(function2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                if ((i8 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i12 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i9 != 0) {
                        jVar2 = new androidx.compose.ui.window.j(false, false, false, 7, (DefaultConstructorMarker) null);
                    }
                    if (w.P()) {
                        w.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
                    }
                    ((h0) mVarA.l(f13382i)).a(new i0(function0, eVar3, jVar2, function2), mVarA, 0);
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                }
                jVar3 = jVar2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final e eVar4 = eVar3;
                    w3VarC.a(new Function2() { // from class: i1.e
                        public final Object invoke(Object obj, Object obj2) {
                            return C0307g.m(function0, eVar4, jVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            jVar2 = jVar;
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA.P(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i12 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    jVar2 = new androidx.compose.ui.window.j(false, false, false, 7, (DefaultConstructorMarker) null);
                }
                if (w.P()) {
                    w.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
                }
                ((h0) mVarA.l(f13382i)).a(new i0(function0, eVar3, jVar2, function2), mVarA, 0);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            jVar3 = jVar2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar5 = eVar3;
                w3VarC.a(new Function2() { // from class: i1.e
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.m(function0, eVar5, jVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                jVar2 = jVar;
                if (mVarA.changed(jVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA.P(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i12 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (i9 != 0) {
                    jVar2 = new androidx.compose.ui.window.j(false, false, false, 7, (DefaultConstructorMarker) null);
                }
                if (w.P()) {
                    w.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
                }
                ((h0) mVarA.l(f13382i)).a(new i0(function0, eVar3, jVar2, function2), mVarA, 0);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            jVar3 = jVar2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e eVar6 = eVar3;
                w3VarC.a(new Function2() { // from class: i1.e
                    public final Object invoke(Object obj, Object obj2) {
                        return C0307g.m(function0, eVar6, jVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        jVar2 = jVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA.P(function2)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i8 |= i11;
        }
        if ((i8 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i12 != 0) {
                eVar3 = e.INSTANCE;
            } else {
                eVar3 = eVar2;
            }
            if (i9 != 0) {
                jVar2 = new androidx.compose.ui.window.j(false, false, false, 7, (DefaultConstructorMarker) null);
            }
            if (w.P()) {
                w.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
            }
            ((h0) mVarA.l(f13382i)).a(new i0(function0, eVar3, jVar2, function2), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        jVar3 = jVar2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e eVar7 = eVar3;
            w3VarC.a(new Function2() { // from class: i1.e
                public final Object invoke(Object obj, Object obj2) {
                    return C0307g.m(function0, eVar7, jVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, e eVar, androidx.compose.ui.window.j jVar, Function2 function2, int i6, int i7, m mVar, int i8) {
        l(function0, eVar, jVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 n() {
        return p5.f14509a;
    }

    public static final float u() {
        return f13375b;
    }

    public static final float v() {
        return f13374a;
    }
}
