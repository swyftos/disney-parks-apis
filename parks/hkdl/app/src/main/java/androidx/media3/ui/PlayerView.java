package androidx.media3.ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.video.VideoDecoderGLSurfaceView;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.ui.PlayerView;
import com.google.common.collect.j0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import x5.h0;
import x5.m0;
import x5.n0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class PlayerView extends FrameLayout {
    private boolean A;
    private CharSequence B;
    private int C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private final c a;
    private final AspectRatioFrameLayout b;
    private final View c;
    private final View d;
    private final boolean e;
    private final f f;
    private final ImageView g;
    private final ImageView h;
    private final SubtitleView i;
    private final View j;
    private final TextView k;
    private final PlayerControlView l;
    private final FrameLayout m;
    private final FrameLayout n;
    private final Handler o;
    private final Class<?> p;
    private final Method q;
    private final Object r;
    private x5.z s;
    private boolean t;
    private d u;
    private PlayerControlView.m v;
    private int w;
    private int x;
    private Drawable y;
    private int z;

    private static class b {
        public static void a(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    private final class c implements x5.z.d, View.OnClickListener, PlayerControlView.m, PlayerControlView.d {
        private final x5.d0.b a = new x5.d0.b();
        private Object b;

        public c() {
        }

        @Override // androidx.media3.ui.PlayerControlView.d
        public void a(boolean z) {
            PlayerView.p(PlayerView.this);
        }

        @Override // androidx.media3.ui.PlayerControlView.m
        public void m(int i) {
            PlayerView.this.X();
            if (PlayerView.this.u != null) {
                PlayerView.this.u.a(i);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.U();
        }

        public void onCues(y5.c cVar) {
            if (PlayerView.this.i != null) {
                PlayerView.this.i.setCues(cVar.a);
            }
        }

        public void onPlayWhenReadyChanged(boolean z, int i) {
            PlayerView.this.W();
            PlayerView.this.Y();
        }

        public void onPlaybackStateChanged(int i) {
            PlayerView.this.W();
            PlayerView.this.Z();
            PlayerView.this.Y();
        }

        public void onPositionDiscontinuity(x5.z.e eVar, x5.z.e eVar2, int i) {
            if (PlayerView.this.J() && PlayerView.this.E) {
                PlayerView.this.F();
            }
        }

        public void onRenderedFirstFrame() {
            if (PlayerView.this.c != null) {
                PlayerView.this.c.setVisibility(4);
                if (PlayerView.this.B()) {
                    PlayerView.this.G();
                } else {
                    PlayerView.this.D();
                }
            }
        }

        public void onSurfaceSizeChanged(int i, int i2) {
            if (Build.VERSION.SDK_INT == 34 && (PlayerView.this.d instanceof SurfaceView) && PlayerView.this.G) {
                f fVar = (f) com.google.common.base.p.s(PlayerView.this.f);
                Handler handler = PlayerView.this.o;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.d;
                final PlayerView playerView = PlayerView.this;
                fVar.d(handler, surfaceView, new Runnable() { // from class: o8.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        public void onTracksChanged(h0 h0Var) {
            x5.z zVar = (x5.z) com.google.common.base.p.s(PlayerView.this.s);
            x5.d0 d0VarT = zVar.p(17) ? zVar.T() : x5.d0.a;
            if (d0VarT.q()) {
                this.b = null;
            } else if (!zVar.p(30) || zVar.m().b()) {
                Object obj = this.b;
                if (obj != null) {
                    int iB = d0VarT.b(obj);
                    if (iB != -1) {
                        if (zVar.j0() == d0VarT.f(iB, this.a).c) {
                            return;
                        }
                    }
                    this.b = null;
                }
            } else {
                this.b = d0VarT.g(zVar.w(), this.a, true).b;
            }
            PlayerView.this.a0(false);
        }

        public void onVideoSizeChanged(m0 m0Var) {
            if (m0Var.equals(m0.e) || PlayerView.this.s == null || PlayerView.this.s.i0() == 1) {
                return;
            }
            PlayerView.this.V();
        }
    }

    public interface d {
        void a(int i);
    }

    public interface e {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f {
        SurfaceSyncGroup a;

        private f() {
        }

        public static /* synthetic */ void a(f fVar, SurfaceView surfaceView, Runnable runnable) {
            fVar.getClass();
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupA = o8.k.a("exo-sync-b-334901521");
            fVar.a = surfaceSyncGroupA;
            com.google.common.base.p.y(surfaceSyncGroupA.add(rootSurfaceControl, new Runnable() { // from class: androidx.media3.ui.w
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.b();
                }
            }));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(new SurfaceControl.Transaction());
        }

        public static /* synthetic */ void b() {
        }

        public void c() {
            SurfaceSyncGroup surfaceSyncGroup = this.a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.a = null;
            }
        }

        public void d(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: androidx.media3.ui.v
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.f.a(this.a, surfaceView, runnable);
                }
            });
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B() {
        x5.z zVar = this.s;
        return zVar != null && this.r != null && zVar.p(30) && zVar.m().c(4);
    }

    private boolean C() {
        x5.z zVar = this.s;
        return zVar != null && zVar.p(30) && zVar.m().c(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        G();
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    private void E() {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.h.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean H(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    private boolean I() {
        Drawable drawable;
        ImageView imageView = this.g;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J() {
        x5.z zVar = this.s;
        return zVar != null && zVar.p(16) && this.s.h() && this.s.r();
    }

    private void K(boolean z) {
        if (!(J() && this.E) && d0()) {
            boolean z2 = this.l.k0() && this.l.getShowTimeoutMs() <= 0;
            boolean zQ = Q();
            if (z || z2 || zQ) {
                S(zQ);
            }
        }
    }

    private void M(final Bitmap bitmap) {
        this.o.post(new Runnable() { // from class: o8.i
            @Override // java.lang.Runnable
            public final void run() {
                PlayerView.a(this.a, bitmap);
            }
        });
    }

    private boolean N(x5.z zVar) {
        byte[] bArr;
        if (zVar == null || !zVar.p(18) || (bArr = zVar.p0().i) == null) {
            return false;
        }
        return O(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private boolean O(Drawable drawable) {
        if (this.h != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.w == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                L(this.b, width);
                this.h.setScaleType(scaleType);
                this.h.setImageDrawable(drawable);
                this.h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void P(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    private boolean Q() {
        x5.z zVar = this.s;
        if (zVar == null) {
            return true;
        }
        int iI0 = zVar.i0();
        if (!this.D) {
            return false;
        }
        if (this.s.p(17) && this.s.T().q()) {
            return false;
        }
        return iI0 == 1 || iI0 == 4 || !((x5.z) com.google.common.base.p.s(this.s)).r();
    }

    private void S(boolean z) {
        if (d0()) {
            this.l.setShowTimeoutMs(z ? 0 : this.C);
            this.l.v0();
        }
    }

    private void T() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(0);
            b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (!d0() || this.s == null) {
            return;
        }
        if (!this.l.k0()) {
            K(true);
        } else if (this.F) {
            this.l.e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        x5.z zVar = this.s;
        m0 m0VarA0 = zVar != null ? zVar.a0() : m0.e;
        int i = m0VarA0.a;
        int i2 = m0VarA0.b;
        L(this.b, this.e ? 0.0f : (i2 == 0 || i == 0) ? 0.0f : (i * m0VarA0.d) / i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public void W() {
        boolean z;
        if (this.j != null) {
            x5.z zVar = this.s;
            if (zVar == null || zVar.i0() != 2) {
                z = false;
            } else {
                int i = this.z;
                z = true;
                if (i != 2 && (i != 1 || !this.s.r())) {
                    z = false;
                }
            }
            this.j.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        PlayerControlView playerControlView = this.l;
        if (playerControlView == null || !this.t) {
            setContentDescription(null);
        } else if (playerControlView.k0()) {
            setContentDescription(this.F ? getResources().getString(o8.u.e) : null);
        } else {
            setContentDescription(getResources().getString(o8.u.l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (J() && this.E) {
            F();
        } else {
            K(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        TextView textView = this.k;
        if (textView != null) {
            CharSequence charSequence = this.B;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.k.setVisibility(0);
            } else {
                x5.z zVar = this.s;
                if (zVar != null) {
                    zVar.a();
                }
                this.k.setVisibility(8);
            }
        }
    }

    public static /* synthetic */ void a(PlayerView playerView, Bitmap bitmap) {
        playerView.getClass();
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        if (playerView.C()) {
            return;
        }
        playerView.T();
        playerView.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(boolean z) {
        x5.z zVar = this.s;
        boolean z2 = false;
        boolean z3 = (zVar == null || !zVar.p(30) || zVar.m().b()) ? false : true;
        if (!this.A && (!z3 || z)) {
            E();
            y();
            D();
        }
        if (z3) {
            boolean zC = C();
            boolean zB = B();
            if (!zC && !zB) {
                y();
                D();
            }
            View view = this.c;
            if (view != null && view.getVisibility() == 4 && I()) {
                z2 = true;
            }
            if (zB && !zC && z2) {
                y();
                T();
            } else if (zC && !zB && z2) {
                D();
            }
            if (zC || zB || !c0() || !(N(zVar) || O(this.y))) {
                E();
            }
        }
    }

    public static /* synthetic */ Object b(PlayerView playerView, Object obj, Method method, Object[] objArr) {
        playerView.getClass();
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        playerView.M((Bitmap) objArr[1]);
        return null;
    }

    private void b0() {
        Drawable drawable;
        ImageView imageView = this.g;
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
        if (this.x == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.g.getVisibility() == 0) {
            L(this.b, width);
        }
        this.g.setScaleType(scaleType);
    }

    private boolean c0() {
        if (this.w == 0) {
            return false;
        }
        com.google.common.base.p.s(this.h);
        return true;
    }

    private boolean d0() {
        if (!this.t) {
            return false;
        }
        com.google.common.base.p.s(this.l);
        return true;
    }

    static /* synthetic */ e p(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        b0();
    }

    private void setImageOutput(x5.z zVar) {
        Class<?> cls = this.p;
        if (cls == null || !cls.isAssignableFrom(zVar.getClass())) {
            return;
        }
        try {
            ((Method) com.google.common.base.p.s(this.q)).invoke(zVar, com.google.common.base.p.s(this.r));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void x(x5.z zVar) {
        Class<?> cls = this.p;
        if (cls == null || !cls.isAssignableFrom(zVar.getClass())) {
            return;
        }
        try {
            ((Method) com.google.common.base.p.s(this.q)).invoke(zVar, null);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void y() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void z(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(t0.b0(context, resources, o8.o.a));
        imageView.setBackgroundColor(resources.getColor(o8.m.a, null));
    }

    public boolean A(KeyEvent keyEvent) {
        return d0() && this.l.a0(keyEvent);
    }

    public void F() {
        PlayerControlView playerControlView = this.l;
        if (playerControlView != null) {
            playerControlView.e0();
        }
    }

    protected void L(AspectRatioFrameLayout aspectRatioFrameLayout, float f2) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    public void R() {
        S(Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        f fVar;
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT == 34 && (fVar = this.f) != null && this.G) {
            fVar.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        x5.z zVar = this.s;
        if (zVar != null && zVar.p(16) && this.s.h()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zH = H(keyEvent.getKeyCode());
        if (zH && d0() && !this.l.k0()) {
            K(true);
            return true;
        }
        if (A(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            K(true);
            return true;
        }
        if (zH && d0()) {
            K(true);
        }
        return false;
    }

    public List<x5.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            arrayList.add(new x5.a.a(frameLayout, 4).b("Transparent overlay does not impact viewability").a());
        }
        PlayerControlView playerControlView = this.l;
        if (playerControlView != null) {
            arrayList.add(new x5.a.a(playerControlView, 1).a());
        }
        return j0.q(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) com.google.common.base.p.t(this.m, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.w;
    }

    public boolean getControllerAutoShow() {
        return this.D;
    }

    public boolean getControllerHideOnTouch() {
        return this.F;
    }

    public int getControllerShowTimeoutMs() {
        return this.C;
    }

    public Drawable getDefaultArtwork() {
        return this.y;
    }

    public int getImageDisplayMode() {
        return this.x;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.n;
    }

    public x5.z getPlayer() {
        return this.s;
    }

    public int getResizeMode() {
        com.google.common.base.p.s(this.b);
        return this.b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.i;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.w != 0;
    }

    public boolean getUseController() {
        return this.t;
    }

    public View getVideoSurfaceView() {
        return this.d;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!d0() || this.s == null) {
            return false;
        }
        K(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        U();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i) {
        com.google.common.base.p.y(i == 0 || this.h != null);
        if (this.w != i) {
            this.w = i;
            a0(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        com.google.common.base.p.s(this.b);
        this.b.setAspectRatioListener(bVar);
    }

    public void setControllerAnimationEnabled(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setAnimationEnabled(z);
    }

    public void setControllerAutoShow(boolean z) {
        this.D = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.E = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        com.google.common.base.p.s(this.l);
        this.F = z;
        X();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(PlayerControlView.d dVar) {
        com.google.common.base.p.s(this.l);
        this.l.setOnFullScreenModeChangedListener(dVar);
    }

    public void setControllerShowTimeoutMs(int i) {
        com.google.common.base.p.s(this.l);
        this.C = i;
        if (this.l.k0()) {
            R();
        }
    }

    public void setControllerVisibilityListener(d dVar) {
        this.u = dVar;
        if (dVar != null) {
            setControllerVisibilityListener((PlayerControlView.m) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        com.google.common.base.p.y(this.k != null);
        this.B = charSequence;
        Z();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.y != drawable) {
            this.y = drawable;
            a0(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z) {
        this.G = z;
    }

    public void setErrorMessageProvider(x5.l<? super x5.x> lVar) {
        if (lVar != null) {
            Z();
        }
    }

    public void setFullscreenButtonClickListener(e eVar) {
        com.google.common.base.p.s(this.l);
        this.l.setOnFullScreenModeChangedListener(this.a);
    }

    public void setFullscreenButtonState(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.B0(z);
    }

    public void setImageDisplayMode(int i) {
        com.google.common.base.p.y(this.g != null);
        if (this.x != i) {
            this.x = i;
            b0();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.A != z) {
            this.A = z;
            a0(false);
        }
    }

    public void setMediaRouteButtonViewProvider(n0 n0Var) {
        com.google.common.base.p.s(this.l);
        this.l.setMediaRouteButtonViewProvider(n0Var);
    }

    public void setPlayer(x5.z zVar) {
        com.google.common.base.p.y(Looper.myLooper() == Looper.getMainLooper());
        com.google.common.base.p.d(zVar == null || zVar.U() == Looper.getMainLooper());
        x5.z zVar2 = this.s;
        if (zVar2 == zVar) {
            return;
        }
        if (zVar2 != null) {
            zVar2.J(this.a);
            if (zVar2.p(27)) {
                View view = this.d;
                if (view instanceof TextureView) {
                    zVar2.x((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    zVar2.l0((SurfaceView) view);
                }
            }
            x(zVar2);
        }
        SubtitleView subtitleView = this.i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.s = zVar;
        if (d0()) {
            this.l.setPlayer(zVar);
        }
        W();
        Z();
        a0(true);
        if (zVar == null) {
            F();
            return;
        }
        if (zVar.p(27)) {
            View view2 = this.d;
            if (view2 instanceof TextureView) {
                zVar.W((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                zVar.l((SurfaceView) view2);
            }
            if (!zVar.p(30) || zVar.m().d(2)) {
                V();
            }
        }
        if (this.i != null && zVar.p(28)) {
            this.i.setCues(zVar.P().a);
        }
        zVar.e0(this.a);
        setImageOutput(zVar);
        K(false);
    }

    public void setRepeatToggleModes(int i) {
        com.google.common.base.p.s(this.l);
        this.l.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        com.google.common.base.p.s(this.b);
        this.b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.z != i) {
            this.z = i;
            W();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowFastForwardButton(z);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowNextButton(z);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    public void setShowPreviousButton(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        com.google.common.base.p.s(this.l);
        this.l.setTimeBarScrubbingEnabled(z);
    }

    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        com.google.common.base.p.y((z && this.l == null) ? false : true);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.t == z) {
            return;
        }
        this.t = z;
        if (d0()) {
            this.l.setPlayer(this.s);
        } else {
            PlayerControlView playerControlView = this.l;
            if (playerControlView != null) {
                playerControlView.e0();
                this.l.setPlayer(null);
            }
        }
        X();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z5;
        boolean z10;
        a aVar;
        boolean z11;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i15;
        super(context, attributeSet, i);
        c cVar = new c();
        this.a = cVar;
        this.o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = false;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
            this.p = null;
            this.q = null;
            this.r = null;
            ImageView imageView = new ImageView(context);
            z(context, getResources(), imageView);
            addView(imageView);
            return;
        }
        int i16 = o8.s.c;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, o8.w.W, i, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(o8.w.i0);
                int color = typedArrayObtainStyledAttributes.getColor(o8.w.i0, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(o8.w.e0, i16);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(o8.w.k0, true);
                int i17 = typedArrayObtainStyledAttributes.getInt(o8.w.X, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(o8.w.Z, 0);
                int i18 = typedArrayObtainStyledAttributes.getInt(o8.w.c0, 0);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(o8.w.l0, true);
                int i19 = typedArrayObtainStyledAttributes.getInt(o8.w.j0, 1);
                int i20 = typedArrayObtainStyledAttributes.getInt(o8.w.f0, 0);
                i2 = typedArrayObtainStyledAttributes.getInt(o8.w.h0, 5000);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(o8.w.b0, true);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(o8.w.Y, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(o8.w.g0, 0);
                this.A = typedArrayObtainStyledAttributes.getBoolean(o8.w.d0, this.A);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(o8.w.a0, true);
                typedArrayObtainStyledAttributes.recycle();
                i5 = resourceId2;
                z2 = z14;
                z5 = zHasValue;
                i10 = i20;
                z4 = z16;
                i3 = resourceId;
                z = z13;
                z3 = z15;
                z10 = z12;
                i12 = i18;
                i14 = i17;
                i13 = color;
                i11 = i19;
                i4 = integer;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            i2 = 5000;
            i3 = i16;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i4 = 0;
            i5 = 0;
            i10 = 0;
            i11 = 1;
            i12 = 0;
            i13 = 0;
            i14 = 1;
            z5 = false;
            z10 = true;
        }
        LayoutInflater.from(context).inflate(i3, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(o8.q.i);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            P(aspectRatioFrameLayout, i10);
        }
        View viewFindViewById = findViewById(o8.q.O);
        this.c = viewFindViewById;
        if (viewFindViewById != null && z5) {
            viewFindViewById.setBackgroundColor(i13);
        }
        if (aspectRatioFrameLayout == null || i11 == 0) {
            aVar = null;
            this.d = null;
            z11 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i11 != 2) {
                if (i11 == 3) {
                    try {
                        int i21 = SphericalGLSurfaceView.m;
                        this.d = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                        z11 = true;
                    } catch (Exception e2) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e2);
                    }
                } else if (i11 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (Build.VERSION.SDK_INT >= 34) {
                        b.a(surfaceView);
                    }
                    this.d = surfaceView;
                } else {
                    try {
                        int i22 = VideoDecoderGLSurfaceView.b;
                        this.d = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e3) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e3);
                    }
                }
                this.d.setLayoutParams(layoutParams);
                this.d.setOnClickListener(cVar);
                this.d.setClickable(false);
                aspectRatioFrameLayout.addView(this.d, 0);
                aVar = null;
            } else {
                this.d = new TextureView(context);
            }
            z11 = false;
            this.d.setLayoutParams(layoutParams);
            this.d.setOnClickListener(cVar);
            this.d.setClickable(false);
            aspectRatioFrameLayout.addView(this.d, 0);
            aVar = null;
        }
        this.e = z11;
        this.f = Build.VERSION.SDK_INT == 34 ? new f() : null;
        this.m = (FrameLayout) findViewById(o8.q.a);
        this.n = (FrameLayout) findViewById(o8.q.C);
        this.g = (ImageView) findViewById(o8.q.u);
        this.x = i12;
        try {
            cls = ExoPlayer.class;
            int i23 = ExoPlayer.a;
            ImageOutput imageOutput = ImageOutput.a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: o8.h
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return PlayerView.b(this.a, obj, method2, objArr);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.p = cls;
        this.q = method;
        this.r = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(o8.q.b);
        this.h = imageView2;
        this.w = (!z10 || i14 == 0 || imageView2 == null) ? 0 : i14;
        if (i5 != 0) {
            this.y = androidx.core.content.a.getDrawable(getContext(), i5);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(o8.q.R);
        this.i = subtitleView;
        if (subtitleView != null) {
            subtitleView.e();
            subtitleView.f();
        }
        View viewFindViewById2 = findViewById(o8.q.f);
        this.j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.z = i4;
        TextView textView = (TextView) findViewById(o8.q.n);
        this.k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(o8.q.j);
        View viewFindViewById3 = findViewById(o8.q.k);
        if (playerControlView != null) {
            this.l = playerControlView;
            i15 = 0;
        } else if (viewFindViewById3 != null) {
            i15 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.l = playerControlView2;
            playerControlView2.setId(o8.q.j);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i15 = 0;
            this.l = null;
        }
        PlayerControlView playerControlView3 = this.l;
        this.C = playerControlView3 != null ? i2 : i15;
        this.F = z2;
        this.D = z3;
        this.E = z4;
        this.t = (!z || playerControlView3 == null) ? i15 : 1;
        if (playerControlView3 != null) {
            playerControlView3.f0();
            this.l.Y(this.a);
        }
        if (z) {
            setClickable(true);
        }
        X();
    }

    @Deprecated
    public void setControllerVisibilityListener(PlayerControlView.m mVar) {
        com.google.common.base.p.s(this.l);
        PlayerControlView.m mVar2 = this.v;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.l.s0(mVar2);
        }
        this.v = mVar;
        if (mVar != null) {
            this.l.Y(mVar);
            setControllerVisibilityListener((d) null);
        }
    }
}
