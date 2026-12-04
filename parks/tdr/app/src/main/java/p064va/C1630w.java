package p064va;

import Ka.a;
import Ka.l;
import N3.h;
import O3.i;
import U7.J;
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
import jp.tokyodisneyresort.portalapp.utils.V;
import jp.tokyodisneyresort.portalapp.utils.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import v7.f;

/* JADX INFO: renamed from: va.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UserIconAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lva/w;", "", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1630w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: va.w$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserIconAnimator.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lva/w$a;", "", "<init>", "()V", "Landroid/widget/ImageView;", "target", "", "url", "animationUrl", "", "noImageRes", "Ljp/tokyodisneyresort/portalapp/ui/user/RadarView;", "radarView", "Lza/G;", "b", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;ILjp/tokyodisneyresort/portalapp/ui/user/RadarView;)V", "targetImage", "Lkotlin/Function0;", "eventAnimationReadyCallback", "c", "(Landroid/widget/ImageView;Ljava/lang/String;LKa/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: va.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UserIconAnimator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        static final class C0191a implements a<G> {
            final /* synthetic */ RadarView a;

            C0191a(RadarView radarView) {
                this.a = radarView;
            }

            public final void a() {
                this.a.c();
            }

            @Override // Ka.a
            public /* bridge */ /* synthetic */ G invoke() {
                a();
                return G.a;
            }
        }

        /* JADX INFO: renamed from: va.w$a$b */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"va/w$a$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lza/G;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class b implements Animator.AnimatorListener {
            final /* synthetic */ l a;
            final /* synthetic */ l b;
            final /* synthetic */ ImageView c;
            final /* synthetic */ String d;
            final /* synthetic */ int e;
            final /* synthetic */ String f;
            final /* synthetic */ RadarView g;
            final /* synthetic */ ImageView h;

            public b(l lVar, l lVar2, ImageView imageView, String str, int i, String str2, RadarView radarView, ImageView imageView2) {
                this.a = lVar;
                this.b = lVar2;
                this.c = imageView;
                this.d = str;
                this.e = i;
                this.f = str2;
                this.g = radarView;
                this.h = imageView2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                C1346t.f(animation, "animation");
                this.a.invoke(animation);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                C1346t.f(animation, "animation");
                boolean Z = C1321q.Z(f.a.k(), this.f);
                String str = this.f;
                if (str == null || s.i0(str) || !Z) {
                    this.g.c();
                } else {
                    C1630w.INSTANCE.c(this.h, this.f, new C0191a(this.g));
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                C1346t.f(animation, "animation");
                this.b.invoke(animation);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                C1346t.f(animation, "animation");
                J.l(this.c, this.d, this.e, null, 4, null);
            }
        }

        /* JADX INFO: renamed from: va.w$a$c */
        /* JADX INFO: compiled from: UserIconAnimator.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"va/w$a$c", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class c implements h<Drawable> {
            final /* synthetic */ a<G> a;
            final /* synthetic */ ImageView b;

            c(a<G> aVar, ImageView imageView) {
                this.a = aVar;
                this.b = imageView;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean f(Drawable resource, Object model, i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
                C1346t.f(resource, "resource");
                C1346t.f(model, "model");
                C1346t.f(dataSource, "dataSource");
                AnimatedImageDrawable animatedImageDrawable = resource instanceof AnimatedImageDrawable ? (AnimatedImageDrawable) resource : null;
                if (animatedImageDrawable != null) {
                    ImageView imageView = this.b;
                    animatedImageDrawable.setRepeatCount(0);
                    imageView.setImageDrawable(animatedImageDrawable);
                    animatedImageDrawable.start();
                }
                this.a.invoke();
                return true;
            }

            public boolean k(GlideException e, Object model, i<Drawable> target, boolean isFirstResource) {
                C1346t.f(target, "target");
                return true;
            }
        }

        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d(Companion companion, ImageView imageView, String str, a aVar, int i, Object obj) {
            if ((i & 4) != 0) {
                aVar = new a() { // from class: va.v
                    @Override // Ka.a
                    public final Object invoke() {
                        return C1630w.Companion.e();
                    }
                };
            }
            companion.c(imageView, str, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G e() {
            return G.a;
        }

        public final void b(ImageView target, String url, String animationUrl, int noImageRes, RadarView radarView) {
            C1346t.f(target, "target");
            C1346t.f(radarView, "radarView");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(500L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(target, PropertyValuesHolder.ofKeyframe("rotationY", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(1.0f, -90.0f)));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateInterpolator());
            C1346t.e(objectAnimatorOfPropertyValuesHolder, "apply(...)");
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(target, PropertyValuesHolder.ofKeyframe("rotationY", Keyframe.ofFloat(0.0f, 90.0f), Keyframe.ofFloat(1.0f, -90.0f)));
            C1346t.e(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
            ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(target, PropertyValuesHolder.ofKeyframe("rotationY", Keyframe.ofFloat(0.0f, 90.0f), Keyframe.ofFloat(1.0f, 0.0f)));
            objectAnimatorOfPropertyValuesHolder3.setInterpolator(new DecelerateInterpolator());
            C1346t.c(objectAnimatorOfPropertyValuesHolder3);
            objectAnimatorOfPropertyValuesHolder3.addListener(new b(V.a, W.a, target, url, noImageRes, animationUrl, radarView, target));
            C1346t.e(objectAnimatorOfPropertyValuesHolder3, "apply(...)");
            animatorSet.play(objectAnimatorOfPropertyValuesHolder).before(objectAnimatorOfPropertyValuesHolder2);
            animatorSet.play(objectAnimatorOfPropertyValuesHolder2).before(objectAnimatorOfPropertyValuesHolder3);
            animatorSet.start();
        }

        public final void c(ImageView targetImage, String animationUrl, a<G> eventAnimationReadyCallback) {
            C1346t.f(targetImage, "targetImage");
            C1346t.f(animationUrl, "animationUrl");
            C1346t.f(eventAnimationReadyCallback, "eventAnimationReadyCallback");
            J.c(targetImage, animationUrl, new c(eventAnimationReadyCallback, targetImage));
        }

        private Companion() {
        }
    }
}
