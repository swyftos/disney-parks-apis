package b0;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.d3;
import p008k1.q3;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aH\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aP\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a<\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a:\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001af\u0010!\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052%\b\u0002\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b!\u0010\"\u001a#\u0010&\u001a\u00020\r2\b\b\u0003\u0010$\u001a\u00020#2\b\b\u0003\u0010%\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'\u001a/\u0010,\u001a\u00020\u001b*\u00020(2\b\b\u0001\u0010)\u001a\u00020#2\b\b\u0001\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010-\u001a)\u0010/\u001a\u0004\u0018\u00010.*\u00020(2\b\b\u0001\u0010)\u001a\u00020#2\b\b\u0001\u0010*\u001a\u00020#H\u0002¢\u0006\u0004\b/\u00100\u001a\u001d\u00101\u001a\u00020\u001b*\u0004\u0018\u00010.2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b1\u00102\u001a\u001d\u00103\u001a\u00020\u001b*\u0004\u0018\u00010.2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u00102\"\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106\" \u0010>\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u0010=\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Landroidx/compose/ui/window/q;", "popupPositionProvider", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lb0/o;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", "o", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Lb0/h;", "colors", "n", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lb0/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "i", "(Landroidx/compose/ui/Modifier;Lb0/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/e0;", "content", "g", "(Lb0/h;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "label", "", "enabled", "Landroidx/compose/ui/graphics/i0;", "Lkotlin/ParameterName;", "name", "iconColor", "leadingIcon", "onClick", "k", "(Ljava/lang/String;ZLb0/h;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "", "backgroundStyleId", "foregroundStyleId", "r", "(IILandroidx/compose/runtime/Composer;II)Lb0/h;", "Landroid/content/Context;", "resId", "attrId", "defaultColor", "u", "(Landroid/content/Context;IIJ)J", "Landroid/content/res/ColorStateList;", "v", "(Landroid/content/Context;II)Landroid/content/res/ColorStateList;", "t", "(Landroid/content/res/ColorStateList;J)J", "s", "Landroidx/compose/ui/window/r;", "a", "Landroidx/compose/ui/window/r;", "DefaultPopupProperties", "b", "Lb0/h;", "getDefaultContextMenuColors", "()Lb0/h;", "getDefaultContextMenuColors$annotations", "()V", "DefaultContextMenuColors", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,443:1\n87#2:444\n84#2,9:445\n94#2:484\n80#3,6:454\n87#3,3:469\n90#3,2:478\n94#3:483\n80#3,6:497\n87#3,3:512\n90#3,2:521\n80#3,6:534\n87#3,3:549\n90#3,2:558\n94#3:563\n94#3:567\n391#4,9:460\n400#4,3:480\n391#4,9:503\n400#4:523\n391#4,9:540\n400#4,3:560\n401#4,2:565\n4360#5,6:472\n4360#5,6:515\n4360#5,6:552\n1282#6,6:485\n1282#6,6:571\n99#7,6:491\n106#7:568\n70#8:524\n67#8,9:525\n77#8:564\n75#9:569\n75#9:570\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n*L\n160#1:444\n160#1:445,9\n160#1:484\n160#1:454,6\n160#1:469,3\n160#1:478,2\n160#1:483\n198#1:497,6\n198#1:512,3\n198#1:521,2\n218#1:534,6\n218#1:549,3\n218#1:558,2\n218#1:563\n198#1:567\n160#1:460,9\n160#1:480,3\n198#1:503,9\n198#1:523\n218#1:540,9\n218#1:560,3\n198#1:565,2\n160#1:472,6\n198#1:515,6\n218#1:552,6\n203#1:485,6\n386#1:571,6\n198#1:491,6\n198#1:568\n218#1:524\n218#1:525,9\n218#1:564\n385#1:569\n386#1:570\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.compose.ui.window.r f8963a = new androidx.compose.ui.window.r(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ContextMenuColors f8964b;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt$ContextMenuColumnBuilder$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,443:1\n1282#2,6:444\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt$ContextMenuColumnBuilder$1\n*L\n144#1:444,6\n*E\n"})
    static final class a implements Function3<e0, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<o, Unit> f8965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContextMenuColors f8966b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super o, Unit> function1, ContextMenuColors contextMenuColors) {
            this.f8965a = function1;
            this.f8966b = contextMenuColors;
        }

        public final void a(e0 e0Var, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(860259975, i6, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder.<anonymous> (ContextMenuUi.android.kt:143)");
            }
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new o();
                composer.I(objO);
            }
            o oVar = (o) objO;
            Function1<o, Unit> function1 = this.f8965a;
            ContextMenuColors contextMenuColors = this.f8966b;
            oVar.d();
            function1.invoke(oVar);
            oVar.b(contextMenuColors, composer, 0);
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
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Modifier f8967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContextMenuColors f8968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<o, Unit> f8969c;

        /* JADX WARN: Multi-variable type inference failed */
        b(Modifier modifier, ContextMenuColors contextMenuColors, Function1<? super o, Unit> function1) {
            this.f8967a = modifier;
            this.f8968b = contextMenuColors;
            this.f8969c = function1;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(795909757, i6, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:132)");
            }
            y.i(this.f8967a, this.f8968b, this.f8969c, composer, 0, 0);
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
        i0.Companion companion = i0.INSTANCE;
        f8964b = new ContextMenuColors(companion.j(), companion.a(), companion.a(), i0.p(companion.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), i0.p(companion.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0139  */
    /* JADX WARN: Code duplicated, block: B:60:0x0166  */
    /* JADX WARN: Code duplicated, block: B:61:0x016a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void g(ContextMenuColors contextMenuColors, Modifier modifier, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        ContextMenuColors contextMenuColors2;
        int i8;
        Modifier modifier2;
        int i9;
        boolean z6;
        Modifier modifier3;
        d3 d3VarF;
        int iHashCode;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        Composer composerD = composer.D(621449936);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            contextMenuColors2 = contextMenuColors;
        } else if ((i6 & 6) == 0) {
            contextMenuColors2 = contextMenuColors;
            i8 = (composerD.changed(contextMenuColors2) ? 4 : 2) | i6;
        } else {
            contextMenuColors2 = contextMenuColors;
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (composerD.R(function3)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            if ((i8 & 147) != 146) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(621449936, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:158)");
                }
                p pVar = p.f8910a;
                Modifier modifierI = k2.i(o2.p(t1.b(androidx.compose.foundation.h.d(c2.l.b(modifier3, pVar.j(), n0.h.d(pVar.c()), false, 0L, 0L, 28, null), contextMenuColors2.getBackgroundColor(), null, 2, null), v1.Max), 0.0f, pVar.k(), 1, null), k2.d(0, composerD, 0, 1), false, null, false, 14, null);
                int i11 = (i8 << 3) & 7168;
                d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.k(), composerD, 0);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierI);
                w2.g.Companion companion = w2.g.INSTANCE;
                function0A = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                function3.invoke(f0.f3379a, composerD, Integer.valueOf(((i11 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final ContextMenuColors contextMenuColors3 = contextMenuColors2;
                final Modifier modifier4 = modifier3;
                d3VarF.a(new Function2() { // from class: b0.s
                    public final Object invoke(Object obj, Object obj2) {
                        return y.h(contextMenuColors3, modifier4, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (composerD.R(function3)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        if ((i8 & 147) != 146) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(621449936, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:158)");
            }
            p pVar2 = p.f8910a;
            Modifier modifierI2 = k2.i(o2.p(t1.b(androidx.compose.foundation.h.d(c2.l.b(modifier3, pVar2.j(), n0.h.d(pVar2.c()), false, 0L, 0L, 28, null), contextMenuColors2.getBackgroundColor(), null, 2, null), v1.Max), 0.0f, pVar2.k(), 1, null), k2.d(0, composerD, 0, 1), false, null, false, 14, null);
            int i12 = (i8 << 3) & 7168;
            d0 d0VarA2 = b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.k(), composerD, 0);
            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierI2);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            function0A = companion2.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA2, companion2.e());
            q3.b(composerA, c0VarI2, companion2.g());
            function2B = companion2.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, companion2.f());
            function3.invoke(f0.f3379a, composerD, Integer.valueOf(((i12 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final ContextMenuColors contextMenuColors4 = contextMenuColors2;
            final Modifier modifier5 = modifier3;
            d3VarF.a(new Function2() { // from class: b0.s
                public final Object invoke(Object obj, Object obj2) {
                    return y.h(contextMenuColors4, modifier5, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ContextMenuColors contextMenuColors, Modifier modifier, Function3 function3, int i6, int i7, Composer composer, int i8) {
        g(contextMenuColors, modifier, function3, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void i(Modifier modifier, ContextMenuColors contextMenuColors, final Function1<? super o, Unit> function1, Composer composer, final int i6, final int i7) {
        int i8;
        final Modifier modifier2;
        final ContextMenuColors contextMenuColors2;
        Composer composerD = composer.D(-1430784946);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.changed(contextMenuColors) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i10 != 0) {
                contextMenuColors = f8964b;
            }
            ContextMenuColors contextMenuColors3 = contextMenuColors;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1430784946, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.android.kt:141)");
            }
            g(contextMenuColors3, modifier3, s1.v.e(860259975, true, new a(function1, contextMenuColors3), composerD, 54), composerD, ((i8 >> 3) & 14) | 384 | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            contextMenuColors2 = contextMenuColors3;
            modifier2 = modifier3;
        } else {
            composerD.r();
            modifier2 = modifier;
            contextMenuColors2 = contextMenuColors;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b0.x
                public final Object invoke(Object obj, Object obj2) {
                    return y.j(modifier2, contextMenuColors2, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Modifier modifier, ContextMenuColors contextMenuColors, Function1 function1, int i6, int i7, Composer composer, int i8) {
        i(modifier, contextMenuColors, function1, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0187  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:112:0x021a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0226  */
    /* JADX WARN: Code duplicated, block: B:116:0x022a  */
    /* JADX WARN: Code duplicated, block: B:119:0x024b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0259  */
    /* JADX WARN: Code duplicated, block: B:124:0x0272  */
    /* JADX WARN: Code duplicated, block: B:125:0x0277  */
    /* JADX WARN: Code duplicated, block: B:128:0x028f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0294  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:134:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0104  */
    /* JADX WARN: Code duplicated, block: B:93:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0177  */
    /* JADX WARN: Code duplicated, block: B:99:0x0183  */
    @SuppressLint({"ComposableLambdaParameterPosition"})
    public static final void k(final String str, final boolean z6, final ContextMenuColors contextMenuColors, Modifier modifier, Function3<? super i0, ? super Composer, ? super Integer, Unit> function3, final Function0<Unit> function0, Composer composer, final int i6, final int i7) {
        String str2;
        int i8;
        ContextMenuColors contextMenuColors2;
        Modifier modifier2;
        int i9;
        Function3<? super i0, ? super Composer, ? super Integer, Unit> function4;
        int i10;
        int i11;
        int i12;
        boolean z7;
        Composer composer2;
        final Modifier modifier3;
        final Function3<? super i0, ? super Composer, ? super Integer, Unit> function5;
        d3 d3VarF;
        Modifier modifier4;
        p pVar;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objO;
        int iHashCode;
        w2.g.Companion companion;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        int iHashCode2;
        Function0<w2.g> function0A2;
        Composer composerA2;
        Function2<w2.g, Integer, Unit> function2B2;
        long disabledIconColor;
        long disabledTextColor;
        Composer composerD = composer.D(-1027365588);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            str2 = str;
        } else if ((i6 & 6) == 0) {
            str2 = str;
            i8 = (composerD.changed(str2) ? 4 : 2) | i6;
        } else {
            str2 = str;
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.w(z6) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
            contextMenuColors2 = contextMenuColors;
        } else {
            contextMenuColors2 = contextMenuColors;
            if ((i6 & 384) == 0) {
                i8 |= composerD.changed(contextMenuColors2) ? 256 : 128;
            }
        }
        int i13 = i7 & 8;
        if (i13 == 0) {
            if ((i6 & 3072) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    function4 = function3;
                    if (composerD.R(function4)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.R(function0)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i8 |= i11;
                }
                i12 = i8;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i12 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
                    }
                    pVar = p.f8910a;
                    y1.e.c cVarH = pVar.h();
                    androidx.compose.foundation.layout.i.f fVarR = androidx.compose.foundation.layout.i.f3440a.r(pVar.f());
                    if ((i12 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if ((458752 & i12) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z8 | z9;
                    objO = composerD.O();
                    if (z10 || objO == Composer.INSTANCE.a()) {
                        objO = new Function0() { // from class: b0.u
                            public final Object invoke() {
                                return y.l(z6, function0);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifier5 = modifier4;
                    Modifier modifierP = o2.p(g3.u(g3.h(z.j(modifier5, z6, str2, null, null, (Function0) objO, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
                    d0 d0VarB = b3.b(fVarR, cVarH, composerD, 54);
                    iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierP);
                    companion = w2.g.INSTANCE;
                    function0A = companion.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarB, companion.e());
                    q3.b(composerA, c0VarI, companion.g());
                    function2B = companion.b();
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, companion.f());
                    f3 f3Var = f3.f3382a;
                    if (function4 == null) {
                        composerD.v(-1483499797);
                    } else {
                        composerD.v(-1483499796);
                        Modifier modifierP2 = g3.p(Modifier.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                        d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                        iHashCode2 = Long.hashCode(p008k1.g.b(composerD, 0));
                        c0 c0VarI2 = composerD.i();
                        Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierP2);
                        function0A2 = companion.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarI, companion.e());
                        q3.b(composerA2, c0VarI2, companion.g());
                        function2B2 = companion.b();
                        if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE2, companion.f());
                        androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                        if (z6) {
                            disabledIconColor = contextMenuColors2.getIconColor();
                        } else {
                            disabledIconColor = contextMenuColors2.getDisabledIconColor();
                        }
                        function4.invoke(i0.l(disabledIconColor), composerD, 0);
                        composerD.l();
                        Unit unit = Unit.INSTANCE;
                    }
                    composerD.t();
                    if (z6) {
                        disabledTextColor = contextMenuColors2.getTextColor();
                    } else {
                        disabledTextColor = contextMenuColors2.getDisabledTextColor();
                    }
                    Function3<? super i0, ? super Composer, ? super Integer, Unit> function6 = function4;
                    composer2 = composerD;
                    p009o0.i0.q(str, f3Var.a(Modifier.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, composer2, (i12 & 14) | 1572864, 952);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    function5 = function6;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    function5 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: b0.v
                        public final Object invoke(Object obj, Object obj2) {
                            return y.m(str, z6, contextMenuColors, modifier3, function5, function0, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function4 = function3;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.R(function0)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i12 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
                }
                pVar = p.f8910a;
                y1.e.c cVarH2 = pVar.h();
                androidx.compose.foundation.layout.i.f fVarR2 = androidx.compose.foundation.layout.i.f3440a.r(pVar.f());
                if ((i12 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if ((458752 & i12) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z8 | z9;
                objO = composerD.O();
                if (z10) {
                    objO = new Function0() { // from class: b0.u
                        public final Object invoke() {
                            return y.l(z6, function0);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: b0.u
                        public final Object invoke() {
                            return y.l(z6, function0);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifier6 = modifier4;
                Modifier modifierP3 = o2.p(g3.u(g3.h(z.j(modifier6, z6, str2, null, null, (Function0) objO, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
                d0 d0VarB2 = b3.b(fVarR2, cVarH2, composerD, 54);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierP3);
                companion = w2.g.INSTANCE;
                function0A = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB2, companion.e());
                q3.b(composerA, c0VarI3, companion.g());
                function2B = companion.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, companion.f());
                f3 f3Var2 = f3.f3382a;
                if (function4 == null) {
                    composerD.v(-1483499797);
                } else {
                    composerD.v(-1483499796);
                    Modifier modifierP4 = g3.p(Modifier.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                    d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iHashCode2 = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierP4);
                    function0A2 = companion.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarI2, companion.e());
                    q3.b(composerA2, c0VarI4, companion.g());
                    function2B2 = companion.b();
                    if (composerA2.getInserting()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE4, companion.f());
                    androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.f3649a;
                    if (z6) {
                        disabledIconColor = contextMenuColors2.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors2.getDisabledIconColor();
                    }
                    function4.invoke(i0.l(disabledIconColor), composerD, 0);
                    composerD.l();
                    Unit unit2 = Unit.INSTANCE;
                }
                composerD.t();
                if (z6) {
                    disabledTextColor = contextMenuColors2.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors2.getDisabledTextColor();
                }
                Function3<? super i0, ? super Composer, ? super Integer, Unit> function7 = function4;
                composer2 = composerD;
                p009o0.i0.q(str, f3Var2.a(Modifier.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, composer2, (i12 & 14) | 1572864, 952);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier6;
                function5 = function7;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                function5 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b0.v
                    public final Object invoke(Object obj, Object obj2) {
                        return y.m(str, z6, contextMenuColors, modifier3, function5, function0, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                function4 = function3;
                if (composerD.R(function4)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.R(function0)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i12 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
                }
                pVar = p.f8910a;
                y1.e.c cVarH3 = pVar.h();
                androidx.compose.foundation.layout.i.f fVarR3 = androidx.compose.foundation.layout.i.f3440a.r(pVar.f());
                if ((i12 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if ((458752 & i12) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z8 | z9;
                objO = composerD.O();
                if (z10) {
                    objO = new Function0() { // from class: b0.u
                        public final Object invoke() {
                            return y.l(z6, function0);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: b0.u
                        public final Object invoke() {
                            return y.l(z6, function0);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifier7 = modifier4;
                Modifier modifierP5 = o2.p(g3.u(g3.h(z.j(modifier7, z6, str2, null, null, (Function0) objO, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
                d0 d0VarB3 = b3.b(fVarR3, cVarH3, composerD, 54);
                iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI5 = composerD.i();
                Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierP5);
                companion = w2.g.INSTANCE;
                function0A = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB3, companion.e());
                q3.b(composerA, c0VarI5, companion.g());
                function2B = companion.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE5, companion.f());
                f3 f3Var3 = f3.f3382a;
                if (function4 == null) {
                    composerD.v(-1483499797);
                } else {
                    composerD.v(-1483499796);
                    Modifier modifierP6 = g3.p(Modifier.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                    d0 d0VarI3 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iHashCode2 = Long.hashCode(p008k1.g.b(composerD, 0));
                    c0 c0VarI6 = composerD.i();
                    Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierP6);
                    function0A2 = companion.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarI3, companion.e());
                    q3.b(composerA2, c0VarI6, companion.g());
                    function2B2 = companion.b();
                    if (composerA2.getInserting()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE6, companion.f());
                    androidx.compose.foundation.layout.v vVar3 = androidx.compose.foundation.layout.v.f3649a;
                    if (z6) {
                        disabledIconColor = contextMenuColors2.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors2.getDisabledIconColor();
                    }
                    function4.invoke(i0.l(disabledIconColor), composerD, 0);
                    composerD.l();
                    Unit unit3 = Unit.INSTANCE;
                }
                composerD.t();
                if (z6) {
                    disabledTextColor = contextMenuColors2.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors2.getDisabledTextColor();
                }
                Function3<? super i0, ? super Composer, ? super Integer, Unit> function8 = function4;
                composer2 = composerD;
                p009o0.i0.q(str, f3Var3.a(Modifier.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, composer2, (i12 & 14) | 1572864, 952);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier7;
                function5 = function8;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                function5 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b0.v
                    public final Object invoke(Object obj, Object obj2) {
                        return y.m(str, z6, contextMenuColors, modifier3, function5, function0, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function4 = function3;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerD.R(function0)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i8 |= i11;
        }
        i12 = i8;
        if ((74899 & i12) != 74898) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerD.g(z7, i12 & 1)) {
            if (i13 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i9 != 0) {
                function4 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
            }
            pVar = p.f8910a;
            y1.e.c cVarH4 = pVar.h();
            androidx.compose.foundation.layout.i.f fVarR4 = androidx.compose.foundation.layout.i.f3440a.r(pVar.f());
            if ((i12 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            if ((458752 & i12) == 131072) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z8 | z9;
            objO = composerD.O();
            if (z10) {
                objO = new Function0() { // from class: b0.u
                    public final Object invoke() {
                        return y.l(z6, function0);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function0() { // from class: b0.u
                    public final Object invoke() {
                        return y.l(z6, function0);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifier8 = modifier4;
            Modifier modifierP7 = o2.p(g3.u(g3.h(z.j(modifier8, z6, str2, null, null, (Function0) objO, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
            d0 d0VarB4 = b3.b(fVarR4, cVarH4, composerD, 54);
            iHashCode = Long.hashCode(p008k1.g.b(composerD, 0));
            c0 c0VarI7 = composerD.i();
            Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierP7);
            companion = w2.g.INSTANCE;
            function0A = companion.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB4, companion.e());
            q3.b(composerA, c0VarI7, companion.g());
            function2B = companion.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE7, companion.f());
            f3 f3Var4 = f3.f3382a;
            if (function4 == null) {
                composerD.v(-1483499797);
            } else {
                composerD.v(-1483499796);
                Modifier modifierP8 = g3.p(Modifier.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                d0 d0VarI4 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iHashCode2 = Long.hashCode(p008k1.g.b(composerD, 0));
                c0 c0VarI8 = composerD.i();
                Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierP8);
                function0A2 = companion.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI4, companion.e());
                q3.b(composerA2, c0VarI8, companion.g());
                function2B2 = companion.b();
                if (composerA2.getInserting()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE8, companion.f());
                androidx.compose.foundation.layout.v vVar4 = androidx.compose.foundation.layout.v.f3649a;
                if (z6) {
                    disabledIconColor = contextMenuColors2.getIconColor();
                } else {
                    disabledIconColor = contextMenuColors2.getDisabledIconColor();
                }
                function4.invoke(i0.l(disabledIconColor), composerD, 0);
                composerD.l();
                Unit unit4 = Unit.INSTANCE;
            }
            composerD.t();
            if (z6) {
                disabledTextColor = contextMenuColors2.getTextColor();
            } else {
                disabledTextColor = contextMenuColors2.getDisabledTextColor();
            }
            Function3<? super i0, ? super Composer, ? super Integer, Unit> function9 = function4;
            composer2 = composerD;
            p009o0.i0.q(str, f3Var4.a(Modifier.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, composer2, (i12 & 14) | 1572864, 952);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier8;
            function5 = function9;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            function5 = function4;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b0.v
                public final Object invoke(Object obj, Object obj2) {
                    return y.m(str, z6, contextMenuColors, modifier3, function5, function0, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z6, Function0 function0) {
        if (z6) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, boolean z6, ContextMenuColors contextMenuColors, Modifier modifier, Function3 function3, Function0 function0, int i6, int i7, Composer composer, int i8) {
        k(str, z6, contextMenuColors, modifier, function3, function0, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x007a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x008f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void n(final androidx.compose.ui.window.q qVar, final Function0<Unit> function0, Modifier modifier, final ContextMenuColors contextMenuColors, final Function1<? super o, Unit> function1, Composer composer, final int i6, final int i7) {
        int i8;
        final Modifier modifier2;
        int i9;
        int i10;
        boolean z6;
        d3 d3VarF;
        Modifier modifier3;
        Composer composerD = composer.D(1447189339);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function0) ? 32 : 16;
        }
        int i11 = i7 & 4;
        if (i11 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.changed(contextMenuColors)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i7 & 16) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.R(function1)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1447189339, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:126)");
                }
                androidx.compose.ui.window.b.a(qVar, function0, f8963a, s1.v.e(795909757, true, new b(modifier3, contextMenuColors, function1), composerD, 54), composerD, (i8 & 14) | 3456 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
            } else {
                composerD.r();
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b0.w
                    public final Object invoke(Object obj, Object obj2) {
                        return y.q(qVar, function0, modifier2, contextMenuColors, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerD.changed(contextMenuColors)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (composerD.R(function1)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i8 |= i10;
        }
        if ((i8 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            if (i11 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1447189339, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:126)");
            }
            androidx.compose.ui.window.b.a(qVar, function0, f8963a, s1.v.e(795909757, true, new b(modifier3, contextMenuColors, function1), composerD, 54), composerD, (i8 & 14) | 3456 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
        } else {
            composerD.r();
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b0.w
                public final Object invoke(Object obj, Object obj2) {
                    return y.q(qVar, function0, modifier2, contextMenuColors, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void o(androidx.compose.ui.window.q qVar, Function0<Unit> function0, Modifier modifier, Function1<? super o, Unit> function1, Composer composer, final int i6, final int i7) {
        int i8;
        Function0<Unit> function2;
        final Function1<? super o, Unit> function3;
        final androidx.compose.ui.window.q qVar2;
        final Modifier modifier2;
        Composer composerD = composer.D(712057293);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function0) ? 32 : 16;
        }
        int i9 = i7 & 4;
        if (i9 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= composerD.R(function1) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(712057293, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:108)");
            }
            function2 = function0;
            n(qVar, function2, modifier3, r(0, 0, composerD, 0, 3), function1, composerD, (i8 & 1022) | ((i8 << 3) & 57344), 0);
            qVar2 = qVar;
            function3 = function1;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
        } else {
            function2 = function0;
            function3 = function1;
            qVar2 = qVar;
            composerD.r();
            modifier2 = modifier;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Function0<Unit> function4 = function2;
            d3VarF.a(new Function2() { // from class: b0.t
                public final Object invoke(Object obj, Object obj2) {
                    return y.p(qVar2, function4, modifier2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.window.q qVar, Function0 function0, Modifier modifier, Function1 function1, int i6, int i7, Composer composer, int i8) {
        o(qVar, function0, modifier, function1, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.window.q qVar, Function0 function0, Modifier modifier, ContextMenuColors contextMenuColors, Function1 function1, int i6, int i7, Composer composer, int i8) {
        n(qVar, function0, modifier, contextMenuColors, function1, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final ContextMenuColors r(int i6, int i7, Composer composer, int i8, int i9) {
        int i10 = (i9 & 1) != 0 ? R.style.Widget.PopupMenu : i6;
        int i11 = (i9 & 2) != 0 ? R.style.TextAppearance.Widget.PopupMenu.Large : i7;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1689505294, i8, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:383)");
        }
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        boolean zChanged = composer.changed((Configuration) composer.p(AndroidCompositionLocals_androidKt.f())) | composer.changed(context);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            ContextMenuColors contextMenuColors = f8964b;
            long jU = u(context, i10, R.attr.colorBackground, contextMenuColors.getBackgroundColor());
            ColorStateList colorStateListV = v(context, i11, R.attr.textColorPrimary);
            long jT = t(colorStateListV, contextMenuColors.getTextColor());
            long jS = s(colorStateListV, contextMenuColors.getDisabledTextColor());
            Object contextMenuColors2 = new ContextMenuColors(jU, jT, jT, jS, jS, null);
            composer.I(contextMenuColors2);
            objO = contextMenuColors2;
        }
        ContextMenuColors contextMenuColors3 = (ContextMenuColors) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return contextMenuColors3;
    }

    private static final long s(ColorStateList colorStateList, long j6) {
        int iK = k0.k(j6);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iK)) : null;
        return (numValueOf == null || numValueOf.intValue() == iK) ? j6 : k0.b(numValueOf.intValue());
    }

    private static final long t(ColorStateList colorStateList, long j6) {
        int iK = k0.k(j6);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iK)) : null;
        return (numValueOf == null || numValueOf.intValue() == iK) ? j6 : k0.b(numValueOf.intValue());
    }

    private static final long u(Context context, int i6, int i7, long j6) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i6, new int[]{i7});
        int iK = k0.k(j6);
        int color = typedArrayObtainStyledAttributes.getColor(0, iK);
        typedArrayObtainStyledAttributes.recycle();
        return color == iK ? j6 : k0.b(color);
    }

    private static final ColorStateList v(Context context, int i6, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i6, new int[]{i7});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }
}
