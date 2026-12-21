package androidx.media3.ui;

import J0.C0882a;
import J0.I;
import J0.L;
import M0.C1466a;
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
import p267u5.AbstractC5173t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class PlayerView extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f20939A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private CharSequence f20940B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f20941C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f20942D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f20943E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f20944F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20945G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f20946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AspectRatioFrameLayout f20947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f20948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f20949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f20951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ImageView f20952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ImageView f20953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SubtitleView f20954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f20955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TextView f20956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C2382d f20957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final FrameLayout f20958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final FrameLayout f20959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f20960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class<?> f20961p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Method f20962q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f20963r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private J0.A f20964s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f20965t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f20966u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C2382d.m f20967v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20968w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f20969x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f20970y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f20971z;

    private static class b {
        public static void a(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    private final class c implements J0.A.d, View.OnLayoutChangeListener, View.OnClickListener, C2382d.m, C2382d.InterfaceC0238d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final J0.E.b f20972a = new J0.E.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f20973b;

        public c() {
        }

        @Override // androidx.media3.ui.C2382d.m
        public void A(int i10) {
            PlayerView.this.a0();
            if (PlayerView.this.f20966u != null) {
                PlayerView.this.f20966u.a(i10);
            }
        }

        @Override // androidx.media3.ui.C2382d.InterfaceC0238d
        public void C(boolean z10) {
            PlayerView.q(PlayerView.this);
        }

        @Override // J0.A.d
        public void U(J0.A.e eVar, J0.A.e eVar2, int i10) {
            if (PlayerView.this.M() && PlayerView.this.f20943E) {
                PlayerView.this.I();
            }
        }

        @Override // J0.A.d
        public void W(int i10) {
            PlayerView.this.Z();
            PlayerView.this.c0();
            PlayerView.this.b0();
        }

        @Override // J0.A.d
        public void Z() {
            if (PlayerView.this.f20948c != null) {
                PlayerView.this.f20948c.setVisibility(4);
                if (PlayerView.this.E()) {
                    PlayerView.this.J();
                } else {
                    PlayerView.this.G();
                }
            }
        }

        @Override // J0.A.d
        public void c(L l10) {
            if (l10.equals(L.f3286e) || PlayerView.this.f20964s == null || PlayerView.this.f20964s.Q() == 1) {
                return;
            }
            PlayerView.this.Y();
        }

        @Override // J0.A.d
        public void c0(int i10, int i11) {
            if (M0.G.f7399a == 34 && (PlayerView.this.f20949d instanceof SurfaceView)) {
                f fVar = (f) C1466a.e(PlayerView.this.f20951f);
                Handler handler = PlayerView.this.f20960o;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.f20949d;
                final PlayerView playerView = PlayerView.this;
                fVar.d(handler, surfaceView, new Runnable() { // from class: M1.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        @Override // J0.A.d
        public void m0(boolean z10, int i10) {
            PlayerView.this.Z();
            PlayerView.this.b0();
        }

        @Override // J0.A.d
        public void o0(I i10) {
            J0.A a10 = (J0.A) C1466a.e(PlayerView.this.f20964s);
            J0.E eO0 = a10.j0(17) ? a10.o0() : J0.E.f3116a;
            if (eO0.q()) {
                this.f20973b = null;
            } else if (!a10.j0(30) || a10.e0().b()) {
                Object obj = this.f20973b;
                if (obj != null) {
                    int iB = eO0.b(obj);
                    if (iB != -1) {
                        if (a10.J0() == eO0.f(iB, this.f20972a).f3127c) {
                            return;
                        }
                    }
                    this.f20973b = null;
                }
            } else {
                this.f20973b = eO0.g(a10.z0(), this.f20972a, true).f3126b;
            }
            PlayerView.this.d0(false);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.X();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            PlayerView.y((TextureView) view, PlayerView.this.f20945G);
        }

        @Override // J0.A.d
        public void q(L0.b bVar) {
            if (PlayerView.this.f20954i != null) {
                PlayerView.this.f20954i.setCues(bVar.f5149a);
            }
        }
    }

    public interface d {
        void a(int i10);
    }

    public interface e {
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    private void A() {
        View view = this.f20948c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void B(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(M0.G.U(context, resources, R$drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color));
    }

    private static void C(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(M0.G.U(context, resources, R$drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E() {
        J0.A a10 = this.f20964s;
        return a10 != null && this.f20963r != null && a10.j0(30) && a10.e0().c(4);
    }

    private boolean F() {
        J0.A a10 = this.f20964s;
        return a10 != null && a10.j0(30) && a10.e0().c(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        J();
        ImageView imageView = this.f20952g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    private void H() {
        ImageView imageView = this.f20953h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f20953h.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        ImageView imageView = this.f20952g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean K(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    private boolean L() {
        Drawable drawable;
        ImageView imageView = this.f20952g;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean M() {
        J0.A a10 = this.f20964s;
        return a10 != null && a10.j0(16) && this.f20964s.X() && this.f20964s.v0();
    }

    private void N(boolean z10) {
        if (!(M() && this.f20943E) && g0()) {
            boolean z11 = this.f20957l.c0() && this.f20957l.getShowTimeoutMs() <= 0;
            boolean zT = T();
            if (z10 || z11 || zT) {
                V(zT);
            }
        }
    }

    private void P(final Bitmap bitmap) {
        this.f20960o.post(new Runnable() { // from class: M1.i
            @Override // java.lang.Runnable
            public final void run() {
                PlayerView.a(this.f7499a, bitmap);
            }
        });
    }

    private boolean Q(J0.A a10) {
        byte[] bArr;
        if (a10 == null || !a10.j0(18) || (bArr = a10.Q0().f3718i) == null) {
            return false;
        }
        return R(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean R(Drawable drawable) {
        if (this.f20953h != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f20968w == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                O(this.f20947b, width);
                this.f20953h.setScaleType(scaleType);
                this.f20953h.setImageDrawable(drawable);
                this.f20953h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void S(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    private boolean T() {
        J0.A a10 = this.f20964s;
        if (a10 == null) {
            return true;
        }
        int iQ = a10.Q();
        if (!this.f20942D) {
            return false;
        }
        if (this.f20964s.j0(17) && this.f20964s.o0().q()) {
            return false;
        }
        return iQ == 1 || iQ == 4 || !((J0.A) C1466a.e(this.f20964s)).v0();
    }

    private void V(boolean z10) {
        if (g0()) {
            this.f20957l.setShowTimeoutMs(z10 ? 0 : this.f20941C);
            this.f20957l.n0();
        }
    }

    private void W() {
        ImageView imageView = this.f20952g;
        if (imageView != null) {
            imageView.setVisibility(0);
            e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        if (!g0() || this.f20964s == null) {
            return;
        }
        if (!this.f20957l.c0()) {
            N(true);
        } else if (this.f20944F) {
            this.f20957l.Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        J0.A a10 = this.f20964s;
        L lB0 = a10 != null ? a10.B0() : L.f3286e;
        int i10 = lB0.f3291a;
        int i11 = lB0.f3292b;
        int i12 = lB0.f3293c;
        float f10 = (i11 == 0 || i10 == 0) ? 0.0f : (i10 * lB0.f3294d) / i11;
        View view = this.f20949d;
        if (view instanceof TextureView) {
            if (f10 > 0.0f && (i12 == 90 || i12 == 270)) {
                f10 = 1.0f / f10;
            }
            if (this.f20945G != 0) {
                view.removeOnLayoutChangeListener(this.f20946a);
            }
            this.f20945G = i12;
            if (i12 != 0) {
                this.f20949d.addOnLayoutChangeListener(this.f20946a);
            }
            y((TextureView) this.f20949d, this.f20945G);
        }
        O(this.f20947b, this.f20950e ? 0.0f : f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public void Z() {
        boolean z10;
        if (this.f20955j != null) {
            J0.A a10 = this.f20964s;
            if (a10 == null || a10.Q() != 2) {
                z10 = false;
            } else {
                int i10 = this.f20971z;
                z10 = true;
                if (i10 != 2 && (i10 != 1 || !this.f20964s.v0())) {
                    z10 = false;
                }
            }
            this.f20955j.setVisibility(z10 ? 0 : 8);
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
        C2382d c2382d = this.f20957l;
        if (c2382d == null || !this.f20965t) {
            setContentDescription(null);
        } else if (c2382d.c0()) {
            setContentDescription(this.f20944F ? getResources().getString(R$string.exo_controls_hide) : null);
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
        if (M() && this.f20943E) {
            I();
        } else {
            N(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        TextView textView = this.f20956k;
        if (textView != null) {
            CharSequence charSequence = this.f20940B;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f20956k.setVisibility(0);
            } else {
                J0.A a10 = this.f20964s;
                if (a10 != null) {
                    a10.o();
                }
                this.f20956k.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(boolean z10) {
        J0.A a10 = this.f20964s;
        boolean z11 = false;
        boolean z12 = (a10 == null || !a10.j0(30) || a10.e0().b()) ? false : true;
        if (!this.f20939A && (!z12 || z10)) {
            H();
            A();
            G();
        }
        if (z12) {
            boolean zF = F();
            boolean zE = E();
            if (!zF && !zE) {
                A();
                G();
            }
            View view = this.f20948c;
            if (view != null && view.getVisibility() == 4 && L()) {
                z11 = true;
            }
            if (zE && !zF && z11) {
                A();
                W();
            } else if (zF && !zE && z11) {
                G();
            }
            if (zF || zE || !f0() || !(Q(a10) || R(this.f20970y))) {
                H();
            }
        }
    }

    private void e0() {
        Drawable drawable;
        ImageView imageView = this.f20952g;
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
        if (this.f20969x == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.f20952g.getVisibility() == 0) {
            O(this.f20947b, width);
        }
        this.f20952g.setScaleType(scaleType);
    }

    private boolean f0() {
        if (this.f20968w == 0) {
            return false;
        }
        C1466a.i(this.f20953h);
        return true;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    private boolean g0() {
        if (!this.f20965t) {
            return false;
        }
        C1466a.i(this.f20957l);
        return true;
    }

    static /* synthetic */ e q(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f20952g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        e0();
    }

    private void setImageOutput(J0.A a10) {
        Class<?> cls = this.f20961p;
        if (cls == null || !cls.isAssignableFrom(a10.getClass())) {
            return;
        }
        try {
            ((Method) C1466a.e(this.f20962q)).invoke(a10, C1466a.e(this.f20963r));
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(TextureView textureView, int i10) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i10 != 0) {
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            matrix.postRotate(i10, f10, f11);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f10, f11);
        }
        textureView.setTransform(matrix);
    }

    private void z(J0.A a10) {
        Class<?> cls = this.f20961p;
        if (cls == null || !cls.isAssignableFrom(a10.getClass())) {
            return;
        }
        try {
            ((Method) C1466a.e(this.f20962q)).invoke(a10, null);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean D(KeyEvent keyEvent) {
        return g0() && this.f20957l.U(keyEvent);
    }

    public void I() {
        C2382d c2382d = this.f20957l;
        if (c2382d != null) {
            c2382d.Y();
        }
    }

    protected void O(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    public void U() {
        V(T());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        f fVar;
        super.dispatchDraw(canvas);
        if (M0.G.f7399a != 34 || (fVar = this.f20951f) == null) {
            return;
        }
        fVar.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        J0.A a10 = this.f20964s;
        if (a10 != null && a10.j0(16) && this.f20964s.X()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zK = K(keyEvent.getKeyCode());
        if (zK && g0() && !this.f20957l.c0()) {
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

    public List<C0882a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f20959n;
        if (frameLayout != null) {
            arrayList.add(new C0882a.C0051a(frameLayout, 4).b("Transparent overlay does not impact viewability").a());
        }
        C2382d c2382d = this.f20957l;
        if (c2382d != null) {
            arrayList.add(new C0882a.C0051a(c2382d, 1).a());
        }
        return AbstractC5173t.v(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C1466a.j(this.f20958m, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.f20968w;
    }

    public boolean getControllerAutoShow() {
        return this.f20942D;
    }

    public boolean getControllerHideOnTouch() {
        return this.f20944F;
    }

    public int getControllerShowTimeoutMs() {
        return this.f20941C;
    }

    public Drawable getDefaultArtwork() {
        return this.f20970y;
    }

    public int getImageDisplayMode() {
        return this.f20969x;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f20959n;
    }

    public J0.A getPlayer() {
        return this.f20964s;
    }

    public int getResizeMode() {
        C1466a.i(this.f20947b);
        return this.f20947b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f20954i;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f20968w != 0;
    }

    public boolean getUseController() {
        return this.f20965t;
    }

    public View getVideoSurfaceView() {
        return this.f20949d;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!g0() || this.f20964s == null) {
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

    public void setArtworkDisplayMode(int i10) {
        C1466a.g(i10 == 0 || this.f20953h != null);
        if (this.f20968w != i10) {
            this.f20968w = i10;
            d0(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        C1466a.i(this.f20947b);
        this.f20947b.setAspectRatioListener(bVar);
    }

    public void setControllerAnimationEnabled(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setAnimationEnabled(z10);
    }

    public void setControllerAutoShow(boolean z10) {
        this.f20942D = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.f20943E = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20944F = z10;
        a0();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(C2382d.InterfaceC0238d interfaceC0238d) {
        C1466a.i(this.f20957l);
        this.f20957l.setOnFullScreenModeChangedListener(interfaceC0238d);
    }

    public void setControllerShowTimeoutMs(int i10) {
        C1466a.i(this.f20957l);
        this.f20941C = i10;
        if (this.f20957l.c0()) {
            U();
        }
    }

    public void setControllerVisibilityListener(d dVar) {
        this.f20966u = dVar;
        if (dVar != null) {
            setControllerVisibilityListener((C2382d.m) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C1466a.g(this.f20956k != null);
        this.f20940B = charSequence;
        c0();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f20970y != drawable) {
            this.f20970y = drawable;
            d0(false);
        }
    }

    public void setErrorMessageProvider(J0.o<? super PlaybackException> oVar) {
        if (oVar != null) {
            c0();
        }
    }

    public void setFullscreenButtonClickListener(e eVar) {
        C1466a.i(this.f20957l);
        this.f20957l.setOnFullScreenModeChangedListener(this.f20946a);
    }

    public void setImageDisplayMode(int i10) {
        C1466a.g(this.f20952g != null);
        if (this.f20969x != i10) {
            this.f20969x = i10;
            e0();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.f20939A != z10) {
            this.f20939A = z10;
            d0(false);
        }
    }

    public void setPlayer(J0.A a10) {
        C1466a.g(Looper.myLooper() == Looper.getMainLooper());
        C1466a.a(a10 == null || a10.p0() == Looper.getMainLooper());
        J0.A a11 = this.f20964s;
        if (a11 == a10) {
            return;
        }
        if (a11 != null) {
            a11.m0(this.f20946a);
            if (a11.j0(27)) {
                View view = this.f20949d;
                if (view instanceof TextureView) {
                    a11.A0((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    a11.K0((SurfaceView) view);
                }
            }
            z(a11);
        }
        SubtitleView subtitleView = this.f20954i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f20964s = a10;
        if (g0()) {
            this.f20957l.setPlayer(a10);
        }
        Z();
        c0();
        d0(true);
        if (a10 == null) {
            I();
            return;
        }
        if (a10.j0(27)) {
            View view2 = this.f20949d;
            if (view2 instanceof TextureView) {
                a10.s0((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                a10.b0((SurfaceView) view2);
            }
            if (!a10.j0(30) || a10.e0().d(2)) {
                Y();
            }
        }
        if (this.f20954i != null && a10.j0(28)) {
            this.f20954i.setCues(a10.g0().f5149a);
        }
        a10.h0(this.f20946a);
        setImageOutput(a10);
        N(false);
    }

    public void setRepeatToggleModes(int i10) {
        C1466a.i(this.f20957l);
        this.f20957l.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        C1466a.i(this.f20947b);
        this.f20947b.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.f20971z != i10) {
            this.f20971z = i10;
            Z();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowFastForwardButton(z10);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowNextButton(z10);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowPlayButtonIfPlaybackIsSuppressed(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowShuffleButton(z10);
    }

    public void setShowSubtitleButton(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowSubtitleButton(z10);
    }

    public void setShowVrButton(boolean z10) {
        C1466a.i(this.f20957l);
        this.f20957l.setShowVrButton(z10);
    }

    public void setShutterBackgroundColor(int i10) {
        View view = this.f20948c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    @Deprecated
    public void setUseArtwork(boolean z10) {
        setArtworkDisplayMode(!z10 ? 1 : 0);
    }

    public void setUseController(boolean z10) {
        boolean z11 = true;
        C1466a.g((z10 && this.f20957l == null) ? false : true);
        if (!z10 && !hasOnClickListeners()) {
            z11 = false;
        }
        setClickable(z11);
        if (this.f20965t == z10) {
            return;
        }
        this.f20965t = z10;
        if (g0()) {
            this.f20957l.setPlayer(this.f20964s);
        } else {
            C2382d c2382d = this.f20957l;
            if (c2382d != null) {
                c2382d.Y();
                this.f20957l.setPlayer(null);
            }
        }
        a0();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f20949d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z14;
        boolean z15;
        a aVar;
        boolean z16;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i20;
        super(context, attributeSet, i10);
        c cVar = new c();
        this.f20946a = cVar;
        this.f20960o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f20947b = null;
            this.f20948c = null;
            this.f20949d = null;
            this.f20950e = false;
            this.f20951f = null;
            this.f20952g = null;
            this.f20953h = null;
            this.f20954i = null;
            this.f20955j = null;
            this.f20956k = null;
            this.f20957l = null;
            this.f20958m = null;
            this.f20959n = null;
            this.f20961p = null;
            this.f20962q = null;
            this.f20963r = null;
            ImageView imageView = new ImageView(context);
            if (M0.G.f7399a >= 23) {
                C(context, getResources(), imageView);
            } else {
                B(context, getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i21 = R$layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PlayerView, i10, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.PlayerView_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(R$styleable.PlayerView_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerView_player_layout_id, i21);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_artwork, true);
                int i22 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_artwork_display_mode, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PlayerView_default_artwork, 0);
                int i23 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_image_display_mode, 0);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_controller, true);
                int i24 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_surface_type, 1);
                int i25 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_resize_mode, 0);
                i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.PlayerView_show_timeout, 5000);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_on_touch, true);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_auto_show, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.PlayerView_show_buffering, 0);
                this.f20939A = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_keep_content_on_player_reset, this.f20939A);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i14 = resourceId2;
                z11 = z19;
                z14 = zHasValue;
                i15 = i25;
                z13 = z21;
                i12 = resourceId;
                z10 = z18;
                z12 = z20;
                z15 = z17;
                i17 = i23;
                i19 = i22;
                i18 = color;
                i16 = i24;
                i13 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i11 = 5000;
            i12 = i21;
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 1;
            i17 = 0;
            i18 = 0;
            i19 = 1;
            z14 = false;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i12, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R$id.exo_content_frame);
        this.f20947b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            S(aspectRatioFrameLayout, i15);
        }
        View viewFindViewById = findViewById(R$id.exo_shutter);
        this.f20948c = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i18);
        }
        if (aspectRatioFrameLayout != null && i16 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i16 == 2) {
                this.f20949d = new TextureView(context);
            } else {
                if (i16 == 3) {
                    try {
                        int i26 = p029c1.l.f23052m;
                        this.f20949d = (View) p029c1.l.class.getConstructor(Context.class).newInstance(context);
                        z16 = true;
                    } catch (Exception e10) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                    }
                } else if (i16 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (M0.G.f7399a >= 34) {
                        b.a(surfaceView);
                    }
                    this.f20949d = surfaceView;
                } else {
                    try {
                        int i27 = p016b1.f.f22520b;
                        this.f20949d = (View) p016b1.f.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e11) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                    }
                }
                this.f20949d.setLayoutParams(layoutParams);
                this.f20949d.setOnClickListener(cVar);
                this.f20949d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f20949d, 0);
                aVar = null;
            }
            z16 = false;
            this.f20949d.setLayoutParams(layoutParams);
            this.f20949d.setOnClickListener(cVar);
            this.f20949d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f20949d, 0);
            aVar = null;
        } else {
            aVar = null;
            this.f20949d = null;
            z16 = false;
        }
        this.f20950e = z16;
        this.f20951f = M0.G.f7399a == 34 ? new f() : null;
        this.f20958m = (FrameLayout) findViewById(R$id.exo_ad_overlay);
        this.f20959n = (FrameLayout) findViewById(R$id.exo_overlay);
        this.f20952g = (ImageView) findViewById(R$id.exo_image);
        this.f20969x = i17;
        try {
            cls = ExoPlayer.class;
            ImageOutput imageOutput = ImageOutput.f20097a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: M1.h
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return PlayerView.b(this.f7498a, obj, method2, objArr);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.f20961p = cls;
        this.f20962q = method;
        this.f20963r = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(R$id.exo_artwork);
        this.f20953h = imageView2;
        this.f20968w = (!z15 || i19 == 0 || imageView2 == null) ? 0 : i19;
        if (i14 != 0) {
            this.f20970y = androidx.core.content.a.e(getContext(), i14);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R$id.exo_subtitles);
        this.f20954i = subtitleView;
        if (subtitleView != null) {
            subtitleView.d();
            subtitleView.e();
        }
        View viewFindViewById2 = findViewById(R$id.exo_buffering);
        this.f20955j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f20971z = i13;
        TextView textView = (TextView) findViewById(R$id.exo_error_message);
        this.f20956k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C2382d c2382d = (C2382d) findViewById(R$id.exo_controller);
        View viewFindViewById3 = findViewById(R$id.exo_controller_placeholder);
        if (c2382d != null) {
            this.f20957l = c2382d;
            i20 = 0;
        } else if (viewFindViewById3 != null) {
            i20 = 0;
            C2382d c2382d2 = new C2382d(context, null, 0, attributeSet);
            this.f20957l = c2382d2;
            c2382d2.setId(R$id.exo_controller);
            c2382d2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(c2382d2, iIndexOfChild);
        } else {
            i20 = 0;
            this.f20957l = null;
        }
        C2382d c2382d3 = this.f20957l;
        this.f20941C = c2382d3 != null ? i11 : i20;
        this.f20944F = z11;
        this.f20942D = z12;
        this.f20943E = z13;
        this.f20965t = (!z10 || c2382d3 == null) ? i20 : 1;
        if (c2382d3 != null) {
            c2382d3.Z();
            this.f20957l.S(this.f20946a);
        }
        if (z10) {
            setClickable(true);
        }
        a0();
    }

    @Deprecated
    public void setControllerVisibilityListener(C2382d.m mVar) {
        C1466a.i(this.f20957l);
        C2382d.m mVar2 = this.f20967v;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.f20957l.j0(mVar2);
        }
        this.f20967v = mVar;
        if (mVar != null) {
            this.f20957l.S(mVar);
            setControllerVisibilityListener((d) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SurfaceSyncGroup f20975a;

        private f() {
        }

        public static /* synthetic */ void a(f fVar, SurfaceView surfaceView, Runnable runnable) {
            fVar.getClass();
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupA = M1.m.a("exo-sync-b-334901521");
            fVar.f20975a = surfaceSyncGroupA;
            C1466a.g(surfaceSyncGroupA.add(rootSurfaceControl, new Runnable() { // from class: androidx.media3.ui.y
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.b();
                }
            }));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(new SurfaceControl.Transaction());
        }

        public void c() {
            SurfaceSyncGroup surfaceSyncGroup = this.f20975a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.f20975a = null;
            }
        }

        public void d(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: androidx.media3.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.a(this.f21210a, surfaceView, runnable);
                }
            });
        }

        public static /* synthetic */ void b() {
        }
    }
}
