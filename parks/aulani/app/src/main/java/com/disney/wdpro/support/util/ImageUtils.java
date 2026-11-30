package com.disney.wdpro.support.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Patterns;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ImageUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J,\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002JQ\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010\u001aJU\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001f\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010 JS\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0002\u0010#J=\u0010$\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010%JE\u0010&\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010'\u001a\u00020(H\u0007¢\u0006\u0002\u0010)J-\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00142\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/support/util/ImageUtils;", "", "()V", "isIconHex", "", "peptasiaString", "", "loadAnimation", "", "context", "Landroid/content/Context;", "animationURL", "imageView", "Lcom/airbnb/lottie/LottieAnimationView;", "drawablePlaceHolder", "Landroid/graphics/drawable/Drawable;", "loadGif", "animationUrl", "imageUrl", "imgvw", "Landroid/widget/ImageView;", "placeholder", "", "loops", "imageCallback", "Lcom/disney/wdpro/support/util/ImageCallback;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;ILcom/disney/wdpro/support/util/ImageCallback;)V", "loadImage", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "defaultPlaceholder", "fitCenterCropRight", "(Landroid/content/Context;Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Lcom/disney/wdpro/support/util/ImageCallback;Z)V", "imageBitmap", "Landroid/graphics/Bitmap;", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;ZLandroid/graphics/Bitmap;)V", "loadImageAsync", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Lcom/disney/wdpro/support/util/ImageCallback;)V", "loadImageWithCustomTarget", "target", "Lcom/squareup/picasso/Target;", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Lcom/squareup/picasso/Target;)V", "loadPlaceHolderOrDefaultImage", "imgView", "peptasiaDrawable", "(Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ImageUtils {
    public static final ImageUtils INSTANCE = new ImageUtils();

    /* JADX INFO: compiled from: ImageUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageType.values().length];
            try {
                iArr[ImageType.ANIMATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageType.GIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageType.STATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final void loadImage(Context context, String str, ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        loadImage$default(context, str, imageView, (Integer) null, (Drawable) null, false, (Bitmap) null, 120, (Object) null);
    }

    @JvmStatic
    public static final void loadImage(Context context, String str, ImageView imageView, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        loadImage$default(context, str, imageView, num, (Drawable) null, false, (Bitmap) null, 112, (Object) null);
    }

    @JvmStatic
    public static final void loadImage(Context context, String str, ImageView imageView, Integer num, Drawable drawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        loadImage$default(context, str, imageView, num, drawable, false, (Bitmap) null, 96, (Object) null);
    }

    @JvmStatic
    public static final void loadImage(Context context, String str, ImageView imageView, Integer num, Drawable drawable, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        loadImage$default(context, str, imageView, num, drawable, z, (Bitmap) null, 64, (Object) null);
    }

    private ImageUtils() {
    }

    public static /* synthetic */ void loadImage$default(Context context, LottieAnimationView lottieAnimationView, ImageDefinition imageDefinition, Integer num, Drawable drawable, ImageCallback imageCallback, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            drawable = null;
        }
        if ((i & 32) != 0) {
            imageCallback = null;
        }
        if ((i & 64) != 0) {
            z = false;
        }
        loadImage(context, lottieAnimationView, imageDefinition, num, drawable, imageCallback, z);
    }

    @JvmStatic
    public static final void loadImage(Context context, LottieAnimationView imgvw, ImageDefinition imageDefinition, Integer defaultPlaceholder, Drawable drawablePlaceHolder, ImageCallback imageCallback, boolean fitCenterCropRight) {
        Integer placeHolderDrawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        Integer num = (imageDefinition == null || (placeHolderDrawable = imageDefinition.getPlaceHolderDrawable()) == null) ? defaultPlaceholder : placeHolderDrawable;
        if ((imageDefinition != null ? imageDefinition.getImageRef() : null) == null) {
            if ((imageDefinition != null ? imageDefinition.imageBitmapData() : null) != null) {
                loadImage(context, "", (ImageView) imgvw, num, drawablePlaceHolder, fitCenterCropRight, imageDefinition.getImageBitmap());
                return;
            } else {
                INSTANCE.loadPlaceHolderOrDefaultImage((ImageView) imgvw, num, drawablePlaceHolder);
                return;
            }
        }
        int i = WhenMappings.$EnumSwitchMapping$0[imageDefinition.getImageType().ordinal()];
        if (i == 1) {
            INSTANCE.loadAnimation(context, imageDefinition.getImageRef(), imgvw, drawablePlaceHolder);
        } else if (i == 2) {
            INSTANCE.loadGif(context, imageDefinition.getImageRef(), imageDefinition.getImageFallback(), (ImageView) imgvw, num, imageDefinition.getLoops(), imageCallback);
        } else {
            if (i != 3) {
                return;
            }
            loadImage$default(context, imageDefinition.getImageRef(), (ImageView) imgvw, num, drawablePlaceHolder, fitCenterCropRight, (Bitmap) null, 64, (Object) null);
        }
    }

    public static /* synthetic */ void loadImage$default(Context context, String str, ImageView imageView, Integer num, Drawable drawable, boolean z, Bitmap bitmap, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            drawable = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            bitmap = null;
        }
        loadImage(context, str, imageView, num, drawable, z, bitmap);
    }

    @JvmStatic
    public static final void loadImage(Context context, String imageUrl, ImageView imgvw, Integer placeholder, Drawable drawablePlaceHolder, boolean fitCenterCropRight, Bitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        if (StringsKt.isBlank(imageUrl)) {
            if (imageBitmap != null) {
                imgvw.setImageBitmap(imageBitmap);
                return;
            } else {
                INSTANCE.loadPlaceHolderOrDefaultImage(imgvw, placeholder, drawablePlaceHolder);
                return;
            }
        }
        RequestCreator requestCreatorLoad = Picasso.get().load(imageUrl);
        if (drawablePlaceHolder != null) {
            requestCreatorLoad.placeholder(drawablePlaceHolder);
        } else if (placeholder != null) {
            requestCreatorLoad.placeholder(placeholder.intValue());
        }
        if (fitCenterCropRight) {
            requestCreatorLoad.fit().centerCrop(8388613);
        }
        requestCreatorLoad.into(imgvw);
    }

    public static /* synthetic */ void loadImageWithCustomTarget$default(Context context, String str, ImageView imageView, Integer num, Drawable drawable, Target target, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            drawable = null;
        }
        loadImageWithCustomTarget(context, str, imageView, num, drawable, target);
    }

    @JvmStatic
    public static final void loadImageWithCustomTarget(Context context, String imageUrl, ImageView imgvw, Integer placeholder, Drawable drawablePlaceHolder, Target target) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!StringsKt.isBlank(imageUrl)) {
            RequestCreator requestCreatorLoad = Picasso.get().load(imageUrl);
            if (drawablePlaceHolder != null) {
                requestCreatorLoad.placeholder(drawablePlaceHolder);
            } else if (placeholder != null) {
                requestCreatorLoad.placeholder(placeholder.intValue());
            }
            requestCreatorLoad.into(target);
            return;
        }
        INSTANCE.loadPlaceHolderOrDefaultImage(imgvw, placeholder, drawablePlaceHolder);
    }

    public static /* synthetic */ void loadImageAsync$default(Context context, String str, ImageView imageView, Integer num, ImageCallback imageCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            imageCallback = null;
        }
        loadImageAsync(context, str, imageView, num, imageCallback);
    }

    @JvmStatic
    public static final void loadImageAsync(Context context, final String imageUrl, final ImageView imgvw, Integer placeholder, final ImageCallback imageCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        if (!StringsKt.isBlank(imageUrl)) {
            Picasso.get().load(imageUrl).fetch(new Callback() { // from class: com.disney.wdpro.support.util.ImageUtils.loadImageAsync.1
                @Override // com.squareup.picasso.Callback
                public void onSuccess() {
                    Picasso.get().load(imageUrl).into(imgvw);
                    ImageCallback imageCallback2 = imageCallback;
                    if (imageCallback2 != null) {
                        imageCallback2.onSuccess();
                    }
                }

                @Override // com.squareup.picasso.Callback
                public void onError(Exception e) {
                    ImageCallback imageCallback2 = imageCallback;
                    if (imageCallback2 != null) {
                        imageCallback2.onError(e);
                    }
                }
            });
        } else {
            loadPlaceHolderOrDefaultImage$default(INSTANCE, imgvw, placeholder, null, 4, null);
        }
    }

    static /* synthetic */ void loadPlaceHolderOrDefaultImage$default(ImageUtils imageUtils, ImageView imageView, Integer num, Drawable drawable, int i, Object obj) {
        if ((i & 4) != 0) {
            drawable = null;
        }
        imageUtils.loadPlaceHolderOrDefaultImage(imageView, num, drawable);
    }

    private final void loadPlaceHolderOrDefaultImage(ImageView imgView, Integer placeholder, Drawable peptasiaDrawable) {
        RequestCreator requestCreatorLoad = Picasso.get().load((String) null);
        if (peptasiaDrawable != null) {
            requestCreatorLoad.placeholder(peptasiaDrawable);
        } else {
            requestCreatorLoad.placeholder(placeholder != null ? placeholder.intValue() : R.drawable.card_placeholder);
        }
        requestCreatorLoad.into(imgView);
    }

    static /* synthetic */ void loadAnimation$default(ImageUtils imageUtils, Context context, String str, LottieAnimationView lottieAnimationView, Drawable drawable, int i, Object obj) {
        if ((i & 8) != 0) {
            drawable = null;
        }
        imageUtils.loadAnimation(context, str, lottieAnimationView, drawable);
    }

    private final void loadAnimation(Context context, String animationURL, final LottieAnimationView imageView, Drawable drawablePlaceHolder) {
        LottieTask lottieTaskFromAsset;
        imageView.setImageDrawable(drawablePlaceHolder);
        if (Patterns.WEB_URL.matcher(animationURL).matches()) {
            lottieTaskFromAsset = LottieCompositionFactory.fromUrl(context, animationURL);
            Intrinsics.checkNotNullExpressionValue(lottieTaskFromAsset, "{\n            LottieComp…, animationURL)\n        }");
        } else {
            lottieTaskFromAsset = LottieCompositionFactory.fromAsset(context, animationURL);
            Intrinsics.checkNotNullExpressionValue(lottieTaskFromAsset, "{\n            // If anim…, animationURL)\n        }");
        }
        lottieTaskFromAsset.addListener(new LottieListener() { // from class: com.disney.wdpro.support.util.ImageUtils$$ExternalSyntheticLambda0
            public final void onResult(Object obj) {
                ImageUtils.loadAnimation$lambda$3(imageView, (LottieComposition) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadAnimation$lambda$3(LottieAnimationView lottieAnimationView, LottieComposition lottieComposition) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "$imageView");
        lottieAnimationView.setComposition(lottieComposition);
    }

    static /* synthetic */ void loadGif$default(ImageUtils imageUtils, Context context, String str, String str2, ImageView imageView, Integer num, int i, ImageCallback imageCallback, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            num = null;
        }
        if ((i2 & 32) != 0) {
            i = 0;
        }
        if ((i2 & 64) != 0) {
            imageCallback = null;
        }
        imageUtils.loadGif(context, str, str2, imageView, num, i, imageCallback);
    }

    private final void loadGif(final Context context, String animationUrl, final String imageUrl, final ImageView imgvw, final Integer placeholder, final int loops, final ImageCallback imageCallback) {
        RequestBuilder requestBuilderLoad = Glide.with(context).load(animationUrl);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "with(context).load(animationUrl)");
        if (placeholder != null) {
            requestBuilderLoad.placeholder(placeholder.intValue());
        }
        requestBuilderLoad.listener(new RequestListener<Drawable>() { // from class: com.disney.wdpro.support.util.ImageUtils.loadGif.2
            public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, com.bumptech.glide.request.target.Target target, DataSource dataSource, boolean z) {
                return onResourceReady((Drawable) obj, obj2, (com.bumptech.glide.request.target.Target<Drawable>) target, dataSource, z);
            }

            public boolean onLoadFailed(GlideException e, Object model, com.bumptech.glide.request.target.Target<Drawable> target, boolean isFirstResource) {
                ImageCallback imageCallback2 = imageCallback;
                if (imageCallback2 == null) {
                    return false;
                }
                imageCallback2.onError((Exception) e);
                return false;
            }

            public boolean onResourceReady(Drawable resource, Object model, com.bumptech.glide.request.target.Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                if (!(resource instanceof GifDrawable)) {
                    return false;
                }
                GifDrawable gifDrawable = (GifDrawable) resource;
                gifDrawable.setLoopCount(loops);
                gifDrawable.clearAnimationCallbacks();
                final String str = imageUrl;
                final Context context2 = context;
                final ImageView imageView = imgvw;
                final Integer num = placeholder;
                gifDrawable.registerAnimationCallback(new Animatable2Compat.AnimationCallback() { // from class: com.disney.wdpro.support.util.ImageUtils$loadGif$2$onResourceReady$1
                    public void onAnimationEnd(Drawable drawable) {
                        super.onAnimationEnd(drawable);
                        String str2 = str;
                        if (str2 != null) {
                            ImageUtils.loadImageAsync$default(context2, str2, imageView, num, null, 16, null);
                        }
                    }
                });
                ImageCallback imageCallback2 = imageCallback;
                if (imageCallback2 == null) {
                    return false;
                }
                imageCallback2.onSuccess();
                return false;
            }
        }).into(imgvw);
    }

    @JvmStatic
    public static final boolean isIconHex(String peptasiaString) {
        Intrinsics.checkNotNullParameter(peptasiaString, "peptasiaString");
        try {
            Long.parseLong(peptasiaString, CharsKt.checkRadix(16));
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
