package com.disney.wdpro.support.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public class AnimatedImageView extends FrameLayout {
    private static final int DEFAULT_DURATION_ANIMATION = 2000;
    private static final int DEFAULT_REPEATING_ANIMATION_COUNT = -1;
    private ImageView gifImageView;
    private LottieAnimationView lottieAnimationView;
    private int repeatCounter;
    private ImageView staticImageView;
    private CroppableVideoView videoView;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ long val$finalLottieDuration;
        final /* synthetic */ f val$options;

        a(f fVar, long j) {
            this.val$options = fVar;
            this.val$finalLottieDuration = j;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.val$options.showViewAfterAnimation) {
                AnimatedImageView.this.lottieAnimationView.setVisibility(8);
            }
            AnimatedImageView.this.k(this.val$options.e());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AnimatedImageView.this.m(this.val$options.e(), this.val$finalLottieDuration);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType;

        static {
            int[] iArr = new int[d.values().length];
            $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType = iArr;
            try {
                iArr[d.GIF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[d.LOTTIE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[d.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[d.STATIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[d.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static abstract class c {
        public void a() {
        }

        public void b() {
        }

        public void c(long j) {
        }

        public abstract boolean d(long j);

        public void e() {
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.disney.wdpro.support.views.AnimatedImageView$d, still in use, count: 1, list:
  (r0v0 com.disney.wdpro.support.views.AnimatedImageView$d) from 0x004e: INVOKE (r3v7 java.util.HashMap), ("json"), (r0v0 com.disney.wdpro.support.views.AnimatedImageView$d) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class d {
        LOTTIE,
        GIF,
        VIDEO,
        STATIC,
        UNKNOWN;

        private static final Map<String, d> fileTypes;
        private static final Pattern extensionPattern = Pattern.compile("\\.(\\w{3,4})($|\\?)", 2);

        static {
            HashMap map = new HashMap();
            fileTypes = map;
            map.put("gif", new d());
            map.put("json", new d());
            map.put("mp4", new d());
        }

        private d() {
            super(str, i);
        }

        public static d getFromUrl(String str) {
            if (!TextUtils.isEmpty(str)) {
                Matcher matcher = extensionPattern.matcher(str);
                if (matcher.find() && matcher.groupCount() >= 1) {
                    String lowerCase = matcher.group(1).toLowerCase();
                    Map<String, d> map = fileTypes;
                    if (map.containsKey(lowerCase)) {
                        return map.get(lowerCase);
                    }
                }
            }
            return UNKNOWN;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    private class e implements com.bumptech.glide.request.h<kh.c> {
        private final f options;

        class a extends androidx.vectordrawable.graphics.drawable.b {
            a() {
            }

            public void onAnimationEnd(Drawable drawable) {
                super.onAnimationEnd(drawable);
                AnimatedImageView.this.gifImageView.setVisibility(8);
                e eVar = e.this;
                AnimatedImageView.this.k(eVar.options.e());
            }
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(kh.c cVar, Object obj, ph.j<kh.c> jVar, xg.a aVar, boolean z) {
            c cVarE = this.options.e();
            if (cVarE != null && !cVarE.d(this.options.duration)) {
                return true;
            }
            cVar.o(AnimatedImageView.this.p(this.options));
            AnimatedImageView.this.l(this.options.e());
            cVar.l(new a());
            return false;
        }

        public boolean onLoadFailed(zg.q qVar, Object obj, ph.j<kh.c> jVar, boolean z) {
            AnimatedImageView.this.o(this.options.e());
            return false;
        }

        private e(f fVar) {
            this.options = fVar;
        }
    }

    public static class f {
        private c animatedImageViewListener;
        private boolean centerCrop;
        private boolean looping;
        private int placeholderImage;
        private boolean showViewAfterAnimation;
        private int duration = AnimatedImageView.DEFAULT_DURATION_ANIMATION;
        private int repeatCount = -1;

        public f d() {
            this.centerCrop = true;
            return this;
        }

        public c e() {
            return this.animatedImageViewListener;
        }

        public int f() {
            return this.placeholderImage;
        }

        public int g() {
            return this.repeatCount;
        }

        public boolean h() {
            return this.centerCrop;
        }

        public boolean i() {
            return this.looping;
        }

        public f j(int i) {
            if (i < -1) {
                throw new IllegalArgumentException("repeatCount must be greater than or equal to ValueAnimator.INFINITE");
            }
            this.repeatCount = i;
            return this;
        }

        public f k() {
            this.showViewAfterAnimation = true;
            return this;
        }

        public f l(int i) {
            this.duration = i;
            return this;
        }

        public f m(c cVar) {
            this.animatedImageViewListener = cVar;
            return this;
        }

        public f n(int i) {
            this.placeholderImage = i;
            return this;
        }
    }

    public AnimatedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void C(String str, f fVar) {
        if (str.startsWith("http") || str.startsWith("https")) {
            this.lottieAnimationView.setAnimationFromUrl(str);
        } else {
            try {
                this.lottieAnimationView.z(new JsonParser().parse(new FileReader(str)).toString(), (String) null);
            } catch (Exception unused) {
            }
        }
        long duration = this.lottieAnimationView.getDuration();
        if (duration > fVar.duration) {
            duration = fVar.duration;
        }
        c cVarE = fVar.e();
        if (cVarE == null || cVarE.d(duration)) {
            this.lottieAnimationView.setVisibility(0);
            this.lottieAnimationView.setRepeatCount(fVar.g());
            this.lottieAnimationView.u();
            this.lottieAnimationView.i(new a(fVar, duration));
        }
    }

    private boolean D(String str, final f fVar) {
        this.videoView.setVisibility(0);
        try {
            this.videoView.c(getContext(), Uri.parse(str));
            this.videoView.setLooping(E(fVar));
            this.videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.disney.wdpro.support.views.a
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    this.a.r(fVar, mediaPlayer);
                }
            });
            this.videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.disney.wdpro.support.views.b
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    return this.a.s(fVar, mediaPlayer, i, i2);
                }
            });
            this.videoView.setCenterCrop(fVar.h());
            this.videoView.b(new MediaPlayer.OnPreparedListener() { // from class: com.disney.wdpro.support.views.c
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.t(fVar, mediaPlayer);
                }
            });
            return true;
        } catch (Exception unused) {
            this.videoView.setVisibility(8);
            o(fVar.e());
            return false;
        }
    }

    private boolean E(f fVar) {
        return fVar.repeatCount == -1;
    }

    private boolean F(f fVar) {
        return this.repeatCounter < fVar.repeatCount;
    }

    private boolean G(f fVar) {
        if (E(fVar)) {
            return true;
        }
        boolean zF = F(fVar);
        if (zF) {
            this.repeatCounter++;
            return zF;
        }
        this.repeatCounter = 0;
        return zF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(c cVar) {
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(c cVar) {
        if (cVar != null) {
            cVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(c cVar, long j) {
        if (cVar != null) {
            cVar.c(j);
        }
    }

    private com.bumptech.glide.request.i n(f fVar) {
        com.bumptech.glide.request.i iVar = new com.bumptech.glide.request.i();
        if (fVar.f() != 0) {
            iVar.Y(fVar.f());
        }
        if (fVar.h()) {
            iVar.c();
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(c cVar) {
        if (cVar != null) {
            cVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int p(f fVar) {
        if (E(fVar)) {
            return -1;
        }
        return fVar.repeatCount + 1;
    }

    private void q() {
        if (isInEditMode()) {
            return;
        }
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(h80.i.animated_view_layout, (ViewGroup) this, true);
        this.staticImageView = (ImageView) findViewById(h80.g.animated_view_static_image_view);
        this.gifImageView = (ImageView) findViewById(h80.g.animated_view_gif_image_view);
        this.lottieAnimationView = findViewById(h80.g.animated_view_lottie_view);
        this.videoView = (CroppableVideoView) findViewById(h80.g.animated_view_video_view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(f fVar, MediaPlayer mediaPlayer) {
        if (!mediaPlayer.isLooping() && G(fVar)) {
            mediaPlayer.seekTo(0);
            mediaPlayer.start();
        }
        if (mediaPlayer.isPlaying()) {
            return;
        }
        this.videoView.setVisibility(8);
        k(fVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean s(f fVar, MediaPlayer mediaPlayer, int i, int i2) {
        this.videoView.setVisibility(8);
        o(fVar.e());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(f fVar, MediaPlayer mediaPlayer) {
        c cVarE = fVar.e();
        if (cVarE == null || cVarE.d(mediaPlayer.getDuration())) {
            mediaPlayer.setLooping(fVar.i());
            mediaPlayer.start();
            m(fVar.e(), mediaPlayer.getDuration());
        }
    }

    private void z(String str, f fVar) {
        com.bumptech.glide.b.t(getContext()).e(this.gifImageView);
        this.gifImageView.setImageDrawable(null);
        this.gifImageView.setVisibility(0);
        com.bumptech.glide.b.t(getContext()).d().G0(str).B0(new e(fVar)).z0(this.gifImageView);
    }

    public void A(int i, f fVar) {
        this.staticImageView.setVisibility(0);
        com.bumptech.glide.b.t(getContext()).c().E0(Integer.valueOf(i)).p0(n(fVar)).z0(this.staticImageView);
    }

    public void B(String str, f fVar) {
        this.staticImageView.setVisibility(0);
        com.bumptech.glide.b.t(getContext()).l(str).p0(n(fVar)).z0(this.staticImageView);
    }

    public void H() {
        this.videoView.d();
    }

    public LottieAnimationView getLottieAnimationView() {
        return this.lottieAnimationView;
    }

    public ImageView getStaticImageView() {
        return this.staticImageView;
    }

    public void setAnimationGif(int i) {
        u(i, new f());
    }

    public void setAnimationUrl(String str) {
        v(str, new f());
    }

    public void setAnimationVideo(int i) {
        w(i, new f());
    }

    public void setImage(String str) {
        B(str, new f());
    }

    public void u(int i, f fVar) {
        com.bumptech.glide.b.t(getContext()).e(this.gifImageView);
        this.gifImageView.setImageDrawable(null);
        this.videoView.setVisibility(8);
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(0);
        com.bumptech.glide.b.t(getContext()).d().p0(n(fVar)).E0(Integer.valueOf(i)).B0(new e(fVar)).z0(this.gifImageView);
    }

    public void v(String str, f fVar) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        this.videoView.setVisibility(8);
        y(str, fVar, d.getFromUrl(str));
    }

    public void w(int i, f fVar) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        D(String.format("android.resource://%s/%d", getContext().getPackageName(), Integer.valueOf(i)), fVar);
    }

    public void x(String str, f fVar) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        D(str, fVar);
    }

    public void y(String str, f fVar, d dVar) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        this.videoView.setVisibility(8);
        this.staticImageView.setVisibility(8);
        int i = b.$SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[dVar.ordinal()];
        if (i == 1) {
            z(str, fVar);
            return;
        }
        if (i == 2) {
            C(str, fVar);
        } else if (i == 3) {
            D(str, fVar);
        } else {
            if (i != 4) {
                return;
            }
            B(str, fVar);
        }
    }

    public AnimatedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.repeatCounter = 0;
        q();
    }

    public void setAnimationVideo(String str) {
        x(str, new f());
    }

    public void setImage(int i) {
        A(i, new f());
    }
}
