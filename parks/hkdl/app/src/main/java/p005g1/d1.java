package p005g1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import j1.d0;
import j1.s;
import j1.v;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJK\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\rJK\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u0012J\u0019\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 R\u0011\u0010$\u001a\u00020!8G¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010&\u001a\u00020!8G¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0011\u0010(\u001a\u00020!8G¢\u0006\u0006\u001a\u0004\b'\u0010#R\u0018\u0010,\u001a\u00020\u0010*\u00020)8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0018\u0010.\u001a\u00020\u0010*\u00020)8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0018\u00100\u001a\u00020\u0010*\u00020)8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+¨\u00061"}, d2 = {"Lg1/d1;", "", "<init>", "()V", "Lu3/h;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Lg1/e1;", "c", "(FFFFFFLandroidx/compose/runtime/Composer;II)Lg1/e1;", "e", "n", "Lg1/c1;", "a", "(Landroidx/compose/runtime/Composer;I)Lg1/c1;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "b", "(JJJJLandroidx/compose/runtime/Composer;II)Lg1/c1;", "d", "m", "", "enabled", "Landroidx/compose/foundation/t;", "l", "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/t;", "Landroidx/compose/ui/graphics/x1;", "k", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "shape", "i", "elevatedShape", "j", "outlinedShape", "Lg1/a2;", "f", "(Lg1/a2;)Lg1/c1;", "defaultCardColors", "g", "defaultElevatedCardColors", "h", "defaultOutlinedCardColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1#2:848\n1282#3,6:849\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardDefaults\n*L\n623#1:849,6\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d1 f12938a = new d1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f12939b = 0;

    private d1() {
    }

    public final c1 a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1876034303, i6, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:472)");
        }
        c1 c1VarF = f(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return c1VarF;
    }

    public final c1 b(long j6, long j7, long j8, long j9, Composer composer, int i6, int i7) {
        long j10;
        long jP;
        long jI = (i7 & 1) != 0 ? i0.INSTANCE.i() : j6;
        long jG = (i7 & 2) != 0 ? d2.g(jI, composer, i6 & 14) : j7;
        long jI2 = (i7 & 4) != 0 ? i0.INSTANCE.i() : j8;
        if ((i7 & 8) != 0) {
            long j11 = jG;
            jP = i0.p(j11, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j10 = j11;
        } else {
            j10 = jG;
            jP = j9;
        }
        if (d.P()) {
            d.Y(-1589582123, i6, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:490)");
        }
        c1 c1VarC = f(u7.f14993a.a(composer, 6)).c(jI, j10, jI2, jP);
        if (d.P()) {
            d.X();
        }
        return c1VarC;
    }

    public final e1 c(float f6, float f7, float f8, float f9, float f10, float f11, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = v.f18205a.b();
        }
        if ((i7 & 2) != 0) {
            f7 = v.f18205a.j();
        }
        if ((i7 & 4) != 0) {
            f8 = v.f18205a.h();
        }
        if ((i7 & 8) != 0) {
            f9 = v.f18205a.i();
        }
        if ((i7 & 16) != 0) {
            f10 = v.f18205a.g();
        }
        float f12 = f10;
        if ((i7 & 32) != 0) {
            f11 = v.f18205a.e();
        }
        if (d.P()) {
            d.Y(-574898487, i6, -1, "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:400)");
        }
        float f13 = f11;
        float f14 = f8;
        float f15 = f6;
        e1 e1Var = new e1(f15, f7, f14, f9, f12, f13, null);
        if (d.P()) {
            d.X();
        }
        return e1Var;
    }

    public final c1 d(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1610137975, i6, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:518)");
        }
        c1 c1VarG = g(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return c1VarG;
    }

    public final e1 e(float f6, float f7, float f8, float f9, float f10, float f11, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = s.f18104a.b();
        }
        if ((i7 & 2) != 0) {
            f7 = s.f18104a.j();
        }
        if ((i7 & 4) != 0) {
            f8 = s.f18104a.h();
        }
        if ((i7 & 8) != 0) {
            f9 = s.f18104a.i();
        }
        if ((i7 & 16) != 0) {
            f10 = s.f18104a.g();
        }
        float f12 = f10;
        if ((i7 & 32) != 0) {
            f11 = s.f18104a.e();
        }
        if (d.P()) {
            d.Y(1154241939, i6, -1, "androidx.compose.material3.CardDefaults.elevatedCardElevation (Card.kt:430)");
        }
        float f13 = f11;
        float f14 = f8;
        float f15 = f6;
        e1 e1Var = new e1(f15, f7, f14, f9, f12, f13, null);
        if (d.P()) {
            d.X();
        }
        return e1Var;
    }

    public final c1 f(ColorScheme colorScheme) {
        c1 defaultCardColorsCached = colorScheme.getDefaultCardColorsCached();
        if (defaultCardColorsCached != null) {
            return defaultCardColorsCached;
        }
        v vVar = v.f18205a;
        c1 c1Var = new c1(d2.l(colorScheme, vVar.a()), d2.f(colorScheme, d2.l(colorScheme, vVar.a())), k0.h(i0.p(d2.l(colorScheme, vVar.d()), vVar.f(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, vVar.a())), i0.p(d2.f(colorScheme, d2.l(colorScheme, vVar.a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m0(c1Var);
        return c1Var;
    }

    public final c1 g(ColorScheme colorScheme) {
        c1 defaultElevatedCardColorsCached = colorScheme.getDefaultElevatedCardColorsCached();
        if (defaultElevatedCardColorsCached != null) {
            return defaultElevatedCardColorsCached;
        }
        s sVar = s.f18104a;
        c1 c1Var = new c1(d2.l(colorScheme, sVar.a()), d2.f(colorScheme, d2.l(colorScheme, sVar.a())), k0.h(i0.p(d2.l(colorScheme, sVar.d()), sVar.f(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, sVar.d())), i0.p(d2.f(colorScheme, d2.l(colorScheme, sVar.a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.q0(c1Var);
        return c1Var;
    }

    public final c1 h(ColorScheme colorScheme) {
        c1 defaultOutlinedCardColorsCached = colorScheme.getDefaultOutlinedCardColorsCached();
        if (defaultOutlinedCardColorsCached != null) {
            return defaultOutlinedCardColorsCached;
        }
        d0 d0Var = d0.f17626a;
        c1 c1Var = new c1(d2.l(colorScheme, d0Var.a()), d2.f(colorScheme, d2.l(colorScheme, d0Var.a())), d2.l(colorScheme, d0Var.a()), i0.p(d2.f(colorScheme, d2.l(colorScheme, d0Var.a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.u0(c1Var);
        return c1Var;
    }

    @JvmName(name = "getElevatedShape")
    public final x1 i(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-133496185, i6, -1, "androidx.compose.material3.CardDefaults.<get-elevatedShape> (Card.kt:374)");
        }
        x1 x1VarI = bc.i(s.f18104a.c(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    @JvmName(name = "getOutlinedShape")
    public final x1 j(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1095404023, i6, -1, "androidx.compose.material3.CardDefaults.<get-outlinedShape> (Card.kt:378)");
        }
        x1 x1VarI = bc.i(d0.f17626a.c(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    @JvmName(name = "getShape")
    public final x1 k(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1266660211, i6, -1, "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:370)");
        }
        x1 x1VarI = bc.i(v.f18205a.c(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final BorderStroke l(boolean z6, Composer composer, int i6, int i7) {
        long jH;
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        if (d.P()) {
            d.Y(-392936593, i6, -1, "androidx.compose.material3.CardDefaults.outlinedCardBorder (Card.kt:613)");
        }
        if (z6) {
            composer.v(2106932974);
            jH = d2.n(d0.f17626a.g(), composer, 6);
            composer.t();
        } else {
            composer.v(2107012365);
            jH = k0.h(i0.p(d2.n(d0.f17626a.e(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), d2.n(s.f18104a.a(), composer, 6));
            composer.t();
        }
        boolean zA = composer.A(jH);
        Object objO = composer.O();
        if (zA || objO == Composer.INSTANCE.a()) {
            objO = u.a(d0.f17626a.h(), jH);
            composer.I(objO);
        }
        BorderStroke borderStroke = (BorderStroke) objO;
        if (d.P()) {
            d.X();
        }
        return borderStroke;
    }

    public final c1 m(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1204388929, i6, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:567)");
        }
        c1 c1VarH = h(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return c1VarH;
    }

    public final e1 n(float f6, float f7, float f8, float f9, float f10, float f11, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = d0.f17626a.b();
        }
        if ((i7 & 2) != 0) {
            f7 = f6;
        }
        if ((i7 & 4) != 0) {
            f8 = f6;
        }
        if ((i7 & 8) != 0) {
            f9 = f6;
        }
        if ((i7 & 16) != 0) {
            f10 = d0.f17626a.f();
        }
        float f12 = f10;
        if ((i7 & 32) != 0) {
            f11 = d0.f17626a.d();
        }
        if (d.P()) {
            d.Y(-97678773, i6, -1, "androidx.compose.material3.CardDefaults.outlinedCardElevation (Card.kt:459)");
        }
        float f13 = f11;
        float f14 = f8;
        float f15 = f6;
        e1 e1Var = new e1(f15, f7, f14, f9, f12, f13, null);
        if (d.P()) {
            d.X();
        }
        return e1Var;
    }
}
