package gh0;

import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c0.w0;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g3.z2;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import oo0.g2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001aM\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\"\b\u0002\u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\"\b\u0002\u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0004\b\u000e\u0010\r\u001aO\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {MMEConstants.EMPTY, "code", "Lg3/z2;", "style", MMEConstants.EMPTY, "f", "(Ljava/lang/String;Lg3/z2;Landroidx/compose/runtime/Composer;II)V", "content", "Loo0/a;", "node", "Lkotlin/Function3;", "block", "m", "(Ljava/lang/String;Loo0/a;Lg3/z2;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", "k", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/foundation/t;", "border", "Lu3/h;", "elevation", "Lkotlin/Function0;", "h", "(JLandroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/t;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,118:1\n75#2:119\n75#2:120\n75#2:121\n75#2:122\n75#2:124\n75#2:125\n113#3:123\n113#3:126\n1247#4,6:127\n1247#4,6:133\n70#5:139\n67#5,9:140\n77#5:179\n79#6,6:149\n86#6,3:164\n89#6,2:173\n93#6:178\n347#7,9:155\n356#7,3:175\n4206#8,6:167\n*S KotlinDebug\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt\n*L\n34#1:119\n36#1:120\n37#1:121\n38#1:122\n62#1:124\n85#1:125\n44#1:123\n100#1:126\n109#1:127,6\n112#1:133,6\n103#1:139\n103#1:140,9\n103#1:179\n103#1:149,6\n103#1:164,3\n103#1:173,2\n103#1:178\n103#1:155,9\n103#1:175,3\n103#1:167,6\n*E\n"})
public final class l {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt$MarkdownCode$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,118:1\n75#2:119\n*S KotlinDebug\n*F\n+ 1 MarkdownCode.kt\ncom/mikepenz/markdown/compose/elements/MarkdownCodeKt$MarkdownCode$1\n*L\n49#1:119\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ r2 a;
        final /* synthetic */ String b;
        final /* synthetic */ z2 c;

        a(r2 r2Var, String str, z2 z2Var) {
            this.a = r2Var;
            this.b = str;
            this.c = z2Var;
        }

