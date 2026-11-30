package p005g1;

import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v3;
import androidx.compose.foundation.layout.z3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.i0;
import h1.c2;
import j1.a;
import j1.b;
import j1.c;
import j1.d;
import j1.e;
import j1.f;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u001b\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u001a\u0010\u0013R\u0017\u0010\u001e\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010!\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0013R\u0017\u0010$\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0013R\u0017\u0010'\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0013R\u0017\u0010*\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u0013R\u0018\u0010.\u001a\u00020\u0004*\u00020+8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020/8G¢\u0006\u0006\u001a\u0004\b\u0015\u00100¨\u00062"}, d2 = {"Lg1/rh;", "", "<init>", "()V", "Lg1/qh;", "d", "(Landroidx/compose/runtime/Composer;I)Lg1/qh;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "subtitleContentColor", "e", "(JJJJJJLandroidx/compose/runtime/Composer;II)Lg1/qh;", "Lu3/h;", "b", "F", "()F", "TopAppBarExpandedHeight", "c", "getMediumAppBarCollapsedHeight-D9Ej5fM", "MediumAppBarCollapsedHeight", "getMediumAppBarExpandedHeight-D9Ej5fM", "MediumAppBarExpandedHeight", "getMediumFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM", "MediumFlexibleAppBarWithoutSubtitleExpandedHeight", "f", "getMediumFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM", "MediumFlexibleAppBarWithSubtitleExpandedHeight", "g", "getLargeAppBarCollapsedHeight-D9Ej5fM", "LargeAppBarCollapsedHeight", "h", "getLargeAppBarExpandedHeight-D9Ej5fM", "LargeAppBarExpandedHeight", "i", "getLargeFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM", "LargeFlexibleAppBarWithoutSubtitleExpandedHeight", "j", "getLargeFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM", "LargeFlexibleAppBarWithSubtitleExpandedHeight", "Lg1/a2;", "a", "(Lg1/a2;)Lg1/qh;", "defaultTopAppBarColors", "Landroidx/compose/foundation/layout/s3;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/s3;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,3517:1\n1#2:3518\n1282#3,6:3519\n1282#3,6:3525\n1282#3,6:3531\n1282#3,6:3537\n1282#3,6:3543\n1282#3,6:3549\n1282#3,6:3555\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarDefaults\n*L\n1694#1:3519,6\n1696#1:3525,6\n1720#1:3531,6\n1757#1:3537,6\n1763#1:3543,6\n1797#1:3549,6\n1802#1:3555,6\n*E\n"})
public final class rh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rh f14728a = new rh();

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
    public static final int f14738k = 0;

    static {
        e eVar = e.f17644a;
        TopAppBarExpandedHeight = eVar.a();
        MediumAppBarCollapsedHeight = eVar.a();
        MediumAppBarExpandedHeight = d.f17623a.a();
        c cVar = c.f17592a;
        MediumFlexibleAppBarWithoutSubtitleExpandedHeight = cVar.a();
        MediumFlexibleAppBarWithSubtitleExpandedHeight = cVar.b();
        LargeAppBarCollapsedHeight = eVar.a();
        LargeAppBarExpandedHeight = b.f17578a.a();
        a aVar = a.f17571a;
        LargeFlexibleAppBarWithoutSubtitleExpandedHeight = aVar.a();
        LargeFlexibleAppBarWithSubtitleExpandedHeight = aVar.b();
    }

    private rh() {
    }

    public final qh a(ColorScheme colorScheme) {
        qh defaultTopAppBarColorsCached = colorScheme.getDefaultTopAppBarColorsCached();
        if (defaultTopAppBarColorsCached != null) {
            return defaultTopAppBarColorsCached;
        }
        f fVar = f.f17681a;
        qh qhVar = new qh(d2.l(colorScheme, fVar.a()), d2.l(colorScheme, fVar.c()), d2.l(colorScheme, fVar.b()), d2.l(colorScheme, fVar.e()), d2.l(colorScheme, fVar.f()), d2.l(colorScheme, fVar.d()), null);
        colorScheme.z0(qhVar);
        return qhVar;
    }

    public final float b() {
        return TopAppBarExpandedHeight;
    }

    @JvmName(name = "getWindowInsets")
    public final s3 c(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2143182847, i6, -1, "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1526)");
        }
        s3 s3VarA = c2.a(s3.INSTANCE, composer, 6);
        z3.Companion companion = z3.INSTANCE;
        s3 s3VarJ = v3.j(s3VarA, z3.l(companion.f(), companion.g()));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return s3VarJ;
    }

    public final qh d(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1388520854, i6, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1444)");
        }
        qh qhVarA = a(u7.f14993a.a(composer, 6));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return qhVarA;
    }

    public final qh e(long j6, long j7, long j8, long j9, long j10, long j11, Composer composer, int i6, int i7) {
        long jI = (i7 & 1) != 0 ? i0.INSTANCE.i() : j6;
        long jI2 = (i7 & 2) != 0 ? i0.INSTANCE.i() : j7;
        long jI3 = (i7 & 4) != 0 ? i0.INSTANCE.i() : j8;
        long jI4 = (i7 & 8) != 0 ? i0.INSTANCE.i() : j9;
        long jI5 = (i7 & 16) != 0 ? i0.INSTANCE.i() : j10;
        long jI6 = (i7 & 32) != 0 ? i0.INSTANCE.i() : j11;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1325733438, i6, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1467)");
        }
        qh qhVarB = a(u7.f14993a.a(composer, 6)).b(jI, jI2, jI3, jI4, jI5, jI6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return qhVarB;
    }
}
