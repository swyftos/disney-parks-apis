package p004i1;

import androidx.compose.foundation.layout.b4;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.ui.graphics.i0;
import j1.c2;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.a;
import m1.b;
import m1.c;
import m1.d;
import m1.e;
import m1.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u001b\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u001a\u0010\u0013R\u0017\u0010\u001e\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010!\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0013R\u0017\u0010$\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0013R\u0017\u0010'\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0013R\u0017\u0010*\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u0013R\u0018\u0010.\u001a\u00020\u0004*\u00020+8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020/8G¢\u0006\u0006\u001a\u0004\b\u0015\u00100¨\u00062"}, d2 = {"Li1/zi;", "", "<init>", "()V", "Li1/yi;", "d", "(Ln1/m;I)Li1/yi;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "subtitleContentColor", "e", "(JJJJJJLn1/m;II)Li1/yi;", "Lx3/h;", "b", "F", "()F", "TopAppBarExpandedHeight", "c", "getMediumAppBarCollapsedHeight-D9Ej5fM", "MediumAppBarCollapsedHeight", "getMediumAppBarExpandedHeight-D9Ej5fM", "MediumAppBarExpandedHeight", "getMediumFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM", "MediumFlexibleAppBarWithoutSubtitleExpandedHeight", "f", "getMediumFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM", "MediumFlexibleAppBarWithSubtitleExpandedHeight", "g", "getLargeAppBarCollapsedHeight-D9Ej5fM", "LargeAppBarCollapsedHeight", "h", "getLargeAppBarExpandedHeight-D9Ej5fM", "LargeAppBarExpandedHeight", "i", "getLargeFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM", "LargeFlexibleAppBarWithoutSubtitleExpandedHeight", "j", "getLargeFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM", "LargeFlexibleAppBarWithSubtitleExpandedHeight", "Li1/e2;", "a", "(Li1/e2;)Li1/yi;", "defaultTopAppBarColors", "Landroidx/compose/foundation/layout/u3;", "(Ln1/m;I)Landroidx/compose/foundation/layout/u3;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,3517:1\n1#2:3518\n1282#3,6:3519\n1282#3,6:3525\n1282#3,6:3531\n1282#3,6:3537\n1282#3,6:3543\n1282#3,6:3549\n1282#3,6:3555\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarDefaults\n*L\n1694#1:3519,6\n1696#1:3525,6\n1720#1:3531,6\n1757#1:3537,6\n1763#1:3543,6\n1797#1:3549,6\n1802#1:3555,6\n*E\n"})
public final class zi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final zi f15992a = new zi();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TopAppBarExpandedHeight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float MediumAppBarCollapsedHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float MediumAppBarExpandedHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float MediumFlexibleAppBarWithoutSubtitleExpandedHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float MediumFlexibleAppBarWithSubtitleExpandedHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LargeAppBarCollapsedHeight;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float LargeAppBarExpandedHeight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float LargeFlexibleAppBarWithoutSubtitleExpandedHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float LargeFlexibleAppBarWithSubtitleExpandedHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f16002k = 0;

    static {
        e eVar = e.f18250a;
        TopAppBarExpandedHeight = eVar.a();
        MediumAppBarCollapsedHeight = eVar.a();
        MediumAppBarExpandedHeight = d.f18221a.a();
        c cVar = c.f18203a;
        MediumFlexibleAppBarWithoutSubtitleExpandedHeight = cVar.a();
        MediumFlexibleAppBarWithSubtitleExpandedHeight = cVar.b();
        LargeAppBarCollapsedHeight = eVar.a();
        LargeAppBarExpandedHeight = b.f18174a.a();
        a aVar = a.f18160a;
        LargeFlexibleAppBarWithoutSubtitleExpandedHeight = aVar.a();
        LargeFlexibleAppBarWithSubtitleExpandedHeight = aVar.b();
    }

    private zi() {
    }

    @NotNull
    public final yi a(@NotNull ColorScheme colorScheme) {
        yi defaultTopAppBarColorsCached = colorScheme.getDefaultTopAppBarColorsCached();
        if (defaultTopAppBarColorsCached != null) {
            return defaultTopAppBarColorsCached;
        }
        f fVar = f.f18280a;
        yi yiVar = new yi(h2.l(colorScheme, fVar.a()), h2.l(colorScheme, fVar.c()), h2.l(colorScheme, fVar.b()), h2.l(colorScheme, fVar.e()), h2.l(colorScheme, fVar.f()), h2.l(colorScheme, fVar.d()), null);
        colorScheme.F0(yiVar);
        return yiVar;
    }

    public final float b() {
        return TopAppBarExpandedHeight;
    }

    @JvmName(name = "getWindowInsets")
    @NotNull
    public final u3 c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(2143182847, i6, -1, "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1526)");
        }
        u3 u3VarA = c2.a(u3.INSTANCE, mVar, 6);
        b4.Companion companion = b4.INSTANCE;
        u3 u3VarI = x3.i(u3VarA, b4.l(companion.f(), companion.g()));
        if (w.P()) {
            w.X();
        }
        return u3VarI;
    }

    @NotNull
    public final yi d(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1388520854, i6, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1444)");
        }
        yi yiVarA = a(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return yiVarA;
    }

    @NotNull
    public final yi e(long j6, long j7, long j8, long j9, long j10, long j11, @Nullable m mVar, int i6, int i7) {
        long j12 = (i7 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long j13 = (i7 & 2) != 0 ? i0.INSTANCE.j() : j7;
        long j14 = (i7 & 4) != 0 ? i0.INSTANCE.j() : j8;
        long j15 = (i7 & 8) != 0 ? i0.INSTANCE.j() : j9;
        long j16 = (i7 & 16) != 0 ? i0.INSTANCE.j() : j10;
        long j17 = (i7 & 32) != 0 ? i0.INSTANCE.j() : j11;
        if (w.P()) {
            w.Y(-1325733438, i6, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1467)");
        }
        yi yiVarB = a(z7.f15925a.a(mVar, 6)).b(j12, j13, j14, j15, j16, j17);
        if (w.P()) {
            w.X();
        }
        return yiVarB;
    }
}