        public final void a(Composer composer, int i) {
            if ((i & 3) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1509917333, i, -1, "com.mikepenz.markdown.compose.elements.MarkdownCode.<anonymous> (MarkdownCode.kt:45)");
            }
            long codeText = ((kotlin.u) composer.p(g2.I())).getCodeText();
            hh0.d.d(this.b, this.c, o2.l(k2.c(Modifier.a, k2.d(0, composer, 0, 1), false, (w0) null, false, 14, (Object) null), this.a), codeText, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, null, composer, 0, 0, 131056);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class b implements PointerInputEventHandler {
        public static final b a = new b();

        b() {
        }

        public final Object invoke(q2.j0 j0Var, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(final String str, final z2 z2Var, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerD = composer.D(1079174087);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && composerD.changed(z2Var)) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerD.c()) {
            composerD.r();
        } else {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                z2Var = ((kotlin.i0) composerD.p(g2.O())).getCode();
                i3 &= -113;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1079174087, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCode (MarkdownCode.kt:34)");
            }
            h(((kotlin.u) composerD.p(g2.I())).getCodeBackground(), o2.p(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, u3.h.h(8), 1, (Object) null), n0.h.d(((kotlin.v) composerD.p(g2.K())).getCodeBackgroundCornerSize()), null, 0.0f, s1.v.e(-1509917333, true, new a(((kotlin.e0) composerD.p(g2.N())).getCodeBlock(), str, z2Var), composerD, 54), composerD, 196656, 24);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.i
                public final Object invoke(Object obj, Object obj2) {
                    return l.g(str, z2Var, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, z2 z2Var, int i, int i2, Composer composer, int i3) {
        f(str, z2Var, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0182  */
    /* JADX WARN: Code duplicated, block: B:103:0x018e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0192  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0131  */
    /* JADX WARN: Code duplicated, block: B:97:0x0151  */
    public static final void h(final long j, Modifier modifier, x1 x1Var, androidx.compose.foundation.t tVar, float f, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        x1 x1Var2;
        int i5;
        int i6;
        androidx.compose.foundation.t tVar2;
        int i7;
        int i8;
        float f2;
        int i9;
        int i10;
        Modifier modifier3;
        x1 x1VarA;
        float fH;
        Modifier modifierG;
        Object objO;
        Composer.a aVar;
        Object objO2;
        int iA;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final x1 x1Var3;
        final androidx.compose.foundation.t tVar3;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer composerD = composer.D(-1417459198);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.A(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    x1Var2 = x1Var;
                    if (composerD.changed(x1Var2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        tVar2 = tVar;
                        if (composerD.changed(tVar2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            f2 = f;
                            if (composerD.x(f2)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i2 & 32) != 0) {
                            i3 |= 196608;
                        } else if ((i & 196608) == 0) {
                            if (composerD.R(function2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) == 74898 || !composerD.c()) {
                            if (i11 != 0) {
                                modifier3 = Modifier.a;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i4 != 0) {
                                x1VarA = q1.a();
                            } else {
                                x1VarA = x1Var2;
                            }
                            if (i6 != 0) {
                                tVar2 = null;
                            }
                            if (i8 != 0) {
                                fH = u3.h.h(0);
                            } else {
                                fH = f2;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                            }
                            Modifier modifierB = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                            x1Var2 = x1VarA;
                            modifierG = Modifier.a;
                            if (tVar2 != null) {
                                modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                            }
                            Modifier modifierA = c2.e.a(androidx.compose.foundation.h.c(modifierB.then(modifierG), j, x1Var2), x1Var2);
                            composerD.v(1849434622);
                            objO = composerD.O();
                            aVar = Composer.a;
                            if (objO == aVar.a()) {
                                objO = new Function1() { // from class: gh0.j
                                    public final Object invoke(Object obj) {
                                        return l.i((d3.f0) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            Modifier modifierE = d3.u.e(modifierA, false, (Function1) objO);
                            Unit unit = Unit.INSTANCE;
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == aVar.a()) {
                                objO2 = b.a;
                                composerD.I(objO2);
                            }
                            composerD.t();
                            Modifier modifierC = q2.t0.c(modifierE, unit, (PointerInputEventHandler) objO2);
                            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                            iA = k1.g.a(composerD, 0);
                            k1.c0 c0VarI = composerD.i();
                            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierC);
                            w2.g.a aVar2 = w2.g.y0;
                            function0A = aVar2.a();
                            if (composerD.E() == null) {
                                k1.g.d();
                            }
                            composerD.n();
                            if (composerD.C()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0VarI, aVar2.e());
                            q3.b(composerA, c0VarI, aVar2.g());
                            function2B = aVar2.b();
                            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                                composerA.I(Integer.valueOf(iA));
                                composerA.e(Integer.valueOf(iA), function2B);
                            }
                            q3.b(composerA, modifierE2, aVar2.f());
                            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                            function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier2 = modifier3;
                            f2 = fH;
                        } else {
                            composerD.r();
                        }
                        x1Var3 = x1Var2;
                        tVar3 = tVar2;
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            final Modifier modifier4 = modifier2;
                            final float f3 = f2;
                            d3VarF.a(new Function2() { // from class: gh0.k
                                public final Object invoke(Object obj, Object obj2) {
                                    return l.j(j, modifier4, x1Var3, tVar3, f3, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    f2 = f;
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (composerD.R(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB2 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA2 = c2.e.a(androidx.compose.foundation.h.c(modifierB2.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE3 = d3.u.e(modifierA2, false, (Function1) objO);
                        Unit unit2 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC2 = q2.t0.c(modifierE3, unit2, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI2 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierC2);
                        w2.g.a aVar3 = w2.g.y0;
                        function0A = aVar3.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI2, aVar3.e());
                        q3.b(composerA, c0VarI2, aVar3.g());
                        function2B = aVar3.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE4, aVar3.f());
                        androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB3 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA3 = c2.e.a(androidx.compose.foundation.h.c(modifierB3.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE5 = d3.u.e(modifierA3, false, (Function1) objO);
                        Unit unit3 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC3 = q2.t0.c(modifierE5, unit3, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI3 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI3 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierC3);
                        w2.g.a aVar4 = w2.g.y0;
                        function0A = aVar4.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI3, aVar4.e());
                        q3.b(composerA, c0VarI3, aVar4.g());
                        function2B = aVar4.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE6, aVar4.f());
                        androidx.compose.foundation.layout.v vVar3 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier5 = modifier2;
                        final float f4 = f2;
                        d3VarF.a(new Function2() { // from class: gh0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, modifier5, x1Var3, tVar3, f4, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                tVar2 = tVar;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (composerD.x(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (composerD.R(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB4 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA4 = c2.e.a(androidx.compose.foundation.h.c(modifierB4.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE7 = d3.u.e(modifierA4, false, (Function1) objO);
                        Unit unit4 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC4 = q2.t0.c(modifierE7, unit4, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI4 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI4 = composerD.i();
                        Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierC4);
                        w2.g.a aVar5 = w2.g.y0;
                        function0A = aVar5.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI4, aVar5.e());
                        q3.b(composerA, c0VarI4, aVar5.g());
                        function2B = aVar5.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE8, aVar5.f());
                        androidx.compose.foundation.layout.v vVar4 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB5 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA5 = c2.e.a(androidx.compose.foundation.h.c(modifierB5.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE9 = d3.u.e(modifierA5, false, (Function1) objO);
                        Unit unit5 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC5 = q2.t0.c(modifierE9, unit5, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI5 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI5 = composerD.i();
                        Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierC5);
                        w2.g.a aVar6 = w2.g.y0;
                        function0A = aVar6.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI5, aVar6.e());
                        q3.b(composerA, c0VarI5, aVar6.g());
                        function2B = aVar6.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE10, aVar6.f());
                        androidx.compose.foundation.layout.v vVar5 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier6 = modifier2;
                        final float f5 = f2;
                        d3VarF.a(new Function2() { // from class: gh0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, modifier6, x1Var3, tVar3, f5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB6 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA6 = c2.e.a(androidx.compose.foundation.h.c(modifierB6.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE11 = d3.u.e(modifierA6, false, (Function1) objO);
                    Unit unit6 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC6 = q2.t0.c(modifierE11, unit6, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI6 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI6 = composerD.i();
                    Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierC6);
                    w2.g.a aVar7 = w2.g.y0;
                    function0A = aVar7.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI6, aVar7.e());
                    q3.b(composerA, c0VarI6, aVar7.g());
                    function2B = aVar7.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE12, aVar7.f());
                    androidx.compose.foundation.layout.v vVar6 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB7 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA7 = c2.e.a(androidx.compose.foundation.h.c(modifierB7.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE13 = d3.u.e(modifierA7, false, (Function1) objO);
                    Unit unit7 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC7 = q2.t0.c(modifierE13, unit7, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI7 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI7 = composerD.i();
                    Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierC7);
                    w2.g.a aVar8 = w2.g.y0;
                    function0A = aVar8.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI7, aVar8.e());
                    q3.b(composerA, c0VarI7, aVar8.g());
                    function2B = aVar8.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE14, aVar8.f());
                    androidx.compose.foundation.layout.v vVar7 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier7 = modifier2;
                    final float f6 = f2;
                    d3VarF.a(new Function2() { // from class: gh0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, modifier7, x1Var3, tVar3, f6, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            x1Var2 = x1Var;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    tVar2 = tVar;
                    if (composerD.changed(tVar2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (composerD.x(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (composerD.R(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB8 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA8 = c2.e.a(androidx.compose.foundation.h.c(modifierB8.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE15 = d3.u.e(modifierA8, false, (Function1) objO);
                        Unit unit8 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC8 = q2.t0.c(modifierE15, unit8, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI8 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI8 = composerD.i();
                        Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifierC8);
                        w2.g.a aVar9 = w2.g.y0;
                        function0A = aVar9.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI8, aVar9.e());
                        q3.b(composerA, c0VarI8, aVar9.g());
                        function2B = aVar9.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE16, aVar9.f());
                        androidx.compose.foundation.layout.v vVar8 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB9 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA9 = c2.e.a(androidx.compose.foundation.h.c(modifierB9.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE17 = d3.u.e(modifierA9, false, (Function1) objO);
                        Unit unit9 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC9 = q2.t0.c(modifierE17, unit9, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI9 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI9 = composerD.i();
                        Modifier modifierE18 = androidx.compose.ui.c.e(composerD, modifierC9);
                        w2.g.a aVar10 = w2.g.y0;
                        function0A = aVar10.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI9, aVar10.e());
                        q3.b(composerA, c0VarI9, aVar10.g());
                        function2B = aVar10.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE18, aVar10.f());
                        androidx.compose.foundation.layout.v vVar9 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier8 = modifier2;
                        final float f7 = f2;
                        d3VarF.a(new Function2() { // from class: gh0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, modifier8, x1Var3, tVar3, f7, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB10 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA10 = c2.e.a(androidx.compose.foundation.h.c(modifierB10.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE19 = d3.u.e(modifierA10, false, (Function1) objO);
                    Unit unit10 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC10 = q2.t0.c(modifierE19, unit10, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI10 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI10 = composerD.i();
                    Modifier modifierE110 = androidx.compose.ui.c.e(composerD, modifierC10);
                    w2.g.a aVar11 = w2.g.y0;
                    function0A = aVar11.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI10, aVar11.e());
                    q3.b(composerA, c0VarI10, aVar11.g());
                    function2B = aVar11.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE110, aVar11.f());
                    androidx.compose.foundation.layout.v vVar10 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB11 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA11 = c2.e.a(androidx.compose.foundation.h.c(modifierB11.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE111 = d3.u.e(modifierA11, false, (Function1) objO);
                    Unit unit11 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC11 = q2.t0.c(modifierE111, unit11, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI11 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI11 = composerD.i();
                    Modifier modifierE112 = androidx.compose.ui.c.e(composerD, modifierC11);
                    w2.g.a aVar12 = w2.g.y0;
                    function0A = aVar12.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI11, aVar12.e());
                    q3.b(composerA, c0VarI11, aVar12.g());
                    function2B = aVar12.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE112, aVar12.f());
                    androidx.compose.foundation.layout.v vVar11 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier9 = modifier2;
                    final float f8 = f2;
                    d3VarF.a(new Function2() { // from class: gh0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, modifier9, x1Var3, tVar3, f8, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            tVar2 = tVar;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (composerD.x(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB12 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA12 = c2.e.a(androidx.compose.foundation.h.c(modifierB12.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE113 = d3.u.e(modifierA12, false, (Function1) objO);
                    Unit unit12 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC12 = q2.t0.c(modifierE113, unit12, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI12 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI12 = composerD.i();
                    Modifier modifierE114 = androidx.compose.ui.c.e(composerD, modifierC12);
                    w2.g.a aVar13 = w2.g.y0;
                    function0A = aVar13.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI12, aVar13.e());
                    q3.b(composerA, c0VarI12, aVar13.g());
                    function2B = aVar13.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE114, aVar13.f());
                    androidx.compose.foundation.layout.v vVar12 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB13 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA13 = c2.e.a(androidx.compose.foundation.h.c(modifierB13.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE115 = d3.u.e(modifierA13, false, (Function1) objO);
                    Unit unit13 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC13 = q2.t0.c(modifierE115, unit13, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI13 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI13 = composerD.i();
                    Modifier modifierE116 = androidx.compose.ui.c.e(composerD, modifierC13);
                    w2.g.a aVar14 = w2.g.y0;
                    function0A = aVar14.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI13, aVar14.e());
                    q3.b(composerA, c0VarI13, aVar14.g());
                    function2B = aVar14.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE116, aVar14.f());
                    androidx.compose.foundation.layout.v vVar13 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier10 = modifier2;
                    final float f9 = f2;
                    d3VarF.a(new Function2() { // from class: gh0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, modifier10, x1Var3, tVar3, f9, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB14 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA14 = c2.e.a(androidx.compose.foundation.h.c(modifierB14.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE117 = d3.u.e(modifierA14, false, (Function1) objO);
                Unit unit14 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC14 = q2.t0.c(modifierE117, unit14, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI14 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI14 = composerD.i();
                Modifier modifierE118 = androidx.compose.ui.c.e(composerD, modifierC14);
                w2.g.a aVar15 = w2.g.y0;
                function0A = aVar15.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI14, aVar15.e());
                q3.b(composerA, c0VarI14, aVar15.g());
                function2B = aVar15.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE118, aVar15.f());
                androidx.compose.foundation.layout.v vVar14 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB15 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA15 = c2.e.a(androidx.compose.foundation.h.c(modifierB15.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE119 = d3.u.e(modifierA15, false, (Function1) objO);
                Unit unit15 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC15 = q2.t0.c(modifierE119, unit15, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI15 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI15 = composerD.i();
                Modifier modifierE1110 = androidx.compose.ui.c.e(composerD, modifierC15);
                w2.g.a aVar16 = w2.g.y0;
                function0A = aVar16.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI15, aVar16.e());
                q3.b(composerA, c0VarI15, aVar16.g());
                function2B = aVar16.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE1110, aVar16.f());
                androidx.compose.foundation.layout.v vVar15 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier11 = modifier2;
                final float f10 = f2;
                d3VarF.a(new Function2() { // from class: gh0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, modifier11, x1Var3, tVar3, f10, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    tVar2 = tVar;
                    if (composerD.changed(tVar2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        if (composerD.x(f2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (composerD.R(function2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB16 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA16 = c2.e.a(androidx.compose.foundation.h.c(modifierB16.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE1111 = d3.u.e(modifierA16, false, (Function1) objO);
                        Unit unit16 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC16 = q2.t0.c(modifierE1111, unit16, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI16 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI16 = composerD.i();
                        Modifier modifierE1112 = androidx.compose.ui.c.e(composerD, modifierC16);
                        w2.g.a aVar17 = w2.g.y0;
                        function0A = aVar17.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI16, aVar17.e());
                        q3.b(composerA, c0VarI16, aVar17.g());
                        function2B = aVar17.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE1112, aVar17.f());
                        androidx.compose.foundation.layout.v vVar16 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    } else {
                        if (i11 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            x1VarA = q1.a();
                        } else {
                            x1VarA = x1Var2;
                        }
                        if (i6 != 0) {
                            tVar2 = null;
                        }
                        if (i8 != 0) {
                            fH = u3.h.h(0);
                        } else {
                            fH = f2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                        }
                        Modifier modifierB17 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                        x1Var2 = x1VarA;
                        modifierG = Modifier.a;
                        if (tVar2 != null) {
                            modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                        }
                        Modifier modifierA17 = c2.e.a(androidx.compose.foundation.h.c(modifierB17.then(modifierG), j, x1Var2), x1Var2);
                        composerD.v(1849434622);
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = new Function1() { // from class: gh0.j
                                public final Object invoke(Object obj) {
                                    return l.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        Modifier modifierE1113 = d3.u.e(modifierA17, false, (Function1) objO);
                        Unit unit17 = Unit.INSTANCE;
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = b.a;
                            composerD.I(objO2);
                        }
                        composerD.t();
                        Modifier modifierC17 = q2.t0.c(modifierE1113, unit17, (PointerInputEventHandler) objO2);
                        u2.d0 d0VarI17 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI17 = composerD.i();
                        Modifier modifierE1114 = androidx.compose.ui.c.e(composerD, modifierC17);
                        w2.g.a aVar18 = w2.g.y0;
                        function0A = aVar18.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI17, aVar18.e());
                        q3.b(composerA, c0VarI17, aVar18.g());
                        function2B = aVar18.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE1114, aVar18.f());
                        androidx.compose.foundation.layout.v vVar17 = androidx.compose.foundation.layout.v.a;
                        function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier2 = modifier3;
                        f2 = fH;
                    }
                    x1Var3 = x1Var2;
                    tVar3 = tVar2;
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final Modifier modifier12 = modifier2;
                        final float f11 = f2;
                        d3VarF.a(new Function2() { // from class: gh0.k
                            public final Object invoke(Object obj, Object obj2) {
                                return l.j(j, modifier12, x1Var3, tVar3, f11, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f2 = f;
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB18 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA18 = c2.e.a(androidx.compose.foundation.h.c(modifierB18.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE1115 = d3.u.e(modifierA18, false, (Function1) objO);
                    Unit unit18 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC18 = q2.t0.c(modifierE1115, unit18, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI18 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI18 = composerD.i();
                    Modifier modifierE1116 = androidx.compose.ui.c.e(composerD, modifierC18);
                    w2.g.a aVar19 = w2.g.y0;
                    function0A = aVar19.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI18, aVar19.e());
                    q3.b(composerA, c0VarI18, aVar19.g());
                    function2B = aVar19.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE1116, aVar19.f());
                    androidx.compose.foundation.layout.v vVar18 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB19 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA19 = c2.e.a(androidx.compose.foundation.h.c(modifierB19.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE1117 = d3.u.e(modifierA19, false, (Function1) objO);
                    Unit unit19 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC19 = q2.t0.c(modifierE1117, unit19, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI19 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI19 = composerD.i();
                    Modifier modifierE1118 = androidx.compose.ui.c.e(composerD, modifierC19);
                    w2.g.a aVar110 = w2.g.y0;
                    function0A = aVar110.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI19, aVar110.e());
                    q3.b(composerA, c0VarI19, aVar110.g());
                    function2B = aVar110.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE1118, aVar110.f());
                    androidx.compose.foundation.layout.v vVar19 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier13 = modifier2;
                    final float f12 = f2;
                    d3VarF.a(new Function2() { // from class: gh0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, modifier13, x1Var3, tVar3, f12, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            tVar2 = tVar;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (composerD.x(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB110 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA110 = c2.e.a(androidx.compose.foundation.h.c(modifierB110.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE1119 = d3.u.e(modifierA110, false, (Function1) objO);
                    Unit unit110 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC110 = q2.t0.c(modifierE1119, unit110, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI110 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI110 = composerD.i();
                    Modifier modifierE11110 = androidx.compose.ui.c.e(composerD, modifierC110);
                    w2.g.a aVar111 = w2.g.y0;
                    function0A = aVar111.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI110, aVar111.e());
                    q3.b(composerA, c0VarI110, aVar111.g());
                    function2B = aVar111.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE11110, aVar111.f());
                    androidx.compose.foundation.layout.v vVar110 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB111 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA111 = c2.e.a(androidx.compose.foundation.h.c(modifierB111.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE11111 = d3.u.e(modifierA111, false, (Function1) objO);
                    Unit unit111 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC111 = q2.t0.c(modifierE11111, unit111, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI111 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI111 = composerD.i();
                    Modifier modifierE11112 = androidx.compose.ui.c.e(composerD, modifierC111);
                    w2.g.a aVar112 = w2.g.y0;
                    function0A = aVar112.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI111, aVar112.e());
                    q3.b(composerA, c0VarI111, aVar112.g());
                    function2B = aVar112.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE11112, aVar112.f());
                    androidx.compose.foundation.layout.v vVar111 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier14 = modifier2;
                    final float f13 = f2;
                    d3VarF.a(new Function2() { // from class: gh0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, modifier14, x1Var3, tVar3, f13, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB112 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA112 = c2.e.a(androidx.compose.foundation.h.c(modifierB112.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE11113 = d3.u.e(modifierA112, false, (Function1) objO);
                Unit unit112 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC112 = q2.t0.c(modifierE11113, unit112, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI112 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI112 = composerD.i();
                Modifier modifierE11114 = androidx.compose.ui.c.e(composerD, modifierC112);
                w2.g.a aVar113 = w2.g.y0;
                function0A = aVar113.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI112, aVar113.e());
                q3.b(composerA, c0VarI112, aVar113.g());
                function2B = aVar113.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE11114, aVar113.f());
                androidx.compose.foundation.layout.v vVar112 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB113 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA113 = c2.e.a(androidx.compose.foundation.h.c(modifierB113.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE11115 = d3.u.e(modifierA113, false, (Function1) objO);
                Unit unit113 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC113 = q2.t0.c(modifierE11115, unit113, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI113 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI113 = composerD.i();
                Modifier modifierE11116 = androidx.compose.ui.c.e(composerD, modifierC113);
                w2.g.a aVar114 = w2.g.y0;
                function0A = aVar114.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI113, aVar114.e());
                q3.b(composerA, c0VarI113, aVar114.g());
                function2B = aVar114.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE11116, aVar114.f());
                androidx.compose.foundation.layout.v vVar113 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier15 = modifier2;
                final float f14 = f2;
                d3VarF.a(new Function2() { // from class: gh0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, modifier15, x1Var3, tVar3, f14, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        x1Var2 = x1Var;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                tVar2 = tVar;
                if (composerD.changed(tVar2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (composerD.x(f2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB114 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA114 = c2.e.a(androidx.compose.foundation.h.c(modifierB114.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE11117 = d3.u.e(modifierA114, false, (Function1) objO);
                    Unit unit114 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC114 = q2.t0.c(modifierE11117, unit114, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI114 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI114 = composerD.i();
                    Modifier modifierE11118 = androidx.compose.ui.c.e(composerD, modifierC114);
                    w2.g.a aVar115 = w2.g.y0;
                    function0A = aVar115.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI114, aVar115.e());
                    q3.b(composerA, c0VarI114, aVar115.g());
                    function2B = aVar115.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE11118, aVar115.f());
                    androidx.compose.foundation.layout.v vVar114 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        x1VarA = q1.a();
                    } else {
                        x1VarA = x1Var2;
                    }
                    if (i6 != 0) {
                        tVar2 = null;
                    }
                    if (i8 != 0) {
                        fH = u3.h.h(0);
                    } else {
                        fH = f2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                    }
                    Modifier modifierB115 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                    x1Var2 = x1VarA;
                    modifierG = Modifier.a;
                    if (tVar2 != null) {
                        modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                    }
                    Modifier modifierA115 = c2.e.a(androidx.compose.foundation.h.c(modifierB115.then(modifierG), j, x1Var2), x1Var2);
                    composerD.v(1849434622);
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: gh0.j
                            public final Object invoke(Object obj) {
                                return l.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    Modifier modifierE11119 = d3.u.e(modifierA115, false, (Function1) objO);
                    Unit unit115 = Unit.INSTANCE;
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = b.a;
                        composerD.I(objO2);
                    }
                    composerD.t();
                    Modifier modifierC115 = q2.t0.c(modifierE11119, unit115, (PointerInputEventHandler) objO2);
                    u2.d0 d0VarI115 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI115 = composerD.i();
                    Modifier modifierE111110 = androidx.compose.ui.c.e(composerD, modifierC115);
                    w2.g.a aVar116 = w2.g.y0;
                    function0A = aVar116.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI115, aVar116.e());
                    q3.b(composerA, c0VarI115, aVar116.g());
                    function2B = aVar116.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE111110, aVar116.f());
                    androidx.compose.foundation.layout.v vVar115 = androidx.compose.foundation.layout.v.a;
                    function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier2 = modifier3;
                    f2 = fH;
                }
                x1Var3 = x1Var2;
                tVar3 = tVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier16 = modifier2;
                    final float f15 = f2;
                    d3VarF.a(new Function2() { // from class: gh0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return l.j(j, modifier16, x1Var3, tVar3, f15, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB116 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA116 = c2.e.a(androidx.compose.foundation.h.c(modifierB116.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE111111 = d3.u.e(modifierA116, false, (Function1) objO);
                Unit unit116 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC116 = q2.t0.c(modifierE111111, unit116, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI116 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI116 = composerD.i();
                Modifier modifierE111112 = androidx.compose.ui.c.e(composerD, modifierC116);
                w2.g.a aVar117 = w2.g.y0;
                function0A = aVar117.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI116, aVar117.e());
                q3.b(composerA, c0VarI116, aVar117.g());
                function2B = aVar117.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE111112, aVar117.f());
                androidx.compose.foundation.layout.v vVar116 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB117 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA117 = c2.e.a(androidx.compose.foundation.h.c(modifierB117.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE111113 = d3.u.e(modifierA117, false, (Function1) objO);
                Unit unit117 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC117 = q2.t0.c(modifierE111113, unit117, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI117 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI117 = composerD.i();
                Modifier modifierE111114 = androidx.compose.ui.c.e(composerD, modifierC117);
                w2.g.a aVar118 = w2.g.y0;
                function0A = aVar118.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI117, aVar118.e());
                q3.b(composerA, c0VarI117, aVar118.g());
                function2B = aVar118.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE111114, aVar118.f());
                androidx.compose.foundation.layout.v vVar117 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier17 = modifier2;
                final float f16 = f2;
                d3VarF.a(new Function2() { // from class: gh0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, modifier17, x1Var3, tVar3, f16, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        tVar2 = tVar;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                f2 = f;
                if (composerD.x(f2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i2 & 32) != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if (composerD.R(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB118 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA118 = c2.e.a(androidx.compose.foundation.h.c(modifierB118.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE111115 = d3.u.e(modifierA118, false, (Function1) objO);
                Unit unit118 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC118 = q2.t0.c(modifierE111115, unit118, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI118 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI118 = composerD.i();
                Modifier modifierE111116 = androidx.compose.ui.c.e(composerD, modifierC118);
                w2.g.a aVar119 = w2.g.y0;
                function0A = aVar119.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI118, aVar119.e());
                q3.b(composerA, c0VarI118, aVar119.g());
                function2B = aVar119.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE111116, aVar119.f());
                androidx.compose.foundation.layout.v vVar118 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    x1VarA = q1.a();
                } else {
                    x1VarA = x1Var2;
                }
                if (i6 != 0) {
                    tVar2 = null;
                }
                if (i8 != 0) {
                    fH = u3.h.h(0);
                } else {
                    fH = f2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
                }
                Modifier modifierB119 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
                x1Var2 = x1VarA;
                modifierG = Modifier.a;
                if (tVar2 != null) {
                    modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
                }
                Modifier modifierA119 = c2.e.a(androidx.compose.foundation.h.c(modifierB119.then(modifierG), j, x1Var2), x1Var2);
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: gh0.j
                        public final Object invoke(Object obj) {
                            return l.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                Modifier modifierE111117 = d3.u.e(modifierA119, false, (Function1) objO);
                Unit unit119 = Unit.INSTANCE;
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = b.a;
                    composerD.I(objO2);
                }
                composerD.t();
                Modifier modifierC119 = q2.t0.c(modifierE111117, unit119, (PointerInputEventHandler) objO2);
                u2.d0 d0VarI119 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI119 = composerD.i();
                Modifier modifierE111118 = androidx.compose.ui.c.e(composerD, modifierC119);
                w2.g.a aVar1110 = w2.g.y0;
                function0A = aVar1110.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI119, aVar1110.e());
                q3.b(composerA, c0VarI119, aVar1110.g());
                function2B = aVar1110.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE111118, aVar1110.f());
                androidx.compose.foundation.layout.v vVar119 = androidx.compose.foundation.layout.v.a;
                function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier3;
                f2 = fH;
            }
            x1Var3 = x1Var2;
            tVar3 = tVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier18 = modifier2;
                final float f17 = f2;
                d3VarF.a(new Function2() { // from class: gh0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return l.j(j, modifier18, x1Var3, tVar3, f17, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        f2 = f;
        if ((i2 & 32) != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            if (composerD.R(function2)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i3 |= i10;
        }
        if ((74899 & i3) == 74898) {
            if (i11 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i4 != 0) {
                x1VarA = q1.a();
            } else {
                x1VarA = x1Var2;
            }
            if (i6 != 0) {
                tVar2 = null;
            }
            if (i8 != 0) {
                fH = u3.h.h(0);
            } else {
                fH = f2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
            }
            Modifier modifierB1110 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
            x1Var2 = x1VarA;
            modifierG = Modifier.a;
            if (tVar2 != null) {
                modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
            }
            Modifier modifierA1110 = c2.e.a(androidx.compose.foundation.h.c(modifierB1110.then(modifierG), j, x1Var2), x1Var2);
            composerD.v(1849434622);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: gh0.j
                    public final Object invoke(Object obj) {
                        return l.i((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            composerD.t();
            Modifier modifierE111119 = d3.u.e(modifierA1110, false, (Function1) objO);
            Unit unit1110 = Unit.INSTANCE;
            composerD.v(1849434622);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = b.a;
                composerD.I(objO2);
            }
            composerD.t();
            Modifier modifierC1110 = q2.t0.c(modifierE111119, unit1110, (PointerInputEventHandler) objO2);
            u2.d0 d0VarI1110 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI1110 = composerD.i();
            Modifier modifierE1111110 = androidx.compose.ui.c.e(composerD, modifierC1110);
            w2.g.a aVar1111 = w2.g.y0;
            function0A = aVar1111.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI1110, aVar1111.e());
            q3.b(composerA, c0VarI1110, aVar1111.g());
            function2B = aVar1111.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE1111110, aVar1111.f());
            androidx.compose.foundation.layout.v vVar1110 = androidx.compose.foundation.layout.v.a;
            function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
            f2 = fH;
        } else {
            if (i11 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i4 != 0) {
                x1VarA = q1.a();
            } else {
                x1VarA = x1Var2;
            }
            if (i6 != 0) {
                tVar2 = null;
            }
            if (i8 != 0) {
                fH = u3.h.h(0);
            } else {
                fH = f2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1417459198, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBackground (MarkdownCode.kt:101)");
            }
            Modifier modifierB1111 = c2.l.b(modifier3, fH, x1VarA, false, 0L, 0L, 24, (Object) null);
            x1Var2 = x1VarA;
            modifierG = Modifier.a;
            if (tVar2 != null) {
                modifierG = androidx.compose.foundation.m.g(modifierG, tVar2, x1Var2);
            }
            Modifier modifierA1111 = c2.e.a(androidx.compose.foundation.h.c(modifierB1111.then(modifierG), j, x1Var2), x1Var2);
            composerD.v(1849434622);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: gh0.j
                    public final Object invoke(Object obj) {
                        return l.i((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            composerD.t();
            Modifier modifierE1111111 = d3.u.e(modifierA1111, false, (Function1) objO);
            Unit unit1111 = Unit.INSTANCE;
            composerD.v(1849434622);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = b.a;
                composerD.I(objO2);
            }
            composerD.t();
            Modifier modifierC1111 = q2.t0.c(modifierE1111111, unit1111, (PointerInputEventHandler) objO2);
            u2.d0 d0VarI1111 = androidx.compose.foundation.layout.p.i(y1.e.a.o(), true);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI1111 = composerD.i();
            Modifier modifierE1111112 = androidx.compose.ui.c.e(composerD, modifierC1111);
            w2.g.a aVar1112 = w2.g.y0;
            function0A = aVar1112.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI1111, aVar1112.e());
            q3.b(composerA, c0VarI1111, aVar1112.g());
            function2B = aVar1112.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE1111112, aVar1112.f());
            androidx.compose.foundation.layout.v vVar1111 = androidx.compose.foundation.layout.v.a;
            function2.invoke(composerD, Integer.valueOf((i3 >> 15) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
            f2 = fH;
        }
        x1Var3 = x1Var2;
        tVar3 = tVar2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier19 = modifier2;
            final float f18 = f2;
            d3VarF.a(new Function2() { // from class: gh0.k
                public final Object invoke(Object obj, Object obj2) {
                    return l.j(j, modifier19, x1Var3, tVar3, f18, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.B0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(long j, Modifier modifier, x1 x1Var, androidx.compose.foundation.t tVar, float f, Function2 function2, int i, int i2, Composer composer, int i3) {
        h(j, modifier, x1Var, tVar, f, function2, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void k(final String str, final oo0.a aVar, z2 z2Var, Function5<? super String, ? super String, ? super z2, ? super Composer, ? super Integer, Unit> function5, Composer composer, final int i, final int i2) {
        int i3;
        final Function5<? super String, ? super String, ? super z2, ? super Composer, ? super Integer, Unit> function6;
        final z2 z2Var2;
        CharSequence charSequenceB;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Composer composerD = composer.D(-1394309178);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && composerD.changed(z2Var)) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerD.R(function5) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerD.c()) {
            composerD.r();
            z2Var2 = z2Var;
            function6 = function5;
        } else {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 4) != 0) {
                    z2Var = ((kotlin.i0) composerD.p(g2.O())).getCode();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    function5 = gh0.a.a.b();
                }
            } else {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            z2 z2Var3 = z2Var;
            Function5<? super String, ? super String, ? super z2, ? super Composer, ? super Integer, Unit> function7 = function5;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1394309178, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeBlock (MarkdownCode.kt:86)");
            }
            int iB = ((oo0.a) aVar.getChildren().get(0)).b();
            int iA = ((oo0.a) aVar.getChildren().get(aVar.getChildren().size() - 1)).a();
            oo0.a aVarA = oo0.d.a(aVar, no0.e.E);
            function7.invoke(StringsKt.replaceIndent$default(str.subSequence(iB, iA).toString(), (String) null, 1, (Object) null), (aVarA == null || (charSequenceB = oo0.d.b(aVarA, str)) == null) ? null : charSequenceB.toString(), z2Var3, composerD, Integer.valueOf(i3 & 8064));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function7;
            z2Var2 = z2Var3;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.h
                public final Object invoke(Object obj, Object obj2) {
                    return l.l(str, aVar, z2Var2, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, oo0.a aVar, z2 z2Var, Function5 function5, int i, int i2, Composer composer, int i3) {
        k(str, aVar, z2Var, function5, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void m(final String str, final oo0.a aVar, z2 z2Var, Function5<? super String, ? super String, ? super z2, ? super Composer, ? super Integer, Unit> function5, Composer composer, final int i, final int i2) {
        int i3;
        z2 code;
        Function5<? super String, ? super String, ? super z2, ? super Composer, ? super Integer, Unit> function5A;
        z2 z2Var2;
        final Function5<? super String, ? super String, ? super z2, ? super Composer, ? super Integer, Unit> function6;
        final z2 z2Var3;
        CharSequence charSequenceB;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Composer composerD = composer.D(1859183210);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && composerD.changed(z2Var)) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerD.R(function5) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerD.c()) {
            composerD.r();
            z2Var3 = z2Var;
            function6 = function5;
        } else {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 4) != 0) {
                    code = ((kotlin.i0) composerD.p(g2.O())).getCode();
                    i3 &= -897;
                } else {
                    code = z2Var;
                }
                if (i4 != 0) {
                    z2Var2 = code;
                    function5A = gh0.a.a.a();
                } else {
                    function5A = function5;
                    z2Var2 = code;
                }
            } else {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                z2Var2 = z2Var;
                function5A = function5;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1859183210, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownCodeFence (MarkdownCode.kt:63)");
            }
            oo0.a aVarA = oo0.d.a(aVar, no0.e.E);
            String string = (aVarA == null || (charSequenceB = oo0.d.b(aVarA, str)) == null) ? null : charSequenceB.toString();
            if (aVar.getChildren().size() >= 3) {
                function5A.invoke(StringsKt.replaceIndent$default(str.subSequence(((oo0.a) aVar.getChildren().get(2)).b(), ((oo0.a) aVar.getChildren().get(RangesKt.coerceAtLeast(aVar.getChildren().size() - 2, (string == null || aVar.getChildren().size() <= 3) ? 2 : 3))).a()).toString(), (String) null, 1, (Object) null), string, z2Var2, composerD, Integer.valueOf(i3 & 8064));
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function5A;
            z2Var3 = z2Var2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.g
                public final Object invoke(Object obj, Object obj2) {
                    return l.n(str, aVar, z2Var3, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(String str, oo0.a aVar, z2 z2Var, Function5 function5, int i, int i2, Composer composer, int i3) {
        m(str, aVar, z2Var, function5, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
