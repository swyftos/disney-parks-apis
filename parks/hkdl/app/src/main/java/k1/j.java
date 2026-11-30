package k1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lm.c;
import om.ComponentThemes;
import om.NotificationIndicatorTheme;
import om.SurfaceTheme;
import om.TabTheme;
import om.b;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\f\"\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\f¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, d2 = {"Llm/c;", "bridge", "Lkotlin/Function0;", "", UXProxyConstants.FlowControl.CONTENT_KEY, "k", "(Llm/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lk1/g2;", "Lom/a;", "a", "Lk1/g2;", "o", "()Lk1/g2;", "LocalComponentThemes", "Lom/g;", "b", "q", "LocalSurfaceTheme", "Lom/h;", "c", "r", "LocalTabTheme", "Lom/f;", "d", "p", "LocalNotificationIndicatorTheme", "themes", "vista-theme-engine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVistaThemeProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaThemeProvider.kt\ncom/disney/vista_theme_engine/compose/VistaThemeProviderKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,63:1\n85#2:64\n*S KotlinDebug\n*F\n+ 1 VistaThemeProvider.kt\ncom/disney/vista_theme_engine/compose/VistaThemeProviderKt\n*L\n57#1:64\n*E\n"})
public final class j {
    private static final g2<ComponentThemes> a = b0.j(new Function0() { // from class: mm.d
        public final Object invoke() {
            return j.g();
        }
    });
    private static final g2<SurfaceTheme> b = b0.j(new Function0() { // from class: mm.e
        public final Object invoke() {
            return j.i();
        }
    });
    private static final g2<TabTheme> c = b0.j(new Function0() { // from class: mm.f
        public final Object invoke() {
            return j.j();
        }
    });
    private static final g2<NotificationIndicatorTheme> d = b0.j(new Function0() { // from class: mm.g
        public final Object invoke() {
            return j.h();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComponentThemes g() {
        throw new IllegalStateException("No ComponentThemes provided. Wrap content in VistaThemeProvider.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationIndicatorTheme h() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceTheme i() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TabTheme j() {
        return null;
    }

    public static final void k(final c cVar, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(cVar, "bridge");
        Intrinsics.checkNotNullParameter(function2, UXProxyConstants.FlowControl.CONTENT_KEY);
        Composer composerD = composer.D(1092574098);
        if ((i & 6) == 0) {
            i2 = (composerD.R(cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(1092574098, i2, -1, "com.disney.vista_theme_engine.compose.VistaThemeProvider (VistaThemeProvider.kt:55)");
            }
            ComponentThemes componentThemesL = l(d0.b(cVar.c(), (Object) null, (CoroutineContext) null, composerD, 48, 2));
            if (componentThemesL == null) {
                componentThemesL = b.b(b.a, false, 1, null);
            }
            b0.c(a.d(componentThemesL), v.e(270860370, true, new Function2() { // from class: mm.h
                public final Object invoke(Object obj, Object obj2) {
                    return j.m(function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, h2.i | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mm.i
                public final Object invoke(Object obj, Object obj2) {
                    return j.n(cVar, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ComponentThemes l(n3<ComponentThemes> n3Var) {
        return (ComponentThemes) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(270860370, i, -1, "com.disney.vista_theme_engine.compose.VistaThemeProvider.<anonymous> (VistaThemeProvider.kt:59)");
            }
            function2.invoke(composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(c cVar, Function2 function2, int i, Composer composer, int i2) {
        k(cVar, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final g2<ComponentThemes> o() {
        return a;
    }

    public static final g2<NotificationIndicatorTheme> p() {
        return d;
    }

    public static final g2<SurfaceTheme> q() {
        return b;
    }

    public static final g2<TabTheme> r() {
        return c;
    }
}
