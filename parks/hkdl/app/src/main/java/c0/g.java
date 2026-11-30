package c0;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import b1.b0;
import b1.w;
import b1.y;
import b1.y5;
import c2.l;
import cv.b;
import d3.f0;
import d3.u;
import e0.m;
import g3.z2;
import k1.d3;
import k1.k2;
import k3.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import r3.k;
import s1.v;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "text", "Lkotlin/Function0;", "", "onClick", "", "enabled", "d", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryAccessibilityButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryAccessibilityButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,61:1\n113#2:62\n113#2:63\n113#2:70\n113#2:71\n1282#3,6:64\n1282#3,6:72\n*S KotlinDebug\n*F\n+ 1 MediaStoryAccessibilityButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityButtonKt\n*L\n33#1:62\n36#1:63\n45#1:70\n46#1:71\n58#1:64,6\n48#1:72,6\n*E\n"})
public final class g {
    public static final void d(Modifier modifier, final String str, final Function0<Unit> function0, final boolean z, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer composerD = composer.D(-1775663707);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.w(z) ? 2048 : 1024;
        }
        if (composerD.g((i3 & 1171) != 1170, i3 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(-1775663707, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityButton (MediaStoryAccessibilityButton.kt:30)");
            }
            float f = 0;
            modifier3 = modifier4;
            b0.h(function0, o2.n(modifier4, h.h(f)), z, (m) null, (y) null, (x1) null, (t) null, (w) null, o2.e(h.h(f)), v.e(-1790143864, true, new Function3() { // from class: oz.d
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return g.e(str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i3 >> 6) & 14) | 905969664 | ((i3 >> 3) & 896), 248);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: oz.e
                public final Object invoke(Object obj, Object obj2) {
                    return g.g(modifier3, str, function0, z, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-1790143864, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityButton.<anonymous> (MediaStoryAccessibilityButton.kt:37)");
            }
            d0 d0VarB = d0.b.b();
            z2 z2VarA = b.a();
            long jF = u3.w.f(20);
            i0.a aVar = i0.b;
            long jA = aVar.a();
            Modifier modifierC = androidx.compose.foundation.h.c(l.b(o2.n(Modifier.a, h.h(16)), h.h(10), (x1) null, false, 0L, 0L, 30, (Object) null), aVar.j(), n0.h.a(100));
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: oz.f
                    public final Object invoke(Object obj) {
                        return g.f((f0) obj);
                    }
                };
                composer.I(objO);
            }
            y5.l(str, u.c(modifierC, (Function1) objO), jA, jF, (k3.y) null, d0VarB, (k3.l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, z2VarA, composer, 200064, 0, 65488);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, String str, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        d(modifier, str, function0, z, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
