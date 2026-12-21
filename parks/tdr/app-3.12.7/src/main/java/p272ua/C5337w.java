package p272ua;

import Ka.a;
import Ka.l;
import M3.h;
import N3.i;
import Ua.s;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.GlideException;
import jp.tokyodisneyresort.portalapp.ui.user.RadarView;
import jp.tokyodisneyresort.portalapp.utils.X;
import jp.tokyodisneyresort.portalapp.utils.Y;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p230r7.g;
import p311xa.K;
import p337za.G;

/* JADX INFO: renamed from: ua.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UserIconAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lua/w;", "", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5337w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ua.w$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserIconAnimator.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lua/w$a;", "", "<init>", "()V", "Landroid/widget/ImageView;", "target", "", "url", "animationUrl", "", "noImageRes", "Ljp/tokyodisneyresort/portalapp/ui/user/RadarView;", "radarView", "Lza/G;", "b", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;ILjp/tokyodisneyresort/portalapp/ui/user/RadarView;)V", "targetImage", "Lkotlin/Function0;", "eventAnimationReadyCallback", "c", "(Landroid/widget/ImageView;Ljava/lang/String;LKa/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ua.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UserIconAnimator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0528a implements a<G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RadarView f56767a;

            C0528a(RadarView radarView) {
                this.f56767a = radarView;
            }

            public final void a() {
                this.f56767a.c();
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ G invoke() {
                a();
                return G.f62060a;
            }
        }

        /* JADX INFO: renamed from: ua.w$a$b */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"ua/w$a$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f56768a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f56769b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ImageView f56770c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f56771d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f56772e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f56773f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ RadarView f56774g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ ImageView f56775h;

            public b(l lVar, l lVar2, ImageView imageView, String str, int i10, String str2, RadarView radarView, ImageView imageView2) {
                this.f56768a = lVar;
                this.f56769b = lVar2;
                this.f56770c = imageView;
                this.f56771d = str;
                this.f56772e = i10;
                this.f56773f = str2;
                this.f56774g = radarView;
                this.f56775h = imageView2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                C4448t.f(animation, "animation");
                this.f56768a.invoke(animation);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                C4448t.f(animation, "animation");
                boolean Z10 = C4423q.Z(g.f51057a.k(), this.f56773f);
                String str = this.f56773f;
                if (str == null || s.i0(str) || !Z10) {
                    this.f56774g.c();
                } else {
                    C5337w.INSTANCE.c(this.f56775h, this.f56773f, new C0528a(this.f56774g));
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                C4448t.f(animation, "animation");
                this.f56769b.invoke(animation);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                C4448t.f(animation, "animation");
                K.l(this.f56770c, this.f56771d, this.f56772e, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: ua.w$a$c */
        /* JADX INFO: compiled from: UserIconAnimator.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"ua/w$a$c", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c implements h<Drawable> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a<G> f56776a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ImageView f56777b;

            c(a<G> aVar, ImageView imageView) {
                this.f56776a = aVar;
                this.f56777b = imageView;
            }

            @Override // M3.h
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
                C4448t.f(resource, "resource");
                C4448t.f(model, "model");
                C4448t.f(dataSource, "dataSource");
                AnimatedImageDrawable animatedImageDrawable = resource instanceof AnimatedImageDrawable ? (AnimatedImageDrawable) resource : null;
                if (animatedImageDrawable != null) {
                    ImageView imageView = this.f56777b;
                    animatedImageDrawable.setRepeatCount(0);
                    imageView.setImageDrawable(animatedImageDrawable);
                    animatedImageDrawable.start();
                }
                this.f56776a.invoke();
                return true;
            }

            @Override // M3.h
            public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
                C4448t.f(target, "target");
                return true;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d(Companion companion, ImageView imageView, String str, a aVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                aVar = new a() { // from class: ua.v
                    @Override // Ka.a
                    public final Object invoke() {
                        return C5337w.Companion.e();
                    }
                };
            }
            companion.c(imageView, str, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G e() {
            return G.f62060a;
        }

        public final void b(ImageView target, String url, String animationUrl, int noImageRes, RadarView radarView) {
            C4448t.f(target, "target");
            C4448t.f(radarView, "radarView");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(500L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(target, PropertyValuesHolder.ofKeyframe("rotationY", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(1.0f, -90.0f)));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateInterpolator());
            C4448t.e(objectAnimatorOfPropertyValuesHolder, "apply(...)");
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(target, PropertyValuesHolder.ofKeyframe("rotationY", Keyframe.ofFloat(0.0f, 90.0f), Keyframe.ofFloat(1.0f, -90.0f)));
            C4448t.e(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
            ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(target, PropertyValuesHolder.ofKeyframe("rotationY", Keyframe.ofFloat(0.0f, 90.0f), Keyframe.ofFloat(1.0f, 0.0f)));
            objectAnimatorOfPropertyValuesHolder3.setInterpolator(new DecelerateInterpolator());
            C4448t.c(objectAnimatorOfPropertyValuesHolder3);
            objectAnimatorOfPropertyValuesHolder3.addListener(new b(X.f46853a, Y.f46854a, target, url, noImageRes, animationUrl, radarView, target));
            C4448t.e(objectAnimatorOfPropertyValuesHolder3, "apply(...)");
            animatorSet.play(objectAnimatorOfPropertyValuesHolder).before(objectAnimatorOfPropertyValuesHolder2);
            animatorSet.play(objectAnimatorOfPropertyValuesHolder2).before(objectAnimatorOfPropertyValuesHolder3);
            animatorSet.start();
        }

        public final void c(ImageView targetImage, String animationUrl, a<G> eventAnimationReadyCallback) {
            C4448t.f(targetImage, "targetImage");
            C4448t.f(animationUrl, "animationUrl");
            C4448t.f(eventAnimationReadyCallback, "eventAnimationReadyCallback");
            K.c(targetImage, animationUrl, new c(eventAnimationReadyCallback, targetImage));
        }

        private Companion() {
        }
    }
}
