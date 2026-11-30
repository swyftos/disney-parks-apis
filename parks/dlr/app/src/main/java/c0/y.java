package c0;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w3;
import p008n1.z4;
import x2.d0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aH\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aP\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a<\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a:\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001af\u0010!\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052%\b\u0002\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b!\u0010\"\u001a#\u0010&\u001a\u00020\r2\b\b\u0003\u0010$\u001a\u00020#2\b\b\u0003\u0010%\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'\u001a/\u0010,\u001a\u00020\u001b*\u00020(2\b\b\u0001\u0010)\u001a\u00020#2\b\b\u0001\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010-\u001a)\u0010/\u001a\u0004\u0018\u00010.*\u00020(2\b\b\u0001\u0010)\u001a\u00020#2\b\b\u0001\u0010*\u001a\u00020#H\u0002¢\u0006\u0004\b/\u00100\u001a\u001d\u00101\u001a\u00020\u001b*\u0004\u0018\u00010.2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b1\u00102\u001a\u001d\u00103\u001a\u00020\u001b*\u0004\u0018\u00010.2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b3\u00102\"\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106\" \u0010>\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u0010=\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Landroidx/compose/ui/window/q;", "popupPositionProvider", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Lc0/o;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", "o", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "Lc0/h;", "colors", "n", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Lc0/h;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "i", "(Landroidx/compose/ui/e;Lc0/h;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "Landroidx/compose/foundation/layout/f0;", "content", "g", "(Lc0/h;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "", "label", "", "enabled", "Landroidx/compose/ui/graphics/i0;", "Lkotlin/ParameterName;", "name", "iconColor", "leadingIcon", "onClick", "k", "(Ljava/lang/String;ZLc0/h;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "", "backgroundStyleId", "foregroundStyleId", "r", "(IILn1/m;II)Lc0/h;", "Landroid/content/Context;", "resId", "attrId", "defaultColor", "u", "(Landroid/content/Context;IIJ)J", "Landroid/content/res/ColorStateList;", "v", "(Landroid/content/Context;II)Landroid/content/res/ColorStateList;", "t", "(Landroid/content/res/ColorStateList;J)J", "s", "Landroidx/compose/ui/window/r;", "a", "Landroidx/compose/ui/window/r;", "DefaultPopupProperties", "b", "Lc0/h;", "getDefaultContextMenuColors", "()Lc0/h;", "getDefaultContextMenuColors$annotations", "()V", "DefaultContextMenuColors", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,443:1\n87#2:444\n84#2,9:445\n94#2:484\n80#3,6:454\n87#3,3:469\n90#3,2:478\n94#3:483\n80#3,6:497\n87#3,3:512\n90#3,2:521\n80#3,6:534\n87#3,3:549\n90#3,2:558\n94#3:563\n94#3:567\n391#4,9:460\n400#4,3:480\n391#4,9:503\n400#4:523\n391#4,9:540\n400#4,3:560\n401#4,2:565\n4360#5,6:472\n4360#5,6:515\n4360#5,6:552\n1282#6,6:485\n1282#6,6:571\n99#7,6:491\n106#7:568\n70#8:524\n67#8,9:525\n77#8:564\n75#9:569\n75#9:570\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n*L\n160#1:444\n160#1:445,9\n160#1:484\n160#1:454,6\n160#1:469,3\n160#1:478,2\n160#1:483\n198#1:497,6\n198#1:512,3\n198#1:521,2\n218#1:534,6\n218#1:549,3\n218#1:558,2\n218#1:563\n198#1:567\n160#1:460,9\n160#1:480,3\n198#1:503,9\n198#1:523\n218#1:540,9\n218#1:560,3\n198#1:565,2\n160#1:472,6\n198#1:515,6\n218#1:552,6\n203#1:485,6\n386#1:571,6\n198#1:491,6\n198#1:568\n218#1:524\n218#1:525,9\n218#1:564\n385#1:569\n386#1:570\n*E\n"})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final androidx.compose.ui.window.r f8655a = new androidx.compose.ui.window.r(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final ContextMenuColors f8656b;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt$ContextMenuColumnBuilder$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,443:1\n1282#2,6:444\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt$ContextMenuColumnBuilder$1\n*L\n144#1:444,6\n*E\n"})
    static final class a implements Function3<f0, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<o, Unit> f8657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContextMenuColors f8658b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super o, Unit> function1, ContextMenuColors contextMenuColors) {
            this.f8657a = function1;
            this.f8658b = contextMenuColors;
        }

        public final void a(f0 f0Var, p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(860259975, i6, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder.<anonymous> (ContextMenuUi.android.kt:143)");
            }
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new o();
                mVar.G(objN);
            }
            o oVar = (o) objN;
            Function1<o, Unit> function1 = this.f8657a;
            ContextMenuColors contextMenuColors = this.f8658b;
            oVar.d();
            function1.invoke(oVar);
            oVar.b(contextMenuColors, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f0) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f8659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContextMenuColors f8660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<o, Unit> f8661c;

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.e eVar, ContextMenuColors contextMenuColors, Function1<? super o, Unit> function1) {
            this.f8659a = eVar;
            this.f8660b = contextMenuColors;
            this.f8661c = function1;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(795909757, i6, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:132)");
            }
            y.i(this.f8659a, this.f8660b, this.f8661c, mVar, 0, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        i0.Companion companion = i0.INSTANCE;
        f8656b = new ContextMenuColors(companion.k(), companion.a(), companion.a(), i0.q(companion.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), i0.q(companion.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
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
    public static final void g(@NotNull ContextMenuColors contextMenuColors, @Nullable androidx.compose.ui.e eVar, @NotNull final Function3<? super f0, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6, final int i7) {
        ContextMenuColors contextMenuColors2;
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z5;
        androidx.compose.ui.e eVar3;
        w3 w3VarC;
        int iHashCode;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        p008n1.m mVarA2 = mVar.A(621449936);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            contextMenuColors2 = contextMenuColors;
        } else if ((i6 & 6) == 0) {
            contextMenuColors2 = contextMenuColors;
            i8 = (mVarA2.changed(contextMenuColors2) ? 4 : 2) | i6;
        } else {
            contextMenuColors2 = contextMenuColors;
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (mVarA2.P(function3)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            if ((i8 & 147) != 146) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA2.e(z5, i8 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(621449936, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:158)");
                }
                p pVar = p.f8602a;
                androidx.compose.ui.e eVarI = l2.i(p2.p(u1.b(androidx.compose.foundation.h.d(f2.m.b(eVar3, pVar.j(), o0.h.d(pVar.c()), false, 0L, 0L, 28, null), contextMenuColors2.getBackgroundColor(), null, 2, null), w1.Max), 0.0f, pVar.k(), 1, null), l2.d(0, mVarA2, 0, 1), false, null, false, 14, null);
                int i11 = (i8 << 3) & 7168;
                d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.f3637a.k(), b2.e.INSTANCE.k(), mVarA2, 0);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
                p008n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarI);
                z2.g.Companion companion = z2.g.INSTANCE;
                function0A = companion.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                function3.invoke(g0.f3571a, mVarA2, Integer.valueOf(((i11 >> 6) & 112) | 6));
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final ContextMenuColors contextMenuColors3 = contextMenuColors2;
                final androidx.compose.ui.e eVar4 = eVar3;
                w3VarC.a(new Function2() { // from class: c0.s
                    public final Object invoke(Object obj, Object obj2) {
                        return y.h(contextMenuColors3, eVar4, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (mVarA2.P(function3)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        if ((i8 & 147) != 146) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA2.e(z5, i8 & 1)) {
            if (i10 != 0) {
                eVar3 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar3 = eVar2;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(621449936, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:158)");
            }
            p pVar2 = p.f8602a;
            androidx.compose.ui.e eVarI2 = l2.i(p2.p(u1.b(androidx.compose.foundation.h.d(f2.m.b(eVar3, pVar2.j(), o0.h.d(pVar2.c()), false, 0L, 0L, 28, null), contextMenuColors2.getBackgroundColor(), null, 2, null), w1.Max), 0.0f, pVar2.k(), 1, null), l2.d(0, mVarA2, 0, 1), false, null, false, 14, null);
            int i12 = (i8 << 3) & 7168;
            d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.f3637a.k(), b2.e.INSTANCE.k(), mVarA2, 0);
            iHashCode = Long.hashCode(p008n1.h.b(mVarA2, 0));
            p008n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarI2);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            function0A = companion2.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA2, companion2.e());
            z4.b(mVarA, i0VarF2, companion2.g());
            function2B = companion2.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, companion2.f());
            function3.invoke(g0.f3571a, mVarA2, Integer.valueOf(((i12 >> 6) & 112) | 6));
            mVarA2.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final ContextMenuColors contextMenuColors4 = contextMenuColors2;
            final androidx.compose.ui.e eVar5 = eVar3;
            w3VarC.a(new Function2() { // from class: c0.s
                public final Object invoke(Object obj, Object obj2) {
                    return y.h(contextMenuColors4, eVar5, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ContextMenuColors contextMenuColors, androidx.compose.ui.e eVar, Function3 function3, int i6, int i7, p008n1.m mVar, int i8) {
        g(contextMenuColors, eVar, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void i(@Nullable androidx.compose.ui.e eVar, @Nullable ContextMenuColors contextMenuColors, @NotNull final Function1<? super o, Unit> function1, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        final androidx.compose.ui.e eVar2;
        final ContextMenuColors contextMenuColors2;
        p008n1.m mVarA = mVar.A(-1430784946);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(contextMenuColors) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVar3 = eVar;
            if (i10 != 0) {
                contextMenuColors = f8656b;
            }
            ContextMenuColors contextMenuColors3 = contextMenuColors;
            if (p008n1.w.P()) {
                p008n1.w.Y(-1430784946, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.android.kt:141)");
            }
            g(contextMenuColors3, eVar3, v1.v.e(860259975, true, new a(function1, contextMenuColors3), mVarA, 54), mVarA, ((i8 >> 3) & 14) | 384 | ((i8 << 3) & 112), 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            contextMenuColors2 = contextMenuColors3;
            eVar2 = eVar3;
        } else {
            mVarA.n();
            eVar2 = eVar;
            contextMenuColors2 = contextMenuColors;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c0.x
                public final Object invoke(Object obj, Object obj2) {
                    return y.j(eVar2, contextMenuColors2, function1, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.ui.e eVar, ContextMenuColors contextMenuColors, Function1 function1, int i6, int i7, p008n1.m mVar, int i8) {
        i(eVar, contextMenuColors, function1, mVar, b3.a(i6 | 1), i7);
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
    public static final void k(@NotNull final String str, final boolean z5, @NotNull final ContextMenuColors contextMenuColors, @Nullable androidx.compose.ui.e eVar, @Nullable Function3<? super i0, ? super p008n1.m, ? super Integer, Unit> function3, @NotNull final Function0<Unit> function0, @Nullable p008n1.m mVar, final int i6, final int i7) {
        String str2;
        int i8;
        ContextMenuColors contextMenuColors2;
        androidx.compose.ui.e eVar2;
        int i9;
        Function3<? super i0, ? super p008n1.m, ? super Integer, Unit> function4;
        int i10;
        int i11;
        int i12;
        boolean z6;
        p008n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final Function3<? super i0, ? super p008n1.m, ? super Integer, Unit> function5;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        p pVar;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objN;
        int iHashCode;
        z2.g.Companion companion;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        int iHashCode2;
        Function0<z2.g> function0A2;
        p008n1.m mVarA2;
        Function2<z2.g, Integer, Unit> function2B2;
        long disabledIconColor;
        long disabledTextColor;
        p008n1.m mVarA3 = mVar.A(-1027365588);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            str2 = str;
        } else if ((i6 & 6) == 0) {
            str2 = str;
            i8 = (mVarA3.changed(str2) ? 4 : 2) | i6;
        } else {
            str2 = str;
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA3.t(z5) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
            contextMenuColors2 = contextMenuColors;
        } else {
            contextMenuColors2 = contextMenuColors;
            if ((i6 & 384) == 0) {
                i8 |= mVarA3.changed(contextMenuColors2) ? 256 : 128;
            }
        }
        int i13 = i7 & 8;
        if (i13 == 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                i8 |= mVarA3.changed(eVar2) ? 2048 : 1024;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    function4 = function3;
                    if (mVarA3.P(function4)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA3.P(function0)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i8 |= i11;
                }
                i12 = i8;
                if ((74899 & i12) != 74898) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA3.e(z6, i12 & 1)) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        function4 = null;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
                    }
                    pVar = p.f8602a;
                    b2.e.c cVarH = pVar.h();
                    androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.f3637a.r(pVar.f());
                    if ((i12 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((458752 & i12) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z7 | z8;
                    objN = mVarA3.N();
                    if (z9 || objN == p008n1.m.INSTANCE.a()) {
                        objN = new Function0() { // from class: c0.u
                            public final Object invoke() {
                                return y.l(z5, function0);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    androidx.compose.ui.e eVar5 = eVar4;
                    androidx.compose.ui.e eVarP = p2.p(i3.u(i3.h(z.j(eVar5, z5, str2, null, null, (Function0) objN, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
                    d0 d0VarB = c3.b(fVarR, cVarH, mVarA3, 54);
                    iHashCode = Long.hashCode(p008n1.h.b(mVarA3, 0));
                    p008n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarP);
                    companion = z2.g.INSTANCE;
                    function0A = companion.a();
                    if (mVarA3.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.getInserting()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarB, companion.e());
                    z4.b(mVarA, i0VarF, companion.g());
                    function2B = companion.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, companion.f());
                    g3 g3Var = g3.f3574a;
                    if (function4 == null) {
                        mVarA3.s(-1483499797);
                    } else {
                        mVarA3.s(-1483499796);
                        androidx.compose.ui.e eVarP2 = i3.p(androidx.compose.ui.e.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                        d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                        iHashCode2 = Long.hashCode(p008n1.h.b(mVarA3, 0));
                        p008n1.i0 i0VarF2 = mVarA3.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarP2);
                        function0A2 = companion.a();
                        if (mVarA3.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.getInserting()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarI, companion.e());
                        z4.b(mVarA2, i0VarF2, companion.g());
                        function2B2 = companion.b();
                        if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE2, companion.f());
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                        if (z5) {
                            disabledIconColor = contextMenuColors2.getIconColor();
                        } else {
                            disabledIconColor = contextMenuColors2.getDisabledIconColor();
                        }
                        function4.invoke(i0.m(disabledIconColor), mVarA3, 0);
                        mVarA3.i();
                        Unit unit = Unit.INSTANCE;
                    }
                    mVarA3.q();
                    if (z5) {
                        disabledTextColor = contextMenuColors2.getTextColor();
                    } else {
                        disabledTextColor = contextMenuColors2.getDisabledTextColor();
                    }
                    Function3<? super i0, ? super p008n1.m, ? super Integer, Unit> function6 = function4;
                    mVar2 = mVarA3;
                    p009p0.i0.q(str, g3Var.a(androidx.compose.ui.e.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, mVar2, (i12 & 14) | 1572864, 952);
                    mVar2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar3 = eVar5;
                    function5 = function6;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    eVar3 = eVar2;
                    function5 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c0.v
                        public final Object invoke(Object obj, Object obj2) {
                            return y.m(str, z5, contextMenuColors, eVar3, function5, function0, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function4 = function3;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA3.P(function0)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA3.e(z6, i12 & 1)) {
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
                }
                pVar = p.f8602a;
                b2.e.c cVarH2 = pVar.h();
                androidx.compose.foundation.layout.j.f fVarR2 = androidx.compose.foundation.layout.j.f3637a.r(pVar.f());
                if ((i12 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((458752 & i12) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objN = mVarA3.N();
                if (z9) {
                    objN = new Function0() { // from class: c0.u
                        public final Object invoke() {
                            return y.l(z5, function0);
                        }
                    };
                    mVarA3.G(objN);
                } else {
                    objN = new Function0() { // from class: c0.u
                        public final Object invoke() {
                            return y.l(z5, function0);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVar6 = eVar4;
                androidx.compose.ui.e eVarP3 = p2.p(i3.u(i3.h(z.j(eVar6, z5, str2, null, null, (Function0) objN, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
                d0 d0VarB2 = c3.b(fVarR2, cVarH2, mVarA3, 54);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA3, 0));
                p008n1.i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarP3);
                companion = z2.g.INSTANCE;
                function0A = companion.a();
                if (mVarA3.B() == null) {
                    p008n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.getInserting()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarB2, companion.e());
                z4.b(mVarA, i0VarF3, companion.g());
                function2B = companion.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, companion.f());
                g3 g3Var2 = g3.f3574a;
                if (function4 == null) {
                    mVarA3.s(-1483499797);
                } else {
                    mVarA3.s(-1483499796);
                    androidx.compose.ui.e eVarP4 = i3.p(androidx.compose.ui.e.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                    d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iHashCode2 = Long.hashCode(p008n1.h.b(mVarA3, 0));
                    p008n1.i0 i0VarF4 = mVarA3.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarP4);
                    function0A2 = companion.a();
                    if (mVarA3.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.getInserting()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarI2, companion.e());
                    z4.b(mVarA2, i0VarF4, companion.g());
                    function2B2 = companion.b();
                    if (mVarA2.getInserting()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE4, companion.f());
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                    if (z5) {
                        disabledIconColor = contextMenuColors2.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors2.getDisabledIconColor();
                    }
                    function4.invoke(i0.m(disabledIconColor), mVarA3, 0);
                    mVarA3.i();
                    Unit unit2 = Unit.INSTANCE;
                }
                mVarA3.q();
                if (z5) {
                    disabledTextColor = contextMenuColors2.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors2.getDisabledTextColor();
                }
                Function3<? super i0, ? super p008n1.m, ? super Integer, Unit> function7 = function4;
                mVar2 = mVarA3;
                p009p0.i0.q(str, g3Var2.a(androidx.compose.ui.e.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, mVar2, (i12 & 14) | 1572864, 952);
                mVar2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar3 = eVar6;
                function5 = function7;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                eVar3 = eVar2;
                function5 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c0.v
                    public final Object invoke(Object obj, Object obj2) {
                        return y.m(str, z5, contextMenuColors, eVar3, function5, function0, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                function4 = function3;
                if (mVarA3.P(function4)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA3.P(function0)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA3.e(z6, i12 & 1)) {
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    function4 = null;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
                }
                pVar = p.f8602a;
                b2.e.c cVarH3 = pVar.h();
                androidx.compose.foundation.layout.j.f fVarR3 = androidx.compose.foundation.layout.j.f3637a.r(pVar.f());
                if ((i12 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((458752 & i12) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objN = mVarA3.N();
                if (z9) {
                    objN = new Function0() { // from class: c0.u
                        public final Object invoke() {
                            return y.l(z5, function0);
                        }
                    };
                    mVarA3.G(objN);
                } else {
                    objN = new Function0() { // from class: c0.u
                        public final Object invoke() {
                            return y.l(z5, function0);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVar7 = eVar4;
                androidx.compose.ui.e eVarP5 = p2.p(i3.u(i3.h(z.j(eVar7, z5, str2, null, null, (Function0) objN, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
                d0 d0VarB3 = c3.b(fVarR3, cVarH3, mVarA3, 54);
                iHashCode = Long.hashCode(p008n1.h.b(mVarA3, 0));
                p008n1.i0 i0VarF5 = mVarA3.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarP5);
                companion = z2.g.INSTANCE;
                function0A = companion.a();
                if (mVarA3.B() == null) {
                    p008n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.getInserting()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarB3, companion.e());
                z4.b(mVarA, i0VarF5, companion.g());
                function2B = companion.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE5, companion.f());
                g3 g3Var3 = g3.f3574a;
                if (function4 == null) {
                    mVarA3.s(-1483499797);
                } else {
                    mVarA3.s(-1483499796);
                    androidx.compose.ui.e eVarP6 = i3.p(androidx.compose.ui.e.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                    d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iHashCode2 = Long.hashCode(p008n1.h.b(mVarA3, 0));
                    p008n1.i0 i0VarF6 = mVarA3.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarP6);
                    function0A2 = companion.a();
                    if (mVarA3.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.getInserting()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarI3, companion.e());
                    z4.b(mVarA2, i0VarF6, companion.g());
                    function2B2 = companion.b();
                    if (mVarA2.getInserting()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE6, companion.f());
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                    if (z5) {
                        disabledIconColor = contextMenuColors2.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors2.getDisabledIconColor();
                    }
                    function4.invoke(i0.m(disabledIconColor), mVarA3, 0);
                    mVarA3.i();
                    Unit unit3 = Unit.INSTANCE;
                }
                mVarA3.q();
                if (z5) {
                    disabledTextColor = contextMenuColors2.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors2.getDisabledTextColor();
                }
                Function3<? super i0, ? super p008n1.m, ? super Integer, Unit> function8 = function4;
                mVar2 = mVarA3;
                p009p0.i0.q(str, g3Var3.a(androidx.compose.ui.e.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, mVar2, (i12 & 14) | 1572864, 952);
                mVar2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar3 = eVar7;
                function5 = function8;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                eVar3 = eVar2;
                function5 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c0.v
                    public final Object invoke(Object obj, Object obj2) {
                        return y.m(str, z5, contextMenuColors, eVar3, function5, function0, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function4 = function3;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA3.P(function0)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i8 |= i11;
        }
        i12 = i8;
        if ((74899 & i12) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA3.e(z6, i12 & 1)) {
            if (i13 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                function4 = null;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1027365588, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
            }
            pVar = p.f8602a;
            b2.e.c cVarH4 = pVar.h();
            androidx.compose.foundation.layout.j.f fVarR4 = androidx.compose.foundation.layout.j.f3637a.r(pVar.f());
            if ((i12 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((458752 & i12) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z7 | z8;
            objN = mVarA3.N();
            if (z9) {
                objN = new Function0() { // from class: c0.u
                    public final Object invoke() {
                        return y.l(z5, function0);
                    }
                };
                mVarA3.G(objN);
            } else {
                objN = new Function0() { // from class: c0.u
                    public final Object invoke() {
                        return y.l(z5, function0);
                    }
                };
                mVarA3.G(objN);
            }
            androidx.compose.ui.e eVar8 = eVar4;
            androidx.compose.ui.e eVarP7 = p2.p(i3.u(i3.h(z.j(eVar8, z5, str2, null, null, (Function0) objN, 12, null), 0.0f, 1, null), pVar.b(), pVar.i(), pVar.a(), pVar.i()), pVar.f(), 0.0f, 2, null);
            d0 d0VarB4 = c3.b(fVarR4, cVarH4, mVarA3, 54);
            iHashCode = Long.hashCode(p008n1.h.b(mVarA3, 0));
            p008n1.i0 i0VarF7 = mVarA3.f();
            androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarP7);
            companion = z2.g.INSTANCE;
            function0A = companion.a();
            if (mVarA3.B() == null) {
                p008n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.getInserting()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarB4, companion.e());
            z4.b(mVarA, i0VarF7, companion.g());
            function2B = companion.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE7, companion.f());
            g3 g3Var4 = g3.f3574a;
            if (function4 == null) {
                mVarA3.s(-1483499797);
            } else {
                mVarA3.s(-1483499796);
                androidx.compose.ui.e eVarP8 = i3.p(androidx.compose.ui.e.INSTANCE, pVar.g(), 0.0f, pVar.g(), pVar.g(), 2, null);
                d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                iHashCode2 = Long.hashCode(p008n1.h.b(mVarA3, 0));
                p008n1.i0 i0VarF8 = mVarA3.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarP8);
                function0A2 = companion.a();
                if (mVarA3.B() == null) {
                    p008n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.getInserting()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarI4, companion.e());
                z4.b(mVarA2, i0VarF8, companion.g());
                function2B2 = companion.b();
                if (mVarA2.getInserting()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE8, companion.f());
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
                if (z5) {
                    disabledIconColor = contextMenuColors2.getIconColor();
                } else {
                    disabledIconColor = contextMenuColors2.getDisabledIconColor();
                }
                function4.invoke(i0.m(disabledIconColor), mVarA3, 0);
                mVarA3.i();
                Unit unit4 = Unit.INSTANCE;
            }
            mVarA3.q();
            if (z5) {
                disabledTextColor = contextMenuColors2.getTextColor();
            } else {
                disabledTextColor = contextMenuColors2.getDisabledTextColor();
            }
            Function3<? super i0, ? super p008n1.m, ? super Integer, Unit> function9 = function4;
            mVar2 = mVarA3;
            p009p0.i0.q(str, g3Var4.a(androidx.compose.ui.e.INSTANCE, 1.0f, true), pVar.l(disabledTextColor), null, 0, false, 1, 0, null, null, mVar2, (i12 & 14) | 1572864, 952);
            mVar2.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            eVar3 = eVar8;
            function5 = function9;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            eVar3 = eVar2;
            function5 = function4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c0.v
                public final Object invoke(Object obj, Object obj2) {
                    return y.m(str, z5, contextMenuColors, eVar3, function5, function0, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z5, Function0 function0) {
        if (z5) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, boolean z5, ContextMenuColors contextMenuColors, androidx.compose.ui.e eVar, Function3 function3, Function0 function0, int i6, int i7, p008n1.m mVar, int i8) {
        k(str, z5, contextMenuColors, eVar, function3, function0, mVar, b3.a(i6 | 1), i7);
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
    public static final void n(@NotNull final androidx.compose.ui.window.q qVar, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @NotNull final ContextMenuColors contextMenuColors, @NotNull final Function1<? super o, Unit> function1, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        final androidx.compose.ui.e eVar2;
        int i9;
        int i10;
        boolean z5;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        p008n1.m mVarA = mVar.A(1447189339);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function0) ? 32 : 16;
        }
        int i11 = i7 & 4;
        if (i11 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA.changed(contextMenuColors)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i7 & 16) != 0) {
                i8 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA.P(function1)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1447189339, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:126)");
                }
                androidx.compose.ui.window.b.a(qVar, function0, f8655a, v1.v.e(795909757, true, new b(eVar3, contextMenuColors, function1), mVarA, 54), mVarA, (i8 & 14) | 3456 | (i8 & 112), 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar2 = eVar3;
            } else {
                mVarA.n();
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c0.w
                    public final Object invoke(Object obj, Object obj2) {
                        return y.q(qVar, function0, eVar2, contextMenuColors, function1, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA.changed(contextMenuColors)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i7 & 16) != 0) {
            i8 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (mVarA.P(function1)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i8 |= i10;
        }
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar3 = eVar2;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1447189339, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:126)");
            }
            androidx.compose.ui.window.b.a(qVar, function0, f8655a, v1.v.e(795909757, true, new b(eVar3, contextMenuColors, function1), mVarA, 54), mVarA, (i8 & 14) | 3456 | (i8 & 112), 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA.n();
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c0.w
                public final Object invoke(Object obj, Object obj2) {
                    return y.q(qVar, function0, eVar2, contextMenuColors, function1, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void o(@NotNull androidx.compose.ui.window.q qVar, @NotNull Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @NotNull Function1<? super o, Unit> function1, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        Function0<Unit> function2;
        final Function1<? super o, Unit> function3;
        final androidx.compose.ui.window.q qVar2;
        final androidx.compose.ui.e eVar2;
        p008n1.m mVarA = mVar.A(712057293);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function0) ? 32 : 16;
        }
        int i9 = i7 & 4;
        if (i9 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVar3 = eVar;
            if (p008n1.w.P()) {
                p008n1.w.Y(712057293, i8, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:108)");
            }
            function2 = function0;
            n(qVar, function2, eVar3, r(0, 0, mVarA, 0, 3), function1, mVarA, (i8 & 1022) | ((i8 << 3) & 57344), 0);
            qVar2 = qVar;
            function3 = function1;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            function2 = function0;
            function3 = function1;
            qVar2 = qVar;
            mVarA.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final Function0<Unit> function4 = function2;
            w3VarC.a(new Function2() { // from class: c0.t
                public final Object invoke(Object obj, Object obj2) {
                    return y.p(qVar2, function4, eVar2, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.window.q qVar, Function0 function0, androidx.compose.ui.e eVar, Function1 function1, int i6, int i7, p008n1.m mVar, int i8) {
        o(qVar, function0, eVar, function1, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.window.q qVar, Function0 function0, androidx.compose.ui.e eVar, ContextMenuColors contextMenuColors, Function1 function1, int i6, int i7, p008n1.m mVar, int i8) {
        n(qVar, function0, eVar, contextMenuColors, function1, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final ContextMenuColors r(int i6, int i7, @Nullable p008n1.m mVar, int i8, int i9) {
        int i10 = (i9 & 1) != 0 ? R.style.Widget.PopupMenu : i6;
        int i11 = (i9 & 2) != 0 ? R.style.TextAppearance.Widget.PopupMenu.Large : i7;
        if (p008n1.w.P()) {
            p008n1.w.Y(1689505294, i8, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:383)");
        }
        Context context = (Context) mVar.l(AndroidCompositionLocals_androidKt.g());
        boolean zChanged = mVar.changed((Configuration) mVar.l(AndroidCompositionLocals_androidKt.f())) | mVar.changed(context);
        Object objN = mVar.N();
        if (zChanged || objN == p008n1.m.INSTANCE.a()) {
            ContextMenuColors contextMenuColors = f8656b;
            long jU = u(context, i10, R.attr.colorBackground, contextMenuColors.getBackgroundColor());
            ColorStateList colorStateListV = v(context, i11, R.attr.textColorPrimary);
            long jT = t(colorStateListV, contextMenuColors.getTextColor());
            long jS = s(colorStateListV, contextMenuColors.getDisabledTextColor());
            Object contextMenuColors2 = new ContextMenuColors(jU, jT, jT, jS, jS, null);
            mVar.G(contextMenuColors2);
            objN = contextMenuColors2;
        }
        ContextMenuColors contextMenuColors3 = (ContextMenuColors) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return contextMenuColors3;
    }

    private static final long s(ColorStateList colorStateList, long j6) {
        int iJ = k0.j(j6);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iJ)) : null;
        return (numValueOf == null || numValueOf.intValue() == iJ) ? j6 : k0.b(numValueOf.intValue());
    }

    private static final long t(ColorStateList colorStateList, long j6) {
        int iJ = k0.j(j6);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iJ)) : null;
        return (numValueOf == null || numValueOf.intValue() == iJ) ? j6 : k0.b(numValueOf.intValue());
    }

    private static final long u(Context context, int i6, int i7, long j6) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i6, new int[]{i7});
        int iJ = k0.j(j6);
        int color = typedArrayObtainStyledAttributes.getColor(0, iJ);
        typedArrayObtainStyledAttributes.recycle();
        return color == iJ ? j6 : k0.b(color);
    }

    private static final ColorStateList v(Context context, int i6, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i6, new int[]{i7});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }
}
