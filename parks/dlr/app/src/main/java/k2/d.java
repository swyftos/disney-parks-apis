package k2;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u0000 12\u00020\u0001:\u00011J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#R\u001c\u0010)\u001a\u00020$8&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010/\u001a\u00020*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u00105\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00109\u001a\u0002068&@&X¦\u000e¢\u0006\f\u001a\u0004\b7\u0010&\"\u0004\b8\u0010(R\u001e\u0010?\u001a\u0004\u0018\u00010:8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010B\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u00102\"\u0004\bA\u00104R\u001c\u0010E\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u00102\"\u0004\bD\u00104R\u001c\u0010H\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u00102\"\u0004\bG\u00104R\u001c\u0010K\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bI\u00102\"\u0004\bJ\u00104R\u001c\u0010N\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bL\u00102\"\u0004\bM\u00104R\u001c\u0010Q\u001a\u00020O8&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010,\"\u0004\b\u0004\u0010.R\u001c\u0010T\u001a\u00020O8&@&X¦\u000e¢\u0006\f\u001a\u0004\bR\u0010,\"\u0004\bS\u0010.R\u001c\u0010W\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bU\u00102\"\u0004\bV\u00104R\u001c\u0010Z\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\bX\u00102\"\u0004\bY\u00104R\u001c\u0010]\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b[\u00102\"\u0004\b\\\u00104R\u001c\u0010`\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b^\u00102\"\u0004\b_\u00104R\u001c\u0010f\u001a\u00020a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001e\u0010l\u001a\u0004\u0018\u00010g8&@&X¦\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001c\u0010m\u001a\u00020a8&@&X¦\u000e¢\u0006\f\u001a\u0004\bm\u0010c\"\u0004\bn\u0010eR\u0014\u0010o\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010cR\u0014\u0010q\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006rÀ\u0006\u0001"}, d2 = {"Lk2/d;", "", "", "x", "y", "Lx3/r;", "size", "", "M", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "E", "(Landroid/graphics/Outline;J)V", "Landroidx/compose/ui/graphics/c0;", "canvas", "J", "(Landroidx/compose/ui/graphics/c0;)V", "Lx3/d;", "density", "Lx3/t;", "layoutDirection", "Lk2/c;", "layer", "Lkotlin/Function1;", "Lj2/f;", "Lkotlin/ExtensionFunctionType;", "block", "q", "(Lx3/d;Lx3/t;Lk2/c;Lkotlin/jvm/functions/Function1;)V", "K", "()V", "Landroid/graphics/Matrix;", "v", "()Landroid/graphics/Matrix;", "Lk2/b;", "L", "()I", "Q", "(I)V", "compositingStrategy", "Lh2/e;", "getPivotOffset-F1C5BW0", "()J", "P", "(J)V", "pivotOffset", "", "a", "()F", "c", "(F)V", "alpha", "Landroidx/compose/ui/graphics/x;", "g", "d", "blendMode", "Landroidx/compose/ui/graphics/j0;", "b", "()Landroidx/compose/ui/graphics/j0;", "e", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "C", "z", "scaleX", "I", "D", "scaleY", "s", "G", "translationX", "r", "f", "translationY", "H", "n", "shadowElevation", "Landroidx/compose/ui/graphics/i0;", "N", "ambientShadowColor", "t", "B", "spotShadowColor", "F", "l", "rotationX", "u", "m", "rotationY", "w", "o", "rotationZ", "h", "k", "cameraDistance", "", "getClip", "()Z", "i", "(Z)V", "clip", "Landroidx/compose/ui/graphics/r1;", "j", "()Landroidx/compose/ui/graphics/r1;", "A", "(Landroidx/compose/ui/graphics/r1;)V", "renderEffect", "isInvalidated", "O", "supportsSoftwareRendering", "p", "hasDisplayList", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f17518a;

    /* JADX INFO: renamed from: k2.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lk2/d$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lj2/f;", "", "Lkotlin/ExtensionFunctionType;", "b", "Lkotlin/jvm/functions/Function1;", "getDefaultDrawBlock", "()Lkotlin/jvm/functions/Function1;", "DefaultDrawBlock", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f17518a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function1<j2.f, Unit> DefaultDrawBlock = C0219a.f17520l;

        /* JADX INFO: renamed from: k2.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/f;", "", "a", "(Lj2/f;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0219a extends Lambda implements Function1<j2.f, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final C0219a f17520l = new C0219a();

            C0219a() {
                super(1);
            }

            public final void a(j2.f fVar) {
                j2.f.O1(fVar, i0.INSTANCE.i(), 0L, 0L, 0.0f, null, null, 0, 126, null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((j2.f) obj);
                return Unit.INSTANCE;
            }
        }

        private Companion() {
        }
    }

    void A(@Nullable r1 r1Var);

    void B(long j6);

    /* JADX INFO: renamed from: C */
    float getScaleX();

    void D(float f6);

    void E(@Nullable Outline outline, long outlineSize);

    /* JADX INFO: renamed from: F */
    float getRotationX();

    void G(float f6);

    /* JADX INFO: renamed from: H */
    float getShadowElevation();

    /* JADX INFO: renamed from: I */
    float getScaleY();

    void J(@NotNull c0 canvas);

    void K();

    /* JADX INFO: renamed from: L */
    int getCompositingStrategy();

    void M(int x5, int y5, long size);

    /* JADX INFO: renamed from: N */
    long getAmbientShadowColor();

    void O(boolean z5);

    void P(long j6);

    void Q(int i6);

    /* JADX INFO: renamed from: a */
    float getAlpha();

    @Nullable
    /* JADX INFO: renamed from: b */
    j0 getColorFilter();

    void c(float f6);

    void d(int i6);

    void e(@Nullable j0 j0Var);

    void f(float f6);

    /* JADX INFO: renamed from: g */
    int getBlendMode();

    /* JADX INFO: renamed from: h */
    float getCameraDistance();

    void i(boolean z5);

    @Nullable
    r1 j();

    void k(float f6);

    void l(float f6);

    void m(float f6);

    void n(float f6);

    void o(float f6);

    default boolean p() {
        return true;
    }

    void q(@NotNull x3.d density, @NotNull t layoutDirection, @NotNull c layer, @NotNull Function1<? super j2.f, Unit> block);

    /* JADX INFO: renamed from: r */
    float getTranslationY();

    /* JADX INFO: renamed from: s */
    float getTranslationX();

    /* JADX INFO: renamed from: t */
    long getSpotShadowColor();

    /* JADX INFO: renamed from: u */
    float getRotationY();

    @NotNull
    Matrix v();

    /* JADX INFO: renamed from: w */
    float getRotationZ();

    default boolean x() {
        return false;
    }

    void y(long j6);

    void z(float f6);
}
