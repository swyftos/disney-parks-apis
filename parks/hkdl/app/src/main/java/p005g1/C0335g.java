package p005g1;

import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.window.j;
import com.baidu.location.LocationConst;
import h1.z1;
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
import p008k1.b0;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.g2;
import p008k1.h2;
import p008k1.k2;
import p008k1.q3;
import u2.d0;
import u3.h;
import y1.e;

/* JADX INFO: renamed from: g1.g, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a?\u0010\b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a«\u0001\u0010\u0018\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u008f\u0001\u0010\u001c\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010 \u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00162\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b \u0010!\"\u001a\u0010&\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u001a\u0010)\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%\"\u0014\u0010+\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#\"\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010#\"\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00102\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100\"\u0014\u00104\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100\"\u0014\u00105\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100\" \u0010<\u001a\b\u0012\u0004\u0012\u000207068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/window/j;", "properties", "content", "l", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "confirmButton", "dismissButton", "icon", "title", "text", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "iconContentColor", "titleContentColor", "textContentColor", "Lu3/h;", "tonalElevation", "j", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;JJJJFLandroidx/compose/ui/window/j;Landroidx/compose/runtime/Composer;II)V", "buttons", "buttonContentColor", "f", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;JFJJJJLandroidx/compose/runtime/Composer;III)V", "mainAxisSpacing", "crossAxisSpacing", "h", "(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "a", "F", "v", "()F", "DialogMinWidth", "b", "u", "DialogMaxWidth", "c", "ButtonsMainAxisSpacing", "d", "ButtonsCrossAxisSpacing", "Landroidx/compose/foundation/layout/r2;", "e", "Landroidx/compose/foundation/layout/r2;", "DialogPadding", "IconPadding", "g", "TitlePadding", "TextPadding", "Lk1/g2;", "Lg1/j0;", "i", "Lk1/g2;", "getLocalBasicAlertDialogOverride", "()Lk1/g2;", "LocalBasicAlertDialogOverride", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,513:1\n75#2:514\n1282#3,6:515\n79#4:521\n77#4,8:522\n86#4,3:539\n89#4,2:548\n93#4:553\n347#5,9:530\n356#5,3:550\n4206#6,6:542\n113#7:554\n113#7:555\n113#7:556\n113#7:557\n113#7:558\n113#7:559\n113#7:560\n113#7:561\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt\n*L\n145#1:514\n381#1:515,6\n381#1:521\n381#1:522,8\n381#1:539,3\n381#1:548,2\n381#1:553\n381#1:530,9\n381#1:550,3\n381#1:542,6\n468#1:554\n469#1:555\n471#1:556\n472#1:557\n475#1:558\n476#1:559\n477#1:560\n478#1:561\n*E\n"})
public final class C0335g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final r2 f13305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final r2 f13306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final r2 f13307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final r2 f13308h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13301a = h.h(280);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13302b = h.h(560);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13303c = h.h(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13304d = h.h(12);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final g2<j0> f13309i = b0.h(null, new Function0() { // from class: g1.c
        public final Object invoke() {
            return C0335g.n();
        }
    }, 1, null);

    /* JADX INFO: renamed from: g1.g$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,513:1\n87#2:514\n84#2,9:515\n94#2:595\n79#3,6:524\n86#3,3:539\n89#3,2:548\n79#3,6:561\n86#3,3:576\n89#3,2:585\n93#3:590\n93#3:594\n347#4,9:530\n356#4:550\n347#4,9:567\n356#4,3:587\n357#4,2:592\n4206#5,6:542\n4206#5,6:579\n70#6:551\n67#6,9:552\n77#6:591\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1\n*L\n316#1:514\n316#1:515,9\n316#1:595\n316#1:524,6\n316#1:539,3\n316#1:548,2\n359#1:561,6\n359#1:576,3\n359#1:585,2\n359#1:590\n316#1:594\n316#1:530,9\n316#1:550\n359#1:567,9\n359#1:587,3\n316#1:592,2\n316#1:542,6\n359#1:579,6\n359#1:551\n359#1:552,9\n359#1:591\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f13313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f13314e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f13315f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f13316g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13317h;

        /* JADX INFO: renamed from: g1.g$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$1$1\n*L\n319#1:514\n319#1:515,9\n319#1:554\n319#1:524,6\n319#1:539,3\n319#1:548,2\n319#1:553\n319#1:530,9\n319#1:550,3\n319#1:542,6\n*E\n"})
        static final class C0187a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e0 f13318a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13319b;

            /* JADX WARN: Multi-variable type inference failed */
            C0187a(e0 e0Var, Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f13318a = e0Var;
                this.f13319b = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-1128150638, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:318)");
                }
                e0 e0Var = this.f13318a;
                Modifier modifierL = o2.l(Modifier.INSTANCE, C0335g.f13306f);
                e.Companion companion = e.INSTANCE;
                Modifier modifierB = e0Var.b(modifierL, companion.g());
                Function2<Composer, Integer, Unit> function2 = this.f13319b;
                d0 d0VarI = p.i(companion.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierB);
                w2.g.Companion companion2 = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion2.a();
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
                q3.b(composerA, d0VarI, companion2.e());
                q3.b(composerA, c0VarI, companion2.g());
                Function2<w2.g, Integer, Unit> function2B = companion2.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion2.f());
                v vVar = v.f3649a;
                function2.invoke(composer, 0);
                composer.l();
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: g1.g$a$b */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$2$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$2$1\n*L\n329#1:514\n329#1:515,9\n329#1:554\n329#1:524,6\n329#1:539,3\n329#1:548,2\n329#1:553\n329#1:530,9\n329#1:550,3\n329#1:542,6\n*E\n"})
        static final class b implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e0 f13320a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13321b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13322c;

            /* JADX WARN: Multi-variable type inference failed */
            b(e0 e0Var, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
                this.f13320a = e0Var;
                this.f13321b = function2;
                this.f13322c = function3;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(71284337, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:328)");
                }
                Modifier modifierB = this.f13320a.b(o2.l(Modifier.INSTANCE, C0335g.f13307g), this.f13321b == null ? e.INSTANCE.k() : e.INSTANCE.g());
                Function2<Composer, Integer, Unit> function2 = this.f13322c;
                d0 d0VarI = p.i(e.INSTANCE.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierB);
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
                q3.b(composerA, d0VarI, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                Function2<w2.g, Integer, Unit> function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                v vVar = v.f3649a;
                function2.invoke(composer, 0);
                composer.l();
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: g1.g$a$c */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n*L\n350#1:514\n350#1:515,9\n350#1:554\n350#1:524,6\n350#1:539,3\n350#1:548,2\n350#1:553\n350#1:530,9\n350#1:550,3\n350#1:542,6\n*E\n"})
        static final class c implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e0 f13323a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13324b;

            /* JADX WARN: Multi-variable type inference failed */
            c(e0 e0Var, Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f13323a = e0Var;
                this.f13324b = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(705583346, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:349)");
                }
                e0 e0Var = this.f13323a;
                Modifier modifierL = o2.l(e0Var.a(Modifier.INSTANCE, 1.0f, false), C0335g.f13308h);
                e.Companion companion = e.INSTANCE;
                Modifier modifierB = e0Var.b(modifierL, companion.k());
                Function2<Composer, Integer, Unit> function2 = this.f13324b;
                d0 d0VarI = p.i(companion.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierB);
                w2.g.Companion companion2 = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion2.a();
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
                q3.b(composerA, d0VarI, companion2.e());
                q3.b(composerA, c0VarI, companion2.g());
                Function2<w2.g, Integer, Unit> function2B = companion2.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion2.f());
                v vVar = v.f3649a;
                function2.invoke(composer, 0);
                composer.l();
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
        a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, long j6, long j7, long j8, long j9, Function2<? super Composer, ? super Integer, Unit> function5) {
            this.f13310a = function2;
            this.f13311b = function3;
            this.f13312c = function4;
            this.f13313d = j6;
            this.f13314e = j7;
            this.f13315f = j8;
            this.f13316g = j9;
            this.f13317h = function5;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-652798794, i6, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:315)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierL = o2.l(companion, C0335g.f13305e);
            Function2<Composer, Integer, Unit> function2 = this.f13310a;
            Function2<Composer, Integer, Unit> function3 = this.f13311b;
            Function2<Composer, Integer, Unit> function4 = this.f13312c;
            long j6 = this.f13313d;
            long j7 = this.f13314e;
            long j8 = this.f13315f;
            long j9 = this.f13316g;
            Function2<Composer, Integer, Unit> function5 = this.f13317h;
            i.m mVarK = i.f3440a.k();
            e.Companion companion2 = e.INSTANCE;
            d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, companion2.k(), composer, 0);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierL);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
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
            q3.b(composerA, d0VarA, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            f0 f0Var = f0.f3379a;
            if (function2 == null) {
                composer.v(346092326);
            } else {
                composer.v(346092327);
                b0.c(n2.a().d(i0.l(j6)), s1.v.e(-1128150638, true, new C0187a(f0Var, function2), composer, 54), composer, h2.f19058i | 48);
            }
            composer.t();
            if (function3 == null) {
                composer.v(346396529);
                composer.t();
            } else {
                composer.v(346396530);
                z1.b(j7, zh.e(j1.p.f18012a.f(), composer, 6), s1.v.e(71284337, true, new b(f0Var, function2, function3), composer, 54), composer, 384);
                composer.t();
            }
            if (function4 == null) {
                composer.v(347174009);
            } else {
                composer.v(347174010);
                z1.b(j8, zh.e(j1.p.f18012a.i(), composer, 6), s1.v.e(705583346, true, new c(f0Var, function4), composer, 54), composer, 384);
            }
            composer.t();
            Modifier modifierB = f0Var.b(companion, companion2.j());
            d0 d0VarI = p.i(companion2.o(), false);
            int iA2 = g.a(composer, 0);
            c0 c0VarI2 = composer.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierB);
            Function0<w2.g> function0A2 = companion3.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarI, companion3.e());
            q3.b(composerA2, c0VarI2, companion3.g());
            Function2<w2.g, Integer, Unit> function2B2 = companion3.b();
            if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE2, companion3.f());
            v vVar = v.f3649a;
            z1.b(j9, zh.e(j1.p.f18012a.b(), composer, 6), function5, composer, 0);
            composer.l();
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: g1.g$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,513:1\n34#2,6:514\n70#2,4:520\n70#2,6:524\n75#2:530\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n417#1:514,6\n444#1:520,4\n460#1:524,6\n444#1:530\n*E\n"})
    static final class b implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f13326b;

        b(float f6, float f7) {
            this.f13325a = f6;
            this.f13326b = f7;
        }

        private static final boolean d(List<androidx.compose.ui.layout.v> list, Ref.IntRef intRef, m mVar, float f6, long j6, androidx.compose.ui.layout.v vVar) {
            return list.isEmpty() || (intRef.element + mVar.o1(f6)) + vVar.getWidth() <= u3.b.l(j6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(List list, m mVar, float f6, int i6, List list2, androidx.compose.ui.layout.v.a aVar) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                List list3 = (List) list.get(i7);
                int size2 = list3.size();
                int[] iArr = new int[size2];
                int i8 = 0;
                while (i8 < size2) {
                    iArr[i8] = ((androidx.compose.ui.layout.v) list3.get(i8)).getWidth() + (i8 < CollectionsKt.getLastIndex(list3) ? mVar.o1(f6) : 0);
                    i8++;
                }
                int[] iArr2 = new int[size2];
                i.f3440a.f().c(mVar, i6, iArr, mVar.getLayoutDirection(), iArr2);
                int size3 = list3.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    androidx.compose.ui.layout.v.a.J(aVar, (androidx.compose.ui.layout.v) list3.get(i9), iArr2[i9], ((Number) list2.get(i7)).intValue(), 0.0f, 4, null);
                }
            }
            return Unit.INSTANCE;
        }

        private static final void h(List<List<androidx.compose.ui.layout.v>> list, Ref.IntRef intRef, m mVar, float f6, List<androidx.compose.ui.layout.v> list2, List<Integer> list3, Ref.IntRef intRef2, List<Integer> list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
            if (!list.isEmpty()) {
                intRef.element += mVar.o1(f6);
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

        @Override // u2.d0
        public final u2.e0 e(final m mVar, List<? extends u2.c0> list, long j6) {
            List<? extends u2.c0> list2 = list;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            ArrayList arrayList4 = new ArrayList();
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.IntRef intRef4 = new Ref.IntRef();
            float f6 = this.f13325a;
            ArrayList arrayList5 = arrayList3;
            float f7 = this.f13326b;
            int size = list2.size();
            int i6 = 0;
            while (i6 < size) {
                ArrayList arrayList6 = arrayList;
                androidx.compose.ui.layout.v vVarN0 = list2.get(i6).n0(j6);
                int i7 = i6;
                if (!d(arrayList4, intRef3, mVar, f6, j6, vVarN0)) {
                    Ref.IntRef intRef5 = intRef4;
                    ArrayList arrayList7 = arrayList2;
                    ArrayList arrayList8 = arrayList4;
                    Ref.IntRef intRef6 = intRef;
                    ArrayList arrayList9 = arrayList5;
                    h(arrayList6, intRef2, mVar, f7, arrayList8, arrayList7, intRef5, arrayList9, intRef6, intRef3);
                    arrayList4 = arrayList8;
                    arrayList2 = arrayList7;
                    intRef4 = intRef5;
                    arrayList5 = arrayList9;
                    intRef = intRef6;
                    arrayList6 = arrayList6;
                }
                Ref.IntRef intRef7 = intRef2;
                if (!arrayList4.isEmpty()) {
                    intRef3.element += mVar.o1(f6);
                }
                arrayList4.add(vVarN0);
                intRef3.element += vVarN0.getWidth();
                intRef4.element = Math.max(intRef4.element, vVarN0.getHeight());
                i6 = i7 + 1;
                list2 = list;
                intRef2 = intRef7;
                size = size;
                arrayList = arrayList6;
            }
            final ArrayList arrayList10 = arrayList;
            Ref.IntRef intRef8 = intRef2;
            if (!arrayList4.isEmpty()) {
                h(arrayList10, intRef8, mVar, this.f13326b, arrayList4, arrayList2, intRef4, arrayList5, intRef, intRef3);
            }
            final int iMax = Math.max(intRef.element, u3.b.n(j6));
            int iMax2 = Math.max(intRef8.element, u3.b.m(j6));
            final float f8 = this.f13325a;
            final ArrayList arrayList11 = arrayList5;
            return m.q1(mVar, iMax, iMax2, null, new Function1() { // from class: g1.h
                public final Object invoke(Object obj) {
                    return C0335g.b.g(arrayList10, mVar, f8, iMax, arrayList11, (androidx.compose.ui.layout.v.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: renamed from: g1.g$c */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ x1 f13330d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f13331e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f13332f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f13333g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f13334h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f13335i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13336j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13337k;

        /* JADX INFO: renamed from: g1.g$c$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13338a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13339b;

            /* JADX INFO: renamed from: g1.g$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0188a implements Function2<Composer, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<Composer, Integer, Unit> f13340a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<Composer, Integer, Unit> f13341b;

                /* JADX WARN: Multi-variable type inference failed */
                C0188a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
                    this.f13340a = function2;
                    this.f13341b = function3;
                }

                public final void a(Composer composer, int i6) {
                    if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                        composer.r();
                        return;
                    }
                    if (d.P()) {
                        d.Y(-459506658, i6, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:272)");
                    }
                    Function2<Composer, Integer, Unit> function2 = this.f13340a;
                    if (function2 == null) {
                        composer.v(-1102039173);
                    } else {
                        composer.v(795734342);
                        function2.invoke(composer, 0);
                    }
                    composer.t();
                    this.f13341b.invoke(composer, 0);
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
            a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3) {
                this.f13338a = function2;
                this.f13339b = function3;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(1367541877, i6, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous> (AlertDialog.kt:268)");
                }
                C0335g.h(C0335g.f13303c, C0335g.f13304d, s1.v.e(-459506658, true, new C0188a(this.f13338a, this.f13339b), composer, 54), composer, 438);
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
        c(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, x1 x1Var, long j6, float f6, long j7, long j8, long j9, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6) {
            this.f13327a = function2;
            this.f13328b = function3;
            this.f13329c = function4;
            this.f13330d = x1Var;
            this.f13331e = j6;
            this.f13332f = f6;
            this.f13333g = j7;
            this.f13334h = j8;
            this.f13335i = j9;
            this.f13336j = function5;
            this.f13337k = function6;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(527420759, i6, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous> (AlertDialog.kt:266)");
            }
            C0335g.f(s1.v.e(1367541877, true, new a(this.f13336j, this.f13337k), composer, 54), null, this.f13327a, this.f13328b, this.f13329c, this.f13330d, this.f13331e, this.f13332f, d2.n(j1.p.f18012a.a(), composer, 6), this.f13333g, this.f13334h, this.f13335i, composer, 6, 0, 2);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f6 = 24;
        f13305e = o2.e(h.h(f6));
        float f7 = 16;
        f13306f = o2.i(0.0f, 0.0f, 0.0f, h.h(f7), 7, null);
        f13307g = o2.i(0.0f, 0.0f, 0.0f, h.h(f7), 7, null);
        f13308h = o2.i(0.0f, 0.0f, 0.0f, h.h(f6), 7, null);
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
    public static final void f(final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final x1 x1Var, final long j6, final float f6, final long j7, final long j8, final long j9, final long j10, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        Modifier modifier2;
        Function2<? super Composer, ? super Integer, Unit> function6;
        int i10;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function8;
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
        boolean z6;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Composer composerD = composer.D(1378716401);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        int i21 = i8 & 2;
        if (i21 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i9 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i8 & 4) != 0) {
                i9 |= 384;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i6 & 384) == 0) {
                    if (composerD.R(function6)) {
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
                    if (composerD.R(function7)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i9 |= i11;
                }
                if ((i8 & 16) != 0) {
                    if ((i6 & 24576) == 0) {
                        function8 = function5;
                        if (composerD.R(function8)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i9 |= i12;
                    }
                    if ((i8 & 32) != 0) {
                        if ((i6 & 196608) == 0) {
                            if (composerD.changed(x1Var)) {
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
                                if (composerD.A(j11)) {
                                    i14 = 1048576;
                                } else {
                                    i14 = 524288;
                                }
                                i9 |= i14;
                            }
                        }
                        if ((i8 & 128) != 0) {
                            if ((i6 & 12582912) == 0) {
                                if (composerD.x(f6)) {
                                    i15 = 8388608;
                                } else {
                                    i15 = 4194304;
                                }
                                i9 |= i15;
                            }
                            if ((i8 & 256) != 0) {
                                i9 |= 100663296;
                            } else if ((i6 & 100663296) == 0) {
                                if (composerD.A(j7)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i9 |= i16;
                            }
                            if ((i8 & 512) != 0) {
                                i9 |= 805306368;
                            } else if ((i6 & 805306368) == 0) {
                                if (composerD.A(j8)) {
                                    i17 = 536870912;
                                } else {
                                    i17 = 268435456;
                                }
                                i9 |= i17;
                            }
                            if ((i8 & 1024) != 0) {
                                i18 = i7 | 6;
                            } else if ((i7 & 6) == 0) {
                                if (composerD.A(j9)) {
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
                                    if (composerD.A(j10)) {
                                        i20 = 32;
                                    } else {
                                        i20 = 16;
                                    }
                                    i18 |= i20;
                                }
                                if ((i9 & 306783379) == 306783378 || (i18 & 19) != 18) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (composerD.g(z6, i9 & 1)) {
                                    if (i21 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if (d.P()) {
                                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                    }
                                    int i22 = i9 >> 12;
                                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i22 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i22 & 896) | ((i9 >> 9) & 57344), 104);
                                    if (d.P()) {
                                        d.X();
                                    }
                                    modifier3 = modifier4;
                                } else {
                                    composerD.r();
                                    modifier3 = modifier2;
                                }
                                d3VarF = composerD.F();
                                if (d3VarF != null) {
                                    d3VarF.a(new Function2() { // from class: g1.d
                                        public final Object invoke(Object obj, Object obj2) {
                                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i18 |= 48;
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                if (i21 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (d.P()) {
                                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i23 = i9 >> 12;
                                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i23 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i23 & 896) | ((i9 >> 9) & 57344), 104);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i9 |= 12582912;
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (composerD.A(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (composerD.A(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.A(j9)) {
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
                                if (composerD.A(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                if (i21 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (d.P()) {
                                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i24 = i9 >> 12;
                                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i24 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i24 & 896) | ((i9 >> 9) & 57344), 104);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i25 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i25 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i25 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                            if (composerD.A(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.x(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (composerD.A(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (composerD.A(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.A(j9)) {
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
                                if (composerD.A(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                if (i21 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (d.P()) {
                                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i26 = i9 >> 12;
                                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i26 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i26 & 896) | ((i9 >> 9) & 57344), 104);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i27 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i27 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i27 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i28 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i28 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i28 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i29 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                function8 = function5;
                if ((i8 & 32) != 0) {
                    if ((i6 & 196608) == 0) {
                        if (composerD.changed(x1Var)) {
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
                            if (composerD.A(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.x(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (composerD.A(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (composerD.A(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.A(j9)) {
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
                                if (composerD.A(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                if (i21 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (d.P()) {
                                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i210 = i9 >> 12;
                                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i210 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i210 & 896) | ((i9 >> 9) & 57344), 104);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i211 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i212 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i212 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i212 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i213 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i213 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i213 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                        if (composerD.A(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i214 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i214 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i214 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i215 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i215 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i215 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i216 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i216 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i216 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i217 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i217 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i217 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            function7 = function4;
            if ((i8 & 16) != 0) {
                if ((i6 & 24576) == 0) {
                    function8 = function5;
                    if (composerD.R(function8)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                if ((i8 & 32) != 0) {
                    if ((i6 & 196608) == 0) {
                        if (composerD.changed(x1Var)) {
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
                            if (composerD.A(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.x(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (composerD.A(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (composerD.A(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.A(j9)) {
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
                                if (composerD.A(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                if (i21 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (d.P()) {
                                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i218 = i9 >> 12;
                                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i218 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i218 & 896) | ((i9 >> 9) & 57344), 104);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i219 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i219 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i219 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2110 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2110 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                        if (composerD.A(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2112 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2112 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2113 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2113 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2114 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2114 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2115 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2115 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function8 = function5;
            if ((i8 & 32) != 0) {
                if ((i6 & 196608) == 0) {
                    if (composerD.changed(x1Var)) {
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
                        if (composerD.A(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2116 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2116 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2117 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2117 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2118 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2118 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2119 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2119 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.A(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i21110 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21110 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21111 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.A(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.A(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.A(j9)) {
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
                    if (composerD.A(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21112 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21112 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21113 = i9 >> 12;
                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21113 & 896) | ((i9 >> 9) & 57344), 104);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        modifier2 = modifier;
        if ((i8 & 4) != 0) {
            i9 |= 384;
            function6 = function3;
        } else {
            function6 = function3;
            if ((i6 & 384) == 0) {
                if (composerD.R(function6)) {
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
                if (composerD.R(function7)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            if ((i8 & 16) != 0) {
                if ((i6 & 24576) == 0) {
                    function8 = function5;
                    if (composerD.R(function8)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                if ((i8 & 32) != 0) {
                    if ((i6 & 196608) == 0) {
                        if (composerD.changed(x1Var)) {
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
                            if (composerD.A(j11)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i8 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.x(f6)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i9 |= i15;
                        }
                        if ((i8 & 256) != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (composerD.A(j7)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i9 |= i16;
                        }
                        if ((i8 & 512) != 0) {
                            i9 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (composerD.A(j8)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i9 |= i17;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.A(j9)) {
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
                                if (composerD.A(j10)) {
                                    i20 = 32;
                                } else {
                                    i20 = 16;
                                }
                                i18 |= i20;
                            }
                            if ((i9 & 306783379) == 306783378) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (composerD.g(z6, i9 & 1)) {
                                if (i21 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (d.P()) {
                                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                }
                                int i21114 = i9 >> 12;
                                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21114 & 896) | ((i9 >> 9) & 57344), 104);
                                if (d.P()) {
                                    d.X();
                                }
                                modifier3 = modifier4;
                            } else {
                                composerD.r();
                                modifier3 = modifier2;
                            }
                            d3VarF = composerD.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.d
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i18 |= 48;
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i21115 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21115 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 12582912;
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i21116 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21116 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i21117 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21117 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                        if (composerD.A(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i21118 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21118 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i21119 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21119 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211110 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211110 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211111 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211111 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            function8 = function5;
            if ((i8 & 32) != 0) {
                if ((i6 & 196608) == 0) {
                    if (composerD.changed(x1Var)) {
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
                        if (composerD.A(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i211112 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211112 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211113 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211113 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211114 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211114 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211115 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211115 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.A(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i211116 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211116 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211117 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211117 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.A(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.A(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.A(j9)) {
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
                    if (composerD.A(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i211118 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211118 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i211119 = i9 >> 12;
                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i211119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211119 & 896) | ((i9 >> 9) & 57344), 104);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        function7 = function4;
        if ((i8 & 16) != 0) {
            if ((i6 & 24576) == 0) {
                function8 = function5;
                if (composerD.R(function8)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            if ((i8 & 32) != 0) {
                if ((i6 & 196608) == 0) {
                    if (composerD.changed(x1Var)) {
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
                        if (composerD.A(j11)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i9 |= i14;
                    }
                }
                if ((i8 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    if ((i8 & 256) != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.A(j7)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    if ((i8 & 512) != 0) {
                        i9 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.A(j8)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i9 |= i17;
                    }
                    if ((i8 & 1024) != 0) {
                        i18 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.A(j9)) {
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
                            if (composerD.A(j10)) {
                                i20 = 32;
                            } else {
                                i20 = 16;
                            }
                            i18 |= i20;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            if (i21 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (d.P()) {
                                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                            }
                            int i2111110 = i9 >> 12;
                            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111110 & 896) | ((i9 >> 9) & 57344), 104);
                            if (d.P()) {
                                d.X();
                            }
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.d
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i18 |= 48;
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111111 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111111 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 12582912;
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111112 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111112 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111113 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111113 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.A(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111114 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111114 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111115 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111115 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.A(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.A(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.A(j9)) {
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
                    if (composerD.A(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111116 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111116 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i2111117 = i9 >> 12;
                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111117 & 896) | ((i9 >> 9) & 57344), 104);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        function8 = function5;
        if ((i8 & 32) != 0) {
            if ((i6 & 196608) == 0) {
                if (composerD.changed(x1Var)) {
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
                    if (composerD.A(j11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i9 |= i14;
                }
            }
            if ((i8 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                if ((i8 & 256) != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.A(j7)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                if ((i8 & 512) != 0) {
                    i9 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.A(j8)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
                if ((i8 & 1024) != 0) {
                    i18 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.A(j9)) {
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
                        if (composerD.A(j10)) {
                            i20 = 32;
                        } else {
                            i20 = 16;
                        }
                        i18 |= i20;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        if (i21 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (d.P()) {
                            d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                        }
                        int i2111118 = i9 >> 12;
                        pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111118 & 896) | ((i9 >> 9) & 57344), 104);
                        if (d.P()) {
                            d.X();
                        }
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.d
                            public final Object invoke(Object obj, Object obj2) {
                                return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i18 |= 48;
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i2111119 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i2111119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111119 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 12582912;
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.A(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.A(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.A(j9)) {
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
                    if (composerD.A(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21111110 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21111110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111110 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21111111 = i9 >> 12;
                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21111111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111111 & 896) | ((i9 >> 9) & 57344), 104);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.A(j11)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i9 |= i14;
            }
        }
        if ((i8 & 128) != 0) {
            if ((i6 & 12582912) == 0) {
                if (composerD.x(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            if ((i8 & 256) != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.A(j7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            if ((i8 & 512) != 0) {
                i9 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.A(j8)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
            if ((i8 & 1024) != 0) {
                i18 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.A(j9)) {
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
                    if (composerD.A(j10)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i18 |= i20;
                }
                if ((i9 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    if (i21 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (d.P()) {
                        d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                    }
                    int i21111112 = i9 >> 12;
                    pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21111112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111112 & 896) | ((i9 >> 9) & 57344), 104);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.d
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i18 |= 48;
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21111113 = i9 >> 12;
                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21111113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111113 & 896) | ((i9 >> 9) & 57344), 104);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 12582912;
        if ((i8 & 256) != 0) {
            i9 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (composerD.A(j7)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i9 |= i16;
        }
        if ((i8 & 512) != 0) {
            i9 |= 805306368;
        } else if ((i6 & 805306368) == 0) {
            if (composerD.A(j8)) {
                i17 = 536870912;
            } else {
                i17 = 268435456;
            }
            i9 |= i17;
        }
        if ((i8 & 1024) != 0) {
            i18 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (composerD.A(j9)) {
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
                if (composerD.A(j10)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i18 |= i20;
            }
            if ((i9 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                if (i21 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (d.P()) {
                    d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                }
                int i21111114 = i9 >> 12;
                pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21111114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111114 & 896) | ((i9 >> 9) & 57344), 104);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.d
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i18 |= 48;
        if ((i9 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (composerD.g(z6, i9 & 1)) {
            if (i21 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (d.P()) {
                d.Y(1378716401, i9, i18, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
            }
            int i21111115 = i9 >> 12;
            pd.c(modifier4, x1Var, j11, 0L, f6, 0.0f, null, s1.v.e(-652798794, true, new a(function6, function7, function8, j8, j9, j10, j7, function2), composerD, 54), composerD, ((i9 >> 3) & 14) | 12582912 | (i21111115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21111115 & 896) | ((i9 >> 9) & 57344), 104);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.d
                public final Object invoke(Object obj, Object obj2) {
                    return C0335g.g(function2, modifier3, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, Modifier modifier, Function2 function3, Function2 function4, Function2 function5, x1 x1Var, long j6, float f6, long j7, long j8, long j9, long j10, int i6, int i7, int i8, Composer composer, int i9) {
        f(function2, modifier, function3, function4, function5, x1Var, j6, f6, j7, j8, j9, j10, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    public static final void h(final float f6, final float f7, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-917637668);
        if ((i6 & 6) == 0) {
            i7 = (composerD.x(f6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.x(f7) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (d.P()) {
                d.Y(-917637668, i7, -1, "androidx.compose.material3.AlertDialogFlowRow (AlertDialog.kt:379)");
            }
            boolean z6 = ((i7 & 14) == 4) | ((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
            Object objO = composerD.O();
            if (z6 || objO == Composer.INSTANCE.a()) {
                objO = new b(f6, f7);
                composerD.I(objO);
            }
            d0 d0Var = (d0) objO;
            int i8 = (i7 >> 6) & 14;
            Modifier.Companion companion = Modifier.INSTANCE;
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            int i9 = ((i8 << 6) & 896) | 6;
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
            function2.invoke(composerD, Integer.valueOf((i9 >> 6) & 14));
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.f
                public final Object invoke(Object obj, Object obj2) {
                    return C0335g.i(f6, f7, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(float f6, float f7, Function2 function2, int i6, Composer composer, int i7) {
        h(f6, f7, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void j(final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final Function2<? super Composer, ? super Integer, Unit> function6, final x1 x1Var, final long j6, final long j7, final long j8, final long j9, final float f6, final j jVar, Composer composer, final int i6, final int i7) {
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function7;
        Function2<? super Composer, ? super Integer, Unit> function8;
        Function2<? super Composer, ? super Integer, Unit> function9;
        int i9;
        float f7;
        Composer composerD = composer.D(-867616355);
        if ((i6 & 6) == 0) {
            i8 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            function7 = function2;
            i8 |= composerD.R(function7) ? 32 : 16;
        } else {
            function7 = function2;
        }
        if ((i6 & 384) == 0) {
            i8 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            function8 = function3;
            i8 |= composerD.R(function8) ? 2048 : 1024;
        } else {
            function8 = function3;
        }
        if ((i6 & 24576) == 0) {
            function9 = function4;
            i8 |= composerD.R(function9) ? 16384 : 8192;
        } else {
            function9 = function4;
        }
        if ((i6 & 196608) == 0) {
            i8 |= composerD.R(function5) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i8 |= composerD.R(function6) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i8 |= composerD.changed(x1Var) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i8 |= composerD.A(j6) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i8 |= composerD.A(j7) ? 536870912 : 268435456;
        }
        if ((i7 & 6) == 0) {
            i9 = i7 | (composerD.A(j8) ? 4 : 2);
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= composerD.A(j9) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            f7 = f6;
            i9 |= composerD.x(f7) ? 256 : 128;
        } else {
            f7 = f6;
        }
        if ((i7 & 3072) == 0) {
            i9 |= composerD.changed(jVar) ? 2048 : 1024;
        }
        int i10 = i9;
        if (composerD.g(((i8 & 306783379) == 306783378 && (i10 & 1171) == 1170) ? false : true, i8 & 1)) {
            if (d.P()) {
                d.Y(-867616355, i8, i10, "androidx.compose.material3.AlertDialogImpl (AlertDialog.kt:260)");
            }
            l(function0, modifier, jVar, s1.v.e(527420759, true, new c(function9, function5, function6, x1Var, j6, f7, j7, j8, j9, function8, function7), composerD, 54), composerD, (i8 & 14) | 3072 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i10 >> 3) & 896), 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.b
                public final Object invoke(Object obj, Object obj2) {
                    return C0335g.k(function0, function2, modifier, function3, function4, function5, function6, x1Var, j6, j7, j8, j9, f6, jVar, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0, Function2 function2, Modifier modifier, Function2 function3, Function2 function4, Function2 function5, Function2 function6, x1 x1Var, long j6, long j7, long j8, long j9, float f6, j jVar, int i6, int i7, Composer composer, int i8) {
        j(function0, function2, modifier, function3, function4, function5, function6, x1Var, j6, j7, j8, j9, f6, jVar, composer, k2.a(i6 | 1), k2.a(i7));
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
    public static final void l(final Function0<Unit> function0, Modifier modifier, j jVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        j jVar2;
        int i10;
        int i11;
        boolean z6;
        Modifier modifier3;
        final j jVar3;
        d3 d3VarF;
        Composer composerD = composer.D(24925658);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i12 = i7 & 2;
        if (i12 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    jVar2 = jVar;
                    if (composerD.changed(jVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i7 & 8) != 0) {
                    i8 |= 3072;
                } else if ((i6 & 3072) == 0) {
                    if (composerD.R(function2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                if ((i8 & 1171) != 1170) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i8 & 1)) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i9 != 0) {
                        jVar2 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    }
                    if (d.P()) {
                        d.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
                    }
                    ((j0) composerD.p(f13309i)).a(new k0(function0, modifier3, jVar2, function2), composerD, 0);
                    if (d.P()) {
                        d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                jVar3 = jVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier4 = modifier3;
                    d3VarF.a(new Function2() { // from class: g1.e
                        public final Object invoke(Object obj, Object obj2) {
                            return C0335g.m(function0, modifier4, jVar3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            jVar2 = jVar;
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    jVar2 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                }
                if (d.P()) {
                    d.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
                }
                ((j0) composerD.p(f13309i)).a(new k0(function0, modifier3, jVar2, function2), composerD, 0);
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            jVar3 = jVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier5 = modifier3;
                d3VarF.a(new Function2() { // from class: g1.e
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.m(function0, modifier5, jVar3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                jVar2 = jVar;
                if (composerD.changed(jVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    jVar2 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                }
                if (d.P()) {
                    d.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
                }
                ((j0) composerD.p(f13309i)).a(new k0(function0, modifier3, jVar2, function2), composerD, 0);
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            jVar3 = jVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier6 = modifier3;
                d3VarF.a(new Function2() { // from class: g1.e
                    public final Object invoke(Object obj, Object obj2) {
                        return C0335g.m(function0, modifier6, jVar3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        jVar2 = jVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerD.R(function2)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i8 |= i11;
        }
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                jVar2 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
            }
            if (d.P()) {
                d.Y(24925658, i8, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
            }
            ((j0) composerD.p(f13309i)).a(new k0(function0, modifier3, jVar2, function2), composerD, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        jVar3 = jVar2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier7 = modifier3;
            d3VarF.a(new Function2() { // from class: g1.e
                public final Object invoke(Object obj, Object obj2) {
                    return C0335g.m(function0, modifier7, jVar3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, Modifier modifier, j jVar, Function2 function2, int i6, int i7, Composer composer, int i8) {
        l(function0, modifier, jVar, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n() {
        return l5.f13872a;
    }

    public static final float u() {
        return f13302b;
    }

    public static final float v() {
        return f13301a;
    }
}
