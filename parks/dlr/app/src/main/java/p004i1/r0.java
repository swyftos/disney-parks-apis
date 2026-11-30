package p004i1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.d0;
import m1.h;
import m1.i;
import m1.n;
import m1.r;
import m1.u;
import m1.v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J7\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006J7\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\rJA\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010(\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010*\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0017\u0010/\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b'\u0010.R\u0017\u00102\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010.R\u0014\u00104\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\"R\u0017\u00107\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b6\u0010.R\u0014\u00109\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\"R\u0017\u0010<\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b;\u0010.R\u0017\u0010?\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b=\u0010\"\u001a\u0004\b=\u0010>R\u0017\u0010A\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\b:\u0010>R\u0017\u0010D\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bB\u0010\"\u001a\u0004\bC\u0010>R\u0017\u0010E\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b6\u0010\"\u001a\u0004\b8\u0010>R\u0011\u0010H\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\bB\u0010GR\u0011\u0010I\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\b5\u0010GR\u0011\u0010J\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\b@\u0010GR\u0011\u0010L\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\bK\u0010GR\u0018\u0010O\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010NR\u0018\u0010P\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010NR\u0018\u0010Q\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u0010NR\u0018\u0010R\u001a\u00020\u0004*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010N¨\u0006S"}, d2 = {"Li1/r0;", "", "<init>", "()V", "Li1/q0;", "a", "(Ln1/m;I)Li1/q0;", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "b", "(JJJJLn1/m;II)Li1/q0;", "d", "t", "u", "v", "w", "Lx3/h;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "Li1/s0;", "c", "(FFFFFLn1/m;II)Li1/s0;", "e", "", "enabled", "Landroidx/compose/foundation/t;", "s", "(ZLn1/m;II)Landroidx/compose/foundation/t;", "F", "ButtonLeadingSpace", "ButtonTrailingSpace", "ButtonWithIconStartpadding", "SmallStartPadding", "f", "SmallEndPadding", "g", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/s2;", "h", "Landroidx/compose/foundation/layout/s2;", "()Landroidx/compose/foundation/layout/s2;", "ContentPadding", "i", "getButtonWithIconContentPadding", "ButtonWithIconContentPadding", "j", "TextButtonHorizontalPadding", "k", "q", "TextButtonContentPadding", "l", "TextButtonWithIconHorizontalEndPadding", "m", "getTextButtonWithIconContentPadding", "TextButtonWithIconContentPadding", "n", "()F", "MinWidth", "o", "MinHeight", "p", "getIconSize-D9Ej5fM", "IconSize", "IconSpacing", "Landroidx/compose/ui/graphics/x1;", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "shape", "elevatedShape", "outlinedShape", "r", "textShape", "Li1/e2;", "(Li1/e2;)Li1/q0;", "defaultButtonColors", "defaultElevatedButtonColors", "defaultOutlinedButtonColors", "defaultTextButtonColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1117:1\n1#2:1118\n113#3:1119\n113#3:1120\n113#3:1121\n113#3:1122\n113#3:1123\n113#3:1124\n113#3:1125\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonDefaults\n*L\n867#1:1119\n466#1:1120\n469#1:1121\n497#1:1122\n512#1:1123\n527#1:1124\n537#1:1125\n*E\n"})
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r0 f14685a = new r0();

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
    @NotNull
    private static final s2 ContentPadding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final s2 ButtonWithIconContentPadding;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonHorizontalPadding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final s2 TextButtonContentPadding;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonWithIconHorizontalEndPadding;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final s2 TextButtonWithIconContentPadding;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float IconSpacing;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f14702r = 0;

    static {
        h hVar = h.f18389a;
        float fA = hVar.a();
        ButtonLeadingSpace = fA;
        float fB = hVar.b();
        ButtonTrailingSpace = fB;
        float f6 = 16;
        float fH = x3.h.h(f6);
        ButtonWithIconStartpadding = fH;
        i iVar = i.f18420a;
        SmallStartPadding = iVar.d();
        SmallEndPadding = iVar.f();
        float fH2 = x3.h.h(8);
        ButtonVerticalPadding = fH2;
        s2 s2VarH = p2.h(fA, fH2, fB, fH2);
        ContentPadding = s2VarH;
        ButtonWithIconContentPadding = p2.h(fH, fH2, fB, fH2);
        float fH3 = x3.h.h(12);
        TextButtonHorizontalPadding = fH3;
        TextButtonContentPadding = p2.h(fH3, s2VarH.getTop(), fH3, s2VarH.getBottom());
        float fH4 = x3.h.h(f6);
        TextButtonWithIconHorizontalEndPadding = fH4;
        TextButtonWithIconContentPadding = p2.h(fH3, s2VarH.getTop(), fH4, s2VarH.getBottom());
        MinWidth = x3.h.h(58);
        MinHeight = iVar.a();
        IconSize = x3.h.h(18);
        IconSpacing = iVar.c();
    }

    private r0() {
    }

    @NotNull
    public final q0 a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1449248637, i6, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:572)");
        }
        q0 q0VarG = g(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return q0VarG;
    }

    @NotNull
    public final q0 b(long j6, long j7, long j8, long j9, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            j6 = i0.INSTANCE.j();
        }
        if ((i7 & 2) != 0) {
            j7 = i0.INSTANCE.j();
        }
        if ((i7 & 4) != 0) {
            j8 = i0.INSTANCE.j();
        }
        if ((i7 & 8) != 0) {
            j9 = i0.INSTANCE.j();
        }
        if (w.P()) {
            w.Y(-339300779, i6, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:590)");
        }
        long j10 = j7;
        long j11 = j6;
        q0 q0VarC = g(z7.f15925a.a(mVar, 6)).c(j11, j10, j8, j9);
        if (w.P()) {
            w.X();
        }
        return q0VarC;
    }

    @NotNull
    public final s0 c(float f6, float f7, float f8, float f9, float f10, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = u.f18770a.b();
        }
        if ((i7 & 2) != 0) {
            f7 = u.f18770a.k();
        }
        if ((i7 & 4) != 0) {
            f8 = u.f18770a.h();
        }
        if ((i7 & 8) != 0) {
            f9 = u.f18770a.i();
        }
        float f11 = f9;
        if ((i7 & 16) != 0) {
            f10 = u.f18770a.d();
        }
        if (w.P()) {
            w.Y(1827791191, i6, -1, "androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:811)");
        }
        float f12 = f10;
        float f13 = f8;
        s0 s0Var = new s0(f6, f7, f13, f11, f12, null);
        if (w.P()) {
            w.X();
        }
        return s0Var;
    }

    @NotNull
    public final q0 d(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(2025043443, i6, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:617)");
        }
        q0 q0VarH = h(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return q0VarH;
    }

    @NotNull
    public final s0 e(float f6, float f7, float f8, float f9, float f10, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = r.f18677a.b();
        }
        if ((i7 & 2) != 0) {
            f7 = r.f18677a.k();
        }
        if ((i7 & 4) != 0) {
            f8 = r.f18677a.h();
        }
        if ((i7 & 8) != 0) {
            f9 = r.f18677a.i();
        }
        float f11 = f9;
        if ((i7 & 16) != 0) {
            f10 = r.f18677a.d();
        }
        if (w.P()) {
            w.Y(1065482445, i6, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonElevation (Button.kt:838)");
        }
        float f12 = f10;
        float f13 = f8;
        s0 s0Var = new s0(f6, f7, f13, f11, f12, null);
        if (w.P()) {
            w.X();
        }
        return s0Var;
    }

    @NotNull
    public final s2 f() {
        return ContentPadding;
    }

    @NotNull
    public final q0 g(@NotNull ColorScheme colorScheme) {
        q0 defaultButtonColorsCached = colorScheme.getDefaultButtonColorsCached();
        if (defaultButtonColorsCached != null) {
            return defaultButtonColorsCached;
        }
        u uVar = u.f18770a;
        q0 q0Var = new q0(h2.l(colorScheme, uVar.a()), h2.l(colorScheme, uVar.j()), i0.q(h2.l(colorScheme, uVar.c()), uVar.e(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, uVar.f()), uVar.g(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.o0(q0Var);
        return q0Var;
    }

    @NotNull
    public final q0 h(@NotNull ColorScheme colorScheme) {
        q0 defaultElevatedButtonColorsCached = colorScheme.getDefaultElevatedButtonColorsCached();
        if (defaultElevatedButtonColorsCached != null) {
            return defaultElevatedButtonColorsCached;
        }
        r rVar = r.f18677a;
        q0 q0Var = new q0(h2.l(colorScheme, rVar.a()), h2.l(colorScheme, rVar.j()), i0.q(h2.l(colorScheme, rVar.c()), rVar.e(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, rVar.f()), rVar.g(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.s0(q0Var);
        return q0Var;
    }

    @NotNull
    public final q0 i(@NotNull ColorScheme colorScheme) {
        q0 defaultOutlinedButtonColorsCached = colorScheme.getDefaultOutlinedButtonColorsCached();
        if (defaultOutlinedButtonColorsCached != null) {
            return defaultOutlinedButtonColorsCached;
        }
        i0.Companion companion = i0.INSTANCE;
        long jI = companion.i();
        d0 d0Var = d0.f18224a;
        q0 q0Var = new q0(jI, h2.l(colorScheme, d0Var.d()), companion.i(), i0.q(h2.l(colorScheme, d0Var.b()), d0Var.c(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.x0(q0Var);
        return q0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final q0 j(@NotNull ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        q0 defaultTextButtonColorsCached = colorScheme.getDefaultTextButtonColorsCached();
        if (defaultTextButtonColorsCached != null) {
            return defaultTextButtonColorsCached;
        }
        i0.Companion companion = i0.INSTANCE;
        long jI = companion.i();
        long jL = h2.l(colorScheme, n.Primary);
        long jI2 = companion.i();
        v0 v0Var = v0.f18843a;
        q0 q0Var = new q0(jI, jL, jI2, i0.q(h2.l(colorScheme, v0Var.a()), v0Var.b(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.C0(q0Var);
        return q0Var;
    }

    @JvmName(name = "getElevatedShape")
    @NotNull
    public final x1 k(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(2143958791, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-elevatedShape> (Button.kt:554)");
        }
        x1 x1VarI = vc.i(i.f18420a.b(), mVar, 6);
        if (w.P()) {
            w.X();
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
    @NotNull
    public final x1 o(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-2045213065, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-outlinedShape> (Button.kt:562)");
        }
        x1 x1VarI = vc.i(i.f18420a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    @JvmName(name = "getShape")
    @NotNull
    public final x1 p(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1234923021, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:550)");
        }
        x1 x1VarI = vc.i(i.f18420a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    @NotNull
    public final s2 q() {
        return TextButtonContentPadding;
    }

    @JvmName(name = "getTextShape")
    @NotNull
    public final x1 r(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-349121587, i6, -1, "androidx.compose.material3.ButtonDefaults.<get-textShape> (Button.kt:566)");
        }
        x1 x1VarI = vc.i(i.f18420a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    @NotNull
    public final BorderStroke s(boolean z5, @Nullable m mVar, int i6, int i7) {
        long jQ;
        if ((i7 & 1) != 0) {
            z5 = true;
        }
        if (w.P()) {
            w.Y(-626854767, i6, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonBorder (Button.kt:898)");
        }
        float fE = i.f18420a.e();
        if (z5) {
            mVar.s(-112346942);
            jQ = h2.n(d0.f18224a.e(), mVar, 6);
            mVar.q();
        } else {
            mVar.s(-112259336);
            d0 d0Var = d0.f18224a;
            jQ = i0.q(h2.n(d0Var.e(), mVar, 6), d0Var.a(), 0.0f, 0.0f, 0.0f, 14, null);
            mVar.q();
        }
        BorderStroke borderStrokeA = androidx.compose.foundation.u.a(fE, jQ);
        if (w.P()) {
            w.X();
        }
        return borderStrokeA;
    }

    @NotNull
    public final q0 t(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1344886725, i6, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:709)");
        }
        q0 q0VarI = i(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return q0VarI;
    }

    @NotNull
    public final q0 u(long j6, long j7, long j8, long j9, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            j6 = i0.INSTANCE.j();
        }
        if ((i7 & 2) != 0) {
            j7 = i0.INSTANCE.j();
        }
        if ((i7 & 4) != 0) {
            j8 = i0.INSTANCE.j();
        }
        if ((i7 & 8) != 0) {
            j9 = i0.INSTANCE.j();
        }
        if (w.P()) {
            w.Y(-1778526249, i6, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:727)");
        }
        long j10 = j7;
        long j11 = j6;
        q0 q0VarC = i(z7.f15925a.a(mVar, 6)).c(j11, j10, j8, j9);
        if (w.P()) {
            w.X();
        }
        return q0VarC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final q0 v(@Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        if (w.P()) {
            w.Y(1880341584, i6, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:752)");
        }
        q0 q0VarJ = j(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return q0VarJ;
    }

    @NotNull
    public final q0 w(long j6, long j7, long j8, long j9, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            j6 = i0.INSTANCE.j();
        }
        if ((i7 & 2) != 0) {
            j7 = i0.INSTANCE.j();
        }
        if ((i7 & 4) != 0) {
            j8 = i0.INSTANCE.j();
        }
        if ((i7 & 8) != 0) {
            j9 = i0.INSTANCE.j();
        }
        if (w.P()) {
            w.Y(-1402274782, i6, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:770)");
        }
        long j10 = j7;
        long j11 = j6;
        q0 q0VarC = j(z7.f15925a.a(mVar, 6)).c(j11, j10, j8, j9);
        if (w.P()) {
            w.X();
        }
        return q0VarC;
    }
}
