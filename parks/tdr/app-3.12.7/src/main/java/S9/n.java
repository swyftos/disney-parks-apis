package S9;

import R9.V0;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PhotoDetailTransitionAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001!B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%¨\u0006&"}, d2 = {"LS9/n;", "", "LS9/k;", "photoDetailScreenView", "LS9/u;", "detailView", "LR9/V0;", "thumbnailView", "<init>", "(LS9/k;LS9/u;LR9/V0;)V", "Landroid/view/View;", "targetView", "startView", "endView", "", "Landroid/animation/ObjectAnimator;", "e", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)Ljava/util/List;", "f", "Landroid/widget/ImageView;", "d", "(Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)Landroid/animation/ObjectAnimator;", "originView", "Landroid/graphics/Rect;", "c", "(Landroid/widget/ImageView;Landroid/widget/ImageView;)Landroid/graphics/Rect;", "Lza/G;", "i", "()V", "Lkotlin/Function0;", "onFinished", "g", "(LKa/a;)V", "a", "LS9/k;", "b", "LS9/u;", "LR9/V0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k photoDetailScreenView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u detailView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final V0 thumbnailView;

    /* JADX INFO: compiled from: PhotoDetailTransitionAnimator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11205a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f11205a = iArr;
        }
    }

    public n(k photoDetailScreenView, u uVar, V0 v10) {
        C4448t.f(photoDetailScreenView, "photoDetailScreenView");
        this.photoDetailScreenView = photoDetailScreenView;
        this.detailView = uVar;
        this.thumbnailView = v10;
    }

    private final Rect c(ImageView targetView, ImageView originView) {
        ImageView.ScaleType scaleType = originView.getScaleType();
        if ((scaleType == null ? -1 : b.f11205a[scaleType.ordinal()]) != 1) {
            return new Rect(0, 0, targetView.getWidth(), targetView.getHeight());
        }
        float width = originView.getWidth() / originView.getHeight();
        double width2 = targetView.getWidth() / targetView.getHeight();
        int height = width2 >= 1.0d ? (int) (targetView.getHeight() * width) : targetView.getWidth();
        int height2 = width2 >= 1.0d ? targetView.getHeight() : (int) (targetView.getWidth() / width);
        int width3 = (targetView.getWidth() - height) / 2;
        int height3 = (targetView.getHeight() - height2) / 2;
        return new Rect(width3, height3, height + width3, height2 + height3);
    }

    private final ObjectAnimator d(ImageView targetView, ImageView startView, ImageView endView) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(targetView, "clipBounds", new RectEvaluator(), c(targetView, startView), c(targetView, endView));
        C4448t.e(objectAnimatorOfObject, "ofObject(...)");
        return objectAnimatorOfObject;
    }

    private final List<ObjectAnimator> e(View targetView, View startView, View endView) {
        float fMin = Math.min(targetView.getWidth(), targetView.getHeight());
        float fMin2 = Math.min(startView.getWidth() * startView.getScaleX(), startView.getHeight() * startView.getScaleY()) / fMin;
        float fMin3 = Math.min(endView.getWidth() * endView.getScaleX(), endView.getHeight() * endView.getScaleX()) / fMin;
        ArrayList arrayList = new ArrayList();
        if (!Float.isInfinite(fMin2) && !Float.isNaN(fMin2) && !Float.isInfinite(fMin3) && !Float.isNaN(fMin3)) {
            arrayList.add(ObjectAnimator.ofFloat(targetView, "scaleX", fMin2, fMin3));
            arrayList.add(ObjectAnimator.ofFloat(targetView, "scaleY", fMin2, fMin3));
        }
        return arrayList;
    }

    private final List<ObjectAnimator> f(View targetView, View startView, View endView) {
        Point pointM = s1.m(targetView);
        Point pointM2 = s1.m(startView);
        Point pointM3 = s1.m(endView);
        float f10 = 2;
        float width = pointM.x + ((targetView.getWidth() * targetView.getScaleX()) / f10);
        float height = pointM.y + ((targetView.getHeight() * targetView.getScaleY()) / f10);
        float width2 = pointM2.x + ((startView.getWidth() * startView.getScaleX()) / f10);
        float height2 = pointM2.y + ((startView.getHeight() * startView.getScaleY()) / f10);
        float width3 = pointM3.x + ((endView.getWidth() * endView.getScaleX()) / f10);
        float height3 = pointM3.y + ((endView.getHeight() * endView.getScaleY()) / f10);
        float translationX = targetView.getTranslationX() + (width2 - width);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "translationX", translationX, (width3 - width2) + translationX);
        float translationY = targetView.getTranslationY() + (height2 - height);
        return C4423q.n(objectAnimatorOfFloat, ObjectAnimator.ofFloat(targetView, "translationY", translationY, (height3 - height2) + translationY));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(n nVar, ValueAnimator it) {
        C4448t.f(it, "it");
        k kVar = nVar.photoDetailScreenView;
        Object animatedValue = it.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        kVar.Q(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(n nVar, ValueAnimator it) {
        C4448t.f(it, "it");
        k kVar = nVar.photoDetailScreenView;
        Object animatedValue = it.getAnimatedValue();
        C4448t.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        kVar.Q(((Float) animatedValue).floatValue());
    }

    public final void g(Ka.a<G> onFinished) {
        C4448t.f(onFinished, "onFinished");
        u uVar = this.detailView;
        V0 v10 = this.thumbnailView;
        if (uVar == null || v10 == null) {
            onFinished.invoke();
            return;
        }
        View thumbnailLayout = uVar.getThumbnailLayout();
        ImageView thumbnail = uVar.getThumbnail();
        ImageView thumbnail2 = v10.getThumbnail();
        u.X(uVar, false, 1, null);
        uVar.getVideo().setVisibility(8);
        uVar.getVideoLayout().setVisibility(8);
        thumbnail.setVisibility(0);
        thumbnailLayout.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        C4423q.B(arrayList, e(thumbnailLayout, thumbnailLayout, thumbnail2));
        C4423q.B(arrayList, f(thumbnailLayout, thumbnailLayout, thumbnail2));
        arrayList.add(d(thumbnail, thumbnail, thumbnail2));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(uVar.getBackground().getAlpha(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: S9.l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                n.h(this.f11199a, valueAnimator);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new c(onFinished));
        animatorSet.start();
    }

    public final void i() {
        u uVar = this.detailView;
        V0 v10 = this.thumbnailView;
        if (uVar == null || v10 == null) {
            return;
        }
        View thumbnailLayout = uVar.getThumbnailLayout();
        ImageView thumbnail = uVar.getThumbnail();
        ImageView thumbnail2 = v10.getThumbnail();
        ArrayList arrayList = new ArrayList();
        C4423q.B(arrayList, e(thumbnailLayout, thumbnail2, thumbnailLayout));
        C4423q.B(arrayList, f(thumbnailLayout, thumbnail2, thumbnailLayout));
        arrayList.add(d(thumbnail, thumbnail2, thumbnail));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: S9.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                n.j(this.f11200a, valueAnimator);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new d(uVar, uVar, v10));
        animatorSet.start();
    }

    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"S9/n$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lza/G;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ka.a f11206a;

        public c(Ka.a aVar) {
            this.f11206a = aVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f11206a.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"S9/n$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lza/G;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f11207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f11208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ V0 f11209c;

        public d(u uVar, u uVar2, V0 v10) {
            this.f11207a = uVar;
            this.f11208b = uVar2;
            this.f11209c = v10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f11207a.getOnOpenAnimationFinished().invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f11208b.setPlayOpenAnimation(true);
            this.f11209c.setVisibility(4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
