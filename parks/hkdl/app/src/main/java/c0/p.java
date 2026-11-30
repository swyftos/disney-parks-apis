package c0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import b1.y5;
import c2.a;
import cv.b;
import d3.f0;
import d3.u;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import r3.k;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "title", "locationName", "", "displayStoryDetails", "peptasiaIcon", "", "c", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryBottomDescription.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryBottomDescription.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryBottomDescriptionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,79:1\n113#2:80\n113#2:124\n113#2:163\n1282#3,6:81\n87#4:87\n84#4,9:88\n94#4:171\n80#5,6:97\n87#5,3:112\n90#5,2:121\n80#5,6:136\n87#5,3:151\n90#5,2:160\n94#5:166\n94#5:170\n391#6,9:103\n400#6:123\n391#6,9:142\n400#6:162\n401#6,2:164\n401#6,2:168\n4360#7,6:115\n4360#7,6:154\n99#8:125\n95#8,10:126\n106#8:167\n*S KotlinDebug\n*F\n+ 1 MediaStoryBottomDescription.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryBottomDescriptionKt\n*L\n38#1:80\n50#1:124\n58#1:163\n40#1:81,6\n35#1:87\n35#1:88,9\n35#1:171\n35#1:97,6\n35#1:112,3\n35#1:121,2\n52#1:136,6\n52#1:151,3\n52#1:160,2\n52#1:166\n35#1:170\n35#1:103,9\n35#1:123\n52#1:142,9\n52#1:162\n52#1:164,2\n35#1:168,2\n35#1:115,6\n52#1:154,6\n52#1:125\n52#1:126,10\n52#1:167\n*E\n"})
public final class p {
    public static final void c(Modifier modifier, final String str, final String str2, final boolean z, final String str3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        char c;
        Composer composer3;
        Modifier modifier4;
        char c2;
        int i4;
        Intrinsics.checkNotNullParameter(str2, "locationName");
        Intrinsics.checkNotNullParameter(str3, "peptasiaIcon");
        Composer composerD = composer.D(-567941465);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.w(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.changed(str3) ? 16384 : 8192;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            Modifier modifier5 = i5 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(-567941465, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryBottomDescription (MediaStoryBottomDescription.kt:33)");
            }
            e.a aVar = e.a;
            e.b bVarK = aVar.k();
            Modifier modifierA = a.a(o2.n(modifier5, h.h(16)), z ? 1.0f : 0.0f);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: oz.n
                    public final Object invoke(Object obj) {
                        return p.d((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = u.e(modifierA, true, (Function1) objO);
            i iVar = i.a;
            d0 d0VarA = b0.a(iVar.k(), bVarK, composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierE);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            if (str == null || str.length() == 0) {
                c = '\b';
                composer3 = composerD;
                modifier4 = modifier5;
                c2 = 6;
                i4 = i3;
                composer3.v(-544755823);
            } else {
                composerD.v(-543240078);
                i4 = i3;
                modifier4 = modifier5;
                y5.l(str, (Modifier) null, i0.b.j(), w.f(18), (y) null, k3.d0.b.b(), (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, b.i(), composerD, ((i3 >> 3) & 14) | 200064, 0, 65490);
                composer3 = composerD;
                c = '\b';
                c2 = 6;
                j3.a(g3.i(Modifier.a, h.h(8)), composer3, 6);
            }
            composer3.t();
            Modifier.a aVar3 = Modifier.a;
            d0 d0VarB = b3.b(iVar.j(), aVar.l(), composer3, 0);
            int iHashCode2 = Long.hashCode(g.b(composer3, 0));
            c0 c0VarI2 = composer3.i();
            Modifier modifierE3 = c.e(composer3, aVar3);
            Function0 function0A2 = aVar2.a();
            if (composer3.E() == null) {
                g.d();
            }
            composer3.n();
            if (composer3.C()) {
                composer3.V(function0A2);
            } else {
                composer3.j();
            }
            Composer composerA2 = q3.a(composer3);
            q3.b(composerA2, d0VarB, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE3, aVar2.f());
            f3 f3Var = f3.a;
            z2 z2VarA = b.a();
            i0.a aVar4 = i0.b;
            composer2 = composer3;
            y5.l(str3, (Modifier) null, aVar4.j(), 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, z2VarA, composer2, ((i4 >> 12) & 14) | 384, 0, 65530);
            j3.a(g3.r(aVar3, h.h(8)), composer2, 6);
            y5.l(str2, (Modifier) null, aVar4.j(), w.f(14), (y) null, k3.d0.b.b(), (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, b.i(), composer2, ((i4 >> 6) & 14) | 200064, 0, 65490);
            composer2.l();
            composer2.l();
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: oz.o
                public final Object invoke(Object obj, Object obj2) {
                    return p.e(modifier3, str, str2, z, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, String str, String str2, boolean z, String str3, int i, int i2, Composer composer, int i3) {
        c(modifier, str, str2, z, str3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
