package h2;

import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.r1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b`\u0018\u0000 02\u00020\u0001:\u00010J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\u0003\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\u0003\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\u0002\b\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"R\u001c\u0010(\u001a\u00020#8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010.\u001a\u00020)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u00104\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00108\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u001e\u0010>\u001a\u0004\u0018\u0001098&@&X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010A\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b?\u00101\"\u0004\b@\u00103R\u001c\u0010D\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u00101\"\u0004\bC\u00103R\u001c\u0010G\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u00101\"\u0004\bF\u00103R\u001c\u0010J\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u00101\"\u0004\bI\u00103R\u001c\u0010M\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u00101\"\u0004\bL\u00103R\u001c\u0010P\u001a\u00020N8&@&X¦\u000e¢\u0006\f\u001a\u0004\bO\u0010+\"\u0004\b\u0004\u0010-R\u001c\u0010S\u001a\u00020N8&@&X¦\u000e¢\u0006\f\u001a\u0004\bQ\u0010+\"\u0004\bR\u0010-R\u001c\u0010V\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u00101\"\u0004\bU\u00103R\u001c\u0010Y\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u00101\"\u0004\bX\u00103R\u001c\u0010\\\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u00101\"\u0004\b[\u00103R\u001c\u0010_\u001a\u00020/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b]\u00101\"\u0004\b^\u00103R\u001c\u0010e\u001a\u00020`8&@&X¦\u000e¢\u0006\f\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001e\u0010k\u001a\u0004\u0018\u00010f8&@&X¦\u000e¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001c\u0010l\u001a\u00020`8&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010b\"\u0004\bm\u0010dR\u0014\u0010o\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010bR\u0014\u0010q\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006rÀ\u0006\u0001"}, d2 = {"Lh2/d;", "", "", "x", "y", "Lu3/r;", "size", "", "M", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "(Landroid/graphics/Outline;J)V", "Landroidx/compose/ui/graphics/c0;", "canvas", "J", "(Landroidx/compose/ui/graphics/c0;)V", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "Lh2/c;", "layer", "Lkotlin/Function1;", "Lg2/f;", "Lkotlin/ExtensionFunctionType;", "block", "C", "(Lu3/d;Lu3/t;Lh2/c;Lkotlin/jvm/functions/Function1;)V", "K", "()V", "Landroid/graphics/Matrix;", "t", "()Landroid/graphics/Matrix;", "Lh2/b;", "L", "()I", "Q", "(I)V", "compositingStrategy", "Le2/e;", "getPivotOffset-F1C5BW0", "()J", "P", "(J)V", "pivotOffset", "", "a", "()F", "c", "(F)V", "alpha", "Landroidx/compose/ui/graphics/x;", "j", "d", "blendMode", "Landroidx/compose/ui/graphics/j0;", "e", "()Landroidx/compose/ui/graphics/j0;", "f", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "D", "z", "scaleX", "I", "E", "scaleY", "s", "H", "translationX", "r", "g", "translationY", "F", "n", "shadowElevation", "Landroidx/compose/ui/graphics/i0;", "N", "ambientShadowColor", "q", "B", "spotShadowColor", "G", "l", "rotationX", "v", "m", "rotationY", "w", "o", "rotationZ", "h", "k", "cameraDistance", "", "getClip", "()Z", "i", "(Z)V", "clip", "Landroidx/compose/ui/graphics/r1;", "b", "()Landroidx/compose/ui/graphics/r1;", "A", "(Landroidx/compose/ui/graphics/r1;)V", "renderEffect", "isInvalidated", "O", "u", "supportsSoftwareRendering", "p", "hasDisplayList", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f16524a;

    /* JADX INFO: renamed from: h2.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lh2/d$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lg2/f;", "", "Lkotlin/ExtensionFunctionType;", "b", "Lkotlin/jvm/functions/Function1;", "getDefaultDrawBlock", "()Lkotlin/jvm/functions/Function1;", "DefaultDrawBlock", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f16524a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final Function1<g2.f, Unit> DefaultDrawBlock = C0218a.f16526a;

        /* JADX INFO: renamed from: h2.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg2/f;", "", "a", "(Lg2/f;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0218a extends Lambda implements Function1<g2.f, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0218a f16526a = new C0218a();

            C0218a() {
                super(1);
            }

            public final void a(g2.f fVar) {
                g2.f.L1(fVar, i0.INSTANCE.h(), 0L, 0L, 0.0f, null, null, 0, 126, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((g2.f) obj);
                return Unit.INSTANCE;
            }
        }

        private Companion() {
        }
    }

    void A(r1 r1Var);

    void B(long j6);

    void C(u3.d density, t layoutDirection, c layer, Function1<? super g2.f, Unit> block);

    /* JADX INFO: renamed from: D */
    float getScaleX();

    void E(float f6);

    /* JADX INFO: renamed from: F */
    float getShadowElevation();

    /* JADX INFO: renamed from: G */
    float getRotationX();

    void H(float f6);

    /* JADX INFO: renamed from: I */
    float getScaleY();

    void J(c0 canvas);

    void K();

    /* JADX INFO: renamed from: L */
    int getCompositingStrategy();

    void M(int x6, int y6, long size);

    /* JADX INFO: renamed from: N */
    long getAmbientShadowColor();

    void O(boolean z6);

    void P(long j6);

    void Q(int i6);

    /* JADX INFO: renamed from: a */
    float getAlpha();

    r1 b();

    void c(float f6);

    void d(int i6);

    /* JADX INFO: renamed from: e */
    j0 getColorFilter();

    void f(j0 j0Var);

    void g(float f6);

    /* JADX INFO: renamed from: h */
    float getCameraDistance();

    void i(boolean z6);

    /* JADX INFO: renamed from: j */
    int getBlendMode();

    void k(float f6);

    void l(float f6);

    void m(float f6);

    void n(float f6);

    void o(float f6);

    default boolean p() {
        return true;
    }

    /* JADX INFO: renamed from: q */
    long getSpotShadowColor();

    /* JADX INFO: renamed from: r */
    float getTranslationY();

    /* JADX INFO: renamed from: s */
    float getTranslationX();

    Matrix t();

    default boolean u() {
        return false;
    }

    /* JADX INFO: renamed from: v */
    float getRotationY();

    /* JADX INFO: renamed from: w */
    float getRotationZ();

    void x(Outline outline, long outlineSize);

    void y(long j6);

    void z(float f6);
}
