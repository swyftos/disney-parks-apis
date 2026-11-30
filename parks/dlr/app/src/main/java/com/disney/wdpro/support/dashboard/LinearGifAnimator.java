package com.disney.wdpro.support.dashboard;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Hashtable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000b\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rJ@\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u0002J<\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u0002R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/dashboard/LinearGifAnimator;", "Lcom/disney/wdpro/support/dashboard/GifAnimator;", "pendingAnimations", "Ljava/util/Hashtable;", "Landroid/widget/ImageView;", "Lkotlin/Function0;", "", "<init>", "(Ljava/util/Hashtable;)V", "currentGifIndex", "", "animate", "views", "", "runAnimationTask", "index", "payload", "Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "setupAnimation", "imgView", "nextImage", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinearGifAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinearGifAnimator.kt\ncom/disney/wdpro/support/dashboard/LinearGifAnimator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class LinearGifAnimator implements GifAnimator {
    public static final int $stable = 8;
    private int currentGifIndex;

    @NotNull
    private final Hashtable<ImageView, Function0<Unit>> pendingAnimations;

    public LinearGifAnimator(@NotNull Hashtable<ImageView, Function0<Unit>> hashtable) {
        Intrinsics.checkNotNullParameter(hashtable, "pendingAnimations");
        this.pendingAnimations = hashtable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animate$lambda$0$0(LinearGifAnimator linearGifAnimator, int i, List list, DrawablePayload drawablePayload) {
        linearGifAnimator.runAnimationTask(i, list, drawablePayload, linearGifAnimator.pendingAnimations);
        return Unit.INSTANCE;
    }

    private final void runAnimationTask(int index, List<? extends ImageView> views, DrawablePayload payload, Hashtable<ImageView, Function0<Unit>> pendingAnimations) {
        if (index == this.currentGifIndex) {
            pendingAnimations.remove(views.get(index));
            kh.c gifDrawable = payload.getGifDrawable();
            if (gifDrawable != null) {
                if (gifDrawable.isRunning()) {
                    return;
                } else {
                    gifDrawable.stop();
                }
            }
            setupAnimation(views.get(index), payload, (ImageView) CollectionsKt.getOrNull(views, index + 1), pendingAnimations);
            kh.c gifDrawable2 = payload.getGifDrawable();
            if (gifDrawable2 != null) {
                try {
                    gifDrawable2.p();
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    private final void setupAnimation(final ImageView imgView, final DrawablePayload payload, final ImageView nextImage, final Hashtable<ImageView, Function0<Unit>> pendingAnimations) {
        final kh.c gifDrawable = payload.getGifDrawable();
        if (gifDrawable != null) {
            imgView.setImageDrawable(gifDrawable);
            gifDrawable.o(1);
            gifDrawable.clearAnimationCallbacks();
            gifDrawable.l(new androidx.vectordrawable.graphics.drawable.b() { // from class: com.disney.wdpro.support.dashboard.LinearGifAnimator$setupAnimation$1$1
                public void onAnimationEnd(Drawable drawable) {
                    Function0<Unit> function0;
                    gifDrawable.stop();
                    if (payload.getStaticImageDrawable() != null) {
                        imgView.setImageDrawable(payload.getStaticImageDrawable());
                    } else {
                        imgView.setImageResource(h70.e.card_placeholder);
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

    public final void animate(@NotNull final List<? extends ImageView> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.currentGifIndex = 0;
        int size = views.size();
        for (final int i = 0; i < size; i++) {
            final DrawablePayload drawablePayloadFrom = DrawablePayload.INSTANCE.from(views.get(i));
            if (drawablePayloadFrom != null) {
                this.pendingAnimations.put(views.get(i), new Function0() { // from class: com.disney.wdpro.support.dashboard.k
                    public final Object invoke() {
                        return LinearGifAnimator.animate$lambda$0$0(this.a, i, views, drawablePayloadFrom);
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
}
