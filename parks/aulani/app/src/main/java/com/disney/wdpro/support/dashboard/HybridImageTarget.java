package com.disney.wdpro.support.dashboard;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import java.util.Hashtable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HybridImageTarget.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u00002\u0010\u0010\u0014\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J \u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HybridImageTarget;", "T", "Lcom/bumptech/glide/request/target/CustomTarget;", "imgView", "Landroid/widget/ImageView;", "targetType", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "pendingAnimations", "Ljava/util/Hashtable;", "Lkotlin/Function0;", "", "isSetPlaceHolder", "", "(Landroid/widget/ImageView;Lcom/disney/wdpro/support/dashboard/ImageTargetType;Ljava/util/Hashtable;Z)V", "onLoadCleared", "placeholder", "Landroid/graphics/drawable/Drawable;", "onLoadStarted", "onResourceReady", "resource", "transition", "Lcom/bumptech/glide/request/transition/Transition;", "(Ljava/lang/Object;Lcom/bumptech/glide/request/transition/Transition;)V", "runPendingAnimation", "payload", "Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "setBitmapFrame", "drawablePayload", "Landroid/graphics/Bitmap;", "imageView", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HybridImageTarget<T> extends CustomTarget<T> {
    private final ImageView imgView;
    private final boolean isSetPlaceHolder;
    private final Hashtable<ImageView, Function0<Unit>> pendingAnimations;
    private final ImageTargetType targetType;

    public void onLoadCleared(Drawable placeholder) {
    }

    public /* synthetic */ HybridImageTarget(ImageView imageView, ImageTargetType imageTargetType, Hashtable hashtable, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageView, imageTargetType, hashtable, (i & 8) != 0 ? false : z);
    }

    public HybridImageTarget(ImageView imageView, ImageTargetType imageTargetType, Hashtable<ImageView, Function0<Unit>> hashtable, boolean z) {
        Intrinsics.checkNotNullParameter(imageView, "imgView");
        Intrinsics.checkNotNullParameter(imageTargetType, "targetType");
        Intrinsics.checkNotNullParameter(hashtable, "pendingAnimations");
        this.imgView = imageView;
        this.targetType = imageTargetType;
        this.pendingAnimations = hashtable;
        this.isSetPlaceHolder = z;
    }

    public void onLoadStarted(Drawable placeholder) {
        if (placeholder == null || !this.isSetPlaceHolder) {
            return;
        }
        this.imgView.setImageDrawable(placeholder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResourceReady(T resource, Transition<? super T> transition) {
        if (Intrinsics.areEqual(this.targetType, ImageTargetType.GifFrame.INSTANCE) && (resource instanceof Bitmap)) {
            ImageView imageView = this.imgView;
            Object tag = imageView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            setBitmapFrame((DrawablePayload) tag, (Bitmap) resource, imageView);
            return;
        }
        if (Intrinsics.areEqual(this.targetType, ImageTargetType.Gif.INSTANCE) && (resource instanceof GifDrawable)) {
            Object tag2 = this.imgView.getTag();
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            DrawablePayload drawablePayload = (DrawablePayload) tag2;
            drawablePayload.setGifDrawable((GifDrawable) resource);
            runPendingAnimation(drawablePayload);
            return;
        }
        if (Intrinsics.areEqual(this.targetType, ImageTargetType.Gif.INSTANCE) && (resource instanceof BitmapDrawable)) {
            ImageView imageView2 = this.imgView;
            Object tag3 = imageView2.getTag();
            Intrinsics.checkNotNull(tag3, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            Bitmap bitmap = ((BitmapDrawable) resource).getBitmap();
            Intrinsics.checkNotNullExpressionValue(bitmap, "resource.bitmap");
            setBitmapFrame((DrawablePayload) tag3, bitmap, imageView2);
            return;
        }
        if (Intrinsics.areEqual(this.targetType, ImageTargetType.StaticImage.INSTANCE) && (resource instanceof Drawable)) {
            ImageView imageView3 = this.imgView;
            Object tag4 = imageView3.getTag();
            Intrinsics.checkNotNull(tag4, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            DrawablePayload drawablePayload2 = (DrawablePayload) tag4;
            if (!drawablePayload2.getHasGif()) {
                imageView3.setImageDrawable((Drawable) resource);
            } else {
                drawablePayload2.setStaticImageDrawable((Drawable) resource);
            }
            runPendingAnimation(drawablePayload2);
        }
    }

    private final void setBitmapFrame(DrawablePayload drawablePayload, Bitmap resource, ImageView imageView) {
        drawablePayload.setFirstFrame(resource);
        imageView.setImageBitmap(drawablePayload.getFirstFrame());
        runPendingAnimation(drawablePayload);
    }

    private final void runPendingAnimation(DrawablePayload payload) {
        Function0<Unit> function0;
        if (!payload.allDrawablesLoaded() || (function0 = this.pendingAnimations.get(this.imgView)) == null) {
            return;
        }
        function0.invoke();
    }
}
