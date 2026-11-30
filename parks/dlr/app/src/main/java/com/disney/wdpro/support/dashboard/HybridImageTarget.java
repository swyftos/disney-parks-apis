package com.disney.wdpro.support.dashboard;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Hashtable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ.\u0010 \u001a\u00020\t2\b\u0010\u0012\u001a\u0004\b\u00028\u00002\u0010\u0010\u001f\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%\u0082\u0002\u0004\n\u0002\b9¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HybridImageTarget;", "T", "Lph/c;", "Landroid/widget/ImageView;", "imgView", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "targetType", "Ljava/util/Hashtable;", "Lkotlin/Function0;", "", "pendingAnimations", "", "isSetPlaceHolder", "<init>", "(Landroid/widget/ImageView;Lcom/disney/wdpro/support/dashboard/ImageTargetType;Ljava/util/Hashtable;Z)V", "Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "drawablePayload", "Landroid/graphics/Bitmap;", "resource", "imageView", "setBitmapFrame", "(Lcom/disney/wdpro/support/dashboard/DrawablePayload;Landroid/graphics/Bitmap;Landroid/widget/ImageView;)V", "payload", "runPendingAnimation", "(Lcom/disney/wdpro/support/dashboard/DrawablePayload;)V", "Landroid/graphics/drawable/Drawable;", "placeholder", "onLoadCleared", "(Landroid/graphics/drawable/Drawable;)V", "onLoadStarted", "Lqh/b;", "transition", "onResourceReady", "(Ljava/lang/Object;Lqh/b;)V", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/support/dashboard/ImageTargetType;", "Ljava/util/Hashtable;", "Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridImageTarget<T> extends ph.c<T> {
    public static final int $stable = 8;

    @NotNull
    private final ImageView imgView;
    private final boolean isSetPlaceHolder;

    @NotNull
    private final Hashtable<ImageView, Function0<Unit>> pendingAnimations;

    @NotNull
    private final ImageTargetType targetType;

    public HybridImageTarget(@NotNull ImageView imageView, @NotNull ImageTargetType imageTargetType, @NotNull Hashtable<ImageView, Function0<Unit>> hashtable, boolean z) {
        Intrinsics.checkNotNullParameter(imageView, "imgView");
        Intrinsics.checkNotNullParameter(imageTargetType, "targetType");
        Intrinsics.checkNotNullParameter(hashtable, "pendingAnimations");
        this.imgView = imageView;
        this.targetType = imageTargetType;
        this.pendingAnimations = hashtable;
        this.isSetPlaceHolder = z;
    }

    private final void runPendingAnimation(DrawablePayload payload) {
        Function0<Unit> function0;
        if (!payload.allDrawablesLoaded() || (function0 = this.pendingAnimations.get(this.imgView)) == null) {
            return;
        }
        function0.invoke();
    }

    private final void setBitmapFrame(DrawablePayload drawablePayload, Bitmap resource, ImageView imageView) {
        drawablePayload.setFirstFrame(resource);
        imageView.setImageBitmap(drawablePayload.getFirstFrame());
        runPendingAnimation(drawablePayload);
    }

    public void onLoadCleared(@Nullable Drawable placeholder) {
    }

    public void onLoadStarted(@Nullable Drawable placeholder) {
        if (placeholder == null || !this.isSetPlaceHolder) {
            return;
        }
        this.imgView.setImageDrawable(placeholder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResourceReady(@NotNull T resource, @Nullable qh.b<? super T> transition) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (Intrinsics.areEqual(this.targetType, ImageTargetType.GifFrame.INSTANCE) && (resource instanceof Bitmap)) {
            ImageView imageView = this.imgView;
            Object tag = imageView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            setBitmapFrame((DrawablePayload) tag, (Bitmap) resource, imageView);
            return;
        }
        ImageTargetType imageTargetType = this.targetType;
        ImageTargetType.Gif gif = ImageTargetType.Gif.INSTANCE;
        if (Intrinsics.areEqual(imageTargetType, gif) && (resource instanceof kh.c)) {
            Object tag2 = this.imgView.getTag();
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            DrawablePayload drawablePayload = (DrawablePayload) tag2;
            drawablePayload.setGifDrawable((kh.c) resource);
            runPendingAnimation(drawablePayload);
            return;
        }
        if (Intrinsics.areEqual(this.targetType, gif) && (resource instanceof BitmapDrawable)) {
            ImageView imageView2 = this.imgView;
            Object tag3 = imageView2.getTag();
            Intrinsics.checkNotNull(tag3, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            Bitmap bitmap = ((BitmapDrawable) resource).getBitmap();
            Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
            setBitmapFrame((DrawablePayload) tag3, bitmap, imageView2);
            return;
        }
        if (Intrinsics.areEqual(this.targetType, ImageTargetType.StaticImage.INSTANCE) && (resource instanceof Drawable)) {
            ImageView imageView3 = this.imgView;
            Object tag4 = imageView3.getTag();
            Intrinsics.checkNotNull(tag4, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DrawablePayload");
            DrawablePayload drawablePayload2 = (DrawablePayload) tag4;
            if (drawablePayload2.getHasGif()) {
                drawablePayload2.setStaticImageDrawable((Drawable) resource);
            } else {
                imageView3.setImageDrawable((Drawable) resource);
            }
            runPendingAnimation(drawablePayload2);
        }
    }

    public /* synthetic */ HybridImageTarget(ImageView imageView, ImageTargetType imageTargetType, Hashtable hashtable, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageView, imageTargetType, hashtable, (i & 8) != 0 ? false : z);
    }
}
