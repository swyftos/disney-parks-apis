package lj0;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.a3;
import androidx.compose.ui.platform.g1;
import com.twobigears.audio360.AudioEngine;
import i2.s;
import java.net.URL;
import k1.b0;
import k1.d3;
import k1.g2;
import k1.h2;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/ui/a;", "uiClient", "Lkotlin/Function0;", "", "onExit", "Llj0/l;", "globalState", "f", "(Lcom/salesforce/android/smi/ui/a;Lkotlin/jvm/functions/Function0;Llj0/l;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalMessagingInAppUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMessagingInAppUI.kt\ncom/salesforce/android/smi/ui/internal/InternalMessagingInAppUIKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,52:1\n75#2:53\n75#2:54\n75#2:61\n75#2:62\n1282#3,6:55\n1282#3,6:63\n*S KotlinDebug\n*F\n+ 1 InternalMessagingInAppUI.kt\ncom/salesforce/android/smi/ui/internal/InternalMessagingInAppUIKt\n*L\n26#1:53\n49#1:54\n30#1:61\n31#1:62\n50#1:55,6\n35#1:63,6\n*E\n"})
public final class g {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends AdaptedFunctionReference implements Function1<URL, Unit> {
        a(Object obj) {
            super(1, obj, s.class, "openCustomTab", "openCustomTab(Landroid/content/Context;Ljava/net/URL;)Lkotlin/Unit;", 9);
        }

        public final void a(URL url) {
            Intrinsics.checkNotNullParameter(url, "p0");
            s.b((Context) ((AdaptedFunctionReference) this).receiver, url);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((URL) obj);
            return Unit.INSTANCE;
        }
    }

    public static final void f(final com.salesforce.android.smi.ui.a aVar, final Function0<Unit> function0, l lVar, Composer composer, final int i, final int i2) {
        int i3;
        final l lVarB;
        Intrinsics.checkNotNullParameter(aVar, "uiClient");
        Intrinsics.checkNotNullParameter(function0, "onExit");
        Composer composerD = composer.D(394336803);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                lVarB = lVar;
                int i4 = composerD.R(lVarB) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                i3 |= i4;
            } else {
                lVarB = lVar;
            }
            i3 |= i4;
        } else {
            lVarB = lVar;
        }
        int i5 = i3;
        if (composerD.g((i5 & 147) != 146, i5 & 1)) {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                int i6 = i5 << 3;
                i5 &= -897;
                lVarB = l.INSTANCE.b((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), aVar, function0, composerD, (i6 & 112) | 3072 | (i6 & 896));
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(394336803, i5, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI (InternalMessagingInAppUI.kt:28)");
            }
            pk0.k.e(lVarB.getColorsOverride(), lVarB.getIconsOverride(), false, v.e(175547949, true, new Function2() { // from class: lj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return g.g(lVarB, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, 3072, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final l lVar2 = lVarB;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: lj0.c
                public final Object invoke(Object obj, Object obj2) {
                    return g.k(aVar, function0, lVar2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(final l lVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(175547949, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous> (InternalMessagingInAppUI.kt:29)");
            }
            Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
            a3 a3Var = (a3) composer.p(g1.r());
            g2 g2VarR = g1.r();
            kj0.k kVarG = lVar.getUiConfiguration().g();
            boolean zR = composer.R(context);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new a(context);
                composer.I(objO);
            }
            b0.c(g2VarR.d(new kotlin.f(kVarG, a3Var, (Function1) objO)), v.e(1973525229, true, new Function2() { // from class: lj0.d
                public final Object invoke(Object obj, Object obj2) {
                    return g.h(lVar, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(final l lVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1973525229, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous>.<anonymous> (InternalMessagingInAppUI.kt:36)");
            }
            b0.c(p000sk0.g2.c().d(lVar), v.e(-2016600147, true, new Function2() { // from class: lj0.e
                public final Object invoke(Object obj, Object obj2) {
                    return g.i(lVar, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(final l lVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2016600147, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous>.<anonymous>.<anonymous> (InternalMessagingInAppUI.kt:37)");
            }
            b0.c(k1.g2.c().d(lVar.getViewComponents()), v.e(-1004194707, true, new Function2() { // from class: lj0.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.j(lVar, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(l lVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1004194707, i, -1, "com.salesforce.android.smi.ui.internal.InternalMessagingInAppUI.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InternalMessagingInAppUI.kt:38)");
            }
            a0.u(lVar, null, composer, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(com.salesforce.android.smi.ui.a aVar, Function0 function0, l lVar, int i, int i2, Composer composer, int i3) {
        f(aVar, function0, lVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
