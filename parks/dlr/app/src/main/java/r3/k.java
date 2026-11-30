package r3;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.j1;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.t1;
import j2.Stroke;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R(\u0010\u0010\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b+\u0010,\u0012\u0004\b0\u0010\n\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0012R\u0018\u00103\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R*\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001c\u00104\u0012\u0004\b9\u0010\n\u001a\u0004\b5\u00106\"\u0004\b7\u00108R2\u0010C\u001a\u0012\u0012\f\u0012\n\u0018\u00010;j\u0004\u0018\u0001`<\u0018\u00010:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR*\u0010J\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010D\u0012\u0004\bI\u0010\n\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010KR\u0014\u0010M\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010LR$\u0010Q\u001a\u00020'2\u0006\u0010N\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010O\"\u0004\b1\u0010P¨\u0006R"}, d2 = {"Lr3/k;", "Landroid/text/TextPaint;", "", "flags", "", "density", "<init>", "(IF)V", "", "b", "()V", "Lu3/k;", "textDecoration", "k", "(Lu3/k;)V", "Landroidx/compose/ui/graphics/v1;", "shadow", "j", "(Landroidx/compose/ui/graphics/v1;)V", "Landroidx/compose/ui/graphics/i0;", "color", "h", "(J)V", "Landroidx/compose/ui/graphics/a0;", "brush", "Lh2/k;", "size", "alpha", "f", "(Landroidx/compose/ui/graphics/a0;JF)V", "Lj2/g;", "drawStyle", "i", "(Lj2/g;)V", "Landroidx/compose/ui/graphics/i1;", "a", "Landroidx/compose/ui/graphics/i1;", "backingComposePaint", "Lu3/k;", "Landroidx/compose/ui/graphics/x;", "c", "I", "backingBlendMode", "d", "Landroidx/compose/ui/graphics/v1;", "getShadow$ui_text", "()Landroidx/compose/ui/graphics/v1;", "setShadow$ui_text", "getShadow$ui_text$annotations", "e", "Landroidx/compose/ui/graphics/i0;", "lastColor", "Landroidx/compose/ui/graphics/a0;", "getBrush$ui_text", "()Landroidx/compose/ui/graphics/a0;", "setBrush$ui_text", "(Landroidx/compose/ui/graphics/a0;)V", "getBrush$ui_text$annotations", "Ln1/v4;", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "g", "Ln1/v4;", "getShaderState$ui_text", "()Ln1/v4;", "setShaderState$ui_text", "(Ln1/v4;)V", "shaderState", "Lh2/k;", "getBrushSize-VsRJwc0$ui_text", "()Lh2/k;", "setBrushSize-iaC8Vc4$ui_text", "(Lh2/k;)V", "getBrushSize-VsRJwc0$ui_text$annotations", "brushSize", "Lj2/g;", "()Landroidx/compose/ui/graphics/i1;", "composePaint", "value", "()I", "(I)V", "blendMode", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidTextPaint.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextPaint.android.kt\nandroidx/compose/ui/text/platform/AndroidTextPaint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,203:1\n1#2:204\n65#3:205\n69#3:208\n60#4:206\n70#4:209\n22#5:207\n22#5:210\n635#6:211\n136#7:212\n*S KotlinDebug\n*F\n+ 1 AndroidTextPaint.android.kt\nandroidx/compose/ui/text/platform/AndroidTextPaint\n*L\n101#1:205\n102#1:208\n101#1:206\n102#1:209\n101#1:207\n102#1:210\n110#1:211\n137#1:212\n*E\n"})
public final class k extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i1 backingComposePaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private u3.k textDecoration;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int backingBlendMode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Shadow shadow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i0 lastColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a0 brush;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v4<? extends Shader> shaderState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h2.k brushSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j2.g drawStyle;

    public k(int i6, float f6) {
        super(i6);
        ((TextPaint) this).density = f6;
        this.textDecoration = u3.k.INSTANCE.c();
        this.backingBlendMode = j2.f.INSTANCE.a();
        this.shadow = Shadow.INSTANCE.a();
    }

    private final void b() {
        this.shaderState = null;
        this.brush = null;
        this.brushSize = null;
        setShader(null);
    }

    private final i1 d() {
        i1 i1Var = this.backingComposePaint;
        if (i1Var != null) {
            return i1Var;
        }
        i1 i1VarB = androidx.compose.ui.graphics.m.b(this);
        this.backingComposePaint = i1VarB;
        return i1VarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader g(a0 a0Var, long j6) {
        return ((t1) a0Var).b(j6);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getBackingBlendMode() {
        return this.backingBlendMode;
    }

    public final void e(int i6) {
        if (androidx.compose.ui.graphics.x.G(i6, this.backingBlendMode)) {
            return;
        }
        d().d(i6);
        this.backingBlendMode = i6;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    public final void f(@Nullable final a0 brush, final long size, float alpha) {
        if (brush == null) {
            b();
            return;
        }
        if (brush instanceof SolidColor) {
            h(u3.m.c(((SolidColor) brush).getValue(), alpha));
            return;
        }
        if (!(brush instanceof t1)) {
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(this.brush, brush)) {
            h2.k kVar = this.brushSize;
            if (!(kVar == null ? false : h2.k.h(kVar.getPackedValue(), size))) {
                if (size != 9205357640488583168L) {
                    this.brush = brush;
                    this.brushSize = h2.k.c(size);
                    this.shaderState = j4.d(new Function0() { // from class: r3.j
                        public final Object invoke() {
                            return k.g(brush, size);
                        }
                    });
                }
            }
        } else {
            if (size != 9205357640488583168L) {
                this.brush = brush;
                this.brushSize = h2.k.c(size);
                this.shaderState = j4.d(new Function0() { // from class: r3.j
                    public final Object invoke() {
                        return k.g(brush, size);
                    }
                });
            }
        }
        i1 i1VarD = d();
        v4<? extends Shader> v4Var = this.shaderState;
        i1VarD.w(v4Var != null ? v4Var.getValue() : null);
        this.lastColor = null;
        l.a(this, alpha);
    }

    public final void h(long color) {
        i0 i0Var = this.lastColor;
        if (i0Var == null ? false : i0.s(i0Var.getValue(), color)) {
            return;
        }
        if (color != 16) {
            this.lastColor = i0.m(color);
            setColor(k0.j(color));
            b();
        }
    }

    public final void i(@Nullable j2.g drawStyle) {
        if (drawStyle == null || Intrinsics.areEqual(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        if (Intrinsics.areEqual(drawStyle, j2.j.f16865a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        d().r(j1.INSTANCE.b());
        Stroke stroke = (Stroke) drawStyle;
        d().s(stroke.getWidth());
        d().q(stroke.getMiter());
        d().k(stroke.getJoin());
        d().h(stroke.getCap());
        d().u(stroke.getPathEffect());
    }

    public final void j(@Nullable Shadow shadow) {
        if (shadow == null || Intrinsics.areEqual(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (Intrinsics.areEqual(shadow, Shadow.INSTANCE.a())) {
            clearShadowLayer();
        } else {
            setShadowLayer(s3.e.b(this.shadow.getBlurRadius()), Float.intBitsToFloat((int) (this.shadow.getOffset() >> 32)), Float.intBitsToFloat((int) (this.shadow.getOffset() & 4294967295L)), k0.j(this.shadow.getColor()));
        }
    }

    public final void k(@Nullable u3.k textDecoration) {
        if (textDecoration == null || Intrinsics.areEqual(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        u3.k.Companion companion = u3.k.INSTANCE;
        setUnderlineText(textDecoration.d(companion.d()));
        setStrikeThruText(this.textDecoration.d(companion.b()));
    }
}
