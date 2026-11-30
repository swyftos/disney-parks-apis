package p005g1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import j1.c0;
import j1.h;
import j1.i;
import j1.n;
import j1.r;
import j1.t0;
import j1.u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J7\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006J7\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\rJA\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010(\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010*\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0017\u0010/\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b'\u0010.R\u0017\u00102\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010.R\u0014\u00104\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\"R\u0017\u00107\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b6\u0010.R\u0014\u00109\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\"R\u0017\u0010<\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b;\u0010.R\u0017\u0010?\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b=\u0010\"\u001a\u0004\b=\u0010>R\u0017\u0010A\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\b:\u0010>R\u0017\u0010D\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bB\u0010\"\u001a\u0004\bC\u0010>R\u0017\u0010E\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b6\u0010\"\u001a\u0004\b8\u0010>R\u0011\u0010H\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\bB\u0010GR\u0011\u0010I\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\b5\u0010GR\u0011\u0010J\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\b@\u0010GR\u0011\u0010L\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\bK\u0010GR\u0018\u0010O\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010NR\u0018\u0010P\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010NR\u0018\u0010Q\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u0010NR\u0018\u0010R\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010N¨\u0006S"}, d2 = {"Lg1/s0;", "", "<init>", "()V", "Lg1/r0;", "a", "(Landroidx/compose/runtime/Composer;I)Lg1/r0;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "b", "(JJJJLandroidx/compose/runtime/Composer;II)Lg1/r0;", "d", "t", "u", "v", "w", "Lu3/h;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "Lg1/t0;", "c", "(FFFFFLandroidx/compose/runtime/Composer;II)Lg1/t0;", "e", "", "enabled", "Landroidx/compose/foundation/t;", "s", "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/t;", "F", "ButtonLeadingSpace", "ButtonTrailingSpace", "ButtonWithIconStartpadding", "SmallStartPadding", "f", "SmallEndPadding", "g", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/r2;", "h", "Landroidx/compose/foundation/layout/r2;", "()Landroidx/compose/foundation/layout/r2;", "ContentPadding", "i", "getButtonWithIconContentPadding", "ButtonWithIconContentPadding", "j", "TextButtonHorizontalPadding", "k", "q", "TextButtonContentPadding", "l", "TextButtonWithIconHorizontalEndPadding", "m", "getTextButtonWithIconContentPadding", "TextButtonWithIconContentPadding", "n", "()F", "MinWidth", "o", "MinHeight", "p", "getIconSize-D9Ej5fM", "IconSize", "IconSpacing", "Landroidx/compose/ui/graphics/x1;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "shape", "elevatedShape", "outlinedShape", "r", "textShape", "Lg1/a2;", "(Lg1/a2;)Lg1/r0;", "defaultButtonColors", "defaultElevatedButtonColors", "defaultOutlinedButtonColors", "defaultTextButtonColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1117:1\n1#2:1118\n113#3:1119\n113#3:1120\n113#3:1121\n113#3:1122\n113#3:1123\n113#3:1124\n113#3:1125\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonDefaults\n*L\n867#1:1119\n466#1:1120\n469#1:1121\n497#1:1122\n512#1:1123\n527#1:1124\n537#1:1125\n*E\n"})
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f14739a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonLeadingSpace;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonTrailingSpace;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonWithIconStartpadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float SmallStartPadding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float SmallEndPadding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonVerticalPadding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final r2 ContentPadding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final r2 ButtonWithIconContentPadding;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonHorizontalPadding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final r2 TextButtonContentPadding;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonWithIconHorizontalEndPadding;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final r2 TextButtonWithIconContentPadding;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float IconSpacing;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f14756r = 0;

    static {
        h hVar = h.f17762a;
        float fA = hVar.a();
        ButtonLeadingSpace = fA;
        float fB = hVar.b();
        ButtonTrailingSpace = fB;
        float f6 = 16;
        float fH = u3.h.h(f6);
        ButtonWithIconStartpadding = fH;
        i iVar = i.f17814a;
        SmallStartPadding = iVar.d();
        SmallEndPadding = iVar.f();
        float fH2 = u3.h.h(8);
        ButtonVerticalPadding = fH2;
        r2 r2VarH = o2.h(fA, fH2, fB, fH2);
        ContentPadding = r2VarH;
        ButtonWithIconContentPadding = o2.h(fH, fH2, fB, fH2);
        float fH3 = u3.h.h(12);
        TextButtonHorizontalPadding = fH3;
        TextButtonContentPadding = o2.h(fH3, r2VarH.getTop(), fH3, r2VarH.getBottom());
        float fH4 = u3.h.h(f6);
        TextButtonWithIconHorizontalEndPadding = fH4;
        TextButtonWithIconContentPadding = o2.h(fH3, r2VarH.getTop(), fH4, r2VarH.getBottom());
        MinWidth = u3.h.h(58);
        MinHeight = iVar.a();
        IconSize = u3.h.h(18);
        IconSpacing = iVar.c();
    }

    private s0() {
    }

    public final r0 a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1449248637, i6, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:572)");
        }
        r0 r0VarG = g(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return r0VarG;
    }

    public final r0 b(long j6, long j7, long j8, long j9, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            j6 = i0.INSTANCE.i();
        }
        if ((i7 & 2) != 0) {
            j7 = i0.INSTANCE.i();
        }
        if ((i7 & 4) != 0) {
            j8 = i0.INSTANCE.i();
        }
        if ((i7 & 8) != 0) {
            j9 = i0.INSTANCE.i();
        }
        if (d.P()) {
            d.Y(-339300779, i6, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:590)");
        }
        long j10 = j7;
        long j11 = j6;
        r0 r0VarC = g(u7.f14993a.a(composer, 6)).c(j11, j10, j8, j9);
        if (d.P()) {
            d.X();
        }
        return r0VarC;
    }

    public final t0 c(float f6, float f7, float f8, float f9, float f10, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = u.f18153a.b();
        }
        if ((i7 & 2) != 0) {
            f7 = u.f18153a.k();
        }
        if ((i7 & 4) != 0) {
            f8 = u.f18153a.h();
        }
        if ((i7 & 8) != 0) {
            f9 = u.f18153a.i();
        }
        float f11 = f9;
        if ((i7 & 16) != 0) {
            f10 = u.f18153a.d();
        }
        if (d.P()) {
            d.Y(1827791191, i6, -1, "androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:811)");
        }
        float f12 = f10;
        float f13 = f8;
        t0 t0Var = new t0(f6, f7, f13, f11, f12, null);
        if (d.P()) {
            d.X();
        }
        return t0Var;
    }

    public final r0 d(Composer composer, int i6) {
        if (d.P()) {
            d.Y(2025043443, i6, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:617)");
        }
        r0 r0VarH = h(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return r0VarH;
    }

    public final t0 e(float f6, float f7, float f8, float f9, float f10, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = r.f18063a.b();
        }
        if ((i7 & 2) != 0) {
            f7 = r.f18063a.k();
        }
        if ((i7 & 4) != 0) {
            f8 = r.f18063a.h();
        }
        if ((i7 & 8) != 0) {
            f9 = r.f18063a.i();
        }
        float f11 = f9;
        if ((i7 & 16) != 0) {
            f10 = r.f18063a.d();
        }
        if (d.P()) {
            d.Y(1065482445, i6, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonElevation (Button.kt:838)");
        }
        float f12 = f10;
        float f13 = f8;
        t0 t0Var = new t0(f6, f7, f13, f11, f12, null);
        if (d.P()) {
            d.X();
        }
        return t0Var;
    }

    public final r2 f() {
        return ContentPadding;
    }

    public final r0 g(ColorScheme colorScheme) {
        r0 defaultButtonColorsCached = colorScheme.getDefaultButtonColorsCached();
        if (defaultButtonColorsCached != null) {
            return defaultButtonColorsCached;
        }
        u uVar = u.f18153a;
        r0 r0Var = new r0(d2.l(colorScheme, uVar.a()), d2.l(colorScheme, uVar.j()), i0.p(d2.l(colorScheme, uVar.c()), uVar.e(), 0.0f, 0.0f, 0.0f, 14, null), i0.p(d2.l(colorScheme, uVar.f()), uVar.g(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.l0(r0Var);
        return r0Var;
    }

    public final r0 h(ColorScheme colorScheme) {
        r0 defaultElevatedButtonColorsCached = colorScheme.getDefaultElevatedButtonColorsCached();
        if (defaultElevatedButtonColorsCached != null) {
            return defaultElevatedButtonColorsCached;
        }
        r rVar = r.f18063a;
        r0 r0Var = new r0(d2.l(colorScheme, rVar.a()), d2.l(colorScheme, rVar.j()), i0.p(d2.l(colorScheme, rVar.c()), rVar.e(), 0.0f, 0.0f, 0.0f, 14, null), i0.p(d2.l(colorScheme, rVar.f()), rVar.g(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.p0(r0Var);
        return r0Var;
    }

    public final r0 i(ColorScheme colorScheme) {
        r0 defaultOutlinedButtonColorsCached = colorScheme.getDefaultOutlinedButtonColorsCached();
        if (defaultOutlinedButtonColorsCached != null) {
            return defaultOutlinedButtonColorsCached;
        }
        i0.Companion companion = i0.INSTANCE;
        long jH = companion.h();
        c0 c0Var = c0.f17597a;
        r0 r0Var = new r0(jH, d2.l(colorScheme, c0Var.d()), companion.h(), i0.p(d2.l(colorScheme, c0Var.b()), c0Var.c(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.t0(r0Var);
        return r0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final r0 j(ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        r0 defaultTextButtonColorsCached = colorScheme.getDefaultTextButtonColorsCached();
        if (defaultTextButtonColorsCached != null) {
            return defaultTextButtonColorsCached;
        }
        i0.Companion companion = i0.INSTANCE;
        long jH = companion.h();
        long jL = d2.l(colorScheme, n.Primary);
        long jH2 = companion.h();
        t0 t0Var = t0.f18138a;
        r0 r0Var = new r0(jH, jL, jH2, i0.p(d2.l(colorScheme, t0Var.a()), t0Var.b(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.w0(r0Var);
        return r0Var;
    }

    @JvmName(name = "getElevatedShape")
    public final x1 k(Composer composer, int i6) {
        if (d.P()) {
            d.Y(2143958791, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-elevatedShape> (Button.kt:554)");
        }
        x1 x1VarI = bc.i(i.f17814a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final float l() {
        return IconSpacing;
    }

    public final float m() {
        return MinHeight;
    }

    public final float n() {
        return MinWidth;
    }

    @JvmName(name = "getOutlinedShape")
    public final x1 o(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-2045213065, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-outlinedShape> (Button.kt:562)");
        }
        x1 x1VarI = bc.i(i.f17814a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    @JvmName(name = "getShape")
    public final x1 p(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1234923021, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:550)");
        }
        x1 x1VarI = bc.i(i.f17814a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final r2 q() {
        return TextButtonContentPadding;
    }

    @JvmName(name = "getTextShape")
    public final x1 r(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-349121587, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-textShape> (Button.kt:566)");
        }
        x1 x1VarI = bc.i(i.f17814a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final BorderStroke s(boolean z6, Composer composer, int i6, int i7) {
        long jP;
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        if (d.P()) {
            d.Y(-626854767, i6, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonBorder (Button.kt:898)");
        }
        float fE = i.f17814a.e();
        if (z6) {
            composer.v(-112346942);
            jP = d2.n(c0.f17597a.e(), composer, 6);
            composer.t();
        } else {
            composer.v(-112259336);
            c0 c0Var = c0.f17597a;
            jP = i0.p(d2.n(c0Var.e(), composer, 6), c0Var.a(), 0.0f, 0.0f, 0.0f, 14, null);
            composer.t();
        }
        BorderStroke borderStrokeA = androidx.compose.foundation.u.a(fE, jP);
        if (d.P()) {
            d.X();
        }
        return borderStrokeA;
    }

    public final r0 t(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1344886725, i6, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:709)");
        }
        r0 r0VarI = i(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return r0VarI;
    }

    public final r0 u(long j6, long j7, long j8, long j9, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            j6 = i0.INSTANCE.i();
        }
        if ((i7 & 2) != 0) {
            j7 = i0.INSTANCE.i();
        }
        if ((i7 & 4) != 0) {
            j8 = i0.INSTANCE.i();
        }
        if ((i7 & 8) != 0) {
            j9 = i0.INSTANCE.i();
        }
        if (d.P()) {
            d.Y(-1778526249, i6, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:727)");
        }
        long j10 = j7;
        long j11 = j6;
        r0 r0VarC = i(u7.f14993a.a(composer, 6)).c(j11, j10, j8, j9);
        if (d.P()) {
            d.X();
        }
        return r0VarC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final r0 v(Composer composer, int i6) throws NoWhenBranchMatchedException {
        if (d.P()) {
            d.Y(1880341584, i6, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:752)");
        }
        r0 r0VarJ = j(u7.f14993a.a(composer, 6));
        if (d.P()) {
            d.X();
        }
        return r0VarJ;
    }

    public final r0 w(long j6, long j7, long j8, long j9, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            j6 = i0.INSTANCE.i();
        }
        if ((i7 & 2) != 0) {
            j7 = i0.INSTANCE.i();
        }
        if ((i7 & 4) != 0) {
            j8 = i0.INSTANCE.i();
        }
        if ((i7 & 8) != 0) {
            j9 = i0.INSTANCE.i();
        }
        if (d.P()) {
            d.Y(-1402274782, i6, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:770)");
        }
        long j10 = j7;
        long j11 = j6;
        r0 r0VarC = j(u7.f14993a.a(composer, 6)).c(j11, j10, j8, j9);
        if (d.P()) {
            d.X();
        }
        return r0VarC;
    }
}
