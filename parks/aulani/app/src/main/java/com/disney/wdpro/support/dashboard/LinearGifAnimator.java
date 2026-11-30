package com.disney.wdpro.support.dashboard;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.disney.wdpro.support.R;
import java.util.Hashtable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinearGifAnimator.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0002\u0010\u0007J\u0014\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fJ@\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u0002J<\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/dashboard/LinearGifAnimator;", "Lcom/disney/wdpro/support/dashboard/GifAnimator;", "pendingAnimations", "Ljava/util/Hashtable;", "Landroid/widget/ImageView;", "Lkotlin/Function0;", "", "(Ljava/util/Hashtable;)V", "currentGifIndex", "", "animate", "views", "", "runAnimationTask", "index", "payload", "Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "setupAnimation", "imgView", "nextImage", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LinearGifAnimator implements GifAnimator {
    private int currentGifIndex;
    private final Hashtable<ImageView, Function0<Unit>> pendingAnimations;

    public LinearGifAnimator(Hashtable<ImageView, Function0<Unit>> hashtable) {
        Intrinsics.checkNotNullParameter(hashtable, "pendingAnimations");
        this.pendingAnimations = hashtable;
    }

    public final void animate(final List<? extends ImageView> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.currentGifIndex = 0;
        int size = views.size();
        for (final int i = 0; i < size; i++) {
            final DrawablePayload drawablePayloadFrom = DrawablePayload.INSTANCE.from(views.get(i));
            if (drawablePayloadFrom != null) {
                this.pendingAnimations.put(views.get(i), new Function0<Unit>() { // from class: com.disney.wdpro.support.dashboard.LinearGifAnimator$animate$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m56invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m56invoke() {
                        LinearGifAnimator linearGifAnimator = this.this$0;
                        linearGifAnimator.runAnimationTask(i, views, drawablePayloadFrom, linearGifAnimator.pendingAnimations);
                    }
                });
            }
        }
        DrawablePayload drawablePayloadFrom2 = DrawablePayload.INSTANCE.from((ImageView) CollectionsKt.getOrNull(views, 0));
        if (drawablePayloadFrom2 != null) {
            if (!drawablePayloadFrom2.allDrawablesLoaded()) {
                drawablePayloadFrom2 = null;
            }
            if (drawablePayloadFrom2 != null) {
                runAnimationTask(0, views, drawablePayloadFrom2, this.pendingAnimations);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runAnimationTask(int index, List<? extends ImageView> views, DrawablePayload payload, Hashtable<ImageView, Function0<Unit>> pendingAnimations) {
        if (index == this.currentGifIndex) {
            pendingAnimations.remove(views.get(index));
            setupAnimation(views.get(index), payload, (ImageView) CollectionsKt.getOrNull(views, index + 1), pendingAnimations);
            GifDrawable gifDrawable = payload.getGifDrawable();
            if (gifDrawable == null || gifDrawable.isRunning()) {
                return;
            }
            gifDrawable.startFromFirstFrame();
        }
    }

    private final void setupAnimation(final ImageView imgView, final DrawablePayload payload, final ImageView nextImage, final Hashtable<ImageView, Function0<Unit>> pendingAnimations) {
        final GifDrawable gifDrawable = payload.getGifDrawable();
        if (gifDrawable != null) {
            imgView.setImageDrawable((Drawable) gifDrawable);
            if (gifDrawable.isRunning()) {
                return;
            }
            gifDrawable.setLoopCount(1);
            gifDrawable.clearAnimationCallbacks();
            gifDrawable.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.disney.wdpro.support.dashboard.LinearGifAnimator$setupAnimation$1$1
                public void onAnimationEnd(Drawable drawable) {
                    Unit unit;
                    Function0<Unit> function0;
                    gifDrawable.stop();
                    if (payload.getStaticImageDrawable() != null) {
                        imgView.setImageDrawable(payload.getStaticImageDrawable());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        imgView.setImageResource(R.drawable.card_placeholder);
                    }
                    this.currentGifIndex++;
                    DrawablePayload drawablePayloadFrom = DrawablePayload.INSTANCE.from(nextImage);
                    if (drawablePayloadFrom == null || !drawablePayloadFrom.allDrawablesLoaded() || (function0 = pendingAnimations.get(nextImage)) == null) {
                        return;
                    }
                    function0.invoke();
                }
            });
        }
    }
}
