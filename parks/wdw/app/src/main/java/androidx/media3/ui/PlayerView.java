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
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.google.common.collect.y0;
import e6.h0;
import e6.m0;
import e6.n0;
import h6.q0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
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
    private e6.z s;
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

    private final class c implements e6.z.d, View.OnClickListener, PlayerControlView.m, PlayerControlView.d {
        private final e6.d0.b a = new e6.d0.b();
        private Object b;

        public c() {
        }

        @Override // androidx.media3.ui.PlayerControlView.d
        public void i(boolean z) {
            PlayerView.p(PlayerView.this);
        }

        @Override // androidx.media3.ui.PlayerControlView.m
        public void k(int i) {
            PlayerView.this.X();
            if (PlayerView.this.u != null) {
                PlayerView.this.u.a(i);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.U();
        }

        @Override // e6.z.d
        public void onCues(g6.c cVar) {
            if (PlayerView.this.i != null) {
                PlayerView.this.i.setCues(cVar.a);
            }
        }

        @Override // e6.z.d
        public void onPlayWhenReadyChanged(boolean z, int i) {
            PlayerView.this.W();
            PlayerView.this.Y();
        }

        @Override // e6.z.d
        public void onPlaybackStateChanged(int i) {
            PlayerView.this.W();
            PlayerView.this.Z();
            PlayerView.this.Y();
        }

        @Override // e6.z.d
        public void onPositionDiscontinuity(e6.z.e eVar, e6.z.e eVar2, int i) {
            if (PlayerView.this.J() && PlayerView.this.E) {
                PlayerView.this.F();
            }
        }

        @Override // e6.z.d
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

        @Override // e6.z.d
        public void onSurfaceSizeChanged(int i, int i2) {
            if (Build.VERSION.SDK_INT == 34 && (PlayerView.this.d instanceof SurfaceView) && PlayerView.this.G) {
                f fVar = (f) com.google.common.base.s.s(PlayerView.this.f);
                Handler handler = PlayerView.this.o;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.d;
                final PlayerView playerView = PlayerView.this;
                fVar.d(handler, surfaceView, new Runnable() { // from class: t8.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        @Override // e6.z.d
        public void onTracksChanged(h0 h0Var) {
            e6.z zVar = (e6.z) com.google.common.base.s.s(PlayerView.this.s);
            e6.d0 currentTimeline = zVar.isCommandAvailable(17) ? zVar.getCurrentTimeline() : e6.d0.a;
            if (currentTimeline.q()) {
                this.b = null;
            } else if (!zVar.isCommandAvailable(30) || zVar.d().b()) {
                Object obj = this.b;
                if (obj != null) {
                    int iB = currentTimeline.b(obj);
                    if (iB != -1) {
                        if (zVar.getCurrentMediaItemIndex() == currentTimeline.f(iB, this.a).c) {
                            return;
                        }
                    }
                    this.b = null;
                }
            } else {
                this.b = currentTimeline.g(zVar.getCurrentPeriodIndex(), this.a, true).b;
            }
            PlayerView.this.a0(false);
        }

        @Override // e6.z.d
        public void onVideoSizeChanged(m0 m0Var) {
            if (m0Var.equals(m0.e) || PlayerView.this.s == null || PlayerView.this.s.getPlaybackState() == 1) {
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
            SurfaceSyncGroup surfaceSyncGroupA = t8.k.a("exo-sync-b-334901521");
            fVar.a = surfaceSyncGroupA;
            com.google.common.base.s.y(surfaceSyncGroupA.add(rootSurfaceControl, new Runnable() { // from class: androidx.media3.ui.w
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

    public PlayerView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B() {
        e6.z zVar = this.s;
        return zVar != null && this.r != null && zVar.isCommandAvailable(30) && zVar.d().c(4);
    }

    private boolean C() {
        e6.z zVar = this.s;
        return zVar != null && zVar.isCommandAvailable(30) && zVar.d().c(2);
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
        e6.z zVar = this.s;
        return zVar != null && zVar.isCommandAvailable(16) && this.s.isPlayingAd() && this.s.getPlayWhenReady();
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
        this.o.post(new Runnable() { // from class: t8.i
            @Override // java.lang.Runnable
            public final void run() {
                PlayerView.a(this.a, bitmap);
            }
        });
    }

    private boolean N(e6.z zVar) {
        byte[] bArr;
        if (zVar == null || !zVar.isCommandAvailable(18) || (bArr = zVar.getMediaMetadata().i) == null) {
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
        e6.z zVar = this.s;
        if (zVar == null) {
            return true;
        }
        int playbackState = zVar.getPlaybackState();
        if (!this.D) {
            return false;
        }
        if (this.s.isCommandAvailable(17) && this.s.getCurrentTimeline().q()) {
            return false;
        }
        return playbackState == 1 || playbackState == 4 || !((e6.z) com.google.common.base.s.s(this.s)).getPlayWhenReady();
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
        e6.z zVar = this.s;
        m0 videoSize = zVar != null ? zVar.getVideoSize() : m0.e;
        int i = videoSize.a;
        int i2 = videoSize.b;
        L(this.b, this.e ? 0.0f : (i2 == 0 || i == 0) ? 0.0f : (i * videoSize.d) / i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public void W() {
        boolean z;
        if (this.j != null) {
            e6.z zVar = this.s;
            if (zVar == null || zVar.getPlaybackState() != 2) {
                z = false;
            } else {
                int i = this.z;
                z = true;
                if (i != 2 && (i != 1 || !this.s.getPlayWhenReady())) {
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
            setContentDescription(this.F ? getResources().getString(t8.u.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(t8.u.exo_controls_show));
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
                e6.z zVar = this.s;
                if (zVar != null) {
                    zVar.getPlayerError();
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
        e6.z zVar = this.s;
        boolean z2 = false;
        boolean z3 = (zVar == null || !zVar.isCommandAvailable(30) || zVar.d().b()) ? false : true;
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
        com.google.common.base.s.s(this.h);
        return true;
    }

    private boolean d0() {
        if (!this.t) {
            return false;
        }
        com.google.common.base.s.s(this.l);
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

    private void setImageOutput(e6.z zVar) {
        Class<?> cls = this.p;
        if (cls == null || !cls.isAssignableFrom(zVar.getClass())) {
            return;
        }
        try {
            ((Method) com.google.common.base.s.s(this.q)).invoke(zVar, com.google.common.base.s.s(this.r));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void x(e6.z zVar) {
        Class<?> cls = this.p;
        if (cls == null || !cls.isAssignableFrom(zVar.getClass())) {
            return;
        }
        try {
            ((Method) com.google.common.base.s.s(this.q)).invoke(zVar, null);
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
        imageView.setImageDrawable(q0.b0(context, resources, t8.o.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(t8.m.exo_edit_mode_background_color, null));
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
        e6.z zVar = this.s;
        if (zVar != null && zVar.isCommandAvailable(16) && this.s.isPlayingAd()) {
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

    public List<e6.a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            arrayList.add(new e6.a.C0185a(frameLayout, 4).b("Transparent overlay does not impact viewability").a());
        }
        PlayerControlView playerControlView = this.l;
        if (playerControlView != null) {
            arrayList.add(new e6.a.C0185a(playerControlView, 1).a());
        }
        return y0.s(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) com.google.common.base.s.t(this.m, "exo_ad_overlay must be present for ad playback");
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

    public e6.z getPlayer() {
        return this.s;
    }

    public int getResizeMode() {
        com.google.common.base.s.s(this.b);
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
        com.google.common.base.s.y(i == 0 || this.h != null);
        if (this.w != i) {
            this.w = i;
            a0(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        com.google.common.base.s.s(this.b);
        this.b.setAspectRatioListener(bVar);
    }

    public void setControllerAnimationEnabled(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setAnimationEnabled(z);
    }

    public void setControllerAutoShow(boolean z) {
        this.D = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.E = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        com.google.common.base.s.s(this.l);
        this.F = z;
        X();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(PlayerControlView.d dVar) {
        com.google.common.base.s.s(this.l);
        this.l.setOnFullScreenModeChangedListener(dVar);
    }

    public void setControllerShowTimeoutMs(int i) {
        com.google.common.base.s.s(this.l);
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
        com.google.common.base.s.y(this.k != null);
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

    public void setErrorMessageProvider(e6.l<? super e6.x> lVar) {
        if (lVar != null) {
            Z();
        }
    }

    public void setFullscreenButtonClickListener(e eVar) {
        com.google.common.base.s.s(this.l);
        this.l.setOnFullScreenModeChangedListener(this.a);
    }

    public void setFullscreenButtonState(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.B0(z);
    }

    public void setImageDisplayMode(int i) {
        com.google.common.base.s.y(this.g != null);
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
        com.google.common.base.s.s(this.l);
        this.l.setMediaRouteButtonViewProvider(n0Var);
    }

    public void setPlayer(e6.z zVar) {
        com.google.common.base.s.y(Looper.myLooper() == Looper.getMainLooper());
        com.google.common.base.s.d(zVar == null || zVar.getApplicationLooper() == Looper.getMainLooper());
        e6.z zVar2 = this.s;
        if (zVar2 == zVar) {
            return;
        }
        if (zVar2 != null) {
            zVar2.f(this.a);
            if (zVar2.isCommandAvailable(27)) {
                View view = this.d;
                if (view instanceof TextureView) {
                    zVar2.clearVideoTextureView((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    zVar2.clearVideoSurfaceView((SurfaceView) view);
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
        if (zVar.isCommandAvailable(27)) {
            View view2 = this.d;
            if (view2 instanceof TextureView) {
                zVar.setVideoTextureView((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                zVar.setVideoSurfaceView((SurfaceView) view2);
            }
            if (!zVar.isCommandAvailable(30) || zVar.d().d(2)) {
                V();
            }
        }
        if (this.i != null && zVar.isCommandAvailable(28)) {
            this.i.setCues(zVar.getCurrentCues().a);
        }
        zVar.i(this.a);
        setImageOutput(zVar);
        K(false);
    }

    public void setRepeatToggleModes(int i) {
        com.google.common.base.s.s(this.l);
        this.l.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        com.google.common.base.s.s(this.b);
        this.b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.z != i) {
            this.z = i;
            W();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowFastForwardButton(z);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowNextButton(z);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    public void setShowPreviousButton(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        com.google.common.base.s.s(this.l);
        this.l.setTimeBarScrubbingEnabled(z);
    }

    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        com.google.common.base.s.y((z && this.l == null) ? false : true);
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

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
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
        boolean z10;
        boolean z11;
        a aVar;
        boolean z12;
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
        int i16 = t8.s.exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, t8.w.PlayerView, i, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(t8.w.PlayerView_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(t8.w.PlayerView_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerView_player_layout_id, i16);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerView_use_artwork, true);
                int i17 = typedArrayObtainStyledAttributes.getInt(t8.w.PlayerView_artwork_display_mode, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(t8.w.PlayerView_default_artwork, 0);
                int i18 = typedArrayObtainStyledAttributes.getInt(t8.w.PlayerView_image_display_mode, 0);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerView_use_controller, true);
                int i19 = typedArrayObtainStyledAttributes.getInt(t8.w.PlayerView_surface_type, 1);
                int i20 = typedArrayObtainStyledAttributes.getInt(t8.w.PlayerView_resize_mode, 0);
                i2 = typedArrayObtainStyledAttributes.getInt(t8.w.PlayerView_show_timeout, ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerView_hide_on_touch, true);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerView_auto_show, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(t8.w.PlayerView_show_buffering, 0);
                this.A = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerView_keep_content_on_player_reset, this.A);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(t8.w.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i5 = resourceId2;
                z2 = z15;
                z10 = zHasValue;
                i10 = i20;
                z4 = z17;
                i3 = resourceId;
                z = z14;
                z3 = z16;
                z11 = z13;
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
            z10 = false;
            z11 = true;
        }
        LayoutInflater.from(context).inflate(i3, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(t8.q.exo_content_frame);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            P(aspectRatioFrameLayout, i10);
        }
        View viewFindViewById = findViewById(t8.q.exo_shutter);
        this.c = viewFindViewById;
        if (viewFindViewById != null && z10) {
            viewFindViewById.setBackgroundColor(i13);
        }
        if (aspectRatioFrameLayout != null && i11 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i11 == 2) {
                this.d = new TextureView(context);
            } else {
                if (i11 == 3) {
                    try {
                        int i21 = SphericalGLSurfaceView.m;
                        this.d = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                        z12 = true;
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
            }
            z12 = false;
            this.d.setLayoutParams(layoutParams);
            this.d.setOnClickListener(cVar);
            this.d.setClickable(false);
            aspectRatioFrameLayout.addView(this.d, 0);
            aVar = null;
        } else {
            aVar = null;
            this.d = null;
            z12 = false;
        }
        this.e = z12;
        this.f = Build.VERSION.SDK_INT == 34 ? new f() : null;
        this.m = (FrameLayout) findViewById(t8.q.exo_ad_overlay);
        this.n = (FrameLayout) findViewById(t8.q.exo_overlay);
        this.g = (ImageView) findViewById(t8.q.exo_image);
        this.x = i12;
        try {
            cls = ExoPlayer.class;
            int i23 = ExoPlayer.a;
            ImageOutput imageOutput = ImageOutput.a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: t8.h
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
        ImageView imageView2 = (ImageView) findViewById(t8.q.exo_artwork);
        this.h = imageView2;
        this.w = (!z11 || i14 == 0 || imageView2 == null) ? 0 : i14;
        if (i5 != 0) {
            this.y = androidx.core.content.a.getDrawable(getContext(), i5);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(t8.q.exo_subtitles);
        this.i = subtitleView;
        if (subtitleView != null) {
            subtitleView.e();
            subtitleView.f();
        }
        View viewFindViewById2 = findViewById(t8.q.exo_buffering);
        this.j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.z = i4;
        TextView textView = (TextView) findViewById(t8.q.exo_error_message);
        this.k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(t8.q.exo_controller);
        View viewFindViewById3 = findViewById(t8.q.exo_controller_placeholder);
        if (playerControlView != null) {
            this.l = playerControlView;
            i15 = 0;
        } else if (viewFindViewById3 != null) {
            i15 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.l = playerControlView2;
            playerControlView2.setId(t8.q.exo_controller);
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
        com.google.common.base.s.s(this.l);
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
