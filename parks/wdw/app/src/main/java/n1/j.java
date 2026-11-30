package n1;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import dl.c;
import gl.ComponentThemes;
import gl.NotificationIndicatorTheme;
import gl.SurfaceTheme;
import gl.TabTheme;
import gl.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\f\"\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\f¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002"}, d2 = {"Ldl/c;", "bridge", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.FlowControl.CONTENT_KEY, "k", "(Ldl/c;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Ln1/w2;", "Lgl/a;", "a", "Ln1/w2;", "o", "()Ln1/w2;", "LocalComponentThemes", "Lgl/g;", "b", "q", "LocalSurfaceTheme", "Lgl/h;", "c", "r", "LocalTabTheme", "Lgl/f;", "d", "p", "LocalNotificationIndicatorTheme", "themes", "vista-theme-engine_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaThemeProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaThemeProvider.kt\ncom/disney/vista_theme_engine/compose/VistaThemeProviderKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,63:1\n85#2:64\n*S KotlinDebug\n*F\n+ 1 VistaThemeProvider.kt\ncom/disney/vista_theme_engine/compose/VistaThemeProviderKt\n*L\n57#1:64\n*E\n"})
public final class j {

    @NotNull
    private static final w2<ComponentThemes> a = h0.j(new Function0() { // from class: el.d
        public final Object invoke() {
            return j.g();
        }
    });

    @NotNull
    private static final w2<SurfaceTheme> b = h0.j(new Function0() { // from class: el.e
        public final Object invoke() {
            return j.i();
        }
    });

    @NotNull
    private static final w2<TabTheme> c = h0.j(new Function0() { // from class: el.f
        public final Object invoke() {
            return j.j();
        }
    });

    @NotNull
    private static final w2<NotificationIndicatorTheme> d = h0.j(new Function0() { // from class: el.g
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

    public static final void k(@NotNull final c cVar, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(cVar, "bridge");
        Intrinsics.checkNotNullParameter(function2, UXProxyConstants.FlowControl.CONTENT_KEY);
        m mVarA = mVar.A(1092574098);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(1092574098, i2, -1, "com.disney.vista_theme_engine.compose.VistaThemeProvider (VistaThemeProvider.kt:55)");
            }
            ComponentThemes componentThemesL = l(j4.b(cVar.c(), (Object) null, (CoroutineContext) null, mVarA, 48, 2));
            if (componentThemesL == null) {
                componentThemesL = b.b(b.a, false, 1, null);
            }
            h0.c(a.d(componentThemesL), v.e(270860370, true, new Function2() { // from class: el.h
                public final Object invoke(Object obj, Object obj2) {
                    return j.m(function2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: el.i
                public final Object invoke(Object obj, Object obj2) {
                    return j.n(cVar, function2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ComponentThemes l(v4<ComponentThemes> v4Var) {
        return (ComponentThemes) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function2 function2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(270860370, i, -1, "com.disney.vista_theme_engine.compose.VistaThemeProvider.<anonymous> (VistaThemeProvider.kt:59)");
            }
            function2.invoke(mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(c cVar, Function2 function2, int i, m mVar, int i2) {
        k(cVar, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final w2<ComponentThemes> o() {
        return a;
    }

    @NotNull
    public static final w2<NotificationIndicatorTheme> p() {
        return d;
    }

    @NotNull
    public static final w2<SurfaceTheme> q() {
        return b;
    }

    @NotNull
    public static final w2<TabTheme> r() {
        return c;
    }
}
