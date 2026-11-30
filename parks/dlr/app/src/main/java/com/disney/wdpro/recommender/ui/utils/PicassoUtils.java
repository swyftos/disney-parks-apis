package com.disney.wdpro.recommender.ui.utils;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import be.b0;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.r;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.squareup.picasso.j0;
import com.squareup.picasso.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0017J9\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0013\u0010\u001cJ/\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b \u0010\u0014J[\u0010+\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020\u001a2\b\b\u0002\u0010*\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\"\u0010/\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010.\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00104\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u00101\"\u0004\b6\u00103¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "url", "getAssetUrl", "(Ljava/lang/String;)Ljava/lang/String;", "", "density", "getDensity", "(F)Ljava/lang/String;", "Landroid/widget/ImageView;", "imageView", "Lcom/squareup/picasso/e;", "callback", "", "loadImage", "(Ljava/lang/String;Landroid/widget/ImageView;Lcom/squareup/picasso/e;)V", "", "placeholder", "(Ljava/lang/String;ILandroid/widget/ImageView;Lcom/squareup/picasso/e;)V", "Landroid/widget/TextView;", "placeHolder", "", "hideImage", "(Ljava/lang/String;Landroid/widget/ImageView;Landroid/widget/TextView;Lcom/squareup/picasso/e;Z)V", "cornerRadius", "loadRoundedCornerImage", "(Ljava/lang/String;Landroid/widget/ImageView;FLcom/squareup/picasso/e;)V", "loadCircularImage", "filePath", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Landroid/animation/Animator$AnimatorListener;", "listener", "Lbe/b0;", "", "failureListener", "pauseOnLoad", "isVirtualQueueAnimation", "loadLottieAnimation", "(Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Landroid/widget/TextView;Landroid/animation/Animator$AnimatorListener;Lbe/b0;ZZ)V", "Landroid/content/Context;", "Ljava/lang/String;", "baseAssetPath", "getBaseAssetPath", "()Ljava/lang/String;", "setBaseAssetPath", "(Ljava/lang/String;)V", "baseVirtualQueueAssetPath", "getBaseVirtualQueueAssetPath", "setBaseVirtualQueueAssetPath", "LoadRoundedCornerImageCallback", "CircleTransform", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PicassoUtils {
    public static final int $stable = 8;

    @NotNull
    private String baseAssetPath;

    @NotNull
    private String baseVirtualQueueAssetPath;

    @NotNull
    private final Context context;

    @NotNull
    private final String density;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils$CircleTransform;", "Lcom/squareup/picasso/j0;", "<init>", "()V", "Landroid/graphics/Bitmap;", "source", "transform", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "key", "()Ljava/lang/String;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CircleTransform implements j0 {
        public static final int $stable = 0;

        @NotNull
        public String key() {
            return "circle";
        }

        @NotNull
        public Bitmap transform(@NotNull Bitmap source) {
            Intrinsics.checkNotNullParameter(source, "source");
            int iCoerceAtMost = RangesKt.coerceAtMost(source.getWidth(), source.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, (source.getWidth() - iCoerceAtMost) / 2, (source.getHeight() - iCoerceAtMost) / 2, iCoerceAtMost, iCoerceAtMost);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            if (!Intrinsics.areEqual(bitmapCreateBitmap, source)) {
                source.recycle();
            }
            Bitmap.Config config = source.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iCoerceAtMost, iCoerceAtMost, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
            paint.setAntiAlias(true);
            float f = iCoerceAtMost / 2.0f;
            canvas.drawCircle(f, f, f, paint);
            bitmapCreateBitmap.recycle();
            return bitmapCreateBitmap2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils$LoadRoundedCornerImageCallback;", "Lcom/squareup/picasso/e;", "Landroid/widget/ImageView;", "imageView", "", "cornerRadius", "callback", "<init>", "(Landroid/widget/ImageView;FLcom/squareup/picasso/e;)V", "", "onSuccess", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "onError", "(Ljava/lang/Exception;)V", "Landroid/widget/ImageView;", "F", "Lcom/squareup/picasso/e;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class LoadRoundedCornerImageCallback implements com.squareup.picasso.e {
        public static final int $stable = 8;

        @Nullable
        private final com.squareup.picasso.e callback;
        private final float cornerRadius;

        @NotNull
        private final ImageView imageView;

        public LoadRoundedCornerImageCallback(@NotNull ImageView imageView, float f, @Nullable com.squareup.picasso.e eVar) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imageView = imageView;
            this.cornerRadius = f;
            this.callback = eVar;
        }

        public void onError(@NotNull Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.imageView.setVisibility(8);
            com.squareup.picasso.e eVar = this.callback;
            if (eVar != null) {
                eVar.onError(error);
            }
        }

        public void onSuccess() {
            Drawable drawable = this.imageView.getDrawable();
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Drawable drawableA = n4.e.a(Resources.getSystem(), ((BitmapDrawable) drawable).getBitmap());
            Intrinsics.checkNotNullExpressionValue(drawableA, "create(...)");
            drawableA.e(true);
            drawableA.f(this.cornerRadius);
            this.imageView.setImageDrawable(drawableA);
            com.squareup.picasso.e eVar = this.callback;
            if (eVar != null) {
                eVar.onSuccess();
            }
        }
    }

    public PicassoUtils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.baseAssetPath = "https://secure.cdn1.wdpromedia.com/dam/genie/global/images";
        this.baseVirtualQueueAssetPath = "";
        this.density = getDensity(context.getResources().getDisplayMetrics().density);
    }

    private final String getAssetUrl(String url) {
        if (StringsKt.startsWith$default(url, "http", false, 2, (Object) null)) {
            return url;
        }
        return this.baseAssetPath + this.density + url;
    }

    private final String getDensity(float density) {
        double d = density;
        if (d < 1.5d) {
            return "/drawable-mdpi/";
        }
        if (d < 2.0d) {
            return "/drawable-hdpi/";
        }
        if (d < 3.0d) {
            return "/drawable-xhdpi/";
        }
        if (d < 4.0d) {
            return "/drawable-xxhdpi/";
        }
        return d >= 4.0d ? "/drawable-xxxhdpi/" : "/hdpi/";
    }

    public static /* synthetic */ void loadImage$default(PicassoUtils picassoUtils, String str, ImageView imageView, TextView textView, com.squareup.picasso.e eVar, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = true;
        }
        picassoUtils.loadImage(str, imageView, textView, eVar, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadLottieAnimation$default(PicassoUtils picassoUtils, String str, LottieAnimationView lottieAnimationView, TextView textView, Animator.AnimatorListener animatorListener, b0 b0Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            textView = null;
        }
        if ((i & 8) != 0) {
            animatorListener = null;
        }
        if ((i & 16) != 0) {
            b0Var = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            z2 = false;
        }
        picassoUtils.loadLottieAnimation(str, lottieAnimationView, textView, animatorListener, b0Var, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadLottieAnimation$lambda$0(LottieAnimationView lottieAnimationView, Animator.AnimatorListener animatorListener, TextView textView, boolean z, be.j jVar) {
        lottieAnimationView.setComposition(jVar);
        if (animatorListener != null) {
            lottieAnimationView.i(animatorListener);
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.u();
        if (z) {
            lottieAnimationView.setFrame(0);
            lottieAnimationView.t();
        }
    }

    @NotNull
    public final String getBaseAssetPath() {
        return this.baseAssetPath;
    }

    @NotNull
    public final String getBaseVirtualQueueAssetPath() {
        return this.baseVirtualQueueAssetPath;
    }

    public final void loadCircularImage(@NotNull String url, @NotNull ImageView imageView, @Nullable com.squareup.picasso.e callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        v.h().l(url).t(url).u(new CircleTransform()).k(imageView, callback);
    }

    public final void loadImage(@NotNull String url, @NotNull final ImageView imageView, @Nullable final com.squareup.picasso.e callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setVisibility(8);
        String assetUrl = getAssetUrl(url);
        v.h().l(assetUrl).t(assetUrl).k(imageView, new com.squareup.picasso.e() { // from class: com.disney.wdpro.recommender.ui.utils.PicassoUtils.loadImage.1
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                imageView.setVisibility(8);
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onError(e);
                }
            }

            public void onSuccess() {
                imageView.setVisibility(0);
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onSuccess();
                }
            }
        });
    }

    public final void loadLottieAnimation(@NotNull String filePath, @NotNull final LottieAnimationView lottieView, @Nullable final TextView placeholder, @Nullable final Animator.AnimatorListener listener, @Nullable b0<Throwable> failureListener, final boolean pauseOnLoad, boolean isVirtualQueueAnimation) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        String str = isVirtualQueueAnimation ? this.baseVirtualQueueAssetPath : this.baseAssetPath;
        r rVarJ = be.v.J(this.context, str + filePath);
        rVarJ.d(new b0() { // from class: com.disney.wdpro.recommender.ui.utils.d
            public final void onResult(Object obj) {
                PicassoUtils.loadLottieAnimation$lambda$0(lottieView, listener, placeholder, pauseOnLoad, (be.j) obj);
            }
        });
        if (failureListener != null) {
            rVarJ.c(failureListener);
        }
    }

    public final void loadRoundedCornerImage(@NotNull String url, @NotNull ImageView imageView, float cornerRadius, @Nullable com.squareup.picasso.e callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        v.h().l(url).t(url).k(imageView, new LoadRoundedCornerImageCallback(imageView, cornerRadius, callback));
    }

    public final void setBaseAssetPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseAssetPath = str;
    }

    public final void setBaseVirtualQueueAssetPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseVirtualQueueAssetPath = str;
    }

    public final void loadImage(@NotNull String url, int placeholder, @NotNull final ImageView imageView, @Nullable final com.squareup.picasso.e callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setVisibility(8);
        String assetUrl = getAssetUrl(url);
        v.h().l(assetUrl).t(assetUrl).q(placeholder).k(imageView, new com.squareup.picasso.e() { // from class: com.disney.wdpro.recommender.ui.utils.PicassoUtils.loadImage.2
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onError(e);
                }
                imageView.setVisibility(0);
            }

            public void onSuccess() {
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onSuccess();
                }
                imageView.setVisibility(0);
            }
        });
    }

    public final void loadImage(@NotNull String url, @NotNull final ImageView imageView, @NotNull final TextView placeHolder, @Nullable final com.squareup.picasso.e callback, final boolean hideImage) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        if (hideImage) {
            imageView.setVisibility(8);
        }
        String assetUrl = getAssetUrl(url);
        v.h().l(assetUrl).t(assetUrl).k(imageView, new com.squareup.picasso.e() { // from class: com.disney.wdpro.recommender.ui.utils.PicassoUtils.loadImage.3
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                placeHolder.setVisibility(0);
                if (hideImage) {
                    imageView.setVisibility(8);
                }
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onError(e);
                }
            }

            public void onSuccess() {
                placeHolder.setVisibility(8);
                imageView.setVisibility(0);
                com.squareup.picasso.e eVar = callback;
                if (eVar != null) {
                    eVar.onSuccess();
                }
            }
        });
    }
}
