package androidx.media3.ui;

import K0.C0394a;
import K0.I;
import K0.L;
import N0.C0574a;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.AttachedSurfaceControl;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.ui.PlayerView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class PlayerView extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f11587A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private CharSequence f11588B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f11589C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f11590D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f11591E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f11592F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f11593G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AspectRatioFrameLayout f11595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f11596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f11597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f11599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ImageView f11600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ImageView f11601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SubtitleView f11602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f11603j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TextView f11604k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0909d f11605l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final FrameLayout f11606m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final FrameLayout f11607n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f11608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class<?> f11609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Method f11610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f11611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private K0.A f11612s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11613t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f11614u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C0909d.m f11615v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f11616w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f11617x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f11618y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11619z;

    private static class b {
        public static void a(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    private final class c implements K0.A.d, View.OnLayoutChangeListener, View.OnClickListener, C0909d.m, C0909d.InterfaceC0122d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K0.E.b f11620a = new K0.E.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f11621b;

        public c() {
        }

        @Override // androidx.media3.ui.C0909d.m
        public void B(int i5) {
            PlayerView.this.a0();
            if (PlayerView.this.f11614u != null) {
                PlayerView.this.f11614u.a(i5);
            }
        }

        @Override // androidx.media3.ui.C0909d.InterfaceC0122d
        public void E(boolean z4) {
            PlayerView.q(PlayerView.this);
        }

        @Override // K0.A.d
        public void S(int i5) {
            PlayerView.this.Z();
            PlayerView.this.c0();
            PlayerView.this.b0();
        }

        @Override // K0.A.d
        public void Y() {
            if (PlayerView.this.f11596c != null) {
                PlayerView.this.f11596c.setVisibility(4);
                if (PlayerView.this.E()) {
                    PlayerView.this.J();
                } else {
                    PlayerView.this.G();
                }
            }
        }

        @Override // K0.A.d
        public void b0(int i5, int i6) {
            if (N0.G.f3052a == 34 && (PlayerView.this.f11597d instanceof SurfaceView)) {
                f fVar = (f) C0574a.e(PlayerView.this.f11599f);
                Handler handler = PlayerView.this.f11608o;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.f11597d;
                final PlayerView playerView = PlayerView.this;
                fVar.d(handler, surfaceView, new Runnable() { // from class: N1.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        @Override // K0.A.d
        public void e0(K0.A.e eVar, K0.A.e eVar2, int i5) {
            if (PlayerView.this.M() && PlayerView.this.f11591E) {
                PlayerView.this.I();
            }
        }

        @Override // K0.A.d
        public void f(L l5) {
            if (l5.equals(L.f1731e) || PlayerView.this.f11612s == null || PlayerView.this.f11612s.Q() == 1) {
                return;
            }
            PlayerView.this.Y();
        }

        @Override // K0.A.d
        public void i0(boolean z4, int i5) {
            PlayerView.this.Z();
            PlayerView.this.b0();
        }

        @Override // K0.A.d
        public void n0(I i5) {
            K0.A a5 = (K0.A) C0574a.e(PlayerView.this.f11612s);
            K0.E eP0 = a5.k0(17) ? a5.p0() : K0.E.f1561a;
            if (eP0.q()) {
                this.f11621b = null;
            } else if (!a5.k0(30) || a5.g0().b()) {
                Object obj = this.f11621b;
                if (obj != null) {
                    int iB = eP0.b(obj);
                    if (iB != -1) {
                        if (a5.K0() == eP0.f(iB, this.f11620a).f1572c) {
                            return;
                        }
                    }
                    this.f11621b = null;
                }
            } else {
                this.f11621b = eP0.g(a5.A0(), this.f11620a, true).f1571b;
            }
            PlayerView.this.d0(false);
        }

        @Override // K0.A.d
        public void o(M0.b bVar) {
            if (PlayerView.this.f11602i != null) {
                PlayerView.this.f11602i.setCues(bVar.f2826a);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.X();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            PlayerView.y((TextureView) view, PlayerView.this.f11593G);
        }
    }

    public interface d {
        void a(int i5);
    }

    public interface e {
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    private void A() {
        View view = this.f11596c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void B(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(N0.G.U(context, resources, R$drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color));
    }

    private static void C(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(N0.G.U(context, resources, R$drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E() {
        K0.A a5 = this.f11612s;
        return a5 != null && this.f11611r != null && a5.k0(30) && a5.g0().c(4);
    }

    private boolean F() {
        K0.A a5 = this.f11612s;
        return a5 != null && a5.k0(30) && a5.g0().c(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        J();
        ImageView imageView = this.f11600g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    private void H() {
        ImageView imageView = this.f11601h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f11601h.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        ImageView imageView = this.f11600g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean K(int i5) {
        return i5 == 19 || i5 == 270 || i5 == 22 || i5 == 271 || i5 == 20 || i5 == 269 || i5 == 21 || i5 == 268 || i5 == 23;
    }

    private boolean L() {
        Drawable drawable;
        ImageView imageView = this.f11600g;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean M() {
        K0.A a5 = this.f11612s;
        return a5 != null && a5.k0(16) && this.f11612s.X() && this.f11612s.w0();
    }

    private void N(boolean z4) {
        if (!(M() && this.f11591E) && g0()) {
            boolean z5 = this.f11605l.c0() && this.f11605l.getShowTimeoutMs() <= 0;
            boolean zT = T();
            if (z4 || z5 || zT) {
                V(zT);
            }
        }
    }

    private void P(final Bitmap bitmap) {
        this.f11608o.post(new Runnable() { // from class: N1.i
            @Override // java.lang.Runnable
            public final void run() {
                PlayerView.a(this.f3152a, bitmap);
            }
        });
    }

    private boolean Q(K0.A a5) {
        byte[] bArr;
        if (a5 == null || !a5.k0(18) || (bArr = a5.Q0().f2163i) == null) {
            return false;
        }
        return R(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean R(Drawable drawable) {
        if (this.f11601h != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f11616w == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                O(this.f11595b, width);
                this.f11601h.setScaleType(scaleType);
                this.f11601h.setImageDrawable(drawable);
                this.f11601h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void S(AspectRatioFrameLayout aspectRatioFrameLayout, int i5) {
        aspectRatioFrameLayout.setResizeMode(i5);
    }

    private boolean T() {
        K0.A a5 = this.f11612s;
        if (a5 == null) {
            return true;
        }
        int iQ = a5.Q();
        if (!this.f11590D) {
            return false;
        }
        if (this.f11612s.k0(17) && this.f11612s.p0().q()) {
            return false;
        }
        return iQ == 1 || iQ == 4 || !((K0.A) C0574a.e(this.f11612s)).w0();
    }

    private void V(boolean z4) {
        if (g0()) {
            this.f11605l.setShowTimeoutMs(z4 ? 0 : this.f11589C);
            this.f11605l.n0();
        }
    }

    private void W() {
        ImageView imageView = this.f11600g;
        if (imageView != null) {
            imageView.setVisibility(0);
            e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        if (!g0() || this.f11612s == null) {
            return;
        }
        if (!this.f11605l.c0()) {
            N(true);
        } else if (this.f11592F) {
            this.f11605l.Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        K0.A a5 = this.f11612s;
        L lC0 = a5 != null ? a5.C0() : L.f1731e;
        int i5 = lC0.f1736a;
        int i6 = lC0.f1737b;
        int i7 = lC0.f1738c;
        float f5 = (i6 == 0 || i5 == 0) ? 0.0f : (i5 * lC0.f1739d) / i6;
        View view = this.f11597d;
        if (view instanceof TextureView) {
            if (f5 > 0.0f && (i7 == 90 || i7 == 270)) {
                f5 = 1.0f / f5;
            }
            if (this.f11593G != 0) {
                view.removeOnLayoutChangeListener(this.f11594a);
            }
            this.f11593G = i7;
            if (i7 != 0) {
                this.f11597d.addOnLayoutChangeListener(this.f11594a);
            }
            y((TextureView) this.f11597d, this.f11593G);
        }
        O(this.f11595b, this.f11598e ? 0.0f : f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public void Z() {
        boolean z4;
        if (this.f11603j != null) {
            K0.A a5 = this.f11612s;
            if (a5 == null || a5.Q() != 2) {
                z4 = false;
            } else {
                int i5 = this.f11619z;
                z4 = true;
                if (i5 != 2 && (i5 != 1 || !this.f11612s.w0())) {
                    z4 = false;
                }
            }
            this.f11603j.setVisibility(z4 ? 0 : 8);
        }
    }

    public static /* synthetic */ void a(PlayerView playerView, Bitmap bitmap) {
        playerView.getClass();
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        if (playerView.F()) {
            return;
        }
        playerView.W();
        playerView.A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        C0909d c0909d = this.f11605l;
        if (c0909d == null || !this.f11613t) {
            setContentDescription(null);
        } else if (c0909d.c0()) {
            setContentDescription(this.f11592F ? getResources().getString(R$string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R$string.exo_controls_show));
        }
    }

    public static /* synthetic */ Object b(PlayerView playerView, Object obj, Method method, Object[] objArr) {
        playerView.getClass();
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        playerView.P((Bitmap) objArr[1]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        if (M() && this.f11591E) {
            I();
        } else {
            N(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        TextView textView = this.f11604k;
        if (textView != null) {
            CharSequence charSequence = this.f11588B;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f11604k.setVisibility(0);
            } else {
                K0.A a5 = this.f11612s;
                if (a5 != null) {
                    a5.n();
                }
                this.f11604k.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(boolean z4) {
        K0.A a5 = this.f11612s;
        boolean z5 = false;
        boolean z6 = (a5 == null || !a5.k0(30) || a5.g0().b()) ? false : true;
        if (!this.f11587A && (!z6 || z4)) {
            H();
            A();
            G();
        }
        if (z6) {
            boolean zF = F();
            boolean zE = E();
            if (!zF && !zE) {
                A();
                G();
            }
            View view = this.f11596c;
            if (view != null && view.getVisibility() == 4 && L()) {
                z5 = true;
            }
            if (zE && !zF && z5) {
                A();
                W();
            } else if (zF && !zE && z5) {
                G();
            }
            if (zF || zE || !f0() || !(Q(a5) || R(this.f11618y))) {
                H();
            }
        }
    }

    private void e0() {
        Drawable drawable;
        ImageView imageView = this.f11600g;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f11617x == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.f11600g.getVisibility() == 0) {
            O(this.f11595b, width);
        }
        this.f11600g.setScaleType(scaleType);
    }

    private boolean f0() {
        if (this.f11616w == 0) {
            return false;
        }
        C0574a.i(this.f11601h);
        return true;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    private boolean g0() {
        if (!this.f11613t) {
            return false;
        }
        C0574a.i(this.f11605l);
        return true;
    }

    static /* synthetic */ e q(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f11600g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        e0();
    }

    private void setImageOutput(K0.A a5) {
        Class<?> cls = this.f11609p;
        if (cls == null || !cls.isAssignableFrom(a5.getClass())) {
            return;
        }
        try {
            ((Method) C0574a.e(this.f11610q)).invoke(a5, C0574a.e(this.f11611r));
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(TextureView textureView, int i5) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i5 != 0) {
            float f5 = width / 2.0f;
            float f6 = height / 2.0f;
            matrix.postRotate(i5, f5, f6);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f5, f6);
        }
        textureView.setTransform(matrix);
    }

    private void z(K0.A a5) {
        Class<?> cls = this.f11609p;
        if (cls == null || !cls.isAssignableFrom(a5.getClass())) {
            return;
        }
        try {
            ((Method) C0574a.e(this.f11610q)).invoke(a5, null);
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    public boolean D(KeyEvent keyEvent) {
        return g0() && this.f11605l.U(keyEvent);
    }

    public void I() {
        C0909d c0909d = this.f11605l;
        if (c0909d != null) {
            c0909d.Y();
        }
    }

    protected void O(AspectRatioFrameLayout aspectRatioFrameLayout, float f5) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f5);
        }
    }

    public void U() {
        V(T());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        f fVar;
        super.dispatchDraw(canvas);
        if (N0.G.f3052a != 34 || (fVar = this.f11599f) == null) {
            return;
        }
        fVar.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        K0.A a5 = this.f11612s;
        if (a5 != null && a5.k0(16) && this.f11612s.X()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zK = K(keyEvent.getKeyCode());
        if (zK && g0() && !this.f11605l.c0()) {
            N(true);
            return true;
        }
        if (D(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            N(true);
            return true;
        }
        if (zK && g0()) {
            N(true);
        }
        return false;
    }

    public List<C0394a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f11607n;
        if (frameLayout != null) {
            arrayList.add(new C0394a.C0027a(frameLayout, 4).b("Transparent overlay does not impact viewability").a());
        }
        C0909d c0909d = this.f11605l;
        if (c0909d != null) {
            arrayList.add(new C0394a.C0027a(c0909d, 1).a());
        }
        return v5.t.v(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C0574a.j(this.f11606m, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.f11616w;
    }

    public boolean getControllerAutoShow() {
        return this.f11590D;
    }

    public boolean getControllerHideOnTouch() {
        return this.f11592F;
    }

    public int getControllerShowTimeoutMs() {
        return this.f11589C;
    }

    public Drawable getDefaultArtwork() {
        return this.f11618y;
    }

    public int getImageDisplayMode() {
        return this.f11617x;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f11607n;
    }

    public K0.A getPlayer() {
        return this.f11612s;
    }

    public int getResizeMode() {
        C0574a.i(this.f11595b);
        return this.f11595b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f11602i;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f11616w != 0;
    }

    public boolean getUseController() {
        return this.f11613t;
    }

    public View getVideoSurfaceView() {
        return this.f11597d;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!g0() || this.f11612s == null) {
            return false;
        }
        N(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        X();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i5) {
        C0574a.g(i5 == 0 || this.f11601h != null);
        if (this.f11616w != i5) {
            this.f11616w = i5;
            d0(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        C0574a.i(this.f11595b);
        this.f11595b.setAspectRatioListener(bVar);
    }

    public void setControllerAnimationEnabled(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setAnimationEnabled(z4);
    }

    public void setControllerAutoShow(boolean z4) {
        this.f11590D = z4;
    }

    public void setControllerHideDuringAds(boolean z4) {
        this.f11591E = z4;
    }

    public void setControllerHideOnTouch(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11592F = z4;
        a0();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(C0909d.InterfaceC0122d interfaceC0122d) {
        C0574a.i(this.f11605l);
        this.f11605l.setOnFullScreenModeChangedListener(interfaceC0122d);
    }

    public void setControllerShowTimeoutMs(int i5) {
        C0574a.i(this.f11605l);
        this.f11589C = i5;
        if (this.f11605l.c0()) {
            U();
        }
    }

    public void setControllerVisibilityListener(d dVar) {
        this.f11614u = dVar;
        if (dVar != null) {
            setControllerVisibilityListener((C0909d.m) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C0574a.g(this.f11604k != null);
        this.f11588B = charSequence;
        c0();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f11618y != drawable) {
            this.f11618y = drawable;
            d0(false);
        }
    }

    public void setErrorMessageProvider(K0.o<? super PlaybackException> oVar) {
        if (oVar != null) {
            c0();
        }
    }

    public void setFullscreenButtonClickListener(e eVar) {
        C0574a.i(this.f11605l);
        this.f11605l.setOnFullScreenModeChangedListener(this.f11594a);
    }

    public void setImageDisplayMode(int i5) {
        C0574a.g(this.f11600g != null);
        if (this.f11617x != i5) {
            this.f11617x = i5;
            e0();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z4) {
        if (this.f11587A != z4) {
            this.f11587A = z4;
            d0(false);
        }
    }

    public void setPlayer(K0.A a5) {
        C0574a.g(Looper.myLooper() == Looper.getMainLooper());
        C0574a.a(a5 == null || a5.q0() == Looper.getMainLooper());
        K0.A a6 = this.f11612s;
        if (a6 == a5) {
            return;
        }
        if (a6 != null) {
            a6.l0(this.f11594a);
            if (a6.k0(27)) {
                View view = this.f11597d;
                if (view instanceof TextureView) {
                    a6.B0((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    a6.L0((SurfaceView) view);
                }
            }
            z(a6);
        }
        SubtitleView subtitleView = this.f11602i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f11612s = a5;
        if (g0()) {
            this.f11605l.setPlayer(a5);
        }
        Z();
        c0();
        d0(true);
        if (a5 == null) {
            I();
            return;
        }
        if (a5.k0(27)) {
            View view2 = this.f11597d;
            if (view2 instanceof TextureView) {
                a5.t0((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                a5.d0((SurfaceView) view2);
            }
            if (!a5.k0(30) || a5.g0().d(2)) {
                Y();
            }
        }
        if (this.f11602i != null && a5.k0(28)) {
            this.f11602i.setCues(a5.i0().f2826a);
        }
        a5.a0(this.f11594a);
        setImageOutput(a5);
        N(false);
    }

    public void setRepeatToggleModes(int i5) {
        C0574a.i(this.f11605l);
        this.f11605l.setRepeatToggleModes(i5);
    }

    public void setResizeMode(int i5) {
        C0574a.i(this.f11595b);
        this.f11595b.setResizeMode(i5);
    }

    public void setShowBuffering(int i5) {
        if (this.f11619z != i5) {
            this.f11619z = i5;
            Z();
        }
    }

    public void setShowFastForwardButton(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowFastForwardButton(z4);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowMultiWindowTimeBar(z4);
    }

    public void setShowNextButton(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowNextButton(z4);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowPlayButtonIfPlaybackIsSuppressed(z4);
    }

    public void setShowPreviousButton(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowPreviousButton(z4);
    }

    public void setShowRewindButton(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowRewindButton(z4);
    }

    public void setShowShuffleButton(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowShuffleButton(z4);
    }

    public void setShowSubtitleButton(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowSubtitleButton(z4);
    }

    public void setShowVrButton(boolean z4) {
        C0574a.i(this.f11605l);
        this.f11605l.setShowVrButton(z4);
    }

    public void setShutterBackgroundColor(int i5) {
        View view = this.f11596c;
        if (view != null) {
            view.setBackgroundColor(i5);
        }
    }

    @Deprecated
    public void setUseArtwork(boolean z4) {
        setArtworkDisplayMode(!z4 ? 1 : 0);
    }

    public void setUseController(boolean z4) {
        boolean z5 = true;
        C0574a.g((z4 && this.f11605l == null) ? false : true);
        if (!z4 && !hasOnClickListeners()) {
            z5 = false;
        }
        setClickable(z5);
        if (this.f11613t == z4) {
            return;
        }
        this.f11613t = z4;
        if (g0()) {
            this.f11605l.setPlayer(this.f11612s);
        } else {
            C0909d c0909d = this.f11605l;
            if (c0909d != null) {
                c0909d.Y();
                this.f11605l.setPlayer(null);
            }
        }
        a0();
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        View view = this.f11597d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i5);
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i5) {
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        boolean z9;
        a aVar;
        boolean z10;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i15;
        super(context, attributeSet, i5);
        c cVar = new c();
        this.f11594a = cVar;
        this.f11608o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f11595b = null;
            this.f11596c = null;
            this.f11597d = null;
            this.f11598e = false;
            this.f11599f = null;
            this.f11600g = null;
            this.f11601h = null;
            this.f11602i = null;
            this.f11603j = null;
            this.f11604k = null;
            this.f11605l = null;
            this.f11606m = null;
            this.f11607n = null;
            this.f11609p = null;
            this.f11610q = null;
            this.f11611r = null;
            ImageView imageView = new ImageView(context);
            if (N0.G.f3052a >= 23) {
                C(context, getResources(), imageView);
            } else {
                B(context, getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i16 = R$layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PlayerView, i5, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.PlayerView_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(R$styleable.PlayerView_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerView_player_layout_id, i16);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_artwork, true);
                int i17 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_artwork_display_mode, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerView_default_artwork, 0);
                int i18 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_image_display_mode, 0);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_controller, true);
                int i19 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_surface_type, 1);
                int i20 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_resize_mode, 0);
                i6 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_show_timeout, 5000);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_on_touch, true);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_auto_show, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.PlayerView_show_buffering, 0);
                this.f11587A = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_keep_content_on_player_reset, this.f11587A);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i9 = resourceId2;
                z5 = z13;
                z8 = zHasValue;
                i10 = i20;
                z7 = z15;
                i7 = resourceId;
                z4 = z12;
                z6 = z14;
                z9 = z11;
                i12 = i18;
                i14 = i17;
                i13 = color;
                i11 = i19;
                i8 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i6 = 5000;
            i7 = i16;
            z4 = true;
            z5 = true;
            z6 = true;
            z7 = true;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 1;
            i12 = 0;
            i13 = 0;
            i14 = 1;
            z8 = false;
            z9 = true;
        }
        LayoutInflater.from(context).inflate(i7, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R$id.exo_content_frame);
        this.f11595b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            S(aspectRatioFrameLayout, i10);
        }
        View viewFindViewById = findViewById(R$id.exo_shutter);
        this.f11596c = viewFindViewById;
        if (viewFindViewById != null && z8) {
            viewFindViewById.setBackgroundColor(i13);
        }
        if (aspectRatioFrameLayout != null && i11 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i11 == 2) {
                this.f11597d = new TextureView(context);
            } else {
                if (i11 == 3) {
                    try {
                        int i21 = p018d1.l.f16840m;
                        this.f11597d = (View) p018d1.l.class.getConstructor(Context.class).newInstance(context);
                        z10 = true;
                    } catch (Exception e5) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e5);
                    }
                } else if (i11 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (N0.G.f3052a >= 34) {
                        b.a(surfaceView);
                    }
                    this.f11597d = surfaceView;
                } else {
                    try {
                        int i22 = p013c1.f.f13637b;
                        this.f11597d = (View) p013c1.f.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e6) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e6);
                    }
                }
                this.f11597d.setLayoutParams(layoutParams);
                this.f11597d.setOnClickListener(cVar);
                this.f11597d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f11597d, 0);
                aVar = null;
            }
            z10 = false;
            this.f11597d.setLayoutParams(layoutParams);
            this.f11597d.setOnClickListener(cVar);
            this.f11597d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f11597d, 0);
            aVar = null;
        } else {
            aVar = null;
            this.f11597d = null;
            z10 = false;
        }
        this.f11598e = z10;
        this.f11599f = N0.G.f3052a == 34 ? new f() : null;
        this.f11606m = (FrameLayout) findViewById(R$id.exo_ad_overlay);
        this.f11607n = (FrameLayout) findViewById(R$id.exo_overlay);
        this.f11600g = (ImageView) findViewById(R$id.exo_image);
        this.f11617x = i12;
        try {
            cls = ExoPlayer.class;
            ImageOutput imageOutput = ImageOutput.f10745a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: N1.h
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return PlayerView.b(this.f3151a, obj, method2, objArr);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.f11609p = cls;
        this.f11610q = method;
        this.f11611r = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(R$id.exo_artwork);
        this.f11601h = imageView2;
        this.f11616w = (!z9 || i14 == 0 || imageView2 == null) ? 0 : i14;
        if (i9 != 0) {
            this.f11618y = androidx.core.content.a.e(getContext(), i9);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R$id.exo_subtitles);
        this.f11602i = subtitleView;
        if (subtitleView != null) {
            subtitleView.d();
            subtitleView.e();
        }
        View viewFindViewById2 = findViewById(R$id.exo_buffering);
        this.f11603j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f11619z = i8;
        TextView textView = (TextView) findViewById(R$id.exo_error_message);
        this.f11604k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C0909d c0909d = (C0909d) findViewById(R$id.exo_controller);
        View viewFindViewById3 = findViewById(R$id.exo_controller_placeholder);
        if (c0909d != null) {
            this.f11605l = c0909d;
            i15 = 0;
        } else if (viewFindViewById3 != null) {
            i15 = 0;
            C0909d c0909d2 = new C0909d(context, null, 0, attributeSet);
            this.f11605l = c0909d2;
            c0909d2.setId(R$id.exo_controller);
            c0909d2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(c0909d2, iIndexOfChild);
        } else {
            i15 = 0;
            this.f11605l = null;
        }
        C0909d c0909d3 = this.f11605l;
        this.f11589C = c0909d3 != null ? i6 : i15;
        this.f11592F = z5;
        this.f11590D = z6;
        this.f11591E = z7;
        this.f11613t = (!z4 || c0909d3 == null) ? i15 : 1;
        if (c0909d3 != null) {
            c0909d3.Z();
            this.f11605l.S(this.f11594a);
        }
        if (z4) {
            setClickable(true);
        }
        a0();
    }

    @Deprecated
    public void setControllerVisibilityListener(C0909d.m mVar) {
        C0574a.i(this.f11605l);
        C0909d.m mVar2 = this.f11615v;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.f11605l.j0(mVar2);
        }
        this.f11615v = mVar;
        if (mVar != null) {
            this.f11605l.S(mVar);
            setControllerVisibilityListener((d) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SurfaceSyncGroup f11623a;

        private f() {
        }

        public static /* synthetic */ void a(f fVar, SurfaceView surfaceView, Runnable runnable) {
            fVar.getClass();
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupA = N1.m.a("exo-sync-b-334901521");
            fVar.f11623a = surfaceSyncGroupA;
            C0574a.g(surfaceSyncGroupA.add(rootSurfaceControl, new Runnable() { // from class: androidx.media3.ui.y
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.b();
                }
            }));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(new SurfaceControl.Transaction());
        }

        public void c() {
            SurfaceSyncGroup surfaceSyncGroup = this.f11623a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.f11623a = null;
            }
        }

        public void d(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: androidx.media3.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.a(this.f11858a, surfaceView, runnable);
                }
            });
        }

        public static /* synthetic */ void b() {
        }
    }
}
